> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`2,357` classes, `20,458` methods, `0` native libs)

# `com.android.providers.downloads`

> **Category**: `system_framework` | **Partition**: `system` | **Target SDK**: `33` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Downloads support services.

- **Package Identifier**: `com.android.providers.downloads`
- **Application UID / AppID**: `10092`
- **Shared User Setting**: `SharedUserSetting{d82aed5 android.media/10092}`
- **Installation Path**: `/system/priv-app/DownloadProvider/DownloadProvider.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `22.11.14.106` (`221114106`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `33` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `1` | `System Event Listeners` |
| **Content Providers** | `2` | `IPC Data/Authority Endpoints` |

### Broadcast Receivers
```
- .DownloadReceiver
```

### Content Providers
```
- .DownloadProvider
- .DownloadStorageProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `android.permission.ACCESS_DOWNLOAD_MANAGER` | `signature|privileged` |
| `android.permission.ACCESS_DOWNLOAD_MANAGER_ADVANCED` | `signature|privileged` |
| `android.permission.SEND_DOWNLOAD_COMPLETED_INTENTS` | `signature` |
| `android.permission.DOWNLOAD_CACHE_NON_PURGEABLE` | `signature|privileged` |
| `android.permission.DOWNLOAD_WITHOUT_NOTIFICATION` | `normal` |
| `android.permission.ACCESS_ALL_DOWNLOADS` | `signature` |

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.android.providers.downloads
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.android.providers.downloads
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system/priv-app/DownloadProvider/DownloadProvider.apk .` and decompile using `jadx -d out com.android.providers.downloads.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.providers.downloads` or shared UID `10092`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s downloads:V`
