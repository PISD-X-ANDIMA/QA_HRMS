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
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil
import hrms.Hrms as Hrms
import hrms.Api as Api
import hrms.Nf as Nf

// TC-D1-NF-02 | Akses data posisi berstatus Inactive dibatasi (Negative)
Hrms.login()
Hrms.open('posisi')

// HR boleh melihat posisi Inactive
Map hr = Api.call('GET', '/api/d1/positions?status=Inactive')
Api.expectStatus(hr, [200], 'HR dapat membaca data posisi Inactive')
List li = Api.items(Api.json(hr))
KeywordUtil.logInfo('Jumlah data dari GET status=Inactive (HR): ' + li.size() + '; status: ' + li.collect { it.status }.countBy { it })
Hrms.selectFilter('All Statuses', 'Inactive')
KeywordUtil.logInfo('Baris Inactive di UI (HR): ' + Nf.dataRows())

// Tanpa token / token tidak valid tidak boleh menerima data Inactive
Map no = Api.raw('GET', '/api/d1/positions?status=Inactive')
Hrms.check([401, 403].contains(Nf.st(no)), 'Tanpa token: data Inactive ditolak (status ' + no.status + ')')
Map bad = Api.raw('GET', '/api/d1/positions?status=Inactive', null, 'token-tidak-valid')
Hrms.check([401, 403].contains(Nf.st(bad)), 'Token tidak valid: data Inactive ditolak (status ' + bad.status + ')')

// Employee tidak boleh menerima data Inactive / Deleted
if (Nf.hasEmployee()) {
    Nf.loginEmployee()
    Hrms.open('posisi')
    for (String st : ['Inactive', 'Deleted']) {
        Map e = Api.call('GET', '/api/d1/positions?status=' + st)
        List ei = Nf.st(e) == 200 ? Api.items(Api.json(e)) : []
        boolean leak = ei.any { (it.status ?: '').toString().equalsIgnoreCase(st) }
        Hrms.check([401, 403].contains(Nf.st(e)) || !leak, 'Employee tidak menerima data ' + st + ' (status ' + e.status + ', jumlah ' + ei.size() + ')')
    }
} else {
    Nf.employeeMissing('GET posisi Inactive/Deleted oleh Employee tidak boleh mengembalikan data')
}
Hrms.finish()
