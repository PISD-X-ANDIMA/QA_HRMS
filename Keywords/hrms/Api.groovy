package hrms

import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import groovy.json.JsonOutput
import groovy.json.JsonSlurper
import internal.GlobalVariable
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.time.Duration

/**
 * Pemanggil API /api/d1/* dari dalam browser yang sudah login.
 * Token sesi diambil otomatis dari localStorage (Supabase "...auth-token") dan cookie ikut terkirim,
 * jadi tidak perlu menyalin JWT secara manual.
 */
class Api {

	static final String JS = '''
var method = arguments[0], path = arguments[1], body = arguments[2], tokenOverride = arguments[3];
var token = null;
try {
  for (var i = 0; i < localStorage.length; i++) {
    var k = localStorage.key(i);
    if (k && k.indexOf('auth-token') >= 0) {
      var v = JSON.parse(localStorage.getItem(k));
      token = (v && (v.access_token || (v.currentSession && v.currentSession.access_token))) || null;
    }
  }
} catch (e) {}
if (tokenOverride !== null && tokenOverride !== undefined) token = tokenOverride;
var t0 = Date.now();
try {
  var x = new XMLHttpRequest();
  x.open(method, path, false);
  x.withCredentials = true;
  x.setRequestHeader('Accept', 'application/json');
  if (token) x.setRequestHeader('Authorization', 'Bearer ' + token);
  if (body !== null && body !== undefined) x.setRequestHeader('Content-Type', 'application/json');
  x.send(body === null || body === undefined ? null : body);
  var ct = x.getResponseHeader('content-type') || '';
  var isText = ct.indexOf('json') >= 0 || ct.indexOf('text') >= 0 || ct === '';
  return {status: x.status, contentType: ct,
    disposition: x.getResponseHeader('content-disposition') || '',
    cache: x.getResponseHeader('x-cache') || x.getResponseHeader('x-vercel-cache') || '',
    ms: Date.now() - t0, body: isText ? x.responseText : '',
    size: parseInt(x.getResponseHeader('content-length') || '0', 10)};
} catch (e) {
  return {status: -1, error: String(e), body: ''};
}
'''

	/** Kirim request; tokenOverride: null = pakai sesi login, '' = tanpa token, lainnya = token tertentu. */
	static Map call(String method, String path, Object body = null, String tokenOverride = null) {
		String json = body == null ? null : (body instanceof String ? body : JsonOutput.toJson(body))
		Map r = WebUI.executeJavaScript(JS, Arrays.asList(method, path, json, tokenOverride)) as Map
		r = r ?: [status: -1, body: '']
		String preview = (r.body ?: '').toString()
		KeywordUtil.logInfo("${method} ${path} -> ${r.status} (${r.ms} ms) ${preview.take(300)}")
		return r
	}

	static Object json(Map r) {
		try {
			return new JsonSlurper().parseText((r.body ?: 'null').toString())
		} catch (Exception e) {
			return null
		}
	}

	static void expectStatus(Map r, List<Integer> expected, String what) {
		int s = (r.status ?: -1) as int
		if (expected.contains(s)) {
			KeywordUtil.markPassed("OK: ${what} (status ${s})")
		} else {
			KeywordUtil.markFailed("GAGAL: ${what}. Status ${s}, diharapkan ${expected}. Body: ${(r.body ?: '').toString().take(300)}")
		}
	}

	/** Ambil daftar data dari berbagai bentuk respons ({data:[...]}, {data:{positions:[...]}}, [...]). */
	static List items(Object j) {
		if (j instanceof List) return (List) j
		Object d = (j instanceof Map) ? ((Map) j).get('data') : null
		if (d instanceof List) return (List) d
		if (d instanceof Map) {
			Object l = ((Map) d).values().find { it instanceof List }
			if (l != null) return (List) l
		}
		if (j instanceof Map) {
			Object l = ((Map) j).values().find { it instanceof List }
			if (l != null) return (List) l
		}
		return []
	}

	/** Ambil id departemen berdasarkan nama dari GET /api/d1/departments. */
	static String departmentId(String name) {
		List list = items(json(call('GET', '/api/d1/departments')))
		Map d = list.find { (it.name ?: it.department_name)?.toString()?.equalsIgnoreCase(name) } as Map
		return d?.id?.toString()
	}

	/**
	 * Body POST posisi yang meniru kolom data posisi dari GET /api/d1/positions
	 * (nama kolom mengikuti API aplikasi, bukan tebakan).
	 */
	static Map positionBody(String name, String deptName, String desc) {
		List list = items(json(call('GET', '/api/d1/positions?page=1&limit=100')))
		Map tmpl = (list.find { it instanceof Map && ((Map) it).values().any { v -> v instanceof String && ((String) v).equalsIgnoreCase(deptName) } } ?: list.find { it instanceof Map }) as Map
		Map body = [:]
		if (tmpl) {
			KeywordUtil.logInfo('Kolom data posisi dari API: ' + tmpl.keySet())
			tmpl.each { k, v ->
				String key = k.toString()
				String lk = key.toLowerCase()
				if (v instanceof Map || v instanceof List) return
				if (lk in ['id', 'job_code', 'code', 'position_code', 'created_at', 'updated_at', 'deleted_at', 'created_by', 'updated_by']) return
				boolean nameField = ['name', 'nama', 'title'].any { lk.contains(it) } && !['depart', 'supervisor', 'level', 'parent', 'report', 'by'].any { lk.contains(it) }
				if (nameField) body[key] = name
				else if (lk.contains('desc') || lk.contains('deskripsi')) body[key] = desc
				else if (lk == 'status' || lk.startsWith('status_')) body[key] = 'Active'
				else if (v != null) body[key] = v
			}
		}
		String deptId = body.department_id ?: departmentId(deptName)
		body.putIfAbsent('name', name)
		body.putIfAbsent('position_name', name)
		if (deptId) body.putIfAbsent('department_id', deptId)
		body.putIfAbsent('department', deptName)
		body.putIfAbsent('description', desc)
		body.putIfAbsent('status', 'Active')
		body.putIfAbsent('job_level', 'Officer')
		KeywordUtil.logInfo('Body POST posisi: ' + body)
		return body
	}

	/**
	 * Request langsung dari Katalon (JVM), TANPA cookie sesi browser.
	 * Dipakai untuk uji "tanpa token / token tidak valid / token kedaluwarsa",
	 * karena request dari browser selalu ikut membawa cookie login.
	 * bearer: null = tanpa header Authorization.
	 */
	static Map raw(String method, String path, Object body = null, String bearer = null) {
		String jsonBody = body == null ? null : (body instanceof String ? (String) body : JsonOutput.toJson(body))
		long t0 = System.currentTimeMillis()
		try {
			HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(15)).build()
			HttpRequest.Builder b = HttpRequest.newBuilder(URI.create(GlobalVariable.BASE_URL.toString() + path))
				.timeout(Duration.ofSeconds(30)).header('Accept', 'application/json')
			if (bearer) b.header('Authorization', 'Bearer ' + bearer)
			if (jsonBody != null) b.header('Content-Type', 'application/json')
			b.method(method, jsonBody == null ? HttpRequest.BodyPublishers.noBody() : HttpRequest.BodyPublishers.ofString(jsonBody))
			HttpResponse<String> resp = client.send(b.build(), HttpResponse.BodyHandlers.ofString())
			Map r = [status: resp.statusCode(), body: resp.body() ?: '', ms: System.currentTimeMillis() - t0,
				contentType: resp.headers().firstValue('content-type').orElse('')]
			KeywordUtil.logInfo("[tanpa sesi browser] ${method} ${path} (token: ${bearer ? 'ada' : 'tidak ada'}) -> ${r.status} ${r.body.toString().take(200)}")
			return r
		} catch (Exception e) {
			KeywordUtil.logInfo("[tanpa sesi browser] ${method} ${path} gagal: ${e}")
			return [status: -1, body: e.toString(), ms: System.currentTimeMillis() - t0, contentType: '']
		}
	}
}
