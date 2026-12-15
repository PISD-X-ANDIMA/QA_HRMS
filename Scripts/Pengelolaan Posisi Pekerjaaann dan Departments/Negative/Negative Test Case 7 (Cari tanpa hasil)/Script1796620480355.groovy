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

WebUI.setText(findTestObject('Page_ANDIMA HRMS/Test case 7/Page_Login  ANDIMA HRMS/input_manajemenandima.co.id'), 'valentadityaa@andima.co.id')

WebUI.setEncryptedText(findTestObject('Page_ANDIMA HRMS/Test case 7/Page_Login  ANDIMA HRMS/input_'), 'L1xy4pe4Uhy0unWNNJFPNQ==')

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test case 7/Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test case 7/Page_Pilih Modul/a_Open module Human Capital  Management'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test case 7/Page_Face Biometric Attendance  ANDIMA HRMS/button_Position  Competency'))

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test case 7/Page_Face Biometric Attendance  ANDIMA HRMS/a_Job Positions'))

WebUI.setEncryptedText(findTestObject('Page_ANDIMA HRMS/Test case 7/Page_Login  ANDIMA HRMS/input_'), '9NLz+4tGZcQ=')

WebUI.click(findTestObject('Page_ANDIMA HRMS/Test case 7/Page_ANDIMA HRMS/div_All DepartmentsFinance, Accounting  TaxFina'))

WebUI.selectOptionByValue(findTestObject('Page_ANDIMA HRMS/Test case 7/Page_ANDIMA HRMS/select_All Departments'), 'ac6d39a7-e270-4583-a387-5a754a226961', 
    false)

WebUI.selectOptionByValue(findTestObject('Page_ANDIMA HRMS/Test case 7/Page_ANDIMA HRMS/select_aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa'), 
    '053696f5-0ea0-4c75-b73a-2d1c68c4ae88', false)

WebUI.selectOptionByValue(findTestObject('Page_ANDIMA HRMS/Test case 7/Page_ANDIMA HRMS/select_Papale'), '402fcefe-f1d4-43fa-b149-d7a7baccc5a4', 
    false)

WebUI.selectOptionByValue(findTestObject('Page_ANDIMA HRMS/Test case 7/Page_ANDIMA HRMS/select_asdas'), 'ALL', false)

WebUI.setEncryptedText(findTestObject('Page_ANDIMA HRMS/Test case 7/Page_Login  ANDIMA HRMS/input_'), 'ip2NK6vhirU=')

WebUI.setText(findTestObject('Page_ANDIMA HRMS/Test case 7/Page_ANDIMA HRMS/input_Search position name or code'), 'zxxx')

WebUI.sendKeys(findTestObject('Page_ANDIMA HRMS/Test case 7/Page_ANDIMA HRMS/input_Search position name or code'), Keys.chord(
        Keys.ENTER))

