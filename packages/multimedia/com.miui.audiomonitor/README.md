> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`7,904` classes, `73,235` methods, `2` native libs)

# `com.miui.audiomonitor`

> **Category**: `multimedia` | **Partition**: `system_ext` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS media subsystem component for audio/video processing and Audiomonitor services.

- **Package Identifier**: `com.miui.audiomonitor`
- **Application UID / AppID**: `1000`
- **Shared User Setting**: `SharedUserSetting{983d5fb android.uid.system/1000}`
- **Installation Path**: `/system_ext/app/MiuiAudioMonitor/MiuiAudioMonitor.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `14` (`20240722`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE SYSTEM_EXT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`
- **Declared Queries (Android 11+ Package Visibility)**: `com.miui.audiomonitor, com.xiaomi.mi_connect_service`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `4` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `0` | `None` |
| **Content Providers** | `1` | `IPC Data/Authority Endpoints` |

### Background & IPC Services
```
- .MiuiCameraBTRecordService
- .distaudio.message.StaticConfigService
- .distaudio.service.DistAudioService
- .distaudio.service.MetaDataService
```

### Content Providers
```
- com.xiaomi.continuity.InitializationProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.miui.permission.AUDIO_RECORD_STATE_CHANGED_ACTION` | `signature` |
| `com.miui.permission.AUDIO_VOIP_RECORD_STATE_CHANGED_ACTION` | `signature` |
| `com.miui.audiomonitor.permission.ACCESS_DIST_AUDIO_SERVICE` | `normal` |

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.miui.system`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system_ext/app/miuisystem/miuisystem.apk`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.miui.audiomonitor
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.miui.audiomonitor
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system_ext/app/MiuiAudioMonitor/MiuiAudioMonitor.apk .` and decompile using `jadx -d out com.miui.audiomonitor.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.audiomonitor` or shared UID `1000`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s audiomonitor:V`
