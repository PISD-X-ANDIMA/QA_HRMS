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

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-015-Rekap-KPI-Tim-Positive/Page_Login  ANDIMA HRMS/input_nameandima.co.id'), GlobalVariable.D4_KPI_USER)

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-015-Rekap-KPI-Tim-Positive/Page_Login  ANDIMA HRMS/input_'), GlobalVariable.D4_PASSWORD)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-015-Rekap-KPI-Tim-Positive/Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-015-Rekap-KPI-Tim-Positive/Page_Pilih Modul/button_Indonesian'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-015-Rekap-KPI-Tim-Positive/Page_Pilih Modul/a_Masuk modul Human Capital  Management'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-015-Rekap-KPI-Tim-Positive/Page_Profil pegawai  ANDIMA HRMS/button_Kinerja  Pelatihan'))

WebUI.delay(3)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-015-Rekap-KPI-Tim-Positive/Page_Profil pegawai  ANDIMA HRMS/a_KPI Harian'))

WebUI.delay(3)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-015-Rekap-KPI-Tim-Positive/Page_KPI Harian  ANDIMA HRMS/h2_Tim  Des 2026'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-015-Rekap-KPI-Tim-Positive/Page_KPI Harian  ANDIMA HRMS/button__r_4'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-015-Rekap-KPI-Tim-Positive/Page_KPI Harian  ANDIMA HRMS/button_Des 2026'))

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-015-Rekap-KPI-Tim-Positive/Page_KPI Harian  ANDIMA HRMS/input_Cari nama atau posisi'),
    'Alfa')

WebUI.click(findTestObject('Daily KPI/TC-D4-008-015-Rekap-KPI-Tim-Positive/Page_KPI Harian  ANDIMA HRMS/th_Hari ini'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-015-Rekap-KPI-Tim-Positive/Page_KPI Harian  ANDIMA HRMS/th_Skor terkompilasi _ Gap dari 85'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-015-Rekap-KPI-Tim-Positive/Page_KPI Harian  ANDIMA HRMS/svg_lucide lucide-ellipsis-vertical lucide-more-'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-015-Rekap-KPI-Tim-Positive/Page_KPI Harian  ANDIMA HRMS/a_Lihat Detail'))

WebUI.delay(3)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-015-Rekap-KPI-Tim-Positive/Page_KPI Harian  ANDIMA HRMS/path_path'), FailureHandling.OPTIONAL)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-015-Rekap-KPI-Tim-Positive/Page_KPI Harian  ANDIMA HRMS/dt_Hari terisi'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-015-Rekap-KPI-Tim-Positive/Page_KPI Harian  ANDIMA HRMS/a_KPI Harian'))

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-015-Rekap-KPI-Tim-Positive/Page_KPI Harian  ANDIMA HRMS/input_Cari nama atau posisi'),
    'Bravo')

WebUI.click(findTestObject('Daily KPI/TC-D4-008-015-Rekap-KPI-Tim-Positive/Page_KPI Harian  ANDIMA HRMS/th_Hari ini'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-015-Rekap-KPI-Tim-Positive/Page_KPI Harian  ANDIMA HRMS/th_Skor terkompilasi _ Gap dari 85'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-015-Rekap-KPI-Tim-Positive/Page_KPI Harian  ANDIMA HRMS/svg_lucide lucide-ellipsis-vertical lucide-more-'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-015-Rekap-KPI-Tim-Positive/Page_KPI Harian  ANDIMA HRMS/a_Lihat Detail'))
