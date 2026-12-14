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

def bacaDashboard = {

	return (Map) WebUI.executeJavaScript('''
        const visible = el => {

            if (!el.getClientRects().length) {
                return false;
            }

            const style = getComputedStyle(el);

            return style.visibility !== 'hidden' &&
                style.display !== 'none';
        };

        const normalize = value =>
            (value || '')
                .replace(/\\s+/g, ' ')
                .trim()
                .toLowerCase();

        const root =
            document.querySelector('main') ||
            document.querySelector('[role="main"]') ||
            document.body;

        const labels = Array.from(
            root.querySelectorAll(
                'p, span, div, h2, h3, h4'
            )
        ).filter(visible);

        const labelTotal = labels.find(el =>
            normalize(el.textContent) === 'total data'
        );

        let totalData = null;

        if (labelTotal) {

            let parent = labelTotal.parentElement;

            for (let i = 0; i < 5 && parent; i++) {

                const text = parent.innerText || '';

                if (text.length > 250) {
                    break;
                }

                const angka = text.split('\\n')
                    .map(s => s.trim())
                    .filter(s => /^[0-9]+$/.test(s));

                if (angka.length === 1) {
                    totalData = Number(angka[0]);
                    break;
                }

                parent = parent.parentElement;
            }
        }

        const pesanKosong = labels
            .map(el => (el.innerText || '').trim())
            .filter(text =>
                text.length > 0 &&
                text.length < 180
            )
            .filter(text =>
                /no attendance data|no matching records|no results found|no matching employees|no employees found|no records found|tidak ada data presensi|tidak ada hasil pencarian|data tidak ditemukan|tidak ditemukan data/i
                    .test(text)
            )
            .filter((text, index, array) =>
                array.indexOf(text) === index
            );

        const baris = Array.from(
            root.querySelectorAll(
                'tbody tr, [role="row"]'
            )
        ).filter(visible)
         .map(el =>
            (el.innerText || '')
                .replace(/\\s+/g, ' ')
                .trim()
         )
         .filter(Boolean);

        return {
            totalData: totalData,
            pesanKosong: pesanKosong,
            baris: baris,
            url: location.href
        };
    ''', [])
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

String folder = RunConfiguration.getReportFolder()

if (!folder) {
	folder = 'Screenshots'
}

new File(folder).mkdirs()

String screenshotDashboard =
	folder + '/TC_APD_Search_Negative_001_Dashboard.png'

String screenshotHasil =
	folder + '/TC_APD_Search_Negative_001_No_Data.png'

String screenshotFull =
	folder + '/TC_APD_Search_Negative_001_FullPage.png'

WebUI.openBrowser('')

try {

	WebUI.maximizeWindow()

	WebUI.navigateToUrl(baseUrl)

	WebUI.waitForElementVisible(
		emailInput,
		20
	)

	WebUI.setText(
		emailInput,
		email.toString()
	)

	WebUI.waitForElementVisible(
		passwordInput,
		20
	)

	WebUI.setMaskedText(
		passwordInput,
		password.toString()
	)

	WebUI.waitForElementClickable(
		loginButton,
		20
	)

	WebUI.click(loginButton)

	boolean menuDitemukan = WebUI.waitForElementVisible(
		menuDashboard,
		15,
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

	Map kondisiAwal = bacaDashboard()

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

	Map kondisiAkhir = [:]

	boolean hasilKosong = false

	for (int i = 0; i < 30; i++) {

		kondisiAkhir = bacaDashboard()

		boolean totalNol =
			kondisiAkhir.totalData instanceof Number &&
			kondisiAkhir.totalData.intValue() == 0

		List<String> pesanAwal =
			(List<String>) (kondisiAwal.pesanKosong ?: [])

		List<String> pesanAkhir =
			(List<String>) (kondisiAkhir.pesanKosong ?: [])

		boolean pesanBaru =
			pesanAkhir.any { String pesan ->
				!pesanAwal.contains(pesan)
			}

		if (totalNol || pesanBaru) {

			hasilKosong = true
			break
		}

		WebUI.delay(1)
	}

	assert hasilKosong :
		'FAILED: Hasil pencarian kosong belum dapat ' +
		'diverifikasi. Kata kunci: ' + targetSearch +
		'. Total data sebelum: ' +
		kondisiAwal.totalData +
		'. Total data sesudah: ' +
		kondisiAkhir.totalData +
		'. Pesan kosong: ' +
		kondisiAkhir.pesanKosong

	assert WebUI.getUrl().contains(
		'/attendance-productivity'
	) :
		'FAILED: Halaman dashboard berpindah setelah pencarian.'

	WebUI.verifyElementAttributeValue(
		searchInput,
		'value',
		targetSearch,
		10
	)

	WebUI.scrollToElement(
		judulDashboard,
		10
	)

	WebUI.delay(3)

	WebUI.takeScreenshot(
		screenshotHasil
	)

	assert new File(screenshotHasil).isFile() :
		'FAILED: Screenshot hasil pencarian kosong tidak tersimpan.'

	WebUI.takeFullPageScreenshot(
		screenshotFull
	)

	assert new File(screenshotFull).isFile() :
		'FAILED: Screenshot full page tidak tersimpan.'

	println('PASSED: Login berhasil.')

	println(
		'PASSED: Attendance & Productivity terbuka.'
	)

	println(
		'PASSED: Kata kunci pencarian negatif diterapkan.'
	)

	println('Search: ' + targetSearch)

	println(
		'Total data awal: ' + kondisiAwal.totalData
	)

	println(
		'Total data akhir: ' + kondisiAkhir.totalData
	)

	println(
		'Pesan hasil kosong: ' + kondisiAkhir.pesanKosong
	)

	println(
		'Screenshot dashboard: ' + screenshotDashboard
	)

	println(
		'Screenshot hasil negatif: ' + screenshotHasil
	)

	println(
		'Screenshot full page: ' + screenshotFull
	)

} finally {

	WebUI.closeBrowser()

}
