import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import java.io.File

String baseUrl = 'https://andima-hrms-d3-week-4-w234.vercel.app/'

String targetSearch = search.toString().trim()

assert !targetSearch.isEmpty() :
	'FAILED: Variabel search tidak boleh kosong.'

String upper = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
String lower = 'abcdefghijklmnopqrstuvwxyz'

def makeObject = { String id, String xpath ->

	TestObject obj = new TestObject(id)

	obj.addProperty(
		'xpath',
		ConditionType.EQUALS,
		xpath
	)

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

TestObject menuDashboard = makeObject(
	'menuAttendanceProductivity',
	"//a[" +
	"(contains(translate(normalize-space(.),'${upper}','${lower}'),'attendance')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'productivity'))" +
	" or (contains(translate(normalize-space(.),'${upper}','${lower}'),'presensi')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'produktivitas'))]"
)

TestObject judulDashboard = makeObject(
	'judulAttendanceProductivity',
	"//h1[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'attendance & productivity')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'presensi & produktivitas')]"
)

TestObject searchInput = makeObject(
	'searchEmployeeAPD',
	"//input[" +
	"contains(translate(@placeholder,'${upper}','${lower}'),'search by name')" +
	" or contains(translate(@placeholder,'${upper}','${lower}'),'employee id')" +
	" or contains(translate(@placeholder,'${upper}','${lower}'),'cari nama')]"
)

def bacaHasilPencarian = { String nama ->

	return (Map) WebUI.executeJavaScript('''
        const target = arguments[0]
            .toLowerCase()
            .replace(/\\s+/g, ' ')
            .trim();

        const normal = text =>
            (text || '')
                .toLowerCase()
                .replace(/\\s+/g, ' ')
                .trim();

        const visible = element => {

            if (!element.getClientRects().length) {
                return false;
            }

            const style = getComputedStyle(element);

            return style.display !== 'none' &&
                style.visibility !== 'hidden';
        };

        const root =
            document.querySelector('main') ||
            document.querySelector('[role="main"]') ||
            document.body;

        const rows = Array.from(
            root.querySelectorAll(
                'tbody tr, [role="row"], article'
            )
        ).filter(visible);

        const matchedRows = rows.filter(row =>
            normal(row.innerText).includes(target)
        );

        const candidates = Array.from(
            root.querySelectorAll(
                'td, span, p, strong, h2, h3, h4, div, svg text'
            )
        ).filter(visible);

        const exact = candidates.filter(element => {
            return normal(element.textContent) === target;
        });

        let result = null;

        if (matchedRows.length > 0) {
            result = matchedRows[0];
        } else if (exact.length > 0) {
            result = exact[0];
        }

        const evidence = result
            ? (
                result.innerText ||
                result.textContent ||
                ''
            ).replace(/\\s+/g, ' ').trim()
            : '';

        const halaman = root.innerText || '';

        return {
            found: result !== null,
            evidence: evidence,
            rowCount: matchedRows.length,
            exactCount: exact.length,
            noData: /no data|tidak ada data|no records/i
                .test(halaman),
            pageText: halaman.slice(-1200)
        };
    ''', [nama])
}

def scrollKeHasil = { String nama ->

	return (Boolean) WebUI.executeJavaScript('''
        const target = arguments[0]
            .toLowerCase()
            .trim();

        const normal = text =>
            (text || '')
                .toLowerCase()
                .replace(/\\s+/g, ' ')
                .trim();

        const visible = element =>
            element.getClientRects().length > 0;

        const root =
            document.querySelector('main') ||
            document.querySelector('[role="main"]') ||
            document.body;

        const rows = Array.from(
            root.querySelectorAll(
                'tbody tr, [role="row"], article'
            )
        ).filter(visible);

        let element = rows.find(row =>
            normal(row.innerText).includes(target)
        );

        if (!element) {

            const candidates = Array.from(
                root.querySelectorAll(
                    'td, span, p, strong, h2, h3, h4, div, svg text'
                )
            ).filter(visible);

            element = candidates.find(el =>
                normal(el.textContent) === target
            );
        }

        if (!element) {
            return false;
        }

        element.scrollIntoView({
            behavior: 'instant',
            block: 'center'
        });

        return true;
    ''', [nama])
}

String folder = RunConfiguration.getReportFolder()

if (!folder) {
	folder = 'Screenshots'
}

new File(folder).mkdirs()

String screenshotDashboard =
	folder + '/TC_APD_Search_Positive_001_Dashboard.png'

String screenshotHasil =
	folder + '/TC_APD_Search_Positive_001_Hasil.png'

String screenshotLengkap =
	folder + '/TC_APD_Search_Positive_001_FullPage.png'

WebUI.openBrowser('')

try {

	WebUI.maximizeWindow()

	WebUI.navigateToUrl(baseUrl)

	WebUI.waitForElementVisible(emailInput, 20)

	WebUI.setText(
		emailInput,
		email.toString()
	)

	WebUI.waitForElementVisible(passwordInput, 20)

	WebUI.setMaskedText(
		passwordInput,
		password.toString()
	)

	WebUI.waitForElementClickable(loginButton, 20)

	WebUI.click(loginButton)

	boolean menuDitemukan = WebUI.waitForElementVisible(
		menuDashboard,
		20,
		FailureHandling.OPTIONAL
	)

	if (!menuDitemukan) {

		TestObject hrms = makeObject(
			'expandHRMS',
			"//button[normalize-space(.)='HRMS']"
		)

		if (WebUI.waitForElementClickable(
			hrms,
			3,
			FailureHandling.OPTIONAL
		)) {
			WebUI.click(hrms)
		}

		TestObject d3 = makeObject(
			'expandD3',
			"//button[normalize-space(.)='D3']"
		)

		if (WebUI.waitForElementClickable(
			d3,
			3,
			FailureHandling.OPTIONAL
		)) {
			WebUI.click(d3)
		}
	}

	WebUI.waitForElementClickable(
		menuDashboard,
		25
	)

	WebUI.click(menuDashboard)

	WebUI.waitForElementVisible(
		judulDashboard,
		25
	)

	WebUI.verifyElementVisible(judulDashboard)

	assert WebUI.getUrl().contains(
		'/attendance-productivity'
	) :
		'FAILED: Dashboard Attendance & Productivity tidak terbuka.'

	WebUI.scrollToElement(
		judulDashboard,
		10
	)

	WebUI.delay(3)

	WebUI.takeScreenshot(
		screenshotDashboard
	)

	assert new File(screenshotDashboard).isFile() :
		'FAILED: Screenshot dashboard tidak tersimpan.'

	WebUI.waitForElementVisible(
		searchInput,
		20
	)

	WebUI.waitForElementClickable(
		searchInput,
		20
	)

	WebUI.setText(
		searchInput,
		targetSearch
	)

	WebUI.verifyElementAttributeValue(
		searchInput,
		'value',
		targetSearch,
		10
	)

	boolean hasilDitemukan = false

	Map hasilAktual = [:]

	for (int i = 0; i < 30; i++) {

		hasilAktual = bacaHasilPencarian(
			targetSearch
		)

		if (hasilAktual.found == true) {

			hasilDitemukan = true
			break
		}

		WebUI.delay(1)
	}

	assert hasilDitemukan :
		'FAILED: Pegawai "' + targetSearch +
		'" tidak ditemukan pada hasil pencarian. ' +
		'Informasi halaman: ' +
		(hasilAktual.pageText ?: '')

	String buktiAktual = (
		hasilAktual.evidence ?: ''
	).toString()

	assert buktiAktual.toLowerCase().contains(
		targetSearch.toLowerCase()
	) :
		'FAILED: Nama pegawai pada hasil pencarian tidak sesuai.'

	boolean hasilTerlihat = scrollKeHasil(
		targetSearch
	)

	assert hasilTerlihat :
		'FAILED: Hasil pencarian tidak dapat ditampilkan.'

	WebUI.delay(3)

	WebUI.takeScreenshot(
		screenshotHasil
	)

	assert new File(screenshotHasil).isFile() :
		'FAILED: Screenshot hasil pencarian tidak tersimpan.'

	WebUI.takeFullPageScreenshot(
		screenshotLengkap
	)

	assert new File(screenshotLengkap).isFile() :
		'FAILED: Screenshot full page tidak tersimpan.'

	println('PASSED: Login berhasil.')

	println(
		'PASSED: Dashboard Attendance & Productivity terbuka.'
	)

	println(
		'PASSED: Pencarian pegawai berhasil.'
	)

	println('Kata kunci: ' + targetSearch)

	println('Hasil aktual: ' + buktiAktual)

	println(
		'Screenshot dashboard: ' + screenshotDashboard
	)

	println(
		'Screenshot hasil pencarian: ' + screenshotHasil
	)

	println(
		'Screenshot full page: ' + screenshotLengkap
	)

} finally {

	WebUI.closeBrowser()

}
