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

assert binding.hasVariable('update') :
	'FAILED: Variabel update belum tersedia.'

assert binding.hasVariable('note') :
	'FAILED: Variabel note belum tersedia.'

String userEmail = binding.getVariable('email').toString().trim()
String userPassword = binding.getVariable('password').toString()
String employeeId = binding.getVariable('employee').toString().trim()
String updateStatus = binding.getVariable('update').toString().trim()
String progressNote = binding.getVariable('note').toString()

assert !userEmail.isEmpty() :
	'FAILED: Email tidak boleh kosong.'

assert !userPassword.isEmpty() :
	'FAILED: Password tidak boleh kosong.'

assert !employeeId.isEmpty() :
	'FAILED: ID employee tidak boleh kosong.'

assert !updateStatus.isEmpty() :
	'FAILED: Update status tidak boleh kosong.'

assert !progressNote.trim().isEmpty() :
	'FAILED: Progress note tidak boleh kosong.'

assert progressNote.length() <= 1000 :
	'FAILED: Progress note melebihi batas 1000 karakter.'

String upper = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
String lower = 'abcdefghijklmnopqrstuvwxyz'

List<String> allowedStatus = [
	'New',
	'Read',
	'In progress',
	'Completed'
]

assert allowedStatus.any {
	it.equalsIgnoreCase(updateStatus)
} :
	'FAILED: Status tidak valid. Pilihan: ' + allowedStatus

String selectedStatus = allowedStatus.find {
	it.equalsIgnoreCase(updateStatus)
}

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
	'feedbackMenu',
	"//a[(contains(translate(normalize-space(.),'${upper}','${lower}'),'feedback') and contains(translate(normalize-space(.),'${upper}','${lower}'),'reward')) or (contains(translate(@href,'${upper}','${lower}'),'feedback') and contains(translate(@href,'${upper}','${lower}'),'reward'))]"
)

TestObject dashboardTitle = makeObject(
	'dashboardTitle',
	"//h1[normalize-space()='Feedback & Reward']"
)

TestObject feedbackTab = makeObject(
	'feedbackTab',
	"//a[normalize-space()='Feedback']"
)

TestObject employeeTarget = makeObject(
	'employeeFeedbackTarget',
	"//p[normalize-space()='" + employeeId + "']"
)

TestObject feedbackDetailsHeading = makeObject(
	'feedbackDetailsHeading',
	"//h1[contains(translate(normalize-space(.),'${upper}','${lower}'),'feedback details')]"
)

TestObject statusDropdown = makeObject(
	'statusDropdown',
	"//*[self::button or @role='button'][normalize-space(.)='New']"
)

TestObject statusOption = makeObject(
	'statusOption',
	"//li[normalize-space(.)='" + selectedStatus + "']"
)

TestObject progressNoteInput = makeObject(
	'progressNoteInput',
	"//textarea[contains(translate(@placeholder,'${upper}','${lower}'),'progress note')]"
)

TestObject saveProgressButton = makeObject(
	'saveProgressButton',
	"//button[contains(translate(normalize-space(.),'${upper}','${lower}'),'save progress')]"
)

TestObject progressSavedNotification = makeObject(
	'progressSavedNotification',
	"//*[self::p or self::div or self::span][contains(translate(normalize-space(.),'${upper}','${lower}'),'progress saved')]"
)

String screenshotFolder = RunConfiguration.getReportFolder()

if (screenshotFolder == null || screenshotFolder.trim().isEmpty()) {
	screenshotFolder = 'Screenshots'
}

new File(screenshotFolder).mkdirs()

String loginScreenshot = screenshotFolder +
	'/TC_Kelola_Feedback_Positive_001_Login.png'

String dashboardScreenshot = screenshotFolder +
	'/TC_Kelola_Feedback_Positive_001_Dashboard.png'

String feedbackScreenshot = screenshotFolder +
	'/TC_Kelola_Feedback_Positive_001_Feedback.png'

String detailScreenshot = screenshotFolder +
	'/TC_Kelola_Feedback_Positive_001_Details.png'

String savedScreenshot = screenshotFolder +
	'/TC_Kelola_Feedback_Positive_001_Saved.png'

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
		feedbackTab,
		15
	)

	WebUI.click(feedbackTab)

	WebUI.waitForElementVisible(
		employeeTarget,
		25
	)

	WebUI.takeScreenshot(feedbackScreenshot)

	WebUI.scrollToElement(
		employeeTarget,
		10
	)

	WebUI.waitForElementClickable(
		employeeTarget,
		15
	)

	WebUI.click(employeeTarget)

	boolean detailTerbuka = WebUI.waitForElementVisible(
		feedbackDetailsHeading,
		20,
		FailureHandling.OPTIONAL
	)

	assert detailTerbuka :
		'FAILED: Halaman Feedback Details tidak terbuka untuk employee ' + employeeId

	WebUI.takeScreenshot(detailScreenshot)

	WebUI.waitForElementClickable(
		statusDropdown,
		15
	)

	WebUI.click(statusDropdown)

	WebUI.waitForElementClickable(
		statusOption,
		10
	)

	WebUI.click(statusOption)

	WebUI.waitForElementVisible(
		progressNoteInput,
		10
	)

	WebUI.setText(
		progressNoteInput,
		progressNote
	)

	WebUI.waitForElementClickable(
		saveProgressButton,
		15
	)

	WebUI.click(saveProgressButton)

	boolean progressBerhasil = WebUI.waitForElementVisible(
		progressSavedNotification,
		15,
		FailureHandling.OPTIONAL
	)

	assert progressBerhasil :
		'FAILED: Notifikasi Progress saved tidak ditemukan.'

	WebUI.takeScreenshot(savedScreenshot)

	println('PASSED: Login berhasil.')
	println('PASSED: Menu Feedback & Reward berhasil dibuka.')
	println('PASSED: Dashboard berhasil ditampilkan.')
	println('Dashboard title: ' + dashboardHeading)
	println('PASSED: Screenshot Dashboard berhasil diambil.')
	println('PASSED: Tab Feedback berhasil dibuka.')
	println('PASSED: Feedback employee ditemukan.')
	println('Employee ID: ' + employeeId)
	println('PASSED: Halaman Feedback Details berhasil dibuka.')
	println('PASSED: Follow-up status berhasil dipilih.')
	println('Status: ' + selectedStatus)
	println('PASSED: Progress note berhasil diisi.')
	println('PASSED: Progress berhasil disimpan.')
	println('Progress note: ' + progressNote)
	println('Screenshot login: ' + loginScreenshot)
	println('Screenshot dashboard: ' + dashboardScreenshot)
	println('Screenshot feedback: ' + feedbackScreenshot)
	println('Screenshot details: ' + detailScreenshot)
	println('Screenshot saved: ' + savedScreenshot)

} finally {

	WebUI.closeBrowser()

}
