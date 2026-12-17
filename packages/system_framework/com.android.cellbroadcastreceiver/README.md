> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`446` classes, `4,500` methods, `0` native libs)

# `com.android.cellbroadcastreceiver`

> **Category**: `system_framework` | **Partition**: `system` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Cellbroadcastreceiver support services.

- **Package Identifier**: `com.android.cellbroadcastreceiver`
- **Application UID / AppID**: `10089`
- **Installation Path**: `/system/priv-app/CellBroadcastLegacyApp/CellBroadcastLegacyApp.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `R-initial` (`300000000`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE DEFAULT_TO_DEVICE_PROTECTED_STORAGE DIRECT_BOOT_AWARE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `0` | `None` |
| **Content Providers** | `1` | `IPC Data/Authority Endpoints` |

### Content Providers
```
- .LegacyCellBroadcastContentProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.android.cellbroadcastreceiver.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Install Permissions
```
- com.android.cellbroadcastreceiver.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION: granted=true
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.android.cellbroadcastreceiver
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.android.cellbroadcastreceiver
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system/priv-app/CellBroadcastLegacyApp/CellBroadcastLegacyApp.apk .` and decompile using `jadx -d out com.android.cellbroadcastreceiver.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.cellbroadcastreceiver` or shared UID `10089`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s cellbroadcastreceiver:V`
