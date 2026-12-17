> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`3,001` classes, `20,575` methods, `0` native libs)

# `com.miui.phrase`

> **Category**: `miui_core` | **Partition**: `product` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Phrase functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.miui.phrase`
- **Application UID / AppID**: `10180`
- **Installation Path**: `/product/app/MIUIFrequentPhrase/MIUIFrequentPhrase.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `4.0.9` (`10109`)
- **SDK Compatibility**: Min SDK `26` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP KILL_AFTER_RESTORE ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`
- **Declared Queries (Android 11+ Package Visibility)**: `com.miuix.editor`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `1` | `Exported/Internal UI` |
| **Services** | `2` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `3` | `System Event Listeners` |
| **Content Providers** | `4` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .CtaActivity
```

### Background & IPC Services
```
- .PhraseService
- com.miui.cloudsync.PhraseSyncService
```

### Broadcast Receivers
```
- androidx.profileinstaller.ProfileInstallReceiver
- com.miui.cloudsync.AccountChangedReceiver
- com.miui.cloudsync.PushReceiver
```

### Content Providers
```
- androidx.startup.InitializationProvider
- com.miui.provider.FileExplorerFileProvider
- com.miui.provider.InputProvider
- com.miui.provider.PhraseProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `miui.permission.PHRASE` | `signature|privileged` |
| `com.miui.phrase.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Install Permissions
```
- android.permission.WRITE_SETTINGS: granted=true
- android.permission.MANAGE_EXTERNAL_STORAGE: granted=true
- android.permission.SYSTEM_ALERT_WINDOW: granted=true
- android.permission.INTERNAL_SYSTEM_WINDOW: granted=true
- android.permission.WRITE_SYNC_SETTINGS: granted=true
- android.permission.INTERNET: granted=true
- android.permission.WRITE_SECURE_SETTINGS: granted=true
- com.miui.securitycenter.permission.SYSTEM_PERMISSION_DECLARE: granted=true
- com.xiaomi.permission.CLOUD_MANAGER: granted=true
- android.permission.READ_SYNC_STATS: granted=true
- android.permission.READ_SYNC_SETTINGS: granted=true
- com.xiaomi.permission.SYNC_TAG_DATA: granted=true
- android.permission.VIBRATE: granted=true
- android.permission.READ_CLIPBOARD_IN_BACKGROUND: granted=true
- com.miui.cloudserive.permission.USE_KEYCHAIN: granted=true
... and 2 more install permissions.
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `org.apache.http.legacy`
- **Library File Dependencies**: `/system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk`, `/system/framework/org.apache.http.legacy.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.miui.phrase
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.miui.phrase
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/app/MIUIFrequentPhrase/MIUIFrequentPhrase.apk .` and decompile using `jadx -d out com.miui.phrase.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.phrase` or shared UID `10180`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s phrase:V`
