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

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-014-Penanda-Tanggal-Kalender-Positive/Page_Login  ANDIMA HRMS/input_nameandima.co.id'), GlobalVariable.D4_KPI_USER_5)

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-014-Penanda-Tanggal-Kalender-Positive/Page_Login  ANDIMA HRMS/input_'), GlobalVariable.D4_KPI_PASSWORD_5)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-014-Penanda-Tanggal-Kalender-Positive/Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-014-Penanda-Tanggal-Kalender-Positive/Page_Pilih Modul/button_Indonesian'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-014-Penanda-Tanggal-Kalender-Positive/Page_Pilih Modul/a_Masuk modul Human Capital  Management'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-014-Penanda-Tanggal-Kalender-Positive/Page_Presensi Biometrik Wajah  ANDIMA HRMS/button_Kinerja  Pelatihan'))

WebUI.delay(3)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-014-Penanda-Tanggal-Kalender-Positive/Page_Presensi Biometrik Wajah  ANDIMA HRMS/a_KPI Harian'))

WebUI.delay(3)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-014-Penanda-Tanggal-Kalender-Positive/Page_KPI Harian  ANDIMA HRMS/h1_KPI Harian'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-014-Penanda-Tanggal-Kalender-Positive/Page_KPI Harian  ANDIMA HRMS/svg_lucide lucide-bell size-18px'))

WebUI.delay(3)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-014-Penanda-Tanggal-Kalender-Positive/Page_KPI Harian  ANDIMA HRMS/svg_lucide lucide-bell size-18px'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-014-Penanda-Tanggal-Kalender-Positive/Page_KPI Harian  ANDIMA HRMS/h1_KPI Harian'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-014-Penanda-Tanggal-Kalender-Positive/Page_KPI Harian  ANDIMA HRMS/p_KPI Harian hari ini dan 13 hari kerja lain bul'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-014-Penanda-Tanggal-Kalender-Positive/Page_KPI Harian  ANDIMA HRMS/p_Pilih tanggal yang belum diisi untuk mengisiny'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-014-Penanda-Tanggal-Kalender-Positive/Page_KPI Harian  ANDIMA HRMS/span_18'))

WebUI.delay(3)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-014-Penanda-Tanggal-Kalender-Positive/Page_KPI Harian  ANDIMA HRMS/span_17'))

WebUI.delay(3)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-014-Penanda-Tanggal-Kalender-Positive/Page_KPI Harian  ANDIMA HRMS/span_18'))

WebUI.delay(3)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-014-Penanda-Tanggal-Kalender-Positive/Page_KPI Harian  ANDIMA HRMS/span_19'))

WebUI.delay(3)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-014-Penanda-Tanggal-Kalender-Positive/Page_KPI Harian  ANDIMA HRMS/span_20'))

WebUI.delay(3)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-014-Penanda-Tanggal-Kalender-Positive/Page_KPI Harian  ANDIMA HRMS/span_17'))

WebUI.delay(3)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-014-Penanda-Tanggal-Kalender-Positive/Page_KPI Harian  ANDIMA HRMS/span_16'))

WebUI.delay(3)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-014-Penanda-Tanggal-Kalender-Positive/Page_KPI Harian  ANDIMA HRMS/span_15'))

WebUI.delay(3)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-014-Penanda-Tanggal-Kalender-Positive/Page_KPI Harian  ANDIMA HRMS/span_14'))

WebUI.delay(3)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-014-Penanda-Tanggal-Kalender-Positive/Page_KPI Harian  ANDIMA HRMS/span_18'))

WebUI.delay(3)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-014-Penanda-Tanggal-Kalender-Positive/Page_KPI Harian  ANDIMA HRMS/span_19'))
