> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`7,064` classes, `72,793` methods, `0` native libs)

# `com.mediatek.engineermode`

> **Category**: `hardware_vendor` | **Partition**: `system_ext` | **Target SDK**: `34` | **Debloat Rating**: `CRITICAL_DO_NOT_REMOVE`

## 1. Overview

MediaTek hardware engineering test utility, allowing direct interaction with MT6877 baseband, RF calibration, and sensor testing.

- **Package Identifier**: `com.mediatek.engineermode`
- **Application UID / AppID**: `10235`
- **Installation Path**: `/system_ext/app/EngineerMode/EngineerMode.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `1.0` (`2`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_UNRESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE SYSTEM_EXT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`
- **Declared Queries (Android 11+ Package Visibility)**: `se.nena.nenamark3, com.mediatek.emcamera, com.mediatek.sensorhub.ui`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `9` | `System Event Listeners` |
| **Content Providers** | `1` | `IPC Data/Authority Endpoints` |

### Broadcast Receivers
```
- .AudioLogReceiver
- .EngineerModeReceiver
- .boot.EmBootupReceiver
- .channellock.ChannelLockReceiver
- .dm.DmEnableLogReceiver
- .lte.CommandToolReceiver
- .rfdesense.RfDesenseBroadcastReceiver
- .tethering.TetheringTestReceiver
- androidx.profileinstaller.ProfileInstallReceiver
```

### Content Providers
```
- androidx.startup.InitializationProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.mediatek.engineermode.permission.USAGE` | `signature` |
| `com.mediatek.engineermode.rfdesenseService.permission` | `signature` |
| `com.mediatek.uce.permission.RECEIVE_UCE_EVENT` | `signature|privileged` |
| `com.mediatek.engineermode.audiolog` | `signature` |
| `androidx.core.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |
| `androidx.appcompat.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |
| `androidx.fragment.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |
| `androidx.viewpager.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ GRANTED_BY_DEFAULT]
- android.permission.ACCESS_FINE_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.BLUETOOTH_CONNECT: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.ACCESS_COARSE_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_PHONE_STATE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.CAMERA: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.BLUETOOTH_SCAN: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `CRITICAL_DO_NOT_REMOVE`
- **Impact Assessment**: MediaTek hardware interface daemon / HAL service. Removal breaks hardware subsystem.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.mediatek.engineermode
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.mediatek.engineermode
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system_ext/app/EngineerMode/EngineerMode.apk .` and decompile using `jadx -d out com.mediatek.engineermode.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.mediatek.engineermode` or shared UID `10235`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s engineermode:V`
