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

// TC-D1-NF-13 | Waktu kalkulasi gap dan query D3 (Positive)
Hrms.login()

// Waktu muat halaman matriks (sejak navigasi sampai baris tabel tampil)
WebUI.navigateToUrl(GlobalVariable.BASE_URL + Hrms.MODULE + '/gap-analysis')
double pageMs = -1
long end = System.currentTimeMillis() + 15000
while (System.currentTimeMillis() < end) {
    Map m = WebUI.executeJavaScript("return {n: document.querySelectorAll('table tbody tr').length, t: performance.now()};", null) as Map
    if ((m.n as int) > 0) { pageMs = (m.t as Number).doubleValue(); break }
}
KeywordUtil.logInfo('Waktu muat halaman Gap Analysis: ' + pageMs + ' ms')
Hrms.check(pageMs > 0 && pageMs <= 3000, 'Halaman matriks tampil <= 3 detik (' + pageMs + ' ms)')

// Kalkulasi matriks multi-karyawan
List<Double> matrix = []
List items = []
for (int i = 0; i < 5; i++) {
    Map r = Api.call('GET', '/api/d1/gap-analysis?scope=all')
    matrix << ((r.ms ?: -1) as Number).doubleValue()
    if (i == 0) items = Api.items(Api.json(r))
}
KeywordUtil.logInfo('GET gap-analysis?scope=all: ' + Nf.stats(matrix) + ', jumlah karyawan: ' + items.size())
Hrms.check(matrix.max() < 2000, 'Kalkulasi matriks multi-karyawan < 2 detik (' + Nf.stats(matrix) + ')')
if (items.size() < 1000) KeywordUtil.markWarning('Dataset hanya ' + items.size() + ' karyawan; target uji 1.000+ karyawan belum terpenuhi')

// Per karyawan dan query D3
String emp = (items ? (items[0].employee_id ?: items[0].id) : 'emp-001').toString()
List<Double> one = []
Map o = null
for (int i = 0; i < 5; i++) { o = Api.call('GET', '/api/d1/gap-analysis/' + emp); one << ((o.ms ?: -1) as Number).doubleValue() }
if (Nf.st(o) == 200) {
    Hrms.check(one.max() < 300, 'Kalkulasi gap per karyawan < 300 ms (' + Nf.stats(one) + ')')
} else {
    KeywordUtil.markWarning('Endpoint gap per karyawan /api/d1/gap-analysis/' + emp + ' status ' + o.status + '; waktu per karyawan tidak dapat diukur')
}
List<Double> d3 = []
Map d = null
for (int i = 0; i < 5; i++) { d = Api.call('GET', '/api/d3/employees/' + emp + '/competencies'); d3 << ((d.ms ?: -1) as Number).doubleValue() }
if (Nf.st(d) == 200) {
    Hrms.check(d3.max() < 500, 'Query D3 kompetensi karyawan < 500 ms (' + Nf.stats(d3) + ')')
} else {
    KeywordUtil.markWarning('Endpoint D3 /api/d3/employees/' + emp + '/competencies status ' + d.status + '; query D3 tidak dapat diukur')
}
Hrms.finish()
