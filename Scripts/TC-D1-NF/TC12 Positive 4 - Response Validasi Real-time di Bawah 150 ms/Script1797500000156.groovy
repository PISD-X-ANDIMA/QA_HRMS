import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.llm.keyword.LlmKeywords as LLM
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import hrms.Hrms as Hrms
import hrms.Api as Api
import hrms.Nf as Nf

// TC-D1-NF-12 | Response validasi real-time < 150 ms (Positive)
// Validasi real-time (total bobot KPI) < 150 ms; validasi duplikasi nama oleh server saat Save < 2 detik.
// Waktu diukur di browser (MutationObserver) dari input/klik sampai umpan balik tampil, 10 kali per validasi.
Hrms.login()

// 1) Total bobot KPI
String pos = Hrms.ensurePosition('KPI QA Katalon Draft')
Hrms.openKpiWizard(pos)
Hrms.kpiRow(1, 'Timing KPI', '90', '10')
List<Double> kpi = []
for (int w : [20, 30, 40, 50, 60, 70, 80, 90, 100, 15]) {
    kpi << Nf.measure(Hrms.kpiWeight(1), String.valueOf(w), null, 'Total Weight:?\\s*' + w + '\\s*%')
}
KeywordUtil.logInfo('Validasi total bobot KPI: ' + Nf.stats(kpi) + ' ' + kpi)
Hrms.check(!kpi.contains(-1d) && kpi.max() < 150, 'Umpan balik total bobot KPI < 150 ms (' + Nf.stats(kpi) + ')')
Hrms.click(Hrms.btn('Cancel', Hrms.DIALOG))

// 2) Duplikasi nama posisi
String dup = Hrms.ensurePosition('Supervisor QA Katalon')
Hrms.open('posisi')
List<Double> dupMs = []
for (int i = 1; i <= 10; i++) {
    Hrms.openAddPosition()
    dupMs << Nf.measure(Hrms.POS_NAME, dup, Hrms.btn('Save Position', Hrms.DIALOG), 'sudah ada|sudah dipakai|already|exists|duplicate|duplikat', 'body', 5)
    Hrms.waitToast()
    if (Hrms.exists(Hrms.btn('Cancel', Hrms.DIALOG), 2)) Hrms.click(Hrms.btn('Cancel', Hrms.DIALOG))
    Hrms.pause(1)
}
KeywordUtil.logInfo('Validasi duplikasi posisi: ' + Nf.stats(dupMs) + ' ' + dupMs)
// Pengecekan duplikasi nama dilakukan server saat Save (bukan validasi real-time di browser),
// sehingga diukur terhadap batas respons server 2 detik; batas 150 ms berlaku untuk validasi real-time.
Hrms.check(!dupMs.contains(-1d) && dupMs.max() < 2000, 'Umpan balik duplikasi posisi dari server < 2 detik (' + Nf.stats(dupMs) + ')')

Hrms.manual('Validasi duplikasi sertifikasi tidak diukur otomatis agar tidak membuat data sertifikasi ganda',
    ['Buka Edit Position > Certification Requirements > + Add', 'Isi nama sertifikasi yang sudah ada, ukur waktu umpan balik dengan DevTools Performance (10 kali)'])
Hrms.finish()
