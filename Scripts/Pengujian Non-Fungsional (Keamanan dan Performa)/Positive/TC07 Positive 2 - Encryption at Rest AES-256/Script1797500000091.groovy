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

// TC-D1-NF-07 | Encryption at rest AES-256 (Positive)
// Uji ini adalah inspeksi konfigurasi platform database, tidak dapat dilakukan lewat UI/API aplikasi.
KeywordUtil.logInfo('Tabel yang diverifikasi: d1_job_positions, d1_position_competency_map, d1_kpi_definitions, d1_position_certifications, d1_gap_analysis_history')
Hrms.manual('Encryption at rest AES-256 diverifikasi dari konfigurasi/dokumen platform database (aplikasi memakai Supabase/PostgreSQL; spesifikasi menyebut Neon)',
    ['Buka dashboard proyek database (Supabase/Neon) dengan akun admin',
     'Periksa pengaturan/dokumen keamanan bahwa data at rest dienkripsi AES-256 (disk/storage encryption platform)',
     'Pastikan kelima tabel D1 berada pada database/proyek tersebut',
     'Ambil screenshot bukti TANPA menampilkan key atau secret, lampirkan pada laporan'])
