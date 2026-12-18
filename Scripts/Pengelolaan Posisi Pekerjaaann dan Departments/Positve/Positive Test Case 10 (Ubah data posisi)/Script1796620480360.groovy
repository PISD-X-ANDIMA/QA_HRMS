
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

WebUI.setText(
    findTestObject('Test case 10/Page_Login  ANDIMA HRMS/input_nameandima.co.id'),
    'valentadityaa@andima.co.id'
)

WebUI.setEncryptedText(
    findTestObject('Test case 10/Page_Login  ANDIMA HRMS/input_'),
    'L1xy4pe4Uhy0unWNNJFPNQ=='
)

WebUI.click(
    findTestObject('Test case 10/Page_Login  ANDIMA HRMS/button_LOGIN')
)

WebUI.waitForElementClickable(
    findTestObject('Test case 10/Page_Pilih Modul/a_Open module Human Capital  Management'),
    15
)

WebUI.click(
    findTestObject('Test case 10/Page_Pilih Modul/a_Open module Human Capital  Management')
)

WebUI.waitForElementClickable(
    findTestObject('Test case 10/Page_Face Biometric Attendance  ANDIMA HRMS/button_Position  Competency'),
    15
)

WebUI.click(
    findTestObject('Test case 10/Page_Face Biometric Attendance  ANDIMA HRMS/button_Position  Competency')
)

WebUI.waitForElementClickable(
    findTestObject('Test case 10/Page_Face Biometric Attendance  ANDIMA HRMS/a_Job Positions'),
    15
)

WebUI.click(
    findTestObject('Test case 10/Page_Face Biometric Attendance  ANDIMA HRMS/a_Job Positions')
)

WebUI.waitForElementClickable(
    findTestObject('Test case 10/Page_ANDIMA HRMS/input_size-4 rounded border-becabd text-'),
    15
)

WebUI.click(
    findTestObject('Test case 10/Page_ANDIMA HRMS/input_size-4 rounded border-becabd text-')
)

WebUI.waitForElementClickable(
    findTestObject('Test case 10/Page_ANDIMA HRMS/svg_lucide lucide-pen lucide-edit-2'),
    15
)

WebUI.click(
    findTestObject('Test case 10/Page_ANDIMA HRMS/svg_lucide lucide-pen lucide-edit-2')
)

WebUI.waitForElementVisible(
    findTestObject('Test case 10/Page_ANDIMA HRMS/textarea_Describe the main role and responsibili'),
    15
)

WebUI.setText(
    findTestObject('Test case 10/Page_ANDIMA HRMS/textarea_Describe the main role and responsibili'),
    'Mengawasi dan menambahkan tim'
)

WebUI.click(
    findTestObject('Test case 10/Page_ANDIMA HRMS/span_Cash Manager (Manager)')
)

WebUI.click(
    findTestObject('Test case 10/Page_ANDIMA HRMS/button_HR Manager (Manager)')
)

WebUI.waitForElementClickable(
    findTestObject('Test case 10/Page_ANDIMA HRMS/button_Save Position'),
    15
)

WebUI.click(
    findTestObject('Test case 10/Page_ANDIMA HRMS/button_Save Position')
)

WebUI.waitForElementVisible(
    findTestObject('Test case 10/Page_ANDIMA HRMS/div_swal2-title'),
    15
)

WebUI.verifyElementPresent(
    findTestObject('Test case 10/Page_ANDIMA HRMS/div_swal2-success-ring'),
    10,
    FailureHandling.STOP_ON_FAILURE
)

WebUI.delay(3)

WebUI.closeBrowser()
