> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`6,672` classes, `46,405` methods, `0` native libs)

# `com.miui.notification`

> **Category**: `miui_core` | **Partition**: `product` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Notification functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.miui.notification`
- **Application UID / AppID**: `1000`
- **Shared User Setting**: `SharedUserSetting{983d5fb android.uid.system/1000}`
- **Installation Path**: `/product/app/MIUINotificationCenterT/MIUINotificationCenterT.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `1.1.6.76` (`1010676`)
- **SDK Compatibility**: Min SDK `31` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_TASK_REPARENTING ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `7` | `Exported/Internal UI` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `3` | `System Event Listeners` |
| **Content Providers** | `4` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- miui.notification.management.activity.AiNotificationSettingsActivity
- miui.notification.management.activity.FloatNotificationsActivity
- miui.notification.management.activity.LockScreenNotificationsActivity
- miui.notification.management.activity.NotificationAppListActivity
- miui.notification.management.activity.NotificationDisplaySettingsActivity
- miui.notification.management.activity.ShowBadgeNotificationsActivity
- miui.notification.management.activity.settings.AiNotificationIllustrateActivity
```

### Broadcast Receivers
```
- .AccountReceive
- .BootReceiver
- .DownloadModelCompletedReceiver
```

### Content Providers
```
- .NotificationCenterProvider
- androidx.startup.InitializationProvider
- com.miui.bugreport.logprovider.DumpLogProvider
- miui.notification.management.search.SettingsSearchProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `miui.notification.permission.ACCESS_PROVIDER` | `signature` |

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `androidx.window.extensions`, `androidx.window.sidecar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.miui.notification
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.miui.notification
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/app/MIUINotificationCenterT/MIUINotificationCenterT.apk .` and decompile using `jadx -d out com.miui.notification.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.notification` or shared UID `1000`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s notification:V`
