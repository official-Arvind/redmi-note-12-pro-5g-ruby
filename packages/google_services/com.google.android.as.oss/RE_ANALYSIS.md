# Deep Reverse Engineering Analysis: `com.google.android.as.oss`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.as.oss` |
| **Label** | `Private Compute Services` |
| **APK Path** | `/data/app/~~kUsUBfFPj4tSHEm8N3Hmjw==/com.google.android.as.oss-YMxoWekMTiYF4EDZl5iSyA==/base.apk` |
| **APK Size** | `21.40 MB` (`22,435,825` bytes) |
| **SHA-256** | `a0673df04d90823e1a8653c838a5a9829e00df146ab9d8818b86abf313fe1b3e` |
| **Version** | `1.0.release.717856639` (code `87047`) |
| **SDK** | min `N/A` / target `35` |
| **Native ABIs** | `arm64-v8a` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `2`
- **Total Classes**: `5,770` | **Methods**: `38,754` | **Fields**: `20,307` | **Strings**: `23,674`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `(default)` | `4678` |
| `com.google.android.apps` | `484` |
| `j$.util` | `71` |
| `j$.util.stream` | `61` |
| `j$.nio.file` | `42` |
| `j$.time.chrono` | `38` |
| `j$.nio.file.attribute` | `35` |
| `j$.util.concurrent` | `34` |
| `j$.time` | `33` |
| `j$.time.format` | `31` |
| `com.google.android.material` | `29` |
| `j$.time.temporal` | `25` |
| `com.google.android.gms` | `22` |
| `android.support.v7.widget` | `19` |
| `java.util.function` | `18` |
| `j$.desugar.sun.nio` | `17` |
| `androidx.preference` | `15` |
| `com.google.android.libraries` | `10` |
| `j$.util.function` | `10` |
| `androidx.media` | `9` |
| `j$.time.zone` | `9` |
| `googledata.experiments.mobile.gmscore` | `7` |
| `java.nio.file` | `7` |
| `com.android.settingslib.widget` | `6` |
| `j$.nio.file.spi` | `4` |
| `j$.nio.channels` | `4` |
| `android.support.v7.view` | `3` |
| `androidx.core.app` | `3` |
| `androidx.window.area.reflectionguard` | `3` |
| `androidx.window.extensions.core` | `3` |
| `androidx.window.reflection` | `3` |
| `j$.adapter` | `3` |
| `j$.lang` | `3` |
| `androidx.core.graphics.drawable` | `2` |
| `android.support.v7.app` | `2` |

### AIDL / Binder IPC Stubs

- `com.google.android.apps.aicore.aidl.IAICoreService$Stub`
- `com.google.android.apps.aicore.aidl.IAICoreService$Stub$Proxy`
- `com.google.android.apps.aicore.aidl.IAiCoreServiceProvider$Stub`
- `com.google.android.apps.aicore.aidl.IAiCoreServiceProvider$Stub$Proxy`
- `com.google.android.apps.aicore.aidl.IAiCoreServiceProviderCallback$Stub`
- `com.google.android.apps.aicore.aidl.IAiCoreServiceProviderCallback$Stub$Proxy`
- `com.google.android.apps.aicore.aidl.IAstroboyResultCallback$Stub`
- `com.google.android.apps.aicore.aidl.IAstroboyResultCallback$Stub$Proxy`
- `com.google.android.apps.aicore.aidl.IAstroboyService$Stub`
- `com.google.android.apps.aicore.aidl.IAstroboyService$Stub$Proxy`
- `com.google.android.apps.aicore.aidl.IBaymaxResultCallback$Stub`
- `com.google.android.apps.aicore.aidl.IBaymaxResultCallback$Stub$Proxy`
- `com.google.android.apps.aicore.aidl.IBaymaxService$Stub`
- `com.google.android.apps.aicore.aidl.IBaymaxService$Stub$Proxy`
- `com.google.android.apps.aicore.aidl.ICancellationCallback$Stub`
- `com.google.android.apps.aicore.aidl.ICancellationCallback$Stub$Proxy`
- `com.google.android.apps.aicore.aidl.IDownloadListener$Stub`
- `com.google.android.apps.aicore.aidl.IDownloadListener$Stub$Proxy`
- `com.google.android.apps.aicore.aidl.IDownloadListener2$Stub`
- `com.google.android.apps.aicore.aidl.IDownloadListener2$Stub$Proxy`
- `com.google.android.apps.aicore.aidl.IImageDescriptionResultCallback$Stub`
- `com.google.android.apps.aicore.aidl.IImageDescriptionResultCallback$Stub$Proxy`
- `com.google.android.apps.aicore.aidl.IImageDescriptionResultWithInfoCallback$Stub`
- `com.google.android.apps.aicore.aidl.IImageDescriptionResultWithInfoCallback$Stub$Proxy`
- `com.google.android.apps.aicore.aidl.IImageDescriptionService$Stub`
- `com.google.android.apps.aicore.aidl.IImageDescriptionService$Stub$Proxy`
- `com.google.android.apps.aicore.aidl.IImageDescriptionStreamingCallback$Stub`
- `com.google.android.apps.aicore.aidl.IImageDescriptionStreamingCallback$Stub$Proxy`
- `com.google.android.apps.aicore.aidl.IImageEmbeddingCallback$Stub`
- `com.google.android.apps.aicore.aidl.IImageEmbeddingCallback$Stub$Proxy`
- `com.google.android.apps.aicore.aidl.IInfoExtractionResultWithInfoCallback$Stub`
- `com.google.android.apps.aicore.aidl.IInfoExtractionResultWithInfoCallback$Stub$Proxy`
- `com.google.android.apps.aicore.aidl.IInfoExtractionService$Stub`
- `com.google.android.apps.aicore.aidl.IInfoExtractionService$Stub$Proxy`
- `com.google.android.apps.aicore.aidl.IInfoExtractionStreamingCallback$Stub`
- `com.google.android.apps.aicore.aidl.IInfoExtractionStreamingCallback$Stub$Proxy`
- `com.google.android.apps.aicore.aidl.ILLMResultCallback$Stub`
- `com.google.android.apps.aicore.aidl.ILLMResultCallback$Stub$Proxy`
- `com.google.android.apps.aicore.aidl.ILLMResultWithInfoCallback$Stub`
- `com.google.android.apps.aicore.aidl.ILLMResultWithInfoCallback$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `7` | **Services**: `12` | **Receivers**: `3` | **Providers**: `0`
- **Uses Permissions**: `11` | **Custom Permissions**: `2` | **Shared Libraries**: `2`

### Activities (`7`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.apps.miphone.astrea.networkusage.ui.user.NetworkUsageLogActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.miphone.astrea.networkusage.ui.user.NetworkUsageItemDetailsActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.miphone.astrea.settings.licenses.LicenseMenuActivity` | `false` | — |
| `com.google.android.apps.miphone.astrea.settings.licenses.LicenseActivity` | `false` | — |
| `com.google.android.apps.miphone.astrea.settings.ui.PcsSettingsActivity` | `true` | `android.intent.action.APPLICATION_PREFERENCES` |
| `com.google.android.apps.miphone.astrea.survey.service.SurveyConfirmActivity` | `true` | — |
| `com.google.android.gms.common.api.GoogleApiActivity` | `false` | — |

### Services (`12`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService` | `false` | — |
| `com.google.android.apps.miphone.astrea.ai.service.GenAiInferenceService` | `true` | — |
| `com.google.android.apps.miphone.astrea.common.jobs.HeartbeatService` | `true` | — |
| `com.google.android.apps.miphone.astrea.fl.brella.service.AstreaExampleStoreService` | `false` | — |
| `com.google.android.apps.miphone.astrea.fl.brella.service.AstreaResultHandlingService` | `false` | — |
| `com.google.android.apps.miphone.astrea.grpc.AstreaGrpcService` | `true` | — |
| `com.google.android.apps.miphone.astrea.networkusage.db.impl.NetworkUsageLogTtlService` | `true` | — |
| `com.google.android.gms.learning.internal.training.InAppJobService` | `false` | — |
| `com.google.android.gms.learning.internal.training.InAppTrainingService` | `false` | — |
| `android.net.http.MetaDataHolder` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `com.google.android.build.data.PropertiesServiceHolder` | `false` | — |

### Broadcast Receivers (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.apps.miphone.astrea.common.broadcastreceivers.BootCompletedBroadcastReceiver` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver` | `true` | `android.accounts.action.ACCOUNT_REMOVED` |
| `com.google.android.libraries.phenotype.client.stable.PhenotypeUpdateBackgroundBroadcastReceiver` | `true` | — |

### Custom Permissions Declared

- `com.google.android.apps.miphone.astrea.PrivateComputeServicesApplication`
- `com.google.android.as.oss.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`

## 4. System Integration & Hook Surface (Extracted from DEX)

### ContentProvider URIs

- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`

### Framework / Broadcast Actions

- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`2`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libclient_android_jni.so` | `747.1 KB` |
| `lib/arm64-v8a/libpcs_tensorflow_jni.so` | `14.23 MB` |

### Bundled Assets (`25` total, top 40 shown)

- `assets/AmbientContextPolicy_FederatedCompute_ASI_PROD.binarypb` (`1.3 KB`)
- `assets/AppLaunchPredictionMetricsPolicy_FederatedCompute_ASI_PROD.binarypb` (`0.8 KB`)
- `assets/AutofillPolicy_FederatedCompute_ASI_PROD.binarypb` (`2.2 KB`)
- `assets/ContentCapturePerformanceDataPolicy_FederatedCompute_ASI_PROD.binarypb` (`1.2 KB`)
- `assets/GPPServicePolicyV2_FederatedCompute_GPPS_PROD.binarypb` (`0.4 KB`)
- `assets/GPPServicePolicy_FederatedCompute_GPPS_PROD.binarypb` (`0.6 KB`)
- `assets/LiveTranslatePolicy_FederatedCompute_ASI_PROD.binarypb` (`3.2 KB`)
- `assets/NowPlayingUsagePolicy_FederatedCompute_ASI_PROD.binarypb` (`0.8 KB`)
- `assets/PecanContextPolicy_FederatedCompute_ASI_PROD.binarypb` (`1.2 KB`)
- `assets/PecanConversationFragmentEventPolicy_FederatedCompute_ASI_PROD.binarypb` (`0.9 KB`)
- `assets/PecanConversationThreadEventPolicy_FederatedCompute_ASI_PROD.binarypb` (`0.8 KB`)
- `assets/PecanLatencyAnalyticsEventPolicy_FederatedCompute_ASI_PROD.binarypb` (`0.8 KB`)
- `assets/PecanMessageEventPolicy_FederatedCompute_ASI_PROD.binarypb` (`0.8 KB`)
- `assets/PecanUsageEventPolicy_FederatedCompute_ASI_PROD.binarypb` (`0.7 KB`)
- `assets/PlatformLoggingPolicy_FederatedCompute_PCS_RELEASE.binarypb` (`0.4 KB`)
- `assets/SafecommsPolicy_FederatedCompute_ASI_PROD.binarypb` (`1.4 KB`)
- `assets/SearchPolicy_FederatedCompute_ASI_PROD.binarypb` (`0.8 KB`)
- `assets/SmartSelectAnalyticsPolicy_FederatedCompute_ASI_PROD.binarypb` (`0.9 KB`)
- `assets/SmartSelectLearningPolicy_FederatedCompute_ASI_PROD.binarypb` (`0.9 KB`)
- `assets/ToastQueryPolicy_FederatedCompute_ASI_PROD.binarypb` (`1.0 KB`)
- `assets/dexopt/baseline.prof` (`0.5 KB`)
- `assets/dexopt/baseline.profm` (`0.1 KB`)
- `assets/empty_asset_generated_by_bazel~` (`0.0 KB`)
- `assets/phenotype/com_google_android_gms_learning_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_consentverifier_package_metadata.binarypb` (`0.1 KB`)

### `res/xml/` Configuration Files (`1`)

- `res/xml/splits0.xml` (`8404` B)

