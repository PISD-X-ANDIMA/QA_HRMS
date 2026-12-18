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

// TC-D1-NF-04 | Proteksi XSS pada field teks bebas dan search (Negative)
// Catatan: form sertifikasi di aplikasi tidak punya field "Catatan Tambahan", jadi diuji pada Position Description dan nama sertifikasi.
Hrms.login()
String name = Hrms.ensurePosition('XSS QA Katalon')
String payload = "<script>alert('XSS-D1')</script><img src=x onerror=alert('XSS-D1')>"

// Simpan payload pada deskripsi posisi
Hrms.open('posisi')
Nf.trapAlerts()
Hrms.openEditPosition(name)
Hrms.type(Hrms.POS_DESC, payload)
Hrms.savePosition()
Hrms.pause(2)
Nf.checkNoXss('form Edit Position setelah simpan')
KeywordUtil.logInfo('Respons simpan: ' + (Hrms.pageHasAny(['success', 'berhasil', 'updated'], 3) ? 'tersimpan' : 'kemungkinan ditolak/validasi'))

// Halaman list
Hrms.open('posisi')
Nf.trapAlerts()
Hrms.searchPosition(name)
Hrms.pause(2)
Nf.checkNoXss('halaman list posisi')

// Halaman detail
Hrms.openDetailPosition(name)
Hrms.pause(2)
Nf.checkNoXss('dialog View Details')
KeywordUtil.logInfo('Payload tampil sebagai teks di detail: ' + Hrms.pageHasAny(['XSS-D1'], 2))
WebUI.sendKeys(Hrms.x('//body'), Keys.chord(Keys.ESCAPE))

// Search bar
Hrms.open('posisi')
Nf.trapAlerts()
Hrms.searchPosition(payload)
Hrms.pause(2)
Nf.checkNoXss('search bar posisi')

// Nama sertifikasi
Hrms.searchPosition('')
Hrms.openEditPosition(name)
Nf.trapAlerts()
Hrms.openAddCertification()
Hrms.fillCertification("<img src=x onerror=alert('XSS-D1')>", 'QA', '12', false)
Hrms.saveCertification()
Hrms.pause(2)
Nf.checkNoXss('daftar Certification Requirements')
Hrms.finish()
