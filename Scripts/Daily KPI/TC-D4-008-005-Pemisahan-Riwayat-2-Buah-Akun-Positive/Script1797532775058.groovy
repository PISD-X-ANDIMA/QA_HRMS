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

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_Login  ANDIMA HRMS/input_nameandima.co.id'), GlobalVariable.D4_KPI_USER_2)

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_Login  ANDIMA HRMS/input_'), GlobalVariable.D4_KPI_PASSWORD_2)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_Pilih Modul/button_Indonesian'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_Pilih Modul/a_Masuk modul Human Capital  Management'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_Profil pegawai  ANDIMA HRMS/button_Kinerja  Pelatihan'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_Profil pegawai  ANDIMA HRMS/a_KPI Harian'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_KPI Harian  ANDIMA HRMS/td_86.10 _ 100'))

WebUI.delay(5)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_KPI Harian  ANDIMA HRMS/button_Logout'))

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_Login  ANDIMA HRMS/input_nameandima.co.id'), GlobalVariable.D4_KPI_USER_3)

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_Login  ANDIMA HRMS/input_'), GlobalVariable.D4_KPI_PASSWORD_3)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_Login  ANDIMA HRMS/button_LOGIN_1'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_Pilih Modul/button_Indonesia'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_Pilih Modul/a_Masuk modul Human Capital  Management'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_Profil pegawai  ANDIMA HRMS/button_Kinerja  Pelatihan'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_Profil pegawai  ANDIMA HRMS/a_KPI Harian'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_KPI Harian  ANDIMA HRMS/span_17'),
    FailureHandling.OPTIONAL)

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_KPI Harian  ANDIMA HRMS/input_Skor'),
    skor1, FailureHandling.OPTIONAL)

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_KPI Harian  ANDIMA HRMS/input_Skor_1'),
    skor2, FailureHandling.OPTIONAL)

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_KPI Harian  ANDIMA HRMS/input_Skor_2'),
    skor3, FailureHandling.OPTIONAL)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_KPI Harian  ANDIMA HRMS/button_Simpan'),
    FailureHandling.OPTIONAL)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_KPI Harian  ANDIMA HRMS/button_Simpan_1'),
    FailureHandling.OPTIONAL)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_KPI Harian  ANDIMA HRMS/td_86.10 _ 100'))

WebUI.delay(5)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_KPI Harian  ANDIMA HRMS/button_Logout'))

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_Login  ANDIMA HRMS/input_nameandima.co.id'), GlobalVariable.D4_KPI_USER_2)

WebUI.setText(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_Login  ANDIMA HRMS/input_'), GlobalVariable.D4_KPI_PASSWORD_2)

WebUI.click(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_Login  ANDIMA HRMS/button_LOGIN_1'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_Pilih Modul/button_Indonesia'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_Pilih Modul/a_Masuk modul Human Capital  Management'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_Profil pegawai  ANDIMA HRMS/button_Kinerja  Pelatihan'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_Profil pegawai  ANDIMA HRMS/a_KPI Harian'))

WebUI.click(findTestObject('Daily KPI/TC-D4-008-005-Pemisahan-Riwayat-2-Buah-Akun-Positive/Page_KPI Harian  ANDIMA HRMS/td_86.10 _ 100'))
