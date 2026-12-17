> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`305` classes, `1,951` methods, `0` native libs)

# `com.xiaomi.micloud.sdk`

> **Category**: `miui_core` | **Partition**: `system_ext` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Sdk functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.xiaomi.micloud.sdk`
- **Application UID / AppID**: `10226`
- **Installation Path**: `/system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `2.0.0.0` (`20`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVILEGED SYSTEM_EXT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `0` | `None` |
| **Content Providers** | `1` | `IPC Data/Authority Endpoints` |

### Content Providers
```
- com.xiaomi.micloudsdk.provider.MiCloudSettingsProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.xiaomi.permission.CLOUD_MANAGER` | `signature|privileged` |
| `com.miui.cloudservice.permission.FIND_DEVICE` | `signature` |

## 5. Shared Libraries & Native Linkage

- **Library File Dependencies**: `/system_ext/app/miuisystem/miuisystem.apk`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.xiaomi.micloud.sdk
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.xiaomi.micloud.sdk
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk .` and decompile using `jadx -d out com.xiaomi.micloud.sdk.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.xiaomi.micloud.sdk` or shared UID `10226`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s sdk:V`
