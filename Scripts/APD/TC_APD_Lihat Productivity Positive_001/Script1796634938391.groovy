import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import java.io.File

String baseUrl = 'https://andima-hrms-d3-week-4-w234.vercel.app/'

String userEmail = email.toString().trim()
String userPassword = password.toString()

assert !userEmail.isEmpty() :
	'FAILED: Variabel email kosong.'

assert !userPassword.isEmpty() :
	'FAILED: Variabel password kosong.'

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

TestObject loginButton = makeObject(
	'loginButtonDinamis',
	"//button[" +
	"@type='submit' or " +
	"translate(normalize-space(.),'${upper}','${lower}')='login' or " +
	"translate(normalize-space(.),'${upper}','${lower}')='masuk']"
)

TestObject menuDashboard = makeObject(
	'menuAttendanceProductivity',
	"//a[" +
	"contains(@href,'attendance-productivity') or " +
	"(contains(translate(normalize-space(.),'${upper}','${lower}'),'attendance') " +
	"and contains(translate(normalize-space(.),'${upper}','${lower}'),'productivity')) or " +
	"(contains(translate(normalize-space(.),'${upper}','${lower}'),'presensi') " +
	"and contains(translate(normalize-space(.),'${upper}','${lower}'),'produktivitas'))]"
)

TestObject judulDashboard = makeObject(
	'judulAttendanceProductivity',
	"//h1[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'attendance') " +
	"and contains(translate(normalize-space(.),'${upper}','${lower}'),'productivity') or " +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'produktivitas')]"
)

TestObject workHourTrend = makeObject(
	'workHourTrend',
	"//*[self::h2 or self::h3 or self::h4][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'average work hours per day') or " +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'rata-rata jam kerja per hari')]"
)

TestObject productivityComparison = makeObject(
	'productivityComparison',
	"//*[self::h2 or self::h3 or self::h4][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'average per employee') or " +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'rata-rata per pegawai') or " +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'rata-rata per karyawan')]"
)

String screenshotFolder = RunConfiguration.getReportFolder()

if (screenshotFolder == null ||
	screenshotFolder.trim().isEmpty()) {
	screenshotFolder = 'Screenshots'
}

new File(screenshotFolder).mkdirs()

String screenshotWorkHour =
	screenshotFolder +
	'/TC_APD_Lihat_Productivity_001_Work_Hour.png'

String screenshotComparison =
	screenshotFolder +
	'/TC_APD_Lihat_Productivity_001_Comparison.png'

WebUI.openBrowser('')

try {

	WebUI.maximizeWindow()

	WebUI.navigateToUrl(baseUrl)

	WebUI.waitForElementVisible(emailInput, 20)

	WebUI.setText(emailInput, userEmail)

	WebUI.waitForElementVisible(passwordInput, 20)

	WebUI.setMaskedText(passwordInput, userPassword)

	WebUI.waitForElementClickable(loginButton, 20)

	WebUI.click(loginButton)

	boolean menuTersedia = WebUI.waitForElementVisible(
		menuDashboard,
		15,
		FailureHandling.OPTIONAL
	)

	if (!menuTersedia) {

		TestObject tombolHRMS = makeObject(
			'expandHRMS',
			"//button[normalize-space(.)='HRMS']"
		)

		TestObject tombolD3 = makeObject(
			'expandD3',
			"//button[normalize-space(.)='D3']"
		)

		if (WebUI.waitForElementClickable(
			tombolHRMS,
			3,
			FailureHandling.OPTIONAL
		)) {
			WebUI.click(tombolHRMS)
		}

		if (WebUI.waitForElementClickable(
			tombolD3,
			3,
			FailureHandling.OPTIONAL
		)) {
			WebUI.click(tombolD3)
		}
	}

	WebUI.waitForElementClickable(menuDashboard, 25)

	WebUI.click(menuDashboard)

	WebUI.waitForElementVisible(judulDashboard, 25)

	assert WebUI.getUrl().contains(
		'/attendance-productivity'
	) :
		'FAILED: Dashboard Attendance & Productivity tidak terbuka.'

	WebUI.verifyElementVisible(judulDashboard)

	boolean workHourTersedia = WebUI.waitForElementPresent(
		workHourTrend,
		25,
		FailureHandling.OPTIONAL
	)

	assert workHourTersedia :
		'FAILED: Work-hour trend tidak ditemukan.'

	WebUI.scrollToElement(workHourTrend, 15)

	WebUI.verifyElementVisible(workHourTrend)

	String actualWorkHour = WebUI.getText(
		workHourTrend
	).trim()

	assert actualWorkHour.toLowerCase().contains(
		'average work hours per day'
	) ||
	actualWorkHour.toLowerCase().contains(
		'rata-rata jam kerja per hari'
	) :
		'FAILED: Judul Work-hour trend tidak sesuai.'

	WebUI.delay(3)

	WebUI.takeScreenshot(screenshotWorkHour)

	assert new File(screenshotWorkHour).isFile() :
		'FAILED: Screenshot Work-hour trend tidak tersimpan.'

	boolean comparisonTersedia = WebUI.waitForElementPresent(
		productivityComparison,
		25,
		FailureHandling.OPTIONAL
	)

	assert comparisonTersedia :
		'FAILED: Productivity comparison tidak ditemukan.'

	WebUI.scrollToElement(productivityComparison, 15)

	WebUI.verifyElementVisible(productivityComparison)

	String actualComparison = WebUI.getText(
		productivityComparison
	).trim()

	assert actualComparison.toLowerCase().contains(
		'average per employee'
	) ||
	actualComparison.toLowerCase().contains(
		'rata-rata per pegawai'
	) ||
	actualComparison.toLowerCase().contains(
		'rata-rata per karyawan'
	) :
		'FAILED: Judul Productivity comparison tidak sesuai.'

	WebUI.delay(3)

	WebUI.takeScreenshot(screenshotComparison)

	assert new File(screenshotComparison).isFile() :
		'FAILED: Screenshot Productivity comparison tidak tersimpan.'

	println('PASSED: Login berhasil.')
	println('PASSED: Dashboard Attendance & Productivity terbuka.')
	println('PASSED: Work-hour trend ditampilkan.')
	println('PASSED: Productivity comparison ditampilkan.')
	println('Screenshot 1: ' + screenshotWorkHour)
	println('Screenshot 2: ' + screenshotComparison)

} finally {

	WebUI.closeBrowser()

}
