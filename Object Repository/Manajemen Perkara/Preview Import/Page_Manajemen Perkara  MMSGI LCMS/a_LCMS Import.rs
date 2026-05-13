<?xml version="1.0" encoding="UTF-8"?>
<WebElementEntity>
   <description></description>
   <name>a_LCMS Import</name>
   <tag></tag>
   <elementGuidId>8b771056-a9ae-45d5-bd6a-78a24441ecb3</elementGuidId>
   <selectorCollection>
      <entry>
         <key>CSS</key>
         <value>a.btn.btn-warning.btn-lg.px-4.waves-effect.waves-light</value>
      </entry>
      <entry>
         <key>XPATH</key>
         <value>//div[@id='bookmarkletModal']/div/div/div[2]/div/a</value>
      </entry>
   </selectorCollection>
   <selectorMethod>XPATH</selectorMethod>
   <smartLocatorCollection>
      <entry>
         <key>SMART_LOCATOR</key>
         <value>internal:role=link[name=&quot;󰃅 LCMS Import&quot;i]</value>
      </entry>
   </smartLocatorCollection>
   <smartLocatorEnabled>false</smartLocatorEnabled>
   <useRalativeImagePath>true</useRalativeImagePath>
   <webElementProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>tag</name>
      <type>Main</type>
      <value>a</value>
      <webElementGuid>8826991a-4102-4a25-8682-e6e2f9218567</webElementGuid>
   </webElementProperties>
   <webElementProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>href</name>
      <type>Main</type>
      <value>javascript:(function () { var LCMS_URL = 'https://uat-lcms.mmsgi.co.id'; var LCMS_TOKEN = 'r7fZYAA0YzPkRTrx7XcRfAHfiahR0PWQUqhWwIoN'; var overlay = document.createElement('div'); overlay.style.cssText = 'position:fixed;top:20px;right:20px;z-index:99999;background:#fff;border:2px solid #4caf50;border-radius:8px;padding:16px 20px;min-width:280px;box-shadow:0 4px 12px rgba(0,0,0,.2);font-family:sans-serif;font-size:14px;'; overlay.innerHTML = '&lt;div style=&quot;font-weight:bold;margin-bottom:8px;&quot;>LCMS Import&lt;/div>' + '&lt;div id=&quot;lcms-status&quot;>Memuat semua tab...&lt;/div>' + '&lt;div id=&quot;lcms-progress&quot; style=&quot;margin-top:6px;height:4px;background:#e0e0e0;border-radius:2px;&quot;>' + '&lt;div id=&quot;lcms-bar&quot; style=&quot;height:4px;background:#4caf50;border-radius:2px;width:0;transition:width .3s;&quot;>&lt;/div>' + '&lt;/div>'; document.body.appendChild(overlay); function setStatus(msg, pct) { document.getElementById('lcms-status').textContent = msg; if (pct !== undefined) document.getElementById('lcms-bar').style.width = pct + '%'; } var tabLinks = Array.from(document.querySelectorAll('#usual2 ul li a')); var total = tabLinks.length; function waitForTabLoad(link, cb) { var tabId = link.getAttribute('href'); if (!tabId || tabId === '#') { cb(); return; } link.click(); var attempts = 0; var check = setInterval(function () { attempts++; var el = document.querySelector(tabId); if ((el &amp;&amp; el.children.length > 0) || attempts > 33) { clearInterval(check); cb(); } }, 300); } function loadTabs(index) { if (index >= total) { sendToLcms(); return; } var link = tabLinks[index]; setStatus('Memuat tab ' + (index + 1) + '/' + total + ': ' + link.textContent.trim(), Math.round((index / total) * 80)); waitForTabLoad(link, function () { loadTabs(index + 1); }); } function sendToLcms() { setStatus('Mengirim data ke LCMS...', 85); var payload = JSON.stringify({ html: document.documentElement.outerHTML, source_url: window.location.href }); var xhr = new XMLHttpRequest(); xhr.open('POST', LCMS_URL + '/api/sipp/import-html', true); xhr.setRequestHeader('Content-Type', 'application/json'); xhr.setRequestHeader('X-LCMS-Token', LCMS_TOKEN); xhr.onload = function () { if (xhr.status === 200) { try { var res = JSON.parse(xhr.responseText); setStatus('Berhasil! Membuka preview...', 100); overlay.style.borderColor = '#4caf50'; setTimeout(function () { window.open(res.preview_url, '_blank'); document.body.removeChild(overlay); }, 1000); } catch (e) { setStatus('Respons tidak valid dari server.'); overlay.style.borderColor = '#f44336'; } } else { setStatus('Gagal: ' + xhr.status + ' — ' + xhr.responseText.substring(0, 100)); overlay.style.borderColor = '#f44336'; } }; xhr.onerror = function () { setStatus('Koneksi gagal. Pastikan LCMS dapat diakses dari browser ini.'); overlay.style.borderColor = '#f44336'; }; xhr.send(payload); } loadTabs(0); })();</value>
      <webElementGuid>341fd806-f07d-476c-8c1c-7ad7881b29e7</webElementGuid>
   </webElementProperties>
   <webElementProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>class</name>
      <type>Main</type>
      <value>btn btn-warning btn-lg px-4 waves-effect waves-light</value>
      <webElementGuid>3a6975fc-5037-4818-a340-834ec95a1a55</webElementGuid>
   </webElementProperties>
   <webElementProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>title</name>
      <type>Main</type>
      <value>Drag ke Bookmarks Bar</value>
      <webElementGuid>b0717c43-02d7-47c9-b18e-1cb30b8448ea</webElementGuid>
   </webElementProperties>
   <webElementProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>text</name>
      <type>Main</type>
      <value>
                         LCMS Import
                    </value>
      <webElementGuid>469f44b3-a61d-465a-8dba-f2d9b9e42f3a</webElementGuid>
   </webElementProperties>
   <webElementProperties>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>xpath</name>
      <type>Main</type>
      <value>id(&quot;bookmarkletModal&quot;)/div[@class=&quot;modal-dialog&quot;]/div[@class=&quot;modal-content&quot;]/div[@class=&quot;modal-body&quot;]/div[@class=&quot;text-center&quot;]/a[@class=&quot;btn btn-warning btn-lg px-4 waves-effect waves-light&quot;]</value>
      <webElementGuid>e704d090-33a6-42db-bb25-91264dd89398</webElementGuid>
   </webElementProperties>
   <webElementXpaths>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>xpath:idRelative</name>
      <type>Main</type>
      <value>//div[@id='bookmarkletModal']/div/div/div[2]/div/a</value>
      <webElementGuid>ec831d1b-5dc2-4eda-bd87-d03ac4f62d91</webElementGuid>
   </webElementXpaths>
   <webElementXpaths>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>xpath:neighbor</name>
      <type>Main</type>
      <value>(.//*[normalize-space(text()) and normalize-space(.)='Buka halaman detail perkara di SIPP, lalu klik bookmarklet tersebut'])[1]/following::a[1]</value>
      <webElementGuid>4ae3f174-c5c8-43f8-8ad3-6c3007b5ef7e</webElementGuid>
   </webElementXpaths>
   <webElementXpaths>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>xpath:neighbor</name>
      <type>Main</type>
      <value>(.//*[normalize-space(text()) and normalize-space(.)='Drag tombol di bawah ini ke Bookmarks Bar'])[1]/following::a[1]</value>
      <webElementGuid>7964703b-af42-472c-acf0-b0163afbcef8</webElementGuid>
   </webElementXpaths>
   <webElementXpaths>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>xpath:neighbor</name>
      <type>Main</type>
      <value>(.//*[normalize-space(text()) and normalize-space(.)='*.go.id'])[1]/preceding::a[1]</value>
      <webElementGuid>6ce3bc0a-e433-4e2f-bc49-ad95ff191b36</webElementGuid>
   </webElementXpaths>
   <webElementXpaths>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>xpath:neighbor</name>
      <type>Main</type>
      <value>//*/text()[normalize-space(.)='LCMS Import']/parent::*</value>
      <webElementGuid>97b61fab-a044-4794-85e8-6a764e9aaf26</webElementGuid>
   </webElementXpaths>
   <webElementXpaths>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>xpath:href</name>
      <type>Main</type>
      <value>//a[contains(@href, concat(&quot;javascript:(function () { var LCMS_URL = 'https://uat-lcms.mmsgi.co.id'; var LCMS_TOKEN = 'r7fZYAA0YzPkRTrx7XcRfAHfiahR0PWQUqhWwIoN'; var overlay = document.createElement('div'); overlay.style.cssText = 'position:fixed;top:20px;right:20px;z-index:99999;background:#fff;border:2px solid #4caf50;border-radius:8px;padding:16px 20px;min-width:280px;box-shadow:0 4px 12px rgba(0,0,0,.2);font-family:sans-serif;font-size:14px;'; overlay.innerHTML = '&lt;div style=&quot;,'&quot;font-weight:bold;margin-bottom:8px;&quot;>LCMS Import&lt;/div>',&quot;' + '&lt;div id=&quot;,'&quot;lcms-status&quot;>Memuat semua tab...&lt;/div>',&quot;' + '&lt;div id=&quot;,'&quot;lcms-progress&quot; style=&quot;margin-top:6px;height:4px;background:#e0e0e0;border-radius:2px;&quot;>',&quot;' + '&lt;div id=&quot;,'&quot;lcms-bar&quot; style=&quot;height:4px;background:#4caf50;border-radius:2px;width:0;transition:width .3s;&quot;>&lt;/div>',&quot;' + '&lt;/div>'; document.body.appendChild(overlay); function setStatus(msg, pct) { document.getElementById('lcms-status').textContent = msg; if (pct !== undefined) document.getElementById('lcms-bar').style.width = pct + '%'; } var tabLinks = Array.from(document.querySelectorAll('#usual2 ul li a')); var total = tabLinks.length; function waitForTabLoad(link, cb) { var tabId = link.getAttribute('href'); if (!tabId || tabId === '#') { cb(); return; } link.click(); var attempts = 0; var check = setInterval(function () { attempts++; var el = document.querySelector(tabId); if ((el &amp;&amp; el.children.length > 0) || attempts > 33) { clearInterval(check); cb(); } }, 300); } function loadTabs(index) { if (index >= total) { sendToLcms(); return; } var link = tabLinks[index]; setStatus('Memuat tab ' + (index + 1) + '/' + total + ': ' + link.textContent.trim(), Math.round((index / total) * 80)); waitForTabLoad(link, function () { loadTabs(index + 1); }); } function sendToLcms() { setStatus('Mengirim data ke LCMS...', 85); var payload = JSON.stringify({ html: document.documentElement.outerHTML, source_url: window.location.href }); var xhr = new XMLHttpRequest(); xhr.open('POST', LCMS_URL + '/api/sipp/import-html', true); xhr.setRequestHeader('Content-Type', 'application/json'); xhr.setRequestHeader('X-LCMS-Token', LCMS_TOKEN); xhr.onload = function () { if (xhr.status === 200) { try { var res = JSON.parse(xhr.responseText); setStatus('Berhasil! Membuka preview...', 100); overlay.style.borderColor = '#4caf50'; setTimeout(function () { window.open(res.preview_url, '_blank'); document.body.removeChild(overlay); }, 1000); } catch (e) { setStatus('Respons tidak valid dari server.'); overlay.style.borderColor = '#f44336'; } } else { setStatus('Gagal: ' + xhr.status + ' — ' + xhr.responseText.substring(0, 100)); overlay.style.borderColor = '#f44336'; } }; xhr.onerror = function () { setStatus('Koneksi gagal. Pastikan LCMS dapat diakses dari browser ini.'); overlay.style.borderColor = '#f44336'; }; xhr.send(payload); } loadTabs(0); })();&quot;))]</value>
      <webElementGuid>49365d1d-1e5a-494e-8945-220f104dd5eb</webElementGuid>
   </webElementXpaths>
   <webElementXpaths>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>xpath:position</name>
      <type>Main</type>
      <value>//div/div/div[2]/div/a</value>
      <webElementGuid>615b9c45-2bd9-4026-acd3-e70bf6ff66a7</webElementGuid>
   </webElementXpaths>
   <webElementXpaths>
      <isSelected>false</isSelected>
      <matchCondition>equals</matchCondition>
      <name>xpath:customAttributes</name>
      <type>Main</type>
      <value>//a[@href = concat(&quot;javascript:(function () { var LCMS_URL = &quot; , &quot;'&quot; , &quot;https://uat-lcms.mmsgi.co.id&quot; , &quot;'&quot; , &quot;; var LCMS_TOKEN = &quot; , &quot;'&quot; , &quot;r7fZYAA0YzPkRTrx7XcRfAHfiahR0PWQUqhWwIoN&quot; , &quot;'&quot; , &quot;; var overlay = document.createElement(&quot; , &quot;'&quot; , &quot;div&quot; , &quot;'&quot; , &quot;); overlay.style.cssText = &quot; , &quot;'&quot; , &quot;position:fixed;top:20px;right:20px;z-index:99999;background:#fff;border:2px solid #4caf50;border-radius:8px;padding:16px 20px;min-width:280px;box-shadow:0 4px 12px rgba(0,0,0,.2);font-family:sans-serif;font-size:14px;&quot; , &quot;'&quot; , &quot;; overlay.innerHTML = &quot; , &quot;'&quot; , &quot;&lt;div style=&quot;font-weight:bold;margin-bottom:8px;&quot;>LCMS Import&lt;/div>&quot; , &quot;'&quot; , &quot; + &quot; , &quot;'&quot; , &quot;&lt;div id=&quot;lcms-status&quot;>Memuat semua tab...&lt;/div>&quot; , &quot;'&quot; , &quot; + &quot; , &quot;'&quot; , &quot;&lt;div id=&quot;lcms-progress&quot; style=&quot;margin-top:6px;height:4px;background:#e0e0e0;border-radius:2px;&quot;>&quot; , &quot;'&quot; , &quot; + &quot; , &quot;'&quot; , &quot;&lt;div id=&quot;lcms-bar&quot; style=&quot;height:4px;background:#4caf50;border-radius:2px;width:0;transition:width .3s;&quot;>&lt;/div>&quot; , &quot;'&quot; , &quot; + &quot; , &quot;'&quot; , &quot;&lt;/div>&quot; , &quot;'&quot; , &quot;; document.body.appendChild(overlay); function setStatus(msg, pct) { document.getElementById(&quot; , &quot;'&quot; , &quot;lcms-status&quot; , &quot;'&quot; , &quot;).textContent = msg; if (pct !== undefined) document.getElementById(&quot; , &quot;'&quot; , &quot;lcms-bar&quot; , &quot;'&quot; , &quot;).style.width = pct + &quot; , &quot;'&quot; , &quot;%&quot; , &quot;'&quot; , &quot;; } var tabLinks = Array.from(document.querySelectorAll(&quot; , &quot;'&quot; , &quot;#usual2 ul li a&quot; , &quot;'&quot; , &quot;)); var total = tabLinks.length; function waitForTabLoad(link, cb) { var tabId = link.getAttribute(&quot; , &quot;'&quot; , &quot;href&quot; , &quot;'&quot; , &quot;); if (!tabId || tabId === &quot; , &quot;'&quot; , &quot;#&quot; , &quot;'&quot; , &quot;) { cb(); return; } link.click(); var attempts = 0; var check = setInterval(function () { attempts++; var el = document.querySelector(tabId); if ((el &amp;&amp; el.children.length > 0) || attempts > 33) { clearInterval(check); cb(); } }, 300); } function loadTabs(index) { if (index >= total) { sendToLcms(); return; } var link = tabLinks[index]; setStatus(&quot; , &quot;'&quot; , &quot;Memuat tab &quot; , &quot;'&quot; , &quot; + (index + 1) + &quot; , &quot;'&quot; , &quot;/&quot; , &quot;'&quot; , &quot; + total + &quot; , &quot;'&quot; , &quot;: &quot; , &quot;'&quot; , &quot; + link.textContent.trim(), Math.round((index / total) * 80)); waitForTabLoad(link, function () { loadTabs(index + 1); }); } function sendToLcms() { setStatus(&quot; , &quot;'&quot; , &quot;Mengirim data ke LCMS...&quot; , &quot;'&quot; , &quot;, 85); var payload = JSON.stringify({ html: document.documentElement.outerHTML, source_url: window.location.href }); var xhr = new XMLHttpRequest(); xhr.open(&quot; , &quot;'&quot; , &quot;POST&quot; , &quot;'&quot; , &quot;, LCMS_URL + &quot; , &quot;'&quot; , &quot;/api/sipp/import-html&quot; , &quot;'&quot; , &quot;, true); xhr.setRequestHeader(&quot; , &quot;'&quot; , &quot;Content-Type&quot; , &quot;'&quot; , &quot;, &quot; , &quot;'&quot; , &quot;application/json&quot; , &quot;'&quot; , &quot;); xhr.setRequestHeader(&quot; , &quot;'&quot; , &quot;X-LCMS-Token&quot; , &quot;'&quot; , &quot;, LCMS_TOKEN); xhr.onload = function () { if (xhr.status === 200) { try { var res = JSON.parse(xhr.responseText); setStatus(&quot; , &quot;'&quot; , &quot;Berhasil! Membuka preview...&quot; , &quot;'&quot; , &quot;, 100); overlay.style.borderColor = &quot; , &quot;'&quot; , &quot;#4caf50&quot; , &quot;'&quot; , &quot;; setTimeout(function () { window.open(res.preview_url, &quot; , &quot;'&quot; , &quot;_blank&quot; , &quot;'&quot; , &quot;); document.body.removeChild(overlay); }, 1000); } catch (e) { setStatus(&quot; , &quot;'&quot; , &quot;Respons tidak valid dari server.&quot; , &quot;'&quot; , &quot;); overlay.style.borderColor = &quot; , &quot;'&quot; , &quot;#f44336&quot; , &quot;'&quot; , &quot;; } } else { setStatus(&quot; , &quot;'&quot; , &quot;Gagal: &quot; , &quot;'&quot; , &quot; + xhr.status + &quot; , &quot;'&quot; , &quot; — &quot; , &quot;'&quot; , &quot; + xhr.responseText.substring(0, 100)); overlay.style.borderColor = &quot; , &quot;'&quot; , &quot;#f44336&quot; , &quot;'&quot; , &quot;; } }; xhr.onerror = function () { setStatus(&quot; , &quot;'&quot; , &quot;Koneksi gagal. Pastikan LCMS dapat diakses dari browser ini.&quot; , &quot;'&quot; , &quot;); overlay.style.borderColor = &quot; , &quot;'&quot; , &quot;#f44336&quot; , &quot;'&quot; , &quot;; }; xhr.send(payload); } loadTabs(0); })();&quot;) and @title = 'Drag ke Bookmarks Bar' and (text() = '
                         LCMS Import
                    ' or . = '
                         LCMS Import
                    ')]</value>
      <webElementGuid>b7f13e3c-bfda-4984-a159-1a9e8be0bfb6</webElementGuid>
   </webElementXpaths>
</WebElementEntity>
