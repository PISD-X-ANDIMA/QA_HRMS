import hrms.Helper
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable

/* UC005-TC003 (Positive) - Pelamar pertama kali mendaftar (1st Applicant)
 * JALANKAN SEBELUM UC004-TC008 (Reject)
 * Variables: usernameRecruiter, passwordRecruiter
 */
Helper.login(usernameRecruiter, passwordRecruiter)
Helper.openCandidatePipeline()

// Kartu pertama di CANDIDATE yang TIDAK berlabel urutan pendaftaran
String nama = Helper.openCard('CANDIDATE', null, true)

Helper.verifyText(nama)
Helper.verifyText('1st Applicant')

Helper.clickText('General Information')
Helper.verifyText('Full Name')
Helper.verifyText('Email Address')

Helper.clickText('Rejected History')
Helper.verifyText('CANDIDATE')            // badge CANDIDATE, belum ada penolakan sebelumnya
WebUI.takeScreenshot()
WebUI.closeBrowser()
