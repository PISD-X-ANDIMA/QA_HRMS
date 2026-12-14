import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

String baseUrl = 'https://andima-hrms-d3-week-4-w234.vercel.app/'

String targetName = 'Dava Caturangga'
String upper = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
String lower = 'abcdefghijklmnopqrstuvwxyz'

def makeObject = { String id, String xpath ->
	TestObject obj = new TestObject(id)
	obj.addProperty('xpath', ConditionType.EQUALS, xpath)
	return obj
}

TestObject emailInput = makeObject(
	'emailLogin',
	"//input[@type='email' or @name='email' or contains(@placeholder,'@')]"
)

TestObject passwordInput = makeObject(
	'passwordLogin',
	"//input[@type='password']"
)

TestObject loginButton = findTestObject(
	'EMP_D3/Page_Login  ANDIMA HRMS/button_LOGIN'
)

TestObject menuRiwayat = makeObject(
	'menuRiwayatPresensi',
	"//a[" +
	"contains(translate(normalize-space(.),'${upper}','${lower}'),'attendance history')" +
	" or (contains(translate(normalize-space(.),'${upper}','${lower}'),'riwayat')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'presensi'))]"
)

TestObject judulRiwayat = makeObject(
	'judulRiwayatPresensi',
	"//h1[" +
	"(contains(translate(normalize-space(.),'${upper}','${lower}'),'attendance')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'correction'))" +
	" or (contains(translate(normalize-space(.),'${upper}','${lower}'),'riwayat')" +
	" and contains(translate(normalize-space(.),'${upper}','${lower}'),'presensi'))]"
)

def temukanRiwayatDava = {

	return WebUI.executeJavaScript('''
        const namaPattern = /\\bdava\\s+catur{1,2}angga\\b/i;

        const statusPattern =
            /^(?:under|below|less than|does not meet|not meet|did not meet)\\s+(?:the\\s+)?7\\s*(?:hours?|hrs?)\\.?$|^(?:kurang dari|di bawah|belum memenuhi|tidak memenuhi)\\s+7\\s+jam\\.?$/i;

        const durasiPattern =
            /^(\\d{1,2}(?:[.,]\\d+)?)\\s*(hours?|hrs?|jam)$/i;

        const normal = value =>
            (value || '')
                .replace(/\\s+/g, ' ')
                .trim();

        const visible = element => {
            if (!element.getClientRects().length) {
                return false;
            }

            const style = getComputedStyle(element);

            return style.display !== 'none' &&
                style.visibility !== 'hidden';
        };

        const getXPath = element => {
            const parts = [];

            for (
                let node = element;
                node && node.nodeType === 1;
                node = node.parentElement
            ) {
                let index = 1;
                let sibling = node.previousElementSibling;

                while (sibling) {
                    if (sibling.localName === node.localName) {
                        index++;
                    }

                    sibling = sibling.previousElementSibling;
                }

                parts.unshift(
                    node.localName + '[' + index + ']'
                );
            }

            return '/' + parts.join('/');
        };

        const namaElements = Array.from(
            document.querySelectorAll(
                'h2,h3,h4,p,span,strong,td,div'
            )
        )
        .filter(visible)
        .filter(element => {
            const text = normal(element.innerText);

            return namaPattern.test(text) &&
                text.length <= 100;
        })
        .sort((a, b) =>
            normal(a.innerText).length -
            normal(b.innerText).length
        );

        for (const namaElement of namaElements) {

            let parent = namaElement;

            while (parent && parent !== document.body) {

                const teksKartu = normal(parent.innerText);

                if (teksKartu.length > 1800) {
                    break;
                }

                const nodes = Array.from(
                    parent.querySelectorAll(
                        'span,p,div,small,strong,td'
                    )
                ).filter(visible);

                const statusCandidates = nodes
                    .filter(element =>
                        statusPattern.test(
                            normal(element.innerText)
                        )
                    )
                    .sort((a, b) =>
                        normal(a.innerText).length -
                        normal(b.innerText).length
                    );

                const durationCandidates = nodes
                    .map(element => {
                        const text = normal(element.innerText);
                        const match = text.match(durasiPattern);

                        if (!match) {
                            return null;
                        }

                        return {
                            element: element,
                            text: text,
                            value: parseFloat(
                                match[1].replace(',', '.')
                            )
                        };
                    })
                    .filter(Boolean)
                    .filter(item =>
                        item.value >= 0 &&
                        item.value < 7
                    );

                if (
                    statusCandidates.length > 0 &&
                    durationCandidates.length > 0
                ) {
                    const statusElement =
                        statusCandidates[0];

                    const durationElement =
                        durationCandidates[0];

                    return {
                        found: true,
                        employeeName: normal(
                            namaElement.innerText
                        ),
                        status: normal(
                            statusElement.innerText
                        ),
                        duration: durationElement.value,
                        durationText: durationElement.text,
                        badgeXPath: getXPath(statusElement),
                        badgeClass:
                            statusElement.className || '',
                        cardText: teksKartu
                    };
                }

                parent = parent.parentElement;
            }
        }

        return null;
    ''', [])
}

def tungguDava = { int jumlahPercobaan ->

	Map hasil = null

	for (int i = 0; i < jumlahPercobaan; i++) {

		def data = temukanRiwayatDava()

		if (data instanceof Map && data.found == true) {
			hasil = (Map) data
			break
		}

		WebUI.delay(1)
	}

	return hasil
}

WebUI.openBrowser('')
WebUI.maximizeWindow()
WebUI.navigateToUrl(baseUrl)

WebUI.waitForElementVisible(emailInput, 20)
WebUI.setText(emailInput, email.toString())

WebUI.waitForElementVisible(passwordInput, 20)
WebUI.setMaskedText(passwordInput, password.toString())

WebUI.waitForElementClickable(loginButton, 20)
WebUI.click(loginButton)

boolean menuDitemukan = WebUI.waitForElementVisible(
	menuRiwayat,
	12,
	FailureHandling.OPTIONAL
)

if (!menuDitemukan) {

	TestObject hrms = makeObject(
		'expandHRMS',
		"//button[normalize-space(.)='HRMS']"
	)

	if (WebUI.waitForElementClickable(
		hrms,
		3,
		FailureHandling.OPTIONAL
	)) {
		WebUI.click(hrms)
	}

	TestObject d3 = makeObject(
		'expandD3',
		"//button[normalize-space(.)='D3']"
	)

	if (WebUI.waitForElementClickable(
		d3,
		3,
		FailureHandling.OPTIONAL
	)) {
		WebUI.click(d3)
	}
}

WebUI.waitForElementClickable(menuRiwayat, 20)
WebUI.click(menuRiwayat)

WebUI.waitForElementVisible(judulRiwayat, 25)

String judulAktual = WebUI.getText(
	judulRiwayat
).trim()

WebUI.verifyMatch(
	judulAktual,
	'(?is).*(attendance.*correction|riwayat.*presensi).*',
	true
)

Map dataDava = tungguDava(5)

if (dataDava == null) {

	TestObject pencarian = makeObject(
		'pencarianRiwayat',
		"//input[" +
		"contains(translate(@placeholder,'${upper}','${lower}'),'search')" +
		" or contains(translate(@placeholder,'${upper}','${lower}'),'cari')]"
	)

	boolean adaPencarian = WebUI.waitForElementVisible(
		pencarian,
		3,
		FailureHandling.OPTIONAL
	)

	if (adaPencarian) {

		WebUI.setText(pencarian, 'Dava')

		dataDava = tungguDava(10)

		if (dataDava == null) {

			WebUI.clearText(pencarian)

			WebUI.delay(1)
		}
	}
}

if (dataDava == null) {

	for (int halaman = 0; halaman < 12; halaman++) {

		dataDava = tungguDava(2)

		if (dataDava != null) {
			break
		}

		Boolean pindahHalaman = (Boolean) WebUI.executeJavaScript('''
            const buttons = Array.from(
                document.querySelectorAll('button')
            );

            const visible = button =>
                button.getClientRects().length > 0 &&
                !button.disabled &&
                button.getAttribute('aria-disabled') !== 'true';

            const next = buttons.find(button => {

                if (!visible(button)) {
                    return false;
                }

                const label = (
                    (button.innerText || '') + ' ' +
                    (button.getAttribute('aria-label') || '') + ' ' +
                    (button.getAttribute('title') || '')
                ).trim().toLowerCase();

                return /next|berikutnya|selanjutnya|halaman berikut/.test(label);
            });

            if (!next) {
                return false;
            }

            next.click();

            return true;
        ''', [])

		if (!pindahHalaman) {
			break
		}

		WebUI.delay(1)
	}
}

assert dataDava != null :
	'FAILED: Riwayat Dava Caturangga dengan status ' +
	'UNDER 7 HOURS dan durasi numerik kurang dari 7 jam ' +
	'tidak ditemukan pada data yang dapat diakses.'

String namaAktual =
	dataDava.employeeName.toString()

String statusAktual =
	dataDava.status.toString()

double durasiAktual =
	Double.parseDouble(
		dataDava.duration.toString()
	)

String durasiTeks =
	dataDava.durationText.toString()

assert namaAktual.toLowerCase() ==~
	/.*dava\s+catur{1,2}angga.*/ :
	'FAILED: Riwayat bukan milik Dava Caturangga.'

assert durasiAktual >= 0 && durasiAktual < 7 :
	'FAILED: Durasi presensi tidak berada di bawah 7 jam.'

String patternStatus =
	'(?i)^(?:under|below|less than|does not meet|not meet|did not meet)\\s+(?:the\\s+)?7\\s*(?:hours?|hrs?)\\.?$' +
	'|^(?:kurang dari|di bawah|belum memenuhi|tidak memenuhi)\\s+7\\s+jam\\.?$'

WebUI.verifyMatch(
	statusAktual,
	patternStatus,
	true
)

TestObject statusBadge = makeObject(
	'statusUnder7HoursDava',
	dataDava.badgeXPath.toString()
)

WebUI.waitForElementVisible(statusBadge, 15)

WebUI.scrollToElement(statusBadge, 10)

String statusBadgeAktual = WebUI.getText(
	statusBadge
).trim()

WebUI.verifyMatch(
	statusBadgeAktual,
	patternStatus,
	true
)

String lokasiScreenshot =
	RunConfiguration.getReportFolder() +
	'/TC_AHC_Positive_002_Dava_Under_7_Hours.png'

WebUI.takeElementScreenshot(
	lokasiScreenshot,
	statusBadge
)

WebUI.comment(
	'PASSED: Riwayat presensi Dava Caturangga ditemukan.'
)

WebUI.comment(
	'Nama pegawai: ' + namaAktual
)

WebUI.comment(
	'Durasi aktual: ' + durasiTeks
)

WebUI.comment(
	'Status durasi: ' + statusBadgeAktual
)

WebUI.comment(
	'PASSED: Durasi kurang dari 7 jam dan status UNDER 7 HOURS sesuai.'
)

WebUI.comment(
	'Screenshot badge status disimpan pada: ' +
	lokasiScreenshot
)

WebUI.closeBrowser()
