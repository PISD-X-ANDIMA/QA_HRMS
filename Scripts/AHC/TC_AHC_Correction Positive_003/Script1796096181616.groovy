import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import org.openqa.selenium.WebElement
import org.openqa.selenium.support.ui.Select
import java.io.File

String baseUrl = 'https://andima-hrms-d3-week-4-w234.vercel.app/'

String targetClockIn = clockInTime.toString().trim()
String targetClockOut = clockOutTime.toString().trim()
String targetNote = note.toString().trim()
String targetReason = reason.toString().trim()

String upper = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
String lower = 'abcdefghijklmnopqrstuvwxyz'

assert targetClockIn ==~ /(?:[01]\d|2[0-3]):[0-5]\d/ :
	'FAILED: clockInTime harus berformat HH:mm.'

assert targetClockOut ==~ /(?:[01]\d|2[0-3]):[0-5]\d/ :
	'FAILED: clockOutTime harus berformat HH:mm.'

assert targetReason.length() >= 10 :
	'FAILED: Alasan koreksi minimal 10 karakter.'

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

def bacaBukti = { String alasan ->
	return WebUI.executeJavaScript('''
        const clean = value =>
            String(value || '')
                .toLowerCase()
                .replace(/\\s+/g, ' ')
                .trim();

        const reason = clean(arguments[0]);

        const candidates = Array.from(
            document.querySelectorAll(
                'article,section,li,div'
            )
        )
        .filter(el => el.getClientRects().length > 0)
        .map(el => {
            const text = clean(el.innerText);

            const request =
                text.includes('correction request') ||
                text.includes('permintaan koreksi');

            const pending =
                text.includes('awaiting approval') ||
                text.includes('menunggu persetujuan');

            if (
                request &&
                pending &&
                text.includes(reason) &&
                text.length < 4000
            ) {
                return {
                    text: text,
                    length: text.length
                };
            }

            return null;
        })
        .filter(Boolean)
        .sort((a, b) => a.length - b.length);

        const result = candidates[0];

        return {
            found: Boolean(result),
            text: result ? result.text : ''
        };
    ''', [alasan])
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
	'menuRiwayatKoreksi',
	"//a[" +
	"(contains(translate(normalize-space(.),'${upper}','${lower}'),'attendance history')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'correction'))" +
	" or (contains(translate(normalize-space(.),'${upper}','${lower}'),'riwayat')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'presensi'))]"
)

TestObject judulMyAttendance = makeObject(
	'judulMyAttendance',
	"//h1[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'my attendance history')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'riwayat presensi saya')]"
)

TestObject submitCorrection = makeObject(
	'tombolSubmitCorrection',
	"//*[self::button or self::a][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'submit correction')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'ajukan koreksi')]"
)

TestObject judulModal = makeObject(
	'judulModalCorrection',
	"//*[self::h2 or self::h3][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'submit attendance correction')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'ajukan koreksi presensi')]"
)

TestObject correctionDropdown = makeObject(
	'correctionTypeFullDay',
	"//select[.//option[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'correct full day')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'koreksi sehari penuh')]]"
)

TestObject timeInputs = makeObject(
	'inputJamKoreksi',
	"//input[@type='time' and not(@disabled)]"
)

TestObject noteInput = makeObject(
	'noteCorrection',
	"//textarea[" +
	"contains(translate(@placeholder,'${upper}','${lower}'),'add a note')" +
	" or contains(translate(@placeholder,'${upper}','${lower}'),'note when working')" +
	" or contains(translate(@name,'${upper}','${lower}'),'note')]"
)

TestObject reasonInput = makeObject(
	'reasonCorrection',
	"//textarea[" +
	"contains(translate(@placeholder,'${upper}','${lower}'),'explain')" +
	" or contains(translate(@placeholder,'${upper}','${lower}'),'reason')" +
	" or contains(translate(@name,'${upper}','${lower}'),'reason')]"
)

TestObject submitRequest = makeObject(
	'tombolSubmitRequest',
	"//button[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'submit request')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'kirim permintaan')]"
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

WebUI.waitForElementVisible(judulMyAttendance, 25)

WebUI.verifyMatch(
	WebUI.getText(judulMyAttendance).trim(),
	'(?is).*(my attendance history|riwayat presensi saya).*',
	true
)

WebUI.waitForElementClickable(submitCorrection, 20)
WebUI.click(submitCorrection)

WebUI.waitForElementVisible(judulModal, 15)
WebUI.waitForElementVisible(correctionDropdown, 15)

Select dropdown = new Select(
	WebUI.findWebElement(correctionDropdown, 10)
)

List<WebElement> options = dropdown.getOptions()

int fullDayIndex = options.findIndexOf { WebElement option ->
	String label = normalisasi(option.getText())
	String value = (option.getAttribute('value') ?: '')
		.toUpperCase()
		.trim()

	return option.isEnabled() && (
		label.contains('correct full day') ||
		label.contains('koreksi sehari penuh') ||
		value == 'FULL_DAY'
	)
}

assert fullDayIndex >= 0 :
	'FAILED: Opsi Correct full day tidak ditemukan.'

WebUI.selectOptionByIndex(
	correctionDropdown,
	fullDayIndex
)

Select selectedDropdown = new Select(
	WebUI.findWebElement(correctionDropdown, 10)
)

String selectedLabel = normalisasi(
	selectedDropdown.getFirstSelectedOption().getText()
)

String selectedValue = (
	selectedDropdown.getFirstSelectedOption()
		.getAttribute('value') ?: ''
).toUpperCase().trim()

assert (
	selectedLabel.contains('correct full day') ||
	selectedLabel.contains('koreksi sehari penuh') ||
	selectedValue == 'FULL_DAY'
) :
	'FAILED: Correct full day belum berhasil dipilih.'

List<WebElement> visibleTimeInputs = []

for (int i = 0; i < 15; i++) {
	visibleTimeInputs = (
		WebUI.findWebElements(timeInputs, 2) ?: []
	).findAll { WebElement el ->
		try {
			return el.isDisplayed() && el.isEnabled()
		} catch (Exception ignored) {
			return false
		}
	}

	if (visibleTimeInputs.size() == 2) {
		break
	}

	WebUI.delay(1)
}

assert visibleTimeInputs.size() == 2 :
	'FAILED: Correct full day harus menampilkan ' +
	'dua input jam. Jumlah ditemukan: ' +
	visibleTimeInputs.size()

WebElement clockInElement = visibleTimeInputs[0]
WebElement clockOutElement = visibleTimeInputs[1]

def isiJam = { WebElement input, String value ->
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
	''', [input, value])
}

isiJam(clockInElement, targetClockIn)
isiJam(clockOutElement, targetClockOut)

assert (
	clockInElement.getAttribute('value') ?: ''
) == targetClockIn :
	'FAILED: Correct clock in tidak sesuai input.'

assert (
	clockOutElement.getAttribute('value') ?: ''
) == targetClockOut :
	'FAILED: Correct clock out tidak sesuai input.'

WebUI.waitForElementVisible(noteInput, 15)

if (!targetNote.isEmpty()) {
	WebUI.setText(noteInput, targetNote)
	WebUI.verifyElementAttributeValue(
		noteInput, 'value', targetNote, 10
	)
}

WebUI.waitForElementVisible(reasonInput, 15)
WebUI.setText(reasonInput, targetReason)

WebUI.verifyElementAttributeValue(
	reasonInput,
	'value',
	targetReason,
	10
)

Select finalDropdown = new Select(
	WebUI.findWebElement(correctionDropdown, 10)
)

String finalLabel = normalisasi(
	finalDropdown.getFirstSelectedOption().getText()
)

assert finalLabel.contains('full day') ||
	finalLabel.contains('sehari penuh') :
	'FAILED: Correction type berubah sebelum submit.'

List<WebElement> finalTimeInputs = (
	WebUI.findWebElements(timeInputs, 2) ?: []
).findAll { WebElement el ->
	el.isDisplayed() && el.isEnabled()
}

assert finalTimeInputs.size() == 2 :
	'FAILED: Kedua input jam tidak ditemukan sebelum submit.'

assert finalTimeInputs[0].getAttribute('value') == targetClockIn :
	'FAILED: Jam masuk berubah sebelum submit.'

assert finalTimeInputs[1].getAttribute('value') == targetClockOut :
	'FAILED: Jam keluar berubah sebelum submit.'

def buktiSebelum = bacaBukti(targetReason)

assert buktiSebelum.found != true :
	'FAILED: Sudah ada permintaan pending ' +
	'dengan alasan yang sama.'

WebUI.waitForElementClickable(submitRequest, 20)
WebUI.click(submitRequest)

boolean pengajuanBerhasil = false
Map buktiSesudah = [:]

for (int i = 0; i < 30; i++) {
	def hasil = bacaBukti(targetReason)

	if (hasil instanceof Map && hasil.found == true) {
		buktiSesudah = (Map) hasil
		pengajuanBerhasil = true
		break
	}

	WebUI.delay(1)
}

assert pengajuanBerhasil :
	'FAILED: Correction request FULL DAY ' +
	'dengan status Awaiting approval tidak ditemukan. ' +
	'Pesan halaman: ' + bacaHalaman().takeRight(1500)

assert (
	buktiSesudah.text.contains('awaiting approval') ||
	buktiSesudah.text.contains('menunggu persetujuan')
) :
	'FAILED: Status Awaiting approval tidak ditemukan.'

assert buktiSesudah.text.contains(
	normalisasi(targetReason)
) :
	'FAILED: Alasan pengajuan tidak ditemukan.'

WebUI.executeJavaScript('''
	const reason = arguments[0]
		.toLowerCase()
		.replace(/\\s+/g, ' ')
		.trim();

	const candidates = Array.from(
		document.querySelectorAll(
			'article,section,li,div'
		)
	).filter(el => {
		if (!el.getClientRects().length) {
			return false;
		}

		const text = (el.innerText || '')
			.toLowerCase()
			.replace(/\\s+/g, ' ')
			.trim();

		return text.includes(reason) &&
			(
				text.includes('awaiting approval') ||
				text.includes('menunggu persetujuan')
			) &&
			text.length < 4000;
	});

	candidates.sort(
		(a, b) =>
			a.innerText.length - b.innerText.length
	);

	if (candidates.length > 0) {
		candidates[0].scrollIntoView({
			block: 'center',
			behavior: 'auto'
		});
	}
''', [targetReason])

WebUI.delay(1)

String screenshotPath =
	RunConfiguration.getReportFolder() +
	'/Gambar_1.3_AHC_Correction_FullDay_Positive.png'

WebUI.takeScreenshot(screenshotPath)

assert new File(screenshotPath).isFile() :
	'FAILED: Screenshot pengajuan tidak ditemukan.'

println('PASSED: Correct Full Day berhasil diajukan.')
println('Clock In: ' + targetClockIn)
println('Clock Out: ' + targetClockOut)
println('Status: Awaiting approval')
println('Bukti: ' + screenshotPath)

WebUI.closeBrowser()
