import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

String baseUrl = 'https://andima-hrms-d3-week-4-w234.vercel.app/'

String upper = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
String lower = 'abcdefghijklmnopqrstuvwxyz'

def makeObject = { String id, String xpath ->
	TestObject obj = new TestObject(id)
	obj.addProperty('xpath', ConditionType.EQUALS, xpath)
	return obj
}

def bacaHalaman = {
	return (WebUI.executeJavaScript(
		'return document.body.innerText || "";', []
	) ?: '').toString()
}

def normalisasi = { String teks ->
	return (teks ?: '')
		.toLowerCase()
		.replaceAll(/\s+/, ' ')
		.trim()
}

def cekTimeout = { String teks ->
	return (
		teks.contains('waktu pemindaian habis') ||
		teks.contains('waktu pemindaian telah habis') ||
		teks.contains('scan time is up') ||
		teks.contains('scanning time is up')
	) && (
		teks.contains('90 detik') ||
		teks.contains('90 seconds')
	)
}

def cekRegistrasiBerhasil = { String teks ->
	return (
		teks.contains('sampel biometrik dari perangkat ini berhasil') ||
		teks.contains('biometric sample successfully') ||
		teks.contains('biometric registration successful') ||
		teks.contains('registrasi biometrik berhasil')
	)
}

def ringkasPesan = { String teks ->
	return (teks ?: '').readLines()
		.collect { it.trim() }
		.findAll {
			it ==~ /(?i).*(biometrik|biometric|wajah|face|kamera|camera|waktu|time|scan|coba|try|berhasil|success).*/
		}
		.findAll { !it.isEmpty() && it.length() < 300 }
		.unique()
		.take(15)
		.join(' | ')
}

TestObject emailInput = makeObject(
	'emailLogin',
	"//input[@type='email' or @name='email' or contains(@placeholder,'@')]"
)

TestObject passwordInput = makeObject(
	'passwordLogin',
	"//input[@type='password']"
)

WebUI.openBrowser('')
WebUI.maximizeWindow()
WebUI.navigateToUrl(baseUrl)

WebUI.waitForElementVisible(emailInput, 15)
WebUI.setText(emailInput, email.toString())

WebUI.waitForElementVisible(passwordInput, 15)
WebUI.setMaskedText(passwordInput, password.toString())

TestObject loginButton = findTestObject(
	'EMP_D3/Page_Login  ANDIMA HRMS/button_LOGIN'
)

WebUI.waitForElementClickable(loginButton, 15)
WebUI.click(loginButton)

TestObject menuRegistrasi = makeObject(
	'menuRegistrasiBiometrik',
	"//a[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'registrasi biometrik')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'biometric registration')]"
)

WebUI.waitForElementVisible(menuRegistrasi, 20)
WebUI.waitForElementClickable(menuRegistrasi, 20)
WebUI.click(menuRegistrasi)

TestObject judulRegistrasi = makeObject(
	'judulRegistrasiBiometrik',
	"//*[self::h1 or self::h2 or self::h3 or self::p][" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'registrasi biometrik')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'biometric registration')]"
)

WebUI.waitForElementVisible(judulRegistrasi, 20)
WebUI.verifyElementVisible(judulRegistrasi)

TestObject mulaiKamera = makeObject(
	'mulaiKameraRegistrasi',
	"//button[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'mulai kamera')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'start camera')]"
)

TestObject cobaKembali = makeObject(
	'cobaKembaliRegistrasi',
	"//button[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'coba kembali')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'coba lagi')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'try again')]"
)

String kondisiAwal = normalisasi(bacaHalaman())

assert !cekTimeout(kondisiAwal) :
	'FAILED: Pesan TIME UP sudah muncul sebelum pemindaian dimulai. Buka ulang halaman registrasi.'

WebUI.waitForElementVisible(mulaiKamera, 20)
WebUI.waitForElementClickable(mulaiKamera, 20)

WebUI.click(mulaiKamera)

boolean timeoutDitemukan = false
String pesanAktual = ''
String teksFinal = ''

long batasTunggu = System.currentTimeMillis() + 125000L

while (System.currentTimeMillis() < batasTunggu) {

	pesanAktual = bacaHalaman()
	teksFinal = normalisasi(pesanAktual)

	if (cekRegistrasiBerhasil(teksFinal)) {
		throw new AssertionError(
			'FAILED: Registrasi biometrik berhasil sebelum timeout. ' +
			'Skenario Negative_001 tidak terpenuhi.'
		)
	}

	if (cekTimeout(teksFinal)) {
		timeoutDitemukan = true
		break
	}

	WebUI.delay(1)
}

WebUI.comment(
	'Hasil aktual kamera: ' + ringkasPesan(pesanAktual)
)

assert timeoutDitemukan :
	'FAILED: TIME UP 90 detik tidak ditemukan. ' +
	'Pesan aktual: ' + ringkasPesan(pesanAktual)

TestObject notifikasiTimeout = makeObject(
	'notifikasiTimeoutRegistrasi',
	"//*[self::div or self::p or self::span][" +
	"((contains(translate(normalize-space(.),'${upper}','${lower}'),'waktu pemindaian habis')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'scan time is up')" +
	" or contains(translate(normalize-space(.),'${upper}','${lower}'),'scanning time is up'))" +
	" and (contains(normalize-space(.),'90 detik')" +
	" or contains(normalize-space(.),'90 seconds'))]"
)

WebUI.waitForElementVisible(notifikasiTimeout, 10)
WebUI.verifyElementVisible(notifikasiTimeout)

String teksTimeout = WebUI.getText(
	notifikasiTimeout
).replaceAll(/\s+/, ' ').trim()

WebUI.verifyMatch(
	teksTimeout,
	'(?is).*(?:waktu\\s+pemindaian\\s+(?:telah\\s+)?habis|scan(?:ning)?\\s+time\\s+is\\s+up).*90\\s+(?:detik|seconds).*',
	true
)

assert !cekRegistrasiBerhasil(normalisasi(bacaHalaman())) :
	'FAILED: Pesan registrasi berhasil muncul setelah TIME UP.'

String indikatorAkhir = normalisasi(bacaHalaman())

boolean statusWaktuHabis =
	indikatorAkhir.contains('waktu habis') ||
	indikatorAkhir.contains('time up') ||
	cekTimeout(indikatorAkhir)

assert statusWaktuHabis :
	'FAILED: Indikator waktu habis tidak ditemukan.'

boolean tombolUlangTerlihat = WebUI.waitForElementVisible(
	cobaKembali,
	5,
	com.kms.katalon.core.model.FailureHandling.OPTIONAL
)

WebUI.comment(
	'Notifikasi TIME UP: ' + teksTimeout
)

WebUI.comment(
	'Tombol Coba kembali tersedia: ' + tombolUlangTerlihat
)

WebUI.comment(
	'PASSED: Pemindaian registrasi biometrik mencapai batas 90 detik tanpa keberhasilan registrasi.'
)

WebUI.closeBrowser()
