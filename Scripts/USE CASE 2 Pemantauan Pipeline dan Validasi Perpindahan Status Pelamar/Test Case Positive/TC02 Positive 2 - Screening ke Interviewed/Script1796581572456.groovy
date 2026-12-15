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

WebUI.setText(findTestObject('usecase 2_tc2/Page_Login  ANDIMA HRMS/input_Email_login-email'), usernameHR)

WebUI.setText(findTestObject('usecase 2_tc2/Page_Login  ANDIMA HRMS/input_Password_login-password'), passwordHR)

WebUI.click(findTestObject('usecase 2_tc2/Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.scrollToElement(findTestObject('usecase 2/Page_Pilih Modul/a_Open module Human Capital  Management'), 0)

WebUI.click(findTestObject('usecase 2/Page_Pilih Modul/a_Open module Human Capital  Management'))

WebUI.click(findTestObject('usecase 2/Page_Face Biometric Attendance  ANDIMA HRMS/button_Recruitment Pipeline'))

WebUI.click(findTestObject('usecase 2/Page_Face Biometric Attendance  ANDIMA HRMS/a_Candidate Pipeline'))

WebUI.click(findTestObject('usecase 2/Page_Kanban Pipeline  Audit Trail - Squad D2  Andima HRMS  ANDIMA HRMS/svg_ellipsis_Screening'))

WebUI.click(findTestObject('usecase 2/Page_Kanban Pipeline  Audit Trail - Squad D2  Andima HRMS  ANDIMA HRMS/button_Interviewed'))

WebUI.click(findTestObject('usecase 2/Page_Kanban Pipeline  Audit Trail - Squad D2  Andima HRMS  ANDIMA HRMS/button_Select_All'))

WebUI.click(findTestObject('usecase 2/Page_Kanban Pipeline  Audit Trail - Squad D2  Andima HRMS  ANDIMA HRMS/button_Confirm  Move'))

WebUI.click(findTestObject('usecase 2/Page_Kanban Pipeline  Audit Trail - Squad D2  Andima HRMS  ANDIMA HRMS/button_Select_Date'))

WebUI.click(findTestObject('usecase 2/Page_Kanban Pipeline  Audit Trail - Squad D2  Andima HRMS  ANDIMA HRMS/button_Next_Month'))

WebUI.click(findTestObject('usecase 2/Page_Kanban Pipeline  Audit Trail - Squad D2  Andima HRMS  ANDIMA HRMS/button_Tanggal_Interview', 
        [('tanggalInterview') : tanggalInterview]))

WebUI.setText(findTestObject('usecase 2/Page_Kanban Pipeline  Audit Trail - Squad D2  Andima HRMS  ANDIMA HRMS/input_Jam_Interview'), 
    jamInterview)

WebUI.setText(findTestObject('usecase 2/Page_Kanban Pipeline  Audit Trail - Squad D2  Andima HRMS  ANDIMA HRMS/input_Menit_Interview'), 
    menitInterview)

WebUI.setText(findTestObject('usecase 2/Page_Kanban Pipeline  Audit Trail - Squad D2  Andima HRMS  ANDIMA HRMS/input_Meeting_Link'), 
    linkMeeting)

WebUI.click(findTestObject('usecase 2/Page_Kanban Pipeline  Audit Trail - Squad D2  Andima HRMS  ANDIMA HRMS/button_Send_Interview'))

WebUI.waitForElementVisible(findTestObject('usecase 2/Page_Kanban Pipeline  Audit Trail - Squad D2  Andima HRMS  ANDIMA HRMS/div_Moved to Interviewed'), 
    batasTimeoutDetik)

WebUI.verifyTextPresent(pesanVerifikasi, false)

WebUI.delay(3)

WebUI.closeBrowser()

