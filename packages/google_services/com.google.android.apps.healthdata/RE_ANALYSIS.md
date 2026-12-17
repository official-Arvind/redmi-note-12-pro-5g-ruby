# Deep Reverse Engineering Analysis: `com.google.android.apps.healthdata`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.apps.healthdata` |
| **Label** | `Health Connect` |
| **APK Path** | `/data/app/~~_lBv4sT_yKRtEJqDP82qVQ==/com.google.android.apps.healthdata-zyiWCMtoB5zDxdoPX33SpA==/base.apk` |
| **APK Size** | `7.40 MB` (`7,760,260` bytes) |
| **SHA-256** | `52205a06f1eca512d3d6a864127cd46ea74dcf7c353044ba2807bb10826c91b2` |
| **Version** | `2026.10.01.00.release` (code `283955`) |
| **SDK** | min `N/A` / target `36` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `3`
- **Total Classes**: `8,103` | **Methods**: `55,103` | **Fields**: `26,788` | **Strings**: `30,796`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `(default)` | `7147` |
| `j$.util.stream` | `145` |
| `com.google.android.apps` | `103` |
| `j$.util` | `78` |
| `org.chromium.net` | `66` |
| `j$.nio.file.attribute` | `51` |
| `j$.nio.file` | `51` |
| `com.google.android.material` | `38` |
| `j$.time.chrono` | `36` |
| `j$.time` | `34` |
| `com.google.android.gms` | `30` |
| `j$.util.concurrent` | `28` |
| `j$.time.format` | `26` |
| `j$.time.temporal` | `24` |
| `java.util.function` | `20` |
| `android.support.v7.widget` | `19` |
| `j$.desugar.sun.nio` | `17` |
| `androidx.preference` | `15` |
| `j$.util.function` | `14` |
| `com.google.android.libraries` | `12` |
| `androidx.media` | `9` |
| `com.android.settingslib.widget` | `8` |
| `java.nio.file` | `8` |
| `j$.time.zone` | `8` |
| `com.google.apps.tiktok` | `7` |
| `j$.nio.channels` | `7` |
| `android.net.http` | `5` |
| `androidx.work` | `5` |
| `android.app` | `3` |
| `android.support.v7.view` | `3` |
| `android.view` | `3` |
| `androidx.core.app` | `3` |
| `androidx.health.platform.client` | `3` |
| `androidx.window.area.reflectionguard` | `3` |
| `androidx.window.extensions.core` | `3` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `17` | **Services**: `15` | **Receivers**: `14` | **Providers**: `2`
- **Uses Permissions**: `17` | **Custom Permissions**: `3` | **Shared Libraries**: `2`

### Activities (`17`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.apps.healthdata.data.ui.routes.RequestRouteActivity` | `implicit` | — |
| `com.google.android.apps.healthdata.denylist.ui.DeniedAppActivity` | `false` | — |
| `com.google.android.apps.healthdata.devicesecurity.ui.DeviceSecurityEducationActivity` | `false` | — |
| `com.google.android.apps.healthdata.home.phone.root.RootActivity` | `false` | — |
| `com.google.android.apps.healthdata.SettingsActivity1` | `true` | `android.intent.category.DEFAULT`, `android.intent.action.MAIN`, `android.intent.category.INFO` |
| `com.google.android.apps.healthdata.SettingsActivity2` | `true` | `com.android.settings.action.IA_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.healthdata.onboarding.ui.phone.OnboardingActivity` | `false` | — |
| `com.google.android.apps.healthdata.permissions.ui.requestpermissions.RequestPermissionsActivity` | `false` | — |
| `com.google.android.apps.healthdata.permissions.ui.requestpermissionsblocked.RequestPermissionsAppUpdateNeededActivity` | `false` | — |
| `com.google.android.play.core.common.PlayCoreDialogWrapperActivity` | `false` | — |
| `com.google.android.gms.common.api.GoogleApiActivity` | `false` | — |
| `com.google.android.libraries.social.licenses.LicenseMenuActivity` | `true` | — |
| `com.google.android.libraries.social.licenses.LicenseActivity` | `false` | — |
| `com.google.apps.tiktok.nav.gateway.AnimatedGatewayActivity` | `true` | — |
| `com.google.apps.tiktok.nav.gateway.GatewayActivity` | `true` | — |
| `com.google.android.apps.healthdata.deeplink.DefaultGateway` | `true` | `android.intent.category.DEFAULT`, `androidx.health.action.REQUEST_EXERCISE_ROUTE`, `android.intent.action.VIEW` |
| `com.google.android.apps.healthdata.deeplink.ShowMigrationInfo` | `true` | `android.intent.category.DEFAULT`, `android.health.connect.action.SHOW_MIGRATION_INFO` |

### Services (`15`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService` | `false` | — |
| `androidx.health.platform.client.impl.sdkservice.HealthDataSdkService` | `true` | — |
| `com.google.android.apps.healthdata.home.phone.quicksettings.QuickSettingsService` | `true` | `android.service.quicksettings.action.QS_TILE` |
| `com.google.android.apps.healthdata.logging.federatedanalytics.examplestoreoperations.HealthConnectExampleStoreService` | `false` | — |
| `com.google.android.apps.healthdata.service.androidx.HealthCoreService` | `true` | — |
| `com.google.android.gms.learning.internal.training.InAppJobService` | `false` | — |
| `com.google.android.gms.learning.internal.training.InAppTrainingService` | `false` | — |
| `com.google.android.libraries.directboot.DirectBootHelperService` | `false` | — |
| `com.google.apps.tiktok.concurrent.AndroidFuturesService` | `false` | — |
| `com.google.apps.tiktok.concurrent.InternalForegroundService` | `false` | — |
| `android.net.http.MetaDataHolder` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `com.google.android.build.data.PropertiesServiceHolder` | `false` | — |

### Broadcast Receivers (`14`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.apps.healthdata.maintenance.DailyMaintenanceReceiver_Receiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.healthdata.migration.MigrationReceiver_Receiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.health.connect.action.HEALTH_CONNECT_MIGRATION_READY`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.healthdata.permissions.autorevoke.AutoRevokePermissionsReceiver_Receiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.healthdata.storage.workers.CleanupRefreshReceiver_Receiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.healthdata.storage.workers.DailyRefreshDisplayDataReceiver_Receiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.healthdata.storage.workers.DataAccessLogCleanupRefreshReceiver_Receiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.libraries.appdoctor.AppDoctorReceiver` | `true` | — |
| `com.google.android.libraries.performance.primes.transmitter.LifeboatReceiver` | `false` | — |
| `com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver` | `true` | `android.accounts.action.ACCOUNT_REMOVED` |
| `com.google.android.libraries.phenotype.client.stable.PhenotypeUpdateBackgroundBroadcastReceiver` | `true` | — |
| `com.google.apps.tiktok.experiments.phenotype.ConfigurationUpdatedReceiver_Receiver` | `true` | — |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |

### Content Providers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.google.android.apps.healthdata.home.phone.searchindexables.HealthConnectSearchIndexablesProvider` | `true` | `android.content.action.SEARCH_INDEXABLES_PROVIDER` |

### Custom Permissions Declared

- `com.google.android.apps.healthdata.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.google.android.apps.healthdata.HealthCore_Application`
- `com.google.android.apps.healthdata.permission.START_ONBOARDING`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`

## 4. System Integration & Hook Surface (Extracted from DEX)

### ContentProvider URIs

- `content://com.google.android.gms.common.appdoctor/fixes`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.DELETE`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.MAIN`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`12` total, top 40 shown)

- `assets/dexopt/baseline.prof` (`0.5 KB`)
- `assets/dexopt/baseline.profm` (`0.1 KB`)
- `assets/embedded_allowlist_data.binaryproto` (`39.8 KB`)
- `assets/empty_asset_generated_by_bazel~` (`0.0 KB`)
- `assets/phenotype/com_google_android_gms_auth_account_client_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_gms_clearcut_client_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_consentverifier_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_performance_primes_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/healthdata_android_deny_list_package_metadata.binarypb` (`0.0 KB`)
- `assets/phenotype/healthdata_android_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/tiktok_device_package_metadata.binarypb` (`4.1 KB`)
- `assets/phenotype/tiktok_directboot_package_metadata.binarypb` (`4.1 KB`)

### `res/xml/` Configuration Files (`1`)

- `res/xml/splits0.xml` (`9588` B)

