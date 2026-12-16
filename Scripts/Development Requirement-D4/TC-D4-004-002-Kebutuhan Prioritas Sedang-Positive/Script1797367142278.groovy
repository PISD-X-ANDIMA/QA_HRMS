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

WebUI.setText(findTestObject('Development Requirement-D4/TC-D4-004-002-Kebutuhan Prioritas Sedang-Positive/Page_Login  ANDIMA HRMS/input_nameandima.co.id'),
    user)

WebUI.setText(findTestObject('Development Requirement-D4/TC-D4-004-002-Kebutuhan Prioritas Sedang-Positive/Page_Login  ANDIMA HRMS/input_'),
    pw)

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-002-Kebutuhan Prioritas Sedang-Positive/Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-002-Kebutuhan Prioritas Sedang-Positive/Page_Pilih Modul/a_Open module Human Capital  Management'))

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-002-Kebutuhan Prioritas Sedang-Positive/Page_Employee profile  ANDIMA HRMS/span_Performance  Training'))

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-002-Kebutuhan Prioritas Sedang-Positive/Page_Employee profile  ANDIMA HRMS/a_Development Requirement'))

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-002-Kebutuhan Prioritas Sedang-Positive/Page_Development Requirement  ANDIMA HRMS/button_Add Development Requirement'))

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-002-Kebutuhan Prioritas Sedang-Positive/Page_Development Requirement  ANDIMA HRMS/button_Employee _'))

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-002-Kebutuhan Prioritas Sedang-Positive/Page_Development Requirement  ANDIMA HRMS/button_Abimanyu Wijaya  HCC-HR-MGR-003'))

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-002-Kebutuhan Prioritas Sedang-Positive/Page_Development Requirement  ANDIMA HRMS/button_Source type _'))

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-002-Kebutuhan Prioritas Sedang-Positive/Page_Development Requirement  ANDIMA HRMS/button_Position Change'))

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-002-Kebutuhan Prioritas Sedang-Positive/Page_Development Requirement  ANDIMA HRMS/button_Source reference _'))

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-002-Kebutuhan Prioritas Sedang-Positive/Page_Development Requirement  ANDIMA HRMS/button_Abimanyu Wijaya  HCC-HR-MGR-003'))

WebUI.setText(findTestObject('Development Requirement-D4/TC-D4-004-002-Kebutuhan Prioritas Sedang-Positive/Page_Development Requirement  ANDIMA HRMS/input_Example_ Raise Perencanaan Strategi  Angg'),
    tujuan)

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-002-Kebutuhan Prioritas Sedang-Positive/Page_Development Requirement  ANDIMA HRMS/button_Priority'))

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-002-Kebutuhan Prioritas Sedang-Positive/Page_Development Requirement  ANDIMA HRMS/button_Medium'))

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-002-Kebutuhan Prioritas Sedang-Positive/Page_Development Requirement  ANDIMA HRMS/input_Select or type a method'))

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-002-Kebutuhan Prioritas Sedang-Positive/Page_Development Requirement  ANDIMA HRMS/button_Abimanyu Wijaya  HCC-HR-MGR-003'))

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-002-Kebutuhan Prioritas Sedang-Positive/Page_Development Requirement  ANDIMA HRMS/button_PIC _'))

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-002-Kebutuhan Prioritas Sedang-Positive/Page_Development Requirement  ANDIMA HRMS/button_Bravo  Accounting Associate'))

WebUI.setText(findTestObject('Development Requirement-D4/TC-D4-004-002-Kebutuhan Prioritas Sedang-Positive/Page_Development Requirement  ANDIMA HRMS/textarea_Notes'),
    catatan)

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-002-Kebutuhan Prioritas Sedang-Positive/Page_Development Requirement  ANDIMA HRMS/button_Save Requirement'))

WebUI.click(findTestObject('Development Requirement-D4/TC-D4-004-002-Kebutuhan Prioritas Sedang-Positive/Page_Development Requirement  ANDIMA HRMS/div_SUCCEEDDevelopment requirement saved with it'))

WebUI.closeBrowser()
