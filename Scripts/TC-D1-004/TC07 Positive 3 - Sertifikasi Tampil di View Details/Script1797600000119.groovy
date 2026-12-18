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

// TC-D1-004-09 | Sertifikasi tampil di View Details (Positive)
Hrms.login()
String pos = Hrms.ensurePosition('Sertifikasi QA Katalon')
Hrms.openEditPosition(pos)
String name = 'Detail QA ' + Hrms.stamp()
Hrms.openAddCertification()
Hrms.fillCertification(name, 'IATA', '24', true)
Hrms.saveCertification()
Hrms.check(Hrms.exists(Hrms.certItem(name), 10), 'Sertifikasi tersimpan di form Edit Position')
Hrms.savePosition()
Hrms.waitToast()
Hrms.open('posisi')
Hrms.openDetailPosition(pos)
Hrms.expectAny([name], 'Sertifikasi tampil di dialog View Details')
Hrms.expectAny(['Mandatory'], 'Label Mandatory tampil di View Details')
Hrms.finish()
