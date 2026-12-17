# Deep Reverse Engineering Analysis: `com.google.android.adservices.api`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `apex_modules` | **Partition**: `apex`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.adservices.api` |
| **Label** | `Ad Privacy` |
| **APK Path** | `/apex/com.android.adservices/priv-app/AdServicesApkGoogle@351524100/AdServicesApkGoogle.apk` |
| **APK Size** | `17.56 MB` (`18,410,824` bytes) |
| **SHA-256** | `45d270d4d1d5fb37a83d3ea0832a93e8efd7199bd8de0aa737ad65eca08ced75` |
| **Version** | `15` (code `35`) |
| **SDK** | min `N/A` / target `35` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `8,993` | **Methods**: `56,793` | **Fields**: `23,293` | **Strings**: `56,845`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.adservices.service` | `2622` |
| `com.android.adservices.data` | `943` |
| `com.google.android.libraries` | `540` |
| `com.google.android.material` | `378` |
| `com.android.adservices.ui` | `210` |
| `com.google.protobuf` | `159` |
| `com.google.cobalt` | `150` |
| `com.google.common.collect` | `144` |
| `androidx.appcompat.widget` | `132` |
| `com.google.mobiledatadownload` | `130` |
| `androidx.fragment.app` | `127` |
| `com.google.common.util` | `125` |
| `kotlinx.coroutines` | `125` |
| `private_join_and_compute.anonymous_counting_tokens` | `120` |
| `androidx.recyclerview.widget` | `109` |
| `androidx.core.view` | `106` |
| `com.android.cobalt.data` | `104` |
| `androidx.datastore.core` | `102` |
| `com.android.adservices.shared` | `96` |
| `com.google.common.cache` | `90` |
| `androidx.lifecycle` | `85` |
| `androidx.room` | `84` |
| `androidx.transition` | `71` |
| `private_join_and_compute.proto` | `70` |
| `com.google.common.base` | `65` |
| `com.google.android.downloader` | `61` |
| `androidx.activity` | `59` |
| `androidx.emoji2.text` | `57` |
| `com.google.mobiledatadownload.internal` | `55` |
| `com.android.adservices.download` | `53` |
| `androidx.appsearch.app` | `52` |
| `com.android.adservices.ohttp` | `49` |
| `kotlinx.coroutines.internal` | `48` |
| `kotlin.collections` | `46` |
| `androidx.constraintlayout.core.widgets` | `42` |

### AIDL / Binder IPC Stubs

- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationService$Stub`
- `androidx.room.IMultiInstanceInvalidationService$Stub$Proxy`
- `org.chromium.android_webview.js_sandbox.common.IJsSandboxConsoleCallback$Stub`
- `org.chromium.android_webview.js_sandbox.common.IJsSandboxIsolate$Stub`
- `org.chromium.android_webview.js_sandbox.common.IJsSandboxIsolate$Stub$Proxy`
- `org.chromium.android_webview.js_sandbox.common.IJsSandboxIsolateCallback$Stub`
- `org.chromium.android_webview.js_sandbox.common.IJsSandboxIsolateClient$Stub`
- `org.chromium.android_webview.js_sandbox.common.IJsSandboxIsolateSyncCallback$Stub`
- `org.chromium.android_webview.js_sandbox.common.IJsSandboxService$Stub`
- `org.chromium.android_webview.js_sandbox.common.IJsSandboxService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `7` | **Services**: `40` | **Receivers**: `2` | **Providers**: `4`
- **Uses Permissions**: `16` | **Custom Permissions**: `14` | **Shared Libraries**: `4`

### Activities (`7`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.adservices.ui.settings.activities.AdServicesSettingsMainActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.adservices.ui.settings.activities.TopicsActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.adservices.ui.settings.activities.BlockedTopicsActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.adservices.ui.settings.activities.AppsActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.adservices.ui.settings.activities.BlockedAppsActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.adservices.ui.settings.activities.MeasurementActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.adservices.ui.notifications.ConsentNotificationActivity` | `true` | `android.intent.category.DEFAULT` |

### Services (`40`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.adservices.adselection.AdSelectionService` | `true` | — |
| `com.android.adservices.customaudience.CustomAudienceService` | `true` | — |
| `com.android.adservices.signals.ProtectedSignalsService` | `true` | — |
| `com.android.adservices.topics.TopicsService` | `true` | — |
| `com.android.adservices.adid.AdIdService` | `true` | — |
| `com.android.adservices.appsetid.AppSetIdService` | `true` | — |
| `com.android.adservices.measurement.MeasurementService` | `true` | — |
| `com.android.adservices.common.AdServicesCommonService` | `true` | — |
| `com.android.adservices.shell.AdServicesShellCommandService` | `true` | — |
| `com.android.adservices.spe.AdServicesJobService` | `implicit` | — |
| `com.android.adservices.service.MaintenanceJobService` | `implicit` | — |
| `com.android.adservices.service.topics.EpochJobService` | `implicit` | — |
| `com.android.adservices.download.MddJobService` | `implicit` | — |
| `com.android.adservices.service.encryptionkey.EncryptionKeyJobService` | `implicit` | — |
| `com.android.adservices.service.common.ConsentNotificationJobService` | `implicit` | — |
| `com.android.adservices.service.measurement.reporting.EventReportingJobService` | `implicit` | — |
| `com.android.adservices.service.measurement.reporting.DebugReportingJobService` | `implicit` | — |
| `com.android.adservices.service.measurement.reporting.VerboseDebugReportingJobService` | `implicit` | — |
| `com.android.adservices.service.measurement.reporting.EventFallbackReportingJobService` | `implicit` | — |
| `com.android.adservices.service.measurement.reporting.AggregateReportingJobService` | `implicit` | — |
| `com.android.adservices.service.measurement.reporting.AggregateFallbackReportingJobService` | `implicit` | — |
| `com.android.adservices.service.measurement.reporting.ImmediateAggregateReportingJobService` | `implicit` | — |
| `com.android.adservices.service.measurement.reporting.ReportingJobService` | `implicit` | — |
| `com.android.adservices.service.measurement.attribution.AttributionJobService` | `implicit` | — |
| `com.android.adservices.service.measurement.attribution.AttributionFallbackJobService` | `implicit` | — |
| `com.android.adservices.service.measurement.DeleteExpiredJobService` | `implicit` | — |
| `com.android.adservices.service.measurement.DeleteUninstalledJobService` | `implicit` | — |
| `com.android.adservices.service.customaudience.BackgroundFetchJobService` | `implicit` | — |
| `com.android.adservices.service.customaudience.ScheduleCustomAudienceUpdateJobService` | `implicit` | — |
| `com.android.adservices.service.adselection.debug.DebugReportSenderJobService` | `implicit` | — |
| `com.android.adservices.service.signals.PeriodicEncodingJobService` | `implicit` | — |
| `com.android.adservices.service.kanon.KAnonSignJoinBackgroundJobService` | `implicit` | — |
| `com.android.adservices.service.adselection.encryption.BackgroundKeyFetchJobService` | `implicit` | — |
| `com.android.adservices.service.measurement.registration.AsyncRegistrationQueueJobService` | `implicit` | — |
| `com.android.adservices.service.measurement.registration.AsyncRegistrationFallbackJobService` | `implicit` | — |
| `com.android.adservices.service.measurement.reporting.VerboseDebugReportingFallbackJobService` | `implicit` | — |
| `com.android.adservices.service.measurement.reporting.DebugReportingFallbackJobService` | `implicit` | — |
| `com.android.adservices.cobalt.CobaltJobService` | `implicit` | — |
| `com.android.adservices.service.common.AdPackageDenyPreProcessJobService` | `implicit` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |

### Broadcast Receivers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.adservices.service.common.PackageChangedReceiver` | `true` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.adservices.service.common.AdServicesInternalProvider` | `false` | — |
| `com.android.adservices.service.measurement.attribution.TriggerContentProvider` | `false` | — |
| `com.android.adservices.service.measurement.registration.AsyncRegistrationContentProvider` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `android.permission.ACCESS_ADSERVICES_AD_ID`
- `android.permission.ACCESS_ADSERVICES_AD_SELECTION`
- `android.permission.ACCESS_ADSERVICES_ATTRIBUTION`
- `android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE`
- `android.permission.ACCESS_ADSERVICES_MANAGER`
- `android.permission.ACCESS_ADSERVICES_PROTECTED_SIGNALS`
- `android.permission.ACCESS_ADSERVICES_STATE`
- `android.permission.ACCESS_ADSERVICES_TOPICS`
- `android.permission.ACCESS_PRIVILEGED_ADSERVICES_COBALT_UPLOAD`
- `android.permission.ACCESS_PRIVILEGED_AD_ID`
- `android.permission.ACCESS_PRIVILEGED_APP_SET_ID`
- `android.permission.MODIFY_ADSERVICES_STATE`
- `android.permission.UPDATE_PRIVILEGED_AD_ID`
- `com.android.adservices.api.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

### Shared & Native Library Dependencies

- `android.content.pm.LOGGING_PARENT`
- `android.ext.adservices`
- `androidx.window.extensions`
- `androidx.window.sidecar`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_DATA_CLEARED`
- `android.intent.action.PACKAGE_FULLY_REMOVED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`10` total, top 40 shown)

- `assets/NOTICE.html.gz` (`84.4 KB`)
- `assets/classifier/classifier_assets_metadata.json` (`1.1 KB`)
- `assets/classifier/classifier_input_config.txt` (`0.0 KB`)
- `assets/classifier/labels_topics.txt` (`2.6 KB`)
- `assets/classifier/model.tflite` (`1.47 MB`)
- `assets/classifier/precomputed_app_list.csv` (`348.6 KB`)
- `assets/classifier/stopwords.txt` (`0.0 KB`)
- `assets/classifier/topic_id_to_name.csv` (`21.2 KB`)
- `assets/cobalt/Android.bp` (`0.1 KB`)
- `assets/cobalt/cobalt_registry.binarypb` (`14.8 KB`)

### `res/xml/` Configuration Files (`1`)

- `res/xml/m3_button_group_child_size_change.xml` (`572` B)

