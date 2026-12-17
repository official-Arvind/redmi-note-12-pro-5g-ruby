> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`4,860` classes, `32,237` methods, `1` native libs)

# `com.google.android.apps.turbo`

> **Category**: `google_services` | **Partition**: `product` | **Target SDK**: `34` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Turbo integration on Android 14.

- **Package Identifier**: `com.google.android.apps.turbo`
- **Application UID / AppID**: `10151`
- **Installation Path**: `/product/priv-app/Turbo/Turbo.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `1.27.0.633116649.android` (`10270141`)
- **SDK Compatibility**: Min SDK `31` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP KILL_AFTER_RESTORE RESTORE_ANY_VERSION ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.google.android.apps.maps`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `2` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `26` | `System Event Listeners` |
| **Content Providers** | `8` | `IPC Data/Authority Endpoints` |

### Background & IPC Services
```
- com.google.android.build.data.PropertiesServiceHolder
- com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService
```

### Broadcast Receivers
```
- .deadline.library.BootReceiver
- .deadline.library.DeadlineUpdateReceiver
- .deadline.library.PhenotypeCommittedReceiver
- .nudges.broadcasts.BatterySaverChangedReceiver
- .nudges.broadcasts.BatteryStatusChangedReceiver
- .nudges.phenotype.PhenotypeChangedReceiver
- .poweranomalyservice.PasAlarmReceiver
- .poweranomalyservice.PasPhenotypeReceiver
- .powerbrain.controller.BootReceiver
- .utils.TurboNotificationReceiver
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver
... and 11 more receivers.
```

### Content Providers
```
- .deadline.library.BatteryHealthContentProvider
- .deadline.library.BatteryHealthExtContentProvider
- .nudges.battery.provider.EstimatedTimeRemainingProvider
- .powerbrain.controller.PowerBrainDumpProvider
- .powerbrain.datasaver.BucketContentProvider
- androidx.startup.InitializationProvider
- com.google.android.libraries.smartbattery.appusage.preferences.LastPredictions$LastPredictionsProvider
- com.google.android.libraries.smartbattery.appusage.provider.AppUsageProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.google.android.apps.turbo.BATTERY_DATA` | `signature|privileged` |
| `com.google.android.apps.turbo.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.ACCESS_FINE_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.ACCESS_COARSE_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- disabledComponents:
- com.google.android.apps.turbo.deadline.library.DeadlineUpdateReceiver
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `org.apache.http.legacy`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system/framework/org.apache.http.legacy.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.apps.turbo
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.apps.turbo
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/priv-app/Turbo/Turbo.apk .` and decompile using `jadx -d out com.google.android.apps.turbo.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.apps.turbo` or shared UID `10151`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s turbo:V`
