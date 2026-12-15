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

WebUI.navigateToUrl('https://pisd-andima.vercel.app/')

WebUI.setText(findTestObject('004 - TC04/Page_Login  ANDIMA HRMS/input_nameandima.co.id'), 'valentadityaa@andima.co.id')

WebUI.setEncryptedText(findTestObject('004 - TC04/Page_Login  ANDIMA HRMS/input_'), 'L1xy4pe4Uhy0unWNNJFPNQ==')

WebUI.click(findTestObject('004 - TC04/Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.click(findTestObject('004 - TC04/Page_Pilih Modul/path_path'))

WebUI.click(findTestObject('004 - TC04/Page_Face Biometric Attendance  ANDIMA HRMS/button_Recruitment Pipeline'))

WebUI.click(findTestObject('004 - TC04/Page_Face Biometric Attendance  ANDIMA HRMS/span_Candidate Pipeline'))

WebUI.click(findTestObject('004 - TC04/Page_Kanban Pipeline  Audit Trail - Squad D2  Andima HRMS  ANDIMA HRMS/div_CandidateQualified2nd Applicant'))

WebUI.click(findTestObject('004 - TC04/Page_ANDIMA HRMS/span_Communication'))

WebUI.click(findTestObject('004 - TC04/Page_ANDIMA HRMS/button_Remove from Page'))

WebUI.click(findTestObject('004 - TC04/Page_ANDIMA HRMS/svg_lucide lucide-ellipsis-vertical lucide-more-'))

WebUI.click(findTestObject('004 - TC04/Page_ANDIMA HRMS/p_Candidate currently meets 5 of 11 requirements'))

WebUI.click(findTestObject('004 - TC04/Page_ANDIMA HRMS/svg_lucide lucide-x w-5 h-5'))

WebUI.setText(findTestObject('004 - TC04/Page_ANDIMA HRMS/input_Search by Requirement Set'), 'co')

WebUI.click(findTestObject('004 - TC04/Page_ANDIMA HRMS/button_Communication Input Percentage  Add'))

WebUI.click(findTestObject('004 - TC04/Page_Login  ANDIMA HRMS/button_LOGIN'))

