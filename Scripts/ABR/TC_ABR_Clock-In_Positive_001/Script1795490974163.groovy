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

def clickObject = { TestObject obj ->
	WebUI.waitForElementClickable(obj, 20)
	WebUI.click(obj)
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

clickObject(loginButton)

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

TestObject wajahTerverifikasi = makeObject(
	'wajahTerverifikasiDinamis',
	"//*[self::div or self::p or self::span][" +
	"contains(translate(normalize-space(.)," +
	"'${upper}','${lower}'),'wajah terverifikasi')" +
	" and not(contains(translate(normalize-space(.)," +
	"'${upper}','${lower}'),'wajah tidak terverifikasi'))]"
)

boolean wajahBerhasil = false
String pesanVerifikasi = ''

for (int i = 0; i < 60; i++) {

	List<WebElement> kandidat = WebUI.findWebElements(
		wajahTerverifikasi,
		1
	) ?: []

	List<WebElement> terlihat = kandidat.findAll { WebElement el ->
		try {
			String teks = el.getText()?.trim() ?: ''

			return el.isDisplayed() &&
				teks.toLowerCase().contains('wajah terverifikasi') &&
				!teks.toLowerCase().contains('wajah tidak terverifikasi')
		} catch (Exception ignored) {
			return false
		}
	}

	if (!terlihat.isEmpty()) {

		WebElement hasil = terlihat.min { WebElement el ->
			el.getText().length()
		}

		pesanVerifikasi = hasil.getText().trim()
		wajahBerhasil = true
		break
	}

	WebUI.delay(1)
}

if (!wajahBerhasil) {

	String pesanKamera = (String) WebUI.executeJavaScript('''
		return (document.body.innerText || '')
			.split('\\n')
			.map(t => t.trim())
			.filter(t =>
				/kamera|camera|wajah|biometrik|verifikasi|izin|permission/i.test(t)
			)
			.filter(t => t.length < 200)
			.filter((t, i, arr) => arr.indexOf(t) === i)
			.slice(0, 12)
			.join(' | ');
	''', [])

	throw new AssertionError(
		'FAILED: Wajah belum berhasil terverifikasi. ' +
		'Pesan aplikasi: ' + pesanKamera
	)
}

WebUI.verifyMatch(
	pesanVerifikasi,
	'(?is).*wajah\\s+terverifikasi.*',
	true
)

WebUI.comment(
	'Verifikasi wajah berhasil: ' + pesanVerifikasi
)

TestObject clockInButton = findTestObject(
	'ABR_D3/Page_Presensi Biometrik Wajah  ANDIMA HRMS/button_Clock-in sekarang'
)

WebUI.waitForElementVisible(clockInButton, 20)
WebUI.waitForElementClickable(clockInButton, 20)

WebUI.click(clockInButton)

TestObject detailPresensi = findTestObject(
	'ABR_D3/Page_Riwayat  Koreksi Presensi  ANDIMA HRMS/span_Detail presensi  audit'
)

WebUI.waitForElementVisible(detailPresensi, 30)

WebUI.verifyElementVisible(detailPresensi)

String actualDetail = WebUI.getText(detailPresensi).trim()

WebUI.verifyMatch(
	actualDetail,
	'(?is).*detail\\s+presensi.*',
	true
)

WebUI.comment(
	'PASSED: Proses Clock-In berhasil mencapai Detail Presensi.'
)

WebUI.comment(
	'Detail aktual: ' + actualDetail
)

WebUI.closeBrowser()
