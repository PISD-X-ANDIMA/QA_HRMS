import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.webui.driver.DriverFactory

import org.openqa.selenium.By
import org.openqa.selenium.Keys
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement

import java.net.URI

String baseUrl = 'https://andima-hrms-d3-week-4-w234.vercel.app/'

String targetEmployeeId = 'HCC-HR-MGR-003'
String targetEmployeeName = 'Abimanyu Wijaya'
String lokasiBaru = lokasikerja.toString().trim()

assert !lokasiBaru.isEmpty() :
	'FAILED: Variabel lokasikerja tidak boleh kosong.'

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

def bacaHalaman = {
	return (
		WebUI.executeJavaScript(
			'return document.body.innerText || "";',
			[]
		) ?: ''
	).toString()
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

WebUI.waitForElementVisible(emailInput, 20)
WebUI.setText(emailInput, email.toString())

WebUI.waitForElementVisible(passwordInput, 20)
WebUI.setMaskedText(passwordInput, password.toString())

TestObject loginButton = findTestObject(
	'EMP_D3/Page_Login  ANDIMA HRMS/button_LOGIN'
)

WebUI.waitForElementClickable(loginButton, 20)
WebUI.click(loginButton)

TestObject menuProfil = makeObject(
	'menuProfilKaryawan',
	"//a[" +
	"@href='/employees' or @href='/employees/'" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'manajemen profil karyawan')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'employee profile management')]"
)

WebUI.waitForElementClickable(menuProfil, 25)
WebUI.click(menuProfil)

TestObject judulDirektori = makeObject(
	'judulDirektori',
	"//*[self::h1 or self::h2][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'employee directory')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'direktori pegawai')]"
)

WebUI.waitForElementVisible(judulDirektori, 20)

TestObject lihatProfil = makeObject(
	'lihatProfilTarget',
	"//a[" +
	"@href='/employees/${targetEmployeeId}'" +
	" or @href='/employees/${targetEmployeeId}/'" +
	" or @href='${baseUrl}employees/${targetEmployeeId}']"
)

boolean linkDitemukan = WebUI.waitForElementVisible(
	lihatProfil,
	10,
	FailureHandling.OPTIONAL
)

if (!linkDitemukan) {

	TestObject searchInput = makeObject(
		'searchEmployee',
		"//input[" +
		"contains(translate(@placeholder,'${upper}','${lower}'),'search by name')" +
		" or contains(translate(@placeholder,'${upper}','${lower}'),'cari nama')" +
		" or contains(translate(@placeholder,'${upper}','${lower}'),'employee id')" +
		" or contains(translate(@placeholder,'${upper}','${lower}'),'id pegawai')]"
	)

	WebUI.waitForElementVisible(searchInput, 15)
	WebUI.setText(searchInput, targetEmployeeId)

	linkDitemukan = WebUI.waitForElementVisible(
		lihatProfil,
		20,
		FailureHandling.OPTIONAL
	)
}

assert linkDitemukan :
	'FAILED: View Profile ' + targetEmployeeId +
	' tidak ditemukan.'

WebUI.scrollToElement(lihatProfil, 10)
WebUI.waitForElementClickable(lihatProfil, 20)
WebUI.click(lihatProfil)

TestObject judulProfil = makeObject(
	'judulProfil',
	"//*[self::h1 or self::h2][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'employee profile')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'profil pegawai')]"
)

WebUI.waitForElementVisible(judulProfil, 20)

String profilPath = new URI(
	WebUI.getUrl()
).getPath().replaceAll('/+$', '')

assert profilPath.equalsIgnoreCase(
	'/employees/' + targetEmployeeId
) :
	'FAILED: Halaman profil tidak sesuai target.'

assert normalisasi(bacaHalaman()).contains(
	normalisasi(targetEmployeeName)
) :
	'FAILED: Nama pegawai target tidak ditemukan.'

TestObject editProfil = makeObject(
	'editProfil',
	"//a[" +
	"contains(@href,'/employees/${targetEmployeeId}/edit')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'edit profil')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'edit profile')]" +
	" | //button[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'edit profil')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'edit profile')]"
)

WebUI.waitForElementClickable(editProfil, 20)
WebUI.click(editProfil)

TestObject halamanEdit = makeObject(
	'halamanEditProfil',
	"//*[self::h1 or self::h2][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'edit employee profile')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'edit profil pegawai')]"
)

WebUI.waitForElementVisible(halamanEdit, 20)

String editPath = new URI(
	WebUI.getUrl()
).getPath().replaceAll('/+$', '')

assert editPath.equalsIgnoreCase(
	'/employees/' + targetEmployeeId + '/edit'
) :
	'FAILED: Halaman Edit Profile tidak sesuai target.'

WebDriver driver = DriverFactory.getWebDriver()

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

def cariLokasiInput = {

	List<WebElement> labels = driver.findElements(
		By.xpath(
			"//*[self::label or self::span or self::p or self::div][" +
			"normalize-space(translate(" +
			"translate(normalize-space(.),'*','')," +
			"'${upper}','${lower}'))='work location'" +
			" or normalize-space(translate(" +
			"translate(normalize-space(.),'*','')," +
			"'${upper}','${lower}'))='lokasi kerja']"
		)
	)

	for (WebElement label : labels) {

		try {

			if (!label.isDisplayed()) {
				continue
			}

			String forId = label.getAttribute('for') ?: ''

			if (!forId.isEmpty()) {

				WebElement linked = driver.findElements(
					By.id(forId)
				).find { WebElement el ->
					inputBisaDiedit(el)
				}

				if (linked != null) {
					return linked
				}
			}

			WebElement container = label

			for (int depth = 0; depth < 4; depth++) {

				List<WebElement> inputs = container.findElements(
					By.cssSelector('input')
				).findAll { WebElement el ->
					inputBisaDiedit(el)
				}

				if (inputs.size() == 1) {
					return inputs.first()
				}

				container = container.findElement(
					By.xpath('..')
				)
			}

			WebElement following = label.findElements(
				By.xpath('following::input[1]')
			).find { WebElement el ->
				inputBisaDiedit(el)
			}

			if (following != null) {
				return following
			}

		} catch (Exception ignored) {
		}
	}

	List<WebElement> inputs = driver.findElements(
		By.cssSelector('input')
	)

	List<WebElement> kandidat = inputs.findAll { WebElement el ->

		String atribut = normalisasi(
			(el.getAttribute('name') ?: '') + ' ' +
			(el.getAttribute('id') ?: '') + ' ' +
			(el.getAttribute('placeholder') ?: '') + ' ' +
			(el.getAttribute('aria-label') ?: '')
		)

		return inputBisaDiedit(el) &&
			(
				atribut.contains('location') ||
				atribut.contains('lokasi')
			)
	}

	if (kandidat.size() == 1) {
		return kandidat.first()
	}

	return null
}

WebElement lokasiElement = null

for (int i = 0; i < 15; i++) {

	lokasiElement = cariLokasiInput()

	if (lokasiElement != null) {
		break
	}

	WebUI.delay(1)
}

assert lokasiElement != null :
	'FAILED: Input Work Location tidak ditemukan.'

String lokasiAwal = (
	lokasiElement.getAttribute('value') ?: ''
).trim()

WebUI.comment(
	'Lokasi awal: ' + lokasiAwal
)

WebUI.executeJavaScript(
	'arguments[0].scrollIntoView({block:"center"});',
	[lokasiElement]
)

lokasiElement.click()
lokasiElement.sendKeys(Keys.chord(Keys.CONTROL, 'a'))
lokasiElement.sendKeys(Keys.BACK_SPACE)
lokasiElement.sendKeys(lokasiBaru)
lokasiElement.sendKeys(Keys.TAB)

WebElement lokasiSetelahIsi = cariLokasiInput()

assert lokasiSetelahIsi != null :
	'FAILED: Input Work Location hilang setelah diisi.'

String nilaiInput = (
	lokasiSetelahIsi.getAttribute('value') ?: ''
).trim()

assert nilaiInput == lokasiBaru :
	'FAILED: Work Location tidak sesuai variabel. ' +
	'Expected: ' + lokasiBaru +
	', Actual: ' + nilaiInput

WebUI.comment(
	'Input Work Location berhasil diubah dari ' +
	lokasiAwal + ' menjadi ' + lokasiBaru
)

TestObject saveButton = makeObject(
	'saveChanges',
	"//button[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'save changes')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'simpan perubahan')]"
)

WebUI.waitForElementClickable(saveButton, 20)
WebUI.click(saveButton)

String successPattern =
	'(?iu)^(?:.*profil(?:\\s+pegawai)?.*berhasil\\s+(?:diperbarui|disimpan).*|' +
	'.*(?:employee\\s+)?profile.*(?:updated\\s+successfully|successfully\\s+updated|saved\\s+successfully|has\\s+been\\s+updated).*|' +
	'.*(?:changes\\s+saved\\s+successfully|changes\\s+successfully\\s+saved).*)$'

String actualSuccess = ''
String pesanTerakhir = ''

for (int i = 0; i < 30; i++) {

	pesanTerakhir = bacaHalaman()

	List<String> baris = pesanTerakhir
		.readLines()
		.collect { String teks ->
			teks.replaceAll(/\s+/, ' ').trim()
		}
		.findAll { !it.isEmpty() }

	actualSuccess = baris.find { String teks ->
		teks.matches(successPattern)
	} ?: ''

	if (!actualSuccess.isEmpty()) {
		break
	}

	WebUI.delay(1)
}

assert !actualSuccess.isEmpty() :
	'FAILED: Notifikasi perubahan profil berhasil tidak ditemukan. ' +
	'URL terakhir: ' + WebUI.getUrl() +
	'. Pesan aktual: ' + pesanTerakhir.takeRight(900)

WebUI.verifyMatch(
	actualSuccess,
	successPattern,
	true
)

WebUI.comment(
	'PASSED: Notifikasi perubahan profil berhasil ditampilkan.'
)

WebUI.comment(
	'Pegawai: ' + targetEmployeeName
)

WebUI.comment(
	'Employee ID: ' + targetEmployeeId
)

WebUI.comment(
	'Lokasi awal: ' + lokasiAwal
)

WebUI.comment(
	'Lokasi baru: ' + lokasiBaru
)

WebUI.comment(
	'Notifikasi aktual: ' + actualSuccess
)

WebUI.closeBrowser()
