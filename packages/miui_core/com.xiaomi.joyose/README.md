> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`2,510` classes, `30,392` methods, `3` native libs)

# `com.xiaomi.joyose`

> **Category**: `miui_core` | **Partition**: `product` | **Target SDK**: `34` | **Debloat Rating**: `RISKY_ADVANCED_ONLY`

## 1. Overview

Performance optimization, thermal profiling, dynamic FPS throttling, and game scene detection daemon for MediaTek Dimensity 1080.

- **Package Identifier**: `com.xiaomi.joyose`
- **Application UID / AppID**: `1000`
- **Shared User Setting**: `SharedUserSetting{983d5fb android.uid.system/1000}`
- **Installation Path**: `/product/app/Joyose/Joyose.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `2.4.45` (`445`)
- **SDK Compatibility**: Min SDK `24` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`
- **Declared Queries (Android 11+ Package Visibility)**: `com.xiaomi.migameservice, com.xiaomi.joyose, com.xiaomi.gamecenter`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `3` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `3` | `System Event Listeners` |
| **Content Providers** | `2` | `IPC Data/Authority Endpoints` |

### Background & IPC Services
```
- .gameInfo.GameInfoService
- .securitycenter.GPUTunerService
- .ui.gunsight.GunSightService
```

### Broadcast Receivers
```
- .JoyoseBroadCastReceiver
- .cloud.CloudServerReceiver
- .smartop.gamebooster.receiver.BoostRequestReceiver
```

### Content Providers
```
- .smartop.gamebooster.scenerecognize.OverloadStatusProvider
- .smartop.provider.GameInfoProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `miui.permission.JOYOSE` | `signature` |
| `com.xiaomi.joyose.permission.CLOUD_SERVER_RECEIVER` | `signature|privileged` |
| `xiaomi.permission.joyose.OVERLOAD_STATUS` | `signature|privileged` |
| `miui.permission.joyose.BOOST_REQUEST` | `signature|privileged` |
| `android.permission.GUN_SIGHT_SERVICE` | `signature|privileged` |

## 5. Shared Libraries & Native Linkage

- **Library File Dependencies**: `/system/framework/com.android.location.provider.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `RISKY_ADVANCED_ONLY`
- **Impact Assessment**: HyperOS core process. Disabling may cause UI freezes, performance throttling bugs, or security permission dialog failures.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.xiaomi.joyose
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.xiaomi.joyose
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/app/Joyose/Joyose.apk .` and decompile using `jadx -d out com.xiaomi.joyose.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.xiaomi.joyose` or shared UID `1000`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s joyose:V`
