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

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-008-Formulir-dari-Notifikasi-Positive/Page_Login  ANDIMA HRMS/input_nameandima.co.id'), GlobalVariable.D4_KPI_USER)

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-008-Formulir-dari-Notifikasi-Positive/Page_Login  ANDIMA HRMS/input_'), GlobalVariable.D4_PASSWORD)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-008-Formulir-dari-Notifikasi-Positive/Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-008-Formulir-dari-Notifikasi-Positive/Page_Pilih Modul/button_Indonesian'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-008-Formulir-dari-Notifikasi-Positive/Page_Pilih Modul/a_Masuk modul Human Capital  Management'))

WebUI.delay(3)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-008-Formulir-dari-Notifikasi-Positive/Page_Profil pegawai  ANDIMA HRMS/button_Kinerja  Pelatihan'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-008-Formulir-dari-Notifikasi-Positive/Page_Profil pegawai  ANDIMA HRMS/a_KPI Harian'))

WebUI.delay(3)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-008-Formulir-dari-Notifikasi-Positive/Page_KPI Harian  ANDIMA HRMS/span_Isi sekarang'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-008-Formulir-dari-Notifikasi-Positive/Page_KPI Harian  ANDIMA HRMS/h2_KPI saya hari ini'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-008-Formulir-dari-Notifikasi-Positive/Page_KPI Harian  ANDIMA HRMS/div_18 Des 2026'),
    FailureHandling.OPTIONAL)

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-008-Formulir-dari-Notifikasi-Positive/Page_KPI Harian  ANDIMA HRMS/input_Skor'),
    '100', FailureHandling.OPTIONAL)

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-008-Formulir-dari-Notifikasi-Positive/Page_KPI Harian  ANDIMA HRMS/input_Skor_1'),
    '100', FailureHandling.OPTIONAL)

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-008-Formulir-dari-Notifikasi-Positive/Page_KPI Harian  ANDIMA HRMS/input_Skor_2'),
    '100', FailureHandling.OPTIONAL)

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-008-Formulir-dari-Notifikasi-Positive/Page_KPI Harian  ANDIMA HRMS/input_Skor_3'),
    '100', FailureHandling.OPTIONAL)

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-008-Formulir-dari-Notifikasi-Positive/Page_KPI Harian  ANDIMA HRMS/input_Skor_4'),
    '100', FailureHandling.OPTIONAL)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-008-Formulir-dari-Notifikasi-Positive/Page_KPI Harian  ANDIMA HRMS/button_Simpan'),
    FailureHandling.OPTIONAL)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-008-Formulir-dari-Notifikasi-Positive/Page_KPI Harian  ANDIMA HRMS/button_Simpan_1'),
    FailureHandling.OPTIONAL)
