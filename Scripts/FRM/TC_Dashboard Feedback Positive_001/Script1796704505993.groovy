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

TestObject tabFeedback = makeObject(
	'tabFeedbackFRM',
	"(//main//*[" +
	"self::a or self::button or @role='tab'][" +
	"translate(normalize-space(.),'${upper}','${lower}')='feedback' or " +
	"translate(normalize-space(.),'${upper}','${lower}')='umpan balik'])[1]"
)

TestObject tabFeedbackFallback = makeObject(
	'tabFeedbackFallback',
	"(//*[self::a or self::button or @role='tab'][" +
	"translate(normalize-space(.),'${upper}','${lower}')='feedback' or " +
	"translate(normalize-space(.),'${upper}','${lower}')='umpan balik'])[1]"
)

TestObject judulKontenFeedback = makeObject(
	'judulKontenFeedback',
	"(//main//*[self::h1 or self::h2 or self::h3 or self::h4][" +
	"(contains(translate(normalize-space(.),'${upper}','${lower}'),'feedback') or " +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'umpan balik')) " +
	"and not(contains(translate(normalize-space(.),'${upper}','${lower}'),'feedback & reward'))])[1]"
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

def bacaStatusFeedback = { String urlSebelum, String kontenSebelum ->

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

			return text === 'feedback' ||
				   text === 'umpan balik';
		 });

		const target =
			targets.find(element =>
				element.closest('main')
			) ||
			targets[0] ||
			null;

		let tabAktif = false;

		if (target) {

			const className =
				typeof target.className === 'string'
					? target.className
					: '';

			tabAktif =
				target.getAttribute('aria-selected') === 'true' ||
				target.getAttribute('aria-current') === 'page' ||
				target.getAttribute('data-state') === 'active' ||
				/(^|\\s)active(\\s|$)/i.test(className);
		}

		const headings = Array.from(
			root.querySelectorAll('h1,h2,h3,h4')
		).filter(visible);

		const feedbackHeading = headings.find(element => {

			const text = normal(element.innerText);

			return (
				text.includes('feedback') ||
				text.includes('umpan balik')
			) &&
			!text.includes('feedback & reward');
		});

		const kontenSekarang =
			(root.innerText || '')
				.replace(/\\s+/g, ' ')
				.trim();

		const urlBerubah =
			location.href !== urlSebelum;

		const kontenBerubah =
			kontenSekarang !== kontenSebelum;

		const urlFeedback =
			/feedback|umpan-balik/i.test(
				location.pathname
			);

		const panelFeedback = Array.from(
			root.querySelectorAll(
				'[role="tabpanel"]'
			)
		).some(panel =>
			visible(panel) &&
			/feedback|umpan balik/i.test(
				panel.innerText || ''
			)
		);

		return {
			tabDitemukan: target !== null,
			tabAktif: tabAktif,
			urlBerubah: urlBerubah,
			urlFeedback: urlFeedback,
			kontenBerubah: kontenBerubah,
			judulFeedback: feedbackHeading
				? feedbackHeading.innerText.trim()
				: '',
			panelFeedback: panelFeedback,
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
	'/TC_Lihat_Dashboard_Feedback_Positive_001_Login.png'

String feedbackScreenshot =
	screenshotFolder +
	'/TC_Lihat_Dashboard_Feedback_Positive_001_Feedback.png'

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

	WebUI.takeScreenshot(
		loginScreenshot
	)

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
		tabFeedback,
		10,
		FailureHandling.OPTIONAL
	)

	TestObject feedbackAktif = tabFeedback

	if (!tabTersedia) {

		tabTersedia = WebUI.waitForElementVisible(
			tabFeedbackFallback,
			10,
			FailureHandling.OPTIONAL
		)

		feedbackAktif = tabFeedbackFallback
	}

	assert tabTersedia :
		'FAILED: Tab Feedback pada halaman FRM tidak ditemukan.'

	String urlSebelum = WebUI.getUrl()

	String kontenSebelum = bacaKontenUtama()

	WebUI.scrollToElement(
		feedbackAktif,
		10
	)

	WebUI.waitForElementClickable(
		feedbackAktif,
		20
	)

	WebUI.click(feedbackAktif)

	Map statusFeedback = [:]

	boolean feedbackTerbuka = false

	for (int i = 0; i < 15; i++) {

		statusFeedback = bacaStatusFeedback(
			urlSebelum,
			kontenSebelum
		)

		boolean navigasiFeedback =
			statusFeedback.urlBerubah == true &&
			statusFeedback.urlFeedback == true

		boolean kontenFeedback =
			statusFeedback.kontenBerubah == true &&
			(
				statusFeedback.judulFeedback
					.toString()
					.trim()
					.length() > 0 ||
				statusFeedback.panelFeedback == true
			)

		if (
			statusFeedback.tabAktif == true ||
			navigasiFeedback ||
			kontenFeedback
		) {
			feedbackTerbuka = true
			break
		}

		WebUI.delay(1)
	}

	assert feedbackTerbuka :
		'FAILED: Tidak ditemukan bukti bahwa tab ' +
		'Feedback berhasil ditampilkan. ' +
		'Status aktual: ' + statusFeedback

	boolean judulFeedbackTerlihat =
		WebUI.waitForElementVisible(
			judulKontenFeedback,
			5,
			FailureHandling.OPTIONAL
		)

	if (judulFeedbackTerlihat) {

		WebUI.scrollToElement(
			judulKontenFeedback,
			10
		)

	} else {

		WebUI.scrollToElement(
			judulFeedbackReward,
			10
		)
	}

	WebUI.delay(3)

	WebUI.takeScreenshot(
		feedbackScreenshot
	)

	assert new File(feedbackScreenshot).isFile() :
		'FAILED: Screenshot Feedback tidak tersimpan.'

	println('PASSED: Login berhasil.')

	println(
		'PASSED: Notifikasi Login berhasil ditampilkan.'
	)

	println(
		'PASSED: Halaman Feedback & Reward berhasil dibuka.'
	)

	println(
		'PASSED: Tab Feedback berhasil diklik.'
	)

	println(
		'PASSED: Tampilan Feedback berhasil diverifikasi.'
	)

	println(
		'Judul Feedback: ' + statusFeedback.judulFeedback
	)

	println(
		'URL Feedback: ' + statusFeedback.urlAktual
	)

	println(
		'Tab Feedback aktif: ' + statusFeedback.tabAktif
	)

	println(
		'Konten berubah: ' + statusFeedback.kontenBerubah
	)

	println(
		'Screenshot login: ' + loginScreenshot
	)

	println(
		'Screenshot Feedback: ' + feedbackScreenshot
	)

} finally {

	WebUI.closeBrowser()

}
