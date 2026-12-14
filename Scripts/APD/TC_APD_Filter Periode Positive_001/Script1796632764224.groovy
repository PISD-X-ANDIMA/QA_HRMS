import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import java.io.File
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter

String baseUrl = 'https://andima-hrms-d3-week-4-w234.vercel.app/'

LocalDate fromDate = LocalDate.parse(
	startDate.toString().trim(),
	DateTimeFormatter.ISO_LOCAL_DATE
)

LocalDate toDate = LocalDate.parse(
	endDate.toString().trim(),
	DateTimeFormatter.ISO_LOCAL_DATE
)

assert !fromDate.isAfter(toDate) :
	'FAILED: From date melebihi To date.'

String upper = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
String lower = 'abcdefghijklmnopqrstuvwxyz'

def makeObject = { String id, String xpath ->
	TestObject obj = new TestObject(id)
	obj.addProperty('xpath', ConditionType.EQUALS, xpath)
	return obj
}

Map<Integer, List<String>> bulan = [
	1: ['jan'],
	2: ['feb'],
	3: ['mar'],
	4: ['apr'],
	5: ['may', 'mei'],
	6: ['jun'],
	7: ['jul'],
	8: ['aug', 'agu', 'ags'],
	9: ['sep'],
	10: ['oct', 'okt'],
	11: ['nov'],
	12: ['dec', 'des']
]

def parseTanggal = { String teks ->

	def match = (teks ?: '') =~
		/(?i)(\d{1,2})\s+([a-z]+)\s+(\d{4})/

	if (!match.find()) {
		return null
	}

	int hari = Integer.parseInt(match.group(1))
	String nama = match.group(2).toLowerCase()
	int tahun = Integer.parseInt(match.group(3))

	int nomorBulan = 0

	bulan.each { Integer nomor, List<String> aliases ->
		if (aliases.any { String alias ->
			nama.startsWith(alias)
		}) {
			nomorBulan = nomor
		}
	}

	if (nomorBulan == 0) {
		return null
	}

	return LocalDate.of(tahun, nomorBulan, hari)
}

def kalenderInfo = {

	return (Map) WebUI.executeJavaScript('''
        const visible = e =>
            e.getClientRects().length > 0 &&
            getComputedStyle(e).visibility !== 'hidden';

        const roots = Array.from(
            document.querySelectorAll(
                '.rdp, .react-datepicker, [role="grid"]'
            )
        ).filter(visible);

        const root = roots.find(
            e => e.querySelector('[data-day]')
        ) || roots[0];

        if (!root) {
            return {
                found: false,
                month: '',
                caption: ''
            };
        }

        const cells = Array.from(
            root.querySelectorAll('[data-day]')
        ).filter(visible);

        const counts = {};

        for (const cell of cells) {

            const date = cell.getAttribute('data-day') || '';

            if (!/^\\d{4}-\\d{2}-\\d{2}$/.test(date)) {
                continue;
            }

            const outside =
                cell.matches('[data-outside]') ||
                !!cell.closest(
                    '[data-outside], .rdp-outside'
                );

            if (!outside) {
                const month = date.slice(0, 7);
                counts[month] = (counts[month] || 0) + 1;
            }
        }

        const months = Object.keys(counts).sort(
            (a, b) => counts[b] - counts[a]
        );

        let month = months[0] || '';

        if (!month) {
            const withMonth = root.querySelector(
                '[data-month]'
            );

            const value = withMonth
                ? withMonth.getAttribute('data-month')
                : '';

            if (/^\\d{4}-\\d{2}$/.test(value)) {
                month = value;
            }
        }

        const caption = Array.from(
            root.querySelectorAll(
                '.rdp-caption_label, .rdp-month_caption, ' +
                '.react-datepicker__current-month'
            )
        ).map(e => (e.textContent || '').trim())
         .find(Boolean) || '';

        return {
            found: true,
            month: month,
            caption: caption
        };
    ''', [])
}

def klikTanggal = { LocalDate tanggal ->

	Boolean berhasil = (Boolean) WebUI.executeJavaScript('''
        const target = arguments[0];
        const dayNumber = Number(target.slice(8, 10));

        const visible = e =>
            e.getClientRects().length > 0;

        const roots = Array.from(
            document.querySelectorAll(
                '.rdp, .react-datepicker, [role="grid"]'
            )
        ).filter(visible);

        const root = roots.find(
            e => e.querySelector('[data-day]')
        ) || roots[0];

        if (!root) return false;

        const cells = Array.from(
            root.querySelectorAll('[data-day]')
        );

        let day = cells.find(cell => {

            const outside =
                cell.matches('[data-outside]') ||
                !!cell.closest(
                    '[data-outside], .rdp-outside'
                );

            return cell.getAttribute('data-day') === target &&
                !outside;
        });

        let button = day
            ? (day.matches('button')
                ? day
                : day.querySelector('button'))
            : null;

        if (!button) {

            button = Array.from(
                root.querySelectorAll('button')
            ).find(b => {

                const text = (
                    b.textContent || ''
                ).trim();

                const outside = !!b.closest(
                    '[data-outside], .rdp-outside'
                );

                return /^\\d{1,2}$/.test(text) &&
                    Number(text) === dayNumber &&
                    !outside;
            });
        }

        if (!button || !visible(button) || button.disabled) {
            return false;
        }

        button.click();
        return true;
    ''', [tanggal.toString()])

	return berhasil == true
}

def pindahBulan = { boolean maju ->

	Boolean berhasil = (Boolean) WebUI.executeJavaScript('''
        const maju = arguments[0];

        const visible = e =>
            e.getClientRects().length > 0;

        const roots = Array.from(
            document.querySelectorAll(
                '.rdp, .react-datepicker, [role="grid"]'
            )
        ).filter(visible);

        const root = roots.find(
            e => e.querySelector('[data-day]')
        ) || roots[0];

        if (!root) return false;

        const scope = root.matches('[role="grid"]')
            ? root.closest('[role="dialog"]') || document
            : root;

        const button = Array.from(
            scope.querySelectorAll('button')
        ).find(b => {

            if (!visible(b) || b.disabled) {
                return false;
            }

            const cls = String(b.className || '');
            const aria = (
                b.getAttribute('aria-label') || ''
            ).toLowerCase();

            if (maju) {
                return cls.includes('button_next') ||
                    cls.includes('nav_button_next') ||
                    /next month|next|berikut/.test(aria);
            }

            return cls.includes('button_previous') ||
                cls.includes('nav_button_previous') ||
                /previous month|previous|sebelumnya/.test(aria);
        });

        if (!button) return false;

        button.click();
        return true;
    ''', [maju])

	return berhasil == true
}

def pilihTanggal = { TestObject tombol, LocalDate target ->

	WebUI.waitForElementVisible(tombol, 15)

	String teksAwal = WebUI.getText(tombol).trim()
	LocalDate tanggalAwal = parseTanggal(teksAwal)

	if (tanggalAwal != null && tanggalAwal.isEqual(target)) {
		println('Tanggal sudah sesuai: ' + target)
		return
	}

	WebUI.scrollToElement(tombol, 10)
	WebUI.waitForElementClickable(tombol, 15)
	WebUI.click(tombol)

	WebUI.delay(1)

	YearMonth perkiraan = tanggalAwal != null ?
		YearMonth.from(tanggalAwal) :
		YearMonth.now()

	YearMonth bulanTarget = YearMonth.from(target)

	boolean dipilih = false

	for (int i = 0; i < 96; i++) {

		Map info = kalenderInfo()

		assert info.found == true :
			'FAILED: Popup kalender tidak ditemukan.'

		YearMonth aktif = perkiraan
		String nilaiBulan = (info.month ?: '').toString()

		if (nilaiBulan ==~ /\d{4}-\d{2}/) {

			aktif = YearMonth.parse(nilaiBulan)

		} else {

			LocalDate captionDate = parseTanggal(
				'1 ' + (info.caption ?: '').toString()
			)

			if (captionDate != null) {
				aktif = YearMonth.from(captionDate)
			}
		}

		if (aktif == bulanTarget) {

			dipilih = klikTanggal(target)
			break
		}

		boolean maju = aktif.isBefore(bulanTarget)

		assert pindahBulan(maju) :
			'FAILED: Navigasi bulan kalender gagal. ' +
			'Bulan aktif: ' + aktif +
			'. Target: ' + bulanTarget

		perkiraan = maju ?
			aktif.plusMonths(1) :
			aktif.minusMonths(1)

		WebUI.delay(1)
	}

	assert dipilih :
		'FAILED: Tanggal ' + target +
		' tidak dapat dipilih.'

	WebUI.delay(1)

	String tampilan = WebUI.getText(tombol).trim()
	LocalDate aktual = parseTanggal(tampilan)

	assert aktual != null && aktual.isEqual(target) :
		'FAILED: Tanggal terpilih tidak sesuai. ' +
		'Expected: ' + target +
		', Actual: ' + tampilan

	println('PASSED: Tanggal terpilih ' + target)
}

def bacaKpi = { String nama ->

	return WebUI.executeJavaScript('''
        const target = arguments[0].toLowerCase();

        const normalize = s =>
            (s || '').replace(/\\s+/g, ' ').trim();

        const labels = Array.from(
            document.querySelectorAll(
                'p, span, div, h2, h3, h4'
            )
        ).filter(el => {

            if (!el.getClientRects().length) {
                return false;
            }

            return normalize(el.textContent).toLowerCase()
                === target;
        });

        for (const label of labels) {

            let parent = label.parentElement;

            for (let i = 0; i < 5 && parent; i++) {

                const text = parent.innerText || '';

                if (text.length > 250) break;

                const lines = text.split('\\n')
                    .map(normalize)
                    .filter(Boolean);

                const numbers = lines.filter(
                    x => /^\\d+$/.test(x)
                );

                if (numbers.length === 1) {
                    return Number(numbers[0]);
                }

                parent = parent.parentElement;
            }
        }

        return null;
    ''', [nama])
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

TestObject menuDashboard = makeObject(
	'menuAttendanceProductivity',
	"//a[" +
	"(contains(translate(normalize-space(.),'${upper}','${lower}'),'attendance')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'productivity'))" +
	" or (contains(translate(normalize-space(.),'${upper}','${lower}'),'presensi')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'produktivitas'))]"
)

TestObject judulDashboard = makeObject(
	'judulDashboard',
	"//h1[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'productivity')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'produktivitas')]"
)

TestObject tombolFrom = makeObject(
	'tanggalFrom',
	"//*[self::label or self::p or self::span]" +
	"[normalize-space(.)='From' or normalize-space(.)='Dari']" +
	"/following::button[1]"
)

TestObject tombolTo = makeObject(
	'tanggalTo',
	"//*[self::label or self::p or self::span]" +
	"[normalize-space(.)='To' or normalize-space(.)='Sampai']" +
	"/following::button[1]"
)

String folder = RunConfiguration.getReportFolder()

if (!folder) {
	folder = 'Screenshots'
}

new File(folder).mkdirs()

String screenshotHasil =
	folder + '/TC_APD_Filter_Periode_Positive_001.png'

WebUI.openBrowser('')

try {

	WebUI.maximizeWindow()
	WebUI.navigateToUrl(baseUrl)

	WebUI.waitForElementVisible(emailInput, 20)
	WebUI.setText(emailInput, email.toString())

	WebUI.waitForElementVisible(passwordInput, 20)
	WebUI.setMaskedText(passwordInput, password.toString())

	WebUI.waitForElementClickable(loginButton, 20)
	WebUI.click(loginButton)

	boolean menuAda = WebUI.waitForElementVisible(
		menuDashboard,
		15,
		FailureHandling.OPTIONAL
	)

	if (!menuAda) {

		TestObject hrms = makeObject(
			'menuHRMS',
			"//button[normalize-space(.)='HRMS']"
		)

		if (WebUI.waitForElementClickable(
			hrms, 3, FailureHandling.OPTIONAL
		)) {
			WebUI.click(hrms)
		}

		TestObject d3 = makeObject(
			'menuD3',
			"//button[normalize-space(.)='D3']"
		)

		if (WebUI.waitForElementClickable(
			d3, 3, FailureHandling.OPTIONAL
		)) {
			WebUI.click(d3)
		}
	}

	WebUI.waitForElementClickable(menuDashboard, 25)
	WebUI.click(menuDashboard)

	WebUI.waitForElementVisible(judulDashboard, 25)
	WebUI.verifyElementVisible(judulDashboard)

	pilihTanggal(tombolFrom, fromDate)
	pilihTanggal(tombolTo, toDate)

	LocalDate fromAktual = parseTanggal(
		WebUI.getText(tombolFrom).trim()
	)

	LocalDate toAktual = parseTanggal(
		WebUI.getText(tombolTo).trim()
	)

	assert fromDate.equals(fromAktual) :
		'FAILED: Tanggal From tidak sesuai.'

	assert toDate.equals(toAktual) :
		'FAILED: Tanggal To tidak sesuai.'

	List<String> namaKpi = [
		'Total data',
		'Present',
		'Under 7 hours',
		'Absent',
		'Leave'
	]

	Map<String, Object> hasilKpi = [:]
	boolean dataTersedia = false

	for (int i = 0; i < 25; i++) {

		hasilKpi.clear()

		namaKpi.each { String nama ->
			hasilKpi[nama] = bacaKpi(nama)
		}

		boolean semuaTerbaca = hasilKpi.values().every {
			it instanceof Number && it.intValue() >= 0
		}

		if (semuaTerbaca &&
			((Number) hasilKpi['Total data']).intValue() > 0) {

			dataTersedia = true
			break
		}

		WebUI.delay(1)
	}

	assert dataTersedia :
		'FAILED: Filter tidak menghasilkan data presensi. ' +
		'Periode: ' + fromDate + ' sampai ' + toDate +
		'. KPI: ' + hasilKpi

	WebUI.scrollToElement(judulDashboard, 10)
	WebUI.delay(3)

	WebUI.verifyElementVisible(judulDashboard)

	WebUI.takeScreenshot(screenshotHasil)

	assert new File(screenshotHasil).isFile() :
		'FAILED: Screenshot hasil filter tidak tersimpan.'

	println('PASSED: Attendance & Productivity terbuka.')
	println('PASSED: Filter periode berhasil diterapkan.')
	println('From: ' + fromDate)
	println('To: ' + toDate)
	println('Total data: ' + hasilKpi['Total data'])
	println('Present: ' + hasilKpi['Present'])
	println('Under 7 hours: ' + hasilKpi['Under 7 hours'])
	println('Absent: ' + hasilKpi['Absent'])
	println('Leave: ' + hasilKpi['Leave'])
	println('Screenshot: ' + screenshotHasil)

} finally {

	WebUI.closeBrowser()

}
