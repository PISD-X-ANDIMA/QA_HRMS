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

WebUI.setText(findTestObject('Training Tracking/TC-D4-005-001/Page_Login  ANDIMA HRMS/input_nameandima.co.id'), user)

WebUI.setText(findTestObject('Training Tracking/TC-D4-005-001/Page_Login  ANDIMA HRMS/input_'), pw)

WebUI.click(findTestObject('Training Tracking/TC-D4-005-001/Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.click(findTestObject('Training Tracking/TC-D4-005-001/Page_Pilih Modul/a_Open module Human Capital  Management'))

WebUI.click(findTestObject('Training Tracking/TC-D4-005-001/Page_Employee profile  ANDIMA HRMS/button_Performance  Training'))

WebUI.click(findTestObject('Training Tracking/TC-D4-005-001/Page_Employee profile  ANDIMA HRMS/span_Development Requirement'))

WebUI.setText(findTestObject('Training Tracking/TC-D4-005-001/Page_Development Requirement  ANDIMA HRMS/input_Search name or position'),
    cari)

WebUI.click(findTestObject('Training Tracking/TC-D4-005-001/Page_Development Requirement  ANDIMA HRMS/button_Actions for Penguatan Kemampuan Collectio'))

WebUI.click(findTestObject('Training Tracking/TC-D4-005-001/Page_Development Requirement  ANDIMA HRMS/a_View Detail'))

WebUI.click(findTestObject('Training Tracking/TC-D4-005-001/Page_Development Requirement  ANDIMA HRMS/button_Add Training'))

WebUI.setText(findTestObject('Training Tracking/TC-D4-005-001/Page_Development Requirement  ANDIMA HRMS/input_Training _ activity _'),
    aktivitas)

WebUI.click(findTestObject('Training Tracking/TC-D4-005-001/Page_Development Requirement  ANDIMA HRMS/button_Save Training'))

WebUI.click(findTestObject('Training Tracking/TC-D4-005-001/Page_Development Requirement  ANDIMA HRMS/div_SUCCEEDTraining saved and linked to its deve'))

WebUI.closeBrowser()
