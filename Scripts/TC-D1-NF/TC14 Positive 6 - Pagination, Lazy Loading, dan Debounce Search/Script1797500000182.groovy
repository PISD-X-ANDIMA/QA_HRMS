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

// TC-D1-NF-14 | Pagination, lazy loading, dan debounce search (Positive)
Hrms.login()
Hrms.open('posisi')

// Pagination
int total = Api.items(Api.json(Api.call('GET', '/api/d1/positions?page=1&limit=1000'))).size()
int rows = Nf.dataRows()
KeywordUtil.logInfo('Total posisi (API): ' + total + ', baris di halaman pertama: ' + rows)
Hrms.check(rows <= 20, 'Halaman list menampilkan maksimal 20 baris (' + rows + ' baris)')
if (total > 20) {
    boolean pager = Hrms.exists("//button[contains(@aria-label,'ext') or normalize-space(.)='Next' or normalize-space(.)='>' or normalize-space(.)='2']", 3)
    Hrms.check(pager, 'Kontrol pagination tersedia karena posisi > 20')
}

// Debounce search
String box = Hrms.ph('Search position name or code...')
Hrms.click(box)
Nf.netStart()
WebUI.sendKeys(Hrms.x(box), 'Manager')
Hrms.pause(3)
List<Number> ks = Nf.keys()
List<Map> reqs = Nf.net(['position', 'search', 'manager'])
KeywordUtil.logInfo('Ketikan: ' + ks.size() + ', request pencarian: ' + reqs.collect { it.url })
if (reqs.isEmpty()) {
    KeywordUtil.markWarning('Tidak ada request saat mengetik: pencarian diproses di sisi klien, debounce request tidak dapat diukur')
} else {
    double last = ks ? ks.max().doubleValue() : 0d
    double delay = (reqs[0].t as Number).doubleValue() - last
    Hrms.check(reqs.size() < 'Manager'.length(), 'Request search tidak dikirim per ketikan (' + reqs.size() + ' request untuk 7 karakter)')
    Hrms.check(delay >= 300 && delay <= 500, String.format('Request search dikirim setelah jeda 300-500 ms (jeda %.0f ms)', delay))
}

// Lazy loading detail
Hrms.searchPosition('')
String first = "(//table//tbody//tr//button[@aria-label='View Details' or @title='View Details' or normalize-space(.)='View Details'])[1]"
Nf.netStart()
Hrms.click(first)
Hrms.pause(3)
List<Map> det = Nf.net()
KeywordUtil.logInfo('Request saat membuka detail: ' + det.collect { it.url })
Hrms.check(!det.isEmpty(), 'Data detail posisi dimuat on demand saat dialog dibuka (' + det.size() + ' request)')
Hrms.finish()
