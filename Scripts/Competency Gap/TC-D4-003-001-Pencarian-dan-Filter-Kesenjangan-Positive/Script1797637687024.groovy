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

WebUI.setText(findTestObject('Competency Gap/TC-003-01/Page_Login  ANDIMA HRMS/input_nameandima.co.id'), user)

WebUI.setText(findTestObject('Competency Gap/TC-003-01/Page_Login  ANDIMA HRMS/input_'), pass)

WebUI.click(findTestObject('Competency Gap/TC-003-01/Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.click(findTestObject('Competency Gap/TC-003-01/Page_Pilih Modul/a_Open module Human Capital  Management'))

WebUI.click(findTestObject('Competency Gap/TC-003-01/Page_Employee profile  ANDIMA HRMS/button_Performance  Training'))

WebUI.click(findTestObject('Competency Gap/TC-003-01/Page_Employee profile  ANDIMA HRMS/a_Competency Gap'))

WebUI.click(findTestObject('Competency Gap/TC-003-01/Page_Competency Gap  ANDIMA HRMS/button_Notifications (2)'))

WebUI.click(findTestObject('Competency Gap/TC-003-01/Page_Competency Gap  ANDIMA HRMS/button_Filter'))

WebUI.click(findTestObject('Competency Gap/TC-003-01/Page_Competency Gap  ANDIMA HRMS/button_Status'))

WebUI.click(findTestObject('Competency Gap/TC-003-01/Page_Competency Gap  ANDIMA HRMS/button_Gap'))

WebUI.click(findTestObject('Competency Gap/TC-003-01/Page_Competency Gap  ANDIMA HRMS/button_Status'))

WebUI.click(findTestObject('Competency Gap/TC-003-01/Page_Competency Gap  ANDIMA HRMS/button_Met'))

WebUI.click(findTestObject('Competency Gap/TC-003-01/Page_Competency Gap  ANDIMA HRMS/button_Status'))

WebUI.click(findTestObject('Competency Gap/TC-003-01/Page_Competency Gap  ANDIMA HRMS/button_Not Evaluated'))

WebUI.click(findTestObject('Competency Gap/TC-003-01/Page_Competency Gap  ANDIMA HRMS/button_Reset filter'))

WebUI.closeBrowser()
