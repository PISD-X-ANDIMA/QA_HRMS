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

// TC-D1-005-02 | GET identik dalam 5 menit (Positive)
Hrms.login()
Hrms.open('posisi')

Map r1 = Api.call('GET', '/api/d1/positions?page=1&limit=10')
Map r2 = Api.call('GET', '/api/d1/positions?page=1&limit=10')
Api.expectStatus(r1, [200], 'Request pertama')
Api.expectStatus(r2, [200], 'Request kedua (identik)')
Hrms.check(r1.body == r2.body, 'Respons kedua identik dengan respons pertama')
KeywordUtil.logInfo("Waktu respons: pertama ${r1.ms} ms, kedua ${r2.ms} ms, header cache: '${r2.cache}'")
KeywordUtil.markWarning('Verifikasi "tanpa query DB" perlu dicek di log server/database.')
Hrms.finish()
