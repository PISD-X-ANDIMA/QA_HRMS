import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import org.openqa.selenium.WebElement

String baseUrl = 'https://andima-hrms-d3-week-4-w234.vercel.app/'

List<String> daftarFilter = [
	'All employees',
	'Commercial & Customer Success',
	'Finance, Accounting & Tax',
	'Human Capital & Culture',
	'Information Technology'
]

String upper = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
String lower = 'abcdefghijklmnopqrstuvwxyz'

def makeObject = { String id, String xpath ->
	TestObject obj = new TestObject(id)
	obj.addProperty('xpath', ConditionType.EQUALS, xpath)
	return obj
}

def normalisasi = { String teks ->
	return (teks ?: '')
		.toLowerCase()
		.replaceAll(/\s+/, ' ')
		.trim()
}

def bacaKartuPegawai = {

	def hasil = WebUI.executeJavaScript('''
        const cards = Array.from(
            document.querySelectorAll('a[href]')
        )
        .filter(link => {

            if (link.getClientRects().length === 0) {
                return false;
            }

            const path = new URL(
                link.href,
                document.baseURI
            ).pathname;

            return /^\\/employees\\/[^/]+\\/?$/.test(path);
        })
        .map(link => {

            const path = new URL(
                link.href,
                document.baseURI
            ).pathname;

            const parts = path.split('/').filter(Boolean);

            const id = decodeURIComponent(parts[1]);

            const teks = (
                link.innerText ||
                link.textContent ||
                ''
            )
            .replace(/\\s+/g, ' ')
            .trim();

            return {
                id: id,
                text: teks
            };
        })
        .filter(card => {

            return card.text
                .toUpperCase()
                .includes(card.id.toUpperCase());
        });

        return Array.from(
            new Map(
                cards.map(card => [card.id, card])
            ).values()
        );
    ''', [])

	return hasil instanceof List ? hasil : []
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

TestObject menuProfil = makeObject(
	'menuEmployeeProfile',
	"//a[" +
	"@href='/employees' or @href='/employees/'" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'employee profile management')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'manajemen profil karyawan')]"
)

TestObject judulDirektori = makeObject(
	'judulDirektori',
	"//*[self::h1 or self::h2][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'employee directory')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'direktori pegawai')]"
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

WebUI.waitForElementClickable(menuProfil, 25)
WebUI.click(menuProfil)

WebUI.waitForElementVisible(judulDirektori, 20)

List<Map> hasilAkhir = []

for (int index = 0; index < daftarFilter.size(); index++) {

	String namaFilter = daftarFilter[index]

	TestObject tombolFilter = makeObject(
		'filter_' + index,
		"//button[normalize-space(.)='${namaFilter}']"
	)

	WebUI.waitForElementVisible(tombolFilter, 20)

	WebElement tombol = WebUI.findWebElement(
		tombolFilter,
		10
	)

	WebUI.executeJavaScript(
		'arguments[0].scrollIntoView({block:"center",inline:"center",behavior:"auto"});',
		[tombol]
	)

	WebUI.waitForElementClickable(
		tombolFilter,
		20
	)

	WebUI.click(tombolFilter)

	boolean filterSesuai = false

	List<Map> kartuSaatIni = []

	for (int percobaan = 0; percobaan < 20; percobaan++) {

		kartuSaatIni = (List<Map>) bacaKartuPegawai()

		if (!kartuSaatIni.isEmpty()) {

			if (namaFilter == 'All employees') {

				filterSesuai = true

			} else {

				filterSesuai = kartuSaatIni.every { Map kartu ->

					String teksKartu = normalisasi(
						kartu.text.toString()
					)

					return teksKartu.contains(
						normalisasi(namaFilter)
					)
				}
			}

			if (filterSesuai) {
				break
			}
		}

		WebUI.delay(1)
	}

	assert !kartuSaatIni.isEmpty() :
		'FAILED: Tidak ada kartu pegawai pada filter ' +
		namaFilter

	assert filterSesuai :
		'FAILED: Filter ' + namaFilter +
		' menampilkan departemen yang tidak sesuai. ' +
		'Data aktual: ' +
		kartuSaatIni.collect { Map kartu ->
			kartu.id + ': ' + kartu.text
		}.join(' | ').take(1200)

	List<String> daftarId = kartuSaatIni.collect { Map kartu ->
		kartu.id.toString()
	}

	assert daftarId.size() == daftarId.unique().size() :
		'FAILED: Ditemukan Employee ID duplikat pada filter ' +
		namaFilter

	WebUI.comment(
		'PASSED: Filter ' + namaFilter
	)

	WebUI.comment(
		'Jumlah pegawai tampil: ' +
		kartuSaatIni.size()
	)

	WebUI.comment(
		'Employee ID: ' +
		daftarId.join(', ')
	)

	hasilAkhir = kartuSaatIni
}

String filterTerakhir = daftarFilter.last()

assert filterTerakhir == 'Information Technology' :
	'FAILED: Filter terakhir tidak sesuai.'

assert !hasilAkhir.isEmpty() :
	'FAILED: Hasil Information Technology kosong.'

assert hasilAkhir.every { Map kartu ->
	normalisasi(kartu.text.toString()).contains(
		'information technology'
	)
} :
	'FAILED: Masih ada pegawai dari departemen lain.'

TestObject filterIT = makeObject(
	'filterInformationTechnology',
	"//button[normalize-space(.)='Information Technology']"
)

WebUI.waitForElementVisible(filterIT, 15)

WebElement tombolIT = WebUI.findWebElement(
	filterIT,
	10
)

WebUI.executeJavaScript(
	'arguments[0].scrollIntoView({block:"center",inline:"center",behavior:"auto"});',
	[tombolIT]
)

WebUI.delay(1)

WebUI.takeScreenshot()

WebUI.comment(
	'PASSED: Seluruh lima filter berhasil diuji.'
)

WebUI.comment(
	'Filter terakhir: Information Technology'
)

WebUI.comment(
	'Jumlah pegawai Information Technology: ' +
	hasilAkhir.size()
)

WebUI.comment(
	'Screenshot akhir Information Technology berhasil diambil.'
)

WebUI.closeBrowser()
