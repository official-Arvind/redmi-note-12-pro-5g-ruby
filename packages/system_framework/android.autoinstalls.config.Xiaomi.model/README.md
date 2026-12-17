> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`5` classes, `6` methods, `0` native libs)

# `android.autoinstalls.config.Xiaomi.model`

> **Category**: `system_framework` | **Partition**: `data` | **Target SDK**: `33` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Model support services.

- **Package Identifier**: `android.autoinstalls.config.Xiaomi.model`
- **Application UID / AppID**: `10194`
- **Installation Path**: `/data/app/~~pyJKR5leSEAC6LwEzlVOMg==/android.autoinstalls.config.Xiaomi.model-A4BjVQK8WZ7Q8Tu3CKrz1g==/base.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `1001` (`1001`)
- **SDK Compatibility**: Min SDK `21` / Target SDK `33` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `1` | `System Event Listeners` |
| **Content Providers** | `0` | `None` |

### Broadcast Receivers
```
- .DummyReceiver
```

## 4. Permissions Architecture

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 android.autoinstalls.config.Xiaomi.model
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable android.autoinstalls.config.Xiaomi.model
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~pyJKR5leSEAC6LwEzlVOMg==/android.autoinstalls.config.Xiaomi.model-A4BjVQK8WZ7Q8Tu3CKrz1g==/base.apk .` and decompile using `jadx -d out android.autoinstalls.config.Xiaomi.model.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `android.autoinstalls.config.Xiaomi.model` or shared UID `10194`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s model:V`
