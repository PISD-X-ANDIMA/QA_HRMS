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

// TC-D1-003-11 | Filter tanpa hasil (Negative)
Hrms.login()
Hrms.open('gap-analysis')
Hrms.showAllEmployees()
Hrms.type(Hrms.GAP_SEARCH, 'zzzxx-no-match-2026')
Hrms.pause(2)
Hrms.check(Hrms.tableRowsText().every { !it.contains('zzzxx') }, 'Tidak ada baris yang cocok')
Hrms.expectAny(['No employees', 'No data', 'Tidak ada', 'not found', 'no matching', 'No results'], 'Empty state matriks tampil')
Hrms.type(Hrms.GAP_SEARCH, '')
Hrms.pause(2)
Hrms.check(Hrms.tableRowCount() > 0, 'Setelah filter direset, data tampil kembali')
Hrms.finish()
