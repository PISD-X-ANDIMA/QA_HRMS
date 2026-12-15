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

WebUI.setText(findTestObject('Test Case 4/Page_Login  ANDIMA HRMS/input_manajemenandima.co.id'), 'valentadityaa@andima.co.id')

WebUI.setEncryptedText(findTestObject('Test Case 4/Page_Login  ANDIMA HRMS/input_'), 'L1xy4pe4Uhy0unWNNJFPNQ==')

WebUI.click(findTestObject('Test Case 4/Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.click(findTestObject('Test Case 4/Page_Pilih Modul/div_flex h-8 w-8 items-center justify-center rou'))

WebUI.click(findTestObject('Test Case 4/Page_Face Biometric Attendance  ANDIMA HRMS/span_Position  Competency'))

WebUI.click(findTestObject('Test Case 4/Page_Face Biometric Attendance  ANDIMA HRMS/a_Job Positions'))

WebUI.click(findTestObject('Test Case 4/Page_ANDIMA HRMS/div_rounded-xl border border-becabd_45 bg-whi'))

WebUI.click(findTestObject('Test Case 4/Page_ANDIMA HRMS/button_Add New Position'))

WebUI.setText(findTestObject('Test Case 4/Page_ANDIMA HRMS/input_e.g. Financial Analyst'), 'Supervisor QA Boundary')

WebUI.selectOptionByValue(findTestObject('Test Case 4/Page_ANDIMA HRMS/select_StaffOfficerSupervisorManagerDirectorVice'), 
    'Supervisor', false)

WebUI.setText(findTestObject('Test Case 4/Page_ANDIMA HRMS/textarea_Describe the main role and responsibili'), 'TEst aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa')

WebUI.click(findTestObject('Test Case 4/Page_ANDIMA HRMS/button_Save Position'))

WebUI.click(findTestObject('Test Case 4/Page_ANDIMA HRMS/p_Description cannot exceed 500 characters'))

WebUI.setText(findTestObject('Test Case 4/Page_ANDIMA HRMS/textarea_Describe the main role and responsibili'), 'TEst aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa')

WebUI.click(findTestObject('Test Case 4/Page_ANDIMA HRMS/button_Save Position'))

WebUI.click(findTestObject('Test Case 4/Page_ANDIMA HRMS/svg_lucide lucide-eye'))

WebUI.click(findTestObject('Test Case 4/Page_ANDIMA HRMS/p_TEst aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa'))

WebUI.click(findTestObject('Test Case 4/Page_ANDIMA HRMS/button_Close'))

WebUI.click(findTestObject('Test Case 4/Page_ANDIMA HRMS/button_Logout'))

