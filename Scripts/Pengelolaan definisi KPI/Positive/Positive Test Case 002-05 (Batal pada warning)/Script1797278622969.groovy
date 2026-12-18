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

WebUI.navigateToUrl('https://pisd-andima.vercel.app')

WebUI.setText(findTestObject('Page_ANDIMA HRMS/Test Case 002-5/Page_Login  ANDIMA HRMS/input_nameandima.co.id'), 'valentadityaa@andima.co.id')

WebUI.setEncryptedText(findTestObject('Page_ANDIMA HRMS/Test Case 002-5/Page_Login  ANDIMA HRMS/input_'), 'L1xy4pe4Uhy0unWNNJFPNQ==')

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-5/Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-5/Page_Pilih Modul/div_Open Module'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-5/Page_Face Biometric Attendance  ANDIMA HRMS/button_Position  Competency'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-5/Page_Face Biometric Attendance  ANDIMA HRMS/a_KPI Definitions'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-5/Page_ANDIMA HRMS/div_KPI Definitions  Total WeightDownload Manag'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-5/Page_ANDIMA HRMS/button_Manage _ Add KPI Definitions'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-5/Page_ANDIMA HRMS/input_Select a job position'))

WebUI.mouseOver(findTestObject('Page_ANDIMA HRMS/Test Case 002-5/Page_ANDIMA HRMS/li_kpi-position-picker-list-03e2aa00-cde9-4ff1-9'))

WebUI.mouseOver(findTestObject('Page_ANDIMA HRMS/Test Case 002-5/Page_ANDIMA HRMS/li_kpi-position-picker-list-c01f371c-8686-4663-8'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-5/Page_ANDIMA HRMS/li_kpi-position-picker-list-c01f371c-8686-4663-8'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-5/Page_ANDIMA HRMS/button_Continue to Step 2'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-5/Page_ANDIMA HRMS/svg_lucide lucide-save'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-5/Page_ANDIMA HRMS/button_Cancel'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-5/Page_ANDIMA HRMS/svg_lucide lucide-pencil'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-5/Page_ANDIMA HRMS/button_Save KPI Definitions'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-5/Page_ANDIMA HRMS/svg_lucide lucide-x'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-5/Page_ANDIMA HRMS/div_SupervisorFinance, Accounting  TaxTotal KPI'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-5/Page_ANDIMA HRMS/svg_lucide lucide-pencil'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-5/Page_ANDIMA HRMS/button_Back to Step 1'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-5/Page_ANDIMA HRMS/input_Select a job position'))

WebUI.rightClick(findTestObject('Page_ANDIMA HRMS/Test Case 002-5/Page_ANDIMA HRMS/li_kpi-position-picker-list-bd8d8e58-d33f-449c-9'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-5/Page_ANDIMA HRMS/div_CancelContinue to Step 2'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-5/Page_ANDIMA HRMS/button_Continue to Step 2'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-5/Page_ANDIMA HRMS/button_Save KPI Definitions'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-5/Page_ANDIMA HRMS/button_Cancel'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test Case 002-5/Page_ANDIMA HRMS/h2_swal2-title'))

