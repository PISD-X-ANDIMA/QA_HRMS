import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import org.openqa.selenium.WebElement
import java.io.File
import java.net.URI

String baseUrl = 'https://andima-hrms-d3-week-4-w234.vercel.app/'

String targetTime = correctionTime.toString().trim()
String targetNote = note.toString().trim()
String targetReason = reason.toString().trim()

String upper = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
String lower = 'abcdefghijklmnopqrstuvwxyz'

assert !targetTime.isEmpty() :
	'FAILED: Jam koreksi harus diisi.'

assert targetReason.isEmpty() :
	'FAILED: Reason harus kosong untuk Negative_002.'

assert targetTime ==~ /([01]\d|2[0-3]):[0-5]\d/ :
	'FAILED: Format jam harus HH:mm.'

def makeObject = { String id, String xpath ->
	TestObject obj = new TestObject(id)
	obj.addProperty('xpath', ConditionType.EQUALS, xpath)
	return obj
}

def bacaHalaman = {
	return (
		WebUI.executeJavaScript(
			'return document.body.innerText || "";',
			[]
		) ?: ''
	).toString()
}

TestObject emailInput = makeObject(
	'emailLogin',
	"//input[@type='email' or @name='email' or contains(@placeholder,'@')]"
)

TestObject passwordInput = makeObject(
	'passwordLogin',
	"//input[@type='password']"
)

TestObject loginButton = findTestObject(
	'EMP_D3/Page_Login  ANDIMA HRMS/button_LOGIN'
)

TestObject submitCorrection = makeObject(
	'tombolSubmitCorrection',
	"//*[self::button or self::a][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'submit correction')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'ajukan koreksi')]"
)

TestObject modalCorrection = makeObject(
	'modalCorrection',
	"//*[self::h2 or self::h3][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'submit attendance correction')]"
)

TestObject correctionDropdown = makeObject(
	'correctionType',
	"//select[.//option[@value='CLOCK_OUT']]"
)

TestObject correctionTimeInput = makeObject(
	'correctClockOut',
	"//input[@type='time' and not(@disabled)]"
)

TestObject noteInput = makeObject(
	'noteCorrection',
	"//textarea[" +
	"contains(translate(@placeholder,'${upper}','${lower}'),'add a note')" +
	" or contains(translate(@name,'${upper}','${lower}'),'note')]"
)

TestObject reasonInput = makeObject(
	'reasonCorrection',
	"//textarea[" +
	"contains(translate(@placeholder,'${upper}','${lower}'),'explain')" +
	" or contains(translate(@name,'${upper}','${lower}'),'reason')]"
)

TestObject submitRequest = makeObject(
	'tombolSubmitRequest',
	"//button[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'submit request')]"
)

TestObject validationError = makeObject(
	'validasiReasonKosong',
	"//p[@role='alert']"
)

WebUI.openBrowser('')
WebUI.maximizeWindow()
WebUI.navigateToUrl(baseUrl)

WebUI.waitForElementVisible(emailInput, 20)
WebUI.setText(emailInput, email.toString())

WebUI.waitForElementVisible(passwordInput, 20)
WebUI.setMaskedText(passwordInput, password.toString())

WebUI.waitForElementClickable(loginButton, 20)
WebUI.click(loginButton)

WebUI.waitForElementNotVisible(
	emailInput,
	20,
	FailureHandling.OPTIONAL
)

WebUI.navigateToUrl(baseUrl + 'attendance')
WebUI.waitForPageLoad(20)
WebUI.delay(2)

String actualUrl = WebUI.getUrl()
String actualPath = new URI(actualUrl).getPath().replaceAll('/+$', '')

assert actualPath.equalsIgnoreCase('/attendance') :
	'FAILED: Halaman Attendance tidak berhasil dibuka. URL: ' + actualUrl

boolean tombolTersedia = WebUI.waitForElementVisible(
	submitCorrection,
	25,
	FailureHandling.OPTIONAL
)

assert tombolTersedia :
	'FAILED: Tombol Submit correction tidak ditemukan. ' +
	'Isi halaman: ' + bacaHalaman().takeRight(1000)

WebUI.waitForElementClickable(submitCorrection, 20)
WebUI.click(submitCorrection)

WebUI.waitForElementVisible(modalCorrection, 20)

WebUI.waitForElementVisible(correctionDropdown, 15)

WebUI.selectOptionByValue(
	correctionDropdown,
	'CLOCK_OUT',
	false
)

WebUI.waitForElementVisible(correctionTimeInput, 15)

WebElement timeElement = WebUI.findWebElement(
	correctionTimeInput,
	10
)

WebUI.executeJavaScript('''
	const input = arguments[0];
	const value = arguments[1];

	const setter = Object.getOwnPropertyDescriptor(
		window.HTMLInputElement.prototype,
		'value'
	).set;

	setter.call(input, value);

	input.dispatchEvent(
		new Event('input', { bubbles: true })
	);

	input.dispatchEvent(
		new Event('change', { bubbles: true })
	);

	input.blur();
''', [timeElement, targetTime])

String actualTime = WebUI.executeJavaScript(
	'return arguments[0].value;',
	[timeElement]
).toString()

assert actualTime == targetTime :
	'FAILED: Jam koreksi tidak sesuai. Actual: ' + actualTime

WebUI.waitForElementVisible(noteInput, 15)
WebUI.setText(noteInput, targetNote)

String actualNote = WebUI.executeJavaScript(
	'return arguments[0].value;',
	[WebUI.findWebElement(noteInput, 10)]
).toString()

assert actualNote == targetNote :
	'FAILED: Note tidak berhasil diisi.'

WebUI.waitForElementVisible(reasonInput, 15)

WebElement reasonElement = WebUI.findWebElement(
	reasonInput,
	10
)

WebUI.executeJavaScript('''
	const input = arguments[0];

	const setter = Object.getOwnPropertyDescriptor(
		window.HTMLTextAreaElement.prototype,
		'value'
	).set;

	setter.call(input, '');

	input.dispatchEvent(
		new Event('input', { bubbles: true })
	);

	input.dispatchEvent(
		new Event('change', { bubbles: true })
	);

	input.blur();
''', [reasonElement])

String actualReason = WebUI.executeJavaScript(
	'return arguments[0].value;',
	[reasonElement]
).toString()

assert actualReason.isEmpty() :
	'FAILED: Reason seharusnya kosong.'

WebUI.waitForElementClickable(submitRequest, 20)
WebUI.click(submitRequest)

boolean errorDitemukan = WebUI.waitForElementVisible(
	validationError,
	20,
	FailureHandling.OPTIONAL
)

assert errorDitemukan :
	'FAILED: Pesan validasi Reason tidak ditemukan. ' +
	'Isi halaman: ' + bacaHalaman().takeRight(1000)

List<WebElement> errorElements = (
	WebUI.findWebElements(validationError, 5) ?: []
).findAll { WebElement el ->
	try {
		return el.isDisplayed() &&
			el.getText().trim().length() > 0
	} catch (Exception ignored) {
		return false
	}
}

assert !errorElements.isEmpty() :
	'FAILED: Pesan validasi tidak terlihat.'

String actualError = errorElements.first().getText().trim()

String expectedPattern =
	'(?i)^A reason for the request is required\\.$'

WebUI.verifyMatch(
	actualError,
	expectedPattern,
	true
)

WebUI.verifyElementVisible(modalCorrection)

String finalReason = WebUI.executeJavaScript(
	'return arguments[0].value;',
	[reasonElement]
).toString()

assert finalReason.isEmpty() :
	'FAILED: Reason berubah setelah validasi.'

WebUI.executeJavaScript(
	'arguments[0].scrollIntoView({block:"center"});',
	[errorElements.first()]
)

WebUI.delay(1)

String screenshotFolder = RunConfiguration.getReportFolder()

new File(screenshotFolder).mkdirs()

String screenshotPath =
	screenshotFolder +
	'/Gambar_1.3_AHC_Correction_Negative_002.png'

WebUI.takeScreenshot(screenshotPath)

assert new File(screenshotPath).isFile() :
	'FAILED: Screenshot tidak ditemukan.'

println('PASSED: Validasi Reason kosong berhasil.')
println('Correction Type: CLOCK_OUT')
println('Correction Time: ' + actualTime)
println('Note: ' + actualNote)
println('Reason: Kosong')
println('Pesan Validasi: ' + actualError)
println('Screenshot: ' + screenshotPath)

WebUI.closeBrowser()
