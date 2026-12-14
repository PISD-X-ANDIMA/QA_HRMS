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
	'FAILED: Tanggal mulai melebihi tanggal akhir.'

String upper = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
String lower = 'abcdefghijklmnopqrstuvwxyz'

def makeObject = { String id, String xpath ->
	TestObject obj = new TestObject(id)
	obj.addProperty('xpath', ConditionType.EQUALS, xpath)
	return obj
}

def bacaHalaman = {
	return (
		WebUI.executeJavaScript(
			'return document.body.innerText || "";', []
		) ?: ''
	).toString()
}

Map<Integer, List<String>> namaBulan = [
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

def bacaTanggalTombol = { String teks ->

	def hasil = (teks ?: '') =~
		/(?i)(\d{1,2})\s+([a-z]+)\s+(\d{4})/

	if (!hasil.find()) {
		return null
	}

	int hari = Integer.parseInt(hasil.group(1))
	String bulanTeks = hasil.group(2).toLowerCase()
	int tahun = Integer.parseInt(hasil.group(3))

	int bulan = 0

	namaBulan.each { Integer nomor, List<String> aliases ->
		if (aliases.any { String alias ->
			bulanTeks.startsWith(alias)
		}) {
			bulan = nomor
		}
	}

	if (bulan == 0) {
		return null
	}

	return LocalDate.of(tahun, bulan, hari)
}

def bacaKalender = {

	Map hasil = (Map) WebUI.executeJavaScript('''
        const visible = e =>
            e.getClientRects().length > 0 &&
            getComputedStyle(e).visibility !== 'hidden';

        const roots = Array.from(
            document.querySelectorAll(
                '.rdp, [data-rdp], .react-datepicker, [role="grid"]'
            )
        ).filter(visible);

        const root = roots.find(
            e => e.querySelector('[data-day]')
        ) || roots[0];

        if (!root) {
            return {
                found: false,
                month: '',
                days: 0
            };
        }

        const cells = Array.from(
            root.querySelectorAll('[data-day]')
        ).filter(visible);

        const valid = cells.filter(cell => {
            const value = cell.getAttribute('data-day') || '';

            const outside =
                cell.matches('[data-outside]') ||
                !!cell.closest(
                    '[data-outside], .rdp-outside'
                );

            return /^\\d{4}-\\d{2}-\\d{2}$/.test(value) &&
                !outside;
        });

        let month = '';

        if (valid.length) {
            month = valid[0]
                .getAttribute('data-day')
                .slice(0, 7);
        }

        if (!month) {
            const grids = Array.from(
                root.querySelectorAll(
                    '[data-month], [aria-label], .rdp-caption_label'
                )
            );

            for (const item of grids) {
                const value =
                    item.getAttribute('data-month') || '';

                if (/^\\d{4}-\\d{2}$/.test(value)) {
                    month = value;
                    break;
                }
            }
        }

        return {
            found: true,
            month: month,
            days: cells.length
        };
    ''', [])

	return hasil ?: [:]
}

def navigasiKalender = { boolean maju ->

	Boolean berhasil = (Boolean) WebUI.executeJavaScript('''
        const maju = arguments[0];

        const visible = e =>
            e.getClientRects().length > 0;

        const roots = Array.from(
            document.querySelectorAll(
                '.rdp, [data-rdp], .react-datepicker, [role="grid"]'
            )
        ).filter(visible);

        const root = roots.find(
            e => e.querySelector('[data-day]')
        ) || roots[0];

        if (!root) return false;

        const scope = root.matches('[role="grid"]')
            ? root.closest('[role="dialog"]') || document
            : root;

        const buttons = Array.from(
            scope.querySelectorAll('button')
        );

        const button = buttons.find(b => {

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

def klikHariKalender = { LocalDate tanggal ->

	Boolean berhasil = (Boolean) WebUI.executeJavaScript('''
        const target = arguments[0];
        const day = Number(target.slice(8, 10));

        const visible = e =>
            e.getClientRects().length > 0;

        const roots = Array.from(
            document.querySelectorAll(
                '.rdp, [data-rdp], .react-datepicker, [role="grid"]'
            )
        ).filter(visible);

        const root = roots.find(
            e => e.querySelector('[data-day]')
        ) || roots[0];

        if (!root) return false;

        const cells = Array.from(
            root.querySelectorAll('[data-day]')
        );

        const cell = cells.find(e => {

            const outside =
                e.matches('[data-outside]') ||
                !!e.closest(
                    '[data-outside], .rdp-outside'
                );

            return e.getAttribute('data-day') === target &&
                !outside;
        });

        let button = null;

        if (cell) {
            button = cell.matches('button')
                ? cell
                : cell.querySelector('button');
        }

        if (!button) {

            const candidates = Array.from(
                root.querySelectorAll('button')
            );

            button = candidates.find(b => {

                const text = (
                    b.textContent || ''
                ).trim();

                const isDay =
                    /^\\d{1,2}$/.test(text) &&
                    Number(text) === day;

                const outside = !!b.closest(
                    '[data-outside], .rdp-outside'
                );

                return isDay && !outside;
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

def pilihTanggal = { TestObject tombol, LocalDate target ->

	String teksAwal = WebUI.getText(tombol).trim()
	LocalDate tanggalAwal = bacaTanggalTombol(teksAwal)

	if (tanggalAwal != null && tanggalAwal.isEqual(target)) {
		println('Tanggal sudah sesuai: ' + target)
		return
	}

	WebUI.scrollToElement(tombol, 10)
	WebUI.waitForElementClickable(tombol, 15)
	WebUI.click(tombol)

	WebUI.delay(1)

	YearMonth bulanPerkiraan = tanggalAwal != null ?
		YearMonth.from(tanggalAwal) :
		YearMonth.now()

	YearMonth bulanTarget = YearMonth.from(target)

	boolean berhasil = false
	Map infoTerakhir = [:]

	for (int i = 0; i < 96; i++) {

		Map info = bacaKalender()
		infoTerakhir = info

		assert info.found == true :
			'FAILED: Popup kalender tidak ditemukan. ' +
			'Periksa struktur date picker.'

		YearMonth bulanAktual = bulanPerkiraan

		String monthValue = (
			info.month ?: ''
		).toString()

		if (monthValue ==~ /\d{4}-\d{2}/) {
			bulanAktual = YearMonth.parse(monthValue)
		}

		if (bulanAktual == bulanTarget) {

			berhasil = klikHariKalender(target)
			break
		}

		boolean maju = bulanAktual.isBefore(bulanTarget)

		assert navigasiKalender(maju) :
			'FAILED: Tidak dapat navigasi bulan kalender. ' +
			'Bulan terdeteksi: ' + bulanAktual +
			'. Target: ' + bulanTarget +
			'. Data kalender: ' + info

		bulanPerkiraan = maju ?
			bulanAktual.plusMonths(1) :
			bulanAktual.minusMonths(1)

		WebUI.delay(1)
	}

	assert berhasil :
		'FAILED: Tanggal ' + target +
		' tidak berhasil dipilih. Kalender: ' + infoTerakhir

	WebUI.delay(1)

	String teksAkhir = WebUI.getText(tombol).trim()
	LocalDate tanggalTerpilih = bacaTanggalTombol(teksAkhir)

	assert tanggalTerpilih != null &&
		tanggalTerpilih.isEqual(target) :
		'FAILED: Tanggal pada tombol tidak sesuai. ' +
		'Target: ' + target +
		'. Aktual: ' + teksAkhir

	println('Tanggal berhasil dipilih: ' + target)
}

def bacaKpi = { String label ->

	return WebUI.executeJavaScript('''
        const target = arguments[0].toLowerCase();

        const normalize = text =>
            (text || '').replace(/\\s+/g, ' ').trim();

        const elements = Array.from(
            document.querySelectorAll(
                'p, span, div, h2, h3, h4'
            )
        ).filter(el => {

            if (!el.getClientRects().length) return false;

            return normalize(el.textContent).toLowerCase()
                === target;
        });

        for (const el of elements) {

            let parent = el.parentElement;

            for (let i = 0; i < 4 && parent; i++) {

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
    ''', [label])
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

TestObject fromButton = makeObject(
	'fromDate',
	"//*[normalize-space(text())='From' or normalize-space(text())='Dari']/following::button[1]"
)

TestObject toButton = makeObject(
	'toDate',
	"//*[normalize-space(text())='To' or normalize-space(text())='Sampai']/following::button[1]"
)

TestObject noWorkHour = makeObject(
	'noWorkHourData',
	"//*[normalize-space(.)='No work-hour data for this period.']"
)

TestObject noProductivity = makeObject(
	'noProductivityData',
	"//*[normalize-space(.)='No data yet.']"
)

String folder = RunConfiguration.getReportFolder()

if (!folder) {
	folder = 'Screenshots'
}

new File(folder).mkdirs()

String screenshotAwal =
	folder + '/TC_APD_Dashboard_Sebelum_Filter.png'

String screenshotKpi =
	folder + '/TC_APD_Filter_Negative_001_KPI.png'

String screenshotKosong =
	folder + '/TC_APD_Filter_Negative_001_No_Data.png'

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
		menuDashboard, 15, FailureHandling.OPTIONAL
	)

	if (!menuAda) {

		TestObject hrms = makeObject(
			'hrmsMenu',
			"//button[normalize-space(.)='HRMS']"
		)

		if (WebUI.waitForElementClickable(
			hrms, 3, FailureHandling.OPTIONAL
		)) {
			WebUI.click(hrms)
		}

		TestObject d3 = makeObject(
			'd3Menu',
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

	WebUI.scrollToElement(judulDashboard, 10)
	WebUI.delay(3)

	WebUI.takeScreenshot(screenshotAwal)

	assert new File(screenshotAwal).isFile() :
		'FAILED: Screenshot dashboard awal gagal disimpan.'

	pilihTanggal(fromButton, fromDate)
	pilihTanggal(toButton, toDate)

	WebUI.delay(3)

	List<String> namaKpi = [
		'Total data',
		'Present',
		'Under 7 hours',
		'Absent',
		'Leave'
	]

	Map<String, Object> hasilKpi = [:]
	boolean kosong = false

	for (int i = 0; i < 20; i++) {

		hasilKpi.clear()

		namaKpi.each { String nama ->
			hasilKpi[nama] = bacaKpi(nama)
		}

		boolean semuaNol = hasilKpi.values().every {
			it instanceof Number && it.intValue() == 0
		}

		boolean grafikKosong = WebUI.waitForElementVisible(
			noWorkHour, 1, FailureHandling.OPTIONAL
		)

		boolean produktivitasKosong =
			WebUI.waitForElementVisible(
				noProductivity, 1, FailureHandling.OPTIONAL
			)

		if (semuaNol &&
			grafikKosong &&
			produktivitasKosong) {

			kosong = true
			break
		}

		WebUI.delay(1)
	}

	assert kosong :
		'FAILED: Dashboard belum menampilkan data kosong. ' +
		'KPI: ' + hasilKpi +
		'. Teks: ' + bacaHalaman().takeRight(900)

	WebUI.scrollToElement(judulDashboard, 10)
	WebUI.delay(1)

	WebUI.takeScreenshot(screenshotKpi)

	assert new File(screenshotKpi).isFile() :
		'FAILED: Screenshot KPI tidak tersimpan.'

	WebUI.scrollToElement(noWorkHour, 10)
	WebUI.delay(3)

	WebUI.verifyElementVisible(noWorkHour)
	WebUI.verifyElementVisible(noProductivity)

	WebUI.takeScreenshot(screenshotKosong)

	assert new File(screenshotKosong).isFile() :
		'FAILED: Screenshot grafik tidak tersimpan.'

	println('PASSED: Filter periode berhasil diterapkan.')
	println('From: ' + fromDate)
	println('To: ' + toDate)
	println('KPI: ' + hasilKpi)
	println('PASSED: Semua KPI bernilai 0.')
	println('PASSED: No work-hour data for this period.')
	println('PASSED: No data yet.')
	println('Screenshot KPI: ' + screenshotKpi)
	println('Screenshot grafik: ' + screenshotKosong)

} finally {

	WebUI.closeBrowser()

}
