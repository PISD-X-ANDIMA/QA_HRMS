import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.testobject.ConditionType as ConditionType
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.webui.driver.DriverFactory as DriverFactory
import org.openqa.selenium.By as By
import org.openqa.selenium.WebDriver as WebDriver
import org.openqa.selenium.WebElement as WebElement
import org.openqa.selenium.support.ui.Select as Select
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import com.kms.katalon.core.llm.keyword.LlmKeywords as LLM
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import org.openqa.selenium.Keys as Keys
import internal.GlobalVariable as GlobalVariable

String baseUrl = 'https://andima-hrms-d3-week-4-w234.vercel.app/'

String targetEmployeeId = 'COM-FA-001'

String targetEmployeeName = 'Budi Santoso'

String upper = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'

String lower = 'abcdefghijklmnopqrstuvwxyz'

def makeObject = { String id, String xpath ->
    TestObject obj = new TestObject(id)

    obj.addProperty('xpath', ConditionType.EQUALS, xpath)

    return obj
}

def normalisasi = { String teks ->
    return (teks ?: '').toLowerCase().replaceAll('\\s+', ' ').trim()
}

TestObject emailInput = makeObject('emailLogin', '//input[@type=\'email\' or @name=\'email\' or contains(@placeholder,\'@\')]')

TestObject passwordInput = makeObject('passwordLogin', '//input[@type=\'password\']')

WebUI.openBrowser('')

WebUI.maximizeWindow()

WebUI.navigateToUrl(baseUrl)

WebUI.waitForElementVisible(emailInput, 15)

WebUI.setText(emailInput, email.toString())

WebUI.waitForElementVisible(passwordInput, 15)

WebUI.setMaskedText(passwordInput, password.toString())

TestObject loginButton = findTestObject('EMP_D3/Page_Login  ANDIMA HRMS/button_LOGIN')

WebUI.waitForElementClickable(loginButton, 20)

WebUI.click(loginButton)

TestObject menuProfil = findTestObject('EMP_D3/Page_Presensi Biometrik Wajah  ANDIMA HRMS/span_Manajemen Profil Karyawan')

WebUI.waitForElementClickable(menuProfil, 25)

WebUI.click(menuProfil)

TestObject judulDirektori = makeObject('judulDirektori', ('//*[self::h1 or self::h2][' + "contains(translate(normalize-space(.),'$upper','$lower'),'employee directory')") + 
    " or contains(translate(normalize-space(.),'$upper','$lower'),'direktori pegawai')]")

WebUI.waitForElementVisible(judulDirektori, 20)

WebDriver driver = DriverFactory.getWebDriver()

WebElement budiLink = null

for (int i = 0; i < 20; i++) {
    List<WebElement> links = driver.findElements(By.cssSelector('a[href]'))

    budiLink = links.find({ WebElement el ->
            try {
                String href = el.getAttribute('href') ?: ''

                String path = new URI(href).getPath()

                boolean correctId = path.equalsIgnoreCase('/employees/' + targetEmployeeId) || path.equalsIgnoreCase(('/employees/' + 
                    targetEmployeeId) + '/')

                return (correctId && el.isDisplayed()) && el.isEnabled()
            }
            catch (Exception ignored) {
                return false
            } 
        })

    if (budiLink != null) {
        break
    }
    
    WebUI.delay(1)
}

assert budiLink != null

WebUI.comment((('Target pegawai: ' + targetEmployeeName) + ' - ') + targetEmployeeId)

WebUI.executeJavaScript('arguments[0].scrollIntoView({block:"center"});', [budiLink])

try {
    budiLink.click()
}
catch (Exception clickError) {
    Boolean clicked = ((WebUI.executeJavaScript('\n\t\tconst targetId = arguments[0];\n\n\t\tconst link = Array.from(\n\t\t\tdocument.querySelectorAll(\'a[href]\')\n\t\t).find(a => {\n\n\t\t\tconst path = new URL(\n\t\t\t\ta.href,\n\t\t\t\tdocument.baseURI\n\t\t\t).pathname.replace(/\\/$/, \'\');\n\n\t\t\treturn path.toLowerCase() ===\n\t\t\t\t(\'/employees/\' + targetId).toLowerCase();\n\t\t});\n\n\t\tif (!link || link.getClientRects().length === 0) {\n\t\t\treturn false;\n\t\t}\n\n\t\tlink.click();\n\t\treturn true;\n\t', 
            [targetEmployeeId])) as Boolean)

    assert clicked : 'FAILED: View Profile Budi Santoso tidak dapat diklik.'
} 

TestObject judulProfil = makeObject('judulProfil', ('//*[self::h1 or self::h2][' + "contains(translate(normalize-space(.),'$upper','$lower'),'employee profile')") + 
    " or contains(translate(normalize-space(.),'$upper','$lower'),'profil pegawai')]")

WebUI.waitForElementVisible(judulProfil, 20)

String pathProfil = new URI(WebUI.getUrl()).getPath()

assert pathProfil.equalsIgnoreCase('/employees/' + targetEmployeeId) : 'FAILED: Halaman profil bukan milik Budi Santoso.'

String teksProfil = (WebUI.executeJavaScript('return document.body.innerText || "";', []) ?: '').toString()

assert normalisasi(teksProfil).contains(normalisasi(targetEmployeeName)) : 'FAILED: Nama Budi Santoso tidak ditemukan pada halaman profil.'

TestObject ubahStatus = makeObject('ubahStatus', ('//*[self::a or self::button][' + "contains(translate(normalize-space(.),'$upper','$lower'),'ubah status')") + 
    " or contains(translate(normalize-space(.),'$upper','$lower'),'change status')]")

WebUI.waitForElementClickable(ubahStatus, 20)

WebUI.click(ubahStatus)

TestObject halamanStatus = makeObject('halamanUbahStatus', ('//*[self::h1 or self::h2][' + "contains(translate(normalize-space(.),'$upper','$lower'),'ubah status kepegawaian')") + 
    " or contains(translate(normalize-space(.),'$upper','$lower'),'change employment status')]")

WebUI.waitForElementVisible(halamanStatus, 20)

String pathStatus = new URI(WebUI.getUrl()).getPath()

assert pathStatus.equalsIgnoreCase(('/employees/' + targetEmployeeId) + '/status') : 'FAILED: Halaman Ubah Status bukan milik Budi Santoso.'

def cariStatusDropdown = { 
    List<WebElement> selects = driver.findElements(By.cssSelector('select'))

    return selects.find({ WebElement el ->
            try {
                if (!(el.isDisplayed()) || !(el.isEnabled())) {
                    return false
                }
                
                String attributes = normalisasi((((el.getAttribute('name') ?: '' + ' ') + el.getAttribute('id') ?: '') + 
                    ' ') + el.getAttribute('aria-label') ?: '')

                List<String> options = new Select(el).getOptions().collect({ WebElement option ->
                        normalisasi(option.getText())
                    })

                return attributes.contains('status') || options.any({ 
                        ((((it.contains('select status') || it.contains('select employment status')) || it.contains('pilih status')) || 
                        it.contains('permanent')) || it.contains('resigned')) || it.contains('terminated')
                    })
            }
            catch (Exception ignored) {
                return false
            } 
        })
}

WebElement statusElement = null

for (int i = 0; i < 15; i++) {
    statusElement = cariStatusDropdown()

    if (statusElement != null) {
        break
    }
    
    WebUI.delay(1)
}

assert statusElement != null : 'FAILED: Dropdown Status Baru tidak ditemukan.'

Select statusSelect = new Select(statusElement)

List<WebElement> statusOptions = statusSelect.getOptions()

assert !(statusOptions.isEmpty()) : 'FAILED: Dropdown Status tidak memiliki opsi.'

def opsiKosong = { WebElement option ->
    String value = (option.getAttribute('value') ?: '').trim()

    String label = normalisasi(option.getText())

    return value.isEmpty() && ((label.contains('select') || label.contains('pilih')) || label.isEmpty())
}

int emptyIndex = statusOptions.findIndexOf({ WebElement option ->
        opsiKosong(option)
    })

assert emptyIndex >= 0 : 'FAILED: Opsi kosong Status Baru tidak ditemukan.'

WebElement selectedBefore = statusSelect.getFirstSelectedOption()

String selectedValue = (selectedBefore.getAttribute('value') ?: '').trim()

if (!(selectedValue.isEmpty())) {
    assert (statusOptions[emptyIndex]).isEnabled() : 'FAILED: Placeholder Status Baru dinonaktifkan.'

    statusSelect.selectByIndex(emptyIndex)
}

WebElement dropdownAfter = cariStatusDropdown()

assert dropdownAfter != null : 'FAILED: Dropdown hilang setelah pemilihan.'

Select statusAfter = new Select(dropdownAfter)

String finalValue = (statusAfter.getFirstSelectedOption().getAttribute('value') ?: '').trim()

assert finalValue.isEmpty() : 'FAILED: Status Baru belum kosong.'

WebUI.comment('Status Baru Budi Santoso dibiarkan kosong.')

TestObject simpanStatus = makeObject('simpanStatus', ('//button[' + "contains(translate(normalize-space(.),'$upper','$lower'),'simpan status')") + 
    " or contains(translate(normalize-space(.),'$upper','$lower'),'save status')]")

WebUI.waitForElementClickable(simpanStatus, 20)

WebUI.click(simpanStatus)

String expectedPattern = (((('(?i)^(?:invalid\\s+employment\\s+status|' + 'employment\\s+status\\s+is\\s+invalid|') + 'status\\s+(?:kepegawaian\\s+)?tidak\\s+valid|') + 
'status\\s+(?:baru\\s+)?(?:harus|wajib)\\s+dipilih|') + '(?:employment\\s+)?status\\s+is\\s+required|') + 'please\\s+select\\s+(?:a\\s+)?(?:employment\\s+)?status)\\.?$'

String actualError = ''

String halamanAktual = ''

for (int i = 0; i < 15; i++) {
    halamanAktual = (WebUI.executeJavaScript('return document.body.innerText || "";', []) ?: '').toString()

    List<String> barisHalaman = halamanAktual.readLines().collect({ String baris ->
            baris.replaceAll('\\s+', ' ').trim()
        }).findAll({ 
            !(it.isEmpty())
        })

    actualError = barisHalaman.find({ String baris ->
            baris.matches(expectedPattern)
        }) ?: ''

    if (!(actualError.isEmpty())) {
        break
    }
    
    WebUI.delay(1)
}

assert !(actualError.isEmpty())

WebUI.verifyMatch(actualError, expectedPattern, true)

WebUI.comment('PASSED: Pesan validasi Status Baru ditemukan: ' + actualError)

WebUI.closeBrowser()

