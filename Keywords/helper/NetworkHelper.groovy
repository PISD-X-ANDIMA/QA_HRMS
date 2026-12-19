package helper

import org.openqa.selenium.remote.HttpCommandExecutor
import org.openqa.selenium.remote.RemoteWebDriver
import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.webui.driver.DriverFactory
import groovy.json.JsonOutput

class NetworkHelper {

    @Keyword
    def setOffline(boolean offline) {
        RemoteWebDriver driver = (RemoteWebDriver) DriverFactory.getWebDriver()
        String sessionId = driver.getSessionId().toString()
        String base = ((HttpCommandExecutor) driver.getCommandExecutor()).getAddressOfRemoteServer().toString()
        if (base.endsWith('/')) {
            base = base.substring(0, base.length() - 1)
        }

        sendCdp(base, sessionId, 'Network.enable', [:])
        sendCdp(base, sessionId, 'Network.emulateNetworkConditions', [
            offline            : offline,
            latency            : 0,
            downloadThroughput : -1,
            uploadThroughput   : -1
        ])
    }

    private void sendCdp(String base, String sessionId, String cmd, Map params) {
        String endpoint = "${base}/session/${sessionId}/goog/cdp/execute".toString()
        HttpURLConnection conn = (HttpURLConnection) new URL(endpoint).openConnection()
        conn.setRequestMethod('POST')
        conn.setRequestProperty('Content-Type', 'application/json; charset=utf-8')
        conn.setDoOutput(true)

        byte[] body = JsonOutput.toJson([cmd: cmd, params: params]).getBytes('UTF-8')
        conn.getOutputStream().withCloseable { it.write(body) }

        int code = conn.getResponseCode()
        if (code >= 400) {
            String err = conn.getErrorStream()?.getText('UTF-8')
            throw new RuntimeException("CDP command ${cmd} failed (HTTP ${code}): ${err}")
        }
        conn.getInputStream().close()
    }
}
