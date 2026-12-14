import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

String baseUrl = 'https://andima-hrms-d3-week-4-w234.vercel.app/'

String targetSearch = search.toString().trim()
String expectedName = 'Abimanyu Wijaya'
String expectedId = 'HCC-HR-MGR-003'

String upper = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
String lower = 'abcdefghijklmnopqrstuvwxyz'

assert targetSearch.length() == 2 :
	'FAILED: Variabel search harus berisi tepat 2 karakter.'

assert expectedName.toLowerCase().contains(
	targetSearch.toLowerCase()
) :
	'FAILED: Input search tidak sesuai dengan target Abimanyu Wijaya.'

def makeObject = { String id, String xpath ->
	TestObject obj = new TestObject(id)
	obj.addProperty('xpath', ConditionType.EQUALS, xpath)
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

TestObject loginButton = findTestObject(
	'EMP_D3/Page_Login  ANDIMA HRMS/button_LOGIN'
)

TestObject menuRiwayat = makeObject(
	'menuRiwayatPresensi',
	"//a[" +
	"(contains(translate(normalize-space(.),'${upper}','${lower}'),'attendance history')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'correction'))" +
	" or (contains(translate(normalize-space(.),'${upper}','${lower}'),'riwayat')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'presensi'))]"
)

TestObject judulRiwayat = makeObject(
	'judulAttendanceHistory',
	"//h1[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'attendance')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'correction')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'riwayat presensi')]"
)

TestObject searchInput = makeObject(
	'inputSearchAHC',
	"//input[" +
	"contains(translate(@placeholder,'${upper}','${lower}'),'search by name')" +
	" or contains(translate(@placeholder,'${upper}','${lower}'),'employee id')" +
	" or contains(translate(@placeholder,'${upper}','${lower}'),'cari nama')]"
)

TestObject hasilAbimanyu = makeObject(
	'hasilAbimanyu',
	"//tr[" +
	".//*[translate(normalize-space(.),'${upper}','${lower}')='abimanyu wijaya']" +
	" and contains(normalize-space(.),'${expectedId}')]"
)

TestObject judulDetail = makeObject(
	'judulDetailPresensi',
	"//*[normalize-space(.)='Attendance details & audit'" +
	" or normalize-space(.)='Detail presensi & audit']"
)

WebUI.openBrowser('')
WebUI.maximizeWindow()
WebUI.navigateToUrl(baseUrl)

WebUI.waitForElementVisible(emailInput, 20)
WebUI.setText(emailInput, email.toString())

WebUI.waitForElementVisible(passwordInput, 20)
WebUI.setMaskedText(passwordInput, password.toString())

WebUI.waitForElementClickable(loginButton, 20)
WebUI.click(loginButton)

boolean menuDitemukan = WebUI.waitForElementVisible(
	menuRiwayat,
	12,
	FailureHandling.OPTIONAL
)

if (!menuDitemukan) {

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

WebUI.waitForElementClickable(menuRiwayat, 20)
WebUI.click(menuRiwayat)

WebUI.waitForElementVisible(judulRiwayat, 25)

WebUI.verifyMatch(
	WebUI.getText(judulRiwayat).trim(),
	'(?is).*attendance.*correction.*|.*riwayat.*presensi.*',
	true
)

WebUI.waitForElementVisible(searchInput, 20)
WebUI.waitForElementClickable(searchInput, 20)

WebUI.setText(searchInput, targetSearch)

WebUI.verifyElementAttributeValue(
	searchInput,
	'value',
	targetSearch,
	10
)

WebUI.comment(
	'Input pencarian: ' + targetSearch
)

boolean hasilDitemukan = WebUI.waitForElementVisible(
	hasilAbimanyu,
	20,
	FailureHandling.OPTIONAL
)

assert hasilDitemukan :
	'FAILED: Abimanyu Wijaya tidak ditemukan ' +
	'setelah pencarian "' + targetSearch + '".'

String teksHasil = WebUI.getText(
	hasilAbimanyu
).trim()

assert teksHasil.contains(expectedName) :
	'FAILED: Nama hasil pencarian tidak sesuai.'

assert teksHasil.contains(expectedId) :
	'FAILED: Employee ID hasil pencarian tidak sesuai.'

WebUI.comment(
	'Hasil pencarian ditemukan: ' + teksHasil
)

List<String> hasilBaris = []

for (int i = 0; i < 10; i++) {

	def data = WebUI.executeJavaScript('''
		return Array.from(
			document.querySelectorAll('tbody tr')
		)
		.filter(row =>
			row.getClientRects().length > 0
		)
		.map(row =>
			(row.innerText || '')
				.replace(/\\s+/g, ' ')
				.trim()
		)
		.filter(Boolean);
	''', [])

	hasilBaris = data instanceof List ?
		(List<String>) data : []

	if (!hasilBaris.isEmpty()) {
		break
	}

	WebUI.delay(1)
}

assert !hasilBaris.isEmpty() :
	'FAILED: Tabel hasil pencarian kosong.'

assert hasilBaris.every { String baris ->
	baris.toLowerCase().contains(
		targetSearch.toLowerCase()
	)
} :
	'FAILED: Masih ada hasil pencarian ' +
	'yang tidak sesuai dengan "' +
	targetSearch + '".'

WebUI.comment(
	'PASSED: Hasil pencarian sesuai dengan input.'
)

WebUI.scrollToElement(hasilAbimanyu, 10)
WebUI.waitForElementClickable(hasilAbimanyu, 15)

WebUI.click(hasilAbimanyu)

boolean detailTerbuka = WebUI.waitForElementVisible(
	judulDetail,
	20,
	FailureHandling.OPTIONAL
)

assert detailTerbuka :
	'FAILED: Panel Attendance details & audit tidak terbuka.'

String detailAktual = ''

for (int i = 0; i < 15; i++) {

	detailAktual = (
		WebUI.executeJavaScript('''
			const nama = arguments[0];
			const id = arguments[1];

			const judul = Array.from(
				document.querySelectorAll(
					'h2,h3,h4,div,p,span'
				)
			).find(el => {
				const text = (
					el.innerText || ''
				).trim();

				return (
					text === 'Attendance details & audit' ||
					text === 'Detail presensi & audit'
				);
			});

			if (!judul) return '';

			let node = judul.parentElement;

			for (let i = 0; i < 8 && node; i++) {

				const text = (
					node.innerText || ''
				).trim();

				if (
					text.length <= 2500 &&
					text.includes(nama) &&
					text.includes(id) &&
					(
						text.includes('Original log data') ||
						text.includes('Data log asli')
					)
				) {
					return text;
				}

				node = node.parentElement;
			}

			return '';
		''', [expectedName, expectedId]) ?: ''
	).toString()

	if (!detailAktual.isEmpty()) {
		break
	}

	WebUI.delay(1)
}

assert !detailAktual.isEmpty() :
	'FAILED: Detail presensi Abimanyu Wijaya ' +
	'tidak ditemukan atau tidak sesuai.'

assert detailAktual.contains(expectedName) :
	'FAILED: Nama pada detail presensi tidak sesuai.'

assert detailAktual.contains(expectedId) :
	'FAILED: Employee ID pada detail presensi tidak sesuai.'

WebUI.comment(
	'PASSED: Detail presensi Abimanyu Wijaya berhasil dibuka.'
)

WebUI.comment(
	'Employee ID: ' + expectedId
)

WebUI.comment(
	'Detail aktual: ' + detailAktual.take(500)
)

String namaFile =
	'TC_AHC_Search_Positive_002_' +
	targetSearch.replaceAll('[^a-zA-Z0-9]', '_') +
	'.png'

String lokasiScreenshot =
	RunConfiguration.getReportFolder() +
	'/' + namaFile

WebUI.delay(1)

WebUI.takeScreenshot(lokasiScreenshot)

WebUI.comment(
	'PASSED: Screenshot hasil pencarian dan detail berhasil diambil.'
)

WebUI.comment(
	'Lokasi bukti: ' + lokasiScreenshot
)

WebUI.closeBrowser()
