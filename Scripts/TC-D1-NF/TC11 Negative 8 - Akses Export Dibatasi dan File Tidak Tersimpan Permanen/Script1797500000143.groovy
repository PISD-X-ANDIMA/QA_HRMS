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

// TC-D1-NF-11 | Akses export dibatasi dan file tidak tersimpan permanen (Negative)
// Unduhan laporan di aplikasi dilakukan dari menu Reports & Export (data dari /api/d1/gap-analysis).
Hrms.login()

// 1) Tanpa sesi / token tidak valid: data laporan gap harus ditolak
Map no = Api.raw('GET', '/api/d1/gap-analysis?scope=all')
Hrms.check([401, 403].contains(Nf.st(no)), 'Data laporan gap tanpa token ditolak (status ' + no.status + ')')
Map bad = Api.raw('GET', '/api/d1/gap-analysis?scope=all', null, 'token-tidak-valid')
Hrms.check([401, 403].contains(Nf.st(bad)), 'Data laporan gap dengan token tidak valid ditolak (status ' + bad.status + ')')

// 2) HR (berhak) berhasil mengunduh Gap Analysis Report (PDF) melalui TLS 1.3
Hrms.open('laporan')
long since = System.currentTimeMillis()
String pdf = "(//*[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'gap analysis report')]/following::button[normalize-space(.)='PDF'])[1]"
Hrms.click(pdf)
File f = Hrms.waitDownload('pdf', since, 60)
Hrms.check(f != null, 'HR berhasil mengunduh Gap Analysis Report (PDF)' + (f ? (': ' + f.name + ' (' + f.length() + ' byte)') : ' (cek folder ' + Hrms.downloadDir() + ')'))
Hrms.check(Nf.tls('TLSv1.3') == 'TLSv1.3', 'Unduhan melalui koneksi TLS 1.3')

if (Nf.hasEmployee()) {
    Nf.loginEmployee()
    Hrms.open('posisi')
    Map e = Api.call('GET', '/api/d1/gap-analysis?scope=all')
    Hrms.check([401, 403].contains(Nf.st(e)), 'Employee ditolak saat mengambil data laporan gap (status ' + e.status + ')')
} else {
    Nf.employeeMissing('Employee harus ditolak saat export')
}
Hrms.manual('Penyimpanan file export di server tidak dapat diperiksa dari Katalon',
    ['Periksa storage server/bucket setelah export: tidak boleh ada salinan permanen file tanpa enkripsi',
     'Lampirkan bukti (daftar isi bucket / konfigurasi) pada laporan'])
Hrms.finish()
