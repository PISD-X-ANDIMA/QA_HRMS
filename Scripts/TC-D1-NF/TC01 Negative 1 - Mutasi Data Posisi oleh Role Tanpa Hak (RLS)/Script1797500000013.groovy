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

// TC-D1-NF-01 | Mutasi data posisi oleh role tanpa hak (RLS) (Negative)
// Catatan: aplikasi memakai API /api/d1/* + Supabase (bukan klien Neon langsung), jadi mutasi diuji lewat API tanpa hak.
Hrms.login()
Hrms.open('posisi')
String s = Hrms.stamp()
String dept = 'Finance, Accounting & Tax'

// 1) INSERT tanpa token dan dengan token tidak valid harus ditolak
String nNo = 'RLS NoAuth ' + s
String nBad = 'RLS Invalid ' + s
// Request tanpa sesi browser (tanpa cookie) agar benar-benar tidak terautentikasi
Map r1 = Api.raw('POST', '/api/d1/positions', Api.positionBody(nNo, dept, 'Uji RLS tanpa token'))
Hrms.check([401, 403].contains(Nf.st(r1)), 'INSERT tanpa token ditolak (status ' + r1.status + ')')
Map r2 = Api.raw('POST', '/api/d1/positions', Api.positionBody(nBad, dept, 'Uji RLS token tidak valid'), 'token-tidak-valid')
Hrms.check([401, 403].contains(Nf.st(r2)), 'INSERT dengan token tidak valid ditolak (status ' + r2.status + ')')

// 2) UPDATE tanpa token pada posisi fixture harus ditolak / tidak mengubah data
String fixture = Hrms.ensurePosition('Supervisor QA Katalon')
Hrms.open('posisi')
List all = Api.items(Api.json(Api.call('GET', '/api/d1/positions?page=1&limit=1000')))
Map fx = all.find { (it.name ?: it.position_name)?.toString() == fixture } as Map
if (fx?.id) {
    String before = (fx.description ?: '').toString()
    Map r3 = Api.raw('PATCH', '/api/d1/positions/' + fx.id, [description: 'RLS DIUBAH ' + s])
    Hrms.check([401, 403, 404, 405].contains(Nf.st(r3)), 'UPDATE tanpa token ditolak (status ' + r3.status + ')')
    Map r4 = Api.raw('PUT', '/api/d1/positions/' + fx.id, [description: 'RLS DIUBAH ' + s])
    Hrms.check([401, 403, 404, 405].contains(Nf.st(r4)), 'PUT tanpa token ditolak (status ' + r4.status + ')')
    Map after = Api.call('GET', '/api/d1/positions/' + fx.id)
    Hrms.check(!(after.body ?: '').toString().contains('RLS DIUBAH ' + s), 'Deskripsi posisi fixture tidak berubah (sebelumnya: ' + before.take(60) + ')')
} else {
    KeywordUtil.markWarning('ID posisi fixture tidak ditemukan di respons API; uji UPDATE dilewati')
}

// 3) Pastikan request yang ditolak tidak membuat data
Hrms.open('posisi')
Hrms.searchPosition(nNo)
Hrms.check(!Hrms.exists(Hrms.rowXpath(nNo), 3), 'Tidak ada posisi dibuat oleh request tanpa token')
Hrms.searchPosition(nBad)
Hrms.check(!Hrms.exists(Hrms.rowXpath(nBad), 3), 'Tidak ada posisi dibuat oleh request dengan token tidak valid')

// 4) Operasi yang diizinkan (HR) berhasil dan tercatat di audit log
String nOk = 'RLS HR Allowed ' + s
Hrms.openAddPosition()
Hrms.fillPosition(nOk, dept, 'Supervisor', 'Operasi sah oleh HR')
Hrms.savePosition()
Hrms.open('posisi')
Hrms.searchPosition(nOk)
Hrms.check(Hrms.exists(Hrms.rowXpath(nOk), 10), 'HR berhasil menambah posisi (operasi diizinkan)')
Hrms.open('log-aktivitas')
Hrms.expectAny([nOk], 'Operasi sah HR tercatat di audit log', 15)

// 5) Peran Employee
if (Nf.hasEmployee()) {
    Nf.loginEmployee()
    Hrms.open('posisi')
    String nEmp = 'RLS Employee ' + s
    Map e1 = Api.call('POST', '/api/d1/positions', Api.positionBody(nEmp, dept, 'Uji RLS Employee'))
    Hrms.check([401, 403].contains(Nf.st(e1)), 'INSERT oleh Employee ditolak (status ' + e1.status + ')')
    if (fx?.id) {
        Map e2 = Api.call('PATCH', '/api/d1/positions/' + fx.id, [description: 'RLS EMP ' + s])
        Hrms.check([401, 403, 404, 405].contains(Nf.st(e2)), 'UPDATE oleh Employee ditolak (status ' + e2.status + ')')
    }
} else {
    Nf.employeeMissing('INSERT/UPDATE posisi oleh Employee harus ditolak (403)')
}
Hrms.manual('Peran Job Analyst / HR Manager / Admin dan akses langsung ke database tidak tersedia untuk akun uji ini',
    ['Siapkan akun uji tiap peran sesuai matriks TR-D1-001',
     'Ulangi langkah 1-4 dengan tiap akun; catat 1 aksi diizinkan dan 1 aksi ditolak per peran'])
Hrms.finish()
