> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`7,071` classes, `33,214` methods, `0` native libs)

# `com.google.android.syncadapters.calendar`

> **Category**: `hyperos_apps` | **Partition**: `product` | **Target SDK**: `34` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

HyperOS stock user utility application delivering Calendar capabilities.

- **Package Identifier**: `com.google.android.syncadapters.calendar`
- **Application UID / AppID**: `10173`
- **Shared User Setting**: `SharedUserSetting{92c32e7 com.google.android.calendar.uid.shared/10173}`
- **Installation Path**: `/product/app/GoogleCalendarSyncAdapter/GoogleCalendarSyncAdapter.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `2024.14.0-622676295-release` (`2017400073`)
- **SDK Compatibility**: Min SDK `30` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.google.android.syncadapters.calendar, com.google.android.calendar`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `3` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `15` | `System Event Listeners` |
| **Content Providers** | `1` | `IPC Data/Authority Endpoints` |

### Background & IPC Services
```
- .CalendarSyncAdapterService
- com.google.android.build.data.PropertiesServiceHolder
- com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService
```

### Broadcast Receivers
```
- .chime.AppInstallBroadcastReceiver
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
- com.google.android.libraries.notifications.entrypoints.blockstatechanged.BlockStateChangedReceiver
- com.google.android.libraries.notifications.platform.entrypoints.accountchanged.AccountChangedReceiver
- com.google.android.libraries.notifications.platform.entrypoints.push.PushReceiver
- com.google.android.libraries.notifications.platform.entrypoints.restart.RestartReceiver
- com.google.android.libraries.notifications.platform.entrypoints.update.UpdateReceiver
- com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver
- com.google.android.libraries.phenotype.client.stable.PhenotypeUpdateBackgroundBroadcastReceiver
```

### Content Providers
```
- androidx.startup.InitializationProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.google.android.syncadapters.calendar.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Standalone stock user app. Can be replaced by third-party alternatives without system instability.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.syncadapters.calendar
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.syncadapters.calendar
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/app/GoogleCalendarSyncAdapter/GoogleCalendarSyncAdapter.apk .` and decompile using `jadx -d out com.google.android.syncadapters.calendar.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.syncadapters.calendar` or shared UID `10173`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s calendar:V`
