> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`5,427` classes, `62,221` methods, `0` native libs)

# `com.miui.daemon`

> **Category**: `miui_core` | **Partition**: `system_ext` | **Target SDK**: `33` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Daemon functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.miui.daemon`
- **Application UID / AppID**: `1000`
- **Shared User Setting**: `SharedUserSetting{983d5fb android.uid.system/1000}`
- **Installation Path**: `/system_ext/app/MiuiDaemon/MiuiDaemon.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `2.1` (`31`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `33` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE PERSISTENT ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE SYSTEM_EXT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `4` | `System Event Listeners` |
| **Content Providers** | `2` | `IPC Data/Authority Endpoints` |

### Broadcast Receivers
```
- .mqsas.OmniTestReceiver
- .mqsas.utils.MessageReceiver
- .performance.mispeed.CloudServerReceiver
- com.xiaomi.push.service.receivers.PingReceiver
```

### Content Providers
```
- .mqsas.providers.MQSProvider
- .performance.provider.PerfTurboProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.miui.daemon.performance.QUERY_PROVIDER` | `signature` |
| `com.miui.daemon.performance.COMMAND_EXECUTOR` | `signature` |
| `com.miui.daemon.mqsas.OMNI_RECEIVE` | `normal` |
| `com.miui.daemon.permission.MIPUSH_RECEIVE` | `signature` |

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.miui.system`, `org.apache.http.legacy`
- **Library File Dependencies**: `/system/framework/vendor.xiaomi.hardware.misys.V3_0.jar`, `/system_ext/app/miuisystem/miuisystem.apk`, `/system/framework/org.apache.http.legacy.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.miui.daemon
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.miui.daemon
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system_ext/app/MiuiDaemon/MiuiDaemon.apk .` and decompile using `jadx -d out com.miui.daemon.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.daemon` or shared UID `1000`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s daemon:V`
