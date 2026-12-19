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

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Login  ANDIMA HRMS/input_nameandima.co.id'), GlobalVariable.D4_KPI_USER)

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Login  ANDIMA HRMS/input_'), GlobalVariable.D4_PASSWORD)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Pilih Modul/button_Indonesian'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Pilih Modul/a_Masuk modul Human Capital  Management'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Profil pegawai  ANDIMA HRMS/button_Kinerja  Pelatihan'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Profil pegawai  ANDIMA HRMS/a_KPI Harian'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_KPI Harian  ANDIMA HRMS/h2_Tim  Des 2026'))

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_KPI Harian  ANDIMA HRMS/input_Cari nama atau posisi'),
    'Angela Dellarosa')

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_KPI Harian  ANDIMA HRMS/strong_Angela Dellarosa'))

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_KPI Harian  ANDIMA HRMS/input_Cari nama atau posisi'),
    'Deltaoga Putra')

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_KPI Harian  ANDIMA HRMS/button_Logout'))

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Login  ANDIMA HRMS/input_nameandima.co.id'), GlobalVariable.D4_KPI_USER_4)

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Login  ANDIMA HRMS/input_'), GlobalVariable.D4_KPI_PASSWORD_4)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Pilih Modul/span_ID'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Pilih Modul/a_Masuk modul Human Capital  Management'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Presensi Biometrik Wajah  ANDIMA HRMS/span_Kinerja  Pelatihan'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Profil pegawai  ANDIMA HRMS/a_KPI Harian'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_KPI Harian  ANDIMA HRMS/svg_lucide lucide-bell size-18px'))

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_KPI Harian  ANDIMA HRMS/input_Cari nama atau posisi'),
    'Angela Dellarosa')

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_KPI Harian  ANDIMA HRMS/strong_Angela Dellarosa_1'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_KPI Harian  ANDIMA HRMS/button_Logout_1'))

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Login  ANDIMA HRMS/input_nameandima.co.id'), GlobalVariable.D4_KPI_USER_5)

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Login  ANDIMA HRMS/input_'), GlobalVariable.D4_KPI_PASSWORD_5)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Pilih Modul/a_Masuk modul Human Capital  Management'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Presensi Biometrik Wajah  ANDIMA HRMS/span_Kinerja  Pelatihan'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Profil pegawai  ANDIMA HRMS/a_KPI Harian'))

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_KPI Harian  ANDIMA HRMS/input_Cari nama atau posisi'),
    'Angela Dellarosa')

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_KPI Harian  ANDIMA HRMS/strong_Angela Dellarosa_1'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_KPI Harian  ANDIMA HRMS/button_Logout_1'))

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Login  ANDIMA HRMS/input_nameandima.co.id'), GlobalVariable.D4_KPI_USER_6)

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Login  ANDIMA HRMS/input_'), GlobalVariable.D4_KPI_PASSWORD_6)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Pilih Modul/h3_Human Capital  Management'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Presensi Biometrik Wajah  ANDIMA HRMS/span_Kinerja  Pelatihan'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Profil pegawai  ANDIMA HRMS/a_KPI Harian'))

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_KPI Harian  ANDIMA HRMS/input_Cari nama atau posisi'),
    'Angela Dellarosa')

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_KPI Harian  ANDIMA HRMS/strong_Angela Dellarosa_1'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_KPI Harian  ANDIMA HRMS/button_Logout_1'))

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Login  ANDIMA HRMS/input_nameandima.co.id'), GlobalVariable.D4_KPI_USER_2)

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Login  ANDIMA HRMS/input_'), GlobalVariable.D4_KPI_PASSWORD_2)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Pilih Modul/a_Masuk modul Human Capital  Management'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Profil pegawai  ANDIMA HRMS/span_Kinerja  Pelatihan'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_Profil pegawai  ANDIMA HRMS/a_KPI Harian'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-016-Pembatasan-Hak-Finalisasi-Negative/Page_KPI Harian  ANDIMA HRMS/dt_Skor terkompilasi'))
