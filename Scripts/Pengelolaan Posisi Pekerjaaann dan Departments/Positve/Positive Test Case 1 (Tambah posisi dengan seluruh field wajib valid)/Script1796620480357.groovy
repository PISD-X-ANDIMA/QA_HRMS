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

WebUI.navigateToUrl('https://pwp4ntxw-3000.asse.devtunnels.ms/login')

WebUI.click(findTestObject('test case 1/Page_/button_continue'))

WebUI.setText(findTestObject('test case 1/Page_Login  ANDIMA HRMS/input_manajemenandima.co.id'), 'valentadityaa@andima.co.id')

WebUI.setEncryptedText(findTestObject('test case 1/Page_Login  ANDIMA HRMS/input_'), 'uBE+35n+7wA=')

WebUI.click(findTestObject('test case 1/Page_Login  ANDIMA HRMS/svg_w-5 h-5'))

WebUI.setEncryptedText(findTestObject('test case 1/Page_Login  ANDIMA HRMS/input__1'), 'L1xy4pe4Uhy0unWNNJFPNQ==')

WebUI.click(findTestObject('test case 1/Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.click(findTestObject('test case 1/Page_Pilih Modul/a_Open module Human Capital  Management'))

WebUI.click(findTestObject('test case 1/Page_Face Biometric Attendance  ANDIMA HRMS/path_path'))

WebUI.click(findTestObject('test case 1/Page_Face Biometric Attendance  ANDIMA HRMS/a_Job Positions'))

WebUI.click(findTestObject('test case 1/Page_ANDIMA HRMS/button_Add New Position'))

WebUI.setText(findTestObject('test case 1/Page_ANDIMA HRMS/input_e.g. Financial Analyst'), 'Supervisor QA')

WebUI.click(findTestObject('test case 1/Page_ANDIMA HRMS/button_d1-select-_r_2'))

WebUI.click(findTestObject('test case 1/Page_ANDIMA HRMS/span_Finance, Accounting  Tax'))

WebUI.click(findTestObject('test case 1/Page_ANDIMA HRMS/button_d1-select-_r_3'))

WebUI.click(findTestObject('test case 1/Page_ANDIMA HRMS/button_Supervisor'))

WebUI.setText(findTestObject('test case 1/Page_ANDIMA HRMS/textarea_Describe the main role and responsibili'), 'Test data tambah')

WebUI.click(findTestObject('test case 1/Page_ANDIMA HRMS/button_Save Position'))

WebUI.click(findTestObject('test case 1/Page_ANDIMA HRMS/div_Job PositionsManage job positions, departmen'))

