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

// TC-D1-005-04 | POST posisi valid (Positive)
Hrms.login()
Hrms.open('posisi')

String name = 'QA API Analyst ' + Hrms.stamp()
Map p = Api.call('POST', '/api/d1/positions', Api.positionBody(name, 'Finance, Accounting & Tax', 'Posisi dibuat melalui API'))
Api.expectStatus(p, [200, 201], 'POST /api/d1/positions')
Hrms.open('posisi')
Hrms.searchPosition(name)
Hrms.check(Hrms.exists(Hrms.rowXpath(name), 10), 'Posisi terbuat dan tampil di UI')
Hrms.open('log-aktivitas')
Hrms.expectAny([name], 'Audit log mencatat pembuatan posisi', 15)
Hrms.finish()
