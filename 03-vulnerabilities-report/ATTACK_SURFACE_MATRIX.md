# Attack Surface & ADB Verification Matrix — com.bufallobill.pikatburungributmerdu

- **Exported Non-Launcher Components**: 4
- **Unprotected (Missing android:permission)**: 1
- **Custom Deep-Link URIs**: 2
- **WebView JS Bridges**: 1

## 1. Exported Component Surface Table
| Risk | Type | Component | Permission | Deep Links / Actions |
| --- | --- | --- | --- | --- |
| HIGH | `activity` | `com.facebook.CustomTabActivity` | `(none)` | `com.moyu.amar.fblogin://*/`, `fbconnect://cct.com.bufallobill.pikatburungributmerdu/` |
| LOW | `service` | `com.google.android.gms.auth.api.signin.RevocationBoundService` | `com.google.android.gms.auth.api.signin.permission.REVOCATION_NOTIFICATION` | - |
| LOW | `receiver` | `com.google.firebase.iid.FirebaseInstanceIdReceiver` | `com.google.android.c2dm.permission.SEND` | `com.google.android.c2dm.intent.RECEIVE` |
| LOW | `receiver` | `androidx.profileinstaller.ProfileInstallReceiver` | `android.permission.DUMP` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE` |

## 2. Ready-to-Run ADB Verification Commands
### 1. [HIGH] `activity` — `com.facebook.CustomTabActivity`
- **Permission**: `(none)`
```bash
adb shell am start -W -a android.intent.action.VIEW -d "com.moyu.amar.fblogin://test/" "com.bufallobill.pikatburungributmerdu"
```

### 2. [LOW] `service` — `com.google.android.gms.auth.api.signin.RevocationBoundService`
- **Permission**: `com.google.android.gms.auth.api.signin.permission.REVOCATION_NOTIFICATION`
```bash
adb shell am startservice -n "com.bufallobill.pikatburungributmerdu/com.google.android.gms.auth.api.signin.RevocationBoundService"
```

### 3. [LOW] `receiver` — `com.google.firebase.iid.FirebaseInstanceIdReceiver`
- **Permission**: `com.google.android.c2dm.permission.SEND`
```bash
adb shell am broadcast -n "com.bufallobill.pikatburungributmerdu/com.google.firebase.iid.FirebaseInstanceIdReceiver" -a "com.google.android.c2dm.intent.RECEIVE"
```

### 4. [LOW] `receiver` — `androidx.profileinstaller.ProfileInstallReceiver`
- **Permission**: `android.permission.DUMP`
```bash
adb shell am broadcast -n "com.bufallobill.pikatburungributmerdu/androidx.profileinstaller.ProfileInstallReceiver" -a "androidx.profileinstaller.action.INSTALL_PROFILE"
```

## 3. Exposed WebView `@JavascriptInterface` Bridges
- `com/example/common/view/web/WebActivity.java`: `window.CuteeBridge` -> `this`
