import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

String baseUrl = 'https://andima-hrms-d3-week-4-w234.vercel.app/'

String targetTime = correctionTime.toString().trim()
String targetNote = note.toString().trim()
String targetReason = reason.toString().trim()

String upper = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
String lower = 'abcdefghijklmnopqrstuvwxyz'

// VALIDASI VARIABEL

assert targetTime ==~ /(?:[01]\d|2[0-3]):[0-5]\d/ :
	'FAILED: correctionTime harus menggunakan format HH:mm.'

assert !targetNote.isEmpty() :
	'FAILED: Variabel note tidak boleh kosong.'

assert targetReason.length() >= 10 :
	'FAILED: Alasan koreksi minimal 10 karakter.'

// HELPER OBJECT

def makeObject = { String id, String xpath ->
	TestObject obj = new TestObject(id)
	obj.addProperty(
		'xpath',
		ConditionType.EQUALS,
		xpath
	)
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
                    element: el,
                    text: text
                };
            }

            return null;
        })
        .filter(Boolean)
        .sort((a, b) =>
            a.text.length - b.text.length
        );

        const result = candidates[0];

        return {
            found: Boolean(result),
            text: result ? result.text : ''
        };
    ''', [alasan])
}

// OBJECT LOGIN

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

// OBJECT NAVIGASI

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

// OBJECT FORM CORRECTION

TestObject judulModal = makeObject(
	'judulModalCorrection',
	"//*[self::h2 or self::h3][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'submit attendance correction')]"
)

TestObject correctionDropdown = makeObject(
	'correctionTypeClockOut',
	"//select[option[" +
	"translate(@value,'${upper}','${lower}')='clock_out'" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'correct clock out')]]"
)

TestObject correctionTimeInput = makeObject(
	'correctClockOut',
	"//input[@type='time' and not(@disabled)]"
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

// STEP 1 - OPEN BROWSER

WebUI.openBrowser('')
WebUI.maximizeWindow()

// STEP 2 - NAVIGATE URL

WebUI.navigateToUrl(baseUrl)

// STEP 3 - INPUT EMAIL

WebUI.waitForElementVisible(emailInput, 20)

WebUI.setText(
	emailInput,
	email.toString()
)

// STEP 4 - INPUT PASSWORD

WebUI.waitForElementVisible(passwordInput, 20)

WebUI.setMaskedText(
	passwordInput,
	password.toString()
)

// STEP 5 - LOGIN

WebUI.waitForElementClickable(loginButton, 20)
WebUI.click(loginButton)

// STEP 6 - NAVIGASI RIWAYAT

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
		tombolHRMS, 3,
		FailureHandling.OPTIONAL
	)) {
		WebUI.click(tombolHRMS)
	}

	TestObject tombolD3 = makeObject(
		'expandD3',
		"//button[normalize-space(.)='D3']"
	)

	if (WebUI.waitForElementClickable(
		tombolD3, 3,
		FailureHandling.OPTIONAL
	)) {
		WebUI.click(tombolD3)
	}
}

WebUI.waitForElementClickable(menuRiwayat, 20)
WebUI.click(menuRiwayat)

// STEP 7 - VERIFY HALAMAN

WebUI.waitForElementVisible(
	judulMyAttendance,
	25
)

WebUI.verifyMatch(
	WebUI.getText(judulMyAttendance).trim(),
	'(?is).*(my attendance history|riwayat presensi saya).*',
	true
)

WebUI.comment(
	'PASSED: Halaman My Attendance History terbuka.'
)

// STEP 8 - BUKA FORM CORRECTION

WebUI.waitForElementClickable(
	submitCorrection,
	20
)

WebUI.click(submitCorrection)

WebUI.waitForElementVisible(
	judulModal,
	15
)

// STEP 9 - SELECT CORRECT CLOCK OUT

WebUI.waitForElementVisible(
	correctionDropdown,
	15
)

WebUI.selectOptionByValue(
	correctionDropdown,
	'CLOCK_OUT',
	false
)

WebUI.verifyElementAttributeValue(
	correctionDropdown,
	'value',
	'CLOCK_OUT',
	10
)

WebUI.comment(
	'PASSED: Correction type CLOCK_OUT berhasil dipilih.'
)

// STEP 10 - INPUT JAM CLOCK OUT

WebUI.waitForElementVisible(
	correctionTimeInput,
	15
)

WebUI.waitForElementClickable(
	correctionTimeInput,
	15
)

def timeElement = WebUI.findWebElement(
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

WebUI.comment(
	'Jam Clock Out baru: ' + targetTime
)

// STEP 11 - INPUT NOTE

WebUI.waitForElementVisible(
	noteInput,
	15
)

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

// STEP 12 - INPUT REASON

WebUI.waitForElementVisible(
	reasonInput,
	15
)

WebUI.setText(
	reasonInput,
	targetReason
)

WebUI.verifyElementAttributeValue(
	reasonInput,
	'value',
	targetReason,
	10
)

// STEP 13 - VERIFY DATA SEBELUM SUBMIT

WebUI.verifyElementAttributeValue(
	correctionDropdown,
	'value',
	'CLOCK_OUT',
	10
)

WebUI.verifyElementAttributeValue(
	correctionTimeInput,
	'value',
	targetTime,
	10
)

WebUI.comment(
	'Correction type: CLOCK_OUT'
)

WebUI.comment(
	'Correction time: ' + targetTime
)

WebUI.comment(
	'Note: ' + targetNote
)

WebUI.comment(
	'Reason: ' + targetReason
)

// CEK PENGAJUAN LAMA

def buktiSebelum = bacaBukti(
	targetReason
)

assert buktiSebelum.found != true :
	'FAILED: Sudah ada permintaan pending ' +
	'dengan alasan yang sama. Gunakan data baru.'

// STEP 14 - SUBMIT REQUEST

WebUI.waitForElementClickable(
	submitRequest,
	20
)

WebUI.click(submitRequest)

// STEP 15 - VERIFY AWAITING APPROVAL

boolean pengajuanBerhasil = false

Map buktiSesudah = [:]

for (int i = 0; i < 30; i++) {

	def hasil = bacaBukti(
		targetReason
	)

	if (
		hasil instanceof Map &&
		hasil.found == true
	) {
		buktiSesudah = (Map) hasil
		pengajuanBerhasil = true
		break
	}

	WebUI.delay(1)
}

if (!pengajuanBerhasil) {

	throw new AssertionError(
		'FAILED: Correction Request CLOCK_OUT ' +
		'dengan status Awaiting approval ' +
		'tidak ditemukan. Pesan aktual: ' +
		bacaHalaman().takeRight(1500)
	)
}

assert (
	buktiSesudah.text.contains('awaiting approval') ||
	buktiSesudah.text.contains('menunggu persetujuan')
) :
	'FAILED: Status pengajuan tidak sesuai.'

assert buktiSesudah.text.contains(
	targetReason.toLowerCase().replaceAll(/\s+/, ' ')
) :
	'FAILED: Alasan pengajuan tidak sesuai.'

WebUI.comment(
	'PASSED: Correction Request berhasil diajukan.'
)

WebUI.comment(
	'PASSED: Status Awaiting approval ditemukan.'
)

WebUI.comment(
	'Jenis koreksi: CLOCK_OUT'
)

WebUI.comment(
	'Jam koreksi: ' + targetTime
)

WebUI.comment(
	'Bukti aktual: ' +
	buktiSesudah.text.take(700)
)

// STEP 16 - SCROLL KE BUKTI

WebUI.executeJavaScript('''
	const reason = arguments[0]
		.toLowerCase()
		.trim();

	const candidates = Array.from(
		document.querySelectorAll(
			'article,section,li,div'
		)
	).filter(el => {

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

// STEP 17 - CAPTURE SCREENSHOT

String screenshotPath =
	RunConfiguration.getReportFolder() +
	'/Gambar_1.2_AHC_Correction_ClockOut_Positive.png'

WebUI.takeScreenshot(
	screenshotPath
)

assert new File(screenshotPath).isFile() :
	'FAILED: Screenshot bukti tidak ditemukan.'

WebUI.comment(
	'PASSED: Screenshot berhasil disimpan.'
)

WebUI.comment(
	'Lokasi screenshot: ' + screenshotPath
)

// STEP 18 - CLOSE BROWSER

WebUI.closeBrowser()
