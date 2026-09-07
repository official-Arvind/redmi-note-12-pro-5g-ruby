# `com.bsp.catchlog`

> **Category**: `system_framework` | **Partition**: `data` | **Target SDK**: `36` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Catchlog support services.

- **Package Identifier**: `com.bsp.catchlog`
- **Application UID / AppID**: `1000`
- **Shared User Setting**: `SharedUserSetting{7277cb1 android.uid.system/1000}`
- **Installation Path**: `/data/app/~~eGRTcgHJmKFFHYaRqsxP8w==/com.bsp.catchlog-XcEwDnN8UJCv_z4kk4bxvw==`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `1.6.2` (`162`)
- **SDK Compatibility**: Min SDK `29` / Target SDK `36` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `3` | `System Event Listeners` |
| **Content Providers** | `2` | `IPC Data/Authority Endpoints` |

### Broadcast Receivers
```
- .CatchLogSecurityReceiver
- .ReceiverFun
- .UpdateReceiver
```

### Content Providers
```
- .provider.CatchLogProvider
- androidx.startup.InitializationProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.bsp.catchlog.ACCESS_DATA` | `signature` |
| `xiaomi.permission.AUTHENTICATION_RSP_FROM_MTB` | `signature` |
| `com.bsp.catchlog.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `miui-cameraopt`
- **Library File Dependencies**: `/system_ext/framework/miui-cameraopt.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.bsp.catchlog
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.bsp.catchlog
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /data/app/~~eGRTcgHJmKFFHYaRqsxP8w==/com.bsp.catchlog-XcEwDnN8UJCv_z4kk4bxvw== .` and decompile using `jadx -d out com.bsp.catchlog.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.bsp.catchlog` or shared UID `1000`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s catchlog:V`
