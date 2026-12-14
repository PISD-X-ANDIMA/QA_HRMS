import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import org.openqa.selenium.WebElement

String baseUrl = 'https://andima-hrms-d3-week-4-w234.vercel.app/'

def makeObject = { String id, String xpath ->
	TestObject obj = new TestObject(id)
	obj.addProperty('xpath', ConditionType.EQUALS, xpath)
	return obj
}

def normalisasi = { String teks ->
	return (teks ?: '')
		.toLowerCase()
		.replaceAll(/\s+/, ' ')
		.trim()
}

def bacaHalaman = {
	return (WebUI.executeJavaScript(
		'return document.body.innerText || "";', []
	) ?: '').toString()
}

def cekTimeout = { String teks ->
	return (
		teks.contains('waktu pemindaian habis') ||
		teks.contains('waktu pemindaian telah habis') ||
		teks.contains('scan time is up')
	) && (
		teks.contains('60 detik') ||
		teks.contains('60 seconds')
	)
}

def cekWajahDitolak = { String teks ->
	return (
		teks =~ /wajah\s+(belum|tidak)\s+terverifikasi|face\s+(was\s+)?not\s+verified/
	).find()
}

def cekTidakTercatat = { String teks ->
	return (
		teks =~ /clock[\s-]*in\s+atau\s+clock[\s-]*out\s+tidak\s+(dicatat|tercatat)|no\s+clock[\s-]*in\s+or\s+clock[\s-]*out\s+was\s+recorded/
	).find()
}

def ringkasPesan = { String teks ->
	return teks.readLines()
		.collect { it.trim() }
		.findAll {
			it ==~ /(?i).*(waktu|time|scan|kamera|camera|wajah|face|clock|presensi|coba|try).*/
		}
		.findAll { !it.isEmpty() && it.length() < 300 }
		.unique()
		.take(15)
		.join(' | ')
}

String upper = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
String lower = 'abcdefghijklmnopqrstuvwxyz'

TestObject emailInput = makeObject(
	'emailLogin',
	"//input[@type='email' or @name='email' or contains(@placeholder,'@')]"
)

TestObject passwordInput = makeObject(
	'passwordLogin',
	"//input[@type='password']"
)

WebUI.openBrowser('')
WebUI.maximizeWindow()
WebUI.navigateToUrl(baseUrl)

WebUI.waitForElementVisible(emailInput, 15)
WebUI.setText(emailInput, email.toString())

WebUI.waitForElementVisible(passwordInput, 15)
WebUI.setMaskedText(passwordInput, password.toString())

TestObject loginButton = findTestObject(
	'EMP_D3/Page_Login  ANDIMA HRMS/button_LOGIN'
)

WebUI.waitForElementClickable(loginButton, 15)
WebUI.click(loginButton)

TestObject menuPresensi = findTestObject(
	'ABR_D3/Page_Presensi Biometrik Wajah  ANDIMA HRMS/a_Presensi'
)

WebUI.waitForElementClickable(menuPresensi, 20)
WebUI.click(menuPresensi)

String halamanAwal = bacaHalaman()
String teksAwal = normalisasi(halamanAwal)

assert (
	teksAwal.contains('waktu presensi') ||
	teksAwal.contains('attendance time')
) && teksAwal.contains('wib') :
	'FAILED: Informasi Waktu Presensi WIB tidak ditemukan.'

TestObject mulaiKamera = makeObject(
	'mulaiKamera',
	"//button[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'mulai kamera')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'start camera')]"
)

TestObject cobaKembali = makeObject(
	'cobaKembali',
	"//button[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'coba kembali')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'coba lagi')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'try again')]"
)

List<WebElement> tombolMulai = WebUI.findWebElements(
	mulaiKamera, 5
) ?: []

boolean bisaMulai = tombolMulai.any { WebElement el ->
	el.isDisplayed() && el.isEnabled()
}

boolean timeoutSebelumnya = cekTimeout(teksAwal)

if (bisaMulai) {

	WebUI.waitForElementClickable(mulaiKamera, 15)
	WebUI.click(mulaiKamera)

} else {

	WebUI.waitForElementClickable(cobaKembali, 15)
	WebUI.click(cobaKembali)

}

if (timeoutSebelumnya) {

	boolean statusLamaHilang = false

	for (int i = 0; i < 10; i++) {

		String teksSekarang = normalisasi(bacaHalaman())

		if (!cekTimeout(teksSekarang)) {
			statusLamaHilang = true
			break
		}

		WebUI.delay(1)
	}

	assert statusLamaHilang :
		'FAILED: Status TIME UP dari pemindaian sebelumnya belum hilang.'
}

boolean timeoutDitemukan = false
String pesanAktual = ''
String teksFinal = ''

long batasTunggu = System.currentTimeMillis() + 105000L

while (System.currentTimeMillis() < batasTunggu) {

	pesanAktual = bacaHalaman()
	teksFinal = normalisasi(pesanAktual)

	boolean indikatorTimeout = cekTimeout(teksFinal)

	boolean wajahDitolak = cekWajahDitolak(teksFinal)

	boolean tidakTercatat = cekTidakTercatat(teksFinal)

	if (
		indikatorTimeout &&
		wajahDitolak &&
		tidakTercatat
	) {
		timeoutDitemukan = true
		break
	}

	if (
		!indikatorTimeout &&
		!wajahDitolak &&
		(
			teksFinal.contains('face verified') ||
			teksFinal.contains('wajah terverifikasi')
		)
	) {
		throw new AssertionError(
			'FAILED: Wajah terverifikasi sebelum kamera mengalami TIME UP.'
		)
	}

	WebUI.delay(1)
}

WebUI.comment(
	'Hasil aktual kamera: ' + ringkasPesan(pesanAktual)
)

assert timeoutDitemukan :
	'FAILED: TIME UP lengkap tidak ditemukan. ' +
	'Pesan aktual: ' + ringkasPesan(pesanAktual)

assert cekTimeout(teksFinal) :
	'FAILED: Indikator TIME UP 60 detik tidak ditemukan.'

assert cekWajahDitolak(teksFinal) :
	'FAILED: Informasi wajah tidak terverifikasi tidak ditemukan.'

assert cekTidakTercatat(teksFinal) :
	'FAILED: Pesan bahwa Clock-In atau Clock-Out tidak dicatat tidak ditemukan.'

assert (
	teksFinal.contains('waktu habis') ||
	teksFinal.contains('time up')
) :
	'FAILED: Status WAKTU HABIS atau TIME UP tidak ditampilkan.'

TestObject tombolCobaKembali = makeObject(
	'tombolCobaKembali',
	"//button[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'coba kembali')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'coba lagi')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'try again')]"
)

WebUI.waitForElementVisible(tombolCobaKembali, 15)
WebUI.verifyElementVisible(tombolCobaKembali)

Boolean tombolPresensiAktif = (Boolean) WebUI.executeJavaScript('''
    const buttons = Array.from(
        document.querySelectorAll('button')
    );

    return buttons.some(button => {

        if (
            button.getClientRects().length === 0 ||
            getComputedStyle(button).visibility === 'hidden'
        ) {
            return false;
        }

        const text = (
            button.innerText ||
            button.textContent ||
            ''
        )
        .replace(/\\s+/g, ' ')
        .trim()
        .toLowerCase();

        const isAttendanceButton =
            /^clock[\\s-]*(in|out)(\\s+(now|sekarang))?$/.test(text) ||
            /^presensi\\s+(masuk|keluar)$/.test(text);

        return isAttendanceButton &&
            !button.disabled &&
            button.getAttribute('aria-disabled') !== 'true';
    });
''', [])

assert !tombolPresensiAktif :
	'FAILED: Tombol Clock-In atau Clock-Out masih aktif setelah TIME UP.'

WebUI.comment(
	'PASSED: Kamera mencapai batas TIME UP 60 detik.'
)

WebUI.comment(
	'PASSED: Wajah tidak berhasil diverifikasi.'
)

WebUI.comment(
	'PASSED: Sistem menyatakan Clock-In atau Clock-Out tidak dicatat.'
)

WebUI.comment(
	'PASSED: Tombol Coba kembali tersedia.'
)

WebUI.comment(
	'PASSED: Tidak ada tombol Clock-In atau Clock-Out yang aktif.'
)

WebUI.closeBrowser()
