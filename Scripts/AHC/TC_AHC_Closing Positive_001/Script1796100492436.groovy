import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.io.File

String baseUrl = 'https://andima-hrms-d3-week-4-w234.vercel.app/'

String targetStart = periodStart.toString().trim()
String targetEnd = periodEnd.toString().trim()
String targetNote = note.toString().trim()

String upper = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
String lower = 'abcdefghijklmnopqrstuvwxyz'

assert targetStart ==~ /\d{4}-\d{2}-\d{2}/ :
	'FAILED: periodStart harus berformat YYYY-MM-DD.'

assert targetEnd ==~ /\d{4}-\d{2}-\d{2}/ :
	'FAILED: periodEnd harus berformat YYYY-MM-DD.'

LocalDate startDate = LocalDate.parse(
	targetStart,
	DateTimeFormatter.ISO_LOCAL_DATE
)

LocalDate endDate = LocalDate.parse(
	targetEnd,
	DateTimeFormatter.ISO_LOCAL_DATE
)

assert !endDate.isBefore(startDate) :
	'FAILED: Period end tidak boleh sebelum Period start.'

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

TestObject tabClosing = makeObject(
	'tabAttendanceClosing',
	"//button[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'attendance closing')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'penutupan presensi')]"
)

TestObject judulClosePeriod = makeObject(
	'judulClosePeriod',
	"//*[self::h2 or self::h3 or self::h4][" +
	"translate(normalize-space(.),'${upper}','${lower}')='close period'" +
	" or translate(normalize-space(.),'${upper}','${lower}')='tutup periode']"
)

TestObject inputStart = makeObject(
	'inputPeriodStart',
	"(//input[@type='date'])[last()-1]"
)

TestObject inputEnd = makeObject(
	'inputPeriodEnd',
	"(//input[@type='date'])[last()]"
)

TestObject noteInput = makeObject(
	'inputClosingNote',
	"//textarea[" +
	"@name='note' or @id='note'" +
	" or contains(translate(@placeholder,'${upper}','${lower}'),'note')]" +
	" | (//textarea)[last()]"
)

TestObject closePeriodButton = makeObject(
	'buttonClosePeriod',
	"//button[" +
	"translate(normalize-space(.),'${upper}','${lower}')='close period'" +
	" or translate(normalize-space(.),'${upper}','${lower}')='tutup periode']"
)

def isiTanggal = { TestObject obj, String value ->
	WebUI.waitForElementVisible(obj, 15)

	def element = WebUI.findWebElement(obj, 10)

	WebUI.executeJavaScript('''
		const input = arguments[0];
		const value = arguments[1];

		const setter = Object.getOwnPropertyDescriptor(
			window.HTMLInputElement.prototype,
			'value'
		).set;

		setter.call(input, value);

		input.dispatchEvent(
			new Event('input', { bubbles: true })
		);

		input.dispatchEvent(
			new Event('change', { bubbles: true })
		);

		input.blur();
	''', [element, value])

	WebUI.verifyElementAttributeValue(
		obj,
		'value',
		value,
		10
	)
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

WebUI.waitForElementClickable(tabClosing, 20)
WebUI.click(tabClosing)

WebUI.waitForElementVisible(judulClosePeriod, 20)
WebUI.verifyElementVisible(judulClosePeriod)

TestObject semuaTanggal = makeObject(
	'semuaInputTanggal',
	"//input[@type='date']"
)

def visibleDates = WebUI.findWebElements(
	semuaTanggal,
	10
).findAll { el ->
	el.isDisplayed() && el.isEnabled()
}

assert visibleDates.size() >= 4 :
	'FAILED: Input tanggal filter dan periode closing ' +
	'tidak lengkap. Jumlah: ' + visibleDates.size()

isiTanggal(inputStart, targetStart)

isiTanggal(inputEnd, targetEnd)

WebUI.verifyElementAttributeValue(
	inputStart,
	'value',
	targetStart,
	10
)

WebUI.verifyElementAttributeValue(
	inputEnd,
	'value',
	targetEnd,
	10
)

WebUI.waitForElementVisible(noteInput, 15)

WebUI.setText(
	noteInput,
	targetNote
)

WebUI.verifyElementAttributeValue(
	noteInput,
	'value',
	targetNote,
	10
)

WebUI.waitForElementClickable(
	closePeriodButton,
	20
)

WebUI.click(closePeriodButton)

String actualSuccess = ''
String halamanTerakhir = ''

for (int i = 0; i < 25; i++) {

	halamanTerakhir = bacaHalaman()

	List<String> baris = halamanTerakhir
		.readLines()
		.collect { String teks ->
			teks.replaceAll(/\s+/, ' ').trim()
		}
		.findAll { !it.isEmpty() }

	actualSuccess = baris.find { String teks ->
		String pesan = normalisasi(teks)

		return (
			pesan.contains('attendance period closed successfully') ||
			pesan.contains('periode presensi berhasil ditutup') ||
			pesan.contains('periode berhasil ditutup') ||
			pesan.contains('attendance period successfully closed')
		)
	} ?: ''

	if (!actualSuccess.isEmpty()) {
		break
	}

	WebUI.delay(1)
}

assert !actualSuccess.isEmpty() :
	'FAILED: Notifikasi Attendance period closed successfully ' +
	'tidak ditemukan. Pesan aktual: ' +
	halamanTerakhir.takeRight(1200)

String screenshotFolder = RunConfiguration.getReportFolder()

new File(screenshotFolder).mkdirs()

String screenshotPath =
	screenshotFolder +
	'/Gambar_1.6_AHC_Closing_Positive_001.png'

WebUI.takeScreenshot(screenshotPath)

assert new File(screenshotPath).isFile() :
	'FAILED: Screenshot hasil closing tidak ditemukan.'

println('PASSED: Attendance Closing berhasil.')
println('Period start: ' + targetStart)
println('Period end: ' + targetEnd)
println('Note: ' + targetNote)
println('Notifikasi: ' + actualSuccess)
println('Bukti screenshot: ' + screenshotPath)

WebUI.closeBrowser()
