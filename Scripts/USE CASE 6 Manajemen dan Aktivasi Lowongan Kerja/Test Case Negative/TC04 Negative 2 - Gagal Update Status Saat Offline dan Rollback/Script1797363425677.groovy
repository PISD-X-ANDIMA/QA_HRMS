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
import com.kms.katalon.core.webui.driver.DriverFactory as DriverFactory
import org.openqa.selenium.WrapsDriver as WrapsDriver
import org.openqa.selenium.chromium.ChromiumDriver as ChromiumDriver

WebUI.openBrowser(null)

WebUI.navigateToUrl('https://pisd-andima.vercel.app/login')

WebUI.setText(findTestObject('usecase 2/usecase_2 new/Page_Login  ANDIMA HRMS/input_Email_login-email'), usernameHR)

WebUI.setText(findTestObject('usecase 2/usecase_2 new/Page_Login  ANDIMA HRMS/input_Password_login-password'), passwordHR)

WebUI.click(findTestObject('usecase 2/usecase_2 new/Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.scrollToElement(findTestObject('usecase 2/Page_Pilih Modul/a_Open module Human Capital  Management'), 0)

WebUI.click(findTestObject('usecase 2/Page_Pilih Modul/a_Open module Human Capital  Management'))

WebUI.click(findTestObject('usecase 2/Page_Face Biometric Attendance  ANDIMA HRMS/button_Recruitment Pipeline'))

WebUI.click(findTestObject('usecase_6/Page_Face Biometric Attendance  ANDIMA HRMS/a_Job Openings'))

WebUI.waitForElementVisible(findTestObject('usecase_6/Page_Manajemen Lowongan Kerja - Squad D2  Andima HRMS  ANDIMA HRMS/button_Open'), 
    batasTimeoutDetik)

WebUI.click(findTestObject('usecase_6/Page_Manajemen Lowongan Kerja - Squad D2  Andima HRMS  ANDIMA HRMS/button_Open'))

// Putus koneksi internet browser (Offline) tepat sebelum memilih Closed
def rawDriver = DriverFactory.getWebDriver()
while (rawDriver instanceof WrapsDriver) {
    rawDriver = ((WrapsDriver) rawDriver).getWrappedDriver()
}
ChromiumDriver chromeDriver = (ChromiumDriver) rawDriver
chromeDriver.executeCdpCommand('Network.enable', [:])
chromeDriver.executeCdpCommand('Network.emulateNetworkConditions', [
    'offline'            : true,
    'latency'            : 0,
    'downloadThroughput' : 0,
    'uploadThroughput'   : 0
])

WebUI.click(findTestObject('usecase_6/Page_Manajemen Lowongan Kerja - Squad D2  Andima HRMS  ANDIMA HRMS/button_Closed'))

WebUI.delay(4)

WebUI.verifyTextNotPresent(pesanVerifikasi, false)

WebUI.delay(3)

WebUI.closeBrowser()