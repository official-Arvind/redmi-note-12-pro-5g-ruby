> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`7,071` classes, `56,271` methods, `0` native libs)

# `com.miui.powerkeeper`

> **Category**: `miui_core` | **Partition**: `system` | **Target SDK**: `33` | **Debloat Rating**: `RISKY_ADVANCED_ONLY`

## 1. Overview

HyperOS battery management, aggressive background process killer, thermal policy manager, and doze mode governor.

- **Package Identifier**: `com.miui.powerkeeper`
- **Application UID / AppID**: `1000`
- **Shared User Setting**: `SharedUserSetting{983d5fb android.uid.system/1000}`
- **Installation Path**: `/system/app/PowerKeeper/PowerKeeper.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `4.2.00` (`40200`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `33` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `4` | `Exported/Internal UI` |
| **Services** | `2` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `7` | `System Event Listeners` |
| **Content Providers** | `2` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .ui.HiddenAppsConfigActivity
- .ui.HiddenAppsContainerManagementActivity
- .ui.ScenarioPowerSavingActivity
- .ui.framerate.PowerToolsConfigActivity
```

### Background & IPC Services
```
- .PowerKeeperBackgroundService
- .WakelockManagerService
```

### Broadcast Receivers
```
- .PowerKeeperReceiver
- .cloudcontrol.CloudUpdateReceiver
- .mipush.MiPushMessageReceiver
- .thermalconfig.ThermalConfigReceiver
- .ui.framerate.FrameRateSecretCodeReceiver
- com.xiaomi.push.service.receivers.NetworkStatusReceiver
- com.xiaomi.push.service.receivers.PingReceiver
```

### Content Providers
```
- .provider.PowerKeeperConfigureProvider
- androidx.startup.InitializationProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `miui.permission.powerkeeper.HIDDEN_MODE_PROVIDER` | `signature|privileged` |
| `com.miui.powerkeeper.permission.MIPUSH_RECEIVE` | `signature|privileged` |
| `com.miui.powerkeeper.permission.AI_EVENT` | `signature|privileged` |
| `com.miui.powerkeeper.permission.KILL_CAMERA` | `signature|privileged` |
| `com.miui.powerkeeper.permission.CUSTOMER_POWER` | `signature|privileged` |
| `com.miui.powerkeeper.permission.POWER_NOTIFY` | `signature|privileged` |
| `com.miui.powerkeeper.permission.REQUEST_WAKE` | `signature|privileged` |
| `com.miui.powerkeeper.permission.BIND_SERVICE` | `signature|privileged` |

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `androidx.window.extensions`, `androidx.window.sidecar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `RISKY_ADVANCED_ONLY`
- **Impact Assessment**: HyperOS core process. Disabling may cause UI freezes, performance throttling bugs, or security permission dialog failures.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.miui.powerkeeper
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.miui.powerkeeper
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system/app/PowerKeeper/PowerKeeper.apk .` and decompile using `jadx -d out com.miui.powerkeeper.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.powerkeeper` or shared UID `1000`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s powerkeeper:V`
