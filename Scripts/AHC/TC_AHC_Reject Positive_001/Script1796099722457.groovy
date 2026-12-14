import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.webui.driver.DriverFactory
import org.openqa.selenium.WebElement
import org.openqa.selenium.By
import org.openqa.selenium.NoAlertPresentException
import java.io.File

String baseUrl = 'https://andima-hrms-d3-week-4-w234.vercel.app/'

String targetEmployeeId = employeeId.toString().trim().toUpperCase()

String targetDate = binding.hasVariable('correctionDate') &&
	binding.getVariable('correctionDate') != null ?
	binding.getVariable('correctionDate').toString().trim() : ''

String targetReason = binding.hasVariable('rejectReason') &&
	binding.getVariable('rejectReason') != null ?
	binding.getVariable('rejectReason').toString().trim() : ''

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

TestObject rejectButton = makeObject(
	'tombolReject',
	"//button[" +
	"translate(normalize-space(.),'${upper}','${lower}')='reject'" +
	" or translate(normalize-space(.),'${upper}','${lower}')='tolak']"
)

TestObject allTab = makeObject(
	'filterAll',
	"//button[" +
	"translate(normalize-space(.),'${upper}','${lower}')='all'" +
	" or starts-with(translate(normalize-space(.),'${upper}','${lower}'),'all (')" +
	" or starts-with(translate(normalize-space(.),'${upper}','${lower}'),'semua')]"
)

TestObject successNotice = makeObject(
	'notifikasiCorrectionRejected',
	"//*[self::div or self::span or self::p or @role='alert'][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'correction rejected')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'correction request rejected')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'koreksi ditolak')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'permintaan koreksi ditolak')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'rejected successfully')]"
)

def ambilBaris = {
	return (
		WebUI.findWebElements(targetRow, 2) ?: []
	).findAll { WebElement el ->
		try {
			return el.isDisplayed()
		} catch (Exception ignored) {
			return false
		}
	}
}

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
WebUI.verifyElementVisible(judulRiwayat)

boolean pendingTersedia = WebUI.waitForElementClickable(
	pendingTab,
	10,
	FailureHandling.OPTIONAL
)

if (pendingTersedia) {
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
	matchedRows = ambilBaris()

	if (!matchedRows.isEmpty()) {
		break
	}

	WebUI.delay(1)
}

assert !matchedRows.isEmpty() :
	'FAILED: Pengajuan pending untuk Employee ID ' +
	targetEmployeeId +
	' tidak ditemukan.'

assert matchedRows.size() == 1 :
	'FAILED: Ditemukan ' +
	matchedRows.size() +
	' pengajuan yang cocok. Gunakan correctionDate ' +
	'untuk menentukan pengajuan yang tepat.'

String rowBefore = matchedRows.first().getText().trim()

assert rowBefore.toUpperCase().contains(targetEmployeeId) :
	'FAILED: Employee ID pada baris tidak sesuai.'

String statusAwal = normalisasi(rowBefore)

assert !statusAwal.contains('rejected') &&
	!statusAwal.contains('ditolak') &&
	!statusAwal.contains('approved') &&
	!statusAwal.contains('disetujui') :
	'FAILED: Pengajuan sudah memiliki status akhir.'

WebUI.scrollToElement(targetCell, 10)

WebUI.waitForElementClickable(targetCell, 20)
WebUI.click(targetCell)

WebUI.waitForElementVisible(rejectButton, 20)
WebUI.waitForElementClickable(rejectButton, 20)

WebUI.click(rejectButton)

boolean nativeDialogDitangani = false

try {
	def alert = DriverFactory.getWebDriver()
		.switchTo()
		.alert()

	if (!targetReason.isEmpty()) {
		try {
			alert.sendKeys(targetReason)
		} catch (Exception ignored) {
		}
	}

	alert.accept()
	nativeDialogDitangani = true
} catch (NoAlertPresentException ignored) {
}

if (!nativeDialogDitangani) {
	TestObject modalObject = makeObject(
		'modalKonfirmasiReject',
		"//*[@role='dialog' or @aria-modal='true']"
	)

	List<WebElement> modalCandidates = (
		WebUI.findWebElements(modalObject, 2) ?: []
	).findAll { WebElement el ->
		try {
			return el.isDisplayed() &&
				normalisasi(el.getText()).matches(
					'(?s).*(reject|rejection|tolak|penolakan).*'
				)
		} catch (Exception ignored) {
			return false
		}
	}

	if (!modalCandidates.isEmpty()) {
		WebElement modal = modalCandidates.min {
			WebElement el -> el.getText().length()
		}

		List<WebElement> reasonFields = modal.findElements(
			By.cssSelector('textarea, input[type="text"]')
		).findAll { WebElement el ->
			el.isDisplayed() && el.isEnabled()
		}

		if (!reasonFields.isEmpty()) {
			assert targetReason.length() >= 10 :
				'FAILED: Form penolakan meminta alasan. ' +
				'Isi rejectReason minimal 10 karakter.'

			WebElement reasonField = reasonFields.first()
			reasonField.clear()
			reasonField.sendKeys(targetReason)

			assert reasonField.getAttribute('value') ==
				targetReason :
				'FAILED: Alasan penolakan belum terisi.'
		}

		List<WebElement> confirmButtons = modal.findElements(
			By.tagName('button')
		).findAll { WebElement el ->
			try {
				String label = normalisasi(el.getText())

				return el.isDisplayed() &&
					el.isEnabled() &&
					(
						label.contains('reject') ||
						label.contains('confirm') ||
						label.contains('tolak') ||
						label.contains('konfirmasi')
					) &&
					!label.contains('cancel') &&
					!label.contains('batal')
			} catch (Exception ignored) {
				return false
			}
		}

		assert !confirmButtons.isEmpty() :
			'FAILED: Tombol konfirmasi penolakan tidak ditemukan.'

		confirmButtons.last().click()
	}
}

String actualSuccess = ''

for (int i = 0; i < 15; i++) {
	List<WebElement> notices = (
		WebUI.findWebElements(successNotice, 1) ?: []
	).findAll { WebElement el ->
		try {
			return el.isDisplayed()
		} catch (Exception ignored) {
			return false
		}
	}

	if (!notices.isEmpty()) {
		actualSuccess = notices.min {
			WebElement el -> el.getText().length()
		}.getText().trim()
		break
	}

	WebUI.delay(1)
}

if (actualSuccess.isEmpty()) {
	println(
		'Notifikasi penolakan tidak tertangkap. ' +
		'Melanjutkan pemeriksaan status pengajuan.'
	)
}

boolean allTersedia = WebUI.waitForElementClickable(
	allTab,
	15,
	FailureHandling.OPTIONAL
)

assert allTersedia :
	'FAILED: Filter All tidak ditemukan untuk ' +
	'memverifikasi status penolakan.'

WebUI.click(allTab)

if (pencarianTersedia) {
	WebUI.waitForElementVisible(searchInput, 15)

	WebUI.setText(
		searchInput,
		targetEmployeeId
	)
}

boolean statusBerhasil = false
String rowAfter = ''

for (int i = 0; i < 20; i++) {
	List<WebElement> rows = ambilBaris()

	List<WebElement> rejectedRows = rows.findAll {
		WebElement el ->
		String teks = normalisasi(el.getText())

		return teks.contains('rejected') ||
			teks.contains('ditolak')
	}

	if (rejectedRows.size() == 1) {
		rowAfter = rejectedRows.first().getText().trim()
		statusBerhasil = true
		break
	}

	WebUI.delay(1)
}

assert statusBerhasil :
	'FAILED: Status Rejected untuk ' +
	targetEmployeeId +
	' tidak ditemukan setelah penolakan. ' +
	'Data halaman: ' +
	bacaHalaman().takeRight(1200)

assert rowAfter.toUpperCase().contains(targetEmployeeId) :
	'FAILED: Status Rejected tidak sesuai Employee ID.'

WebUI.scrollToElement(targetRow, 10)

WebUI.delay(1)

String screenshotFolder = RunConfiguration.getReportFolder()

new File(screenshotFolder).mkdirs()

String screenshotPath =
	screenshotFolder +
	'/Gambar_1.5_AHC_Reject_Positive_001.png'

WebUI.takeScreenshot(screenshotPath)

assert new File(screenshotPath).isFile() :
	'FAILED: Screenshot status Rejected tidak ditemukan.'

println('PASSED: Attendance Correction berhasil ditolak.')
println('Employee ID: ' + targetEmployeeId)
println('Status akhir: Rejected')
println('Notifikasi: ' + actualSuccess)
println('Bukti screenshot: ' + screenshotPath)

WebUI.closeBrowser()
