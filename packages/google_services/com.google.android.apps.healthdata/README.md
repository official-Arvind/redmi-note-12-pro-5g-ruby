> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`8,103` classes, `55,103` methods, `0` native libs)

# `com.google.android.apps.healthdata`

> **Category**: `google_services` | **Partition**: `data` | **Target SDK**: `36` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Healthdata integration on Android 14.

- **Package Identifier**: `com.google.android.apps.healthdata`
- **Application UID / AppID**: `10154`
- **Installation Path**: `/data/app/~~_lBv4sT_yKRtEJqDP82qVQ==/com.google.android.apps.healthdata-zyiWCMtoB5zDxdoPX33SpA==/base.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `2026.10.01.00.release` (`283955`)
- **SDK Compatibility**: Min SDK `32` / Target SDK `36` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP KILL_AFTER_RESTORE ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.google.android.apps.healthdata`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `4` | `Exported/Internal UI` |
| **Services** | `7` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `12` | `System Event Listeners` |
| **Content Providers** | `2` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .SettingsActivity1
- .SettingsActivity2
- .deeplink.DefaultGateway
- .deeplink.ShowMigrationInfo
```

### Background & IPC Services
```
- .home.phone.quicksettings.QuickSettingsService
- .logging.federatedanalytics.examplestoreoperations.HealthConnectExampleStoreService
- .service.androidx.HealthCoreService
- androidx.health.platform.client.impl.sdkservice.HealthDataSdkService
- com.google.android.build.data.PropertiesServiceHolder
- com.google.android.gms.learning.internal.training.InAppTrainingService
- com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService
```

### Broadcast Receivers
```
- .maintenance.DailyMaintenanceReceiver_Receiver
- .migration.MigrationReceiver_Receiver
- .permissions.autorevoke.AutoRevokePermissionsReceiver_Receiver
- .storage.workers.CleanupRefreshReceiver_Receiver
- .storage.workers.DailyRefreshDisplayDataReceiver_Receiver
- .storage.workers.DataAccessLogCleanupRefreshReceiver_Receiver
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
- com.google.android.libraries.appdoctor.AppDoctorReceiver
- com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver
- com.google.android.libraries.phenotype.client.stable.PhenotypeUpdateBackgroundBroadcastReceiver
- com.google.apps.tiktok.experiments.phenotype.ConfigurationUpdatedReceiver_Receiver
```

### Content Providers
```
- .home.phone.searchindexables.HealthConnectSearchIndexablesProvider
- androidx.startup.InitializationProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.google.android.apps.healthdata.permission.START_ONBOARDING` | `signature` |
| `com.google.android.apps.healthdata.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- disabledComponents:
- com.google.android.apps.healthdata.deeplink.ShowMigrationInfo
- androidx.work.impl.background.systemalarm.RescheduleReceiver
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `androidx.window.extensions`, `androidx.window.sidecar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.apps.healthdata
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.apps.healthdata
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~_lBv4sT_yKRtEJqDP82qVQ==/com.google.android.apps.healthdata-zyiWCMtoB5zDxdoPX33SpA==/base.apk .` and decompile using `jadx -d out com.google.android.apps.healthdata.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.apps.healthdata` or shared UID `10154`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s healthdata:V`
