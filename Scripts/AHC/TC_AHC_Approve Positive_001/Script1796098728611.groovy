import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import org.openqa.selenium.WebElement
import java.io.File

String baseUrl = 'https://andima-hrms-d3-week-4-w234.vercel.app/'

String targetEmployeeId = employeeId.toString().trim().toUpperCase()
String targetDate = correctionDate == null ? '' : correctionDate.toString().trim()

String upper = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
String lower = 'abcdefghijklmnopqrstuvwxyz'

assert targetEmployeeId ==~ /[A-Z0-9-]+/ :
	'FAILED: Employee ID tidak valid.'

assert targetDate.isEmpty() ||
	targetDate ==~ /\d{4}-\d{2}-\d{2}/ :
	'FAILED: correctionDate harus berformat YYYY-MM-DD.'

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

TestObject loginButton = findTestObject(
	'EMP_D3/Page_Login  ANDIMA HRMS/button_LOGIN'
)

TestObject menuRiwayat = makeObject(
	'menuAttendanceHistory',
	"//a[" +
	"(contains(translate(normalize-space(.),'${upper}','${lower}'),'attendance history')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'correction'))" +
	" or (contains(translate(normalize-space(.),'${upper}','${lower}'),'riwayat')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'presensi'))]"
)

TestObject judulRiwayat = makeObject(
	'judulAttendanceCorrection',
	"//h1[" +
	"(contains(translate(normalize-space(.),'${upper}','${lower}'),'attendance')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'correction'))" +
	" or (contains(translate(normalize-space(.),'${upper}','${lower}'),'riwayat')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'presensi'))]"
)

TestObject pendingTab = makeObject(
	'filterAwaitingApproval',
	"//button[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'awaiting approval')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'menunggu persetujuan')]"
)

TestObject searchInput = makeObject(
	'searchCorrection',
	"//input[" +
	"contains(translate(@placeholder,'${upper}','${lower}'),'search by name')" +
	" or contains(translate(@placeholder,'${upper}','${lower}'),'employee id')" +
	" or contains(translate(@placeholder,'${upper}','${lower}'),'cari nama')" +
	" or contains(translate(@placeholder,'${upper}','${lower}'),'id pegawai')]"
)

String rowXPath =
	"//tr[.//td[contains(" +
	"translate(normalize-space(.),'${upper}','${lower}')," +
	"'${targetEmployeeId.toLowerCase()}')]" +
	(targetDate.isEmpty() ?
		"" :
		" and contains(normalize-space(.),'${targetDate}')") +
	"]"

TestObject targetRow = makeObject(
	'barisKoreksiTarget',
	rowXPath
)

TestObject targetCell = makeObject(
	'selKoreksiTarget',
	rowXPath + '/td[1]'
)

TestObject approveButton = makeObject(
	'tombolApprove',
	"//button[" +
	"translate(normalize-space(.),'${upper}','${lower}')='approve'" +
	" or translate(normalize-space(.),'${upper}','${lower}')='setujui']"
)

TestObject successNotice = makeObject(
	'notifikasiCorrectionApproved',
	"//*[self::div or self::span or self::p or @role='alert'][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'correction approved')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'koreksi disetujui')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'koreksi berhasil disetujui')]"
)

TestObject approvedTab = makeObject(
	'filterApproved',
	"//button[" +
	"starts-with(translate(normalize-space(.),'${upper}','${lower}'),'approved')" +
	" or starts-with(translate(normalize-space(.),'${upper}','${lower}'),'disetujui')]"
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

WebUI.waitForElementClickable(menuRiwayat, 20)
WebUI.click(menuRiwayat)

WebUI.waitForElementVisible(judulRiwayat, 25)
WebUI.verifyElementVisible(judulRiwayat)

boolean pendingFilterTersedia = WebUI.waitForElementClickable(
	pendingTab,
	10,
	FailureHandling.OPTIONAL
)

if (pendingFilterTersedia) {
	WebUI.click(pendingTab)
}

boolean pencarianTersedia = WebUI.waitForElementVisible(
	searchInput,
	10,
	FailureHandling.OPTIONAL
)

if (pencarianTersedia) {
	WebUI.setText(
		searchInput,
		targetEmployeeId
	)

	WebUI.verifyElementAttributeValue(
		searchInput,
		'value',
		targetEmployeeId,
		10
	)
}

List<WebElement> matchedRows = []

for (int i = 0; i < 20; i++) {
	matchedRows = (
		WebUI.findWebElements(targetRow, 2) ?: []
	).findAll { WebElement el ->
		try {
			return el.isDisplayed()
		} catch (Exception ignored) {
			return false
		}
	}

	if (!matchedRows.isEmpty()) {
		break
	}

	WebUI.delay(1)
}

assert !matchedRows.isEmpty() :
	'FAILED: Pengajuan koreksi untuk ' +
	targetEmployeeId +
	' tidak ditemukan pada daftar yang ditampilkan.'

assert matchedRows.size() == 1 :
	'FAILED: Terdapat ' +
	matchedRows.size() +
	' pengajuan yang cocok. Isi correctionDate ' +
	'atau gunakan data yang lebih spesifik.'

String rowBefore = matchedRows.first().getText().trim()

assert rowBefore.toUpperCase().contains(targetEmployeeId) :
	'FAILED: Employee ID pengajuan tidak sesuai.'

WebUI.scrollToElement(targetCell, 10)
WebUI.waitForElementClickable(targetCell, 20)
WebUI.click(targetCell)

WebUI.waitForElementVisible(
	approveButton,
	20
)

WebUI.waitForElementClickable(
	approveButton,
	20
)

WebUI.click(approveButton)

boolean notifikasiDitemukan = WebUI.waitForElementVisible(
	successNotice,
	15,
	FailureHandling.OPTIONAL
)

assert notifikasiDitemukan :
	'FAILED: Notifikasi Correction approved tidak ditemukan.'

String actualSuccess = WebUI.getText(
	successNotice
).trim()

assert normalisasi(actualSuccess).matches(
	'(?s).*(correction approved|koreksi disetujui|koreksi berhasil disetujui).*'
) :
	'FAILED: Pesan keberhasilan approval tidak sesuai.'

boolean approvedFilterTersedia = WebUI.waitForElementClickable(
	approvedTab,
	10,
	FailureHandling.OPTIONAL
)

if (approvedFilterTersedia) {
	WebUI.click(approvedTab)
}

if (pencarianTersedia) {
	WebUI.waitForElementVisible(searchInput, 15)
	WebUI.setText(searchInput, targetEmployeeId)
}

boolean statusBerhasil = false
String rowAfter = ''

for (int i = 0; i < 20; i++) {
	List<WebElement> rows = (
		WebUI.findWebElements(targetRow, 2) ?: []
	).findAll { WebElement el ->
		try {
			return el.isDisplayed()
		} catch (Exception ignored) {
			return false
		}
	}

	List<WebElement> approvedRows = rows.findAll { WebElement el ->
		String text = normalisasi(el.getText())

		return (
			text ==~ /(?s).*\bapproved\b.*/ ||
			text ==~ /(?s).*\bdisetujui\b.*/
		)
	}

	if (!approvedRows.isEmpty()) {
		rowAfter = approvedRows.first().getText().trim()
		statusBerhasil = true
		break
	}

	WebUI.delay(1)
}

assert statusBerhasil :
	'FAILED: Pengajuan ' +
	targetEmployeeId +
	' belum terverifikasi berstatus Approved.'

assert rowAfter.toUpperCase().contains(targetEmployeeId) :
	'FAILED: Status Approved tidak sesuai target pegawai.'

String screenshotFolder = RunConfiguration.getReportFolder()

new File(screenshotFolder).mkdirs()

String screenshotPath =
	screenshotFolder +
	'/Gambar_1.4_AHC_Approve_Positive_001.png'

WebUI.takeScreenshot(screenshotPath)

assert new File(screenshotPath).isFile() :
	'FAILED: Screenshot hasil approval tidak ditemukan.'

println('PASSED: Attendance Correction berhasil disetujui.')
println('Employee ID: ' + targetEmployeeId)
println('Status akhir: Approved')
println('Notifikasi: ' + actualSuccess)
println('Bukti screenshot: ' + screenshotPath)

WebUI.closeBrowser()
