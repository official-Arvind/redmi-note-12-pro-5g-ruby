> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`5` classes, `63` methods, `0` native libs)

# `com.mediatek.mdmconfig`

> **Category**: `hardware_vendor` | **Partition**: `system_ext` | **Target SDK**: `34` | **Debloat Rating**: `CRITICAL_DO_NOT_REMOVE`

## 1. Overview

MediaTek MT6877 chipset hardware abstraction and vendor daemon for Mdmconfig control.

- **Package Identifier**: `com.mediatek.mdmconfig`
- **Application UID / AppID**: `10233`
- **Installation Path**: `/system_ext/app/MDMConfig/MDMConfig.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `14` (`34`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE SYSTEM_EXT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `1` | `Exported/Internal UI` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `0` | `None` |
| **Content Providers** | `0` | `None` |

### Key Activities
```
- .MdmConfig
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.mediatek.mdmconfig.START` | `signature` |

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `CRITICAL_DO_NOT_REMOVE`
- **Impact Assessment**: MediaTek hardware interface daemon / HAL service. Removal breaks hardware subsystem.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.mediatek.mdmconfig
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.mediatek.mdmconfig
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system_ext/app/MDMConfig/MDMConfig.apk .` and decompile using `jadx -d out com.mediatek.mdmconfig.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.mediatek.mdmconfig` or shared UID `10233`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s mdmconfig:V`
