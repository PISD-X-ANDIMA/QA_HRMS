import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import org.openqa.selenium.WebElement
import java.io.File

String baseUrl = 'https://andima-hrms-d3-week-4-w234.vercel.app/'

String targetEmployeeId = 'DIR-GEN-001'
String targetEmployeeName = 'Louisa Wedaring Tyas'
String expectedStatus = 'UNDER 7 HOURS'

assert binding.hasVariable('email') :
	'FAILED: Tambahkan variabel email pada tab Variables.'

assert binding.hasVariable('password') :
	'FAILED: Tambahkan variabel password pada tab Variables.'

String userEmail = binding.getVariable('email').toString().trim()
String userPassword = binding.getVariable('password').toString()

assert !userEmail.isEmpty() :
	'FAILED: Email tidak boleh kosong.'

assert !userPassword.isEmpty() :
	'FAILED: Password tidak boleh kosong.'

String upper = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
String lower = 'abcdefghijklmnopqrstuvwxyz'

def makeObject = { String id, String xpath ->
	TestObject obj = new TestObject(id)
	obj.addProperty('xpath', ConditionType.EQUALS, xpath)
	return obj
}

def normalisasi = { String teks ->
	return (teks ?: '')
		.toLowerCase()
		.replaceAll(/\s+/, ' ')
		.trim()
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
	'judulDashboard',
	"//h1[" +
	"(contains(translate(normalize-space(.),'${upper}','${lower}'),'attendance') " +
	"and contains(translate(normalize-space(.),'${upper}','${lower}'),'productivity')) or " +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'produktivitas')]"
)

TestObject searchInput = makeObject(
	'searchPegawai',
	"//input[" +
	"contains(translate(@placeholder,'${upper}','${lower}'),'search by name') or " +
	"contains(translate(@placeholder,'${upper}','${lower}'),'employee id') or " +
	"contains(translate(@placeholder,'${upper}','${lower}'),'cari nama')]"
)

TestObject barisPegawai = makeObject(
	'barisPegawaiTarget',
	"//tr[.//td[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}')," +
	"'${targetEmployeeId.toLowerCase()}')]]"
)

TestObject selPegawai = makeObject(
	'selPegawaiTarget',
	"//tr[.//td[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}')," +
	"'${targetEmployeeId.toLowerCase()}')]]/td[1]"
)

TestObject panelProduktivitas = makeObject(
	'panelProductivityInformation',
	"//*[self::h2 or self::h3 or self::h4 or self::p or self::span or self::div][" +
	"translate(normalize-space(.),'${upper}','${lower}')='productivity information' or " +
	"translate(normalize-space(.),'${upper}','${lower}')='informasi produktivitas']"
)

def bacaInformasiProduktivitas = {

	return (Map) WebUI.executeJavaScript('''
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

		const headings = Array.from(
			document.querySelectorAll(
				'h2,h3,h4,h5,p,span,div'
			)
		).filter(visible)
		 .filter(element => {

			const text = normal(element.textContent);

			return text === 'productivity information' ||
				   text === 'informasi produktivitas';
		 });

		for (const heading of headings) {

			let node = heading.parentElement;

			for (let depth = 0; depth < 8 && node; depth++) {

				const text = (
					node.innerText || ''
				).replace(/\\s+/g, ' ').trim();

				if (text.length > 3000) {
					break;
				}

				const badges = Array.from(
					node.querySelectorAll(
						'span,p,div,strong'
					)
				).filter(visible);

				const status = badges.find(element => {

					const value = normal(element.textContent);

					return value === 'under 7 hours' ||
						   value === 'di bawah 7 jam' ||
						   value === 'kurang dari 7 jam';
				});

				if (status) {
					return {
						panelFound: true,
						statusFound: true,
						status: (
							status.innerText ||
							status.textContent ||
							''
						).trim(),
						detail: text
					};
				}

				node = node.parentElement;
			}
		}

		return {
			panelFound: headings.length > 0,
			statusFound: false,
			status: '',
			detail: ''
		};
	''', [])
}

String screenshotFolder = RunConfiguration.getReportFolder()

if (!screenshotFolder ||
	screenshotFolder.trim().isEmpty()) {
	screenshotFolder = 'Screenshots'
}

new File(screenshotFolder).mkdirs()

String screenshotDashboard =
	screenshotFolder +
	'/TC_APD_Tinjau_Informasi_001_Dashboard.png'

String screenshotDetail =
	screenshotFolder +
	'/TC_APD_Tinjau_Informasi_001_Detail.png'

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

		if (WebUI.waitForElementClickable(
			tombolHRMS, 3, FailureHandling.OPTIONAL
		)) {
			WebUI.click(tombolHRMS)
		}

		TestObject tombolD3 = makeObject(
			'expandD3',
			"//button[normalize-space(.)='D3']"
		)

		if (WebUI.waitForElementClickable(
			tombolD3, 3, FailureHandling.OPTIONAL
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
		'FAILED: Halaman Attendance & Productivity tidak terbuka.'

	WebUI.verifyElementVisible(judulDashboard)

	WebUI.scrollToElement(judulDashboard, 10)

	WebUI.delay(3)

	WebUI.takeScreenshot(screenshotDashboard)

	assert new File(screenshotDashboard).isFile() :
		'FAILED: Screenshot dashboard tidak tersimpan.'

	boolean pegawaiDitemukan = WebUI.waitForElementVisible(
		barisPegawai,
		8,
		FailureHandling.OPTIONAL
	)

	if (!pegawaiDitemukan) {

		WebUI.waitForElementVisible(searchInput, 20)

		WebUI.setText(searchInput, targetEmployeeId)

		WebUI.verifyElementAttributeValue(
			searchInput,
			'value',
			targetEmployeeId,
			10
		)

		pegawaiDitemukan = WebUI.waitForElementVisible(
			barisPegawai,
			20,
			FailureHandling.OPTIONAL
		)
	}

	assert pegawaiDitemukan :
		'FAILED: Pegawai ' + targetEmployeeName +
		' (' + targetEmployeeId +
		') tidak ditemukan pada tabel.'

	String teksPegawai = WebUI.getText(barisPegawai).trim()

	assert normalisasi(teksPegawai).contains(
		normalisasi(targetEmployeeName)
	) :
		'FAILED: Nama pegawai tidak sesuai. ' +
		'Data aktual: ' + teksPegawai

	assert teksPegawai.toUpperCase().contains(
		targetEmployeeId.toUpperCase()
	) :
		'FAILED: Employee ID tidak sesuai.'

	WebUI.scrollToElement(selPegawai, 15)

	WebUI.waitForElementClickable(selPegawai, 20)
	WebUI.click(selPegawai)

	boolean panelTerbuka = WebUI.waitForElementVisible(
		panelProduktivitas,
		20,
		FailureHandling.OPTIONAL
	)

	assert panelTerbuka :
		'FAILED: Panel Productivity information tidak ditemukan.'

	Map informasi = [:]
	boolean statusDitemukan = false

	for (int i = 0; i < 20; i++) {

		informasi = bacaInformasiProduktivitas()

		if (
			informasi.panelFound == true &&
			informasi.statusFound == true
		) {
			statusDitemukan = true
			break
		}

		WebUI.delay(1)
	}

	assert statusDitemukan :
		'FAILED: Status UNDER 7 HOURS tidak ditemukan ' +
		'pada panel Productivity information. ' +
		'Informasi aktual: ' + informasi

	String statusAktual = (
		informasi.status ?: ''
	).toString().trim()

	assert normalisasi(statusAktual) in [
		'under 7 hours',
		'di bawah 7 jam',
		'kurang dari 7 jam'
	] :
		'FAILED: Status produktivitas tidak sesuai.'

	WebUI.scrollToElement(panelProduktivitas, 15)

	WebUI.verifyElementVisible(panelProduktivitas)

	WebUI.delay(6)

	WebUI.takeScreenshot(screenshotDetail)

	assert new File(screenshotDetail).isFile() :
		'FAILED: Screenshot detail tidak tersimpan.'

	println('PASSED: Login berhasil.')
	println('PASSED: Dashboard Attendance & Productivity terbuka.')
	println('PASSED: Informasi pegawai ditemukan.')
	println('Employee ID: ' + targetEmployeeId)
	println('Nama pegawai: ' + targetEmployeeName)
	println('PASSED: Panel Productivity information terlihat.')
	println('PASSED: Status ' + expectedStatus + ' ditemukan.')
	println('Status aktual: ' + statusAktual)
	println('Screenshot dashboard: ' + screenshotDashboard)
	println('Screenshot detail: ' + screenshotDetail)

} finally {

	WebUI.closeBrowser()

}
