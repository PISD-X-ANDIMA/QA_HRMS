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

// TC-D1-004-10 | Sertifikasi tetap tersimpan setelah Cancel pada form Edit Position (Positive)
// Sertifikasi langsung tersimpan saat tombol Save pada sub-form diklik.
Hrms.login()
String pos = Hrms.ensurePosition('Sertifikasi QA Katalon')
Hrms.openEditPosition(pos)
String name = 'Langsung Simpan QA ' + Hrms.stamp()
Hrms.openAddCertification()
Hrms.fillCertification(name, 'IATA', '24', false)
Hrms.saveCertification()
Hrms.check(Hrms.exists(Hrms.certItem(name), 10), 'Sertifikasi tampil setelah Save sub-form')
Hrms.click("(" + Hrms.DIALOG + "//button[normalize-space(.)='Cancel'])[last()]")
Hrms.pause(1)
Hrms.open('posisi')
Hrms.openEditPosition(pos)
Hrms.check(Hrms.exists(Hrms.certItem(name), 10), 'Sertifikasi tetap ada setelah form Edit Position dibatalkan lalu dibuka lagi')
Hrms.finish()
