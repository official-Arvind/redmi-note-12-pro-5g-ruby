> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`1,321` classes, `12,593` methods, `0` native libs)

# `com.miui.vsimcore`

> **Category**: `miui_core` | **Partition**: `system_ext` | **Target SDK**: `35` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Vsimcore functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.miui.vsimcore`
- **Application UID / AppID**: `1001`
- **Shared User Setting**: `SharedUserSetting{7a094f6 android.uid.phone/1001}`
- **Installation Path**: `/system_ext/app/VsimCore/VsimCore.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `1.1.0` (`110`)
- **SDK Compatibility**: Min SDK `24` / Target SDK `35` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE SYSTEM_EXT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `1` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `2` | `System Event Listeners` |
| **Content Providers** | `4` | `IPC Data/Authority Endpoints` |

### Background & IPC Services
```
- .service.AuthQcUIMService
```

### Broadcast Receivers
```
- .AppInstallReceiver
- .ProvisionCompleteReceiver
```

### Content Providers
```
- .provider.ApnProvider
- .provider.SettingProvider
- .provider.VsimModemProvider
- androidx.core.content.FileProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.miui.vsimcore.permission.ONCHIP_DIAG` | `normal` |
| `com.miui.vsimcore.permission.VSIM_MTK_DIAG` | `normal` |
| `com.miui.vsimcore.permission.UIM_REMOTE_CLIENT` | `normal` |

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.qualcomm.qcrilhook`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.miui.vsimcore
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.miui.vsimcore
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system_ext/app/VsimCore/VsimCore.apk .` and decompile using `jadx -d out com.miui.vsimcore.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.vsimcore` or shared UID `1001`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s vsimcore:V`
