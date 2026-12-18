package hrms

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable
import org.openqa.selenium.Keys

/**
 * Helper bersama untuk semua test case D1 (Manajemen Posisi & Kompetensi) ANDIMA HRMS.
 * Locator memakai XPath dinamis (tanpa Object Repository) berdasarkan teks/label/placeholder
 * yang terlihat di UI versi Inggris aplikasi https://pisd-andima.vercel.app.
 */
class Hrms {

	static final String MODULE = '/manajemen-posisi-dan-kompetensi'
	static final int T = 20
	static final String DIALOG = "//*[@role='dialog']"

	// ---------- XPath helpers ----------

	/** Literal XPath yang aman untuk teks berisi tanda kutip. */
	static String lit(String s) {
		if (!s.contains("'")) return "'" + s + "'"
		if (!s.contains('"')) return '"' + s + '"'
		return "concat('" + s.replace("'", "',\"'\",'") + "')"
	}

	static TestObject x(String xpath) {
		TestObject to = new TestObject(xpath)
		to.addProperty('xpath', ConditionType.EQUALS, xpath)
		return to
	}

	/** Tombol berdasarkan teks atau aria-label (persis). */
	static String btn(String label, String scope = '') {
		return scope + "//button[normalize-space(.)=${lit(label)} or @aria-label=${lit(label)}]"
	}

	/** Input/textarea berdasarkan placeholder (persis). */
	static String ph(String placeholder, String scope = '') {
		return scope + "//*[(self::input or self::textarea) and @placeholder=${lit(placeholder)}]"
	}

	static String opt(String text) {
		return "//*[@role='option'][normalize-space(.)=${lit(text)} or .//*[normalize-space(.)=${lit(text)}]]"
	}

	// ---------- Aksi dasar ----------

	static void click(String xpath) {
		TestObject to = x(xpath)
		WebUI.waitForElementClickable(to, T)
		WebUI.click(to)
	}

	static boolean exists(String xpath, int timeout = 3) {
		return WebUI.waitForElementPresent(x(xpath), timeout, FailureHandling.OPTIONAL)
	}

	/** Kosongkan field lalu ketik (aman untuk input React). */
	static void type(String xpath, String text) {
		TestObject to = x(xpath)
		WebUI.waitForElementVisible(to, T)
		WebUI.click(to)
		WebUI.sendKeys(to, Keys.chord(Keys.CONTROL, 'a'))
		WebUI.sendKeys(to, Keys.chord(Keys.BACK_SPACE))
		if (text != null && text.length() > 0) {
			WebUI.sendKeys(to, text)
		}
	}

	static String value(String xpath) {
		return WebUI.getAttribute(x(xpath), 'value') ?: ''
	}

	static void pause(int s = 1) {
		WebUI.delay(s)
	}

	static String bodyText() {
		return (WebUI.executeJavaScript('return document.body ? document.body.innerText : "";', null) ?: '').toString()
	}

	/** Lolos jika salah satu teks muncul di halaman (tidak peka huruf besar/kecil). */
	static boolean pageHasAny(List<String> texts, int timeoutSec = 10) {
		long end = System.currentTimeMillis() + timeoutSec * 1000L
		while (System.currentTimeMillis() < end) {
			String body = bodyText().toLowerCase()
			if (texts.any { body.contains(it.toLowerCase()) }) return true
			WebUI.delay(1)
		}
		return false
	}

	static void expectAny(List<String> texts, String what, int timeoutSec = 10) {
		if (pageHasAny(texts, timeoutSec)) {
			KeywordUtil.markPassed("OK: ${what}")
		} else {
			shot()
			KeywordUtil.markFailed("GAGAL: ${what}. Tidak ditemukan salah satu teks: ${texts}")
		}
	}

	/** Simpan screenshot halaman saat ini ke laporan (bukti saat gagal). */
	static void shot() {
		WebUI.takeScreenshot(FailureHandling.OPTIONAL)
	}

	static void expectNone(List<String> texts, String what) {
		String body = bodyText().toLowerCase()
		def found = texts.findAll { body.contains(it.toLowerCase()) }
		if (found) {
			KeywordUtil.markFailed("GAGAL: ${what}. Teks yang seharusnya tidak muncul: ${found}")
		} else {
			KeywordUtil.markPassed("OK: ${what}")
		}
	}

	static void check(boolean condition, String what) {
		if (condition) {
			KeywordUtil.markPassed("OK: ${what}")
		} else {
			shot()
			KeywordUtil.markFailed("GAGAL: ${what}")
		}
	}

	/** Untuk skenario yang tidak bisa diotomasi lewat UI: ditandai WARNING + langkah manual. */
	static void manual(String reason, List<String> steps) {
		KeywordUtil.markWarning("PERLU UJI MANUAL: " + reason)
		steps.eachWithIndex { s, i -> KeywordUtil.logInfo("Langkah manual ${i + 1}: ${s}") }
	}

	static String stamp() {
		return new Date().format('MMddHHmmss')
	}

	// ---------- Sesi ----------

	static void login(String username = null, String passwordEnc = null) {
		String user = username ?: GlobalVariable.USERNAME
		String pass = passwordEnc ?: GlobalVariable.PASSWORD_ENC
		WebUI.openBrowser('')
		WebUI.maximizeWindow()
		WebUI.navigateToUrl(GlobalVariable.BASE_URL + '/login')
		type("//input[@type='email']", user)
		WebUI.setEncryptedText(x("//input[@type='password']"), pass)
		click("//button[@type='submit' or normalize-space(.)='LOGIN' or normalize-space(.)='Login']")
		WebUI.waitForElementNotPresent(x("//input[@type='password']"), T)
		KeywordUtil.logInfo('Login berhasil sebagai ' + user)
	}

	static void ensureEnglish() {
		if (exists("//button[normalize-space(.)='English']", 2)) {
			WebUI.click(x("(//button[normalize-space(.)='English'])[1]"), FailureHandling.OPTIONAL)
		}
	}

	/** Buka halaman modul D1: departemen, posisi, kpi, gap-analysis, laporan, log-aktivitas. */
	static void open(String page) {
		WebUI.navigateToUrl(GlobalVariable.BASE_URL + MODULE + '/' + page)
		WebUI.waitForPageLoad(T)
		ensureEnglish()
		waitLoaded()
	}

	static void waitLoaded() {
		WebUI.delay(1)
		WebUI.waitForElementNotPresent(x("//*[starts-with(normalize-space(.),'Loading') and not(*)]"), 30, FailureHandling.OPTIONAL)
		WebUI.delay(1)
	}

	static void finish() {
		WebUI.closeBrowser(FailureHandling.OPTIONAL)
	}

	// ---------- Posisi Pekerjaan ----------

	static final String POS_NAME = "//*[@role='dialog']//input[@placeholder='e.g. Financial Analyst']"
	static final String POS_DESC = "//*[@role='dialog']//textarea"

	static void searchPosition(String keyword) {
		type(ph('Search position name or code...'), keyword)
		pause(2)
	}

	/** Tombol dropdown kustom di dalam dialog yang berada setelah label field (label boleh berisi tanda * atau teks tambahan). */
	static String fieldButton(String label) {
		return "(" + DIALOG + "//label[starts-with(normalize-space(.),${lit(label)})])[1]/following::button[1]"
	}

	/** Pilih nilai pada dropdown kustom di dalam dialog berdasarkan label field. */
	static void selectInDialog(String label, String option) {
		click(fieldButton(label))
		click(DIALOG + opt(option))
	}

	/** Pilih nilai pada dropdown filter di halaman (tombol yang menampilkan nilai saat ini). */
	static void selectFilter(String currentLabel, String option) {
		click("(//button[normalize-space(.)=${lit(currentLabel)}])[1]")
		click(opt(option))
		pause(2)
	}

	/** Tunggu notifikasi (toast SweetAlert) hilang agar tidak menutupi tombol. */
	static void waitToast(int timeoutSec = 10) {
		WebUI.waitForElementNotPresent(x("//*[contains(@class,'swal2-container')]"), timeoutSec, FailureHandling.OPTIONAL)
	}

	static void openAddPosition() {
		waitToast()
		click(btn('Add New Position'))
		WebUI.waitForElementVisible(x(POS_NAME), T)
	}

	static void fillPosition(String name, String dept, String level, String desc) {
		if (name != null) type(POS_NAME, name)
		if (dept != null) selectInDialog('Department', dept)
		if (level != null) selectInDialog('Job Level', level)
		if (desc != null) type(POS_DESC, desc)
	}

	static void savePosition() {
		click(btn('Save Position', DIALOG))
		pause(2)
	}

	static boolean dialogOpen() {
		return exists(DIALOG, 2)
	}

	static String rowXpath(String positionName) {
		return "//table//tr[.//*[normalize-space(.)=${lit(positionName)}]]"
	}

	/** Pastikan posisi fixture ada (dibuat bila belum ada). Mengembalikan nama posisi. */
	static String ensurePosition(String name, String dept = 'Finance, Accounting & Tax', String level = 'Supervisor') {
		open('posisi')
		searchPosition(name)
		if (!exists(rowXpath(name), 3)) {
			KeywordUtil.logInfo('Membuat posisi fixture: ' + name)
			openAddPosition()
			fillPosition(name, dept, level, 'Posisi fixture untuk pengujian otomatis Katalon')
			savePosition()
			WebUI.waitForElementNotPresent(x(DIALOG), T, FailureHandling.OPTIONAL)
			searchPosition(name)
		}
		check(exists(rowXpath(name), 5), 'Posisi fixture tersedia: ' + name)
		return name
	}

	static void openEditPosition(String name) {
		searchPosition(name)
		click('(' + rowXpath(name) + "//button[@aria-label='Edit Position' or @title='Edit Position' or normalize-space(.)='Edit Position'])[1]")
		WebUI.waitForElementVisible(x(DIALOG + "//*[normalize-space(.)='Edit Position']"), T)
	}

	static void openDetailPosition(String name) {
		searchPosition(name)
		click('(' + rowXpath(name) + "//button[@aria-label='View Details' or @title='View Details' or normalize-space(.)='View Details'])[1]")
		WebUI.waitForElementVisible(x(DIALOG), T)
	}

	// ---------- Sertifikasi (di dalam form Edit Position) ----------

	static final String CERT_NAME = DIALOG + "//input[starts-with(@placeholder,'Certification name')]"
	static final String CERT_ISSUER = DIALOG + "//input[@placeholder='Issuer (optional)']"
	static final String CERT_VALIDITY = DIALOG + "//input[@placeholder='Validity (months)']"

	static void openAddCertification() {
		String add = "(" + DIALOG + "//*[normalize-space(.)='Certification Requirements']/following::button[normalize-space(.)='Add'])[1]"
		// Daftar sertifikasi dimuat asinkron; form bisa tertutup lagi bila diklik terlalu cepat, jadi tunggu lalu coba ulang.
		pause(2)
		for (int i = 0; i < 3; i++) {
			if (!exists(CERT_NAME, 1)) click(add)
			if (WebUI.waitForElementVisible(x(CERT_NAME), 5, FailureHandling.OPTIONAL)) {
				pause(1)
				if (exists(CERT_NAME, 2)) return
			}
		}
		WebUI.waitForElementVisible(x(CERT_NAME), T)
	}

	static void fillCertification(String name, String issuer, String validityMonths, boolean mandatory) {
		type(CERT_NAME, name ?: '')
		type(CERT_ISSUER, issuer ?: '')
		if (validityMonths != null) type(CERT_VALIDITY, validityMonths)
		String cb = DIALOG + "//label[contains(normalize-space(.),'Mandatory for this position')]//input[@type='checkbox']"
		if (exists(cb, 2)) {
			boolean checked = WebUI.verifyElementChecked(x(cb), 1, FailureHandling.OPTIONAL)
			if (checked != mandatory) WebUI.click(x(cb))
		}
	}

	/** Tombol Save di sub-form sertifikasi (bukan Save Position). */
	static void saveCertification() {
		click("(" + DIALOG + "//form[.//input[starts-with(@placeholder,'Certification name')]]//button[normalize-space(.)='Save'])[1]")
		pause(1)
	}

	static String certItem(String certName) {
		return DIALOG + "//li[.//*[normalize-space(text())=${lit(certName)}] or contains(normalize-space(.),${lit(certName)})]"
	}

	static String certAction(String certName, List<String> words) {
		String cond = words.collect { w ->
			"contains(translate(@aria-label,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),${lit(w)}) or " +
			"contains(translate(@title,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),${lit(w)}) or " +
			"contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),${lit(w)}) or " +
			".//*[contains(@class,${lit(w)})]"
		}.join(' or ')
		return "(" + certItem(certName) + "//button[${cond}])[1]"
	}

	// ---------- KPI ----------

	static final String KPI_PICKER = DIALOG + "//input[@id='kpi-position-picker' or @placeholder='Select a job position...']"

	static String kpiName(int n) { return DIALOG + "//input[@placeholder='KPI name #${n}...']" }
	static String kpiTarget(int n) { return "(" + DIALOG + "//input[@placeholder='Target 1–100, default 85'])[${n}]" }
	static String kpiWeight(int n) { return "(" + DIALOG + "//input[@aria-label='KPI weight (%)'])[${n}]" }
	static final String KPI_SAVE = DIALOG + "//button[normalize-space(.)='Save KPI Definitions']"

	static void openKpiWizard(String positionName) {
		open('kpi')
		click(btn('Manage / Add KPI Definitions'))
		WebUI.waitForElementVisible(x(KPI_PICKER), T)
		type(KPI_PICKER, positionName)
		pause(2)
		click("(" + DIALOG + "//*[@role='option'][.//*[normalize-space(.)=${lit(positionName)}] or normalize-space(.)=${lit(positionName)} or starts-with(normalize-space(.),${lit(positionName)})])[1]")
		click(btn('Continue to Step 2', DIALOG))
		pause(1)
	}

	static void kpiRow(int n, String name, String target, String weight) {
		if (n > 1 && !exists(kpiName(n), 1)) click(btn('Add KPI Row', DIALOG))
		if (name != null) type(kpiName(n), name)
		if (target != null) type(kpiTarget(n), target)
		if (weight != null) type(kpiWeight(n), weight)
	}

	static boolean kpiSaveEnabled() {
		String disabled = WebUI.getAttribute(x(KPI_SAVE), 'disabled')
		String aria = WebUI.getAttribute(x(KPI_SAVE), 'aria-disabled')
		return !(disabled != null && disabled != 'false') && aria != 'true'
	}

	// ---------- Gap Analysis ----------

	static final String GAP_SEARCH = "//input[starts-with(@placeholder,'Search employee name')]"

	static void enableDummyData() {
		String cb = "//label[contains(normalize-space(.),'Show dummy data')]//input[@type='checkbox']"
		if (exists(cb, 3) && !WebUI.verifyElementChecked(x(cb), 1, FailureHandling.OPTIONAL)) {
			WebUI.click(x(cb))
			waitLoaded()
		}
	}

	static void showAllEmployees() {
		if (exists(btn('All active employees'), 3)) {
			click(btn('All active employees'))
			waitLoaded()
		}
	}

	static int tableRowCount() {
		Object n = WebUI.executeJavaScript("return document.querySelectorAll('table tbody tr').length;", null)
		return (n ?: 0) as int
	}

	static List<String> tableRowsText() {
		Object r = WebUI.executeJavaScript("return Array.from(document.querySelectorAll('table tbody tr')).map(function(t){return t.innerText;});", null)
		return (r ?: []) as List<String>
	}

	// ---------- Download ----------

	static File downloadDir() {
		String d = GlobalVariable.DOWNLOAD_DIR
		return new File(d ? d : System.getProperty('user.home') + File.separator + 'Downloads')
	}

	/** Tunggu file baru dengan ekstensi tertentu muncul di folder unduhan setelah waktu `since`. */
	static File waitDownload(String ext, long since, int timeoutSec = 60) {
		File dir = downloadDir()
		long end = System.currentTimeMillis() + timeoutSec * 1000L
		while (System.currentTimeMillis() < end) {
			File f = dir.listFiles()?.findAll { it.isFile() && it.name.toLowerCase().endsWith('.' + ext) && it.lastModified() >= since }?.max { it.lastModified() }
			if (f != null && f.length() > 0) return f
			WebUI.delay(1)
		}
		return null
	}
}
