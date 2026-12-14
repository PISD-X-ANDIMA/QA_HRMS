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
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'login') or " +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'masuk')]"
)

TestObject notifikasiLogin = makeObject(
	'notifikasiLoginBerhasil',
	"//*[self::div or self::p or self::span][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'login berhasil')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'login successful')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'logged in successfully')]"
)

TestObject menuDashboard = makeObject(
	'menuAttendanceProductivity',
	"//a[" +
	"contains(@href,'attendance-productivity') or " +
	"(contains(translate(normalize-space(.),'${upper}','${lower}'),'attendance')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'productivity'))" +
	" or (contains(translate(normalize-space(.),'${upper}','${lower}'),'presensi')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'produktivitas'))]"
)

TestObject judulDashboard = makeObject(
	'judulAttendanceProductivity',
	"//h1[" +
	"(contains(translate(normalize-space(.),'${upper}','${lower}'),'attendance')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'productivity'))" +
	" or (contains(translate(normalize-space(.),'${upper}','${lower}'),'presensi')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'produktivitas'))]"
)

String screenshotFolder = RunConfiguration.getReportFolder()

if (screenshotFolder == null ||
	screenshotFolder.trim().isEmpty()) {

	screenshotFolder = 'Screenshots'
}

new File(screenshotFolder).mkdirs()

String loginScreenshot =
	screenshotFolder +
	'/TC_APD_Lihat_Dashboard_001_Login.png'

String dashboardScreenshot =
	screenshotFolder +
	'/TC_APD_Lihat_Dashboard_Positive_001.png'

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
		'FAILED: Notifikasi Login berhasil tidak ditemukan.'

	WebUI.takeScreenshot(loginScreenshot)

	assert new File(loginScreenshot).isFile() :
		'FAILED: Screenshot notifikasi login tidak tersimpan.'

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

	WebUI.waitForElementVisible(
		menuDashboard,
		25
	)

	WebUI.waitForElementClickable(
		menuDashboard,
		25
	)

	WebUI.click(menuDashboard)

	boolean dashboardTerbuka = WebUI.waitForElementVisible(
		judulDashboard,
		25,
		FailureHandling.OPTIONAL
	)

	assert dashboardTerbuka :
		'FAILED: Halaman Attendance & Productivity tidak ditemukan. ' +
		'URL aktual: ' + WebUI.getUrl()

	assert WebUI.getUrl().contains(
		'/attendance-productivity'
	) :
		'FAILED: URL dashboard tidak sesuai.'

	String actualTitle = WebUI.getText(
		judulDashboard
	).trim()

	WebUI.verifyMatch(
		actualTitle,
		'(?is).*(attendance\\s*&?\\s*productivity|presensi\\s*&?\\s*produktivitas).*',
		true
	)

	WebUI.verifyElementVisible(
		judulDashboard
	)

	WebUI.scrollToElement(
		judulDashboard,
		10
	)

	WebUI.delay(3)

	WebUI.takeScreenshot(
		dashboardScreenshot
	)

	assert new File(dashboardScreenshot).isFile() :
		'FAILED: Screenshot dashboard tidak tersimpan.'

	println('PASSED: Login berhasil.')

	println(
		'PASSED: Notifikasi Login berhasil ditampilkan.'
	)

	println(
		'Screenshot login: ' + loginScreenshot
	)

	println(
		'PASSED: Dashboard Attendance & Productivity berhasil dibuka.'
	)

	println(
		'Judul dashboard: ' + actualTitle
	)

	println(
		'PASSED: Dashboard ditunggu selama 3 detik.'
	)

	println(
		'Screenshot dashboard: ' + dashboardScreenshot
	)

} finally {

	WebUI.closeBrowser()

}
