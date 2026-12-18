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

WebUI.navigateToUrl('https://andima-hrms-pi.vercel.app/login')

WebUI.setText(findTestObject('Page_ANDIMA HRMS/Test Case 002-1/Page_Login  ANDIMA HRMS/input_nameandima.co.id'), 'valentadityaa@andima.co.id')

WebUI.setEncryptedText(findTestObject('Page_ANDIMA HRMS/Test Case 002-1/Page_Login  ANDIMA HRMS/input_'), 'L1xy4pe4Uhy0unWNNJFPNQ==')

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-1/Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-1/Page_Pilih Modul/div_Open Module'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-1/Page_Face Biometric Attendance  ANDIMA HRMS/span_Position  Competency'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-1/Page_Face Biometric Attendance  ANDIMA HRMS/span_KPI Definitions'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-1/Page_ANDIMA HRMS/button_Manage _ Add KPI Definitions'))

WebUI.setText(findTestObject('Page_ANDIMA HRMS/Test Case 002-1/Page_ANDIMA HRMS/input_Select a job position'), 'supervisor')

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-1/Page_ANDIMA HRMS/ul_kpi-position-picker-list'))

WebUI.mouseOver(findTestObject('Page_ANDIMA HRMS/Test Case 002-1/Page_ANDIMA HRMS/li_kpi-position-picker-list-c01f371c-8686-4663-8'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-1/Page_ANDIMA HRMS/li_kpi-position-picker-list-c01f371c-8686-4663-8'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-1/Page_ANDIMA HRMS/button_Continue to Step 2'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-1/Page_ANDIMA HRMS/button_Save KPI Definitions'))

