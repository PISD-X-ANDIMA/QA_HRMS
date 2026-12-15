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

WebUI.setText(findTestObject('Test case 3/Page_Login  ANDIMA HRMS/input_manajemenandima.co.id'), 'valentadityaa@andima.co.id')

WebUI.setEncryptedText(findTestObject('Test case 3/Page_Login  ANDIMA HRMS/input_'), 'L1xy4pe4Uhy0unWNNJFPNQ==')

WebUI.click(findTestObject('Test case 3/Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.click(findTestObject('Test case 3/Page_Pilih Modul/a_Open module Human Capital  Management'))

WebUI.click(findTestObject('Test case 3/Page_Face Biometric Attendance  ANDIMA HRMS/button_Employee Management'))

WebUI.click(findTestObject('Test case 3/Page_Face Biometric Attendance  ANDIMA HRMS/a_Job Positions'))

WebUI.click(findTestObject('Test case 3/Page_ANDIMA HRMS/svg_lucide lucide-plus'))

WebUI.setText(findTestObject('Test case 3/Page_ANDIMA HRMS/input_e.g. Financial Analyst'), 'Analyst')

WebUI.selectOptionByValue(findTestObject('Test case 3/Page_ANDIMA HRMS/select_Finance and AccountingFinance, Accounting'), 
    '402fcefe-f1d4-43fa-b149-d7a7baccc5a4', false)

WebUI.selectOptionByValue(findTestObject('Test case 3/Page_ANDIMA HRMS/select_Finance and AccountingFinance, Accounting'), 
    'ac6d39a7-e270-4583-a387-5a754a226961', false)

WebUI.selectOptionByValue(findTestObject('Test case 3/Page_ANDIMA HRMS/select_StaffOfficerSupervisorManagerDirectorVice'), 
    'Supervisor', false)

WebUI.setText(findTestObject('Test case 3/Page_ANDIMA HRMS/textarea_Describe the main role and responsibili'), 'Departement tidak bisa kosong')

WebUI.click(findTestObject('Test case 3/Page_ANDIMA HRMS/button_Save Position'))

WebUI.click(findTestObject('Test case 3/Page_ANDIMA HRMS/button_Logout'))

