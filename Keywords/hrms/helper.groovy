package hrms

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable

/**
 * Fungsi bersama untuk semua test case ANDIMA HRMS (UC003, UC004, UC005).
 * Lokasi di Katalon: Keywords > hrms > Helper.groovy
 *
 * Locator dibuat dari TEKS yang tampil di layar (sesuai dokumen test case).
 * Bagian yang paling mungkin perlu disesuaikan ditandai "SESUAIKAN".
 */
public class Helper {

	static final int TIMEOUT = 15

	// SESUAIKAN: ciri elemen kartu pelamar di papan Kanban (cek dengan Spy Web)
	static final String CARD = "@draggable='true' or contains(@class,'card')"
	// SESUAIKAN: kotak biru requirement (berisi tanda %)
	static final String CHIP = "//*[contains(@class,'blue')][contains(normalize-space(.),'%')][not(.//*[contains(@class,'blue')])]"

	// ---------- Dasar ----------
	static TestObject xp(String xpath) {
		TestObject to = new TestObject(xpath)
		to.addProperty('xpath', ConditionType.EQUALS, xpath)
		return to
	}
	static TestObject text(String t) { xp("(//*[contains(normalize-space(text()),'${t}')])[1]") }
	static TestObject exact(String t) { xp("(//*[normalize-space(text())='${t}'])[1]") }
	static TestObject button(String t) {
		xp("(//button[normalize-space(.)='${t}'] | //*[@role='button'][normalize-space(.)='${t}'])[1]")
	}

	static void clickText(String t) {
		WebUI.waitForElementClickable(text(t), TIMEOUT)
		WebUI.click(text(t))
	}
	static void clickButton(String t) {
		WebUI.waitForElementClickable(button(t), TIMEOUT)
		WebUI.click(button(t))
	}
	static void verifyText(String t) { WebUI.verifyElementPresent(text(t), TIMEOUT) }
	static void verifyExact(String t) { WebUI.verifyElementPresent(exact(t), TIMEOUT) }
	static void verifyAbsent(String t) { WebUI.verifyElementNotPresent(text(t), 3) }
	static boolean isPresent(TestObject o, int detik = 3) {
		return WebUI.waitForElementPresent(o, detik, FailureHandling.OPTIONAL)
	}
	static void verifyTrue(boolean kondisi, String pesan) {
		if (!kondisi) KeywordUtil.markFailedAndStop(pesan)
	}
	static boolean isDisabled(TestObject o) {
		WebUI.waitForElementPresent(o, TIMEOUT)
		String d = WebUI.getAttribute(o, 'disabled')
		String a = WebUI.getAttribute(o, 'aria-disabled')
		return (d != null) || (a == 'true')
	}
	static void confirmIfAsked() {
		for (String b : ['Confirm', 'Yes', 'OK', 'Submit']) {
			if (isPresent(button(b), 2)) { clickButton(b); return }
		}
	}

	// ---------- Login dan navigasi ----------
	static void login(String user, String pass) {
		WebUI.openBrowser('')
		WebUI.maximizeWindow()
		WebUI.navigateToUrl(GlobalVariable.baseUrl)
		// SESUAIKAN jika kolom USERNAME/PASSWORD punya atribut lain
		TestObject u = xp("(//input[@type='email' or @type='text' or contains(@name,'user') or contains(@name,'mail')])[1]")
		TestObject p = xp("(//input[@type='password'])[1]")
		WebUI.waitForElementVisible(u, TIMEOUT)
		WebUI.setText(u, user)
		WebUI.setText(p, pass)
		WebUI.click(xp("(//button[contains(normalize-space(.),'LOGIN') or contains(normalize-space(.),'Login')])[1]"))
		verifyText('Welcome to ANDIMA')
	}

	static void openCandidatePipeline() {
		clickText('Human Capital & Management')
		clickText('Open Module')
		// Sidebar: dibatasi pada <aside>/<nav> agar tidak salah ambil teks lain
		for (String m : ['HRMS', 'Recruitment Pipeline', 'Candidate Pipeline']) {
			TestObject o = xp("(//aside//*[normalize-space(text())='${m}'] | //nav//*[normalize-space(text())='${m}'])[1]")
			WebUI.waitForElementClickable(o, TIMEOUT)
			WebUI.click(o)
		}
		verifyText('KANBAN')
		for (String k : ['CANDIDATE', 'SCREENING', 'INTERVIEWED', 'OFFERED']) verifyExact(k)
	}

	// ---------- Kartu pelamar (DINAMIS: tidak memakai nama tetap) ----------
	static String columnXp(String col) {
		return "//*[normalize-space(text())='${col}']/ancestor::div[.//*[${CARD}]][1]"
	}
	/** Kartu pertama di kolom. label = harus memuat label ini; tanpaLabel = tidak boleh berlabel Applicant */
	static String cardXp(String col, String label = null, boolean tanpaLabel = false) {
		String x = "${columnXp(col)}//*[${CARD}]"
		if (label) x += "[contains(normalize-space(.),'${label}')]"
		if (tanpaLabel) x += "[not(contains(.,'Applicant'))]"
		return "(${x})[1]"
	}
	static String cardName(String cardXpath) {
		TestObject c = xp(cardXpath)
		WebUI.waitForElementVisible(c, TIMEOUT)
		String raw = WebUI.getText(c)
		return raw.readLines().collect { it.trim() }.find { it && !it.toLowerCase().contains('applicant') }
	}
	/** Klik kartu pertama di kolom, kembalikan nama pelamar yang diambil saat test berjalan */
	static String openCard(String col, String label = null, boolean tanpaLabel = false) {
		String x = cardXp(col, label, tanpaLabel)
		String nama = cardName(x)
		WebUI.scrollToElement(xp(x), 3)
		WebUI.click(xp(x))
		KeywordUtil.logInfo("Pelamar dipilih: ${nama}")
		return nama
	}
	/** Klik titik tiga (⋮) pada kartu pertama di kolom */
	static String openCardMenu(String col) {
		String x = cardXp(col)
		String nama = cardName(x)
		WebUI.click(xp("${x}//*[contains(.,'⋮') or contains(@aria-label,'ore') or contains(@aria-label,'enu')][1]"))
		return nama
	}

	// ---------- Halaman Fit & Proper ----------
	static void verifyCalculationComponents() {
		for (String t : ['CALCULATION', 'Requirement', 'Search by Requirement Set', 'Capability Fit', 'Recruitment Decision']) verifyText(t)
		WebUI.verifyElementPresent(button('Pass Fit & Proper'), TIMEOUT)
		WebUI.verifyElementPresent(button('Reject'), TIMEOUT)
	}
	static void openCapabilityFitMenu() {
		// SESUAIKAN: tombol titik tiga di sebelah badge Capability Fit
		WebUI.click(xp("(//*[normalize-space(text())='Capability Fit']/ancestor::*[.//button][1]//button)[last()]"))
		verifyText('CAPABILITY FIT SETTING')
	}

	// ---------- Requirement ----------
	static String chipXp(String nama) { "(${CHIP}[contains(normalize-space(.),'${nama}')])[1]" }
	static int chipCount() { WebUI.findWebElements(xp(CHIP), 5).size() }
	static String chipText(int i) { WebUI.getText(xp("(${CHIP})[${i}]")) }
	static String chipName(String chipText) { chipText.replaceAll(/\d+\s*%/, '').replaceAll(/\s+/, ' ').trim() }
	static String chipPercent(String chipText) {
		def m = (chipText =~ /(\d+)\s*%/)
		return m.find() ? m.group(1) : ''
	}
	static void setPercentage(String v) {
		TestObject i = xp("(//input[@type='number'])[1]")
		WebUI.waitForElementVisible(i, TIMEOUT)
		WebUI.clearText(i)
		WebUI.sendKeys(i, v)
	}
	static void addRequirement(String kataKunci, String persen) {
		TestObject s = xp("(//input[contains(@placeholder,'Search')])[1]")
		WebUI.click(s)
		WebUI.clearText(s)
		WebUI.sendKeys(s, kataKunci)
		clickText('View Percentage & Add')
		if (isPresent(xp("(//input[@type='number'])[1]"), 3)) {
			setPercentage(persen)
			for (String b : ['Save', 'Add', 'Confirm']) {
				if (isPresent(button(b), 1)) { clickButton(b); break }
			}
		}
	}
	static void chooseThreshold(String persen) {
		TestObject sel = xp("(//select)[1]")
		if (isPresent(sel, 2)) {
			WebUI.selectOptionByLabel(sel, persen, false)
		} else {
			// dropdown custom: klik nilai saat ini, lalu pilih opsi baru
			WebUI.click(xp("(//*[contains(@role,'combobox') or contains(@class,'select')][1])"))
			clickText(persen)
		}
	}
}
