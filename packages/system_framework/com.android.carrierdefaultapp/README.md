> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`16` classes, `379` methods, `0` native libs)

# `com.android.carrierdefaultapp`

> **Category**: `system_framework` | **Partition**: `system` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Carrierdefaultapp support services.

- **Package Identifier**: `com.android.carrierdefaultapp`
- **Application UID / AppID**: `10110`
- **Installation Path**: `/system/app/CarrierDefaultApp/CarrierDefaultApp.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `14` (`34`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE DIRECT_BOOT_AWARE HAS_DOMAIN_URLS PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `1` | `Exported/Internal UI` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `2` | `System Event Listeners` |
| **Content Providers** | `0` | `None` |

### Key Activities
```
- .URLHandlerActivity
```

### Broadcast Receivers
```
- .CarrierDefaultBroadcastReceiver
- .SlicePurchaseBroadcastReceiver
```

## 4. Permissions Architecture

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ GRANTED_BY_DEFAULT]
- disabledComponents:
- com.android.carrierdefaultapp.URLHandlerActivity
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.android.carrierdefaultapp
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.android.carrierdefaultapp
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system/app/CarrierDefaultApp/CarrierDefaultApp.apk .` and decompile using `jadx -d out com.android.carrierdefaultapp.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.carrierdefaultapp` or shared UID `10110`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s carrierdefaultapp:V`
