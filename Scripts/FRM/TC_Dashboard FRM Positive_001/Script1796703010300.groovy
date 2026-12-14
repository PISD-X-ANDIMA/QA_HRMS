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
	'FAILED: Variabel email tidak boleh kosong.'

assert !userPassword.isEmpty() :
	'FAILED: Variabel password tidak boleh kosong.'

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
	'loginButtonDinamis',
	"//button[" +
	"@type='submit' or " +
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
	"(contains(translate(normalize-space(.),'${upper}','${lower}'),'feedback') " +
	"and contains(translate(normalize-space(.),'${upper}','${lower}'),'reward')) or " +
	"(contains(translate(@href,'${upper}','${lower}'),'feedback') " +
	"and contains(translate(@href,'${upper}','${lower}'),'reward'))]"
)

TestObject judulFeedbackReward = makeObject(
	'judulFeedbackReward',
	"//h1[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'feedback') " +
	"and contains(translate(normalize-space(.),'${upper}','${lower}'),'reward')]"
)

TestObject tabDashboard = makeObject(
	'tabDashboardFRM',
	"(//main//a[" +
	"translate(normalize-space(.),'${upper}','${lower}')='dashboard'] | " +
	"//main//button[" +
	"translate(normalize-space(.),'${upper}','${lower}')='dashboard'] | " +
	"//a[@role='tab' and " +
	"translate(normalize-space(.),'${upper}','${lower}')='dashboard'])[1]"
)

TestObject tabDashboardFallback = makeObject(
	'tabDashboardFallback',
	"(//a[" +
	"translate(normalize-space(.),'${upper}','${lower}')='dashboard'] | " +
	"//button[" +
	"translate(normalize-space(.),'${upper}','${lower}')='dashboard'])[1]"
)

TestObject tombolHRMS = makeObject(
	'expandHRMS',
	"//button[normalize-space(.)='HRMS']"
)

TestObject tombolD3 = makeObject(
	'expandD3',
	"//button[normalize-space(.)='D3']"
)

String screenshotFolder = RunConfiguration.getReportFolder()

if (screenshotFolder == null ||
	screenshotFolder.trim().isEmpty()) {

	screenshotFolder = 'Screenshots'
}

new File(screenshotFolder).mkdirs()

String loginScreenshot =
	screenshotFolder +
	'/TC_Dashboard_FRM_Positive_001_Login.png'

String dashboardScreenshot =
	screenshotFolder +
	'/TC_Dashboard_FRM_Positive_001_Dashboard.png'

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

	WebUI.waitForElementVisible(
		menuFeedbackReward,
		25
	)

	WebUI.waitForElementClickable(
		menuFeedbackReward,
		25
	)

	WebUI.click(menuFeedbackReward)

	boolean halamanTerbuka = WebUI.waitForElementVisible(
		judulFeedbackReward,
		25,
		FailureHandling.OPTIONAL
	)

	assert halamanTerbuka :
		'FAILED: Halaman Feedback & Reward tidak ditemukan. ' +
		'URL aktual: ' + WebUI.getUrl()

	String judulAwal = WebUI.getText(
		judulFeedbackReward
	).trim()

	WebUI.verifyMatch(
		judulAwal,
		'(?is).*feedback\\s*&?\\s*reward.*',
		true
	)

	boolean dashboardTersedia = WebUI.waitForElementVisible(
		tabDashboard,
		10,
		FailureHandling.OPTIONAL
	)

	TestObject dashboardAktif = tabDashboard

	if (!dashboardTersedia) {

		dashboardTersedia = WebUI.waitForElementVisible(
			tabDashboardFallback,
			10,
			FailureHandling.OPTIONAL
		)

		dashboardAktif = tabDashboardFallback
	}

	assert dashboardTersedia :
		'FAILED: Tab Dashboard pada fitur Feedback & Reward tidak ditemukan.'

	WebUI.scrollToElement(
		dashboardAktif,
		10
	)

	WebUI.waitForElementClickable(
		dashboardAktif,
		20
	)

	WebUI.click(dashboardAktif)

	boolean dashboardBerhasil = WebUI.waitForElementVisible(
		judulFeedbackReward,
		25,
		FailureHandling.OPTIONAL
	)

	assert dashboardBerhasil :
		'FAILED: Dashboard Feedback & Reward tidak tampil setelah tab Dashboard diklik.'

	String actualTitle = WebUI.getText(
		judulFeedbackReward
	).trim()

	WebUI.verifyMatch(
		actualTitle,
		'(?is).*feedback\\s*&?\\s*reward.*',
		true
	)

	WebUI.verifyElementVisible(
		judulFeedbackReward
	)

	WebUI.scrollToElement(
		judulFeedbackReward,
		10
	)

	WebUI.delay(3)

	WebUI.takeScreenshot(
		dashboardScreenshot
	)

	assert new File(dashboardScreenshot).isFile() :
		'FAILED: Screenshot dashboard FRM tidak tersimpan.'

	println('PASSED: Login berhasil.')

	println(
		'PASSED: Notifikasi login berhasil ditampilkan.'
	)

	println(
		'PASSED: Menu Feedback & Reward berhasil dibuka.'
	)

	println(
		'PASSED: Tab Dashboard berhasil diklik.'
	)

	println(
		'PASSED: Halaman Feedback & Reward ditampilkan.'
	)

	println(
		'Judul halaman: ' + actualTitle
	)

	println(
		'URL halaman: ' + WebUI.getUrl()
	)

	println(
		'PASSED: Dashboard ditunggu selama 3 detik sebelum capture.'
	)

	println(
		'Screenshot login: ' + loginScreenshot
	)

	println(
		'Screenshot dashboard FRM: ' + dashboardScreenshot
	)

} finally {

	WebUI.closeBrowser()

}
