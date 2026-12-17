# Deep Reverse Engineering Analysis: `com.google.android.ext.services`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `apex_modules` | **Partition**: `apex`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.ext.services` |
| **Label** | `Android Services Library` |
| **APK Path** | `/apex/com.android.extservices/priv-app/GoogleExtServices@351524040/GoogleExtServices.apk` |
| **APK Size** | `6.23 MB` (`6,533,963` bytes) |
| **SHA-256** | `1c624f7b860da8c9a119d117beba355f6a3bafc0070befdba9b833fc7a8ee7b7` |
| **Version** | `aml_ext_351524040` (code `351524040`) |
| **SDK** | min `N/A` / target `35` |
| **Native ABIs** | `arm64-v8a` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `1,587` | **Methods**: `7,287` | **Fields**: `3,376` | **Strings**: `9,163`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `kotlinx.coroutines` | `91` |
| `androidx.room` | `79` |
| `androidx.work.impl` | `71` |
| `com.google.common.util` | `70` |
| `com.android.textclassifier.protobuf` | `66` |
| `com.android.textclassifier.downloader` | `64` |
| `androidx.work` | `61` |
| `com.google.common.collect` | `50` |
| `androidx.work.impl.model` | `47` |
| `androidx.work.impl.constraints` | `46` |
| `com.android.textclassifier.common` | `44` |
| `com.android.textclassifier` | `35` |
| `com.google.android.downloader` | `34` |
| `kotlinx.coroutines.internal` | `34` |
| `kotlinx.coroutines.flow` | `33` |
| `kotlinx.coroutines.flow.internal` | `32` |
| `com.google.common.base` | `31` |
| `androidx.work.impl.utils` | `30` |
| `kotlinx.coroutines.channels` | `30` |
| `androidx.appsearch.app` | `29` |
| `kotlin.collections` | `28` |
| `androidx.work.impl.background` | `27` |
| `com.google.android.textclassifier` | `26` |
| `androidx.room.coroutines` | `25` |
| `com.google.common.hash` | `24` |
| `kotlin.jvm.functions` | `23` |
| `androidx.room.util` | `22` |
| `androidx.concurrent.futures` | `20` |
| `kotlin.jvm.internal` | `20` |
| `kotlin` | `18` |
| `androidx.profileinstaller` | `18` |
| `android.ext.services.notification` | `17` |
| `androidx.appsearch.platformstorage.converter` | `16` |
| `androidx.sqlite.db.framework` | `16` |
| `kotlin.text` | `16` |

### AIDL / Binder IPC Stubs

- `androidx.room.IMultiInstanceInvalidationCallback$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationService$Stub$Proxy`
- `com.android.textclassifier.downloader.IModelDownloaderCallback$Stub$Proxy`
- `com.android.textclassifier.downloader.IModelDownloaderService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `1` | **Services**: `14` | **Receivers**: `10` | **Providers**: `0`
- **Uses Permissions**: `15` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Activities (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.textclassifier.notification.CopyCodeActivity` | `false` | — |

### Services (`14`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `android.ext.services.storage.CacheQuotaServiceImpl` | `true` | — |
| `android.ext.services.resolver.LRResolverRankerService` | `true` | — |
| `android.ext.services.notification.Assistant` | `true` | — |
| `android.ext.services.autofill.AutofillFieldClassificationServiceImpl` | `true` | — |
| `android.ext.services.watchdog.ExplicitHealthCheckServiceImpl` | `true` | — |
| `com.android.textclassifier.DefaultTextClassifierService` | `true` | — |
| `com.android.textclassifier.downloader.ModelDownloaderService` | `false` | — |
| `android.ext.services.autofill.InlineSuggestionRenderServiceImpl` | `true` | — |
| `android.ext.services.displayhash.DisplayHashingServiceImpl` | `true` | — |
| `android.ext.services.common.AdServicesAppsearchDeleteJob` | `false` | — |
| `androidx.work.impl.background.systemalarm.SystemAlarmService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |

### Broadcast Receivers (`10`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `android.ext.services.common.AdServicesFilesCleanupBootCompleteReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` | `false` | `android.intent.action.ACTION_POWER_CONNECTED`, `android.intent.action.ACTION_POWER_DISCONNECTED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` | `false` | `android.intent.action.BATTERY_OKAY`, `android.intent.action.BATTERY_LOW` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` | `false` | `android.intent.action.DEVICE_STORAGE_LOW`, `android.intent.action.DEVICE_STORAGE_OK` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` | `false` | — |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Custom Permissions Declared

- `android.ext.services.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.TRANSLATE`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`3`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libextservices_jni.so` | `281.3 KB` |
| `lib/arm64-v8a/libnativehelper_compat_libc++.so` | `34.7 KB` |
| `lib/arm64-v8a/libtextclassifier.so` | `3.91 MB` |

### Bundled Assets (`4` total, top 40 shown)

- `assets/NOTICE.html.gz` (`79.0 KB`)
- `assets/textclassifier/actions_suggestions.universal.model` (`141.1 KB`)
- `assets/textclassifier/annotator.universal.model` (`212.2 KB`)
- `assets/textclassifier/lang_id.model` (`363.9 KB`)

