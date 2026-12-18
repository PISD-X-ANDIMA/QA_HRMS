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

// TC-D1-005-05 | Token kedaluwarsa (Negative)
// Request dikirim langsung dari Katalon tanpa cookie sesi browser, hanya membawa JWT yang sudah kedaluwarsa.
Hrms.login()
Hrms.open('posisi')

// JWT contoh dengan exp di masa lalu (bukan token produksi)
String expired = 'eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiJxYS10ZXN0Iiwicm9sZSI6ImF1dGhlbnRpY2F0ZWQiLCJleHAiOjE2MDAwMDAwMDB9.c2lnbmF0dXJlLWluaS10aWRhay12YWxpZA'
Map r = Api.raw('GET', '/api/d1/positions?page=1&limit=10', null, expired)
Api.expectStatus(r, [401], 'Token kedaluwarsa ditolak')
Hrms.check((r.body ?: '').toUpperCase().contains('UNAUTHORIZED') || (r.body ?: '').contains('"success":false'), 'Body berisi UNAUTHORIZED / success:false')
Hrms.finish()
