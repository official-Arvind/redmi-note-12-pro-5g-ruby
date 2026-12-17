> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`930` classes, `8,211` methods, `0` native libs)

# `com.xiaomi.mtb`

> **Category**: `miui_core` | **Partition**: `system_ext` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Mtb functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.xiaomi.mtb`
- **Application UID / AppID**: `1000`
- **Shared User Setting**: `SharedUserSetting{983d5fb android.uid.system/1000}`
- **Installation Path**: `/system_ext/app/ModemTestBox/ModemTestBox.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `14` (`34`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA LARGE_HEAP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE DIRECT_BOOT_AWARE SYSTEM_EXT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `1` | `Exported/Internal UI` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `1` | `System Event Listeners` |
| **Content Providers** | `0` | `None` |

### Key Activities
```
- .activity.ModemTestBoxMainActivity
```

### Broadcast Receivers
```
- .MtbBroadcastReceiver
```

## 4. Permissions Architecture

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `org.apache.http.legacy`
- **Library File Dependencies**: `/system/framework/org.apache.http.legacy.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.xiaomi.mtb
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.xiaomi.mtb
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system_ext/app/ModemTestBox/ModemTestBox.apk .` and decompile using `jadx -d out com.xiaomi.mtb.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.xiaomi.mtb` or shared UID `1000`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s mtb:V`
