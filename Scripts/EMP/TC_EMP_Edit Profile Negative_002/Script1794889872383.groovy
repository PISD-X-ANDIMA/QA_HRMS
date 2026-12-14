import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.webui.driver.DriverFactory

import org.openqa.selenium.By
import org.openqa.selenium.Keys
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement
import org.openqa.selenium.interactions.Actions

String baseUrl = 'https://andima-hrms-d3-week-4-w234.vercel.app/'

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

WebUI.waitForElementClickable(menuProfil, 20)
WebUI.click(menuProfil)

TestObject judulDirektori = makeObject(
	'judulDirektoriPegawai',
	"//*[self::h1 or self::h2][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'direktori pegawai')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'employee directory')]"
)

WebUI.waitForElementVisible(judulDirektori, 20)

WebDriver driver = DriverFactory.getWebDriver()

def cariLinkProfil = {

	List<WebElement> anchors = driver.findElements(
		By.cssSelector('a[href]')
	)

	List<WebElement> validAnchors = anchors.findAll { WebElement el ->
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

	WebElement preferred = validAnchors.find { WebElement el ->
		String teks = normalisasi(el.getText())

		return teks.contains('lihat profil') ||
			teks.contains('view profile')
	}

	if (preferred != null) {
		return preferred
	}

	if (!validAnchors.isEmpty()) {
		return validAnchors.first()
	}

	String xpath =
		"//*[self::a or self::button or self::span][" +
		"contains(translate(normalize-space(.),'${upper}','${lower}'),'lihat profil')" +
		" or contains(translate(normalize-space(.),'${upper}','${lower}'),'view profile')]"

	List<WebElement> candidates = driver.findElements(
		By.xpath(xpath)
	)

	return candidates.find { WebElement el ->
		try {
			return el.isDisplayed() && el.isEnabled()
		} catch (Exception ignored) {
			return false
		}
	}
}

WebElement lihatProfil = null

for (int i = 0; i < 20; i++) {

	lihatProfil = cariLinkProfil()

	if (lihatProfil != null) {
		break
	}

	WebUI.delay(1)
}

assert lihatProfil != null :
	'FAILED: Tautan Lihat Profil tidak ditemukan pada Direktori Pegawai.'

WebUI.executeJavaScript(
	'arguments[0].scrollIntoView({block:"center"});',
	[lihatProfil]
)

try {

	lihatProfil.click()

} catch (Exception clickError) {

	WebUI.executeJavaScript(
		'arguments[0].click();',
		[lihatProfil]
	)
}

TestObject judulProfil = makeObject(
	'judulProfilPegawai',
	"//*[self::h1 or self::h2][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'profil pegawai')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'employee profile')]"
)

WebUI.waitForElementVisible(judulProfil, 20)

assert WebUI.getUrl().contains('/employees/') :
	'FAILED: Navigasi menuju detail profil pegawai tidak berhasil.'

TestObject editProfil = makeObject(
	'editProfilPegawai',
	"//*[self::a or self::button][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'edit profil')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'edit profile')]"
)

WebUI.waitForElementClickable(editProfil, 20)
WebUI.click(editProfil)

TestObject halamanEdit = makeObject(
	'halamanEditProfil',
	"//*[self::h1 or self::h2][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'edit profil pegawai')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'edit employee profile')]"
)

WebUI.waitForElementVisible(halamanEdit, 20)

def inputBisaDiedit = { WebElement el ->

	try {

		String type = (
			el.getAttribute('type') ?: 'text'
		).toLowerCase()

		return el.isDisplayed() &&
			el.isEnabled() &&
			el.getAttribute('readonly') == null &&
			['text', ''].contains(type)

	} catch (Exception ignored) {

		return false
	}
}

def cariNamaPegawai = {

	String labelXpath =
		"//label[" +
		"contains(translate(normalize-space(.),'${upper}','${lower}'),'nama pegawai')" +
		" or contains(translate(normalize-space(.),'${upper}','${lower}'),'nama lengkap')" +
		" or contains(translate(normalize-space(.),'${upper}','${lower}'),'employee name')" +
		" or contains(translate(normalize-space(.),'${upper}','${lower}'),'full name')]"

	List<WebElement> labels = driver.findElements(
		By.xpath(labelXpath)
	)

	for (WebElement label : labels) {

		String forId = label.getAttribute('for') ?: ''

		if (!forId.isEmpty()) {

			List<WebElement> linked = driver.findElements(
				By.id(forId)
			)

			WebElement found = linked.find { WebElement el ->
				inputBisaDiedit(el)
			}

			if (found != null) {
				return found
			}
		}

		List<WebElement> following = label.findElements(
			By.xpath('./following::input[1]')
		)

		WebElement found = following.find { WebElement el ->
			inputBisaDiedit(el)
		}

		if (found != null) {
			return found
		}
	}

	List<WebElement> inputs = driver.findElements(
		By.cssSelector('input')
	)

	List<WebElement> candidates = inputs.findAll { WebElement el ->

		String attributes = normalisasi(
			(el.getAttribute('id') ?: '') + ' ' +
			(el.getAttribute('name') ?: '') + ' ' +
			(el.getAttribute('placeholder') ?: '')
		)

		return inputBisaDiedit(el) &&
			(
				attributes.contains('namapegawai') ||
				attributes.contains('nama_pegawai') ||
				attributes.contains('employee_name') ||
				attributes.contains('fullname') ||
				attributes.contains('full_name')
			)
	}

	if (candidates.size() == 1) {
		return candidates.first()
	}

	int emailIndex = inputs.findIndexOf { WebElement el ->

		String type = (
			el.getAttribute('type') ?: ''
		).toLowerCase()

		String name = (
			el.getAttribute('name') ?: ''
		).toLowerCase()

		return el.isDisplayed() &&
			(type == 'email' || name.contains('email'))
	}

	if (emailIndex > 0) {

		List<WebElement> sebelumEmail = inputs
			.take(emailIndex)
			.findAll { WebElement el ->
				inputBisaDiedit(el)
			}

		if (sebelumEmail.size() == 1) {
			return sebelumEmail.first()
		}
	}

	return null
}

WebElement namaElement = null

for (int i = 0; i < 15; i++) {

	namaElement = cariNamaPegawai()

	if (namaElement != null) {
		break
	}

	WebUI.delay(1)
}

assert namaElement != null :
	'FAILED: Input Nama Pegawai tidak ditemukan pada halaman Edit Profil.'

String namaAwal = namaElement.getAttribute('value') ?: ''

WebUI.comment(
	'Panjang Nama Pegawai sebelum penghapusan: ' + namaAwal.length()
)

WebUI.executeJavaScript(
	'arguments[0].scrollIntoView({block:"center"});',
	[namaElement]
)

namaElement.click()

namaElement.sendKeys(
	Keys.chord(Keys.CONTROL, 'a')
)

namaElement.sendKeys(Keys.BACK_SPACE)

namaElement.sendKeys(Keys.TAB)

WebElement namaSetelahHapus = cariNamaPegawai()

assert namaSetelahHapus != null :
	'FAILED: Field Nama Pegawai tidak ditemukan setelah penghapusan.'

String nilaiNama = (
	namaSetelahHapus.getAttribute('value') ?: ''
).trim()

assert nilaiNama.isEmpty() :
	'FAILED: Field Nama Pegawai belum kosong.'

WebUI.comment(
	'Field Nama Pegawai berhasil dikosongkan.'
)

TestObject saveButton = makeObject(
	'simpanPerubahan',
	"//button[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'simpan perubahan')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'save changes')]"
)

WebUI.waitForElementClickable(saveButton, 20)
WebUI.click(saveButton)

String validationScript = '''
	const normalize = text =>
		(text || '').replace(/\\s+/g, ' ').trim();

	const pattern =
		/^(nama lengkap wajib diisi|full name is required)\\.?$/i;

	const elements = Array.from(
		document.querySelectorAll(
			'p, span, small, div, [role="alert"]'
		)
	);

	const messages = elements
		.filter(el =>
			el.getClientRects().length > 0 &&
			getComputedStyle(el).visibility !== 'hidden'
		)
		.map(el => normalize(el.innerText || el.textContent))
		.filter(text => pattern.test(text))
		.sort((a, b) => a.length - b.length);

	return messages.length > 0 ? messages[0] : '';
'''

String actualError = ''

for (int i = 0; i < 15; i++) {

	actualError = (
		WebUI.executeJavaScript(
			validationScript,
			[]
		) ?: ''
	).toString().trim()

	if (!actualError.isEmpty()) {
		break
	}

	WebUI.delay(1)
}

assert !actualError.isEmpty() :
	'FAILED: Notifikasi Nama Lengkap wajib diisi tidak ditemukan. ' +
	'Pesan halaman: ' +
	(WebUI.executeJavaScript(
		'return document.body.innerText || "";',
		[]
	) ?: '').toString().takeRight(700)

WebUI.verifyMatch(
	actualError,
	'(?i)^(nama\\s+lengkap\\s+wajib\\s+diisi|full\\s+name\\s+is\\s+required)\\.?$',
	true
)

WebElement namaFinal = cariNamaPegawai()

assert namaFinal != null :
	'FAILED: Field Nama Pegawai hilang setelah validasi.'

assert (
	namaFinal.getAttribute('value') ?: ''
).trim().isEmpty() :
	'FAILED: Field Nama Pegawai kembali terisi setelah validasi.'

WebUI.verifyElementVisible(halamanEdit)

assert WebUI.getUrl().contains('/edit') :
	'FAILED: Halaman Edit Profil berpindah setelah pengiriman data tidak valid.'

String halamanAkhir = (
	WebUI.executeJavaScript(
		'return document.body.innerText || "";',
		[]
	) ?: ''
).toString().toLowerCase()

assert !halamanAkhir.contains(
	'profil pegawai berhasil diperbarui'
) && !halamanAkhir.contains(
	'employee profile successfully updated'
) :
	'FAILED: Aplikasi menampilkan notifikasi berhasil saat Nama Pegawai kosong.'

WebUI.comment(
	'PASSED: Nama Pegawai kosong berhasil divalidasi.'
)

WebUI.comment(
	'Pesan aktual: ' + actualError
)

WebUI.closeBrowser()
