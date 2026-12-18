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
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser(null)

WebUI.navigateToUrl('https://pisd-andima.vercel.app')

WebUI.setText(findTestObject('Test Case 4/Page_Login  ANDIMA HRMS/input_nameandima.co.id'), 'valentadityaa@andima.co.id')

WebUI.setEncryptedText(findTestObject('Test Case 4/Page_Login  ANDIMA HRMS/input_'), 'L1xy4pe4Uhy0unWNNJFPNQ==')

WebUI.click(findTestObject('Test Case 4/Page_Login  ANDIMA HRMS/button_LOGIN'))

WebUI.click(findTestObject('Test Case 4/Page_Pilih Modul/a_Open module Human Capital  Management'))

WebUI.click(findTestObject('Test Case 4/Page_Face Biometric Attendance  ANDIMA HRMS/button_Position  Competency'))

WebUI.click(findTestObject('Test Case 4/Page_Face Biometric Attendance  ANDIMA HRMS/a_Job Positions'))

WebUI.click(findTestObject('Test Case 4/Page_ANDIMA HRMS/button_Add New Position'))

WebUI.setText(findTestObject('Test Case 4/Page_ANDIMA HRMS/input_e.g. Financial Analyst'), 'Analyst QA')

WebUI.click(findTestObject('Test Case 4/Page_ANDIMA HRMS/button_d1-select-_r_2'))

WebUI.click(findTestObject('Test Case 4/Page_ANDIMA HRMS/button_Finance, Accounting  Tax'))

WebUI.click(findTestObject('Test Case 4/Page_ANDIMA HRMS/button_d1-select-_r_3'))

WebUI.click(findTestObject('Test Case 4/Page_ANDIMA HRMS/button_Supervisor'))

WebUI.click(findTestObject('Test Case 4/Page_ANDIMA HRMS/span_None _ top of hierarchy'))

WebUI.click(findTestObject('Test Case 4/Page_ANDIMA HRMS/button_Cash Manager (Manager)'))

String description = 'Mulai sekarang, jadikan folder D:\\GitHub\\QA_HRMS-D1 sebagai project Katalon utama. Buka Katalon Studio, pilih File → Open Project, lalu pilih file QA.prj di folder tersebut. Pastikan Test Cases, Object Repository, Scripts, dan Test Suites muncul dengan benar. Setelah berhasil dibuka, seluruh pekerjaan seperti membuat Test Case, mengedit Script, dan menambahkan Object Repository dilakukan langsung di folder ini. Folder ANDIMA-HRMS-Automation-BACKUP tetap disimpan sebagai cadangan. Setiap selesai mengerjakan perubahan, kita akan menggunakan Git untuk commit dan push ke branch QA_HRMS_D1 di GitHub. Jangan mengedit kedua folder secara bersamaan agar tidak terjadi perbedaan file.'

WebUI.setText(findTestObject('Test Case 4/Page_ANDIMA HRMS/textarea_Describe the main role and responsibili'), description)

// Menyimpan posisi pertama
WebUI.click(findTestObject('Test Case 4/Page_ANDIMA HRMS/button_Save Position'))

WebUI.delay(2)

// Memeriksa notifikasi duplikat
String pageText = WebUI.executeJavaScript(
    'return document.body.innerText;',
    null
).toString().toLowerCase()

if (pageText.contains('sudah ada') ||
    pageText.contains('already exists') ||
    pageText.contains('duplicate')) {

    WebUI.comment('Analyst QA sudah digunakan. Mencoba Analyst QA 2.')

    // Menunggu modal notifikasi menghilang
    TestObject duplicateOverlay = new TestObject('duplicateOverlay')

    duplicateOverlay.addProperty(
        'xpath',
        ConditionType.EQUALS,
        "//div[contains(@class,'fixed') and contains(@class,'inset-0') and contains(@class,'z-50')]"
    )

    boolean overlayGone = WebUI.waitForElementNotPresent(
        duplicateOverlay,
        20,
        FailureHandling.OPTIONAL
    )

    if (overlayGone) {

        WebUI.delay(1)

        // Mengubah nama posisi menjadi Analyst QA 2
        WebUI.setText(
            findTestObject('Test Case 4/Page_ANDIMA HRMS/input_e.g. Financial Analyst'),
            'Analyst QA 2'
        )

        // Menyimpan kembali
        WebUI.click(findTestObject('Test Case 4/Page_ANDIMA HRMS/button_Save Position'))

        WebUI.delay(2)

        WebUI.comment('Percobaan penyimpanan Analyst QA 2 selesai.')

    } else {

        WebUI.takeScreenshot()

        assert false : 'Notifikasi duplikat belum menghilang sehingga proses penyimpanan dihentikan.'
    }

} else {

    WebUI.comment('Tidak ditemukan notifikasi duplikat Analyst QA.')

}

WebUI.delay(3)

WebUI.closeBrowser()
