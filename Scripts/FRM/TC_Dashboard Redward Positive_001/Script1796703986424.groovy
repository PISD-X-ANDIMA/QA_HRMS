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

String userEmail = binding.getVariable('email').toString().trim()
String userPassword = binding.getVariable('password').toString()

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

TestObject tabReward = makeObject(
	'tabRewardFRM',
	"(//main//*[" +
	"self::a or self::button or @role='tab'][" +
	"translate(normalize-space(.),'${upper}','${lower}')='reward' or " +
	"translate(normalize-space(.),'${upper}','${lower}')='rewards' or " +
	"translate(normalize-space(.),'${upper}','${lower}')='penghargaan'])[1]"
)

TestObject tabRewardFallback = makeObject(
	'tabRewardFallback',
	"(//*[self::a or self::button or @role='tab'][" +
	"translate(normalize-space(.),'${upper}','${lower}')='reward' or " +
	"translate(normalize-space(.),'${upper}','${lower}')='rewards' or " +
	"translate(normalize-space(.),'${upper}','${lower}')='penghargaan'])[1]"
)

TestObject judulReward = makeObject(
	'judulHalamanReward',
	"//main//*[self::h1 or self::h2 or self::h3 or self::h4][" +
	"(contains(translate(normalize-space(.),'${upper}','${lower}'),'reward') " +
	"or contains(translate(normalize-space(.),'${upper}','${lower}'),'penghargaan')) " +
	"and not(contains(translate(normalize-space(.),'${upper}','${lower}'),'feedback & reward'))]"
)

TestObject tombolHRMS = makeObject(
	'expandHRMS',
	"//button[normalize-space(.)='HRMS']"
)

TestObject tombolD3 = makeObject(
	'expandD3',
	"//button[normalize-space(.)='D3']"
)

def bacaKontenUtama = {

	return WebUI.executeJavaScript('''
		const root =
			document.querySelector('main') ||
			document.querySelector('[role="main"]') ||
			document.body;

		return (root.innerText || '')
			.replace(/\\s+/g, ' ')
			.trim();
	''', []).toString()
}

def bacaStatusReward = { String urlSebelum, String kontenSebelum ->

	return (Map) WebUI.executeJavaScript('''
		const urlSebelum = arguments[0];
		const kontenSebelum = arguments[1];

		const normal = value =>
			(value || '')
				.toLowerCase()
				.replace(/\\s+/g, ' ')
				.trim();

		const visible = element => {

			if (!element.getClientRects().length) {
				return false;
			}

			const style = getComputedStyle(element);

			return style.display !== 'none' &&
				   style.visibility !== 'hidden';
		};

		const root =
			document.querySelector('main') ||
			document.querySelector('[role="main"]') ||
			document.body;

		const targets = Array.from(
			document.querySelectorAll(
				'a,button,[role="tab"]'
			)
		).filter(visible)
		 .filter(element => {

			const text = normal(element.innerText);

			return text === 'reward' ||
				   text === 'rewards' ||
				   text === 'penghargaan';
		 });

		const target =
			targets.find(element => element.closest('main')) ||
			targets[0] ||
			null;

		let aktif = false;

		if (target) {

			const className =
				typeof target.className === 'string'
					? target.className
					: '';

			aktif =
				target.getAttribute('aria-selected') === 'true' ||
				target.getAttribute('aria-current') === 'page' ||
				target.getAttribute('data-state') === 'active' ||
				/(^|\\s)active(\\s|$)/i.test(className);
		}

		const headings = Array.from(
			root.querySelectorAll('h1,h2,h3,h4')
		).filter(visible);

		const rewardHeading = headings.find(element => {

			const text = normal(element.innerText);

			return (
				text.includes('reward') ||
				text.includes('penghargaan')
			) && !text.includes('feedback & reward');
		});

		const kontenSekarang =
			(root.innerText || '')
				.replace(/\\s+/g, ' ')
				.trim();

		const urlBerubah = location.href !== urlSebelum;

		const kontenBerubah =
			kontenSekarang !== kontenSebelum;

		return {
			tabDitemukan: target !== null,
			tabAktif: aktif,
			urlBerubah: urlBerubah,
			kontenBerubah: kontenBerubah,
			judulReward: rewardHeading
				? rewardHeading.innerText.trim()
				: '',
			urlAktual: location.href
		};
	''', [urlSebelum, kontenSebelum])
}

String screenshotFolder = RunConfiguration.getReportFolder()

if (screenshotFolder == null ||
	screenshotFolder.trim().isEmpty()) {

	screenshotFolder = 'Screenshots'
}

new File(screenshotFolder).mkdirs()

String loginScreenshot =
	screenshotFolder +
	'/TC_Dashboard_Reward_Positive_001_Login.png'

String rewardScreenshot =
	screenshotFolder +
	'/TC_Dashboard_Reward_Positive_001_Reward.png'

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

	WebUI.waitForElementClickable(
		menuFeedbackReward,
		25
	)

	WebUI.click(menuFeedbackReward)

	boolean halamanFRMTerbuka = WebUI.waitForElementVisible(
		judulFeedbackReward,
		25,
		FailureHandling.OPTIONAL
	)

	assert halamanFRMTerbuka :
		'FAILED: Halaman Feedback & Reward tidak terbuka.'

	String judulAwal = WebUI.getText(
		judulFeedbackReward
	).trim()

	WebUI.verifyMatch(
		judulAwal,
		'(?is).*feedback\\s*&?\\s*reward.*',
		true
	)

	boolean tabTersedia = WebUI.waitForElementVisible(
		tabReward,
		10,
		FailureHandling.OPTIONAL
	)

	TestObject rewardAktif = tabReward

	if (!tabTersedia) {

		tabTersedia = WebUI.waitForElementVisible(
			tabRewardFallback,
			10,
			FailureHandling.OPTIONAL
		)

		rewardAktif = tabRewardFallback
	}

	assert tabTersedia :
		'FAILED: Tab Reward pada halaman FRM tidak ditemukan.'

	String urlSebelum = WebUI.getUrl()

	String kontenSebelum = bacaKontenUtama()

	WebUI.scrollToElement(
		rewardAktif,
		10
	)

	WebUI.waitForElementClickable(
		rewardAktif,
		20
	)

	WebUI.click(rewardAktif)

	Map statusReward = [:]

	boolean rewardTerbuka = false

	for (int i = 0; i < 15; i++) {

		statusReward = bacaStatusReward(
			urlSebelum,
			kontenSebelum
		)

		if (
			statusReward.urlBerubah == true ||
			statusReward.tabAktif == true ||
			statusReward.kontenBerubah == true
		) {

			rewardTerbuka = true
			break
		}

		WebUI.delay(1)
	}

	assert rewardTerbuka :
		'FAILED: Tidak ditemukan bukti perubahan halaman ' +
		'atau status tab setelah Reward diklik. ' +
		'Status aktual: ' + statusReward

	boolean judulFRMTerlihat = WebUI.waitForElementVisible(
		judulFeedbackReward,
		15,
		FailureHandling.OPTIONAL
	)

	if (judulFRMTerlihat) {

		WebUI.scrollToElement(
			judulFeedbackReward,
			10
		)

	} else {

		boolean judulRewardTerlihat = WebUI.waitForElementVisible(
			judulReward,
			10,
			FailureHandling.OPTIONAL
		)

		assert judulRewardTerlihat :
			'FAILED: Judul halaman Reward tidak ditemukan.'

		WebUI.scrollToElement(
			judulReward,
			10
		)
	}

	WebUI.delay(3)

	WebUI.takeScreenshot(
		rewardScreenshot
	)

	assert new File(rewardScreenshot).isFile() :
		'FAILED: Screenshot Reward tidak tersimpan.'

	println('PASSED: Login berhasil.')

	println(
		'PASSED: Notifikasi Login berhasil ditampilkan.'
	)

	println(
		'PASSED: Halaman Feedback & Reward berhasil dibuka.'
	)

	println(
		'PASSED: Tab Reward berhasil diklik.'
	)

	println(
		'PASSED: Perubahan tampilan Reward terdeteksi.'
	)

	println(
		'Judul Reward: ' + statusReward.judulReward
	)

	println(
		'URL Reward: ' + statusReward.urlAktual
	)

	println(
		'Tab Reward aktif: ' + statusReward.tabAktif
	)

	println(
		'Konten berubah: ' + statusReward.kontenBerubah
	)

	println(
		'Screenshot login: ' + loginScreenshot
	)

	println(
		'Screenshot Reward: ' + rewardScreenshot
	)

} finally {

	WebUI.closeBrowser()

}
