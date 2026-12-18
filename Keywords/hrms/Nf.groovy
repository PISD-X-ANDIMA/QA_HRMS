package hrms

import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable
import javax.net.ssl.SNIHostName
import javax.net.ssl.SNIServerName
import javax.net.ssl.SSLContext
import javax.net.ssl.SSLParameters
import javax.net.ssl.SSLSocket

/** Helper untuk test case non-fungsional TC-D1-NF (keamanan & performa). */
class Nf {

	static String host() {
		return new URL(GlobalVariable.BASE_URL.toString()).getHost()
	}

	static int st(Map r) {
		return ((r?.status ?: -1) as int)
	}

	// ---------- Akun Employee (opsional, diisi di Profile) ----------

	static boolean hasEmployee() {
		String u = GlobalVariable.EMPLOYEE_USERNAME?.toString()
		return !(u == null || u.trim().isEmpty())
	}

	static void loginEmployee() {
		Hrms.finish()
		Hrms.login(GlobalVariable.EMPLOYEE_USERNAME.toString(), GlobalVariable.EMPLOYEE_PASSWORD_ENC.toString())
	}

	static void employeeMissing(String what) {
		Hrms.manual('Akun Employee belum diisi di Profile (EMPLOYEE_USERNAME / EMPLOYEE_PASSWORD_ENC), bagian peran Employee tidak dijalankan: ' + what,
			['Isi EMPLOYEE_USERNAME dan EMPLOYEE_PASSWORD_ENC (Help > Encrypt Text) di Profiles > default',
			 'Jalankan ulang test case ini'])
	}

	// ---------- TLS & header ----------

	/** Handshake TLS dengan satu versi protokol. Mengembalikan versi yang disepakati, atau null bila ditolak. */
	static String tls(String proto) {
		String h = host()
		try {
			SSLContext ctx = SSLContext.getInstance('TLS')
			ctx.init(null, null, null)
			SSLSocket s = (SSLSocket) ctx.getSocketFactory().createSocket(h, 443)
			s.setSoTimeout(15000)
			SSLParameters p = s.getSSLParameters()
			p.setProtocols([proto] as String[])
			List<SNIServerName> sni = [new SNIHostName(h)]
			p.setServerNames(sni)
			s.setSSLParameters(p)
			s.startHandshake()
			String got = s.getSession().getProtocol()
			s.close()
			KeywordUtil.logInfo("Handshake ${proto} ke ${h}: BERHASIL (${got})")
			return got
		} catch (Exception e) {
			KeywordUtil.logInfo("Handshake ${proto} ke ${h}: DITOLAK (${e.class.simpleName}: ${e.message})")
			return null
		}
	}

	/** Header respons halaman (tanpa login) melalui koneksi HTTPS langsung. Kunci huruf kecil. */
	static Map<String, String> pageHeaders(String path) {
		HttpURLConnection c = (HttpURLConnection) new URL(GlobalVariable.BASE_URL.toString() + path).openConnection()
		c.setConnectTimeout(15000)
		c.setReadTimeout(15000)
		c.setInstanceFollowRedirects(true)
		int code = c.getResponseCode()
		Map<String, String> m = [:]
		c.getHeaderFields().each { k, v -> if (k != null) m[k.toLowerCase()] = v.join(', ') }
		c.disconnect()
		KeywordUtil.logInfo("Header ${path} (${code}): ${m}")
		return m
	}

	/** Seperti Api.call, tetapi juga mengembalikan seluruh header respons (map huruf kecil). */
	static Map call(String method, String path, Object body = null, String tokenOverride = null) {
		String js = Api.JS.replace('size: parseInt', 'headers: x.getAllResponseHeaders(), size: parseInt')
		String json = body == null ? null : (body instanceof String ? body : groovy.json.JsonOutput.toJson(body))
		Map r = WebUI.executeJavaScript(js, Arrays.asList(method, path, json, tokenOverride)) as Map
		r = r ? new LinkedHashMap(r) : [status: -1, body: '']
		Map<String, String> h = [:]
		(r.headers ?: '').toString().split('\r?\n').each { line ->
			int i = line.indexOf(':')
			if (i > 0) h[line.substring(0, i).trim().toLowerCase()] = line.substring(i + 1).trim()
		}
		r.headers = h
		return r
	}

	// ---------- Pemantauan jaringan (Resource Timing) ----------

	/** Mulai merekam request jaringan dan waktu ketikan. */
	static void netStart() {
		WebUI.executeJavaScript('''
try { performance.setResourceTimingBufferSize(10000); } catch (e) {}
performance.clearResourceTimings();
window.__qaKeys = [];
if (!window.__qaKeyHook) {
  window.__qaKeyHook = true;
  document.addEventListener('keydown', function () { (window.__qaKeys = window.__qaKeys || []).push(performance.now()); }, true);
}
window.__qaT0 = performance.now();
return true;''', null)
	}

	/** Request fetch/XHR sejak netStart(); setiap item: [t: waktu mulai ms, url, dur]. */
	static List<Map> net(List<String> urlContains = []) {
		List<Map> all = (WebUI.executeJavaScript('''
return performance.getEntriesByType('resource')
  .filter(function (e) { return e.initiatorType === 'fetch' || e.initiatorType === 'xmlhttprequest'; })
  .map(function (e) { return {t: e.startTime, url: e.name, dur: e.duration}; });''', null) ?: []) as List<Map>
		if (urlContains) {
			all = all.findAll { m -> urlContains.any { m.url.toString().toLowerCase().contains(it.toLowerCase()) } }
		}
		return all
	}

	static List<Number> keys() {
		return (WebUI.executeJavaScript('return window.__qaKeys || [];', null) ?: []) as List<Number>
	}

	// ---------- Pengukuran waktu umpan balik UI ----------

	static final String MEASURE_JS = '''
var inXp = arguments[0], val = arguments[1], clickXp = arguments[2], re = new RegExp(arguments[3], 'i'), scopeSel = arguments[4];
function q(x) { return x ? document.evaluate(x, document, null, 9, null).singleNodeValue : null; }
var scope = document.querySelector(scopeSel) || document.body;
window.__qaDt = -1;
function hit() { return re.test((scope.innerText || '').replace(/\\s+/g, ' ')); }
var t0 = performance.now();
var obs = new MutationObserver(function () { if (window.__qaDt < 0 && hit()) { window.__qaDt = performance.now() - t0; obs.disconnect(); } });
obs.observe(scope, {subtree: true, childList: true, characterData: true, attributes: true});
var el = q(inXp);
if (el) {
  var proto = el.tagName === 'TEXTAREA' ? HTMLTextAreaElement.prototype : HTMLInputElement.prototype;
  Object.getOwnPropertyDescriptor(proto, 'value').set.call(el, String(val));
  el.dispatchEvent(new Event('input', {bubbles: true}));
  el.dispatchEvent(new Event('change', {bubbles: true}));
}
var b = q(clickXp);
if (b) b.click();
if (window.__qaDt < 0 && hit()) { window.__qaDt = performance.now() - t0; obs.disconnect(); }
setTimeout(function () { obs.disconnect(); }, 5000);
return true;'''

	/**
	 * Isi input (opsional) lalu klik tombol (opsional) dan ukur waktu (ms) sampai teks yang cocok dengan regex muncul.
	 * Mengembalikan -1 bila umpan balik tidak muncul dalam waitSec detik.
	 */
	static double measure(String inputXpath, String value, String clickXpath, String regex, String scopeSelector = "[role='dialog']", int waitSec = 3) {
		WebUI.executeJavaScript(MEASURE_JS, Arrays.asList(inputXpath, value, clickXpath, regex, scopeSelector))
		long end = System.currentTimeMillis() + waitSec * 1000L
		double dt = -1
		while (System.currentTimeMillis() < end) {
			Object v = WebUI.executeJavaScript('return window.__qaDt;', null)
			dt = v == null ? -1d : (v as Number).doubleValue()
			if (dt >= 0) break
			WebUI.delay(1)
		}
		return dt
	}

	static String stats(List<Double> xs) {
		List<Double> v = xs.findAll { it >= 0 }.sort()
		if (!v) return 'tidak ada data'
		double p50 = v[(int) (v.size() / 2)]
		double p95 = v[Math.min(v.size() - 1, (int) Math.ceil(v.size() * 0.95) - 1)]
		return String.format('n=%d, min=%.1f ms, p50=%.1f ms, p95=%.1f ms, max=%.1f ms', v.size(), v[0], p50, p95, v[-1])
	}

	// ---------- XSS ----------

	static void trapAlerts() {
		WebUI.executeJavaScript('''
window.__xss = 0;
window.alert = function () { window.__xss++; };
window.confirm = function () { window.__xss++; return false; };
window.prompt = function () { window.__xss++; return null; };
return true;''', null)
	}

	static void checkNoXss(String where) {
		boolean alert = WebUI.verifyAlertPresent(1, FailureHandling.OPTIONAL)
		if (alert) WebUI.dismissAlert(FailureHandling.OPTIONAL)
		Map r = WebUI.executeJavaScript('''
return {
  xss: window.__xss || 0,
  img: document.querySelectorAll('img[src="x"][onerror]').length,
  script: Array.from(document.scripts).filter(function (s) { return (s.textContent || '').trim() === "alert('XSS-D1')"; }).length
};''', null) as Map
		Hrms.check(!alert && (r.xss as int) == 0 && (r.img as int) == 0 && (r.script as int) == 0,
			"Tidak ada payload XSS yang dieksekusi di ${where} (alert native=${alert}, alert tertangkap=${r.xss}, <img onerror>=${r.img}, <script> payload=${r.script})")
	}

	// ---------- Tabel ----------

	/** Jumlah baris data (baris yang punya tombol aksi), tidak menghitung baris empty state. */
	static int dataRows() {
		Object n = WebUI.executeJavaScript("return Array.from(document.querySelectorAll('table tbody tr')).filter(function(t){return t.querySelector('button');}).length;", null)
		return (n ?: 0) as int
	}
}
