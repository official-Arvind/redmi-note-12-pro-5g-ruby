> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`885` classes, `6,657` methods, `0` native libs)

# `com.miui.micloudsync`

> **Category**: `miui_core` | **Partition**: `product` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Micloudsync functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.miui.micloudsync`
- **Application UID / AppID**: `10178`
- **Shared User Setting**: `SharedUserSetting{88bb239 com.miui.cloudservice/10178}`
- **Installation Path**: `/product/app/MIUIMiCloudSync/MIUIMiCloudSync.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `1.12.0.1.15` (`112000115`)
- **SDK Compatibility**: Min SDK `23` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `1` | `Exported/Internal UI` |
| **Services** | `7` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `5` | `System Event Listeners` |
| **Content Providers** | `4` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .MonkeyActivity
```

### Background & IPC Services
```
- .antispam.AntiSpamSyncService
- .calendar.CalendarSyncService
- .calllog.CallLogSyncService
- .contacts.ContactsSyncService
- .mms.MmsSmsSyncService
- .personalAssistant.AssistantSyncService
- .wifi.WifiSyncService
```

### Broadcast Receivers
```
- .miprofile.MiProfileReceiver
- .push.PushReceiver
- .push.PushServiceStartedReceiver
- .sync.AccountChangedReceiver
- com.xiaomi.push.service.receivers.PingReceiver
```

### Content Providers
```
- .provider.LazyFileProvider
- .push.MicloudPushProviderImpl
- com.miui.bugreport.logprovider.DumpLogProvider
- miui.cloud.common.DumpFileProvider
```

## 4. Permissions Architecture

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `org.apache.http.legacy`, `com.miui.system`
- **Library File Dependencies**: `/system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk`, `/system/framework/org.apache.http.legacy.jar`, `/system_ext/app/miuisystem/miuisystem.apk`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.miui.micloudsync
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.miui.micloudsync
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/app/MIUIMiCloudSync/MIUIMiCloudSync.apk .` and decompile using `jadx -d out com.miui.micloudsync.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.micloudsync` or shared UID `10178`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s micloudsync:V`
