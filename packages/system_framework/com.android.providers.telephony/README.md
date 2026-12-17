> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`109` classes, `1,944` methods, `0` native libs)

# `com.android.providers.telephony`

> **Category**: `system_framework` | **Partition**: `system` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Telephony support services.

- **Package Identifier**: `com.android.providers.telephony`
- **Application UID / AppID**: `1001`
- **Shared User Setting**: `SharedUserSetting{7a094f6 android.uid.phone/1001}`
- **Installation Path**: `/system/priv-app/MtkTelephonyProvider/MtkTelephonyProvider.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `14` (`34`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_BACKUP KILL_AFTER_RESTORE RESTORE_ANY_VERSION ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE BACKUP_IN_FOREGROUND DEFAULT_TO_DEVICE_PROTECTED_STORAGE DIRECT_BOOT_AWARE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `1` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `0` | `None` |
| **Content Providers** | `18` | `IPC Data/Authority Endpoints` |

### Background & IPC Services
```
- .MakeMmsPreviewService
```

### Content Providers
```
- .B2cAddressProvider
- .CarrierIdProvider
- .CarrierProvider
- .CbProvider
- .HbpcdLookupProvider
- .HeDuoHaoProvider
- .HmsProvider
- .MmsProvider
- .MmsSmsProvider
- .MwiProvider
- .RmsProvider
- .SatelliteProvider
- .SetDefaultProvider
- .SmsChangesProvider
- .SmsProvider
- .TelephonyProvider
- .WapPushProvider
- .YellowpageAddressProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `android.permission.ACCESS_TELEPHONY_SIMINFO_DB` | `signature` |
| `com.miui.mipub.permission.READ_HMS` | `signature|privileged` |
| `com.miui.mipub.permission.WRITE_HMS` | `signature|privileged` |
| `com.miui.mipub.permission.READ_HEDUOHAO` | `signature|privileged` |
| `com.miui.mipub.permission.WRITE_HEDUOHAO` | `signature|privileged` |
| `com.miui.sms.permission.SET_SMS_DEFAULT` | `normal` |

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `micloud-sdk`, `com.miui.system`
- **Library File Dependencies**: `/system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk`, `/system_ext/app/miuisystem/miuisystem.apk`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.android.providers.telephony
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.android.providers.telephony
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system/priv-app/MtkTelephonyProvider/MtkTelephonyProvider.apk .` and decompile using `jadx -d out com.android.providers.telephony.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.providers.telephony` or shared UID `1001`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s telephony:V`
