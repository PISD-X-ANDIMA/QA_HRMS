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

// TC-D1-004-07 | Tambah sertifikasi Optional (Positive)
Hrms.login()
String pos = Hrms.ensurePosition('Sertifikasi QA Katalon')
Hrms.openEditPosition(pos)
String name = 'Optional QA ' + Hrms.stamp()
Hrms.openAddCertification()
Hrms.fillCertification(name, 'ICAO', '12', false)
Hrms.saveCertification()
Hrms.check(Hrms.exists(Hrms.certItem(name), 10), 'Sertifikasi tersimpan di Certification Requirements')
String row = Hrms.exists(Hrms.certItem(name), 1) ? WebUI.getText(Hrms.x(Hrms.certItem(name))) : ''
KeywordUtil.logInfo('Baris sertifikasi: ' + row.replace('\n', ' | '))
Hrms.check(row.contains('Optional') && !row.contains('Mandatory'), 'Sertifikasi berlabel Optional')
Hrms.check(row.contains('ICAO') && row.contains('12 months'), 'Issuer ICAO dan Validity 12 months tampil')
Hrms.finish()
