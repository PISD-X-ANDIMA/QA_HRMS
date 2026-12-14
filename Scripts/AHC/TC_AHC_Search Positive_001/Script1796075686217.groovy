import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import org.openqa.selenium.WebElement

String baseUrl = 'https://andima-hrms-d3-week-4-w234.vercel.app/'

String targetId = search.toString().trim().toUpperCase()

assert targetId ==~ /[A-Z0-9-]+/ :
	'FAILED: Variabel search harus berisi Employee ID yang valid.'

String upper = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
String lower = 'abcdefghijklmnopqrstuvwxyz'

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
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'attendance history')" +
	" or (contains(translate(normalize-space(.),'${upper}','${lower}'),'riwayat')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'presensi'))]"
)

TestObject judulRiwayat = makeObject(
	'judulAttendanceHistory',
	"//h1[" +
	"(contains(translate(normalize-space(.),'${upper}','${lower}'),'attendance')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'correction'))" +
	" or (contains(translate(normalize-space(.),'${upper}','${lower}'),'riwayat')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'presensi'))]"
)

TestObject searchInput = makeObject(
	'inputSearchAHC',
	"//input[" +
	"contains(translate(@placeholder,'${upper}','${lower}'),'search by name')" +
	" or contains(translate(@placeholder,'${upper}','${lower}'),'employee id')" +
	" or contains(translate(@placeholder,'${upper}','${lower}'),'cari nama')" +
	" or contains(translate(@placeholder,'${upper}','${lower}'),'id pegawai')]"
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

String judulAktual = WebUI.getText(
	judulRiwayat
).trim()

WebUI.verifyMatch(
	judulAktual,
	'(?is).*(attendance.*correction|riwayat.*presensi).*',
	true
)

WebUI.waitForElementVisible(searchInput, 20)
WebUI.waitForElementClickable(searchInput, 20)

WebUI.setText(searchInput, targetId)

WebUI.verifyElementAttributeValue(
	searchInput,
	'value',
	targetId,
	10
)

TestObject hasilPencarian = makeObject(
	'hasilSearchEmployeeId',
	"//*[" +
	"self::div or self::span or self::p or self::td or self::a" +
	"][contains(normalize-space(.),'${targetId}')" +
	" and not(.//*[contains(normalize-space(.),'${targetId}')])]"
)

List<WebElement> hasilTerlihat = []

for (int i = 0; i < 20; i++) {

	List<WebElement> kandidat = WebUI.findWebElements(
		hasilPencarian,
		2
	) ?: []

	hasilTerlihat = kandidat.findAll { WebElement el ->

		try {

			if (!el.isDisplayed()) {
				return false
			}

			String teks = (
				el.getText() ?: ''
			).trim().toUpperCase()

			String pattern =
				'(^|[^A-Z0-9-])' +
				java.util.regex.Pattern.quote(targetId) +
				'($|[^A-Z0-9-])'

			return java.util.regex.Pattern
				.compile(pattern)
				.matcher(teks)
				.find()

		} catch (Exception ignored) {
			return false
		}
	}

	if (!hasilTerlihat.isEmpty()) {
		break
	}

	WebUI.delay(1)
}

assert !hasilTerlihat.isEmpty() :
	'FAILED: Employee ID ' + targetId +
	' tidak ditemukan dalam hasil pencarian.'

WebElement hasilPegawai = hasilTerlihat.min { WebElement el ->
	el.getText().length()
}

String hasilAktual = hasilPegawai.getText().trim()

assert hasilAktual.toUpperCase().contains(targetId) :
	'FAILED: Hasil pencarian tidak sesuai Employee ID.'

WebUI.comment(
	'PASSED: Employee ID ditemukan dalam hasil pencarian.'
)

WebUI.comment(
	'Employee ID dicari: ' + targetId
)

WebUI.comment(
	'Hasil aktual: ' + hasilAktual
)

WebUI.executeJavaScript(
	'arguments[0].scrollIntoView({block:"center",behavior:"auto"});',
	[hasilPegawai]
)

WebUI.delay(1)

hasilPegawai.click()

WebUI.delay(1)

String teksSetelahKlik = (
	WebUI.executeJavaScript(
		'return document.body.innerText || "";',
		[]
	) ?: ''
).toString()

assert teksSetelahKlik.toUpperCase().contains(targetId) :
	'FAILED: Data Employee ID tidak ditemukan setelah hasil diklik.'

WebUI.comment(
	'PASSED: Hasil pencarian pegawai berhasil dibuka.'
)

WebUI.comment(
	'Employee ID: ' + targetId
)

WebUI.comment(
	'PASSED: TC_AHC_Search Positive 001 selesai.'
)

WebUI.closeBrowser()
