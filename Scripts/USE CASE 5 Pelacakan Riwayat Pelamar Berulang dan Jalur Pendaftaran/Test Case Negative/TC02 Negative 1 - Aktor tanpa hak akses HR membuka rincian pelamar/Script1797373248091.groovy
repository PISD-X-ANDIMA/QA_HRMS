import hrms.Helper
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable

/* UC005-TC002 (Negative) - Tanpa login HR mengakses halaman pelamar
 * Variables: alamatKanban (String, "/kanban")
 */
WebUI.openBrowser('')
WebUI.maximizeWindow()
WebUI.deleteAllCookies()
WebUI.navigateToUrl(GlobalVariable.baseUrl)
WebUI.navigateToUrl(GlobalVariable.baseUrl + alamatKanban)
WebUI.delay(3)

String url = WebUI.getUrl().toLowerCase()
boolean dialihkanKeLogin = url.contains('login')
boolean pesanDitolak = Helper.isPresent(Helper.xp("(//*[contains(translate(normalize-space(text()),'ACDEINOUTZ','acdeinoutz'),'denied') or contains(translate(normalize-space(text()),'ACDEINOUTZ','acdeinoutz'),'unauthorized') or contains(normalize-space(text()),'403')])[1]"), 3)
Helper.verifyTrue(dialihkanKeLogin || pesanDitolak, "Akses tanpa login seharusnya ditolak/dialihkan. URL sekarang: ${url}")

// Data pelamar tidak boleh tampil
WebUI.verifyElementNotPresent(Helper.exact('KANBAN'), 3)
WebUI.closeBrowser()
