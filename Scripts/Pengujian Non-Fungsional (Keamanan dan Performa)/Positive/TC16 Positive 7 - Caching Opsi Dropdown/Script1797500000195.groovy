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

// TC-D1-NF-16 | Caching opsi dropdown (Positive)
// Catatan: form posisi di aplikasi tidak punya field Office dan tidak ada modal kompetensi; diuji Department dan Job Level.
Hrms.login()
Hrms.open('posisi')
Nf.netStart()
int opens = 10
for (int i = 1; i <= opens; i++) {
    Hrms.openAddPosition()
    Hrms.selectInDialog('Department', 'Finance, Accounting & Tax')
    Hrms.selectInDialog('Job Level', 'Supervisor')
    Hrms.click(Hrms.btn('Cancel', Hrms.DIALOG))
    Hrms.pause(1)
}
List<Map> dept = Nf.net(['/api/d1/departments', 'd1_departments'])
List<Map> level = Nf.net(['job_level', 'job-level', 'job_levels', 'levels'])
KeywordUtil.logInfo('Request Department: ' + dept.size() + ' ' + dept.collect { it.url })
KeywordUtil.logInfo('Request Job Level: ' + level.size() + ' ' + level.collect { it.url })
Hrms.check(dept.size() <= 1, 'Opsi Department memakai cache: ' + dept.size() + ' request untuk ' + opens + ' kali buka form')
Hrms.check(level.size() <= 1, 'Opsi Job Level memakai cache: ' + level.size() + ' request untuk ' + opens + ' kali buka form')
Hrms.finish()
