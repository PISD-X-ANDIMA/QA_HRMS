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

// TC-D1-005-15 | Export gap analysis PDF (Positive)
// Aplikasi tidak menyediakan endpoint API export per karyawan; PDF diunduh dari Reports & Export > Gap Analysis Report.
Hrms.login()
Hrms.open('laporan')
long since = System.currentTimeMillis()
String pdf = "(//*[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'gap analysis report')]/following::button[normalize-space(.)='PDF'])[1]"
Hrms.click(pdf)
File f = Hrms.waitDownload('pdf', since, 60)
Hrms.check(f != null, 'File PDF Gap Analysis Report berhasil diunduh' + (f ? (': ' + f.name + ' (' + f.length() + ' byte)') : ' (cek folder ' + Hrms.downloadDir() + ')'))
if (f != null) {
    byte[] b = f.bytes
    Hrms.check(b.length > 4 && new String(b, 0, 4, 'ISO-8859-1') == '%PDF', 'File yang diunduh adalah PDF yang valid')
}
Hrms.finish()
