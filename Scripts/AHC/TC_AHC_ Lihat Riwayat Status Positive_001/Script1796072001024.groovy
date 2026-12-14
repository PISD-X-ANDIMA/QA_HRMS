import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

String baseUrl = 'https://andima-hrms-d3-week-4-w234.vercel.app/'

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
	'menuRiwayatKoreksiPresensi',
	"//a[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'attendance history')" +
	" or (contains(translate(normalize-space(.),'${upper}','${lower}'),'riwayat')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'presensi'))]"
)

TestObject judulRiwayat = makeObject(
	'judulAttendanceHistory',
	"//h1[" +
	"(contains(translate(normalize-space(.),'${upper}','${lower}'),'attendance')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'correction'))" +
	" or (contains(translate(normalize-space(.),'${upper}','${lower}'),'riwayat')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'presensi'))]"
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

String judulAktual = WebUI.getText(
	judulRiwayat
).trim()

WebUI.verifyMatch(
	judulAktual,
	'(?is).*(attendance.*correction|riwayat.*presensi).*',
	true
)

WebUI.comment(
	'Halaman riwayat berhasil dibuka: ' + judulAktual
)

def bacaRiwayat = {

	return WebUI.executeJavaScript('''
        const normal = value =>
            (value || '')
            .replace(/\\s+/g, ' ')
            .trim();

        const terlihat = element => {
            if (!element.getClientRects().length) {
                return false;
            }

            const style = getComputedStyle(element);

            return style.visibility !== 'hidden' &&
                style.display !== 'none';
        };

        const identifikasi = text => {

            const ids = Array.from(
                new Set(
                    text.match(
                        /\\b[A-Z][A-Z0-9]*(?:-[A-Z0-9]+)+\\b/g
                    ) || []
                )
            );

            if (ids.length !== 1) {
                return null;
            }

            const masuk = text.match(
                /\\b(?:clock[\\s-]*in|in|masuk)\\s*[:：-]?\\s*(\\d{1,2})[:.](\\d{2})(?:\\s*WIB)?/i
            );

            const keluar = text.match(
                /\\b(?:clock[\\s-]*out|out|keluar)\\s*[:：-]?\\s*(\\d{1,2})[:.](\\d{2})(?:\\s*WIB)?/i
            );

            const durasi = text.match(
                /\\b(\\d+(?:[.,]\\d+)?)\\s*(hours?|jam)\\b/i
            );

            const status = text.match(
                /does\\s+not\\s+meet\\s+7\\s+hours|below\\s+7\\s+hours|meets?\\s+7\\s+hours|tidak\\s+memenuhi\\s+7\\s+jam|kurang\\s+dari\\s+7\\s+jam|memenuhi\\s+7\\s+jam/i
            );

            if (!masuk || !keluar ||
                !durasi || !status) {
                return null;
            }

            return {
                employeeId: ids[0],
                jamMasuk: masuk[1] + ':' + masuk[2],
                jamKeluar: keluar[1] + ':' + keluar[2],
                durasi: durasi[1],
                satuan: durasi[2],
                status: status[0],
                teks: text
            };
        };

        const kandidat = Array.from(
            document.querySelectorAll(
                'tr, [role="row"], article, li, div'
            )
        )
        .filter(terlihat)
        .map(element => {

            const text = normal(element.innerText);

            if (text.length < 20 || text.length > 1200) {
                return null;
            }

            const data = identifikasi(text);

            if (!data) {
                return null;
            }

            return {
                ...data,
                panjangTeks: text.length
            };
        })
        .filter(Boolean)
        .sort((a, b) =>
            a.panjangTeks - b.panjangTeks
        );

        return kandidat.length ? kandidat[0] : null;
    ''', [])
}

Map dataRiwayat = null

for (int i = 0; i < 25; i++) {

	def hasil = bacaRiwayat()

	if (hasil instanceof Map &&
		hasil.employeeId &&
		hasil.jamMasuk &&
		hasil.jamKeluar &&
		hasil.status) {

		dataRiwayat = (Map) hasil
		break
	}

	WebUI.delay(1)
}

assert dataRiwayat != null :
	'FAILED: Tidak ditemukan satu baris riwayat ' +
	'pegawai yang memiliki Employee ID, jam masuk, ' +
	'jam keluar, durasi, dan status 7 jam. ' +
	'Teks halaman: ' +
	bacaHalaman().takeRight(1500)

String employeeIdAktual =
	dataRiwayat.employeeId.toString()

String jamMasuk =
	dataRiwayat.jamMasuk.toString()

String jamKeluar =
	dataRiwayat.jamKeluar.toString()

String statusAktual =
	dataRiwayat.status.toString().trim()

String satuanDurasi =
	dataRiwayat.satuan.toString().toLowerCase()

double durasi = Double.parseDouble(
	dataRiwayat.durasi.toString().replace(',', '.')
)

double durasiJam = satuanDurasi.startsWith('jam') ?
	durasi : durasi

assert employeeIdAktual ==~ /[A-Za-z0-9-]+/ :
	'FAILED: Employee ID tidak valid.'

assert jamMasuk ==~ /\d{1,2}:[0-5]\d/ :
	'FAILED: Format jam masuk tidak valid.'

assert jamKeluar ==~ /\d{1,2}:[0-5]\d/ :
	'FAILED: Format jam keluar tidak valid.'

assert durasiJam > 0 && durasiJam <= 24 :
	'FAILED: Durasi kerja tidak valid.'

String statusNormal = normalisasi(statusAktual)

boolean memenuhi =
	statusNormal.matches(
		'(?s).*(meets?\\s+7\\s+hours|memenuhi\\s+7\\s+jam).*'
	) &&
	!statusNormal.contains('not')

boolean tidakMemenuhi =
	statusNormal.matches(
		'(?s).*(does\\s+not\\s+meet|below\\s+7\\s+hours|tidak\\s+memenuhi|kurang\\s+dari).*'
	)

assert memenuhi || tidakMemenuhi :
	'FAILED: Status ketentuan 7 jam tidak dikenali. ' +
	'Status aktual: ' + statusAktual

if (memenuhi) {

	assert durasiJam >= 6.95 :
		'FAILED: Status memenuhi 7 jam tidak ' +
		'sesuai dengan durasi yang ditampilkan.'

} else {

	assert durasiJam < 7.05 :
		'FAILED: Status tidak memenuhi 7 jam ' +
		'tidak sesuai dengan durasi yang ditampilkan.'
}

WebUI.comment(
	'PASSED: Halaman Riwayat dan Koreksi Presensi terbuka.'
)

WebUI.comment(
	'Employee ID: ' + employeeIdAktual
)

WebUI.comment(
	'Jam masuk: ' + jamMasuk + ' WIB'
)

WebUI.comment(
	'Jam keluar: ' + jamKeluar + ' WIB'
)

WebUI.comment(
	'Durasi kerja: ' + durasiJam + ' jam'
)

WebUI.comment(
	'Status: ' + statusAktual
)

WebUI.comment(
	'PASSED: Data riwayat lengkap dan status 7 jam konsisten dengan durasi yang ditampilkan.'
)

WebUI.closeBrowser()
