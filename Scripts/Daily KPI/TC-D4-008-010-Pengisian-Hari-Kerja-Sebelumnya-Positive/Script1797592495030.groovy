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

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-010-Pengisian-Hari-Kerja-Sebelumnya-Positive/Page_Login  ANDIMA HRMS/input_nameandima.co.id'), GlobalVariable.D4_KPI_USER)

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-010-Pengisian-Hari-Kerja-Sebelumnya-Positive/Page_Login  ANDIMA HRMS/input_'), GlobalVariable.D4_PASSWORD)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-010-Pengisian-Hari-Kerja-Sebelumnya-Positive/Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-010-Pengisian-Hari-Kerja-Sebelumnya-Positive/Page_Pilih Modul/button_Indonesian'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-010-Pengisian-Hari-Kerja-Sebelumnya-Positive/Page_Pilih Modul/a_Masuk modul Human Capital  Management'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-010-Pengisian-Hari-Kerja-Sebelumnya-Positive/Page_Profil pegawai  ANDIMA HRMS/button_Kinerja  Pelatihan'))

WebUI.delay(2)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-010-Pengisian-Hari-Kerja-Sebelumnya-Positive/Page_Profil pegawai  ANDIMA HRMS/a_KPI Harian'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-010-Pengisian-Hari-Kerja-Sebelumnya-Positive/Page_KPI Harian  ANDIMA HRMS/span_17'),
    FailureHandling.OPTIONAL)

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-010-Pengisian-Hari-Kerja-Sebelumnya-Positive/Page_KPI Harian  ANDIMA HRMS/input_Skor'),
    '86', FailureHandling.OPTIONAL)

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-010-Pengisian-Hari-Kerja-Sebelumnya-Positive/Page_KPI Harian  ANDIMA HRMS/input_Skor_1'),
    '88', FailureHandling.OPTIONAL)

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-010-Pengisian-Hari-Kerja-Sebelumnya-Positive/Page_KPI Harian  ANDIMA HRMS/input_Skor_2'),
    '84', FailureHandling.OPTIONAL)

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-010-Pengisian-Hari-Kerja-Sebelumnya-Positive/Page_KPI Harian  ANDIMA HRMS/input_Skor_3'),
    '90', FailureHandling.OPTIONAL)

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-010-Pengisian-Hari-Kerja-Sebelumnya-Positive/Page_KPI Harian  ANDIMA HRMS/input_Skor_4'),
    '88', FailureHandling.OPTIONAL)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-010-Pengisian-Hari-Kerja-Sebelumnya-Positive/Page_KPI Harian  ANDIMA HRMS/button_Simpan'),
    FailureHandling.OPTIONAL)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-010-Pengisian-Hari-Kerja-Sebelumnya-Positive/Page_KPI Harian  ANDIMA HRMS/button_Simpan_1'),
    FailureHandling.OPTIONAL)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-010-Pengisian-Hari-Kerja-Sebelumnya-Positive/Page_KPI Harian  ANDIMA HRMS/h2_Periode ini  Des 2026'))

WebUI.delay(2)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-010-Pengisian-Hari-Kerja-Sebelumnya-Positive/Page_KPI Harian  ANDIMA HRMS/dt_Skor terkompilasi'))

WebUI.delay(2)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-010-Pengisian-Hari-Kerja-Sebelumnya-Positive/Page_KPI Harian  ANDIMA HRMS/th_Tanggal'))

WebUI.delay(2)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-010-Pengisian-Hari-Kerja-Sebelumnya-Positive/Page_KPI Harian  ANDIMA HRMS/td_'))

WebUI.delay(2)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-010-Pengisian-Hari-Kerja-Sebelumnya-Positive/Page_KPI Harian  ANDIMA HRMS/td__1'))

WebUI.delay(2)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-010-Pengisian-Hari-Kerja-Sebelumnya-Positive/Page_KPI Harian  ANDIMA HRMS/td__2'))

WebUI.delay(2)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-010-Pengisian-Hari-Kerja-Sebelumnya-Positive/Page_KPI Harian  ANDIMA HRMS/td__3'))

WebUI.delay(2)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-010-Pengisian-Hari-Kerja-Sebelumnya-Positive/Page_KPI Harian  ANDIMA HRMS/td__4'))

WebUI.delay(2)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-010-Pengisian-Hari-Kerja-Sebelumnya-Positive/Page_KPI Harian  ANDIMA HRMS/dt_Skor terkompilasi'))
