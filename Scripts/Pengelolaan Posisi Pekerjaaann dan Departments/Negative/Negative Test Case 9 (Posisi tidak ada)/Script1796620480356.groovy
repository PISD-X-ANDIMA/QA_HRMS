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

WebUI.openBrowser('')

WebUI.navigateToUrl('https://pisd-andima.vercel.app')

WebUI.click(findTestObject('Test Case 9/Page_Login  ANDIMA HRMS/form_EmailPasswordLOGINDont have an account_ Re'))

WebUI.setText(
	findTestObject('Test Case 9/Page_Login  ANDIMA HRMS/input_nameandima.co.id'),
	'valentadityaa@andima.co.id'
)

WebUI.setEncryptedText(
	findTestObject('Test Case 9/Page_Login  ANDIMA HRMS/input_'),
	'L1xy4pe4Uhy0unWNNJFPNQ=='
)

WebUI.click(
	findTestObject('Test Case 9/Page_Login  ANDIMA HRMS/button_LOGIN')
)

WebUI.waitForElementClickable(
	findTestObject('Test Case 9/Page_/a_Open module Human Capital  Management'),
	10
)

WebUI.click(
	findTestObject('Test Case 9/Page_/a_Open module Human Capital  Management')
)

WebUI.waitForElementClickable(
	findTestObject('Test Case 9/Page_Face Biometric Attendance  ANDIMA HRMS/button_Position  Competency'),
	10
)

WebUI.click(
	findTestObject('Test Case 9/Page_Face Biometric Attendance  ANDIMA HRMS/button_Position  Competency')
)

WebUI.waitForElementClickable(
	findTestObject('Test Case 9/Page_ANDIMA HRMS/a_Job Positions'),
	10
)

WebUI.click(
	findTestObject('Test Case 9/Page_ANDIMA HRMS/a_Job Positions')
)

WebUI.navigateToUrl(
	'https://pisd-andima.vercel.app/positions/pos-999'
)

WebUI.waitForPageLoad(15)

WebUI.verifyElementPresent(
	findTestObject('Test Case 9/Page_Page not found  ANDIMA HRMS/h1_Page not found'),
	15,
	FailureHandling.STOP_ON_FAILURE
)

WebUI.verifyElementPresent(
	findTestObject('Test Case 9/Page_Page not found  ANDIMA HRMS/p_404'),
	10,
	FailureHandling.STOP_ON_FAILURE
)
WebUI.delay(10)

WebUI.click(
	findTestObject('Test Case 9/Page_Page not found  ANDIMA HRMS/a_Back to HRMS')
)

WebUI.delay(3)

WebUI.closeBrowser()