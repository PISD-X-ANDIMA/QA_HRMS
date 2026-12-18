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

// TC-D1-NF-05 | HTTP Parameter Pollution (Negative)
Hrms.login()
Hrms.open('posisi')
int total = Api.items(Api.json(Api.call('GET', '/api/d1/positions?page=1&limit=1000'))).size()
List<String> urls = [
    '/api/d1/positions?status=Active&status=Inactive&limit=10&limit=1000&page=1&page=-5',
    '/api/d1/positions?limit=10&limit=100&search=Manager'
]
for (String u : urls) {
    Map a = Api.call('GET', u)
    Map b = Api.call('GET', u)
    int s = Nf.st(a)
    Hrms.check(s != 500 && s > 0, 'Tidak ada error 500: ' + u + ' (status ' + s + ')')
    Hrms.check(s == 200 || s == 400, 'Parameter ganda ditangani (200 nilai terdefinisi / 400 VALIDATION_ERROR): status ' + s)
    if (s == 200) {
        int n = Api.items(Api.json(a)).size()
        Hrms.check(n <= 50, 'Jumlah data tidak melebihi limit maksimum 50 (dapat ' + n + ')')
        Hrms.check(Nf.st(b) == s && Api.items(Api.json(b)).size() == n, 'Respons konsisten pada pemanggilan berulang')
    }
}
int total2 = Api.items(Api.json(Api.call('GET', '/api/d1/positions?page=1&limit=1000'))).size()
Hrms.check(total2 == total, 'Tidak ada data berubah (' + total + ' -> ' + total2 + ')')
Hrms.finish()
