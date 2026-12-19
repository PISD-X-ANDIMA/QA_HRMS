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

WebUI.navigateToUrl('https://andima-hrms-pi.vercel.app/login')

WebUI.setText(findTestObject('Competency Gap/TC-003-02/Page_Login  ANDIMA HRMS/input_nameandima.co.id'), user)

WebUI.setText(findTestObject('Competency Gap/TC-003-02/Page_Login  ANDIMA HRMS/input_'), pass)

WebUI.click(findTestObject('Competency Gap/TC-003-02/Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.click(findTestObject('Competency Gap/TC-003-02/Page_Pilih Modul/a_Open module Human Capital  Management'))

WebUI.click(findTestObject('Competency Gap/TC-003-02/Page_Employee profile  ANDIMA HRMS/button_Performance  Training'))

WebUI.click(findTestObject('Competency Gap/TC-003-02/Page_Employee profile  ANDIMA HRMS/a_Daily KPI'))

WebUI.click(findTestObject('Competency Gap/TC-003-02/Page_ANDIMA HRMS/a_Competency Gap'))

WebUI.click(findTestObject('Competency Gap/TC-003-02/Page_Competency Gap  ANDIMA HRMS/button_Actions for dean frederick'))

WebUI.click(findTestObject('Competency Gap/TC-003-02/Page_Competency Gap  ANDIMA HRMS/a_View Detail'))

WebUI.click(findTestObject('Competency Gap/TC-003-02/Page_Competency Gap  ANDIMA HRMS/button_Assess Position Change'))

WebUI.click(findTestObject('Competency Gap/TC-003-02/Page_Competency Gap  ANDIMA HRMS/button_New position _'))

WebUI.click(findTestObject('Competency Gap/TC-003-02/Page_Competency Gap  ANDIMA HRMS/button_Associate Officer'))

WebUI.click(findTestObject('Competency Gap/TC-003-02/Page_Competency Gap  ANDIMA HRMS/button_Effective date _'))

WebUI.click(findTestObject('Competency Gap/TC-003-02/Page_Competency Gap  ANDIMA HRMS/button_18 Dec 2026'))

WebUI.click(findTestObject('Competency Gap/TC-003-02/Page_Competency Gap  ANDIMA HRMS/div_12345678910111213141516171819202122232425262'))

WebUI.click(findTestObject('Competency Gap/TC-003-02/Page_Competency Gap  ANDIMA HRMS/button_9 Dec 2026'))

WebUI.click(findTestObject('Competency Gap/TC-003-02/Page_Competency Gap  ANDIMA HRMS/button_18 Dec 2026'))

WebUI.click(findTestObject('Competency Gap/TC-003-02/Page_Competency Gap  ANDIMA HRMS/button_20 Dec 2026'))

WebUI.click(findTestObject('Competency Gap/TC-003-02/Page_Login  ANDIMA HRMS/form_d4-modal-form'))

WebUI.click(findTestObject('Competency Gap/TC-003-02/Page_Competency Gap  ANDIMA HRMS/button_Effective date _'))

WebUI.click(findTestObject('Competency Gap/TC-003-02/Page_Competency Gap  ANDIMA HRMS/button_19 Dec 2026'))

WebUI.click(findTestObject('Competency Gap/TC-003-02/Page_Competency Gap  ANDIMA HRMS/path_path'))

WebUI.click(findTestObject('Competency Gap/TC-003-02/Page_Competency Gap  ANDIMA HRMS/div_Discard changes_What you entered will not be'))

WebUI.click(findTestObject('Competency Gap/TC-003-02/Page_Competency Gap  ANDIMA HRMS/button_Close'))

WebUI.closeBrowser()
