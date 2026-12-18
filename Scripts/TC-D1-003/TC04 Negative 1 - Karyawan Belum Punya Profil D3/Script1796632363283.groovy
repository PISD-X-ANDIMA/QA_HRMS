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

// TC-D1-003-05 | Karyawan belum punya profil D3 (Negative)
Hrms.login()
Hrms.open('gap-analysis')
Hrms.showAllEmployees()
Hrms.type(Hrms.GAP_SEARCH, 'emp-999')
Hrms.pause(2)
Hrms.check(Hrms.tableRowsText().every { !it.contains('emp-999') }, 'Tidak ada data gap untuk karyawan tanpa profil D3')
Hrms.expectAny(['not available', 'belum tersedia', 'No employees', 'No data', 'Tidak ada', 'not found'], 'Empty state data kompetensi belum tersedia tampil')
Hrms.check(WebUI.getUrl().contains('gap-analysis'), 'Aktor tetap di halaman matriks')
Hrms.finish()
