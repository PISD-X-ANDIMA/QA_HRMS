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

// TC-D1-003-10 | Filter departemen + gap status (Positive)
Hrms.login()
Hrms.open('gap-analysis')
Hrms.showAllEmployees()
Hrms.enableDummyData()
Hrms.click("(//button[normalize-space(.)='All Departments'])[1]")
Hrms.click("(//*[@role='option'][normalize-space(.)='Human Capital & Culture'])[1]")
Hrms.waitLoaded()
Hrms.click("(//button[normalize-space(.)='All Statuses'])[1]")
Hrms.click("(//*[@role='option'][contains(normalize-space(.),'Under')])[1]")
Hrms.waitLoaded()
List<String> rows = Hrms.tableRowsText()
KeywordUtil.logInfo('Jumlah baris hasil filter: ' + rows.size())
Hrms.check(rows.every { it.contains('Human Capital & Culture') && it.contains('Under') }, 'Matriks hanya menampilkan karyawan HCC berstatus Under')
Hrms.finish()
