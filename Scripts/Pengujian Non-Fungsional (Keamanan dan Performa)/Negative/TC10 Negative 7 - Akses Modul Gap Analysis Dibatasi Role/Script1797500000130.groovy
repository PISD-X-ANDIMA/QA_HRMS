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

// TC-D1-NF-10 | Akses modul Gap Analysis dibatasi role (Negative)
List<String> denied = ['Access denied', 'Akses ditolak', 'Forbidden', 'tidak memiliki akses', "don't have permission", 'not authorized', 'Unauthorized']
Hrms.login()
Hrms.open('gap-analysis')
Hrms.check(!Hrms.pageHasAny(denied, 3), 'HR dapat membuka halaman Gap Analysis')
Map ok = Api.call('GET', '/api/d1/gap-analysis?scope=all')
Api.expectStatus(ok, [200], 'HR dapat mengakses API gap analysis')

Map no = Api.raw('GET', '/api/d1/gap-analysis?scope=all')
Hrms.check([401, 403].contains(Nf.st(no)), 'Tanpa token: API gap analysis ditolak (status ' + no.status + ')')
Map bad = Api.raw('GET', '/api/d1/gap-analysis?scope=all', null, 'token-tidak-valid')
Hrms.check([401, 403].contains(Nf.st(bad)), 'Token tidak valid: API gap analysis ditolak (status ' + bad.status + ')')

if (Nf.hasEmployee()) {
    Nf.loginEmployee()
    Hrms.open('gap-analysis')
    boolean blockedUi = Hrms.pageHasAny(denied, 5) || !WebUI.getUrl().contains('gap-analysis')
    Hrms.check(blockedUi, 'Employee tidak dapat membuka halaman Gap Analysis (URL: ' + WebUI.getUrl() + ')')
    Map e = Api.call('GET', '/api/d1/gap-analysis?scope=all')
    Hrms.check(Nf.st(e) == 403, 'Employee menerima 403 FORBIDDEN dari API gap analysis (status ' + e.status + ')')
} else {
    Nf.employeeMissing('Employee/Job Analyst harus menerima 403 pada Gap Analysis')
}
Hrms.finish()
