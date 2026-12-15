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

assert binding.hasVariable('decision') :
	'FAILED: Variabel decision belum tersedia.'

String userEmail = binding.getVariable('email').toString().trim()
String userPassword = binding.getVariable('password').toString()
String employeeId = binding.getVariable('employee').toString().trim()
String selectedDecision = binding.getVariable('decision').toString().trim()

assert !userEmail.isEmpty() :
	'FAILED: Email tidak boleh kosong.'

assert !userPassword.isEmpty() :
	'FAILED: Password tidak boleh kosong.'

assert !employeeId.isEmpty() :
	'FAILED: Employee ID tidak boleh kosong.'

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

assert employeeId == 'IT-DEV-014' :
	'FAILED: Employee ID tidak sesuai dengan target skenario Negative.'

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
	"//tr[@aria-label='Open detail: Hadiah buat Angella Delarosa']//p[@class='mt-0.5 text-[11px] text-slate-500'][normalize-space()='" + employeeId + "']"
)

TestObject rewardDetailRow = makeObject(
	'rewardDetailRow',
	"//tr[@aria-label='Open detail: Hadiah buat Angella Delarosa']"
)

TestObject decisionReasonInput = makeObject(
	'decisionReasonInput',
	"//input[@placeholder='Decision reason']"
)

TestObject decisionButton = makeObject(
	'decisionButton',
	"//button[normalize-space()='" + finalDecision + "']"
)

String screenshotFolder = RunConfiguration.getReportFolder()

if (screenshotFolder == null || screenshotFolder.trim().isEmpty()) {
	screenshotFolder = 'Screenshots'
}

new File(screenshotFolder).mkdirs()

String loginScreenshot = screenshotFolder +
	'/TC_Kelola_Reward_Negative_001_Login.png'

String dashboardScreenshot = screenshotFolder +
	'/TC_Kelola_Reward_Negative_001_Dashboard.png'

String rewardScreenshot = screenshotFolder +
	'/TC_Kelola_Reward_Negative_001_Reward.png'

String detailScreenshot = screenshotFolder +
	'/TC_Kelola_Reward_Negative_001_Details.png'

String negativeScreenshot = screenshotFolder +
	'/TC_Kelola_Reward_Negative_001_Without_Reason.png'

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
		'FAILED: Reward untuk employee ' + employeeId + ' tidak ditemukan.'

	WebUI.takeScreenshot(rewardScreenshot)

	WebUI.scrollToElement(
		employeeRewardTarget,
		10
	)

	WebUI.waitForElementClickable(
		rewardDetailRow,
		15
	)

	WebUI.click(rewardDetailRow)

	boolean detailTerbuka = WebUI.waitForElementVisible(
		decisionReasonInput,
		20,
		FailureHandling.OPTIONAL
	)

	assert detailTerbuka :
		'FAILED: Halaman detail reward tidak terbuka.'

	WebUI.takeScreenshot(detailScreenshot)

	String nilaiAwalReason = WebUI.getAttribute(
		decisionReasonInput,
		'value'
	)

	assert nilaiAwalReason == null || nilaiAwalReason.trim().isEmpty() :
		'FAILED: Decision reason tidak kosong sebelum pengujian.'

	WebUI.waitForElementClickable(
		decisionButton,
		15
	)

	WebUI.click(decisionButton)

	boolean formMasihTampil = WebUI.waitForElementVisible(
		decisionReasonInput,
		10,
		FailureHandling.OPTIONAL
	)

	assert formMasihTampil :
		'FAILED: Form detail tidak lagi tampil setelah tombol ' + finalDecision + ' diklik tanpa Decision reason.'

	String nilaiAkhirReason = WebUI.getAttribute(
		decisionReasonInput,
		'value'
	)

	assert nilaiAkhirReason == null || nilaiAkhirReason.trim().isEmpty() :
		'FAILED: Decision reason berubah setelah pengujian.'

	WebUI.takeScreenshot(negativeScreenshot)

	println('PASSED: Login berhasil.')
	println('PASSED: Menu Feedback & Reward berhasil dibuka.')
	println('PASSED: Dashboard Feedback & Reward berhasil ditampilkan.')
	println('PASSED: Tab Reward berhasil dibuka.')
	println('PASSED: Reward employee berhasil ditemukan.')
	println('Employee ID: ' + employeeId)
	println('Reward title: Hadiah buat Angella Delarosa')
	println('PASSED: Halaman detail reward berhasil dibuka.')
	println('PASSED: Decision reason dibiarkan kosong.')
	println('PASSED: Tombol ' + finalDecision + ' berhasil diklik.')
	println('PASSED: Form detail masih tampil setelah percobaan.')
	println('PASSED: Decision reason tetap kosong.')
	println('PASSED: Pengujian Negative selesai.')

	println('Screenshot login: ' + loginScreenshot)
	println('Screenshot dashboard: ' + dashboardScreenshot)
	println('Screenshot reward: ' + rewardScreenshot)
	println('Screenshot details: ' + detailScreenshot)
	println('Screenshot negative: ' + negativeScreenshot)

} finally {

	WebUI.closeBrowser()

}