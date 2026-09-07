# `com.miui.securityadd`

> **Category**: `miui_core` | **Partition**: `data` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Securityadd functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.miui.securityadd`
- **Application UID / AppID**: `10185`
- **Installation Path**: `/data/app/~~GEOAWxhwvI7BBu_V4siQPA==/com.miui.securityadd-bhghrvKAr9eaz-BMX6NaDg==`
- **Primary CPU Architecture**: `null`
- **Version String**: `9.11.96-251014.1.1` (`91196`)
- **SDK Compatibility**: Min SDK `21` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP LARGE_HEAP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_UNRESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `11` | `Exported/Internal UI` |
| **Services** | `1` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `1` | `System Event Listeners` |
| **Content Providers** | `5` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .ui.activity.XSpaceAppStartActivity
- com.miui.cleanmaster.NewsActivity
- com.miui.common.activity.CommonWebActivity
- com.miui.gamebooster.GameBoosterRichWebActivity
- com.miui.gamebooster.LandWebViewActivity
- com.miui.gamebooster.ParentVerifyActivity
- com.miui.gamebooster.WebViewActivity
- com.miui.globalsatisfaction.GlobalSatisfactionWebViewActivity
- com.miui.permcenter.RootManagerNote
- com.miui.powercenter.BatterySaveActivity
- com.miui.superpower.SuperPowerLauncherActivity
```

### Background & IPC Services
```
- com.miui.gamebooster.service.ActiveService
```

### Broadcast Receivers
```
- androidx.profileinstaller.ProfileInstallReceiver
```

### Content Providers
```
- androidx.core.content.FileProvider
- androidx.startup.InitializationProvider
- com.google.firebase.provider.FirebaseInitProvider
- com.miui.gamebooster.GameBoosterProvider
- com.miui.superpower.SuperLauncherProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.miui.gameturbo.permission.ACTIVE_MANAGER` | `signature|privileged` |
| `com.miui.gamebooster.permission.PARENT_VERIFY` | `signature|privileged` |
| `com.miui.securityadd.permission.GAMEBOOSTER_PROVIDER` | `signature|privileged` |
| `com.miui.securityadd.permission.SUPERPOWER_RECEIVE` | `signature|privileged` |
| `com.miui.securityadd.permission.MIPUSH_RECEIVE` | `signature|privileged` |
| `com.miui.securitycenter.permission.CONTROL_VPN` | `signature|privileged` |
| `com.miui.securityadd.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.RECEIVE_SMS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_PHONE_STATE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.SEND_SMS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.CAMERA: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.GET_ACCOUNTS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- disabledComponents:
- com.miui.superpower.SuperPowerLauncherActivity
- com.google.android.gms.measurement.AppMeasurementJobService
- com.google.android.gms.measurement.AppMeasurementService
- com.google.android.gms.measurement.AppMeasurementReceiver
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.miui.system`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system_ext/app/miuisystem/miuisystem.apk`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.miui.securityadd
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.miui.securityadd
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /data/app/~~GEOAWxhwvI7BBu_V4siQPA==/com.miui.securityadd-bhghrvKAr9eaz-BMX6NaDg== .` and decompile using `jadx -d out com.miui.securityadd.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.securityadd` or shared UID `10185`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s securityadd:V`
