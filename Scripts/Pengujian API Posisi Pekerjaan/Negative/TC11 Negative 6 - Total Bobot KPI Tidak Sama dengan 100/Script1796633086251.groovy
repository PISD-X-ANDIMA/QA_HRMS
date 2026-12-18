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

// TC-D1-005-11 | Total bobot KPI tidak sama dengan 100 (Negative)
Hrms.login()
Hrms.open('posisi')

Map list = Api.call('GET', '/api/d1/positions?page=1&limit=1')
def j = Api.json(list)
String id = (Api.items(j)[0]?.id ?: 'pos-001').toString()
Map body = [position_id: id, kpis: [
    [kpi_name: 'Financial Analysis', kpi_target: 90, kpi_weight: 30],
    [kpi_name: 'Report Accuracy', kpi_target: 85, kpi_weight: 25]]]
Map r = Api.call('POST', '/api/d1/kpi', body)
Api.expectStatus(r, [400, 422], 'KPI dengan total bobot 55 ditolak')
Hrms.check((r.body ?: '').toUpperCase().contains('VALIDATION'), 'Body berisi VALIDATION_ERROR')
Hrms.finish()
