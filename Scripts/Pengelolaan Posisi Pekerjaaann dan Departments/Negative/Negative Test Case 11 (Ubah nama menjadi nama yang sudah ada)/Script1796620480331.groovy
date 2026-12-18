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

WebUI.setText(findTestObject('Test Case 11/Page_Login  ANDIMA HRMS/input_nameandima.co.id'), 'valentadityaa@andima.co.id')

WebUI.setEncryptedText(findTestObject('Test Case 11/Page_Login  ANDIMA HRMS/input_'), 'L1xy4pe4Uhy0unWNNJFPNQ==')

WebUI.click(findTestObject('Test Case 11/Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.click(findTestObject('Test Case 11/Page_Pilih Modul/a_Open module Human Capital  Management'))

WebUI.click(findTestObject('Test Case 11/Page_Face Biometric Attendance  ANDIMA HRMS/button_Position  Competency'))

WebUI.click(findTestObject('Test Case 11/Page_Face Biometric Attendance  ANDIMA HRMS/a_Job Positions'))

WebUI.click(findTestObject('Test Case 11/Page_ANDIMA HRMS/input_size-4 rounded border-becabd text-'))

WebUI.click(findTestObject('Test Case 11/Page_ANDIMA HRMS/svg_lucide lucide-pen lucide-edit-2'))

WebUI.click(findTestObject('Test Case 11/Page_ANDIMA HRMS/input_e.g. Financial Analyst'))

WebUI.click(findTestObject('Test Case 11/Page_ANDIMA HRMS/svg_lucide lucide-x'))

WebUI.click(findTestObject('Test Case 11/Page_ANDIMA HRMS/svg_lucide lucide-pen lucide-edit-2'))

WebUI.setText(findTestObject('Test Case 11/Page_ANDIMA HRMS/input_e.g. Financial Analyst'), 'Supervisor Analyst')

WebUI.click(findTestObject('Test Case 11/Page_ANDIMA HRMS/button_Save Position'))

WebUI.click(findTestObject('Test Case 11/Page_ANDIMA HRMS/svg_lucide lucide-chevron-down size-4 shrink-0 t'))

WebUI.click(findTestObject('Test Case 11/Page_ANDIMA HRMS/button_Manager'))

WebUI.click(findTestObject('Test Case 11/Page_ANDIMA HRMS/button_d1-select-_r_7'))

WebUI.click(findTestObject('Test Case 11/Page_ANDIMA HRMS/span_None _ top of hierarchy'))

WebUI.click(findTestObject('Test Case 11/Page_ANDIMA HRMS/button_Save Position'))

WebUI.click(findTestObject('Test Case 11/Page_ANDIMA HRMS/svg_lucide lucide-x'))

