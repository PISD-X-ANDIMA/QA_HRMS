import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

String baseUrl = 'https://andima-hrms-d3-week-4-w234.vercel.app/'

String targetId = employeeId.toString().trim().toUpperCase()

assert targetId ==~ /[A-Z0-9-]+/ :
	'FAILED: Employee ID tidak valid.'

def makeObject = { String id, String xpath ->
	TestObject obj = new TestObject(id)
	obj.addProperty('xpath', ConditionType.EQUALS, xpath)
	return obj
}

TestObject emailInput = makeObject(
	'emailLogin',
	"//input[@type='email' or @name='email' or contains(@placeholder,'@')]"
)

TestObject passwordInput = makeObject(
	'passwordLogin',
	"//input[@type='password']"
)

WebUI.openBrowser('')
WebUI.maximizeWindow()

WebUI.navigateToUrl(baseUrl)

WebUI.waitForElementVisible(emailInput, 15)
WebUI.setText(emailInput, email.toString())

WebUI.waitForElementVisible(passwordInput, 15)
WebUI.setText(passwordInput, password.toString())

TestObject loginButton = findTestObject(
	'EMP_D3/Page_Login  ANDIMA HRMS/button_LOGIN'
)

WebUI.waitForElementClickable(loginButton, 15)
WebUI.click(loginButton)

TestObject menuProfil = findTestObject(
	'EMP_D3/Page_Presensi Biometrik Wajah  ANDIMA HRMS/span_Manajemen Profil Karyawan'
)

WebUI.waitForElementClickable(menuProfil, 20)
WebUI.click(menuProfil)

TestObject direktoriTitle = makeObject(
	'judulDirektoriPegawai',
	"//h1[contains(translate(normalize-space(.)," +
	"'ABCDEFGHIJKLMNOPQRSTUVWXYZ'," +
	"'abcdefghijklmnopqrstuvwxyz'),'direktori pegawai')" +
	" or contains(translate(normalize-space(.)," +
	"'ABCDEFGHIJKLMNOPQRSTUVWXYZ'," +
	"'abcdefghijklmnopqrstuvwxyz'),'employee directory')]"
)

WebUI.waitForElementVisible(direktoriTitle, 15)

TestObject searchInput = makeObject(
	'inputPencarianPegawai',
	"//input[contains(translate(@placeholder," +
	"'ABCDEFGHIJKLMNOPQRSTUVWXYZ'," +
	"'abcdefghijklmnopqrstuvwxyz'),'cari nama')" +
	" or contains(translate(@placeholder," +
	"'ABCDEFGHIJKLMNOPQRSTUVWXYZ'," +
	"'abcdefghijklmnopqrstuvwxyz'),'cari pegawai')" +
	" or contains(translate(@placeholder," +
	"'ABCDEFGHIJKLMNOPQRSTUVWXYZ'," +
	"'abcdefghijklmnopqrstuvwxyz'),'search')]"
)

WebUI.waitForElementVisible(searchInput, 15)
WebUI.waitForElementClickable(searchInput, 15)

WebUI.setText(searchInput, targetId)

WebUI.verifyElementAttributeValue(
	searchInput,
	'value',
	targetId,
	10
)

def getVisibleEmployeeIds = {
	return (List<String>) WebUI.executeJavaScript('''
        const ids = Array.from(
            document.querySelectorAll('a[href]')
        )
        .filter(a => a.getClientRects().length > 0)
        .map(a => {
            const path = new URL(
                a.href,
                document.baseURI
            ).pathname;

            const parts = path.split('/').filter(Boolean);

            if (
                parts.length === 2 &&
                parts[0] === 'employees'
            ) {
                return parts[1].toUpperCase();
            }

            return null;
        })
        .filter(Boolean);

        return Array.from(new Set(ids));
    ''', [])
}

List<String> visibleEmployeeIds = []

boolean searchPassed = false

for (int i = 0; i < 15; i++) {

	visibleEmployeeIds = getVisibleEmployeeIds()

	if (
		visibleEmployeeIds.size() == 1 &&
		visibleEmployeeIds.contains(targetId)
	) {
		searchPassed = true
		break
	}

	WebUI.delay(1)
}

WebUI.comment(
	'Employee ID dicari: ' + targetId
)

WebUI.comment(
	'Employee ID hasil pencarian: ' + visibleEmployeeIds
)

assert searchPassed :
	'FAILED: Hasil pencarian tidak sesuai. ' +
	'Target: ' + targetId +
	'. Hasil aktual: ' + visibleEmployeeIds

TestObject hasilPencarian = makeObject(
	'hasilEmployeeId',
	"//*[self::p or self::span][" +
	"translate(normalize-space(.)," +
	"'abcdefghijklmnopqrstuvwxyz'," +
	"'ABCDEFGHIJKLMNOPQRSTUVWXYZ')='${targetId}']"
)

WebUI.waitForElementVisible(
	hasilPencarian,
	15
)

WebUI.verifyMatch(
	WebUI.getText(hasilPencarian).trim(),
	'(?i)^' + targetId + '$',
	true
)

WebUI.verifyElementAttributeValue(
	searchInput,
	'value',
	targetId,
	10
)

WebUI.comment(
	'PASSED: Pencarian pegawai berhasil. ' +
	'Employee ID: ' + targetId
)

WebUI.closeBrowser()
