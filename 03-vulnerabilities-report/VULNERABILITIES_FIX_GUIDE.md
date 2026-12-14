# البرفيسور (Professor) — دليل الثغرات وطرق إغلاقها (JADX Deep Audit)

## 1. [حرج] Hardcoded Credential, Private Key, or Secret
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/values/attrs.xml`
- **السطر والموقع**: السطر **2802** (Config / String / Constant Literal)
- **التصنيف**: CWE-798 · CVSS 9.1
- **الوصف**: Hardcoded credentials and private keys embedded in the APK can be extracted trivially via JADX.
- **السطر المصاب**:
```java
<enum name="numberPassword" value="1" />
```
- **كيفية إغلاق الثغرة**: Move secrets to backend APIs or store device-bound secrets in Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Never hardcode keys in Java/Kotlin:
val secret = keystore.getKey("alias", null)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 2. [حرج] Hardcoded Credential, Private Key, or Secret
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/values/attrs.xml`
- **السطر والموقع**: السطر **2804** (Config / String / Constant Literal)
- **التصنيف**: CWE-798 · CVSS 9.1
- **الوصف**: Hardcoded credentials and private keys embedded in the APK can be extracted trivially via JADX.
- **السطر المصاب**:
```java
<enum name="textPassword" value="3" />
```
- **كيفية إغلاق الثغرة**: Move secrets to backend APIs or store device-bound secrets in Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Never hardcode keys in Java/Kotlin:
val secret = keystore.getKey("alias", null)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 3. [حرج] Hardcoded Credential, Private Key, or Secret
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/voiceroom/RoomInfoV2Dialog.java`
- **السطر والموقع**: السطر **882** (Config / String / Constant Literal)
- **التصنيف**: CWE-798 · CVSS 9.1
- **الوصف**: Hardcoded credentials and private keys embedded in the APK can be extracted trivially via JADX.
- **السطر المصاب**:
```java
Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/dialog/voice_room_password").withString("roomId", strVmnepjlt).withString("type", "SET").navigation();
```
- **كيفية إغلاق الثغرة**: Move secrets to backend APIs or store device-bound secrets in Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Never hardcode keys in Java/Kotlin:
val secret = keystore.getKey("alias", null)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 4. [حرج] Hardcoded Credential, Private Key, or Secret
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/voiceroom/VoiceRoomFuncV2Dialog.java`
- **السطر والموقع**: السطر **856** (Config / String / Constant Literal)
- **التصنيف**: CWE-798 · CVSS 9.1
- **الوصف**: Hardcoded credentials and private keys embedded in the APK can be extracted trivially via JADX.
- **السطر المصاب**:
```java
Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/dialog/voice_room_password").withString("roomId", strVmnepjlt).withString("type", "SET").navigation();
```
- **كيفية إغلاق الثغرة**: Move secrets to backend APIs or store device-bound secrets in Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Never hardcode keys in Java/Kotlin:
val secret = keystore.getKey("alias", null)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 5. [حرج] Hardcoded Credential, Private Key, or Secret
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part5.java.txt`
- **السطر والموقع**: السطر **615** (Config / String / Constant Literal)
- **التصنيف**: CWE-798 · CVSS 9.1
- **الوصف**: Hardcoded credentials and private keys embedded in the APK can be extracted trivially via JADX.
- **السطر المصاب**:
```java
} else if ("org.springframework.security.core.userdetails.User".equals(name) && "password".equals(str3)) {
```
- **كيفية إغلاق الثغرة**: Move secrets to backend APIs or store device-bound secrets in Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Never hardcode keys in Java/Kotlin:
val secret = keystore.getKey("alias", null)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 6. [حرج] Hardcoded Credential, Private Key, or Secret
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-17.java.txt`
- **السطر والموقع**: السطر **3078** (Config / String / Constant Literal)
- **التصنيف**: CWE-798 · CVSS 9.1
- **الوصف**: Hardcoded credentials and private keys embedded in the APK can be extracted trivially via JADX.
- **السطر المصاب**:
```java
Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/dialog/voice_room_password").withString("roomId", str).withString(SessionDescription.ATTR_TYPE, null).navigation();
```
- **كيفية إغلاق الثغرة**: Move secrets to backend APIs or store device-bound secrets in Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Never hardcode keys in Java/Kotlin:
val secret = keystore.getKey("alias", null)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 7. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/example/common/view/web/H5WebActivity.java`
- **السطر والموقع**: السطر **734** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webSettings2.setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 8. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/example/common/view/web/WebActivity.java`
- **السطر والموقع**: السطر **214** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
settings.setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 9. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/example/common/view/web/WebActivity.java`
- **السطر والموقع**: السطر **227** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
rcdeqgof().addJavascriptInterface(this, "CuteeBridge");
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 10. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/ActivityH5BottomSheetDialog.java`
- **السطر والموقع**: السطر **173** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webSettings.setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 11. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/VoiceRoomInviteRulesDialog.java`
- **السطر والموقع**: السطر **104** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webSettings.setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 12. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomAmgGameDialog.java`
- **السطر والموقع**: السطر **436** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webSettings.setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 13. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomDopaGamingGameDialog.java`
- **السطر والموقع**: السطر **360** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webSettings.setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 14. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomFuGameDialog.java`
- **السطر والموقع**: السطر **437** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webSettings.setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 15. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomGameDialog.java`
- **السطر والموقع**: السطر **501** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webSettings.setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 16. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomHotGameDialog.java`
- **السطر والموقع**: السطر **374** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webSettings.setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 17. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomJoyGameDialog.java`
- **السطر والموقع**: السطر **444** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webSettings.setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 18. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomLingXianGameDialog.java`
- **السطر والموقع**: السطر **375** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webSettings.setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 19. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomMlgGameDialog.java`
- **السطر والموقع**: السطر **344** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webSettings.setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 20. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomSilaDialog.java`
- **السطر والموقع**: السطر **335** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
settings.setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 21. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomYomiGameDialog.java`
- **السطر والموقع**: السطر **462** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webSettings.setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 22. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomZeeOneGameDialog.java`
- **السطر والموقع**: السطر **490** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webSettings.setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 23. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/fragment/game/BalootGameFragment.java`
- **السطر والموقع**: السطر **268** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
vrahqpbl().ivramyku.getSettings().setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 24. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/fragment/game/baishun/BaiShunGameFragment.java`
- **السطر والموقع**: السطر **485** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
settings.setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 25. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/fragment/game/baishun/BaiShunGameFragment.java`
- **السطر والموقع**: السطر **499** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
cmywepolVarVrahqpbl2.cmnpsoju.addJavascriptInterface(new BaiShunJsBridge(this, irmysgfb()), "NativeBridge");
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 26. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-g-m-part12.java.txt`
- **السطر والموقع**: السطر **6359** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
settings.setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 27. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-g-m-part14.java.txt`
- **السطر والموقع**: السطر **3996** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
public final void addJavascriptInterface(Object obj, String str) {
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 28. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-g-m-part14.java.txt`
- **السطر والموقع**: السطر **3997** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
super.addJavascriptInterface(obj, str);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 29. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-g-m-part14.java.txt`
- **السطر والموقع**: السطر **4850** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
settings.setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 30. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part4.java.txt`
- **السطر والموقع**: السطر **5543** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webView.addJavascriptInterface(this, "NativeBridge");
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 31. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-16.java.txt`
- **السطر والموقع**: السطر **3813** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
getSettings().setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 32. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-16.java.txt`
- **السطر والموقع**: السطر **3822** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
addJavascriptInterface(new vmkneqpo(this), "android");
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 33. [عالي] High-Entropy Secret / Token Candidate (Shannon H=3.84)
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/values/strings.xml`
- **السطر والموقع**: السطر **504** (Entropy Secret Detector)
- **التصنيف**: CWE-798 · CVSS 7.8
- **الوصف**: High-entropy literal (32 chars, Shannon entropy 3.84 bits/char) detected, indicating a potential hardcoded API secret or signing key.
- **السطر المصاب**:
```java
<string name="facebook_client_token">b26ec2455fa1397d3118f6c8f0babbb7</string>
```
- **كيفية إغلاق الثغرة**: Move sensitive secrets out of APK constants/assets into server-side authentication or Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Store device secrets in AndroidKeyStore or fetch short-lived tokens at runtime.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 34. [عالي] High-Entropy Secret / Token Candidate (Shannon H=3.72)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f.java.txt`
- **السطر والموقع**: السطر **46** (Entropy Secret Detector)
- **التصنيف**: CWE-798 · CVSS 7.8
- **الوصف**: High-entropy literal (32 chars, Shannon entropy 3.72 bits/char) detected, indicating a potential hardcoded API secret or signing key.
- **السطر المصاب**:
```java
put("getSDKToken", "8ae34dba26951ae65f9d0a0559debc10");
```
- **كيفية إغلاق الثغرة**: Move sensitive secrets out of APK constants/assets into server-side authentication or Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Store device secrets in AndroidKeyStore or fetch short-lived tokens at runtime.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 35. [عالي] High-Entropy Secret / Token Candidate (Shannon H=3.69)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f.java.txt`
- **السطر والموقع**: السطر **57** (Entropy Secret Detector)
- **التصنيف**: CWE-798 · CVSS 7.8
- **الوصف**: High-entropy literal (32 chars, Shannon entropy 3.69 bits/char) detected, indicating a potential hardcoded API secret or signing key.
- **السطر المصاب**:
```java
put("getGateToken", "4a95f65dca1bcf23cfc0c4e257499764");
```
- **كيفية إغلاق الثغرة**: Move sensitive secrets out of APK constants/assets into server-side authentication or Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Store device secrets in AndroidKeyStore or fetch short-lived tokens at runtime.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 36. [عالي] OS Command Execution Call (Runtime.exec / ProcessBuilder)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part3.java.txt`
- **السطر والموقع**: السطر **5065** (Process Execution)
- **التصنيف**: CWE-78 · CVSS 7.8
- **الوصف**: Spawning OS commands with unsanitized parameters can result in shell command injection.
- **السطر المصاب**:
```java
bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ro.miui.ui.version.code").getInputStream()), 1024);
```
- **كيفية إغلاق الثغرة**: Avoid shell execution; use native Android APIs or strict allowlisted argument arrays.
- **مثال الإصلاح الآمن**:
```kotlin
// Avoid shell calls; if mandatory use fixed ProcessBuilder(listOf("/system/bin/id")) without user input.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/78.html

---

## 37. [عالي] OS Command Execution Call (Runtime.exec / ProcessBuilder)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-g-m-part5.java.txt`
- **السطر والموقع**: السطر **520** (Process Execution)
- **التصنيف**: CWE-78 · CVSS 7.8
- **الوصف**: Spawning OS commands with unsanitized parameters can result in shell command injection.
- **السطر المصاب**:
```java
bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec(ivramykuVar.rayksgxt ? "logcat -d" : "logcat -d --pid=" + (Process.myPid() + "")).getInputStream()));
```
- **كيفية إغلاق الثغرة**: Avoid shell execution; use native Android APIs or strict allowlisted argument arrays.
- **مثال الإصلاح الآمن**:
```kotlin
// Avoid shell calls; if mandatory use fixed ProcessBuilder(listOf("/system/bin/id")) without user input.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/78.html

---

## 38. [عالي] OS Command Execution Call (Runtime.exec / ProcessBuilder)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s.java.txt`
- **السطر والموقع**: السطر **2273** (Process Execution)
- **التصنيف**: CWE-78 · CVSS 7.8
- **الوصف**: Spawning OS commands with unsanitized parameters can result in shell command injection.
- **السطر المصاب**:
```java
bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ro.miui.ui.version.code").getInputStream()), 1024);
```
- **كيفية إغلاق الثغرة**: Avoid shell execution; use native Android APIs or strict allowlisted argument arrays.
- **مثال الإصلاح الآمن**:
```kotlin
// Avoid shell calls; if mandatory use fixed ProcessBuilder(listOf("/system/bin/id")) without user input.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/78.html

---

## 39. [عالي] Dynamic Code Loading (DexClassLoader)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-g-m-part3.java.txt`
- **السطر والموقع**: السطر **5842** (ClassLoader)
- **التصنيف**: CWE-470 · CVSS 7.7
- **الوصف**: Loading external DEX/APK payloads at runtime exposes the app to tampering and Play Store policy violations.
- **السطر المصاب**:
```java
import dalvik.system.BaseDexClassLoader;
```
- **كيفية إغلاق الثغرة**: Remove dynamic code loading or verify cryptographic signatures in read-only app directories.
- **مثال الإصلاح الآمن**:
```kotlin
// Bundle required modules inside the signed APK/AAB rather than loading external DEX files.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/470.html

---

## 40. [عالي] Dynamic Code Loading (DexClassLoader)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-g-m-part3.java.txt`
- **السطر والموقع**: السطر **5958** (ClassLoader)
- **التصنيف**: CWE-470 · CVSS 7.7
- **الوصف**: Loading external DEX/APK payloads at runtime exposes the app to tampering and Play Store policy violations.
- **السطر المصاب**:
```java
while (!(classLoader instanceof BaseDexClassLoader) && classLoader.getParent() != null) {
```
- **كيفية إغلاق الثغرة**: Remove dynamic code loading or verify cryptographic signatures in read-only app directories.
- **مثال الإصلاح الآمن**:
```kotlin
// Bundle required modules inside the signed APK/AAB rather than loading external DEX files.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/470.html

---

## 41. [عالي] Dynamic Code Loading (DexClassLoader)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-g-m-part3.java.txt`
- **السطر والموقع**: السطر **5961** (ClassLoader)
- **التصنيف**: CWE-470 · CVSS 7.7
- **الوصف**: Loading external DEX/APK payloads at runtime exposes the app to tampering and Play Store policy violations.
- **السطر المصاب**:
```java
if (!(classLoader instanceof BaseDexClassLoader)) {
```
- **كيفية إغلاق الثغرة**: Remove dynamic code loading or verify cryptographic signatures in read-only app directories.
- **مثال الإصلاح الآمن**:
```kotlin
// Bundle required modules inside the signed APK/AAB rather than loading external DEX files.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/470.html

---

## 42. [عالي] Dynamic Code Loading (DexClassLoader)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-g-m-part3.java.txt`
- **السطر والموقع**: السطر **5964** (ClassLoader)
- **التصنيف**: CWE-470 · CVSS 7.7
- **الوصف**: Loading external DEX/APK payloads at runtime exposes the app to tampering and Play Store policy violations.
- **السطر المصاب**:
```java
Field declaredField = BaseDexClassLoader.class.getDeclaredField("pathList");
```
- **كيفية إغلاق الثغرة**: Remove dynamic code loading or verify cryptographic signatures in read-only app directories.
- **مثال الإصلاح الآمن**:
```kotlin
// Bundle required modules inside the signed APK/AAB rather than loading external DEX files.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/470.html

---

## 43. [عالي] Cleartext HTTP Traffic Permitted
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **75** (<application> / network_security_config)
- **التصنيف**: CWE-319 · CVSS 7.5
- **الوصف**: Allows unencrypted HTTP traffic prone to MitM eavesdropping and tampering.
- **السطر المصاب**:
```java
<application android:name="com.pairip.application.Application" android:theme="@style/AppTheme" android:label="waaw" android:icon="@mipmap/ic_launcher" android:allowBackup="true" android:supportsRtl="true" android:extract
```
- **كيفية إغلاق الثغرة**: Set android:usesCleartextTraffic="false" and cleartextTrafficPermitted="false".
- **مثال الإصلاح الآمن**:
```kotlin
// After (network_security_config.xml):
<base-config cleartextTrafficPermitted="false" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 44. [عالي] Cleartext HTTP Traffic Permitted
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/xml/network_security_config.xml`
- **السطر والموقع**: السطر **3** (<application> / network_security_config)
- **التصنيف**: CWE-319 · CVSS 7.5
- **الوصف**: Allows unencrypted HTTP traffic prone to MitM eavesdropping and tampering.
- **السطر المصاب**:
```java
<base-config cleartextTrafficPermitted="true" />
```
- **كيفية إغلاق الثغرة**: Set android:usesCleartextTraffic="false" and cleartextTrafficPermitted="false".
- **مثال الإصلاح الآمن**:
```kotlin
// After (network_security_config.xml):
<base-config cleartextTrafficPermitted="false" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 45. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/example/common/view/web/H5WebActivity.java`
- **السطر والموقع**: السطر **739** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
webSettings3.setAllowFileAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 46. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/example/common/view/web/H5WebActivity.java`
- **السطر والموقع**: السطر **744** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
webSettings4.setAllowUniversalAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 47. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/example/common/view/web/H5WebActivity.java`
- **السطر والموقع**: السطر **759** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
webSettings7.setAllowFileAccess(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 48. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/ActivityH5BottomSheetDialog.java`
- **السطر والموقع**: السطر **178** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
webSettings2.setAllowFileAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 49. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/ActivityH5BottomSheetDialog.java`
- **السطر والموقع**: السطر **183** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
webSettings3.setAllowUniversalAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 50. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/ActivityH5BottomSheetDialog.java`
- **السطر والموقع**: السطر **198** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
webSettings6.setAllowFileAccess(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 51. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/VoiceRoomInviteRulesDialog.java`
- **السطر والموقع**: السطر **109** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
webSettings2.setAllowFileAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 52. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/VoiceRoomInviteRulesDialog.java`
- **السطر والموقع**: السطر **114** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
webSettings3.setAllowUniversalAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 53. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/VoiceRoomInviteRulesDialog.java`
- **السطر والموقع**: السطر **129** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
webSettings6.setAllowFileAccess(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 54. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomDopaGamingGameDialog.java`
- **السطر والموقع**: السطر **365** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
webSettings2.setAllowFileAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 55. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomDopaGamingGameDialog.java`
- **السطر والموقع**: السطر **370** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
webSettings3.setAllowUniversalAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 56. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomDopaGamingGameDialog.java`
- **السطر والموقع**: السطر **385** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
webSettings6.setAllowFileAccess(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 57. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomGameDialog.java`
- **السطر والموقع**: السطر **506** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
webSettings2.setAllowFileAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 58. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomGameDialog.java`
- **السطر والموقع**: السطر **511** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
webSettings3.setAllowUniversalAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 59. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomGameDialog.java`
- **السطر والموقع**: السطر **526** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
webSettings6.setAllowFileAccess(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 60. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomHotGameDialog.java`
- **السطر والموقع**: السطر **379** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
webSettings2.setAllowFileAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 61. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomHotGameDialog.java`
- **السطر والموقع**: السطر **384** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
webSettings3.setAllowUniversalAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 62. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomHotGameDialog.java`
- **السطر والموقع**: السطر **399** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
webSettings6.setAllowFileAccess(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 63. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomJoyGameDialog.java`
- **السطر والموقع**: السطر **449** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
webSettings2.setAllowFileAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 64. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomJoyGameDialog.java`
- **السطر والموقع**: السطر **454** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
webSettings3.setAllowUniversalAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 65. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomJoyGameDialog.java`
- **السطر والموقع**: السطر **469** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
webSettings6.setAllowFileAccess(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 66. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomLingXianGameDialog.java`
- **السطر والموقع**: السطر **380** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
webSettings2.setAllowFileAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 67. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomLingXianGameDialog.java`
- **السطر والموقع**: السطر **385** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
webSettings3.setAllowUniversalAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 68. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomLingXianGameDialog.java`
- **السطر والموقع**: السطر **400** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
webSettings6.setAllowFileAccess(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 69. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomMlgGameDialog.java`
- **السطر والموقع**: السطر **349** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
webSettings2.setAllowFileAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 70. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomMlgGameDialog.java`
- **السطر والموقع**: السطر **354** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
webSettings3.setAllowUniversalAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 71. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomMlgGameDialog.java`
- **السطر والموقع**: السطر **369** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
webSettings6.setAllowFileAccess(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 72. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomSilaDialog.java`
- **السطر والموقع**: السطر **336** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
settings.setAllowFileAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 73. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomSilaDialog.java`
- **السطر والموقع**: السطر **337** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
settings.setAllowUniversalAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 74. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/game/VoiceRoomSilaDialog.java`
- **السطر والموقع**: السطر **340** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
settings.setAllowFileAccess(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 75. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/fragment/game/BalootGameFragment.java`
- **السطر والموقع**: السطر **269** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
vrahqpbl().ivramyku.getSettings().setAllowFileAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 76. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/fragment/game/BalootGameFragment.java`
- **السطر والموقع**: السطر **270** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
vrahqpbl().ivramyku.getSettings().setAllowUniversalAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 77. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/fragment/game/BalootGameFragment.java`
- **السطر والموقع**: السطر **273** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
vrahqpbl().ivramyku.getSettings().setAllowFileAccess(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 78. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/fragment/game/baishun/BaiShunGameFragment.java`
- **السطر والموقع**: السطر **487** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
settings.setAllowFileAccess(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 79. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/fragment/game/baishun/BaiShunGameFragment.java`
- **السطر والموقع**: السطر **488** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
settings.setAllowUniversalAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 80. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-g-m-part9.java.txt`
- **السطر والموقع**: السطر **4905** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
MessageDigest messageDigest = MessageDigest.getInstance("MD5");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 81. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-g-m-part13.java.txt`
- **السطر والموقع**: السطر **3143** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(bytes);
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 82. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-g-m-part14.java.txt`
- **السطر والموقع**: السطر **4868** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
this.vmkneqpo.setAllowFileAccess(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 83. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-g-m-part15.java.txt`
- **السطر والموقع**: السطر **846** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
DigestInputStream digestInputStream = new DigestInputStream(fileInputStream, MessageDigest.getInstance("MD5"));
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 84. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-g-m-part15.java.txt`
- **السطر والموقع**: السطر **1013** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
return adhwqgfj(MessageDigest.getInstance("md5").digest(str.getBytes()), false);
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 85. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part2.java.txt`
- **السطر والموقع**: السطر **3682** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 86. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part4.java.txt`
- **السطر والموقع**: السطر **8829** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(ivdykwfb.cmnpsoju.irdyhqob(rayksgxtVar.vmkneqpo("Sec-WebSocket-Key").trim(), "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").getBytes());
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 87. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part5.java.txt`
- **السطر والموقع**: السطر **3148** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
bArrDigest = MessageDigest.getInstance("MD5").digest(str3.getBytes(C.UTF8_NAME));
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 88. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part5.java.txt`
- **السطر والموقع**: السطر **3330** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
bArrDigest = MessageDigest.getInstance("MD5").digest(str3.getBytes(C.UTF8_NAME));
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 89. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part5.java.txt`
- **السطر والموقع**: السطر **3476** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
bArrDigest = MessageDigest.getInstance("MD5").digest(str3.getBytes(C.UTF8_NAME));
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 90. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-16.java.txt`
- **السطر والموقع**: السطر **3814** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
getSettings().setAllowFileAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 91. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-16.java.txt`
- **السطر والموقع**: السطر **3815** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
getSettings().setAllowUniversalAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 92. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-16.java.txt`
- **السطر والموقع**: السطر **3818** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
getSettings().setAllowFileAccessFromFileURLs(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 93. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-16.java.txt`
- **السطر والموقع**: السطر **3819** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
getSettings().setAllowFileAccess(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 94. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-17.java.txt`
- **السطر والموقع**: السطر **2408** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(bytes);
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 95. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-22.java.txt`
- **السطر والموقع**: السطر **4635** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
MessageDigest messageDigest = MessageDigest.getInstance("MD5");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 96. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-24.java.txt`
- **السطر والموقع**: السطر **3852** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
MessageDigest messageDigest = MessageDigest.getInstance("MD5");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 97. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-24.java.txt`
- **السطر والموقع**: السطر **3870** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
MessageDigest messageDigest2 = MessageDigest.getInstance("MD5");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 98. [عالي] Sensitive Data Stored in Plaintext SharedPreferences
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/ui/dialog/ModifyWithdrawalAccountDialog.java`
- **السطر والموقع**: السطر **33** (SharedPreferences.Editor)
- **التصنيف**: CWE-312 · CVSS 7.1
- **الوصف**: Standard SharedPreferences writes plaintext XML under /data/data/<pkg>/shared_prefs/.
- **السطر المصاب**:
```java
bundle.putString("key_default_value", defaultValue);
```
- **كيفية إغلاق الثغرة**: Use EncryptedSharedPreferences backed by Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
val prefs = EncryptedSharedPreferences.create(ctx, "sec_prefs", masterKey, PrefKeyEncryptionScheme.AES256_SIV, PrefValueEncryptionScheme.AES256_GCM)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/312.html

---

## 99. [عالي] Sensitive Data Stored in Plaintext SharedPreferences
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/wanxing/module_main/ui/dialog/ChatGiftUnlockDialog.java`
- **السطر والموقع**: السطر **101** (SharedPreferences.Editor)
- **التصنيف**: CWE-312 · CVSS 7.1
- **الوصف**: Standard SharedPreferences writes plaintext XML under /data/data/<pkg>/shared_prefs/.
- **السطر المصاب**:
```java
bundle.putString("key_chat_user_id", str);
```
- **كيفية إغلاق الثغرة**: Use EncryptedSharedPreferences backed by Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
val prefs = EncryptedSharedPreferences.create(ctx, "sec_prefs", masterKey, PrefKeyEncryptionScheme.AES256_SIV, PrefValueEncryptionScheme.AES256_GCM)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/312.html

---

## 100. [عالي] Sensitive Data Stored in Plaintext SharedPreferences
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part4.java.txt`
- **السطر والموقع**: السطر **189** (SharedPreferences.Editor)
- **التصنيف**: CWE-312 · CVSS 7.1
- **الوصف**: Standard SharedPreferences writes plaintext XML under /data/data/<pkg>/shared_prefs/.
- **السطر المصاب**:
```java
ihpsofjb.vmkneqpo.edit().putString("KEY_LOCALE", strCmdkheqj).apply();
```
- **كيفية إغلاق الثغرة**: Use EncryptedSharedPreferences backed by Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
val prefs = EncryptedSharedPreferences.create(ctx, "sec_prefs", masterKey, PrefKeyEncryptionScheme.AES256_SIV, PrefValueEncryptionScheme.AES256_GCM)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/312.html

---

## 101. [عالي] Sensitive Data Stored in Plaintext SharedPreferences
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-g-m-part9.java.txt`
- **السطر والموقع**: السطر **7900** (SharedPreferences.Editor)
- **التصنيف**: CWE-312 · CVSS 7.1
- **الوصف**: Standard SharedPreferences writes plaintext XML under /data/data/<pkg>/shared_prefs/.
- **السطر المصاب**:
```java
bundle2.putString("key", this.f١٠٨٨٥rayksgxt);
```
- **كيفية إغلاق الثغرة**: Use EncryptedSharedPreferences backed by Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
val prefs = EncryptedSharedPreferences.create(ctx, "sec_prefs", masterKey, PrefKeyEncryptionScheme.AES256_SIV, PrefValueEncryptionScheme.AES256_GCM)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/312.html

---

## 102. [متوسط] WebView JavaScript / Bridge API Usage in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes.dex.summary.java`
- **السطر والموقع**: السطر **13** (DEX WebView API Symbol)
- **التصنيف**: CWE-749 · CVSS 6.5
- **الوصف**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر المصاب**:
```java
addJavascriptInterface
```
- **كيفية إغلاق الثغرة**: Validate loaded URLs against a strict domain allowlist and minimize @JavascriptInterface surface.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 103. [متوسط] WebView JavaScript / Bridge API Usage in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes.dex.summary.java`
- **السطر والموقع**: السطر **29** (DEX WebView API Symbol)
- **التصنيف**: CWE-749 · CVSS 6.5
- **الوصف**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر المصاب**:
```java
setJavaScriptEnabled
```
- **كيفية إغلاق الثغرة**: Validate loaded URLs against a strict domain allowlist and minimize @JavascriptInterface surface.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 104. [متوسط] WebView JavaScript / Bridge API Usage in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes2.dex.summary.java`
- **السطر والموقع**: السطر **17** (DEX WebView API Symbol)
- **التصنيف**: CWE-749 · CVSS 6.5
- **الوصف**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر المصاب**:
```java
addJavascriptInterface
```
- **كيفية إغلاق الثغرة**: Validate loaded URLs against a strict domain allowlist and minimize @JavascriptInterface surface.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 105. [متوسط] WebView JavaScript / Bridge API Usage in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes2.dex.summary.java`
- **السطر والموقع**: السطر **33** (DEX WebView API Symbol)
- **التصنيف**: CWE-749 · CVSS 6.5
- **الوصف**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر المصاب**:
```java
setJavaScriptEnabled
```
- **كيفية إغلاق الثغرة**: Validate loaded URLs against a strict domain allowlist and minimize @JavascriptInterface surface.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 106. [متوسط] WebView JavaScript / Bridge API Usage in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes3.dex.summary.java`
- **السطر والموقع**: السطر **17** (DEX WebView API Symbol)
- **التصنيف**: CWE-749 · CVSS 6.5
- **الوصف**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر المصاب**:
```java
addJavascriptInterface
```
- **كيفية إغلاق الثغرة**: Validate loaded URLs against a strict domain allowlist and minimize @JavascriptInterface surface.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 107. [متوسط] WebView JavaScript / Bridge API Usage in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes3.dex.summary.java`
- **السطر والموقع**: السطر **28** (DEX WebView API Symbol)
- **التصنيف**: CWE-749 · CVSS 6.5
- **الوصف**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر المصاب**:
```java
setJavaScriptEnabled
```
- **كيفية إغلاق الثغرة**: Validate loaded URLs against a strict domain allowlist and minimize @JavascriptInterface surface.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 108. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes.dex.summary.java`
- **السطر والموقع**: السطر **53** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
DELETE from friend where account='
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 109. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes.dex.summary.java`
- **السطر والموقع**: السطر **95** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
SELECT * FROM friend where flag!='0' and alias like
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 110. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes.dex.summary.java`
- **السطر والموقع**: السطر **105** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
SELECT account FROM friend where alias='
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 111. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes.dex.summary.java`
- **السطر والموقع**: السطر **125** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
UPDATE friend SET flag='0',beflag='0' where account='
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 112. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes.dex.summary.java`
- **السطر والموقع**: السطر **126** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
UPDATE friend SET flag='0',beflag='0',alias='' where account='
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 113. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes3.dex.summary.java`
- **السطر والموقع**: السطر **46** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
DELETE FROM delete_message_record WHERE session_id='
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 114. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes3.dex.summary.java`
- **السطر والموقع**: السطر **48** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
DELETE FROM lstmsg where uid = '
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 115. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes3.dex.summary.java`
- **السطر والموقع**: السطر **49** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
DELETE FROM msg_pin WHERE session_id='
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 116. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes3.dex.summary.java`
- **السطر والموقع**: السطر **50** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
DELETE FROM msg_pin WHERE uuid='
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 117. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes3.dex.summary.java`
- **السطر والموقع**: السطر **56** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
DELETE FROM quick_comment where uuid='
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 118. [متوسط] Broad Storage Path Exposed in FileProvider
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/xml/ps_file_paths.xml`
- **السطر والموقع**: السطر **4** (file_paths.xml)
- **التصنيف**: CWE-732 · CVSS 6.1
- **الوصف**: Sharing root or broad external storage via FileProvider can expose unintended files.
- **السطر المصاب**:
```java
<external-path name="camera_photos" path="" />
```
- **كيفية إغلاق الثغرة**: Scope paths to dedicated subdirectories inside <files-path> or <cache-path>.
- **مثال الإصلاح الآمن**:
```kotlin
<files-path name="shared_exports" path="exports/" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/732.html

---

## 119. [متوسط] Broad Storage Path Exposed in FileProvider
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/xml/ps_file_paths.xml`
- **السطر والموقع**: السطر **5** (file_paths.xml)
- **التصنيف**: CWE-732 · CVSS 6.1
- **الوصف**: Sharing root or broad external storage via FileProvider can expose unintended files.
- **السطر المصاب**:
```java
<root-path name="camera_photos" path="" />
```
- **كيفية إغلاق الثغرة**: Scope paths to dedicated subdirectories inside <files-path> or <cache-path>.
- **مثال الإصلاح الآمن**:
```kotlin
<files-path name="shared_exports" path="exports/" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/732.html

---

## 120. [متوسط] Broad Storage Path Exposed in FileProvider
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/xml/util_code_provider_paths.xml`
- **السطر والموقع**: السطر **3** (file_paths.xml)
- **التصنيف**: CWE-732 · CVSS 6.1
- **الوصف**: Sharing root or broad external storage via FileProvider can expose unintended files.
- **السطر المصاب**:
```java
<root-path name="root" path="" />
```
- **كيفية إغلاق الثغرة**: Scope paths to dedicated subdirectories inside <files-path> or <cache-path>.
- **مثال الإصلاح الآمن**:
```kotlin
<files-path name="shared_exports" path="exports/" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/732.html

---

## 121. [متوسط] Broad Storage Path Exposed in FileProvider
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/xml/util_code_provider_paths.xml`
- **السطر والموقع**: السطر **6** (file_paths.xml)
- **التصنيف**: CWE-732 · CVSS 6.1
- **الوصف**: Sharing root or broad external storage via FileProvider can expose unintended files.
- **السطر المصاب**:
```java
<external-path name="external_path" path="." />
```
- **كيفية إغلاق الثغرة**: Scope paths to dedicated subdirectories inside <files-path> or <cache-path>.
- **مثال الإصلاح الآمن**:
```kotlin
<files-path name="shared_exports" path="exports/" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/732.html

---

## 122. [متوسط] Broad Storage Path Exposed in FileProvider
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/xml/util_code_provider_paths.xml`
- **السطر والموقع**: السطر **7** (file_paths.xml)
- **التصنيف**: CWE-732 · CVSS 6.1
- **الوصف**: Sharing root or broad external storage via FileProvider can expose unintended files.
- **السطر المصاب**:
```java
<external-files-path name="external_files_path" path="." />
```
- **كيفية إغلاق الثغرة**: Scope paths to dedicated subdirectories inside <files-path> or <cache-path>.
- **مثال الإصلاح الآمن**:
```kotlin
<files-path name="shared_exports" path="exports/" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/732.html

---

## 123. [متوسط] Unencrypted HTTP Endpoint URL
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **10** (Network URL)
- **التصنيف**: CWE-319 · CVSS 5.9
- **الوصف**: Communicating over unencrypted HTTP exposes payloads and tokens to interception.
- **السطر المصاب**:
```java
ELF_HTTP_URL[libMicrosoft.CognitiveServices.Speech.core.so]: http://https
```
- **كيفية إغلاق الثغرة**: Migrate endpoint to HTTPS with valid TLS certificate verification.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: http://api.example.com
// After:  https://api.example.com
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 124. [متوسط] Unencrypted HTTP Endpoint URL
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **28** (Network URL)
- **التصنيف**: CWE-319 · CVSS 5.9
- **الوصف**: Communicating over unencrypted HTTP exposes payloads and tokens to interception.
- **السطر المصاب**:
```java
ELF_HTTP_URL[libbytertc_ffmpeg_audio_extension.so]: http://www.winimage.com/zLibDll
```
- **كيفية إغلاق الثغرة**: Migrate endpoint to HTTPS with valid TLS certificate verification.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: http://api.example.com
// After:  https://api.example.com
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 125. [متوسط] Unencrypted HTTP Endpoint URL
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **50** (Network URL)
- **التصنيف**: CWE-319 · CVSS 5.9
- **الوصف**: Communicating over unencrypted HTTP exposes payloads and tokens to interception.
- **السطر المصاب**:
```java
ELF_HTTP_URL[libvolcenginertc.so]: http://www.google.com/support/talk/bin/request.py
```
- **كيفية إغلاق الثغرة**: Migrate endpoint to HTTPS with valid TLS certificate verification.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: http://api.example.com
// After:  https://api.example.com
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 126. [متوسط] Unencrypted HTTP Endpoint URL
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **51** (Network URL)
- **التصنيف**: CWE-319 · CVSS 5.9
- **الوصف**: Communicating over unencrypted HTTP exposes payloads and tokens to interception.
- **السطر المصاب**:
```java
ELF_HTTP_URL[libvolcenginertc.so]: http://www.webrtc.org/experiments/rtp-hdrext/abs-send-time
```
- **كيفية إغلاق الثغرة**: Migrate endpoint to HTTPS with valid TLS certificate verification.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: http://api.example.com
// After:  https://api.example.com
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 127. [متوسط] Unencrypted HTTP Endpoint URL
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **52** (Network URL)
- **التصنيف**: CWE-319 · CVSS 5.9
- **الوصف**: Communicating over unencrypted HTTP exposes payloads and tokens to interception.
- **السطر المصاب**:
```java
ELF_HTTP_URL[libvolcenginertc.so]: http://www.webrtc.org/experiments/rtp-hdrext/decoding-timestamp
```
- **كيفية إغلاق الثغرة**: Migrate endpoint to HTTPS with valid TLS certificate verification.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: http://api.example.com
// After:  https://api.example.com
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 128. [متوسط] Unencrypted HTTP Endpoint URL
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **53** (Network URL)
- **التصنيف**: CWE-319 · CVSS 5.9
- **الوصف**: Communicating over unencrypted HTTP exposes payloads and tokens to interception.
- **السطر المصاب**:
```java
ELF_HTTP_URL[libvolcenginertc.so]: http://www.ietf.org/id/draft-holmer-rmcat-transport-wide-cc-extensions-01
```
- **كيفية إغلاق الثغرة**: Migrate endpoint to HTTPS with valid TLS certificate verification.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: http://api.example.com
// After:  https://api.example.com
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 129. [متوسط] Unencrypted HTTP Endpoint URL
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **54** (Network URL)
- **التصنيف**: CWE-319 · CVSS 5.9
- **الوصف**: Communicating over unencrypted HTTP exposes payloads and tokens to interception.
- **السطر المصاب**:
```java
ELF_HTTP_URL[libvolcenginertc.so]: http://www.webrtc.org/experiments/rtp-hdrext/playout-delay
```
- **كيفية إغلاق الثغرة**: Migrate endpoint to HTTPS with valid TLS certificate verification.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: http://api.example.com
// After:  https://api.example.com
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 130. [متوسط] Unencrypted HTTP Endpoint URL
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **55** (Network URL)
- **التصنيف**: CWE-319 · CVSS 5.9
- **الوصف**: Communicating over unencrypted HTTP exposes payloads and tokens to interception.
- **السطر المصاب**:
```java
ELF_HTTP_URL[libvolcenginertc.so]: http://www.webrtc.org/experiments/rtp-hdrext/video-content-type
```
- **كيفية إغلاق الثغرة**: Migrate endpoint to HTTPS with valid TLS certificate verification.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: http://api.example.com
// After:  https://api.example.com
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 131. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/showroom/services/WsService.java`
- **السطر والموقع**: السطر **12** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 132. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/showroom/services/WsService.java`
- **السطر والموقع**: السطر **114** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
this.ihpsofjb = new Random();
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 133. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/showroom/services/WsService.java`
- **السطر والموقع**: السطر **141** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
vmkneqpoVar.vmkneqpo("traceId", Build.BRAND + Build.MODEL + System.currentTimeMillis() + new Random().nextLong());
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 134. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/services/WsService.java`
- **السطر والموقع**: السطر **13** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 135. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/services/WsService.java`
- **السطر والموقع**: السطر **76** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
this.cdhnwfbx = new Random();
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 136. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/voiceroom/services/WsService.java`
- **السطر والموقع**: السطر **108** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
vmkneqpoVar.vmkneqpo("traceId", Build.BRAND + Build.MODEL + System.currentTimeMillis() + new Random().nextLong());
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 137. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-g-m-part2.java.txt`
- **السطر والموقع**: السطر **5896** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 138. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-g-m-part2.java.txt`
- **السطر والموقع**: السطر **6036** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
Random random = new Random();
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 139. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-g-m-part13.java.txt`
- **السطر والموقع**: السطر **3617** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 140. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part4.java.txt`
- **السطر والموقع**: السطر **8395** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 141. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-n-s-part4.java.txt`
- **السطر والموقع**: السطر **8424** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
public final Random f١٢٤٢٢irdyhqob = new Random();
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 142. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-t-y-part2.java.txt`
- **السطر والموقع**: السطر **56** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 143. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-t-y-part2.java.txt`
- **السطر والموقع**: السطر **163** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
long jNextLong = new Random().nextLong();
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 144. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-t-y-part2.java.txt`
- **السطر والموقع**: السطر **979** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
long jNextLong = new Random().nextLong();
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 145. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-10.java.txt`
- **السطر والموقع**: السطر **935** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 146. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-10.java.txt`
- **السطر والموقع**: السطر **955** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
public final Random vmkneqpo = new Random();
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 147. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-10.java.txt`
- **السطر والموقع**: السطر **1008** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
Random random = new Random();
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 148. [متوسط] Unencrypted HTTP Endpoint URL
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-16.java.txt`
- **السطر والموقع**: السطر **3618** (Network URL)
- **التصنيف**: CWE-319 · CVSS 5.9
- **الوصف**: Communicating over unencrypted HTTP exposes payloads and tokens to interception.
- **السطر المصاب**:
```java
serverAddresses.nosUploadLbs = "http://wannos.127.net/lbs";
```
- **كيفية إغلاق الثغرة**: Migrate endpoint to HTTPS with valid TLS certificate verification.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: http://api.example.com
// After:  https://api.example.com
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 149. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-24.java.txt`
- **السطر والموقع**: السطر **3029** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 150. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-24.java.txt`
- **السطر والموقع**: السطر **3356** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
return new RealWebSocket(TaskRunner.INSTANCE, akwqpsfxVar, irayejluVar, new Random(), neqsfbltVar.iramdesf, (WebSocketExtensions) null, neqsfbltVar.idynwqps);
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 151. [متوسط] Unencrypted HTTP Endpoint URL
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes2.dex.summary.java`
- **السطر والموقع**: السطر **21** (Network URL)
- **التصنيف**: CWE-319 · CVSS 5.9
- **الوصف**: Communicating over unencrypted HTTP exposes payloads and tokens to interception.
- **السطر المصاب**:
```java
http://10.0.2.2:20005
```
- **كيفية إغلاق الثغرة**: Migrate endpoint to HTTPS with valid TLS certificate verification.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: http://api.example.com
// After:  https://api.example.com
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 152. [متوسط] Unencrypted HTTP Endpoint URL
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes2.dex.summary.java`
- **السطر والموقع**: السطر **22** (Network URL)
- **التصنيف**: CWE-319 · CVSS 5.9
- **الوصف**: Communicating over unencrypted HTTP exposes payloads and tokens to interception.
- **السطر المصاب**:
```java
http://acs.amazonaws.com/groups/global/AllUsers
```
- **كيفية إغلاق الثغرة**: Migrate endpoint to HTTPS with valid TLS certificate verification.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: http://api.example.com
// After:  https://api.example.com
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 153. [متوسط] Unencrypted HTTP Endpoint URL
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes2.dex.summary.java`
- **السطر والموقع**: السطر **23** (Network URL)
- **التصنيف**: CWE-319 · CVSS 5.9
- **الوصف**: Communicating over unencrypted HTTP exposes payloads and tokens to interception.
- **السطر المصاب**:
```java
http://acs.amazonaws.com/groups/global/AuthenticatedUsers
```
- **كيفية إغلاق الثغرة**: Migrate endpoint to HTTPS with valid TLS certificate verification.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: http://api.example.com
// After:  https://api.example.com
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 154. [متوسط] Unencrypted HTTP Endpoint URL
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes2.dex.summary.java`
- **السطر والموقع**: السطر **24** (Network URL)
- **التصنيف**: CWE-319 · CVSS 5.9
- **الوصف**: Communicating over unencrypted HTTP exposes payloads and tokens to interception.
- **السطر المصاب**:
```java
http://acs.amazonaws.com/groups/s3/LogDelivery
```
- **كيفية إغلاق الثغرة**: Migrate endpoint to HTTPS with valid TLS certificate verification.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: http://api.example.com
// After:  https://api.example.com
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 155. [متوسط] Unencrypted HTTP Endpoint URL
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes2.dex.summary.java`
- **السطر والموقع**: السطر **25** (Network URL)
- **التصنيف**: CWE-319 · CVSS 5.9
- **الوصف**: Communicating over unencrypted HTTP exposes payloads and tokens to interception.
- **السطر المصاب**:
```java
http://s3.amazonaws.com/doc/2006-03-01/
```
- **كيفية إغلاق الثغرة**: Migrate endpoint to HTTPS with valid TLS certificate verification.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: http://api.example.com
// After:  https://api.example.com
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 156. [متوسط] Unencrypted HTTP Endpoint URL
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes3.dex.summary.java`
- **السطر والموقع**: السطر **20** (Network URL)
- **التصنيف**: CWE-319 · CVSS 5.9
- **الوصف**: Communicating over unencrypted HTTP exposes payloads and tokens to interception.
- **السطر المصاب**:
```java
http://wannos.127.net/lbs
```
- **كيفية إغلاق الثغرة**: Migrate endpoint to HTTPS with valid TLS certificate verification.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: http://api.example.com
// After:  https://api.example.com
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 157. [متوسط] Application Backup Enabled (allowBackup)
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **75** (<application> / backup rules)
- **التصنيف**: CWE-921 · CVSS 5.5
- **الوصف**: Enables extracting private app data via adb backup or unrestricted cloud backups.
- **السطر المصاب**:
```java
<application android:name="com.pairip.application.Application" android:theme="@style/AppTheme" android:label="waaw" android:icon="@mipmap/ic_launcher" android:allowBackup="true" android:supportsRtl="true" android:extract
```
- **كيفية إغلاق الثغرة**: Set android:allowBackup="false" and exclude sensitive databases/prefs in dataExtractionRules.
- **مثال الإصلاح الآمن**:
```kotlin
// After:
<application android:allowBackup="false" android:dataExtractionRules="@xml/data_extraction_rules" ... />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/921.html

---

## 158. [متوسط] Legacy Cipher Literal (DES / RC4) in DEX Bytecode (Verify Context)
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes.dex.summary.java`
- **السطر والموقع**: السطر **10** (DEX Cipher String Pool)
- **التصنيف**: CWE-327 · CVSS 5.3
- **الوصف**: DEX string pool contains legacy cipher names (DES, 3DES, or RC4).
- **السطر المصاب**:
```java
RC4
```
- **كيفية إغلاق الثغرة**: Verify DES/RC4 is not used to encrypt sensitive data; prefer AES/GCM/NoPadding.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 159. [متوسط] WebView File Access API Referenced in DEX (Verify false Is Enforced)
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes.dex.summary.java`
- **السطر والموقع**: السطر **26** (DEX WebSettings Symbol)
- **التصنيف**: CWE-200 · CVSS 5.3
- **الوصف**: DEX bytecode references WebSettings file-access methods. Confirm all WebView instances enforce false.
- **السطر المصاب**:
```java
setAllowFileAccess
```
- **كيفية إغلاق الثغرة**: Set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.allowFileAccess = false
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 160. [متوسط] WebView File Access API Referenced in DEX (Verify false Is Enforced)
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes2.dex.summary.java`
- **السطر والموقع**: السطر **30** (DEX WebSettings Symbol)
- **التصنيف**: CWE-200 · CVSS 5.3
- **الوصف**: DEX bytecode references WebSettings file-access methods. Confirm all WebView instances enforce false.
- **السطر المصاب**:
```java
setAllowFileAccess
```
- **كيفية إغلاق الثغرة**: Set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.allowFileAccess = false
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 161. [متوسط] Legacy Cipher Literal (DES / RC4) in DEX Bytecode (Verify Context)
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes3.dex.summary.java`
- **السطر والموقع**: السطر **7** (DEX Cipher String Pool)
- **التصنيف**: CWE-327 · CVSS 5.3
- **الوصف**: DEX string pool contains legacy cipher names (DES, 3DES, or RC4).
- **السطر المصاب**:
```java
DES
```
- **كيفية إغلاق الثغرة**: Verify DES/RC4 is not used to encrypt sensitive data; prefer AES/GCM/NoPadding.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 162. [متوسط] Legacy Cipher Literal (DES / RC4) in DEX Bytecode (Verify Context)
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes3.dex.summary.java`
- **السطر والموقع**: السطر **10** (DEX Cipher String Pool)
- **التصنيف**: CWE-327 · CVSS 5.3
- **الوصف**: DEX string pool contains legacy cipher names (DES, 3DES, or RC4).
- **السطر المصاب**:
```java
RC4
```
- **كيفية إغلاق الثغرة**: Verify DES/RC4 is not used to encrypt sensitive data; prefer AES/GCM/NoPadding.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 163. [متوسط] WebView File Access API Referenced in DEX (Verify false Is Enforced)
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes3.dex.summary.java`
- **السطر والموقع**: السطر **25** (DEX WebSettings Symbol)
- **التصنيف**: CWE-200 · CVSS 5.3
- **الوصف**: DEX bytecode references WebSettings file-access methods. Confirm all WebView instances enforce false.
- **السطر المصاب**:
```java
setAllowFileAccess
```
- **كيفية إغلاق الثغرة**: Set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.allowFileAccess = false
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 164. [منخفض] ProcessBuilder Class Reference in DEX (Verify No Untrusted Shell Input)
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes.dex.summary.java`
- **السطر والموقع**: السطر **8** (DEX Bytecode Type Reference)
- **التصنيف**: CWE-78 · CVSS 3.8
- **الوصف**: DEX type pool references java.lang.ProcessBuilder. Confirm no user input is passed to commands.
- **السطر المصاب**:
```java
Ljava/lang/ProcessBuilder;
```
- **كيفية إغلاق الثغرة**: Audit ProcessBuilder call sites in decompiled classes.
- **مثال الإصلاح الآمن**:
```kotlin
// Use fixed allowlisted commands only.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/78.html

---

## 165. [منخفض] Native ELF Shared Library Missing Stack Canary (__stack_chk_fail)
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **26** (Native Shared Library (.so))
- **التصنيف**: CWE-120 · CVSS 3.7
- **الوصف**: No __stack_chk_fail protector symbol was found in this native .so library.
- **السطر المصاب**:
```java
ELF_NO_CANARY: lib/arm64-v8a/libbytertc_fdk-aac_extension.so (No __stack_chk_fail stack protector symbol detected)
```
- **كيفية إغلاق الثغرة**: Add -fstack-protector-strong and -D_FORTIFY_SOURCE=2 to C/C++ compiler flags.
- **مثال الإصلاح الآمن**:
```kotlin
target_compile_options(native-lib PRIVATE "-fstack-protector-strong")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/120.html

---

## 166. [منخفض] Native ELF Shared Library Missing Stack Canary (__stack_chk_fail)
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **36** (Native Shared Library (.so))
- **التصنيف**: CWE-120 · CVSS 3.7
- **الوصف**: No __stack_chk_fail protector symbol was found in this native .so library.
- **السطر المصاب**:
```java
ELF_NO_CANARY: lib/arm64-v8a/libc++_shared.so (No __stack_chk_fail stack protector symbol detected)
```
- **كيفية إغلاق الثغرة**: Add -fstack-protector-strong and -D_FORTIFY_SOURCE=2 to C/C++ compiler flags.
- **مثال الإصلاح الآمن**:
```kotlin
target_compile_options(native-lib PRIVATE "-fstack-protector-strong")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/120.html

---

## 167. [منخفض] Raw SQLite Execution APIs Present in DEX (Audit Binding Usage)
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes.dex.summary.java`
- **السطر والموقع**: السطر **152** (DEX SQLite API Symbol)
- **التصنيف**: CWE-89 · CVSS 3.5
- **الوصف**: DEX bytecode references SQLiteDatabase.rawQuery or execSQL. Verify callers use bound arguments rather than concatenated user input.
- **السطر المصاب**:
```java
execSQL
```
- **كيفية إغلاق الثغرة**: Ensure all rawQuery/execSQL callers pass bound arguments via selectionArgs (?).
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM table WHERE col=?", arrayOf(arg))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 168. [منخفض] Raw SQLite Execution APIs Present in DEX (Audit Binding Usage)
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes2.dex.summary.java`
- **السطر والموقع**: السطر **223** (DEX SQLite API Symbol)
- **التصنيف**: CWE-89 · CVSS 3.5
- **الوصف**: DEX bytecode references SQLiteDatabase.rawQuery or execSQL. Verify callers use bound arguments rather than concatenated user input.
- **السطر المصاب**:
```java
execSQL
```
- **كيفية إغلاق الثغرة**: Ensure all rawQuery/execSQL callers pass bound arguments via selectionArgs (?).
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM table WHERE col=?", arrayOf(arg))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 169. [منخفض] Raw SQLite Execution APIs Present in DEX (Audit Binding Usage)
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes3.dex.summary.java`
- **السطر والموقع**: السطر **260** (DEX SQLite API Symbol)
- **التصنيف**: CWE-89 · CVSS 3.5
- **الوصف**: DEX bytecode references SQLiteDatabase.rawQuery or execSQL. Verify callers use bound arguments rather than concatenated user input.
- **السطر المصاب**:
```java
execSQL
```
- **كيفية إغلاق الثغرة**: Ensure all rawQuery/execSQL callers pass bound arguments via selectionArgs (?).
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM table WHERE col=?", arrayOf(arg))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 170. [منخفض] Broad External Storage Permission Requested
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **18** (<uses-permission>)
- **التصنيف**: CWE-276 · CVSS 3.3
- **الوصف**: External storage is shared across older Android versions.
- **السطر المصاب**:
```java
<uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE" android:maxSdkVersion="32" />
```
- **كيفية إغلاق الثغرة**: Use Scoped Storage (SAF / MediaStore) and app-private internal directories.
- **مثال الإصلاح الآمن**:
```kotlin
// Prefer OpenDocumentTree / CreateDocument SAF contracts instead of legacy storage permissions.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/276.html

---

## 171. [منخفض] Broad External Storage Permission Requested
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **19** (<uses-permission>)
- **التصنيف**: CWE-276 · CVSS 3.3
- **الوصف**: External storage is shared across older Android versions.
- **السطر المصاب**:
```java
<uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE" android:maxSdkVersion="28" />
```
- **كيفية إغلاق الثغرة**: Use Scoped Storage (SAF / MediaStore) and app-private internal directories.
- **مثال الإصلاح الآمن**:
```kotlin
// Prefer OpenDocumentTree / CreateDocument SAF contracts instead of legacy storage permissions.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/276.html

---

## 172. [منخفض] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes.dex.summary.java`
- **السطر والموقع**: السطر **9** (DEX Digest Literal)
- **التصنيف**: CWE-328 · CVSS 3.1
- **الوصف**: DEX bytecode contains MD5 or SHA-1 literals. Ensure they are not used for passwords, tokens, or signatures.
- **السطر المصاب**:
```java
MD5
```
- **كيفية إغلاق الثغرة**: Migrate security-critical digests to SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/328.html

---

## 173. [منخفض] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes.dex.summary.java`
- **السطر والموقع**: السطر **11** (DEX Digest Literal)
- **التصنيف**: CWE-328 · CVSS 3.1
- **الوصف**: DEX bytecode contains MD5 or SHA-1 literals. Ensure they are not used for passwords, tokens, or signatures.
- **السطر المصاب**:
```java
SHA-1
```
- **كيفية إغلاق الثغرة**: Migrate security-critical digests to SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/328.html

---

## 174. [منخفض] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes2.dex.summary.java`
- **السطر والموقع**: السطر **9** (DEX Digest Literal)
- **التصنيف**: CWE-328 · CVSS 3.1
- **الوصف**: DEX bytecode contains MD5 or SHA-1 literals. Ensure they are not used for passwords, tokens, or signatures.
- **السطر المصاب**:
```java
MD5
```
- **كيفية إغلاق الثغرة**: Migrate security-critical digests to SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/328.html

---

## 175. [منخفض] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes2.dex.summary.java`
- **السطر والموقع**: السطر **14** (DEX Digest Literal)
- **التصنيف**: CWE-328 · CVSS 3.1
- **الوصف**: DEX bytecode contains MD5 or SHA-1 literals. Ensure they are not used for passwords, tokens, or signatures.
- **السطر المصاب**:
```java
SHA-1
```
- **كيفية إغلاق الثغرة**: Migrate security-critical digests to SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/328.html

---

## 176. [منخفض] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes3.dex.summary.java`
- **السطر والموقع**: السطر **9** (DEX Digest Literal)
- **التصنيف**: CWE-328 · CVSS 3.1
- **الوصف**: DEX bytecode contains MD5 or SHA-1 literals. Ensure they are not used for passwords, tokens, or signatures.
- **السطر المصاب**:
```java
MD5
```
- **كيفية إغلاق الثغرة**: Migrate security-critical digests to SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/328.html

---

## 177. [منخفض] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.bufallobill.pikatburungributmerdu/classes3.dex.summary.java`
- **السطر والموقع**: السطر **11** (DEX Digest Literal)
- **التصنيف**: CWE-328 · CVSS 3.1
- **الوصف**: DEX bytecode contains MD5 or SHA-1 literals. Ensure they are not used for passwords, tokens, or signatures.
- **السطر المصاب**:
```java
SHA-1
```
- **كيفية إغلاق الثغرة**: Migrate security-critical digests to SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/328.html

---

## 178. [منخفض] Public Google/Firebase Client API Key Bundled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/values/strings.xml`
- **السطر والموقع**: السطر **532** (strings.xml / Google Config)
- **التصنيف**: CWE-798 · CVSS 2.6
- **الوصف**: Google API client key is public by design but should be restricted to package + SHA-1 in Cloud Console.
- **السطر المصاب**:
```java
<string name="google_api_key">AIzaSyArAZPW9DUro9D6pTqF_5FkxMo8MRmHZwo</string>
```
- **كيفية إغلاق الثغرة**: Restrict the API key in Google Cloud Console to your exact package name and release SHA-1.
- **مثال الإصلاح الآمن**:
```kotlin
// Google Cloud Console -> Credentials -> Android key restrictions (Package + SHA-1)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 179. [منخفض] Public Google/Firebase Client API Key Bundled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/values/strings.xml`
- **السطر والموقع**: السطر **534** (strings.xml / Google Config)
- **التصنيف**: CWE-798 · CVSS 2.6
- **الوصف**: Google API client key is public by design but should be restricted to package + SHA-1 in Cloud Console.
- **السطر المصاب**:
```java
<string name="google_crash_reporting_api_key">AIzaSyArAZPW9DUro9D6pTqF_5FkxMo8MRmHZwo</string>
```
- **كيفية إغلاق الثغرة**: Restrict the API key in Google Cloud Console to your exact package name and release SHA-1.
- **مثال الإصلاح الآمن**:
```kotlin
// Google Cloud Console -> Credentials -> Android key restrictions (Package + SHA-1)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

