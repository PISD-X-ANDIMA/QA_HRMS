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

// TC-D1-003-13 | Export CSV laporan gap analysis (Positive)
// Halaman Gap Analysis hanya menyediakan unduhan PDF; CSV tersedia di Reports & Export > Gap Analysis Report.
Hrms.login()
Hrms.open('laporan')
long since = System.currentTimeMillis()
String csv = "(//*[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'gap analysis report')]/following::button[normalize-space(.)='CSV'])[1]"
Hrms.click(csv)
File f = Hrms.waitDownload('csv', since, 60)
Hrms.check(f != null, 'File CSV laporan gap analysis berhasil diunduh' + (f ? (': ' + f.name + ' (' + f.length() + ' byte)') : ' (cek folder ' + Hrms.downloadDir() + ')'))
if (f != null) {
    String head = f.readLines('UTF-8').take(1).join('').toLowerCase()
    KeywordUtil.logInfo('Header CSV: ' + head)
    Hrms.check(['employee', 'position', 'kpi', 'gap', 'status'].every { head.contains(it) } || ['karyawan', 'posisi', 'kpi', 'gap', 'status'].every { head.contains(it) },
        'CSV memuat kolom karyawan, posisi, skor KPI, gap, status')
}
Hrms.finish()
