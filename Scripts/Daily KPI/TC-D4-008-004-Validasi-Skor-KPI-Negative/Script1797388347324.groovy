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

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-001-Menyimpan-Lima-Skor-KPI-Positive/Page_Login  ANDIMA HRMS/input_nameandima.co.id'), email)

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-001-Menyimpan-Lima-Skor-KPI-Positive/Page_Login  ANDIMA HRMS/input_'), password)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-001-Menyimpan-Lima-Skor-KPI-Positive/Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-001-Menyimpan-Lima-Skor-KPI-Positive/Page_Pilih Modul/button_Indonesian'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-001-Menyimpan-Lima-Skor-KPI-Positive/Page_Pilih Modul/a_Masuk modul Human Capital  Management'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-001-Menyimpan-Lima-Skor-KPI-Positive/Page_Profil pegawai  ANDIMA HRMS/button_Kinerja  Pelatihan'))

WebUI.delay(5)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-001-Menyimpan-Lima-Skor-KPI-Positive/Page_Profil pegawai  ANDIMA HRMS/a_KPI Harian'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-004-Validasi-Skor-KPI-Negative/Page_KPI Harian  ANDIMA HRMS/span_15'))

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-004-Validasi-Skor-KPI-Negative/Page_KPI Harian  ANDIMA HRMS/input_Skor'), skor_error_1)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-004-Validasi-Skor-KPI-Negative/Page_KPI Harian  ANDIMA HRMS/p_daily-score-error-1'))

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-004-Validasi-Skor-KPI-Negative/Page_KPI Harian  ANDIMA HRMS/input_Skor'), skor_error_2)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-004-Validasi-Skor-KPI-Negative/Page_KPI Harian  ANDIMA HRMS/p_daily-score-error-1'))

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-004-Validasi-Skor-KPI-Negative/Page_KPI Harian  ANDIMA HRMS/input_Skor'), skor_1)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-004-Validasi-Skor-KPI-Negative/Page_KPI Harian  ANDIMA HRMS/input_Skor_1'))

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-004-Validasi-Skor-KPI-Negative/Page_KPI Harian  ANDIMA HRMS/input_Skor_2'), skor_3)

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-004-Validasi-Skor-KPI-Negative/Page_KPI Harian  ANDIMA HRMS/input_Skor_3'), skor_4)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-004-Validasi-Skor-KPI-Negative/Page_KPI Harian  ANDIMA HRMS/p_daily-score-error-4'))

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-004-Validasi-Skor-KPI-Negative/Page_KPI Harian  ANDIMA HRMS/input_Skor_4'), skor_5)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-004-Validasi-Skor-KPI-Negative/Page_KPI Harian  ANDIMA HRMS/button_Simpan'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-004-Validasi-Skor-KPI-Negative/Page_KPI Harian  ANDIMA HRMS/p_daily-score-error-2'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-004-Validasi-Skor-KPI-Negative/Page_KPI Harian  ANDIMA HRMS/p_daily-score-error-4'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-004-Validasi-Skor-KPI-Negative/Page_KPI Harian  ANDIMA HRMS/p_Periksa skor KPI 2, KPI 4_ isi bilangan bulat'))
