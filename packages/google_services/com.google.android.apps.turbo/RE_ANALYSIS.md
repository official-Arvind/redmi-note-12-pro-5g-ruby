# Deep Reverse Engineering Analysis: `com.google.android.apps.turbo`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.apps.turbo` |
| **Label** | `Device Health Services` |
| **APK Path** | `/product/priv-app/Turbo/Turbo.apk` |
| **APK Size** | `8.77 MB` (`9,195,936` bytes) |
| **SHA-256** | `3fb52de6963b9faef718ac32469bedb5328ef9f15951847e36a02c8d98519ca7` |
| **Version** | `1.27.0.633116649.android` (code `10270141`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `2`
- **Total Classes**: `4,860` | **Methods**: `32,237` | **Fields**: `14,836` | **Strings**: `22,655`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `(default)` | `3917` |
| `androidx.car.app.model` | `100` |
| `j$.util` | `71` |
| `org.chromium.net` | `56` |
| `j$.util.stream` | `49` |
| `j$.nio.file` | `45` |
| `j$.nio.file.attribute` | `42` |
| `androidx.car.app` | `41` |
| `j$.time.chrono` | `38` |
| `com.google.android.apps` | `36` |
| `j$.time` | `35` |
| `j$.util.concurrent` | `32` |
| `j$.time.format` | `31` |
| `androidx.car.app.navigation` | `30` |
| `com.google.android.libraries` | `25` |
| `j$.time.temporal` | `23` |
| `com.google.android.gms` | `22` |
| `com.google.android.material` | `22` |
| `android.support.v7.widget` | `19` |
| `j$.desugar.sun.nio` | `17` |
| `java.util.function` | `17` |
| `androidx.car.app.hardware` | `15` |
| `androidx.preference` | `15` |
| `androidx.car.app.media` | `12` |
| `j$.util.function` | `12` |
| `androidx.media` | `9` |
| `j$.time.zone` | `9` |
| `androidx.car.app.messaging` | `8` |
| `androidx.work.impl.background` | `8` |
| `java.nio.file` | `7` |
| `androidx.car.app.serialization` | `6` |
| `androidx.work` | `6` |
| `org.tensorflow.lite` | `6` |
| `androidx.car.app.suggestion` | `5` |
| `androidx.window.area.reflectionguard` | `5` |

### AIDL / Binder IPC Stubs

- `androidx.car.app.IAppHost$Stub`
- `androidx.car.app.IAppHost$Stub$Proxy`
- `androidx.car.app.IAppManager$Stub`
- `androidx.car.app.IAppManager$Stub$Proxy`
- `androidx.car.app.ICarApp$Stub`
- `androidx.car.app.ICarApp$Stub$Proxy`
- `androidx.car.app.ICarHost$Stub`
- `androidx.car.app.ICarHost$Stub$Proxy`
- `androidx.car.app.IOnDoneCallback$Stub`
- `androidx.car.app.IOnDoneCallback$Stub$Proxy`
- `androidx.car.app.IOnRequestPermissionsListener$Stub`
- `androidx.car.app.IOnRequestPermissionsListener$Stub$Proxy`
- `androidx.car.app.IStartCarApp$Stub`
- `androidx.car.app.IStartCarApp$Stub$Proxy`
- `androidx.car.app.ISurfaceCallback$Stub`
- `androidx.car.app.ISurfaceCallback$Stub$Proxy`
- `androidx.car.app.constraints.IConstraintHost$Stub`
- `androidx.car.app.constraints.IConstraintHost$Stub$Proxy`
- `androidx.car.app.media.ICarAudioCallback$Stub`
- `androidx.car.app.media.ICarAudioCallback$Stub$Proxy`
- `androidx.car.app.media.IMediaPlaybackHost$Stub`
- `androidx.car.app.media.IMediaPlaybackHost$Stub$Proxy`
- `androidx.car.app.messaging.model.IConversationCallback$Stub`
- `androidx.car.app.messaging.model.IConversationCallback$Stub$Proxy`
- `androidx.car.app.model.IAlertCallback$Stub`
- `androidx.car.app.model.IAlertCallback$Stub$Proxy`
- `androidx.car.app.model.IInputCallback$Stub`
- `androidx.car.app.model.IInputCallback$Stub$Proxy`
- `androidx.car.app.model.IOnCheckedChangeListener$Stub`
- `androidx.car.app.model.IOnCheckedChangeListener$Stub$Proxy`
- `androidx.car.app.model.IOnClickListener$Stub`
- `androidx.car.app.model.IOnClickListener$Stub$Proxy`
- `androidx.car.app.model.IOnContentRefreshListener$Stub`
- `androidx.car.app.model.IOnContentRefreshListener$Stub$Proxy`
- `androidx.car.app.model.IOnItemVisibilityChangedListener$Stub`
- `androidx.car.app.model.IOnItemVisibilityChangedListener$Stub$Proxy`
- `androidx.car.app.model.IOnSelectedListener$Stub`
- `androidx.car.app.model.IOnSelectedListener$Stub$Proxy`
- `androidx.car.app.model.ISearchCallback$Stub`
- `androidx.car.app.model.ISearchCallback$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `7` | **Services**: `21` | **Receivers**: `29` | **Providers**: `9`
- **Uses Permissions**: `24` | **Custom Permissions**: `6` | **Shared Libraries**: `3`

### Activities (`7`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.apps.turbo.cleardata.ClearDataActivity` | `true` | — |
| `com.google.android.apps.turbo.nudges.logging.NotificationLoggerActivity` | `false` | — |
| `com.google.android.apps.turbo.utils.TrampolineActivity` | `false` | — |
| `com.google.android.gms.auth.api.signin.internal.SignInHubActivity` | `false` | — |
| `com.google.android.gms.common.api.GoogleApiActivity` | `false` | — |
| `com.google.android.libraries.smartbattery.brightness.cleardata.SSBClearDataActivity` | `false` | — |
| `androidx.car.app.CarAppPermissionActivity` | `false` | — |

### Services (`21`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService` | `false` | — |
| `com.google.android.apps.turbo.deadline.library.DeadlineUpdateJobService` | `false` | — |
| `com.google.android.apps.turbo.deadline.library.BatteryFlagService` | `false` | — |
| `com.google.android.apps.turbo.nudges.broadcasts.BatteryHistoryLoggerJobService` | `false` | — |
| `com.google.android.apps.turbo.nudges.battery.PeriodicMaintenanceWindowService` | `false` | — |
| `com.google.android.apps.turbo.nudges.battery.DatabaseCleanupJobService` | `false` | — |
| `com.google.android.apps.turbo.nudges.battery.LoggingPermissionsJobService` | `false` | — |
| `com.google.android.apps.turbo.poweranomalyservice.PasMonitorJobService` | `false` | — |
| `com.google.android.gms.auth.api.signin.RevocationBoundService` | `true` | — |
| `com.google.android.libraries.smartbattery.appusage.library.AppStandbyEnabledChangedJob` | `false` | — |
| `com.google.android.libraries.smartbattery.appusage.library.EvaluateAppBucketsJob` | `false` | — |
| `com.google.android.libraries.smartbattery.appusage.library.InferAppBucketsJob` | `false` | — |
| `com.google.android.libraries.smartbattery.appusage.library.TrainModelJob` | `false` | — |
| `com.google.android.libraries.smartbattery.brightness.library.UpdateOfflineModelJob` | `true` | — |
| `com.google.android.libraries.smartbattery.common.phenotype.UpdatePhenotypeFlagsJob` | `true` | — |
| `android.net.http.MetaDataHolder` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `androidx.work.impl.background.systemalarm.SystemAlarmService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `com.google.android.build.data.PropertiesServiceHolder` | `false` | — |

### Broadcast Receivers (`29`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.apps.turbo.deadline.library.BootReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.turbo.deadline.library.PhenotypeCommittedReceiver` | `false` | — |
| `com.google.android.apps.turbo.deadline.library.DeadlineUpdateReceiver` | `false` | `android.app.action.NEXT_ALARM_CLOCK_CHANGED`, `android.intent.action.BATTERY_LEVEL_CHANGED` |
| `com.google.android.apps.turbo.nudges.broadcasts.BatteryStatusChangedReceiver` | `false` | `android.intent.action.BATTERY_LEVEL_CHANGED`, `android.intent.action.BOOT_COMPLETED` |
| `com.google.android.apps.turbo.nudges.broadcasts.BatterySaverChangedReceiver` | `true` | — |
| `com.google.android.apps.turbo.nudges.phenotype.PhenotypeChangedReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.turbo.poweranomalyservice.PasPhenotypeReceiver` | `false` | — |
| `com.google.android.apps.turbo.poweranomalyservice.PasAlarmReceiver` | `false` | — |
| `com.google.android.apps.turbo.powerbrain.controller.BootReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.turbo.utils.TurboNotificationReceiver` | `false` | — |
| `com.google.android.libraries.performance.primes.transmitter.LifeboatReceiver` | `false` | — |
| `com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver` | `true` | `android.accounts.action.ACCOUNT_REMOVED` |
| `com.google.android.libraries.phenotype.client.stable.PhenotypeUpdateBackgroundBroadcastReceiver` | `true` | — |
| `com.google.android.libraries.smartbattery.appusage.features.TimeChangedReceiver` | `true` | `android.intent.action.DATE_CHANGED`, `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED` |
| `com.google.android.libraries.smartbattery.appusage.library.BootReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.libraries.smartbattery.appusage.library.PhenotypeUpdatedReceiver` | `false` | — |
| `com.google.android.libraries.smartbattery.brightness.cleardata.ResetBrightnessReceiver` | `true` | — |
| `com.google.android.libraries.smartbattery.brightness.library.BootReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.libraries.smartbattery.brightness.library.PhenotypeUpdatedReceiver` | `false` | — |
| `com.google.android.libraries.smartbattery.common.phenotype.PhenotypeBroadcastReceiver` | `true` | — |
| `androidx.car.app.notification.CarAppNotificationBroadcastReceiver` | `false` | — |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` | `false` | `android.intent.action.ACTION_POWER_CONNECTED`, `android.intent.action.ACTION_POWER_DISCONNECTED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` | `false` | `android.intent.action.BATTERY_OKAY`, `android.intent.action.BATTERY_LOW` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` | `false` | `android.intent.action.DEVICE_STORAGE_LOW`, `android.intent.action.DEVICE_STORAGE_OK` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` | `false` | — |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |

### Content Providers (`9`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.car.app.connection.provider` | `implicit` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.google.android.apps.turbo.deadline.library.BatteryHealthContentProvider` | `true` | — |
| `com.google.android.apps.turbo.deadline.library.BatteryHealthExtContentProvider` | `true` | — |
| `com.google.android.apps.turbo.nudges.battery.provider.EstimatedTimeRemainingProvider` | `true` | — |
| `com.google.android.apps.turbo.powerbrain.controller.PowerBrainDumpProvider` | `false` | — |
| `com.google.android.apps.turbo.powerbrain.datasaver.BucketContentProvider` | `false` | — |
| `com.google.android.libraries.smartbattery.appusage.preferences.LastPredictions$LastPredictionsProvider` | `false` | — |
| `com.google.android.libraries.smartbattery.appusage.provider.AppUsageProvider` | `false` | — |

### Custom Permissions Declared

- `com.google.android.apps.maps`
- `com.google.android.apps.turbo.BATTERY_DATA`
- `com.google.android.apps.turbo.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.google.android.apps.turbo.TurboApplication`
- `com.google.android.geo.API_KEY`
- `com.google.android.gms.version`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `org.apache.http.legacy`

## 4. System Integration & Hook Surface (Extracted from DEX)

### ContentProvider URIs

- `content://com.google.android.apps.turbo.estimated_time_remaining`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://settings/secure/adaptive_charging_enabled`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LEVEL_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.DATE_CHANGED`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.MAIN`
- `android.intent.action.MY_PACKAGE_REPLACED`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`
- `android.intent.action.VIEW_DOWNLOADS`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`1`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libtensorflowlite_jni.so` | `3.08 MB` |

### Bundled Assets (`12` total, top 40 shown)

- `assets/DailyDischargeModel.rawproto` (`0.8 KB`)
- `assets/WeekdayWeekendDischargeModel.rawproto` (`1.5 KB`)
- `assets/_kotlin` (`0.0 KB`)
- `assets/dexopt/baseline.prof` (`0.5 KB`)
- `assets/dexopt/baseline.profm` (`0.1 KB`)
- `assets/empty_asset_generated_by_bazel~` (`0.0 KB`)
- `assets/phenotype/com_google_android_apps_internal_zebedee_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_apps_turbo_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_gms_icing_mdd_package_metadata.binarypb` (`0.0 KB`)
- `assets/phenotype/com_google_android_libraries_consentverifier_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_performance_primes_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_personalization_footprints_package_metadata.binarypb` (`0.1 KB`)

