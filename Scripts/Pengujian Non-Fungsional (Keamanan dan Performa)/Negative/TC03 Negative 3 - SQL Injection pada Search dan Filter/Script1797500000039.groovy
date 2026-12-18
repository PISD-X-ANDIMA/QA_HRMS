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

// TC-D1-NF-03 | SQL Injection pada search dan filter (Negative)
// Hanya payload non-destruktif yang dijalankan (sesuai Test Data). Payload DROP TABLE tidak dikirim ke server bersama.
// Kriteria: payload tidak dieksekusi sebagai SQL -> tidak ada data tambahan yang bocor, tidak ada detail error
// database yang tampil, dan tabel tetap utuh. Respons error (400/500) tanpa data dianggap ditolak.
Hrms.login()
Hrms.open('posisi')
int before = Api.items(Api.json(Api.call('GET', '/api/d1/positions?page=1&limit=1000'))).size()
List<String> payloads = ["' OR '1'='1' --", "' OR 1=1--", '" OR ""="']
List<String> dbErrors = ['syntax error', 'SQLSTATE', 'PostgresError', 'postgres', 'pg_', 'relation "', 'ORA-', 'mysql']

// UI: search bar
for (String p : payloads) {
    Hrms.searchPosition(p)
    int rows = Nf.dataRows()
    Hrms.check(rows == 0, 'Search UI "' + p + '" diperlakukan sebagai teks: ' + rows + ' baris tampil')
    Hrms.expectNone(['Internal Server Error', 'syntax error', 'SQLSTATE', 'PostgresError'], 'Tidak ada pesan error database di UI untuk "' + p + '"')
}

// API: parameter search dan department
for (String p : payloads) {
    String enc = URLEncoder.encode(p, 'UTF-8')
    for (String q : ['search=' + enc, 'department=' + enc]) {
        Map r = Api.call('GET', '/api/d1/positions?' + q)
        int s = Nf.st(r)
        String body = (r.body ?: '').toString()
        int n = s == 200 ? Api.items(Api.json(r)).size() : 0
        KeywordUtil.logInfo('API ?' + q + ' -> status ' + s + ', ' + n + ' data')
        Hrms.check(n == 0, 'API ?' + q + ' tidak membocorkan data (status ' + s + ', ' + n + ' data)')
        Hrms.check(!dbErrors.any { body.toLowerCase().contains(it.toLowerCase()) }, 'API ?' + q + ' tidak menampilkan detail error database')
        if (s >= 500) KeywordUtil.markWarning('API ?' + q + ' mengembalikan ' + s + ' (payload ditolak tanpa data, disarankan diubah menjadi 400 VALIDATION_ERROR)')
    }
}

// Tabel tetap ada
Map after = Api.call('GET', '/api/d1/positions?page=1&limit=1000')
Api.expectStatus(after, [200], 'Tabel posisi tetap dapat dibaca setelah uji')
Hrms.check(Api.items(Api.json(after)).size() >= before, 'Jumlah posisi tidak berkurang (' + before + ' -> ' + Api.items(Api.json(after)).size() + ')')
Hrms.finish()
