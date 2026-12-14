import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import org.openqa.selenium.WebElement
import org.openqa.selenium.support.ui.Select

String baseUrl = 'https://andima-hrms-d3-week-4-w234.vercel.app/'

String targetEmployeeId = employeeId.toString().trim().toUpperCase()
String targetStatus = 'TERMINATED'

assert targetEmployeeId ==~ /[A-Z0-9-]+/ :
	'FAILED: Variabel employeeId tidak valid.'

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
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'employee profile management')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'manajemen profil karyawan')]"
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

TestObject searchInput = makeObject(
	'searchEmployee',
	"//input[" +
	"contains(translate(@placeholder,'${upper}','${lower}'),'employee id')" +
	" or contains(translate(@placeholder,'${upper}','${lower}'),'id pegawai')" +
	" or contains(translate(@placeholder,'${upper}','${lower}'),'search by name')" +
	" or contains(translate(@placeholder,'${upper}','${lower}'),'cari nama')]"
)

WebUI.waitForElementVisible(searchInput, 20)
WebUI.setText(searchInput, targetEmployeeId)

TestObject linkPegawai = makeObject(
	'viewProfileTarget',
	"//a[" +
	"@href='/employees/${targetEmployeeId}'" +
	" or @href='/employees/${targetEmployeeId}/'" +
	" or @href='${baseUrl}employees/${targetEmployeeId}']"
)

boolean pegawaiDitemukan = WebUI.waitForElementVisible(
	linkPegawai,
	20,
	FailureHandling.OPTIONAL
)

assert pegawaiDitemukan :
	'FAILED: Pegawai dengan Employee ID ' +
	targetEmployeeId +
	' tidak ditemukan.'

String cardBefore = (
	WebUI.executeJavaScript('''
		const id = arguments[0];

		const link = Array.from(
			document.querySelectorAll('a[href]')
		).find(a => {
			const path = new URL(
				a.href,
				document.baseURI
			).pathname.replace(/\\/$/, '');

			return path.toUpperCase() ===
				('/employees/' + id).toUpperCase();
		});

		if (!link) return '';

		let node = link;

		while (node && node !== document.body) {
			const text = (node.innerText || '').trim();

			const profileLinks = Array.from(
				node.querySelectorAll('a[href]')
			).filter(a => {
				const path = new URL(
					a.href,
					document.baseURI
				).pathname;

				return /^\\/employees\\/[^/]+\\/?$/.test(path);
			});

			const hasStatus =
				/permanent|probation|resigned|terminated|tetap|percobaan|mengundurkan diri|diberhentikan/i.test(text);

			if (
				text.toUpperCase().includes(id.toUpperCase()) &&
				profileLinks.length === 1 &&
				hasStatus
			) {
				return text;
			}

			node = node.parentElement;
		}

		return '';
	''', [targetEmployeeId]) ?: ''
).toString()

assert !cardBefore.isEmpty() :
	'FAILED: Informasi kartu pegawai tidak ditemukan.'

assert !normalisasi(cardBefore).matches(
	'(?s).*(resigned|terminated|mengundurkan diri|diberhentikan).*'
) :
	'FAILED: Pegawai sudah memiliki status akhir.'

assert normalisasi(cardBefore).matches(
	'(?s).*(permanent|probation|tetap|percobaan).*'
) :
	'FAILED: Status awal pegawai tidak dikenali.'

WebUI.comment(
	'Employee ID: ' + targetEmployeeId
)

WebUI.comment(
	'Kartu pegawai: ' + cardBefore
)

WebUI.scrollToElement(linkPegawai, 10)
WebUI.waitForElementClickable(linkPegawai, 20)
WebUI.click(linkPegawai)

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
	'FAILED: Halaman profil tidak sesuai Employee ID.'

String profilAwal = bacaHalaman()

assert profilAwal.contains(targetEmployeeId) :
	'FAILED: Employee ID tidak ditemukan pada profil.'

TestObject ubahStatus = makeObject(
	'ubahStatusPegawai',
	"//a[" +
	"@href='/employees/${targetEmployeeId}/status'" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'change status')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'ubah status')]"
)

WebUI.waitForElementClickable(ubahStatus, 20)
WebUI.click(ubahStatus)

TestObject halamanStatus = makeObject(
	'halamanUbahStatus',
	"//*[self::h1 or self::h2][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'change employment status')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'ubah status kepegawaian')]"
)

WebUI.waitForElementVisible(halamanStatus, 20)

String statusPath = new URI(
	WebUI.getUrl()
).getPath().replaceAll('/+$', '')

assert statusPath.equalsIgnoreCase(
	'/employees/' + targetEmployeeId + '/status'
) :
	'FAILED: Halaman Change Status tidak sesuai target.'

assert bacaHalaman().contains(targetEmployeeId) :
	'FAILED: Employee ID pada halaman status tidak sesuai.'

TestObject statusDropdown = makeObject(
	'statusKepegawaian',
	"//select[.//option[" +
	"translate(@value,'${upper}','${lower}')='terminated'" +
	" or translate(normalize-space(.),'${upper}','${lower}')='terminated'" +
	" or translate(normalize-space(.),'${upper}','${lower}')='diberhentikan']]"
)

WebUI.waitForElementVisible(statusDropdown, 20)

Select dropdown = new Select(
	WebUI.findWebElement(statusDropdown, 10)
)

List<WebElement> options = dropdown.getOptions()

int targetIndex = options.findIndexOf { WebElement option ->

	String value = (
		option.getAttribute('value') ?: ''
	).trim()

	String label = option.getText().trim()

	return option.isEnabled() &&
		(
			value.equalsIgnoreCase(targetStatus) ||
			label.equalsIgnoreCase(targetStatus) ||
			label.equalsIgnoreCase('Diberhentikan')
		)
}

assert targetIndex >= 0 :
	'FAILED: Pilihan TERMINATED tidak tersedia.'

WebUI.selectOptionByIndex(
	statusDropdown,
	targetIndex
)

Select selectedDropdown = new Select(
	WebUI.findWebElement(statusDropdown, 10)
)

WebElement selectedOption =
	selectedDropdown.getFirstSelectedOption()

String selectedValue = (
	selectedOption.getAttribute('value') ?: ''
).trim()

String selectedLabel =
	selectedOption.getText().trim()

assert (
	selectedValue.equalsIgnoreCase(targetStatus) ||
	selectedLabel.equalsIgnoreCase(targetStatus) ||
	selectedLabel.equalsIgnoreCase('Diberhentikan')
) :
	'FAILED: Status TERMINATED gagal dipilih.'

WebUI.comment(
	'Status tujuan: ' + selectedLabel
)

TestObject simpanStatus = makeObject(
	'simpanStatus',
	"//button[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'save status')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'simpan status')]"
)

WebUI.waitForElementClickable(simpanStatus, 20)
WebUI.click(simpanStatus)

String successPattern =
	'(?is).*(employment\\s+status.*(?:berhasil|successfully|updated)|' +
	'status\\s+kepegawaian.*(?:berhasil|successfully|updated)|' +
	'status.*(?:berhasil\\s+diperbarui|updated\\s+successfully)).*'

String actualSuccess = ''

for (int i = 0; i < 15; i++) {

	String halamanAktual = bacaHalaman()

	List<String> baris = halamanAktual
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

	String currentPath = new URI(
		WebUI.getUrl()
	).getPath().replaceAll('/+$', '')

	if (!currentPath.equalsIgnoreCase(
		'/employees/' + targetEmployeeId + '/status'
	)) {
		break
	}

	WebUI.delay(1)
}

WebUI.comment(
	'Notifikasi penyimpanan: ' +
	(actualSuccess ?: 'Tidak tertangkap; memverifikasi status akhir.')
)

WebUI.navigateToUrl(
	baseUrl + 'employees/' + targetEmployeeId
)

WebUI.waitForElementVisible(judulProfil, 20)

String finalPath = new URI(
	WebUI.getUrl()
).getPath().replaceAll('/+$', '')

assert finalPath.equalsIgnoreCase(
	'/employees/' + targetEmployeeId
) :
	'FAILED: Halaman View Profile akhir tidak sesuai.'

assert bacaHalaman().contains(targetEmployeeId) :
	'FAILED: Employee ID profil akhir tidak sesuai.'

TestObject badgeTerminated = makeObject(
	'badgeStatusTerminated',
	"//*[self::span or self::div or self::p][" +
	"translate(normalize-space(.),'${upper}','${lower}')='terminated'" +
	" or translate(normalize-space(.),'${upper}','${lower}')='diberhentikan']"
)

boolean statusUpdated = false
String statusAktual = ''

for (int i = 0; i < 20; i++) {

	List<WebElement> kandidat = WebUI.findWebElements(
		badgeTerminated,
		2
	) ?: []

	WebElement hasil = kandidat.find { WebElement el ->

		try {

			String teks = el.getText().trim()

			return el.isDisplayed() &&
				(
					teks.equalsIgnoreCase('Terminated') ||
					teks.equalsIgnoreCase('Diberhentikan')
				)

		} catch (Exception ignored) {
			return false
		}
	}

	if (hasil != null) {

		statusAktual = hasil.getText().trim()
		statusUpdated = true
		break
	}

	WebUI.delay(1)
}

assert statusUpdated :
	'FAILED: Status TERMINATED belum ditemukan ' +
	'pada halaman View Profile pegawai ' +
	targetEmployeeId

WebUI.comment(
	'PASSED: Perubahan status pegawai berhasil.'
)

WebUI.comment(
	'Employee ID: ' + targetEmployeeId
)

WebUI.comment(
	'Status akhir: ' + statusAktual
)

WebUI.closeBrowser()
