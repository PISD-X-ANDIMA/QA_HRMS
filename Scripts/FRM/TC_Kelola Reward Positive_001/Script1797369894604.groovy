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

assert binding.hasVariable('note') :
	'FAILED: Variabel note belum tersedia.'

assert binding.hasVariable('decision') :
	'FAILED: Variabel decision belum tersedia.'

String userEmail = binding.getVariable('email').toString().trim()
String userPassword = binding.getVariable('password').toString()
String employeeId = binding.getVariable('employee').toString().trim()
String decisionNote = binding.getVariable('note').toString()
String selectedDecision = binding.getVariable('decision').toString().trim()

assert !userEmail.isEmpty() :
	'FAILED: Email tidak boleh kosong.'

assert !userPassword.isEmpty() :
	'FAILED: Password tidak boleh kosong.'

assert !employeeId.isEmpty() :
	'FAILED: Employee ID tidak boleh kosong.'

assert !decisionNote.trim().isEmpty() :
	'FAILED: Decision reason tidak boleh kosong.'

assert decisionNote.length() <= 1000 :
	'FAILED: Decision reason melebihi 1000 karakter.'

assert !selectedDecision.isEmpty() :
	'FAILED: Decision tidak boleh kosong.'

List<String> allowedDecisions = [
	'Approve',
	'Reject'
]

assert allowedDecisions.any {
	it.equalsIgnoreCase(selectedDecision)
} :
	'FAILED: Decision tidak valid. Pilihan: ' + allowedDecisions

String finalDecision = allowedDecisions.find {
	it.equalsIgnoreCase(selectedDecision)
}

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
	"//button[@type='submit' or translate(normalize-space(.),'${upper}','${lower}')='login' or translate(normalize-space(.),'${upper}','${lower}')='masuk']"
)

TestObject loginNotification = makeObject(
	'loginNotification',
	"//*[self::div or self::p or self::span][contains(translate(normalize-space(.),'${upper}','${lower}'),'login berhasil') or contains(translate(normalize-space(.),'${upper}','${lower}'),'login successful') or contains(translate(normalize-space(.),'${upper}','${lower}'),'logged in successfully')]"
)

TestObject feedbackMenu = makeObject(
	'feedbackRewardMenu',
	"//a[(contains(translate(normalize-space(.),'${upper}','${lower}'),'feedback') and contains(translate(normalize-space(.),'${upper}','${lower}'),'reward')) or (contains(translate(@href,'${upper}','${lower}'),'feedback') and contains(translate(@href,'${upper}','${lower}'),'reward'))]"
)

TestObject dashboardTitle = makeObject(
	'dashboardTitle',
	"//h1[normalize-space()='Feedback & Reward']"
)

TestObject rewardTab = makeObject(
	'rewardTab',
	"//a[normalize-space()='Reward']"
)

TestObject employeeRewardTarget = makeObject(
	'employeeRewardTarget',
	"(//tr[.//p[normalize-space()='" + employeeId + "']])[1]"
)

TestObject decisionReasonInput

if (finalDecision == 'Approve') {

	decisionReasonInput = makeObject(
		'approveDecisionReason',
		"//button[normalize-space()='Approve']/ancestor::div[.//input[@placeholder='Decision reason']][1]//input[@placeholder='Decision reason']"
	)

} else {

	decisionReasonInput = makeObject(
		'rejectDecisionReason',
		"//button[normalize-space()='Reject']/ancestor::div[.//input[@placeholder='Decision reason']][1]//input[@placeholder='Decision reason']"
	)

}

TestObject decisionButton = makeObject(
	'decisionButton',
	"//button[normalize-space()='" + finalDecision + "']"
)

TestObject changesSavedNotification = makeObject(
	'changesSavedNotification',
	"//*[self::p or self::div or self::span][contains(translate(normalize-space(.),'${upper}','${lower}'),'changes saved')]"
)

String screenshotFolder = RunConfiguration.getReportFolder()

if (screenshotFolder == null || screenshotFolder.trim().isEmpty()) {
	screenshotFolder = 'Screenshots'
}

new File(screenshotFolder).mkdirs()

String loginScreenshot = screenshotFolder +
	'/TC_Kelola_Reward_Positive_001_Login.png'

String dashboardScreenshot = screenshotFolder +
	'/TC_Kelola_Reward_Positive_001_Dashboard.png'

String rewardScreenshot = screenshotFolder +
	'/TC_Kelola_Reward_Positive_001_Reward.png'

String detailScreenshot = screenshotFolder +
	'/TC_Kelola_Reward_Positive_001_Details.png'

String savedScreenshot = screenshotFolder +
	'/TC_Kelola_Reward_Positive_001_Saved.png'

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
		loginNotification,
		12,
		FailureHandling.OPTIONAL
	)

	assert loginBerhasil :
		'FAILED: Notifikasi login berhasil tidak ditemukan.'

	WebUI.takeScreenshot(loginScreenshot)

	boolean menuTersedia = WebUI.waitForElementVisible(
		feedbackMenu,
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
		feedbackMenu,
		20
	)

	WebUI.click(feedbackMenu)

	boolean dashboardTerbuka = WebUI.waitForElementVisible(
		dashboardTitle,
		20,
		FailureHandling.OPTIONAL
	)

	assert dashboardTerbuka :
		'FAILED: Dashboard Feedback & Reward tidak ditemukan.'

	String dashboardHeading = WebUI.getText(
		dashboardTitle
	).trim()

	assert dashboardHeading == 'Feedback & Reward' :
		'FAILED: Judul Dashboard tidak sesuai. Aktual: ' + dashboardHeading

	WebUI.takeScreenshot(dashboardScreenshot)

	WebUI.waitForElementClickable(
		rewardTab,
		15
	)

	WebUI.click(rewardTab)

	boolean employeeDitemukan = WebUI.waitForElementVisible(
		employeeRewardTarget,
		25,
		FailureHandling.OPTIONAL
	)

	assert employeeDitemukan :
		'FAILED: Employee dengan ID ' + employeeId + ' tidak ditemukan pada daftar Reward.'

	WebUI.takeScreenshot(rewardScreenshot)

	WebUI.scrollToElement(
		employeeRewardTarget,
		10
	)

	WebUI.waitForElementClickable(
		employeeRewardTarget,
		15
	)

	WebUI.click(employeeRewardTarget)

	boolean detailTerbuka = WebUI.waitForElementVisible(
		decisionReasonInput,
		20,
		FailureHandling.OPTIONAL
	)

	assert detailTerbuka :
		'FAILED: Form Decision reason tidak ditemukan pada halaman detail reward.'

	WebUI.takeScreenshot(detailScreenshot)

	WebUI.setText(
		decisionReasonInput,
		decisionNote
	)

	String noteAktual = WebUI.getAttribute(
		decisionReasonInput,
		'value'
	)

	assert noteAktual == decisionNote :
		'FAILED: Decision reason tidak sesuai. Aktual: ' + noteAktual

	WebUI.waitForElementClickable(
		decisionButton,
		15
	)

	WebUI.click(decisionButton)

	boolean perubahanTersimpan = WebUI.waitForElementVisible(
		changesSavedNotification,
		15,
		FailureHandling.OPTIONAL
	)

	assert perubahanTersimpan :
		'FAILED: Notifikasi Changes saved tidak ditemukan.'

	WebUI.takeScreenshot(savedScreenshot)

	println('PASSED: Login berhasil.')
	println('PASSED: Menu Feedback & Reward berhasil dibuka.')
	println('PASSED: Dashboard Feedback & Reward berhasil ditampilkan.')
	println('PASSED: Tab Reward berhasil dibuka.')
	println('PASSED: Employee berhasil ditemukan.')
	println('Employee ID: ' + employeeId)
	println('PASSED: Baris reward pertama milik employee berhasil dipilih.')
	println('PASSED: Halaman detail reward berhasil dibuka.')
	println('PASSED: Decision reason berhasil diisi.')
	println('Decision reason: ' + decisionNote)
	println('PASSED: Tombol ' + finalDecision + ' berhasil diklik.')
	println('PASSED: Notifikasi Changes saved ditemukan.')
	println('Decision: ' + finalDecision)
	println('Screenshot login: ' + loginScreenshot)
	println('Screenshot dashboard: ' + dashboardScreenshot)
	println('Screenshot reward: ' + rewardScreenshot)
	println('Screenshot details: ' + detailScreenshot)
	println('Screenshot saved: ' + savedScreenshot)

} finally {

	WebUI.closeBrowser()

}