# Deep Reverse Engineering Analysis: `com.google.android.syncadapters.calendar`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `hyperos_apps` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.syncadapters.calendar` |
| **Label** | `Google Calendar Sync` |
| **APK Path** | `/product/app/GoogleCalendarSyncAdapter/GoogleCalendarSyncAdapter.apk` |
| **APK Size** | `2.86 MB` (`3,000,164` bytes) |
| **SHA-256** | `767e4c9a2c6a57cf92e0518947481cd99da78321d81b83fa07813c0665d29c74` |
| **Version** | `2024.14.0-622676295-release` (code `2017400073`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `com.google.android.calendar.uid.shared` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `2`
- **Total Classes**: `7,071` | **Methods**: `33,214` | **Fields**: `20,839` | **Strings**: `40,605`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.libraries` | `1334` |
| `com.google.android.gms` | `471` |
| `io.grpc.internal` | `328` |
| `com.google.notifications.frontend` | `253` |
| `android.support.v7.widget` | `231` |
| `com.google.android.apps` | `224` |
| `com.google.common.collect` | `144` |
| `com.google.protobuf` | `137` |
| `io.grpc` | `134` |
| `com.google.notifications.backend` | `128` |
| `com.google.api.services` | `127` |
| `com.google.common.flogger` | `127` |
| `android.support.v4.app` | `112` |
| `com.google.api.client` | `108` |
| `kotlinx.coroutines` | `107` |
| `com.google.common.util` | `106` |
| `com.squareup.okhttp.internal` | `88` |
| `androidx.core.view` | `79` |
| `androidx.work` | `79` |
| `com.google.android.syncadapters` | `73` |
| `android.support.v7.app` | `70` |
| `androidx.work.impl` | `68` |
| `androidx.transition` | `62` |
| `androidx.lifecycle` | `60` |
| `android.support.v7.view` | `57` |
| `androidx.work.impl.model` | `54` |
| `com.google.common.base` | `54` |
| `kotlinx.coroutines.internal` | `54` |
| `org.chromium.net` | `54` |
| `googledata.experiments.mobile.gnp_android` | `51` |
| `androidx.work.impl.utils` | `50` |
| `com.google.apps.tiktok` | `50` |
| `j$.util` | `47` |
| `androidx.work.impl.constraints` | `46` |
| `androidx.core.app` | `44` |

### AIDL / Binder IPC Stubs

- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationService$Stub`
- `com.google.android.auth.IAuthManagerService$Stub$Proxy`
- `com.google.android.gms.auth.account.data.IGetTokenWithDetailsCallback$Stub`
- `com.google.android.gms.auth.account.data.IGoogleAuthService$Stub$Proxy`
- `com.google.android.gms.clearcut.internal.IClearcutLoggerCallbacks$Stub`
- `com.google.android.gms.clearcut.internal.IClearcutLoggerService$Stub$Proxy`
- `com.google.android.gms.common.api.internal.IStatusCallback$Stub`
- `com.google.android.gms.common.internal.IAccountAccessor$Stub`
- `com.google.android.gms.common.internal.IAccountAccessor$Stub$Proxy`
- `com.google.android.gms.common.internal.ICertData$Stub`
- `com.google.android.gms.common.internal.ICertData$Stub$Proxy`
- `com.google.android.gms.common.internal.IGmsCallbacks$Stub`
- `com.google.android.gms.common.internal.IGmsServiceBroker$Stub$Proxy`
- `com.google.android.gms.common.internal.IGoogleCertificatesApi$Stub$Proxy`
- `com.google.android.gms.common.internal.service.IClientTelemetryService$Stub$Proxy`
- `com.google.android.gms.dynamic.IObjectWrapper$Stub`
- `com.google.android.gms.dynamic.IObjectWrapper$Stub$Proxy`
- `com.google.android.gms.dynamite.IDynamiteLoader$Stub$Proxy`
- `com.google.android.gms.dynamite.IDynamiteLoaderV2$Stub$Proxy`
- `com.google.android.gms.phenotype.internal.IFlagUpdateListener$Stub`
- `com.google.android.gms.phenotype.internal.IGetStorageInfoCallbacks$Stub`
- `com.google.android.gms.phenotype.internal.IPhenotypeCallbacks$Stub`
- `com.google.android.gms.phenotype.internal.IPhenotypeService$Stub$Proxy`
- `com.google.android.gms.signin.internal.ISignInCallbacks$Stub`
- `com.google.android.gms.signin.internal.ISignInService$Stub$Proxy`
- `io.grpc.stub.ClientCalls$StubType`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `11` | **Receivers**: `18` | **Providers**: `1`
- **Uses Permissions**: `17` | **Custom Permissions**: `4` | **Shared Libraries**: `0`

### Services (`11`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.syncadapters.calendar.CalendarSyncAdapterService` | `false` | — |
| `com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService` | `false` | — |
| `com.google.android.libraries.notifications.entrypoints.scheduled.ScheduledTaskService` | `false` | — |
| `com.google.android.libraries.notifications.platform.executor.impl.GnpExecutorApiService` | `false` | — |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `android.net.http.MetaDataHolder` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `androidx.work.impl.background.systemalarm.SystemAlarmService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `com.google.android.build.data.PropertiesServiceHolder` | `false` | — |

### Broadcast Receivers (`18`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.syncadapters.calendar.chime.AppInstallBroadcastReceiver` | `true` | `android.intent.action.PACKAGE_FULLY_REMOVED` |
| `com.google.android.libraries.notifications.entrypoints.blockstatechanged.BlockStateChangedReceiver` | `true` | `android.app.action.APP_BLOCK_STATE_CHANGED`, `android.app.action.NOTIFICATION_CHANNEL_BLOCK_STATE_CHANGED`, `android.app.action.NOTIFICATION_CHANNEL_GROUP_BLOCK_STATE_CHANGED` |
| `com.google.android.libraries.notifications.entrypoints.systemtray.SystemTrayBroadcastReceiver` | `false` | — |
| `com.google.android.libraries.notifications.platform.entrypoints.accountchanged.AccountChangedReceiver` | `true` | — |
| `com.google.android.libraries.notifications.platform.entrypoints.push.PushReceiver` | `true` | `com.google.android.c2dm.intent.RECEIVE` |
| `com.google.android.libraries.notifications.platform.entrypoints.restart.RestartReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `com.google.android.libraries.notifications.platform.entrypoints.update.UpdateReceiver` | `true` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.libraries.performance.primes.transmitter.LifeboatReceiver` | `false` | — |
| `com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver` | `true` | `android.accounts.action.ACCOUNT_REMOVED` |
| `com.google.android.libraries.phenotype.client.stable.PhenotypeUpdateBackgroundBroadcastReceiver` | `true` | — |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` | `false` | `android.intent.action.ACTION_POWER_CONNECTED`, `android.intent.action.ACTION_POWER_DISCONNECTED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` | `false` | `android.intent.action.BATTERY_OKAY`, `android.intent.action.BATTERY_LOW` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` | `false` | `android.intent.action.DEVICE_STORAGE_LOW`, `android.intent.action.DEVICE_STORAGE_OK` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` | `false` | — |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `REQUIRE_SECURE_ENV`
- `com.google.android.gms.version`
- `com.google.android.syncadapters.calendar.CalendarSyncAdapterApplication`
- `com.google.android.syncadapters.calendar.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

## 4. System Integration & Hook Surface (Extracted from DEX)

### ContentProvider URIs

- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.MY_PACKAGE_REPLACED`
- `android.intent.action.PACKAGE_FULLY_REMOVED`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`8` total, top 40 shown)

- `assets/_kotlin` (`0.0 KB`)
- `assets/dexopt/baseline.prof` (`0.4 KB`)
- `assets/dexopt/baseline.profm` (`0.1 KB`)
- `assets/empty_asset_generated_by_bazel~` (`0.0 KB`)
- `assets/phenotype/com_google_android_libraries_consentverifier_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_notifications_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_notifications_platform_package_metadata.binarypb` (`0.9 KB`)
- `assets/phenotype/com_google_android_syncadapters_calendar_package_metadata.binarypb` (`0.1 KB`)

