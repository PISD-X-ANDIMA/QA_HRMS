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

// TC-D1-NF-09 | Audit log CRUD dan retensi (Positive)
Hrms.login()
String name = 'Audit QA ' + Hrms.stamp()
Hrms.open('posisi')
Hrms.openAddPosition()
Hrms.fillPosition(name, 'Finance, Accounting & Tax', 'Supervisor', 'Audit nilai awal')
Hrms.savePosition()
Hrms.open('posisi')
Hrms.openEditPosition(name)
Hrms.type(Hrms.POS_DESC, 'Audit nilai baru')
Hrms.savePosition()

Hrms.open('log-aktivitas')
Hrms.expectAny([name], 'Audit log mencatat posisi ' + name, 15)
String log = Hrms.bodyText()
int hits = log.split(java.util.regex.Pattern.quote(name), -1).length - 1
Hrms.check(hits >= 2, 'Audit log punya entri untuk tambah DAN ubah (' + hits + ' entri memuat nama posisi)')
Hrms.check(Hrms.pageHasAny([GlobalVariable.USERNAME.toString(), 'valent'], 3), 'Audit log mencatat pengguna pelaku')
// Nilai before/after ada di detail entri log (tombol View / Lihat pada baris entri perubahan)
String det = "(//table//tbody//tr[contains(normalize-space(.)," + "'" + name + "'" + ")]//*[self::button or self::a])[1]"
boolean opened = false
if (Hrms.exists(det, 3)) { Hrms.click(det); Hrms.pause(2); opened = true }
Hrms.check(opened && Hrms.pageHasAny(['Audit nilai awal'], 3) && Hrms.pageHasAny(['Audit nilai baru'], 3),
    'Detail audit log menampilkan nilai before (Audit nilai awal) dan after (Audit nilai baru)' + (opened ? '' : ' - tombol detail entri tidak ditemukan'))
Hrms.check((log =~ /\d{1,2}[:.]\d{2}/).find(), 'Audit log mencatat waktu (timestamp)')

Hrms.manual('Hapus/pulihkan posisi tidak tersedia di UI, dan retensi 12/24 bulan tidak bisa diamati langsung',
    ['Setelah fitur soft delete/restore tersedia: hapus lalu pulihkan posisi uji dan periksa entri log',
     'Periksa konfigurasi retensi audit log (>=12 bulan) dan riwayat gap analysis (>=24 bulan) di database/kebijakan',
     'Lampirkan bukti konfigurasi retensi'])
Hrms.finish()
