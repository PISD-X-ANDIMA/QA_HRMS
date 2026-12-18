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

int countCert(String n) {
    Object c = WebUI.executeJavaScript("var n = arguments[0]; var d = document.querySelector('[role=dialog]') || document.body; return Array.from(d.querySelectorAll('*')).filter(function (e) { return e.childElementCount === 0 && (e.textContent || '').trim() === n; }).length;", Arrays.asList(n))
    return (c ?: 0) as int
}

// TC-D1-004-08 | Tambah sertifikasi dengan nama yang sudah ada (Negative)
Hrms.login()
String pos = Hrms.ensurePosition('Sertifikasi QA Katalon')
Hrms.openEditPosition(pos)
String name = 'Brevet A'
if (!Hrms.exists(Hrms.certItem(name), 3)) {
    // prasyarat: sertifikasi Brevet A sudah ada pada posisi
    Hrms.openAddCertification()
    Hrms.fillCertification(name, 'IATA', '24', false)
    Hrms.saveCertification()
}
int before = countCert(name)
Hrms.openAddCertification()
Hrms.fillCertification(name, 'IATA', '24', false)
Hrms.saveCertification()
Hrms.expectAny(['already exists', 'sudah ada'], 'Pesan "A certification with this name already exists for this position" tampil')
int after = countCert(name)
Hrms.check(after == before, 'Tidak ada sertifikasi duplikat tersimpan (' + before + ' -> ' + after + ')')
Hrms.finish()
