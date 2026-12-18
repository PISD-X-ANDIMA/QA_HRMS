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

// TC-D1-004-01 | Tambah sertifikasi valid (Positive)
Hrms.login()
String pos = Hrms.ensurePosition('Sertifikasi QA Katalon ' + Hrms.stamp())
Hrms.openEditPosition(pos)
Hrms.openAddCertification()
Hrms.fillCertification('Dangerous Goods Handling', 'IATA', '24', true)
Hrms.saveCertification()
Hrms.check(Hrms.exists(Hrms.certItem('Dangerous Goods Handling'), 5), 'Sertifikasi tampil di section Certification Requirements')
Hrms.savePosition()
Hrms.open('posisi')
Hrms.openDetailPosition(pos)
Hrms.expectAny(['Dangerous Goods Handling'], 'Sertifikasi tersimpan dan tampil di detail posisi')
Hrms.expectAny(['Mandatory', 'Wajib'], 'Status Wajib/Mandatory tampil')
Hrms.finish()
