import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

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

WebUI.setText(
	emailInput,
	email.toString()
)

WebUI.waitForElementVisible(passwordInput, 15)

WebUI.setMaskedText(
	passwordInput,
	password.toString()
)

TestObject loginButton = findTestObject(
	'EMP_D3/Page_Login  ANDIMA HRMS/button_LOGIN'
)

WebUI.waitForElementClickable(loginButton, 15)
WebUI.click(loginButton)

TestObject registrasiMenu = findTestObject(
	'ABR_D3/Page_Presensi Biometrik Wajah  ANDIMA HRMS/a_Registrasi Biometrik'
)

WebUI.waitForElementClickable(registrasiMenu, 20)
WebUI.click(registrasiMenu)

TestObject judulRegistrasi = findTestObject(
	'ABR_D3/Page_Registrasi Biometrik  ANDIMA HRMS/p_Registrasi biometrik'
)

WebUI.waitForElementVisible(judulRegistrasi, 15)

WebUI.verifyElementVisible(judulRegistrasi)

WebUI.verifyMatch(
	WebUI.getText(judulRegistrasi).trim(),
	'(?i).*registrasi\\s+biometrik.*',
	true
)

TestObject mulaiKamera = findTestObject(
	'ABR_D3/Page_Registrasi Biometrik  ANDIMA HRMS/button_Mulai kamera'
)

WebUI.waitForElementVisible(mulaiKamera, 15)
WebUI.waitForElementClickable(mulaiKamera, 15)

WebUI.click(mulaiKamera)

TestObject sampelBerhasil = findTestObject(
	'ABR_D3/Page_Registrasi Biometrik  ANDIMA HRMS/div_Sampel biometrik dari perangkat ini berhasil'
)

boolean hasilTerlihat = WebUI.waitForElementVisible(
	sampelBerhasil,
	60
)

assert hasilTerlihat :
	'FAILED: Notifikasi sampel biometrik berhasil tidak muncul.'

String actualMessage = WebUI.getText(
	sampelBerhasil
).trim()

WebUI.verifyMatch(
	actualMessage,
	'(?is).*sampel\\s+biometrik\\s+dari\\s+perangkat.*berhasil.*',
	true
)

WebUI.comment(
	'PASSED: Notifikasi sampel biometrik berhasil ditampilkan.'
)

WebUI.comment(
	'Pesan aktual: ' + actualMessage
)

WebUI.closeBrowser()
