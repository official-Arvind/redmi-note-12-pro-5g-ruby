> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`1,434` classes, `10,047` methods, `1` native libs)

# `com.miui.core`

> **Category**: `miui_core` | **Partition**: `product` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Core functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.miui.core`
- **Application UID / AppID**: `10208`
- **Installation Path**: `/product/app/XmsCore/XmsCore.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `1.20.2.5-6` (`1202506`)
- **SDK Compatibility**: Min SDK `30` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `1` | `Exported/Internal UI` |
| **Services** | `2` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `4` | `System Event Listeners` |
| **Content Providers** | `4` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- miui.autoinstall.config.activity.PromptRestoreDialogActivity
```

### Background & IPC Services
```
- miui.autoinstall.config.service.AutoInstallService
- miui.autoinstall.config.service.SingleAppInstallService
```

### Broadcast Receivers
```
- com.miui.telocation.server.ContactsTelocationUpdateReceiver
- com.miui.telocation.server.DownloadCompleteReceiver
- com.miui.telocation.server.IdfAssetsExtractReceiver
- miui.autoinstall.config.receiver.SystemBootBroadCastReceiver
```

### Content Providers
```
- com.miui.telocation.TelocationProvider
- miui.autoinstall.config.AutoInstallsProvider
- miui.autoinstall.config.RestoreAppProvider
- miui.autoinstall.config.pm.AutoInstallFileProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `miui.autoinstall.config.permission.AUTOINSTALL` | `signature|privileged` |
| `miui.permission.READ_LOGS` | `signature|privileged` |
| `com.xiaomi.permission.DATA_UPDATE` | `signature|privileged` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_PHONE_STATE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.miui.core
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.miui.core
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/app/XmsCore/XmsCore.apk .` and decompile using `jadx -d out com.miui.core.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.core` or shared UID `10208`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s core:V`
