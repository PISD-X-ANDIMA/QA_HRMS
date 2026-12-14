import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import org.openqa.selenium.WebElement

String baseUrl = 'https://andima-hrms-d3-week-4-w234.vercel.app/'

String targetTime = correctionTime.toString().trim()
String targetNote = note.toString().trim()
String targetReason = reason.toString().trim()

String upper = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
String lower = 'abcdefghijklmnopqrstuvwxyz'

assert targetTime ==~ /(?:[01]\d|2[0-3]):[0-5]\d/ :
	'FAILED: Jam koreksi harus menggunakan format HH:mm.'

assert !targetNote.isEmpty() :
	'FAILED: Variabel note tidak boleh kosong.'

assert targetReason.length() >= 10 :
	'FAILED: Alasan koreksi minimal 10 karakter.'

def makeObject = { String id, String xpath ->
	TestObject obj = new TestObject(id)
	obj.addProperty('xpath', ConditionType.EQUALS, xpath)
	return obj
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
        const reason = arguments[0]
            .toLowerCase()
            .trim();

        const clean = value =>
            String(value || '')
                .toLowerCase()
                .replace(/\\s+/g, ' ')
                .trim();

        const nodes = Array.from(
            document.querySelectorAll(
                'article,section,li,div'
            )
        ).filter(el =>
            el.getClientRects().length > 0
        );

        const candidates = nodes.map(el => {

            const text = clean(el.innerText);

            const request =
                text.includes('correction request') ||
                text.includes('permintaan koreksi');

            const pending =
                text.includes('awaiting approval') ||
                text.includes('menunggu persetujuan');

            const hasReason =
                text.includes(reason);

            if (
                request &&
                pending &&
                hasReason &&
                text.length < 2000
            ) {
                return {
                    element: el,
                    text: text
                };
            }

            return null;
        }).filter(Boolean);

        candidates.sort(
            (a, b) => a.text.length - b.text.length
        );

        const result = candidates[0];

        return {
            found: Boolean(result),
            text: result ? result.text : '',
            pendingText: clean(document.body.innerText)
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

TestObject correctionDropdown = makeObject(
	'correctionType',
	"//select[option[@value='CLOCK_IN']]"
)

TestObject correctionTimeInput = makeObject(
	'correctClockIn',
	"(//input[@type='time' and not(@disabled)])[1]"
)

TestObject noteInput = makeObject(
	'noteCorrection',
	"//textarea[" +
	"contains(translate(@placeholder,'${upper}','${lower}'),'add a note')" +
	" or contains(translate(@placeholder,'${upper}','${lower}'),'note when working')" +
	" or contains(translate(@name,'${upper}','${lower}'),'note')" +
	" or contains(translate(@id,'${upper}','${lower}'),'note')]"
)

TestObject reasonInput = makeObject(
	'reasonCorrection',
	"//textarea[" +
	"contains(translate(@placeholder,'${upper}','${lower}'),'explain')" +
	" or contains(translate(@placeholder,'${upper}','${lower}'),'reason')" +
	" or contains(translate(@placeholder,'${upper}','${lower}'),'alasan')" +
	" or contains(translate(@name,'${upper}','${lower}'),'reason')" +
	" or contains(translate(@id,'${upper}','${lower}'),'reason')]"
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

WebUI.waitForElementClickable(menuRiwayat, 25)
WebUI.click(menuRiwayat)

WebUI.waitForElementVisible(judulMyAttendance, 25)

WebUI.verifyMatch(
	WebUI.getText(judulMyAttendance).trim(),
	'(?is).*(my attendance history|riwayat presensi saya).*',
	true
)

WebUI.comment(
	'PASSED: Halaman My Attendance History terbuka.'
)

WebUI.waitForElementClickable(submitCorrection, 20)
WebUI.click(submitCorrection)

WebUI.waitForElementVisible(correctionDropdown, 15)

WebUI.selectOptionByValue(
	correctionDropdown,
	'CLOCK_IN',
	false
)

WebUI.verifyElementAttributeValue(
	correctionDropdown,
	'value',
	'CLOCK_IN',
	10
)

WebUI.waitForElementVisible(correctionTimeInput, 15)

WebElement timeElement = WebUI.findWebElement(
	correctionTimeInput,
	10
)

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
''', [timeElement, targetTime])

WebUI.verifyElementAttributeValue(
	correctionTimeInput,
	'value',
	targetTime,
	10
)

WebUI.waitForElementVisible(noteInput, 15)
WebUI.setText(noteInput, targetNote)

WebUI.verifyElementAttributeValue(
	noteInput,
	'value',
	targetNote,
	10
)

WebUI.waitForElementVisible(reasonInput, 15)
WebUI.setText(reasonInput, targetReason)

WebUI.verifyElementAttributeValue(
	reasonInput,
	'value',
	targetReason,
	10
)

WebUI.comment(
	'Jenis koreksi: CLOCK_IN'
)

WebUI.comment(
	'Jam koreksi: ' + targetTime
)

WebUI.comment(
	'Note: ' + targetNote
)

WebUI.comment(
	'Reason: ' + targetReason
)

def buktiSebelum = bacaBukti(targetReason)

assert !buktiSebelum.found :
	'FAILED: Permintaan dengan alasan yang sama ' +
	'sudah ditemukan sebelum pengajuan baru.'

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

if (!pengajuanBerhasil) {

	String teksAktual = bacaHalaman()

	throw new AssertionError(
		'FAILED: Pengajuan koreksi baru dengan ' +
		'status Awaiting approval tidak ditemukan. ' +
		'Pesan halaman: ' +
		teksAktual.takeRight(1800)
	)
}

assert buktiSesudah.text.contains(
	targetReason.toLowerCase().replaceAll(/\s+/, ' ')
) :
	'FAILED: Alasan koreksi tidak sesuai.'

assert (
	buktiSesudah.text.contains('awaiting approval') ||
	buktiSesudah.text.contains('menunggu persetujuan')
) :
	'FAILED: Status Awaiting approval tidak ditemukan.'

WebUI.comment(
	'PASSED: Correction request berhasil diajukan.'
)

WebUI.comment(
	'PASSED: Status permintaan Awaiting approval.'
)

WebUI.comment(
	'Bukti aktual: ' +
	buktiSesudah.text.take(700)
)

WebUI.executeJavaScript('''
	const reason = arguments[0]
		.toLowerCase()
		.trim();

	const elements = Array.from(
		document.querySelectorAll(
			'article,section,li,div'
		)
	);

	const matches = elements.filter(el => {

		if (!el.getClientRects().length) {
			return false;
		}

		const text = (
			el.innerText || ''
		).toLowerCase();

		return text.includes(reason) &&
			(
				text.includes('awaiting approval') ||
				text.includes('menunggu persetujuan')
			) &&
			text.length < 2000;
	});

	matches.sort(
		(a, b) =>
			a.innerText.length - b.innerText.length
	);

	if (matches.length > 0) {
		matches[0].scrollIntoView({
			block: 'center',
			behavior: 'auto'
		});
	}
''', [targetReason])

WebUI.delay(1)

String screenshotPath =
	RunConfiguration.getReportFolder() +
	'/Gambar_1.1_AHC_Correction_Awaiting_Approval.png'

WebUI.takeScreenshot(screenshotPath)

assert new File(screenshotPath).isFile() :
	'FAILED: File screenshot bukti tidak ditemukan.'

WebUI.comment(
	'PASSED: Screenshot pengajuan berhasil diambil.'
)

WebUI.comment(
	'Lokasi screenshot: ' + screenshotPath
)

WebUI.closeBrowser()
