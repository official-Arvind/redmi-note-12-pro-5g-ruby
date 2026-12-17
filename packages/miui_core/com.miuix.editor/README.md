> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`2,928` classes, `26,776` methods, `0` native libs)

# `com.miuix.editor`

> **Category**: `miui_core` | **Partition**: `system_ext` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Editor functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.miuix.editor`
- **Application UID / AppID**: `10238`
- **Installation Path**: `/system_ext/app/MiuixEditor_global/MiuixEditor_global.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `14` (`34`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE SYSTEM_EXT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`
- **Declared Queries (Android 11+ Package Visibility)**: `com.android.contacts, com.android.email, com.android.mms`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `0` | `None` |
| **Content Providers** | `0` | `None` |

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.miuix.editor.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Install Permissions
```
- com.miuix.editor.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION: granted=true
- xiaomi.permission.aivision.MI_AI_TRANSLATE: granted=true
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.miuix.editor
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.miuix.editor
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system_ext/app/MiuixEditor_global/MiuixEditor_global.apk .` and decompile using `jadx -d out com.miuix.editor.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miuix.editor` or shared UID `10238`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s editor:V`
