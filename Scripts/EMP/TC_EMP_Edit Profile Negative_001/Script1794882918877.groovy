import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import org.openqa.selenium.WebElement
import org.openqa.selenium.support.ui.Select

String baseUrl = 'https://andima-hrms-d3-week-4-w234.vercel.app/'

String upper = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
String lower = 'abcdefghijklmnopqrstuvwxyz'

def makeObject = { String id, String xpath ->
	TestObject obj = new TestObject(id)
	obj.addProperty('xpath', ConditionType.EQUALS, xpath)
	return obj
}

def normalisasi = { String value ->
	return (value ?: '')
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

WebUI.openBrowser('')
WebUI.maximizeWindow()
WebUI.navigateToUrl(baseUrl)

WebUI.waitForElementVisible(emailInput, 15)
WebUI.setText(emailInput, email.toString())

WebUI.waitForElementVisible(passwordInput, 15)
WebUI.setMaskedText(passwordInput, password.toString())

TestObject loginButton = findTestObject(
	'EMP_D3/Page_Login  ANDIMA HRMS/button_LOGIN'
)

WebUI.waitForElementClickable(loginButton, 15)
WebUI.click(loginButton)

TestObject menuProfil = findTestObject(
	'EMP_D3/Page_Presensi Biometrik Wajah  ANDIMA HRMS/span_Manajemen Profil Karyawan'
)

WebUI.waitForElementClickable(menuProfil, 25)
WebUI.click(menuProfil)

TestObject judulDirektori = makeObject(
	'judulDirektori',
	"//*[self::h1 or self::h2][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'direktori pegawai')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'employee directory')]"
)

WebUI.waitForElementVisible(judulDirektori, 20)

TestObject linkProfil = makeObject(
	'linkProfilPegawai',
	"//a[contains(@href,'/employees/') " +
	"and not(contains(@href,'/edit')) " +
	"and not(contains(@href,'/status'))]"
)

List<WebElement> links = []

for (int i = 0; i < 15; i++) {

	List<WebElement> candidates =
		WebUI.findWebElements(linkProfil, 2) ?: []

	links = candidates.findAll { WebElement el ->
		try {
			String href = el.getAttribute('href') ?: ''
			String path = new URI(href).getPath()

			return el.isDisplayed() &&
				el.isEnabled() &&
				path.matches('/employees/[^/]+/?')
		} catch (Exception ignored) {
			return false
		}
	}

	if (!links.isEmpty()) {
		break
	}

	WebUI.delay(1)
}

assert !links.isEmpty() :
	'FAILED: Tidak ditemukan tautan profil pegawai pada Direktori Pegawai.'

WebElement selectedLink = links.find { WebElement el ->
	String label = normalisasi(el.getText())

	return label.contains('lihat profil') ||
		label.contains('view profile')
}

if (selectedLink == null) {
	selectedLink = links.first()
}

String targetUrl = selectedLink.getAttribute('href')

assert targetUrl != null && !targetUrl.isEmpty() :
	'FAILED: URL profil pegawai tidak ditemukan.'

WebUI.comment(
	'Profil pegawai yang dibuka: ' + targetUrl
)

WebUI.executeJavaScript(
	"arguments[0].scrollIntoView({block:'center'});",
	[selectedLink]
)

boolean clicked = false

try {
	selectedLink.click()
	clicked = true
} catch (Exception clickError) {

	WebUI.comment(
		'Klik standar terhalang. Mencoba klik tautan melalui JavaScript.'
	)

	clicked = (Boolean) WebUI.executeJavaScript('''
		const target = arguments[0];

		const link = Array.from(
			document.querySelectorAll('a[href]')
		).find(a =>
			a.href === target &&
			a.getClientRects().length > 0
		);

		if (!link) {
			return false;
		}

		link.click();
		return true;
	''', [targetUrl])
}

assert clicked :
	'FAILED: Tautan Lihat profil tidak berhasil diklik.'

TestObject judulProfil = makeObject(
	'judulProfilPegawai',
	"//*[self::h1 or self::h2][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'profil pegawai')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'employee profile')]"
)

WebUI.waitForElementVisible(judulProfil, 20)

assert WebUI.getUrl().contains('/employees/') :
	'FAILED: Navigasi ke profil pegawai tidak berhasil.'

TestObject editProfil = makeObject(
	'editProfilPegawai',
	"//*[self::a or self::button][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'edit profil')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'edit profile')]"
)

WebUI.waitForElementClickable(editProfil, 20)
WebUI.click(editProfil)

TestObject editHeading = makeObject(
	'judulEditProfil',
	"//*[self::h1 or self::h2][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'edit profil')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'edit employee profile')]"
)

WebUI.waitForElementVisible(editHeading, 20)

TestObject allDropdowns = makeObject(
	'dropdownHalaman',
	'//select'
)

List<WebElement> selects =
	WebUI.findWebElements(allDropdowns, 15) ?: []

WebElement departmentElement = selects.find { WebElement el ->
	try {
		String attributes = normalisasi(
			(el.getAttribute('name') ?: '') + ' ' +
			(el.getAttribute('id') ?: '') + ' ' +
			(el.getAttribute('aria-label') ?: '')
		)

		List<String> options = new Select(el)
			.getOptions()
			.collect { normalisasi(it.getText()) }

		return el.isDisplayed() &&
			el.isEnabled() &&
			(
				attributes.contains('department') ||
				attributes.contains('departemen') ||
				options.any {
					it.contains('select department') ||
					it.contains('pilih departemen')
				}
			)
	} catch (Exception ignored) {
		return false
	}
}

assert departmentElement != null :
	'FAILED: Dropdown Departemen tidak ditemukan. ' +
	'Periksa struktur select setelah pembaruan website.'

Select departmentSelect = new Select(departmentElement)

List<WebElement> options = departmentSelect.getOptions()

def isEmptyOption = { WebElement option ->
	String value = (option.getAttribute('value') ?: '').trim()
	String label = normalisasi(option.getText())

	return value.isEmpty() ||
		label.matches(
			'(select|pilih)\\s+(department|departemen).*'
		)
}

int emptyIndex = options.findIndexOf { WebElement option ->
	isEmptyOption(option)
}

assert emptyIndex >= 0 :
	'FAILED: Opsi Departemen kosong tidak ditemukan.'

WebElement selectedBefore =
	departmentSelect.getFirstSelectedOption()

if (!isEmptyOption(selectedBefore)) {

	assert options[emptyIndex].isEnabled() :
		'FAILED: Opsi Departemen kosong dinonaktifkan oleh aplikasi.'

	departmentSelect.selectByIndex(emptyIndex)
}

Select departmentAfter = new Select(departmentElement)

assert isEmptyOption(
	departmentAfter.getFirstSelectedOption()
) :
	'FAILED: Departemen belum berhasil dikosongkan.'

WebUI.comment(
	'Departemen berhasil dikosongkan.'
)

TestObject saveButton = makeObject(
	'simpanPerubahan',
	"//button[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'simpan perubahan')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'save changes')]"
)

WebUI.waitForElementClickable(saveButton, 20)
WebUI.click(saveButton)

boolean errorDitemukan = false
String actualMessage = ''

for (int i = 0; i < 15; i++) {

	actualMessage = (WebUI.executeJavaScript(
		'return document.body.innerText || "";',
		[]
	) ?: '').toString()

	String teks = normalisasi(actualMessage)

	if (
		teks.contains('departemen wajib dipilih') ||
		teks.contains('department is required') ||
		teks.contains('departemen harus dipilih')
	) {
		errorDitemukan = true
		break
	}

	WebUI.delay(1)
}

assert errorDitemukan :
	'FAILED: Pesan validasi Departemen tidak ditemukan. ' +
	'Pesan aktual: ' + actualMessage.takeRight(700)

String teksAkhir = normalisasi(actualMessage)

assert !teksAkhir.contains(
	'profil pegawai berhasil diperbarui'
) && !teksAkhir.contains(
	'employee profile successfully updated'
) :
	'FAILED: Profil berhasil disimpan meskipun Departemen kosong.'

assert WebUI.getUrl().contains('/edit') :
	'FAILED: Halaman Edit Profil tertutup setelah validasi gagal.'

WebUI.comment(
	'PASSED: Departemen kosong berhasil divalidasi.'
)

WebUI.comment(
	'Pesan validasi ditemukan pada halaman.'
)

WebUI.closeBrowser()
