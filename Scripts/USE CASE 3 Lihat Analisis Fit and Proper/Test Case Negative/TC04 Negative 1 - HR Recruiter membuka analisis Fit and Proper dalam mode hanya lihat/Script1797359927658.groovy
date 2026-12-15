import hrms.Helper
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable

/* UC003-TC004 (Negative) - HR Recruiter: tombol Pass & Reject terkunci
 * Variables: usernameRecruiter, passwordRecruiter
 */
Helper.login(usernameRecruiter, passwordRecruiter)
Helper.openCandidatePipeline()

String nama = Helper.openCard('SCREENING')           // kartu pertama di kolom SCREENING
Helper.verifyText(nama)
Helper.clickText('Fit & Proper Calculation')
Helper.verifyText('Recruitment Decision')

// Tombol harus terkunci
Helper.verifyTrue(Helper.isDisabled(Helper.button('Pass Fit & Proper')), 'Tombol Pass Fit & Proper seharusnya terkunci')
Helper.verifyTrue(Helper.isDisabled(Helper.button('Reject')), 'Tombol Reject seharusnya terkunci')

// Coba klik, status pelamar tidak boleh berubah
try { WebUI.click(Helper.button('Pass Fit & Proper')) } catch (Exception e) { KeywordUtil.logInfo('Klik ditolak (sesuai harapan)') }
Helper.verifyText('Recruitment Decision')
WebUI.closeBrowser()
