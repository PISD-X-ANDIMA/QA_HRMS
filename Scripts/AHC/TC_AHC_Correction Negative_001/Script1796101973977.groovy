import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import org.openqa.selenium.WebElement
import java.io.File

String baseUrl = 'https://andima-hrms-d3-week-4-w234.vercel.app/'

String targetTime = correctionTime == null ? '' : correctionTime.toString().trim()
String targetNote = note == null ? '' : note.toString().trim()
String targetReason = reason.toString().trim()

String upper = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
String lower = 'abcdefghijklmnopqrstuvwxyz'

assert targetTime.isEmpty() :
	'FAILED: correctionTime harus kosong untuk Negative_001.'

assert targetReason.length() >= 10 :
	'FAILED: Alasan koreksi minimal 10 karakter.'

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

TestObject menuRiwayat = makeObject(
	'menuRiwayatKoreksi',
	"//a[" +
	"@href='/attendance'" +
	" or @href='/attendance/'" +
	" or (contains(translate(normalize-space(.),'${upper}','${lower}'),'attendance history')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'correction'))" +
	" or (contains(translate(normalize-space(.),'${upper}','${lower}'),'riwayat')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'presensi'))]"
)

TestObject submitCorrection = makeObject(
	'tombolSubmitCorrection',
	"//*[self::button or self::a][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'submit correction')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'ajukan koreksi')]"
)

TestObject modalCorrection = makeObject(
	'modalSubmitCorrection',
	"//*[self::h2 or self::h3][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'submit attendance correction')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'pengajuan koreksi presensi')]"
)

TestObject correctionDropdown = makeObject(
	'correctionType',
	"//select[.//option[@value='CLOCK_IN']]"
)

TestObject correctionTimeInput = makeObject(
	'correctClockIn',
	"(//input[@type='time' and not(@disabled)])[1]"
)

TestObject noteInput = makeObject(
	'noteCorrection',
	"//textarea[" +
	"contains(translate(@placeholder,'${upper}','${lower}'),'add a note')" +
	" or contains(translate(@placeholder,'${upper}','${lower}'),'note when working')" +
	" or contains(translate(@name,'${upper}','${lower}'),'note')]"
)

TestObject reasonInput = makeObject(
	'reasonCorrection',
	"//textarea[" +
	"contains(translate(@placeholder,'${upper}','${lower}'),'explain')" +
	" or contains(translate(@placeholder,'${upper}','${lower}'),'reason')" +
	" or contains(translate(@name,'${upper}','${lower}'),'reason')]"
)

TestObject submitRequest = makeObject(
	'tombolSubmitRequest',
	"//button[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'submit request')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'kirim permintaan')]"
)

TestObject validationError = makeObject(
	'validasiClockInKosong',
	"//*[self::p or self::span or self::div][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'the correct clock in is required')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'jam masuk wajib diisi')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'jam masuk harus diisi')]"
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

boolean menuDitemukan = WebUI.waitForElementVisible(
	menuRiwayat,
	10,
	FailureHandling.OPTIONAL
)

if (!menuDitemukan) {

	TestObject tombolHRMS = makeObject(
		'expandHRMS',
		"//button[normalize-space(.)='HRMS']"
	)

	if (WebUI.waitForElementClickable(
		tombolHRMS,
		3,
		FailureHandling.OPTIONAL
	)) {
		WebUI.click(tombolHRMS)
	}

	TestObject tombolD3 = makeObject(
		'expandD3',
		"//button[normalize-space(.)='D3']"
	)

	if (WebUI.waitForElementClickable(
		tombolD3,
		3,
		FailureHandling.OPTIONAL
	)) {
		WebUI.click(tombolD3)
	}
}

WebUI.waitForElementClickable(menuRiwayat, 25)
WebUI.click(menuRiwayat)

boolean tombolKoreksiTersedia = WebUI.waitForElementVisible(
	submitCorrection,
	25,
	FailureHandling.OPTIONAL
)

assert tombolKoreksiTersedia :
	'FAILED: Tombol Submit correction tidak ditemukan. ' +
	'URL: ' + WebUI.getUrl() +
	'. Isi halaman: ' + bacaHalaman().takeRight(1200)

WebUI.waitForElementClickable(submitCorrection, 20)
WebUI.click(submitCorrection)

WebUI.waitForElementVisible(modalCorrection, 20)
WebUI.verifyElementVisible(modalCorrection)

WebUI.waitForElementVisible(correctionDropdown, 15)

WebUI.selectOptionByValue(
	correctionDropdown,
	'CLOCK_IN',
	false
)

WebUI.verifyElementAttributeValue(
	correctionDropdown,
	'value',
	'CLOCK_IN',
	10
)

WebUI.waitForElementVisible(correctionTimeInput, 15)

WebElement timeElement = WebUI.findWebElement(
	correctionTimeInput,
	10
)

WebUI.executeJavaScript('''
	const input = arguments[0];

	const setter = Object.getOwnPropertyDescriptor(
		window.HTMLInputElement.prototype,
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
''', [timeElement])

WebUI.verifyElementAttributeValue(
	correctionTimeInput,
	'value',
	'',
	10
)

WebUI.waitForElementVisible(noteInput, 15)
WebUI.setText(noteInput, targetNote)

WebUI.verifyElementAttributeValue(
	noteInput,
	'value',
	targetNote,
	10
)

WebUI.waitForElementVisible(reasonInput, 15)
WebUI.setText(reasonInput, targetReason)

WebUI.verifyElementAttributeValue(
	reasonInput,
	'value',
	targetReason,
	10
)

WebUI.waitForElementClickable(submitRequest, 20)
WebUI.click(submitRequest)

boolean errorDitemukan = WebUI.waitForElementVisible(
	validationError,
	20,
	FailureHandling.OPTIONAL
)

assert errorDitemukan :
	'FAILED: Pesan validasi jam koreksi kosong tidak muncul. ' +
	'Pesan aktual: ' + bacaHalaman().takeRight(1200)

List<WebElement> errors = (
	WebUI.findWebElements(validationError, 5) ?: []
).findAll { WebElement el ->
	try {
		return el.isDisplayed()
	} catch (Exception ignored) {
		return false
	}
}

assert !errors.isEmpty() :
	'FAILED: Pesan validasi tidak terlihat.'

WebElement errorElement = errors.min {
	WebElement el -> el.getText().length()
}

String actualError = errorElement.getText().trim()

String expectedPattern =
	'(?is).*(the\\s+correct\\s+clock\\s+in\\s+is\\s+required|' +
	'jam\\s+masuk\\s+wajib\\s+diisi|' +
	'jam\\s+masuk\\s+harus\\s+diisi).*'

WebUI.verifyMatch(
	actualError,
	expectedPattern,
	true
)

WebUI.verifyElementAttributeValue(
	correctionTimeInput,
	'value',
	'',
	10
)

WebUI.verifyElementVisible(modalCorrection)
WebUI.verifyElementVisible(reasonInput)
WebUI.verifyElementVisible(submitRequest)

WebUI.executeJavaScript(
	'arguments[0].scrollIntoView({block:"center"});',
	[errorElement]
)

WebUI.delay(1)

String screenshotFolder = RunConfiguration.getReportFolder()

new File(screenshotFolder).mkdirs()

String screenshotPath =
	screenshotFolder +
	'/Gambar_1.2_AHC_Correction_Negative_001.png'

WebUI.takeScreenshot(screenshotPath)

assert new File(screenshotPath).isFile() :
	'FAILED: File screenshot tidak ditemukan.'

println('PASSED: Validasi jam koreksi kosong berhasil.')
println('Correction type: CLOCK_IN')
println('Correction time: Kosong')
println('Pesan validasi: ' + actualError)
println('Screenshot: ' + screenshotPath)

WebUI.closeBrowser()
