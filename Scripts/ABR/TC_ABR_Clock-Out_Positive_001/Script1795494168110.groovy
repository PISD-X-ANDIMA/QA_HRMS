import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import org.openqa.selenium.WebElement

String baseUrl = 'https://andima-hrms-d3-week-4-w234.vercel.app/'

String upper = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
String lower = 'abcdefghijklmnopqrstuvwxyz'

def makeObject = { String id, String xpath ->
	TestObject obj = new TestObject(id)
	obj.addProperty('xpath', ConditionType.EQUALS, xpath)
	return obj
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

TestObject menuPresensi = findTestObject(
	'ABR_D3/Page_Presensi Biometrik Wajah  ANDIMA HRMS/a_Presensi'
)

WebUI.waitForElementClickable(menuPresensi, 20)
WebUI.click(menuPresensi)

WebUI.waitForPageLoad(15)

String halamanAwal = (String) WebUI.executeJavaScript(
	'return document.body.innerText || "";',
	[]
)

String informasiWaktu = halamanAwal
	.replaceAll('\\s+', ' ')
	.toLowerCase()

assert (
	informasiWaktu.contains('waktu presensi') ||
	informasiWaktu.contains('attendance time')
) && informasiWaktu.contains('wib') :
	'FAILED: Informasi Waktu Presensi WIB tidak ditemukan.'

TestObject mulaiKamera = makeObject(
	'mulaiKameraDinamis',
	"//button[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'mulai kamera')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'start camera')]"
)

WebUI.waitForElementVisible(mulaiKamera, 20)
WebUI.waitForElementClickable(mulaiKamera, 20)

WebUI.click(mulaiKamera)

TestObject wajahTerverifikasi = makeObject(
	'wajahTerverifikasiDinamis',
	"//*[self::div or self::p or self::span or self::strong][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'wajah terverifikasi')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'face verified')]"
)

TestObject wajahDitolak = makeObject(
	'wajahTidakTerverifikasi',
	"//*[self::div or self::p or self::span or self::strong][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'wajah tidak terverifikasi')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'face not verified')]"
)

boolean verifikasiBerhasil = false
String pesanVerifikasi = ''

for (int i = 0; i < 60; i++) {

	List<WebElement> ditolak = WebUI.findWebElements(
		wajahDitolak, 1
	) ?: []

	boolean gagal = ditolak.any { WebElement el ->
		try {
			el.isDisplayed() &&
			(el.getText()?.trim() ?: '').length() < 350
		} catch (Exception ignored) {
			false
		}
	}

	if (gagal) {
		throw new AssertionError(
			'FAILED: Wajah tidak terverifikasi. Clock-Out dibatalkan.'
		)
	}

	List<WebElement> kandidat = WebUI.findWebElements(
		wajahTerverifikasi, 1
	) ?: []

	List<WebElement> terlihat = kandidat.findAll { WebElement el ->
		try {
			String teks = (el.getText() ?: '')
				.trim()
				.toLowerCase()

			el.isDisplayed() &&
			teks.length() < 350 &&
			(
				teks.contains('wajah terverifikasi') ||
				teks.contains('face verified')
			) &&
			!teks.contains('tidak terverifikasi') &&
			!teks.contains('not verified')
		} catch (Exception ignored) {
			false
		}
	}

	if (!terlihat.isEmpty()) {

		WebElement hasil = terlihat.min { WebElement el ->
			el.getText().length()
		}

		pesanVerifikasi = hasil.getText().trim()
		verifikasiBerhasil = true
		break
	}

	WebUI.delay(1)
}

assert verifikasiBerhasil :
	'FAILED: Verifikasi wajah belum berhasil.'

WebUI.comment(
	'Verifikasi wajah berhasil: ' + pesanVerifikasi
)

TestObject clockOutButton = makeObject(
	'clockOutSekarangDinamis',
	"//button[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'clock-out')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'clock out')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'presensi keluar')]"
)

WebUI.waitForElementVisible(clockOutButton, 20)
WebUI.waitForElementClickable(clockOutButton, 20)

WebUI.verifyElementClickable(clockOutButton)

WebUI.comment(
	'Tombol Clock-Out tersedia dan dapat diklik.'
)

WebUI.click(clockOutButton)

String hasilAkhir = ''
String urlAkhir = ''

boolean halamanDetailDitemukan = false
boolean buktiClockOutDitemukan = false

for (int i = 0; i < 30; i++) {

	hasilAkhir = (String) WebUI.executeJavaScript(
		'return document.body.innerText || "";',
		[]
	)

	urlAkhir = WebUI.getUrl()

	String hasilNormal = hasilAkhir
		.replaceAll('\\s+', ' ')
		.toLowerCase()

	halamanDetailDitemukan =
		hasilNormal.contains('detail presensi') ||
		hasilNormal.contains('attendance details') ||
		hasilNormal.contains('attendance detail')

	buktiClockOutDitemukan =
		hasilNormal.contains('clock-out') ||
		hasilNormal.contains('clock out') ||
		hasilNormal.contains('jam pulang') ||
		hasilNormal.contains('waktu keluar') ||
		hasilNormal.contains('presensi keluar')

	if (halamanDetailDitemukan && buktiClockOutDitemukan) {
		break
	}

	WebUI.delay(1)
}

WebUI.comment(
	'URL setelah Clock-Out: ' + urlAkhir
)

assert halamanDetailDitemukan :
	'FAILED: Halaman Detail Presensi tidak ditemukan setelah Clock-Out. ' +
	'URL aktual: ' + urlAkhir

assert buktiClockOutDitemukan :
	'FAILED: Informasi Clock-Out tidak ditemukan pada halaman Detail Presensi.'

WebUI.comment(
	'PASSED: Verifikasi wajah berhasil, Clock-Out dijalankan, ' +
	'dan halaman Detail Presensi menampilkan informasi Clock-Out.'
)

WebUI.closeBrowser()
