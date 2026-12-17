> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`3,609` classes, `31,558` methods, `0` native libs)

# `com.miui.yellowpage`

> **Category**: `miui_core` | **Partition**: `product` | **Target SDK**: `34` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

HyperOS internal subsystem component responsible for Yellowpage functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.miui.yellowpage`
- **Application UID / AppID**: `10162`
- **Installation Path**: `/product/priv-app/MIUIYellowPageGlobal/MIUIYellowPageGlobal.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `16.202505080` (`202505080`)
- **SDK Compatibility**: Min SDK `24` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `6` | `Exported/Internal UI` |
| **Services** | `1` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `1` | `System Event Listeners` |
| **Content Providers** | `2` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .activity.InternalWebActivity
- .activity.MarkNumberActivity
- .activity.PrivacySettingActivity
- .activity.SettingActivity
- .activity.UserNoticeActivity
- .openapi.OpenWebActivity
```

### Background & IPC Services
```
- .backup.cloudbackup.YellowPageSettingsCloudBackupService
```

### Broadcast Receivers
```
- .events.AccountChangeReciver
```

### Content Providers
```
- .providers.invocation.InvocationProxy
- .providers.yellowpage.YellowPageProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.miui.yellowpage.permission.ACCESS_YELLOWPAGE` | `signature|privileged` |
| `com.miui.yellowpage.permission.BROADCAST_EVENT` | `signature|privileged` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_CALL_LOG: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_PHONE_STATE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.WRITE_CALL_LOG: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_UPGRADE_EXEMPT]
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.miui.system`, `micloud-sdk`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system_ext/app/miuisystem/miuisystem.apk`, `/system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Analytics/Ad/Store daemon. Safe to disable or uninstall for User 0 to save RAM and battery.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.miui.yellowpage
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.miui.yellowpage
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/priv-app/MIUIYellowPageGlobal/MIUIYellowPageGlobal.apk .` and decompile using `jadx -d out com.miui.yellowpage.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.yellowpage` or shared UID `10162`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s yellowpage:V`
