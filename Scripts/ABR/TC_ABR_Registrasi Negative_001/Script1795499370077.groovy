import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

String baseUrl = 'https://andima-hrms-d3-week-4-w234.vercel.app/'

String upper = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
String lower = 'abcdefghijklmnopqrstuvwxyz'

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
		'return document.body.innerText || "";',
		[]
	) ?: '').toString()
}

def cekTimeout = { String teks ->
	boolean waktuHabis =
		teks.contains('waktu pemindaian habis') ||
		teks.contains('waktu pemindaian telah habis') ||
		teks.contains('scan time is up') ||
		teks.contains('scanning time is up')

	boolean batasWaktu =
		teks.contains('90 detik') ||
		teks.contains('90 seconds')

	return waktuHabis && batasWaktu
}

def cekRegistrasiBerhasil = { String teks ->
	return (
		teks.contains('sampel biometrik dari perangkat ini berhasil') ||
		teks.contains('registrasi biometrik berhasil') ||
		teks.contains('biometric registration successful') ||
		teks.contains('biometric sample successfully')
	)
}

def ringkasPesan = { String teks ->
	return (teks ?: '').readLines()
		.collect { it.trim() }
		.findAll {
			it ==~ /(?i).*(waktu|time|scan|kamera|camera|biometrik|biometric|wajah|face|coba|try|berhasil|success).*/
		}
		.findAll { !it.isEmpty() && it.length() < 350 }
		.unique()
		.take(15)
		.join(' | ')
}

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

TestObject menuRegistrasi = makeObject(
	'menuRegistrasiBiometrik',
	"//a[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'registrasi biometrik')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'biometric registration')]"
)

WebUI.waitForElementClickable(menuRegistrasi, 20)
WebUI.click(menuRegistrasi)

TestObject judulRegistrasi = makeObject(
	'judulRegistrasiBiometrik',
	"//*[self::h1 or self::h2 or self::h3 or self::p][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'registrasi biometrik')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'biometric registration')]"
)

WebUI.waitForElementVisible(judulRegistrasi, 20)
WebUI.verifyElementVisible(judulRegistrasi)

TestObject mulaiKamera = makeObject(
	'mulaiKameraRegistrasi',
	"//button[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'mulai kamera')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'start camera')]"
)

String halamanAwal = normalisasi(bacaHalaman())

assert !cekTimeout(halamanAwal) :
	'FAILED: Notifikasi TIME UP sudah muncul sebelum pemindaian dimulai.'

WebUI.waitForElementVisible(mulaiKamera, 20)
WebUI.waitForElementClickable(mulaiKamera, 20)

WebUI.click(mulaiKamera)

WebUI.comment(
	'Pemindaian registrasi biometrik dimulai.'
)

boolean timeoutDitemukan = false
String pesanAktual = ''
String teksFinal = ''

long batasTunggu = System.currentTimeMillis() + 135000L

while (System.currentTimeMillis() < batasTunggu) {

	pesanAktual = bacaHalaman()
	teksFinal = normalisasi(pesanAktual)

	if (cekRegistrasiBerhasil(teksFinal)) {
		throw new AssertionError(
			'FAILED: Registrasi biometrik berhasil sebelum TIME UP.'
		)
	}

	if (cekTimeout(teksFinal)) {
		timeoutDitemukan = true
		break
	}

	WebUI.delay(1)
}

WebUI.comment(
	'Pesan aktual: ' + ringkasPesan(pesanAktual)
)

assert timeoutDitemukan :
	'FAILED: TIME UP 90 detik tidak ditemukan. ' +
	'Pesan aktual: ' + ringkasPesan(pesanAktual)

assert cekTimeout(teksFinal) :
	'FAILED: Indikator TIME UP 90 detik tidak ditemukan.'

assert !cekRegistrasiBerhasil(teksFinal) :
	'FAILED: Notifikasi registrasi berhasil muncul saat TIME UP.'

String pesanTimeout = pesanAktual.readLines()
	.collect { it.trim() }
	.find {
		cekTimeout(normalisasi(it))
	}

if (!pesanTimeout) {
	pesanTimeout = ringkasPesan(pesanAktual)
}

WebUI.comment(
	'Notifikasi TIME UP: ' + pesanTimeout
)

TestObject cobaKembali = makeObject(
	'tombolCobaKembali',
	"//button[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'coba kembali')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'coba lagi')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'try again')]"
)

boolean tombolUlangTerlihat = (Boolean) WebUI.executeJavaScript('''
	return Array.from(
		document.querySelectorAll('button')
	).some(button => {

		const text = (
			button.innerText ||
			button.textContent ||
			''
		).replace(/\\s+/g, ' ').toLowerCase();

		return button.getClientRects().length > 0 &&
			/coba kembali|coba lagi|try again/.test(text);
	});
''', [])

WebUI.comment(
	'Tombol Coba kembali tersedia: ' + tombolUlangTerlihat
)

WebUI.comment(
	'PASSED: Pemindaian registrasi biometrik mencapai TIME UP 90 detik.'
)

WebUI.comment(
	'PASSED: Tidak ditemukan notifikasi keberhasilan registrasi.'
)

WebUI.closeBrowser()
