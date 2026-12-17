> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`2,757` classes, `20,354` methods, `0` native libs)

# `com.google.android.gsf`

> **Category**: `google_services` | **Partition**: `system_ext` | **Target SDK**: `34` | **Debloat Rating**: `RISKY_ADVANCED_ONLY`

## 1. Overview

Google Mobile Services client/service supporting Gsf integration on Android 14.

- **Package Identifier**: `com.google.android.gsf`
- **Application UID / AppID**: `10144`
- **Shared User Setting**: `SharedUserSetting{8949b67 com.google.uid.shared/10144}`
- **Installation Path**: `/system_ext/priv-app/GoogleServicesFramework/GoogleServicesFramework.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `14-10347885` (`34`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED SYSTEM_EXT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `1` | `System Event Listeners` |
| **Content Providers** | `5` | `IPC Data/Authority Endpoints` |

### Broadcast Receivers
```
- androidx.profileinstaller.ProfileInstallReceiver
```

### Content Providers
```
- .gservices.GservicesProvider
- .settings.GoogleSettingsProvider
- androidx.startup.InitializationProvider
- com.android.car.ui.core.CarUiInstaller
- com.android.car.ui.core.SearchResultsProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.google.android.googleapps.permission.GOOGLE_AUTH` | `signature` |
| `com.google.android.googleapps.permission.GOOGLE_AUTH.ALL_SERVICES` | `signature` |
| `com.google.android.googleapps.permission.GOOGLE_AUTH.OTHER_SERVICES` | `signature` |
| `com.google.android.googleapps.permission.GOOGLE_AUTH.mail` | `signature` |
| `com.google.android.googleapps.permission.GOOGLE_AUTH.cl` | `signature` |
| `com.google.android.googleapps.permission.GOOGLE_AUTH.android` | `signature` |
| `com.google.android.googleapps.permission.GOOGLE_AUTH.androidsecure` | `signature` |
| `com.google.android.googleapps.permission.GOOGLE_AUTH.sierra` | `signature` |
| `com.google.android.googleapps.permission.GOOGLE_AUTH.sierraqa` | `signature` |
| `com.google.android.googleapps.permission.GOOGLE_AUTH.sierrasandbox` | `signature` |
| `com.google.android.googleapps.permission.GOOGLE_AUTH.youtube` | `signature` |
| `com.google.android.googleapps.permission.GOOGLE_AUTH.YouTubeUser` | `signature` |
| `com.google.android.googleapps.permission.GOOGLE_AUTH.talk` | `signature` |
| `com.google.android.googleapps.permission.GOOGLE_AUTH.ig` | `signature` |
| `com.google.android.googleapps.permission.GOOGLE_AUTH.lh2` | `signature` |
| `com.google.android.googleapps.permission.GOOGLE_AUTH.mobile` | `signature` |
| `com.google.android.googleapps.permission.GOOGLE_AUTH.cp` | `signature` |
| `com.google.android.googleapps.permission.GOOGLE_AUTH.adsense` | `signature` |
| `com.google.android.googleapps.permission.GOOGLE_AUTH.adwords` | `signature` |
| `com.google.android.googleapps.permission.GOOGLE_AUTH.blogger` | `signature` |
| *... and 50 more* | *...* |

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `org.apache.http.legacy`
- **Library File Dependencies**: `/system/framework/org.apache.http.legacy.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `RISKY_ADVANCED_ONLY`
- **Impact Assessment**: Google Mobile Services framework. Removing breaks Play Store and push notifications.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.gsf
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.gsf
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system_ext/priv-app/GoogleServicesFramework/GoogleServicesFramework.apk .` and decompile using `jadx -d out com.google.android.gsf.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.gsf` or shared UID `10144`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s gsf:V`
