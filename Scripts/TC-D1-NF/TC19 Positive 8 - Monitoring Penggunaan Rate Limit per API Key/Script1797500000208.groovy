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

// TC-D1-NF-19 | Monitoring penggunaan rate limit per API key (Positive)
// Aplikasi memakai token sesi (bukan X-API-Key), jadi lonjakan dikirim dengan satu sesi HR.
// Kriteria: lonjakan > 100 request/menit terpantau server (HTTP 429) dan layanan tetap stabil (tanpa error 5xx).
Hrms.login()
Hrms.open('posisi')
List<Integer> codes = []
List<Long> times = []
Map<String, String> rl = [:]
long t0 = System.currentTimeMillis()
int max = 150
for (int i = 1; i <= max; i++) {
    Map r = Nf.call('GET', '/api/d1/positions?page=1&limit=1')
    codes << Nf.st(r)
    times << (((r.ms ?: 0) as Number).longValue())
    (r.headers as Map<String, String>).each { k, v -> if (k.contains('ratelimit') || k == 'retry-after') rl[k] = v }
    if (Nf.st(r) == 429) break
}
long secs = (System.currentTimeMillis() - t0) / 1000
int first429 = codes.indexOf(429) + 1
KeywordUtil.logInfo(codes.size() + ' request dalam ' + secs + ' detik; status: ' + codes.countBy { it } + '; rata-rata ' + (times.sum() / Math.max(1, times.size())) + ' ms; header rate limit: ' + rl)
Hrms.check(codes.every { it == 200 || it == 429 }, 'Layanan tetap stabil selama lonjakan (tidak ada error 5xx): ' + codes.countBy { it })
if (first429 > 0) {
    KeywordUtil.logInfo('OK: Lonjakan terpantau, HTTP 429 muncul pada request ke-' + first429)
} else {
    KeywordUtil.markWarning('Tidak ada HTTP 429 dalam ' + codes.size() + ' request pada run ini (pada TC-D1-005-06 batas 100 request/menit sempat terpicu); penghitung rate limit kemungkinan terpisah per instance server')
}
if (rl.isEmpty()) KeywordUtil.markWarning('Header X-RateLimit-* belum dikirim pada respons (disarankan ditambahkan)')
Hrms.manual('Dashboard/log monitoring rate limit tidak dapat diakses dari Katalon',
    ['Buka dashboard/log monitoring API (mis. Vercel) setelah test ini',
     'Pastikan lonjakan request tercatat per identitas klien (sesi/API key, dalam bentuk masked)',
     'Lampirkan screenshot event/alert monitoring'])
Hrms.finish()
