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

String upper = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
String lower = 'abcdefghijklmnopqrstuvwxyz'

TestObject waktuPresensi = makeObject(
	'waktuPresensiDinamis',
	"//*[self::p or self::span][" +
	"contains(translate(normalize-space(.)," +
	"'${upper}','${lower}'),'waktu presensi')]"
)

WebUI.waitForElementVisible(waktuPresensi, 20)

String actualWaktu = WebUI.getText(waktuPresensi).trim()

WebUI.verifyMatch(
	actualWaktu,
	'(?is).*waktu\\s+presensi.*',
	true
)

WebUI.verifyTextPresent(
	'WIB',
	false
)

TestObject mulaiKamera = findTestObject(
	'ABR_D3/Page_Presensi Biometrik Wajah  ANDIMA HRMS/button_Mulai kamera'
)

WebUI.waitForElementVisible(mulaiKamera, 20)
WebUI.waitForElementClickable(mulaiKamera, 20)
WebUI.click(mulaiKamera)

TestObject wajahTidakTerverifikasi = makeObject(
	'wajahTidakTerverifikasi',
	"//*[self::div or self::p or self::span or self::strong]" +
	"[contains(translate(normalize-space(.)," +
	"'${upper}','${lower}'),'wajah tidak terverifikasi')]"
)

boolean validasiGagalDitemukan = false
String pesanAktual = ''

for (int i = 0; i < 30; i++) {

	List<WebElement> kandidat = WebUI.findWebElements(
		wajahTidakTerverifikasi,
		1
	) ?: []

	List<WebElement> terlihat = kandidat.findAll { WebElement el ->
		try {
			String teks = el.getText()?.trim() ?: ''

			return el.isDisplayed() &&
				teks.toLowerCase().contains(
					'wajah tidak terverifikasi'
				)
		} catch (Exception ignored) {
			return false
		}
	}

	if (!terlihat.isEmpty()) {

		WebElement hasil = terlihat.min { WebElement el ->
			el.getText().length()
		}

		pesanAktual = hasil.getText().trim()
		validasiGagalDitemukan = true
		break
	}

	WebUI.delay(1)
}

if (!validasiGagalDitemukan) {

	String pesanAplikasi = (String) WebUI.executeJavaScript('''
		return (document.body.innerText || '')
			.split('\\n')
			.map(t => t.trim())
			.filter(t =>
				/kamera|camera|wajah|verifikasi|biometrik|izin|permission/i.test(t)
			)
			.filter(t => t.length < 200)
			.filter((t, i, arr) => arr.indexOf(t) === i)
			.slice(0, 12)
			.join(' | ');
	''', [])

	throw new AssertionError(
		'FAILED: Pesan WAJAH TIDAK TERVERIFIKASI tidak ditemukan. ' +
		'Pesan aktual aplikasi: ' + pesanAplikasi
	)
}

WebUI.verifyMatch(
	pesanAktual,
	'(?is).*wajah\\s+tidak\\s+terverifikasi.*',
	true
)

TestObject clockInButton = makeObject(
	'clockInSekarang',
	"//button[contains(translate(normalize-space(.)," +
	"'${upper}','${lower}'),'clock-in sekarang')]"
)

List<WebElement> tombolClockIn = WebUI.findWebElements(
	clockInButton,
	3
) ?: []

boolean tombolAktif = tombolClockIn.any { WebElement el ->
	el.isDisplayed() && el.isEnabled()
}

WebUI.comment(
	'Pesan validasi: ' + pesanAktual
)

WebUI.comment(
	'Tombol Clock-In aktif: ' + tombolAktif
)

WebUI.comment(
	'PASSED: Aplikasi menampilkan WAJAH TIDAK TERVERIFIKASI sesuai skenario negatif.'
)

WebUI.closeBrowser()
