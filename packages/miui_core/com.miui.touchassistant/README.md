> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`3,204` classes, `25,543` methods, `0` native libs)

# `com.miui.touchassistant`

> **Category**: `miui_core` | **Partition**: `data` | **Target SDK**: `35` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Touchassistant functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.miui.touchassistant`
- **Application UID / AppID**: `1000`
- **Shared User Setting**: `SharedUserSetting{983d5fb android.uid.system/1000}`
- **Installation Path**: `/data/app/~~Xly1p8K-QqtpfymIPyae9Q==/com.miui.touchassistant-lioa9ZhUK33GkUVGUqGhNQ==/base.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `15.4.0.1.0` (`154000010`)
- **SDK Compatibility**: Min SDK `28` / Target SDK `35` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP KILL_AFTER_RESTORE ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `2` | `Exported/Internal UI` |
| **Services** | `2` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `1` | `System Event Listeners` |
| **Content Providers** | `2` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .EntryPickerActivity
- .MainActivity
```

### Background & IPC Services
```
- .CoreService
- .cloudbackup.TACloudBackupService
```

### Broadcast Receivers
```
- .receiver.BootReceiver
```

### Content Providers
```
- .SecSettingsSearchProvider
- .settings.AssistantProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.miui.touchassistant.permission.RESTORE_DATA` | `signature` |

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system_ext/framework/gson.jar`, `/system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.miui.touchassistant
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.miui.touchassistant
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~Xly1p8K-QqtpfymIPyae9Q==/com.miui.touchassistant-lioa9ZhUK33GkUVGUqGhNQ==/base.apk .` and decompile using `jadx -d out com.miui.touchassistant.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.touchassistant` or shared UID `1000`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s touchassistant:V`
