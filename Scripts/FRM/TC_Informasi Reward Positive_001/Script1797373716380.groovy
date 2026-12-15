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

String rewardTitle = ''

if (binding.hasVariable('rewardTitle') &&
	binding.getVariable('rewardTitle') != null) {

	rewardTitle = binding.getVariable('rewardTitle').toString().trim()
}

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

TestObject loginNotification = makeObject(
	'loginNotification',
	"//*[self::div or self::p or self::span][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'login berhasil') or " +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'login successful') or " +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'logged in successfully')]"
)

TestObject feedbackRewardMenu = makeObject(
	'feedbackRewardMenu',
	"//a[" +
	"(contains(translate(normalize-space(.),'${upper}','${lower}'),'feedback') and " +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'reward')) or " +
	"(contains(translate(@href,'${upper}','${lower}'),'feedback') and " +
	"contains(translate(@href,'${upper}','${lower}'),'reward'))]"
)

TestObject dashboardTitle = makeObject(
	'dashboardTitle',
	"//*[self::h1 or self::h2 or self::h3][" +
	"normalize-space()='Feedback & Reward']"
)

TestObject rewardTab = makeObject(
	'rewardTab',
	"//a[normalize-space()='Reward'] | //button[normalize-space()='Reward']"
)

String rewardRowXPath

if (!rewardTitle.isEmpty()) {

	rewardRowXPath =
		"(//tr[@aria-label and " +
		".//p[normalize-space()='" + employeeId + "'] and " +
		"contains(normalize-space(.),'" + rewardTitle + "')])[1]"

} else {

	rewardRowXPath =
		"(//tr[@aria-label and " +
		".//p[normalize-space()='" + employeeId + "']])[1]"
}

TestObject employeeRewardRow = makeObject(
	'employeeRewardRow',
	rewardRowXPath
)

TestObject rewardDetailsHeading = makeObject(
	'rewardDetailsHeading',
	"//*[self::h1 or self::h2 or self::h3][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'recognition details') or " +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'reward details')]"
)

String screenshotFolder = RunConfiguration.getReportFolder()

if (screenshotFolder == null ||
	screenshotFolder.trim().isEmpty()) {

	screenshotFolder = 'Screenshots'
}

new File(screenshotFolder).mkdirs()

String loginScreenshot =
	screenshotFolder +
	'/TC_Informasi_Reward_Positive_001_Login.png'

String dashboardScreenshot =
	screenshotFolder +
	'/TC_Informasi_Reward_Positive_001_Dashboard.png'

String rewardScreenshot =
	screenshotFolder +
	'/TC_Informasi_Reward_Positive_001_Reward.png'

String detailScreenshot =
	screenshotFolder +
	'/TC_Informasi_Reward_Positive_001_Detail.png'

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

	assert new File(loginScreenshot).isFile() :
		'FAILED: Screenshot login tidak tersimpan.'

	boolean menuTersedia = WebUI.waitForElementVisible(
		feedbackRewardMenu,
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
		feedbackRewardMenu,
		20
	)

	WebUI.click(feedbackRewardMenu)

	boolean dashboardTersedia = WebUI.waitForElementVisible(
		dashboardTitle,
		20,
		FailureHandling.OPTIONAL
	)

	assert dashboardTersedia :
		'FAILED: Dashboard Feedback & Reward tidak ditemukan.'

	String dashboardHeading = WebUI.getText(
		dashboardTitle
	).trim()

	assert dashboardHeading == 'Feedback & Reward' :
		'FAILED: Judul dashboard tidak sesuai. Aktual: ' +
		dashboardHeading

	WebUI.takeScreenshot(dashboardScreenshot)

	assert new File(dashboardScreenshot).isFile() :
		'FAILED: Screenshot dashboard tidak tersimpan.'

	WebUI.waitForElementClickable(
		rewardTab,
		20
	)

	WebUI.click(rewardTab)

	boolean rewardDitemukan = WebUI.waitForElementVisible(
		employeeRewardRow,
		20,
		FailureHandling.OPTIONAL
	)

	assert rewardDitemukan :
		'FAILED: Reward tidak ditemukan untuk Employee ID: ' +
		employeeId +
		(rewardTitle.isEmpty() ? '' : ' dengan judul: ' + rewardTitle)

	WebUI.takeScreenshot(rewardScreenshot)

	assert new File(rewardScreenshot).isFile() :
		'FAILED: Screenshot daftar Reward tidak tersimpan.'

	WebUI.scrollToElement(
		employeeRewardRow,
		10
	)

	WebUI.waitForElementClickable(
		employeeRewardRow,
		20
	)

	String urlSebelumKlik = WebUI.getUrl()

	WebUI.click(employeeRewardRow)

	boolean urlBerubah = WebUI.waitForCondition(
		{
			String urlSekarang = WebUI.getUrl()
			return urlSekarang != urlSebelumKlik
		},
		15,
		FailureHandling.OPTIONAL
	)

	String currentUrl = WebUI.getUrl()

	boolean detailTerbuka = WebUI.waitForElementVisible(
		rewardDetailsHeading,
		15,
		FailureHandling.OPTIONAL
	)

	assert urlBerubah || detailTerbuka :
		'FAILED: Klik Reward tidak membuka halaman detail. URL aktual: ' +
		currentUrl

	assert detailTerbuka :
		'FAILED: Heading Recognition details atau Reward details tidak ditemukan. URL aktual: ' +
		currentUrl

	String detailHeading = WebUI.getText(
		rewardDetailsHeading
	).trim()

	WebUI.takeScreenshot(detailScreenshot)

	assert new File(detailScreenshot).isFile() :
		'FAILED: Screenshot detail Reward tidak tersimpan.'

	WebUI.delay(2)

	println('PASSED: Login berhasil.')
	println('PASSED: Menu Feedback & Reward berhasil dibuka.')
	println('PASSED: Dashboard berhasil ditampilkan.')
	println('Dashboard title: ' + dashboardHeading)
	println('PASSED: Tab Reward berhasil dibuka.')
	println('PASSED: Data Reward ditemukan.')
	println('Employee ID: ' + employeeId)

	if (!rewardTitle.isEmpty()) {
		println('Reward title: ' + rewardTitle)
	} else {
		println('Reward title: Reward pertama milik Employee yang ditemukan.')
	}

	println('PASSED: Detail Reward berhasil dibuka.')
	println('Detail heading: ' + detailHeading)
	println('Detail URL: ' + currentUrl)

	println('Screenshot login: ' + loginScreenshot)
	println('Screenshot dashboard: ' + dashboardScreenshot)
	println('Screenshot Reward: ' + rewardScreenshot)
	println('Screenshot detail: ' + detailScreenshot)

} finally {

	WebUI.closeBrowser()
}