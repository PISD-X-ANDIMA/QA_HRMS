import hrms.Helper
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable

/* UC005-TC001 (Positive) - Informasi umum dan riwayat penolakan "2nd Applicant"
 * Prasyarat: filter "Rejected: Visible" aktif, ada kartu berlabel 2nd Applicant di kolom REJECTED
 * Variables: usernameRecruiter, passwordRecruiter
 */
Helper.login(usernameRecruiter, passwordRecruiter)
Helper.openCandidatePipeline()

// Kartu dipilih berdasarkan LABEL, bukan nama
String xKartu = Helper.cardXp('REJECTED', '2nd Applicant')
WebUI.scrollToElement(Helper.xp(xKartu), 3)
String nama = Helper.openCard('REJECTED', '2nd Applicant')

Helper.verifyText(nama)
Helper.verifyText('2nd Applicant')
for (String t : ['General Information', 'Rejected History']) Helper.verifyText(t)

Helper.clickText('General Information')
for (String t : ['Full Name', 'Email Address', 'Phone Number', 'Applied Position', 'Registration Method',
	'Recruitment Stage', 'Social Media Accounts', 'Portfolio / Work Profile', 'Specialized Skills',
	'Application Date', 'Download CV Document']) Helper.verifyText(t)

Helper.clickText('Rejected History')
for (String t : ['REJECTED HISTORY', 'REJECTED', 'Last Rejection Reason']) Helper.verifyText(t)

// Riwayat hanya bisa dibaca: tidak boleh ada tombol ubah/hapus
WebUI.verifyElementNotPresent(Helper.xp("//button[contains(normalize-space(.),'Edit') or contains(normalize-space(.),'Delete')]"), 3)
WebUI.closeBrowser()
