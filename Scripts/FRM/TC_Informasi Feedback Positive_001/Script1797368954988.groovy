
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import java.io.File

String baseUrl = 'https://andima-hrms-d3-week-4-w234.vercel.app/'

assert binding.hasVariable('email') :
	'FAILED: Variabel email belum tersedia.'

assert binding.hasVariable('password') :
	'FAILED: Variabel password belum tersedia.'

assert binding.hasVariable('employee') :
	'FAILED: Variabel employee belum tersedia.'

String userEmail = binding.getVariable('email').toString().trim()
String userPassword = binding.getVariable('password').toString()
String employeeId = binding.getVariable('employee').toString().trim()

assert !userEmail.isEmpty() :
	'FAILED: Variabel email tidak boleh kosong.'

assert !userPassword.isEmpty() :
	'FAILED: Variabel password tidak boleh kosong.'

assert !employeeId.isEmpty() :
	'FAILED: Variabel employee tidak boleh kosong.'

String upper = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
String lower = 'abcdefghijklmnopqrstuvwxyz'

def makeObject = { String id, String xpath ->

	TestObject obj = new TestObject(id)

	obj.addProperty(
		'xpath',
		ConditionType.EQUALS,
		xpath
	)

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
	'loginButton',
	"//button[@type='submit' or " +
	"translate(normalize-space(.),'${upper}','${lower}')='login' or " +
	"translate(normalize-space(.),'${upper}','${lower}')='masuk']"
)

TestObject notifikasiLogin = makeObject(
	'notifikasiLoginBerhasil',
	"//*[self::div or self::p or self::span][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'login berhasil') or " +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'login successful') or " +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'logged in successfully')]"
)

TestObject menuFeedbackReward = makeObject(
	'menuFeedbackReward',
	"//a[" +
	"(contains(translate(normalize-space(.),'${upper}','${lower}'),'feedback') and " +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'reward')) or " +
	"(contains(translate(@href,'${upper}','${lower}'),'feedback') and " +
	"contains(translate(@href,'${upper}','${lower}'),'reward'))]"
)

TestObject judulDashboard = makeObject(
	'judulDashboardFeedbackReward',
	"//*[self::h1 or self::h2 or self::h3][" +
	"normalize-space()='Feedback & Reward']"
)

TestObject tabFeedback = makeObject(
	'tabFeedback',
	"//a[normalize-space()='Feedback']"
)

TestObject employeeElement = makeObject(
	'employeeIdDinamis',
	"//p[normalize-space()='" + employeeId + "']"
)

TestObject judulFeedbackDetails = makeObject(
	'judulFeedbackDetails',
	"//h1[normalize-space()='Feedback details']"
)

String screenshotFolder = RunConfiguration.getReportFolder()

if (screenshotFolder == null ||
	screenshotFolder.trim().isEmpty()) {

	screenshotFolder = 'Screenshots'
}

new File(screenshotFolder).mkdirs()

String loginScreenshot =
	screenshotFolder +
	'/TC_Informasi_Feedback_Positive_001_Login.png'

String dashboardScreenshot =
	screenshotFolder +
	'/TC_Informasi_Feedback_Positive_001_Dashboard.png'

String feedbackScreenshot =
	screenshotFolder +
	'/TC_Informasi_Feedback_Positive_001_Feedback.png'

String detailScreenshot =
	screenshotFolder +
	'/TC_Informasi_Feedback_Positive_001_Detail.png'

WebUI.openBrowser('')

try {

	WebUI.maximizeWindow()

	WebUI.navigateToUrl(baseUrl)

	WebUI.waitForElementVisible(
		emailInput,
		20
	)

	WebUI.setText(
		emailInput,
		userEmail
	)

	WebUI.waitForElementVisible(
		passwordInput,
		20
	)

	WebUI.setMaskedText(
		passwordInput,
		userPassword
	)

	WebUI.waitForElementClickable(
		loginButton,
		20
	)

	WebUI.click(loginButton)

	boolean loginBerhasil = WebUI.waitForElementVisible(
		notifikasiLogin,
		12,
		FailureHandling.OPTIONAL
	)

	assert loginBerhasil :
		'FAILED: Notifikasi login berhasil tidak ditemukan.'

	WebUI.takeScreenshot(loginScreenshot)

	assert new File(loginScreenshot).isFile() :
		'FAILED: Screenshot login tidak tersimpan.'

	boolean menuTersedia = WebUI.waitForElementVisible(
		menuFeedbackReward,
		15,
		FailureHandling.OPTIONAL
	)

	if (!menuTersedia) {

		TestObject tombolHRMS = makeObject(
			'expandHRMS',
			"//button[normalize-space()='HRMS']"
		)

		TestObject tombolD3 = makeObject(
			'expandD3',
			"//button[normalize-space()='D3']"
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

	WebUI.waitForElementClickable(
		menuFeedbackReward,
		20
	)

	WebUI.click(menuFeedbackReward)

	boolean dashboardTersedia = WebUI.waitForElementVisible(
		judulDashboard,
		20,
		FailureHandling.OPTIONAL
	)

	assert dashboardTersedia :
		'FAILED: Judul dashboard Feedback & Reward tidak ditemukan.'

	String dashboardTitle = WebUI.getText(
		judulDashboard
	).trim()

	assert dashboardTitle == 'Feedback & Reward' :
		'FAILED: Judul dashboard tidak sesuai. Judul aktual: ' +
		dashboardTitle

	WebUI.takeScreenshot(dashboardScreenshot)

	assert new File(dashboardScreenshot).isFile() :
		'FAILED: Screenshot dashboard tidak tersimpan.'

	WebUI.waitForElementClickable(
		tabFeedback,
		20
	)

	WebUI.click(tabFeedback)

	boolean halamanFeedbackTerbuka = WebUI.waitForElementVisible(
		employeeElement,
		20,
		FailureHandling.OPTIONAL
	)

	assert halamanFeedbackTerbuka :
		'FAILED: Employee dengan ID ' + employeeId +
		' tidak ditemukan pada daftar Feedback.'

	WebUI.takeScreenshot(feedbackScreenshot)

	assert new File(feedbackScreenshot).isFile() :
		'FAILED: Screenshot daftar Feedback tidak tersimpan.'

	WebUI.scrollToElement(
		employeeElement,
		10
	)

	WebUI.waitForElementClickable(
		employeeElement,
		20
	)

	WebUI.click(employeeElement)

	boolean judulFeedbackTersedia = WebUI.waitForElementVisible(
		judulFeedbackDetails,
		20,
		FailureHandling.OPTIONAL
	)

	assert judulFeedbackTersedia :
		'FAILED: Elemen h1 Feedback details tidak ditemukan.'

	String judulDetail = WebUI.getText(
		judulFeedbackDetails
	).trim()

	assert judulDetail == 'Feedback details' :
		'FAILED: Judul detail feedback tidak sesuai. Judul aktual: ' +
		judulDetail

	WebUI.takeScreenshot(detailScreenshot)

	assert new File(detailScreenshot).isFile() :
		'FAILED: Screenshot detail feedback tidak tersimpan.'

	WebUI.delay(3)

	println('PASSED: Login berhasil.')
	println('PASSED: Menu Feedback & Reward berhasil dibuka.')
	println('PASSED: Judul dashboard: ' + dashboardTitle)
	println('PASSED: Tab Feedback berhasil dibuka.')
	println('PASSED: Employee ditemukan dengan ID: ' + employeeId)
	println('PASSED: Detail feedback berhasil dibuka.')
	println('PASSED: Judul detail feedback: ' + judulDetail)
	println('Screenshot login: ' + loginScreenshot)
	println('Screenshot dashboard: ' + dashboardScreenshot)
	println('Screenshot Feedback: ' + feedbackScreenshot)
	println('Screenshot detail: ' + detailScreenshot)

} finally {

	WebUI.closeBrowser()
}
