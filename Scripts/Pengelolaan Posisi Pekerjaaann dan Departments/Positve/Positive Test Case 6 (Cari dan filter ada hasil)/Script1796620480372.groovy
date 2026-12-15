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

WebUI.openBrowser(null)

WebUI.navigateToUrl('https://andima-hrms-pi.vercel.app/')

WebUI.setText(findTestObject('Test Case 6/Page_Login  ANDIMA HRMS/input_manajemenandima.co.id'), 'valentadityaa@andima.co.id')

WebUI.setEncryptedText(findTestObject('Test Case 6/Page_Login  ANDIMA HRMS/input_'), 'L1xy4pe4Uhy0unWNNJFPNQ==')

WebUI.click(findTestObject('Test Case 6/Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.click(findTestObject('Test Case 6/Page_Pilih Modul/a_Open module Human Capital  Management'))

WebUI.waitForElementClickable(findTestObject('Test Case 5/Page_Face Biometric Attendance  ANDIMA HRMS/button_Position  Competency'), 10)

WebUI.click(findTestObject('Test Case 5/Page_Face Biometric Attendance  ANDIMA HRMS/button_Position  Competency'))

WebUI.waitForElementClickable(findTestObject('Test Case 5/Page_Face Biometric Attendance  ANDIMA HRMS/a_Job Positions'), 10)

WebUI.click(findTestObject('Test Case 5/Page_Face Biometric Attendance  ANDIMA HRMS/a_Job Positions'))

WebUI.setEncryptedText(findTestObject('Test Case 6/Page_Login  ANDIMA HRMS/input_'), 'WeJ7C5Qb4Zg=')

WebUI.click(findTestObject('Test Case 6/Page_ANDIMA HRMS/div_All DepartmentsFinance, Accounting  TaxFina'))

WebUI.selectOptionByValue(findTestObject('Test Case 6/Page_ANDIMA HRMS/select_All Departments'), 'c7186640-5ca6-4b11-9b83-0b552627720e', 
    false)

WebUI.selectOptionByValue(findTestObject('Test Case 6/Page_ANDIMA HRMS/select_Finance, Accounting  Tax'), 'e1185628-e9a8-4aad-bb64-5a13fc37cc5c', 
    false)

WebUI.selectOptionByValue(findTestObject('Test Case 6/Page_ANDIMA HRMS/select_Financial, Accounting  Tax'), '5bf01c8a-150b-40a2-8b27-096f07de0e55', 
    false)

WebUI.selectOptionByValue(findTestObject('Test Case 6/Page_ANDIMA HRMS/select_Human Capital  Culture'), 'bd5f7b47-77eb-43a2-8423-757dbd6b0134', 
    false)

WebUI.selectOptionByValue(findTestObject('Test Case 6/Page_ANDIMA HRMS/select_finance and acounting'), 'c7186640-5ca6-4b11-9b83-0b552627720e', 
    false)

WebUI.selectOptionByValue(findTestObject('Test Case 6/Page_ANDIMA HRMS/select_All Statuses'), 'Deleted', false)

WebUI.selectOptionByValue(findTestObject('Test Case 6/Page_ANDIMA HRMS/select_Deleted'), 'Inactive', false)

WebUI.selectOptionByValue(findTestObject('Test Case 6/Page_ANDIMA HRMS/select_Inactive'), 'ALL', false)

WebUI.selectOptionByValue(findTestObject('Test Case 6/Page_ANDIMA HRMS/select_Finance, Accounting  Tax'), 'ALL', false)

WebUI.selectOptionByValue(findTestObject('Test Case 6/Page_ANDIMA HRMS/select_All Statuses'), 'Deleted', false)

WebUI.selectOptionByValue(findTestObject('Test Case 6/Page_ANDIMA HRMS/select_Deleted'), 'Inactive', false)

WebUI.selectOptionByValue(findTestObject('Test Case 6/Page_ANDIMA HRMS/select_Inactive'), 'ALL', false)

