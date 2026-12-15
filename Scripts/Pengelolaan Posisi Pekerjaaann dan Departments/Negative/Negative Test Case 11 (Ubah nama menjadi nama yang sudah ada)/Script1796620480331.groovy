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

WebUI.setText(findTestObject('Test Case 11/Page_Login  ANDIMA HRMS/input_manajemenandima.co.id'), '')

WebUI.setText(findTestObject('Test Case 11/Page_Login  ANDIMA HRMS/input_manajemenandima.co.id'), 'valentadityaa@andima.co.id')

WebUI.setEncryptedText(findTestObject('Test Case 11/Page_Login  ANDIMA HRMS/input_'), 'L1xy4pe4Uhy0unWNNJFPNQ==')

WebUI.click(findTestObject('Test Case 11/Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.click(findTestObject('Test Case 11/Page_Pilih Modul/a_Open module Human Capital  Management'))

WebUI.click(findTestObject('Test Case 11/Page_Face Biometric Attendance  ANDIMA HRMS/button_Position  Competency'))

WebUI.click(findTestObject('Test Case 11/Page_Face Biometric Attendance  ANDIMA HRMS/a_Job Positions'))

WebUI.click(findTestObject('Test Case 11/Page_ANDIMA HRMS/button_Edit Position'))

WebUI.setText(findTestObject('Test Case 11/Page_ANDIMA HRMS/input_e.g. Financial Analyst'), 'Supervisor')

WebUI.click(findTestObject('Test Case 11/Page_ANDIMA HRMS/button_Save Position'))

WebUI.click(findTestObject('Test Case 11/Page_ANDIMA HRMS/h2_swal2-title'))

WebUI.doubleClick(findTestObject('Test Case 11/Page_ANDIMA HRMS/h2_swal2-title'))

WebUI.click(findTestObject('Test Case 11/Page_ANDIMA HRMS/h2_swal2-title'))

WebUI.setText(findTestObject('Test Case 11/Page_ANDIMA HRMS/input_e.g. Financial Analyst'), 'Supervisor QA Boundary')

WebUI.click(findTestObject('Test Case 11/Page_ANDIMA HRMS/button_Save Position'))

WebUI.click(findTestObject('Test Case 11/Page_ANDIMA HRMS/button_Cancel'))

WebUI.click(findTestObject('Test Case 11/Page_ANDIMA HRMS/a_Activity Log'))

WebUI.click(findTestObject('Test Case 11/Page_ANDIMA HRMS/a_Job Positions'))

