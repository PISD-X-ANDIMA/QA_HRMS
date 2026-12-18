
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
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

// ==========================================
// 1. OPEN BROWSER
// ==========================================

WebUI.openBrowser('')

WebUI.navigateToUrl('https://andima-hrms-pi.vercel.app/login')

// ==========================================
// 2. LOGIN
// ==========================================

WebUI.setText(
    findTestObject('test case 1/Page_Login  ANDIMA HRMS/input_nameandima.co.id'),
    'valentadityaa@andima.co.id'
)

WebUI.setEncryptedText(
    findTestObject('test case 1/Page_Login  ANDIMA HRMS/input_'),
    'L1xy4pe4Uhy0unWNNJFPNQ=='
)

WebUI.click(
    findTestObject('test case 1/Page_Login  ANDIMA HRMS/button_LOGIN')
)

WebUI.delay(2)

// ==========================================
// 3. OPEN HUMAN CAPITAL MANAGEMENT
// ==========================================

WebUI.click(
    findTestObject('test case 1/Page_Pilih Modul/a_Open module Human Capital  Management')
)

WebUI.delay(2)

// ==========================================
// 4. OPEN POSITION & COMPETENCY
// ==========================================

WebUI.click(
    findTestObject('test case 1/Page_Face Biometric Attendance  ANDIMA HRMS/span_Position  Competency')
)

WebUI.delay(2)

// ==========================================
// 5. OPEN JOB POSITIONS
// ==========================================

WebUI.click(
    findTestObject('test case 1/Page_Face Biometric Attendance  ANDIMA HRMS/a_Job Positions')
)

WebUI.delay(3)

// ==========================================
// 6. ADD NEW POSITION
// ==========================================

String baseName = 'Supervisor Analyst'
String positionName = baseName

int counter = 2
int maxAttempts = 20

WebUI.click(
    findTestObject('test case 1/Page_ANDIMA HRMS/button_Add New Position')
)

WebUI.delay(2)

// ==========================================
// 7. FILL POSITION DETAILS
// ==========================================

WebUI.click(
    findTestObject('test case 1/Page_ANDIMA HRMS/button_d1-select-_r_3')
)

WebUI.click(
    findTestObject('test case 1/Page_ANDIMA HRMS/button_Supervisor')
)

WebUI.click(
    findTestObject('test case 1/Page_ANDIMA HRMS/span_None _ top of hierarchy')
)

WebUI.click(
    findTestObject('test case 1/Page_ANDIMA HRMS/span_Cash Manager (Manager)')
)

WebUI.setText(
    findTestObject('test case 1/Page_ANDIMA HRMS/textarea_Describe the main role and responsibili'),
    'Menambahkan dan mengatur Tim'
)

// ==========================================
// 8. CREATE DUPLICATE NOTIFICATION OBJECT
// ==========================================

TestObject duplicateToast = new TestObject('duplicateToast')

duplicateToast.addProperty(
    'xpath',
    ConditionType.EQUALS,
    "//*[contains(text(), 'sudah ada')]"
)

// ==========================================
// 9. IF ELSE - CHECK DUPLICATE AND RETRY
// ==========================================

boolean saved = false

while (!saved && counter <= maxAttempts) {

    WebUI.comment('Mencoba menyimpan posisi: ' + positionName)

    // Isi nama posisi
    WebUI.setText(
        findTestObject('test case 1/Page_ANDIMA HRMS/input_e.g. Financial Analyst'),
        positionName
    )

    // Klik Save
    WebUI.click(
        findTestObject('test case 1/Page_ANDIMA HRMS/button_Save Position')
    )

    // Tunggu respons aplikasi
    WebUI.delay(2)

    // IF: Notifikasi duplikat muncul
    if (WebUI.verifyElementPresent(
        duplicateToast,
        2,
        FailureHandling.OPTIONAL
    )) {

        WebUI.comment('Nama posisi sudah digunakan: ' + positionName)

        // Tunggu notifikasi hilang
        WebUI.waitForElementNotPresent(
            duplicateToast,
            10,
            FailureHandling.OPTIONAL
        )

        // ELSE: Gunakan nama baru
        positionName = baseName + ' ' + counter

        counter++

        WebUI.comment('Mencoba nama baru: ' + positionName)

    } else {

        // Tidak ada notifikasi duplikat
        saved = true

        WebUI.comment('Tidak ditemukan notifikasi duplikat.')

    }
}

// ==========================================
// 10. CHECK FINAL RESULT
// ==========================================

if (saved) {

    WebUI.comment('Proses penyimpanan selesai dengan nama: ' + positionName)

    WebUI.delay(5)

    WebUI.closeBrowser()

} else {

    WebUI.comment('Gagal menyimpan setelah beberapa percobaan.')

    // Browser tetap terbuka agar bisa diperiksa.
    // Tidak langsung closeBrowser jika semua percobaan gagal.

    WebUI.takeScreenshot()

    assert false : 'Gagal menyimpan posisi setelah ' + maxAttempts + ' percobaan.'
}
