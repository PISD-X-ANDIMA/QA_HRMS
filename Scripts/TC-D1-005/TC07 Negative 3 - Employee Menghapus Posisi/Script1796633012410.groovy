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

// TC-D1-005-07 | Employee menghapus posisi (Negative)
if (!GlobalVariable.EMPLOYEE_USERNAME) {
    Hrms.manual('Isi EMPLOYEE_USERNAME dan EMPLOYEE_PASSWORD_ENC di Profile default dengan akun berperan Employee.', [
        'Buka Profiles > default, isi EMPLOYEE_USERNAME dan EMPLOYEE_PASSWORD_ENC (Help > Encrypt Text).',
        'Jalankan ulang test case ini.'
    ])
    return
}
Hrms.login(GlobalVariable.EMPLOYEE_USERNAME, GlobalVariable.EMPLOYEE_PASSWORD_ENC)
WebUI.navigateToUrl(GlobalVariable.BASE_URL + '/')
Hrms.waitLoaded()

Map list = Api.call('GET', '/api/d1/positions?page=1&limit=1')
String id = (Api.items(Api.json(list))[0]?.id ?: 'pos-001').toString()
Map r = Api.call('DELETE', '/api/d1/positions/' + id)
Api.expectStatus(r, [401, 403], 'Employee tidak berwenang menghapus posisi')
Hrms.finish()
