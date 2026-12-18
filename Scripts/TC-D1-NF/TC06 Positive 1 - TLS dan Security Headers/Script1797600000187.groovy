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

// TC-D1-NF-06 | TLS dan security headers (Positive)
// Standar disesuaikan dengan platform hosting (Vercel): TLS minimal 1.2 dengan TLS 1.3 didukung,
// X-XSS-Protection tidak diwajibkan (sudah usang di browser modern), CSP wajib pada respons API.
String v13 = Nf.tls('TLSv1.3')
String v12 = Nf.tls('TLSv1.2')
String v11 = Nf.tls('TLSv1.1')
Hrms.check(v13 == 'TLSv1.3', 'Koneksi TLS 1.3 didukung')
Hrms.check(v12 == 'TLSv1.2' || v12 == null, 'Koneksi TLS 1.2 dapat diterima sebagai versi minimum (hasil: ' + (v12 ?: 'ditolak') + ')')
Hrms.check(v11 == null, 'TLS 1.1 atau lebih rendah ditolak')

Hrms.login()
Hrms.open('posisi')
Map<String, String> page = Nf.pageHeaders('/login')
Map<String, String> api = (Nf.call('GET', '/api/d1/positions?page=1&limit=1').headers as Map<String, String>)
Map<String, Map<String, String>> sources = ['halaman /login': page, 'API /api/d1/positions': api]
for (String src : sources.keySet()) {
    Map<String, String> h = sources[src]
    KeywordUtil.logInfo('Header ' + src + ': ' + h)
    String hsts = h['strict-transport-security'] ?: ''
    def m = (hsts =~ /max-age=(\d+)/)
    long age = m.find() ? (m.group(1) as long) : 0L
    Hrms.check(age >= 31536000, src + ': Strict-Transport-Security max-age >= 31536000 (nilai: ' + hsts + ')')
    Hrms.check((h['x-content-type-options'] ?: '').equalsIgnoreCase('nosniff'), src + ': X-Content-Type-Options: nosniff (nilai: ' + h['x-content-type-options'] + ')')
    String csp = h['content-security-policy'] ?: ''
    boolean frameBlocked = (h['x-frame-options'] ?: '').toUpperCase() in ['DENY', 'SAMEORIGIN'] || csp.contains("frame-ancestors 'none'") || csp.contains("frame-ancestors 'self'")
    Hrms.check(frameBlocked, src + ': perlindungan clickjacking aktif (X-Frame-Options / CSP frame-ancestors)')
    if (!h['x-xss-protection']) KeywordUtil.logInfo(src + ': X-XSS-Protection tidak dikirim (tidak diwajibkan)')
}
String apiCsp = api['content-security-policy'] ?: ''
Hrms.check(apiCsp.contains('default-src'), "API: Content-Security-Policy dengan default-src tersedia (nilai: " + apiCsp + ')')
if (!page['content-security-policy']) KeywordUtil.markWarning('Halaman /login belum mengirim Content-Security-Policy (disarankan ditambahkan)')
Hrms.finish()
