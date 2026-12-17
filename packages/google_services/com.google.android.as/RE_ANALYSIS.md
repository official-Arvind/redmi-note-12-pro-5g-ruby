# Deep Reverse Engineering Analysis: `com.google.android.as`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.as` |
| **Label** | `Android System Intelligence` |
| **APK Path** | `/data/app/~~-PdVV1qIG0qm-J0DTe_I2w==/com.google.android.as-Am2jLuUOt-z8Yr9pjFJZhA==/base.apk` |
| **APK Size** | `31.45 MB` (`32,982,342` bytes) |
| **SHA-256** | `ad6eba9b453d073cdf92a2d59bdf34048073e857c9ffd2ce727ba39efe1c0b2a` |
| **Version** | `U.42.playstore.oemminimal.718292094` (code `10860952`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `2`
- **Total Classes**: `8,643` | **Methods**: `49,701` | **Fields**: `27,475` | **Strings**: `34,603`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `(default)` | `7744` |
| `j$.util.stream` | `156` |
| `com.google.android.apps` | `112` |
| `j$.util` | `82` |
| `j$.nio.file` | `44` |
| `j$.time.chrono` | `38` |
| `j$.time.format` | `36` |
| `j$.nio.file.attribute` | `35` |
| `j$.util.concurrent` | `33` |
| `j$.time` | `31` |
| `com.google.android.material` | `29` |
| `com.google.knowledge.cerebra` | `27` |
| `j$.time.temporal` | `25` |
| `java.util.function` | `21` |
| `android.support.v7.widget` | `20` |
| `com.google.android.libraries` | `20` |
| `j$.desugar.sun.nio` | `17` |
| `androidx.preference` | `15` |
| `j$.util.function` | `15` |
| `com.google.android.gms` | `12` |
| `kotlinx.coroutines` | `10` |
| `androidx.media` | `9` |
| `j$.time.zone` | `9` |
| `androidx.work.impl.background` | `8` |
| `java.nio.file` | `7` |
| `androidx.work` | `5` |
| `j$.nio.file.spi` | `4` |
| `j$.nio.channels` | `4` |
| `android.support.v7.view` | `3` |
| `androidx.core.app` | `3` |
| `androidx.window.area.reflectionguard` | `3` |
| `androidx.window.extensions.core` | `3` |
| `androidx.window.reflection` | `3` |
| `androidx.work.impl.workers` | `3` |
| `com.android.settingslib.widget` | `3` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `14` | **Services**: `22` | **Receivers**: `10` | **Providers**: `1`
- **Uses Permissions**: `15` | **Custom Permissions**: `2` | **Shared Libraries**: `2`

### Activities (`14`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.libraries.social.licenses.LicenseMenuActivity` | `false` | — |
| `com.google.android.apps.miphone.aiai.autofill.candidates.smartreply.SmartActionDelegateActivity` | `false` | — |
| `com.google.android.apps.miphone.aiai.autofill.settings.keyboard.AttributionDialogActivity` | `false` | — |
| `com.google.android.apps.miphone.aiai.autofill.settings.keyboard.s.KeyboardSuggestionsSettingsActivity` | `false` | — |
| `com.google.android.apps.miphone.aiai.settings.ui.quicksettings.QuickSettingsTileDispatchActivity` | `true` | `android.service.quicksettings.action.QS_TILE_PREFERENCES` |
| `com.google.android.apps.miphone.aiai.settings.ui.user.ClearDataActivity` | `implicit` | — |
| `com.google.android.apps.miphone.aiai.settings.ui.user.AsiSettingsActivity` | `true` | `com.android.settings.action.IA_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.miphone.aiai.settings.ui.user.PrivacyHubSettingslibActivity` | `true` | — |
| `com.google.android.apps.miphone.aiai.settings.ui.user.UserSettingsActivity` | `true` | `android.intent.action.APPLICATION_PREFERENCES` |
| `com.google.android.apps.miphone.aiai.speech.languagepacks.settings.ui.SettingsActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.gms.common.api.GoogleApiActivity` | `false` | — |
| `com.google.android.libraries.social.licenses.LicenseActivity` | `false` | — |
| `com.google.android.libraries.speech.modelmanager.languagepack.ui.DownloadActivity` | `implicit` | — |
| `com.google.android.libraries.strictmode.penalties.notification.FullStackTraceActivity` | `false` | `android.intent.category.DEFAULT` |

### Services (`22`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService` | `false` | — |
| `com.google.android.apps.miphone.aiai.actions.service.ActionRankingDataTtlService` | `false` | — |
| `com.google.android.apps.miphone.aiai.app.AiAiAugmentedAutofillService` | `true` | — |
| `com.google.android.apps.miphone.aiai.app.AiAiContentCaptureService` | `true` | — |
| `com.google.android.apps.miphone.aiai.app.AiAiSpeechRecognitionService` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.libraries.mdi.download.foreground.sting.ForegroundDownloadService` | `false` | — |
| `com.google.android.apps.miphone.aiai.common.notification.service.AiAiNotificationListenerService` | `true` | — |
| `com.google.android.apps.miphone.aiai.common.settings.service.ClearDataService` | `false` | — |
| `com.google.android.apps.miphone.aiai.common.settings.service.SettingsService` | `false` | — |
| `com.google.android.apps.miphone.aiai.common.superpacks.impl.AiAiPersistentDownloadJobService` | `false` | — |
| `com.google.android.apps.miphone.aiai.common.superpacks.impl.AiAiForegroundTaskService` | `false` | — |
| `com.google.android.apps.miphone.aiai.common.superpacks.impl.PeriodicCleanupService` | `false` | — |
| `com.google.android.apps.miphone.aiai.common.superpacks.impl.AiAiSuperpacksService` | `false` | — |
| `com.google.android.apps.miphone.aiai.pecan.service.impl.PecanDumpSysService` | `true` | — |
| `com.google.android.apps.miphone.aiai.textclassifier.service.QAiaiTextClassifierService` | `true` | — |
| `com.google.android.libraries.speech.modelmanager.languagepack.ui.grpc.DownloadActivityStarterService` | `implicit` | — |
| `com.google.frameworks.client.data.android.server.aiai.MainProcessEndpointService` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `androidx.work.impl.background.systemalarm.SystemAlarmService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `com.google.android.build.data.PropertiesServiceHolder` | `false` | — |

### Broadcast Receivers (`10`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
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

- `com.google.android.apps.miphone.aiai.AiaiApplication`
- `com.google.android.as.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BUG_REPORT`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DIAL`
- `android.intent.action.INSERT_OR_EDIT`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PACKAGE_REPLACED`
- `android.intent.action.SENDTO`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.TRANSLATE`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`14`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libclient_android_jni.so` | `585.8 KB` |
| `lib/arm64-v8a/libcpuutils.so` | `18.1 KB` |
| `lib/arm64-v8a/libdps_soda_jni.so` | `15.09 MB` |
| `lib/arm64-v8a/libmappedcountercacheversionjni.so` | `18.4 KB` |
| `lib/arm64-v8a/libparticle-extractor_jni.so` | `318.6 KB` |
| `lib/arm64-v8a/libtensorflowlite_jni_stable.so` | `3.55 MB` |
| `lib/arm64-v8a/libtextclassifier3_jni_aiai.so` | `3.36 MB` |
| `lib/arm64/libclient_android_jni.so (external)` | `585.8 KB` |
| `lib/arm64/libcpuutils.so (external)` | `18.1 KB` |
| `lib/arm64/libdps_soda_jni.so (external)` | `15.09 MB` |
| `lib/arm64/libmappedcountercacheversionjni.so (external)` | `18.4 KB` |
| `lib/arm64/libparticle-extractor_jni.so (external)` | `318.6 KB` |
| `lib/arm64/libtensorflowlite_jni_stable.so (external)` | `3.55 MB` |
| `lib/arm64/libtextclassifier3_jni_aiai.so (external)` | `3.36 MB` |

### Bundled Assets (`18` total, top 40 shown)

- `assets/bundled/manifests/template_table-2-en-au_bundled-3` (`0.1 KB`)
- `assets/bundled/manifests/template_table-2-en-ca_bundled-3` (`0.1 KB`)
- `assets/bundled/manifests/template_table-2-en-gb_bundled-3` (`0.1 KB`)
- `assets/bundled/manifests/template_table-2-en-us_bundled-3` (`0.1 KB`)
- `assets/bundled/manifests/template_table-2-es-us_bundled-3` (`0.1 KB`)
- `assets/bundled/template_table-2-en-au_bundled/template_table_main/template_table` (`2.1 KB`)
- `assets/bundled/template_table-2-en-ca_bundled/template_table_main/template_table` (`2.1 KB`)
- `assets/bundled/template_table-2-en-gb_bundled/template_table_main/template_table` (`2.1 KB`)
- `assets/bundled/template_table-2-en-us_bundled/template_table_main/template_table` (`2.1 KB`)
- `assets/bundled/template_table-2-es-us_bundled/template_table_main/template_table` (`2.2 KB`)
- `assets/default_rules_chat.pb` (`10.2 KB`)
- `assets/dexopt/baseline.prof` (`1.1 KB`)
- `assets/dexopt/baseline.profm` (`0.2 KB`)
- `assets/empty_asset_generated_by_bazel~` (`0.0 KB`)
- `assets/keyboard_suggestions_settings_illustration.mp4` (`38.8 KB`)
- `assets/line_model.tflite` (`22.4 KB`)
- `assets/line_model_config.json` (`0.9 KB`)
- `assets/phenotype/com_google_android_gms_learning_package_metadata.binarypb` (`0.1 KB`)

