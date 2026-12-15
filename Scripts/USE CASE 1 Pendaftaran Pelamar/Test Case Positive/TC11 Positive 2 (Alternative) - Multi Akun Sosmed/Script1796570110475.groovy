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

WebUI.navigateToUrl('https://pisd-andima.vercel.app/jobs')

WebUI.click(findTestObject('Page_Job List - Squad D2  Andima HRMS  ANDIMA HRMS/button_Apply 1 billing'))

WebUI.setText(findTestObject('Pendaftaran Pelamar/Page_Registration Form - Squad D2  Andima HRMS/input_Enter Name'), namaPelamar)

WebUI.click(findTestObject('Page_Registration Form - Squad D2  Andima HRMS  ANDIMA HRMS/button_Select Gender'))

WebUI.click(findTestObject('Page_Registration Form - Squad D2  Andima HRMS  ANDIMA HRMS/button_Female', [('gender') : 'genderFemale']), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.setText(findTestObject('Pendaftaran Pelamar/Page_/input_Enter Email'), emailPelamar)

WebUI.setText(findTestObject('Pendaftaran Pelamar/Page_/input_Enter NIK'), nikPelamar)

WebUI.setText(findTestObject('Pendaftaran Pelamar/Page_Registration Form - Squad D2  Andima HRMS/input_Enter Phone Number'), 
    noHpPelamar)

WebUI.click(findTestObject('Pendaftaran Pelamar/Page_Registration Form - Squad D2  Andima HRMS/svg_lucide lucide-chevron-down w-5 h-5 text-slat'))

WebUI.click(findTestObject('Pendaftaran Pelamar/Page_Registration Form - Squad D2  Andima HRMS/button_Instagram'))

WebUI.setText(findTestObject('Pendaftaran Pelamar/Page_Registration Form - Squad D2  Andima HRMS/input_Enter Instagram username or URL (e.g. use'), 
    usernameSosmed)

WebUI.click(findTestObject('Pendaftaran Pelamar Alternatif/Page_Registration Form - Squad D2  Andima HRMS/span_Add Sosial Media Account'))

WebUI.click(findTestObject('Pendaftaran Pelamar Alternatif/Page_Registration Form - Squad D2  Andima HRMS/svg_lucide lucide-chevron-down w-5 h-5 text-slat'))

WebUI.click(findTestObject('Pendaftaran Pelamar Alternatif/Page_Registration Form - Squad D2  Andima HRMS/button_Linkedin'))

WebUI.setText(findTestObject('Pendaftaran Pelamar Alternatif/Page_Registration Form - Squad D2  Andima HRMS/input_Enter Linkedin username or URL (e.g. user'), 
    usernameSosmed2)

WebUI.setText(findTestObject('Pendaftaran Pelamar/Page_Registration Form - Squad D2  Andima HRMS/input_Enter Link'), linkPortfolio)

WebUI.setText(findTestObject('Pendaftaran Pelamar/Page_Registration Form - Squad D2  Andima HRMS/input_Input Skill'), deskripsiSkill)

WebUI.uploadFile(findTestObject('Pendaftaran Pelamar/Page_Registration Form - Squad D2  Andima HRMS/input_hidden'), new File(
    com.kms.katalon.core.configuration.RunConfiguration.getProjectDir(), 'Data Files/Dummy_PDF/cv_valid.pdf').getAbsolutePath())

WebUI.uploadFile(findTestObject('Pendaftaran Pelamar/Page_Registration Form - Squad D2  Andima HRMS/input_hidden_1'), new File(
    com.kms.katalon.core.configuration.RunConfiguration.getProjectDir(), 'Data Files/Dummy_PDF/cert_valid.pdf').getAbsolutePath())

WebUI.click(findTestObject('Pendaftaran Pelamar/Page_Registration Form - Squad D2  Andima HRMS/span_Scouting'))

WebUI.click(findTestObject('Pendaftaran Pelamar/Page_Registration Form - Squad D2  Andima HRMS/span_Submit'), FailureHandling.STOP_ON_FAILURE)

WebUI.waitForElementVisible(findTestObject('Pendaftaran Pelamar/Page_Registration Form - Squad D2  Andima HRMS/a_Tutup'), 
    50, FailureHandling.STOP_ON_FAILURE)

WebUI.verifyTextPresent('Pendaftaran Berhasil!', false)

WebUI.delay(5)

WebUI.click(findTestObject('Pendaftaran Pelamar/Page_Registration Form - Squad D2  Andima HRMS/a_Tutup'))

WebUI.closeBrowser()

