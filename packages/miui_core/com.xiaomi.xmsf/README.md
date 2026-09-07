# `com.xiaomi.xmsf`

> **Category**: `miui_core` | **Partition**: `data` | **Target SDK**: `36` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Xiaomi Mobile Service Framework (XMSF), providing Mi Push notification routing and account authentication.

- **Package Identifier**: `com.xiaomi.xmsf`
- **Application UID / AppID**: `10203`
- **Installation Path**: `/data/app/~~B9bvWsXvleEYVjnRzWHWbw==/com.xiaomi.xmsf-OlXxkZierW1nszMTrwTA2Q==`
- **Primary CPU Architecture**: `null`
- **Version String**: `6.2.67-G` (`60002067`)
- **SDK Compatibility**: Min SDK `26` / Target SDK `36` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE UPDATED_SYSTEM_APP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `2` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `6` | `System Event Listeners` |
| **Content Providers** | `7` | `IPC Data/Authority Endpoints` |

### Background & IPC Services
```
- .push.service.notificationcollection.NotificationListener
- .sync.BindMiCloudPushService
```

### Broadcast Receivers
```
- .BootReceiver
- .PrivacyNotifDeleteReceiver
- .push.service.receivers.MiuiPushMessageReceiver
- .push.service.receivers.NotificationEventReceiver
- .receiver.RegionChangeReceiver
- com.xiaomi.push.service.receivers.PingReceiver
```

### Content Providers
```
- .provider.MiCloudSettingsProvider
- .push.service.log.LogProvider
- .push.service.log.XmsfProvider
- .pushcontrol.PushControlProvider
- androidx.startup.InitializationProvider
- com.miui.bugreport.logprovider.DumpLogProvider
- com.xiaomi.push.providers.TrafficProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.xiaomi.xmsf.permission.MIPUSH_RECEIVE` | `signature|privileged` |
| `com.xiaomi.permission.ACTIVATE_SIM` | `normal` |
| `com.xiaomi.xmsf.permission.LOG_PROVIDER` | `normal` |
| `com.xiaomi.xmsf.permission.NOTIFICATION_ACTIVE` | `signature|privileged` |
| `com.xiaomi.xmsf.permission.USE_XMSF_UPLOAD` | `signature|privileged` |
| `com.xiaomi.xmsf.permission.INTELLIGENT_HB` | `signature|privileged` |
| `miui.net.wifi.permission.ACCESS_WIFI_DIGEST_INFO` | `signature|privileged` |
| `com.xiaomi.xmsf.permission.USE_XMSF_TRAFFIC` | `signature|privileged` |
| `com.xiaomi.xmsf.permission.READ_XMSF_LOG` | `signature|privileged` |
| `com.xiaomi.xmsf.permission.NEW_USER_STRATEGY_BROADCAST` | `signature|privileged` |
| `com.xiaomi.mipicks.permission.NEW_USER_TIMESTAMP` | `signature|privileged` |
| `com.xiaomi.xmsf.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ USER_SET|GRANTED_BY_DEFAULT]
- android.permission.READ_PHONE_NUMBERS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_PHONE_STATE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.RECORD_AUDIO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- disabledComponents:
- com.xiaomi.mipush.sdk.MessageHandleService
- com.xiaomi.mipush.sdk.PushMessageHandler
- com.xiaomi.push.service.receivers.PingReceiver
- com.google.android.gms.measurement.AppMeasurementJobService
- com.google.android.gms.measurement.AppMeasurementService
- com.xiaomi.push.providers.TrafficProvider
- com.google.android.gms.measurement.AppMeasurementReceiver
- enabledComponents:
- com.xiaomi.push.service.XMPushService
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `org.apache.http.legacy`, `com.miui.core`, `com.miui.system`, `android.ext.adservices`
- **Library File Dependencies**: `/system/framework/org.apache.http.legacy.jar`, `/system_ext/app/miuisystem/miuisystem.apk`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.xiaomi.xmsf
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.xiaomi.xmsf
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /data/app/~~B9bvWsXvleEYVjnRzWHWbw==/com.xiaomi.xmsf-OlXxkZierW1nszMTrwTA2Q== .` and decompile using `jadx -d out com.xiaomi.xmsf.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.xiaomi.xmsf` or shared UID `10203`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s xmsf:V`
