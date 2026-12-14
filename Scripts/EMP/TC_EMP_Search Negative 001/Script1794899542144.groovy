
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

String baseUrl = 'https://andima-hrms-d3-week-4-w234.vercel.app/'

String targetId = employeeId.toString().trim()

assert !targetId.isEmpty() :
	'FAILED: Employee ID tidak boleh kosong.'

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
	"//h1[contains(normalize-space(.),'Direktori Pegawai') or contains(normalize-space(.),'Employee Directory')]"
)

WebUI.waitForElementVisible(direktoriTitle, 15)

TestObject searchInput = makeObject(
	'inputPencarianPegawai',
	"//input[contains(translate(@placeholder,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'cari nama') or contains(translate(@placeholder,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'cari pegawai') or contains(translate(@placeholder,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'search')]"
)

WebUI.waitForElementVisible(searchInput, 15)
WebUI.waitForElementClickable(searchInput, 15)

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

            const match = path.match(
                /^\\/employees\\/([^/]+)\\/?$/
            );

            return match ? match[1] : null;
        })
        .filter(Boolean);

        return Array.from(new Set(ids));
    ''', [])
}

List<String> initialIds = []

for (int i = 0; i < 10; i++) {
	initialIds = getVisibleEmployeeIds()

	if (!initialIds.isEmpty()) {
		break
	}

	WebUI.delay(1)
}

assert !initialIds.isEmpty() :
	'FAILED: Direktori awal tidak menampilkan kartu pegawai.'

WebUI.setText(
	searchInput,
	targetId
)

WebUI.verifyElementAttributeValue(
	searchInput,
	'value',
	targetId,
	10
)

List<String> visibleEmployeeIds = []

int stableEmptyCount = 0

for (int i = 0; i < 15; i++) {

	visibleEmployeeIds = getVisibleEmployeeIds()

	if (visibleEmployeeIds.isEmpty()) {
		stableEmptyCount++
	} else {
		stableEmptyCount = 0
	}

	if (stableEmptyCount >= 3) {
		break
	}

	WebUI.delay(1)
}

assert stableEmptyCount >= 3 :
	'FAILED: Pencarian masih menampilkan data pegawai. ' +
	'Employee ID yang terlihat: ' + visibleEmployeeIds

WebUI.verifyElementAttributeValue(
	searchInput,
	'value',
	targetId,
	10
)

String hasilHalaman = (String) WebUI.executeJavaScript('''
    const body = document.body.innerText || '';

    const messages = body.split('\\n')
        .map(text => text.trim())
        .filter(text =>
            /tidak ditemukan|tidak ada|no results|not found|no employees|no employee/i.test(text)
        );

    return messages.slice(0, 5).join(' | ');
''', [])

WebUI.comment(
	'Employee ID yang dicari: ' + targetId
)

WebUI.comment(
	'Jumlah hasil pegawai: ' + visibleEmployeeIds.size()
)

WebUI.comment(
	'Pesan halaman: ' + hasilHalaman
)

WebUI.comment(
	'PASSED: Pencarian ID tidak terdaftar tidak menampilkan hasil pegawai.'
)

WebUI.closeBrowser()