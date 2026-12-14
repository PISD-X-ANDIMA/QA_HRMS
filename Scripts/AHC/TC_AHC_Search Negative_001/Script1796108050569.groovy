
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import java.io.File

String baseUrl = 'https://andima-hrms-d3-week-4-w234.vercel.app/'

String targetSearch = search.toString().trim()

String upper = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
String lower = 'abcdefghijklmnopqrstuvwxyz'

assert !targetSearch.isEmpty() :
	'FAILED: Variabel search tidak boleh kosong.'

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
	'menuRiwayatPresensi',
	"//a[" +
	"(contains(translate(normalize-space(.),'${upper}','${lower}'),'attendance history')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'correction'))" +
	" or (contains(translate(normalize-space(.),'${upper}','${lower}'),'riwayat')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'presensi'))]"
)

TestObject judulRiwayat = makeObject(
	'judulAttendanceHistory',
	"//h1[" +
	"(contains(translate(normalize-space(.),'${upper}','${lower}'),'attendance')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'correction'))" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'riwayat presensi')]"
)

TestObject searchInput = makeObject(
	'inputSearchAHC',
	"//input[" +
	"contains(translate(@placeholder,'${upper}','${lower}'),'search by name')" +
	" or contains(translate(@placeholder,'${upper}','${lower}'),'employee id')" +
	" or contains(translate(@placeholder,'${upper}','${lower}'),'cari nama')]"
)

TestObject noAttendanceTitle = makeObject(
	'noAttendanceData',
	"//*[normalize-space(.)='No attendance data']"
)

TestObject noAttendanceDescription = makeObject(
	'noAttendanceDescription',
	"//*[contains(normalize-space(.)," +
	"'No data matches your current filter or search')]"
)

TestObject emptyStateContainer = makeObject(
	'emptyStateContainer',
	"//div[contains(@class,'min-h-[300px]')" +
	" and .//*[normalize-space(.)='No attendance data']" +
	" and .//*[contains(normalize-space(.)," +
	"'No data matches your current filter or search')]]"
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
	12,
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

WebUI.waitForElementClickable(menuRiwayat, 20)
WebUI.click(menuRiwayat)

WebUI.waitForElementVisible(judulRiwayat, 25)

WebUI.waitForElementVisible(searchInput, 20)

WebUI.waitForElementClickable(searchInput, 20)

WebUI.setText(searchInput, targetSearch)

WebUI.verifyElementAttributeValue(
	searchInput,
	'value',
	targetSearch,
	10
)

boolean noDataDitemukan = false

for (int i = 0; i < 20; i++) {

	boolean titleVisible = WebUI.waitForElementVisible(
		noAttendanceTitle,
		2,
		FailureHandling.OPTIONAL
	)

	boolean descriptionVisible = WebUI.waitForElementVisible(
		noAttendanceDescription,
		2,
		FailureHandling.OPTIONAL
	)

	boolean containerVisible = WebUI.waitForElementVisible(
		emptyStateContainer,
		2,
		FailureHandling.OPTIONAL
	)

	if (
		titleVisible &&
		descriptionVisible &&
		containerVisible
	) {
		noDataDitemukan = true
		break
	}

	WebUI.delay(1)
}

assert noDataDitemukan :
	'FAILED: Halaman No attendance data tidak ditemukan. ' +
	'Search: ' + targetSearch +
	'. Isi halaman: ' + bacaHalaman().takeRight(1000)

String actualTitle = WebUI.getText(
	noAttendanceTitle
).trim()

String actualDescription = WebUI.getText(
	noAttendanceDescription
).trim()

assert actualTitle == 'No attendance data' :
	'FAILED: Judul empty state tidak sesuai.'

assert actualDescription.contains(
	'No data matches your current filter or search'
) :
	'FAILED: Keterangan empty state tidak sesuai.'

String actualSearch = WebUI.executeJavaScript(
	'return arguments[0].value;',
	[WebUI.findWebElement(searchInput, 10)]
).toString()

assert actualSearch == targetSearch :
	'FAILED: Nilai pencarian berubah.'

WebUI.scrollToElement(
	emptyStateContainer,
	10
)

WebUI.delay(1)

String screenshotFolder =
	RunConfiguration.getReportFolder()

new File(screenshotFolder).mkdirs()

String screenshotPath =
	screenshotFolder +
	'/Gambar_1.1_AHC_Search_Negative_001.png'

WebUI.takeScreenshot(screenshotPath)

assert new File(screenshotPath).isFile() :
	'FAILED: Screenshot tidak ditemukan.'

println('PASSED: Pencarian data tidak ditemukan berhasil divalidasi.')
println('Search: ' + actualSearch)
println('Expected Result: No attendance data')
println('Actual Result: ' + actualTitle)
println('Validation: ' + actualDescription)
println('Screenshot: ' + screenshotPath)

WebUI.closeBrowser()
