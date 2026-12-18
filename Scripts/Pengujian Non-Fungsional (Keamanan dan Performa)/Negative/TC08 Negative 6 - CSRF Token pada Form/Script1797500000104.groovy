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

// TC-D1-NF-08 | CSRF / token pada form (Negative)
// Aplikasi memakai token Bearer sesi (bukan token CSRF tersembunyi di form); diuji: tanpa token, token tidak valid, token valid.
// Request tanpa token / token tidak valid dikirim langsung dari Katalon (tanpa cookie browser).
Hrms.login()
Hrms.open('posisi')
String s = Hrms.stamp()
String dept = 'Finance, Accounting & Tax'
String nNo = 'CSRF NoToken ' + s
String nBad = 'CSRF Invalid ' + s
String nOk = 'CSRF Valid ' + s

Map r1 = Api.raw('POST', '/api/d1/positions', Api.positionBody(nNo, dept, 'Uji tanpa token'))
Hrms.check([401, 403].contains(Nf.st(r1)), 'Tambah Posisi tanpa token ditolak (status ' + r1.status + ')')
Map r2 = Api.raw('POST', '/api/d1/positions', Api.positionBody(nBad, dept, 'Uji token tidak valid'), 'token-tidak-valid')
Hrms.check([401, 403].contains(Nf.st(r2)), 'Tambah Posisi dengan token tidak valid ditolak (status ' + r2.status + ')')

Map kpi = [position_id: '00000000-0000-0000-0000-000000000000', kpis: [[kpi_name: 'CSRF Test', kpi_target: 90, kpi_weight: 100]]]
Map k1 = Api.raw('POST', '/api/d1/kpi', kpi)
Hrms.check([401, 403].contains(Nf.st(k1)), 'Simpan KPI tanpa token ditolak (status ' + k1.status + ')')
Map k2 = Api.raw('POST', '/api/d1/kpi', kpi, 'token-tidak-valid')
Hrms.check([401, 403].contains(Nf.st(k2)), 'Simpan KPI dengan token tidak valid ditolak (status ' + k2.status + ')')

Map r3 = Api.call('POST', '/api/d1/positions', Api.positionBody(nOk, dept, 'Uji token valid'))
Api.expectStatus(r3, [200, 201], 'Tambah Posisi dengan token sesi valid berhasil')

Hrms.open('posisi')
Hrms.searchPosition(nNo)
Hrms.check(!Hrms.exists(Hrms.rowXpath(nNo), 3), 'Tidak ada data tersimpan dari request tanpa token')
Hrms.searchPosition(nBad)
Hrms.check(!Hrms.exists(Hrms.rowXpath(nBad), 3), 'Tidak ada data tersimpan dari request dengan token tidak valid')
Hrms.searchPosition(nOk)
Hrms.check(Hrms.exists(Hrms.rowXpath(nOk), 10), 'Data dari request dengan token valid tersimpan')
Hrms.finish()
