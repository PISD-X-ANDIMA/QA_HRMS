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

WebUI.navigateToUrl('https://pisd-andima.vercel.app/login')

WebUI.setText(findTestObject('Development Requirement-D4/TC-D4-004-009/Page_Login  ANDIMA HRMS/input_nameandima.co.id'),
    user)

WebUI.setText(findTestObject('Development Requirement-D4/TC-D4-004-009/Page_Login  ANDIMA HRMS/input_'), pw)

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-009/Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-009/Page_Pilih Modul/a_Open module Human Capital  Management'))

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-009/Page_Employee profile  ANDIMA HRMS/span_Performance  Training'))

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-009/Page_Employee profile  ANDIMA HRMS/a_Development Requirement'))

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-009/Page_Development Requirement  ANDIMA HRMS/circle_circle'))

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-009/Page_Development Requirement  ANDIMA HRMS/a_Update progress in Training'))

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-009/Page_Training Tracking  ANDIMA HRMS/button_Update Progress'))

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-009/Page_Training Tracking  ANDIMA HRMS/button_Status _'))

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-009/Page_Training Tracking  ANDIMA HRMS/button_Completed'))

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-009/Page_Training Tracking  ANDIMA HRMS/button_Result _'))

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-009/Page_Training Tracking  ANDIMA HRMS/button_Passed'))

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-009/Page_Training Tracking  ANDIMA HRMS/input_Decide laterThe Passed result is saved now'))

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-009/Page_Training Tracking  ANDIMA HRMS/button_Save Progress'))

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-009/Page_Training Tracking  ANDIMA HRMS/div_SUCCEEDTraining Completed (Passed). Once the'))

WebUI.closeBrowser()
