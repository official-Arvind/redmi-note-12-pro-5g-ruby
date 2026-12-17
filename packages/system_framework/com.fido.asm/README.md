> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`4,423` classes, `41,122` methods, `0` native libs)

# `com.fido.asm`

> **Category**: `system_framework` | **Partition**: `product` | **Target SDK**: `33` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Asm support services.

- **Package Identifier**: `com.fido.asm`
- **Application UID / AppID**: `10171`
- **Installation Path**: `/product/app/FidoAuthen/FidoAuthen.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `1.0.240930.1` (`240930`)
- **SDK Compatibility**: Min SDK `30` / Target SDK `33` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA TEST_ONLY ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `2` | `Exported/Internal UI` |
| **Services** | `2` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `0` | `None` |
| **Content Providers** | `1` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .custom.MyAsmActivity
- com.noknok.android.uaf.framework.service.UafActivity
```

### Background & IPC Services
```
- com.noknok.android.fido.asm.implementation.asmcore.AsmService
- com.noknok.android.uaf.framework.service.UafService
```

### Content Providers
```
- androidx.startup.InitializationProvider
```

## 4. Permissions Architecture

### Granted Runtime Permissions
```
- android.permission.BLUETOOTH_CONNECT: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.BLUETOOTH_SCAN: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.fido.asm
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.fido.asm
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/app/FidoAuthen/FidoAuthen.apk .` and decompile using `jadx -d out com.fido.asm.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.fido.asm` or shared UID `10171`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s asm:V`
