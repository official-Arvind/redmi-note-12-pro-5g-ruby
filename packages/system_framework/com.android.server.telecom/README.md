> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`2,425` classes, `22,431` methods, `0` native libs)

# `com.android.server.telecom`

> **Category**: `system_framework` | **Partition**: `system` | **Target SDK**: `34` | **Debloat Rating**: `CRITICAL_DO_NOT_REMOVE`

## 1. Overview

Android 14 / HyperOS core framework package providing Telecom support services.

- **Package Identifier**: `com.android.server.telecom`
- **Application UID / AppID**: `1000`
- **Shared User Setting**: `SharedUserSetting{983d5fb android.uid.system/1000}`
- **Installation Path**: `/system/priv-app/MtkTelecom/MtkTelecom.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `14` (`34`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE DEFAULT_TO_DEVICE_PROTECTED_STORAGE DIRECT_BOOT_AWARE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `6` | `Exported/Internal UI` |
| **Services** | `1` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `5` | `System Event Listeners` |
| **Content Providers** | `2` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .EmergencyCallActivity
- .PrivilegedCallActivity
- .RespondViaSmsSettings
- .components.UserCallActivity
- .settings.BlockedNumbersActivity
- .settings.EnableAccountPreferenceActivity
```

### Background & IPC Services
```
- .components.TelecomService
```

### Broadcast Receivers
```
- .PartnerReceiver
- .PhoneLogReceiver
- .TelecomUiReceiver
- .components.AppUninstallBroadcastReceiver
- .components.TelecomBroadcastReceiver
```

### Content Providers
```
- .MiuiAiActionProvider
- .TelecomProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `android.permission.BROADCAST_CALLLOG_INFO` | `signature|privileged` |
| `android.permission.PROCESS_CALLLOG_INFO` | `signature|privileged` |
| `android.permission.BROADCAST_PHONE_ACCOUNT_REGISTRATION` | `signature|privileged` |
| `android.permission.PROCESS_PHONE_ACCOUNT_REGISTRATION` | `signature|privileged` |
| `android.permission.HANDLE_CALL_INTENT` | `signature|privileged` |
| `miui.permission.ACCESS_TELECOMM_STATISTIC` | `signature` |
| `miui.permission.ACCESS_TELECOMM_SERVICE` | `signature` |
| `com.android.server.telecom.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.miui.system`
- **Library File Dependencies**: `/system_ext/app/miuisystem/miuisystem.apk`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `CRITICAL_DO_NOT_REMOVE`
- **Impact Assessment**: Core Android OS component. Device will fail to boot or SystemUI will continually crash.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.android.server.telecom
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.android.server.telecom
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system/priv-app/MtkTelecom/MtkTelecom.apk .` and decompile using `jadx -d out com.android.server.telecom.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.server.telecom` or shared UID `1000`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s telecom:V`
