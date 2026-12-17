> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`9,952` classes, `80,694` methods, `0` native libs)

# `miui.systemui.plugin`

> **Category**: `miui_core` | **Partition**: `product` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Plugin functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `miui.systemui.plugin`
- **Application UID / AppID**: `1000`
- **Shared User Setting**: `SharedUserSetting{983d5fb android.uid.system/1000}`
- **Installation Path**: `/product/app/MIUISystemUIPlugin/MIUISystemUIPlugin.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `15.5.3.92.0` (`155039200`)
- **SDK Compatibility**: Min SDK `33` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE DIRECT_BOOT_AWARE PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.xiaomi.smarthome`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `8` | `Exported/Internal UI` |
| **Services** | `8` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `0` | `None` |
| **Content Providers** | `2` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.android.systemui.activity.BluetoothAudioShareActivity
- com.android.systemui.activity.MiplayInvisibleModeActivityDialog
- com.android.systemui.miui.volume.SafeWarningActivity
- miui.systemui.miplay.MiPlayDetailActivity
- miui.systemui.quicksettings.hearingassist.HearingAssistConfirmActivity
- miui.systemui.quicksettings.wireless.WirelessChargingConfirmActivity
- miui.systemui.quicksettings.wireless.WirelessChargingDailogActivity
- miui.systemui.quicksettings.wireless.WirelessChargingWarningActivity
```

### Background & IPC Services
```
- miui.systemui.controlcenter.MiuiControlCenter
- miui.systemui.globalactions.GlobalActionsPlugin
- miui.systemui.miplay.MiPlayPluginImpl
- miui.systemui.notification.FocusNotificationPluginImpl
- miui.systemui.notification.NotificationStatPluginImpl
- miui.systemui.notification.unimportant.UnimportantSdkPluginImpl
- miui.systemui.quicksettings.LocalMiuiQSTilePlugin
- miui.systemui.volume.VolumeDialogPlugin
```

### Content Providers
```
- androidx.startup.InitializationProvider
- com.miui.bugreport.logprovider.DumpLogProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `android.permission.BIND_CONTROLS` | `signature` |
| `miui.systemui.permission.CONTROL_CENTER_STATE` | `signature` |
| `com.xiaomi.miui.mi_play.permission.DETAIL` | `normal` |
| `miui.systemui.plugin.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `androidx.window.extensions`, `androidx.window.sidecar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 miui.systemui.plugin
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable miui.systemui.plugin
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/app/MIUISystemUIPlugin/MIUISystemUIPlugin.apk .` and decompile using `jadx -d out miui.systemui.plugin.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `miui.systemui.plugin` or shared UID `1000`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s plugin:V`
