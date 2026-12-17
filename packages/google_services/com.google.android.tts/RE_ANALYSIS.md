# Deep Reverse Engineering Analysis: `com.google.android.tts`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.tts` |
| **Label** | `Speech Recognition and Synthesis from Google` |
| **APK Path** | `/data/app/~~sPT2_ZkSJ6ld_-KGR9NhTQ==/com.google.android.tts-OsTaiNbmwd20mI-2ekjuVQ==/base.apk` |
| **APK Size** | `27.74 MB` (`29,089,124` bytes) |
| **SHA-256** | `3293eabb9d93b0ec96562410173f5a6fd704bf48b64733dafca5b098f53792fa` |
| **Version** | `googletts.google-speech-apk_20261109.02_p0.1017739697` (code `210701400`) |
| **SDK** | min `N/A` / target `36` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `4`
- **Total Classes**: `14,506` | **Methods**: `98,874` | **Fields**: `58,135` | **Strings**: `68,650`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `(default)` | `13081` |
| `com.android.car.ui` | `249` |
| `j$.util.stream` | `154` |
| `j$.util` | `79` |
| `com.google.android.gms` | `72` |
| `org.chromium.net` | `66` |
| `com.android.appfunctions.schema` | `54` |
| `j$.nio.file.attribute` | `51` |
| `j$.nio.file` | `50` |
| `com.google.android.apps` | `38` |
| `j$.time.chrono` | `36` |
| `com.google.android.material` | `34` |
| `com.google.android.libraries` | `34` |
| `j$.time` | `34` |
| `j$.util.concurrent` | `30` |
| `j$.time.format` | `28` |
| `androidx.wear.ambient` | `25` |
| `java.util.function` | `24` |
| `j$.time.temporal` | `23` |
| `android.support.v7.widget` | `21` |
| `j$.util.function` | `21` |
| `androidx.appfunctions.metadata` | `18` |
| `j$.desugar.sun.nio` | `18` |
| `com.android.settingslib.appfunctions` | `17` |
| `androidx.preference` | `15` |
| `androidx.appsearch.usagereporting` | `10` |
| `androidx.media` | `9` |
| `androidx.xr.runtime.math` | `9` |
| `java.nio.file` | `8` |
| `j$.time.zone` | `8` |
| `android.media` | `7` |
| `androidx.media3.decoder.opus` | `7` |
| `j$.nio.channels` | `7` |
| `androidx.appfunctions.internal.serializableproxies` | `6` |
| `android.view` | `5` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `27` | **Services**: `20` | **Receivers**: `11` | **Providers**: `5`
- **Uses Permissions**: `19` | **Custom Permissions**: `4` | **Shared Libraries**: `9`

### Activities (`27`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.libraries.speech.modelmanager.languagepack.settings.SettingsActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.libraries.speech.modelmanager.languagepack.settings.AddLanguagesActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.speech.tts.googletts.settings.asr.ForceEnableTntComponentsActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.speech.tts.googletts.settings.privacydashboard.PrivacyDashboardActivity` | `true` | `android.intent.action.VIEW_PERMISSION_USAGE_FOR_PERIOD`, `android.intent.action.VIEW_PERMISSION_USAGE`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.speech.tts.googletts.settings.CheckVoiceData` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.speech.tts.googletts.settings.GetSampleText` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.speech.tts.googletts.settings.EngineSettings` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.speech.tts.googletts.local.voicepack.ui.VoiceDataInstallActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.speech.tts.googletts.local.voicepack.ui.MultipleVoicesActivity` | `false` | — |
| `com.google.android.apps.speech.tts.googletts.local.voicepack.ui.WearMultipleVoicesActivity` | `false` | — |
| `com.google.android.apps.speech.tts.googletts.settings.AnalyticsActivity` | `false` | — |
| `com.google.android.apps.speech.tts.googletts.settings.AaeAnalyticsActivity` | `false` | — |
| `com.google.android.apps.speech.tts.googletts.settings.asr.voiceime.ui.VoiceImeSettingsActivity` | `false` | — |
| `com.google.android.gms.common.api.GoogleApiActivity` | `false` | — |
| `com.google.android.libraries.social.licenses.LicenseMenuActivity` | `true` | — |
| `com.google.android.libraries.social.licenses.LicenseActivity` | `false` | — |
| `com.google.android.libraries.speech.modelmanager.languagepack.legacy.DownloadActivity` | `true` | `com.google.recognition.action.DOWNLOAD_LANGUAGE`, `android.intent.category.DEFAULT` |
| `com.google.android.libraries.speech.modelmanager.languagepack.ui.DownloadActivity` | `implicit` | — |
| `com.google.android.libraries.speech.transcription.permissions.RequestPermissionsActivity` | `false` | — |
| `com.google.android.libraries.speech.transcription.ui.TranscriptionActivity` | `false` | — |
| `com.google.android.apps.speech.tts.googletts.service.GoogleTTSActivity` | `true` | `android.speech.action.RECOGNIZE_SPEECH`, `android.intent.category.DEFAULT` |
| `com.google.android.libraries.speech.transcription.voiceime.permissions.PermissionsActivity` | `false` | — |
| `com.google.devtools.compliance.wear.bundledlicense.displaylib.WearLicenseMenuActivityLite` | `true` | — |
| `com.google.devtools.compliance.wear.bundledlicense.displaylib.WearLicenseDisplayActivity` | `false` | — |
| `androidx.xr.projected.TrampolineRequestPermissionsOnHostActivity` | `false` | — |
| `androidx.media3.session.BluetoothValidationActivity` | `true` | `android.intent.action.VIEW` |
| `com.android.settingslib.service.CatalystLaunchpadActivity` | `true` | `com.android.settings.action.LAUNCH_SETTINGS_PAGES`, `android.intent.category.DEFAULT` |

### Services (`20`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService` | `false` | — |
| `com.google.android.apps.speech.tts.googletts.service.GoogleTTSRecognitionService` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.libraries.speech.transcription.grpc.GoogleSpeechService` | `true` | — |
| `com.google.android.libraries.speech.transcription.recognition.grpc.GoogleAsrService` | `true` | — |
| `com.google.android.libraries.mdi.download.foreground.sting.ForegroundDownloadService` | `false` | — |
| `com.google.android.apps.speech.tts.googletts.service.GoogleTtsService` | `true` | `android.intent.action.TTS_SERVICE`, `android.intent.category.DEFAULT` |
| `com.google.android.libraries.micore.superpacks.scheduling.DownloadJobService` | `false` | — |
| `com.google.android.apps.speech.tts.googletts.settings.asr.voiceime.VoiceInputMethodService` | `true` | — |
| `com.google.android.libraries.directboot.DirectBootHelperService` | `false` | — |
| `com.google.android.libraries.speech.modelmanager.languagepack.ui.grpc.DownloadActivityStarterService` | `implicit` | — |
| `com.google.apps.tiktok.concurrent.AndroidFuturesService` | `false` | — |
| `com.google.apps.tiktok.concurrent.InternalForegroundService` | `false` | — |
| `com.google.frameworks.client.data.android.server.tiktok.MainProcessEndpointService` | `false` | — |
| `android.net.http.MetaDataHolder` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `com.android.settingslib.appfunctions.DeviceStateAppFunctionService` | `true` | — |
| `com.android.settingslib.service.PlatformPreferenceService` | `true` | — |
| `com.google.android.build.data.PropertiesServiceHolder` | `false` | — |

### Broadcast Receivers (`11`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.apps.speech.tts.googletts.local.voicepack.VoicepackUpdater_Receiver` | `false` | `android.intent.action.MY_PACKAGE_REPLACED`, `android.intent.action.LOCALE_CHANGED`, `android.intent.action.PACKAGE_CHANGED` |
| `com.google.android.libraries.performance.primes.transmitter.LifeboatReceiver` | `false` | — |
| `com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver` | `true` | `android.accounts.action.ACCOUNT_REMOVED` |
| `com.google.android.libraries.phenotype.client.stable.PhenotypeUpdateBackgroundBroadcastReceiver` | `true` | — |
| `com.google.android.libraries.speech.modelmanager.languagepack.legacy.LanguagePackDetailsReceiver_Receiver` | `true` | `android.speech.action.GET_LANGUAGE_DETAILS` |
| `com.google.apps.tiktok.experiments.phenotype.ConfigurationUpdatedReceiver_Receiver` | `true` | — |
| `androidx.appfunctions.internal.AppFunctionCallerVerificationReceiver` | `false` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |

### Content Providers (`5`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.car.ui.plugin.PluginNameProvider` | `implicit` | — |
| `com.google.android.libraries.speech.transcription.recording.AudioRecordingProvider$AudioRecordingFileProvider` | `false` | — |
| `androidx.lifecycle.ProcessLifecycleOwnerInitializer` | `false` | — |
| `com.android.car.ui.core.CarUiInstaller` | `false` | — |
| `com.android.car.ui.core.SearchResultsProvider` | `true` | — |

### Custom Permissions Declared

- `androidx.window.extensions.layout.EngagementModeService`
- `androidx.xr.projected.ACTION_BIND`
- `androidx.xr.projected.ACTION_ENGAGEMENT_BIND`
- `com.google.android.tts.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

### Shared & Native Library Dependencies

- `android.app.appfunctions.schema`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `com.android.extensions.appfunctions`
- `libedgetpu_client.google.so`
- `libedgetpu_util.so`
- `wear-sdk`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `ro.vendor.api_level`

### ContentProvider URIs

- `content://androidx.car.app.connection`
- `content://com.android.people`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_BUTTON`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PACKAGE_REPLACED`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`
- `android.intent.action.VOICE_COMMAND`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`6`)

| Library | Size |
| :--- | :--- |
| `lib/arm64/libandroidx.graphics.path.so (external)` | `10.1 KB` |
| `lib/arm64/libdatastore_shared_counter.so (external)` | `10.1 KB` |
| `lib/arm64/libgoogle_speech_sbg_tts_jni.so (external)` | `33.47 MB` |
| `lib/arm64/libmappedcountercacheversionjni.so (external)` | `18.3 KB` |
| `lib/arm64/libogg_opus_encoder.so (external)` | `677.5 KB` |
| `lib/arm64/libopusV2JNI.so (external)` | `182.3 KB` |

### Bundled Assets (`21` total, top 40 shown)

- `assets/app_functions_schema.xsd` (`7.1 KB`)
- `assets/appfunctions.xml` (`4.7 KB`)
- `assets/decision_rules.bin` (`0.1 KB`)
- `assets/dexopt/baseline.prof` (`4.5 KB`)
- `assets/dexopt/baseline.profm` (`0.1 KB`)
- `assets/empty_asset_generated_by_bazel~` (`0.0 KB`)
- `assets/phenotype/com_google_android_apps_search_transcription_device_package_metadata.binarypb` (`1.6 KB`)
- `assets/phenotype/com_google_android_gms_auth_account_client_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_gms_clearcut_client_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_gms_droidguardclient_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_gms_icing_mdd_package_metadata.binarypb` (`0.0 KB`)
- `assets/phenotype/com_google_android_libraries_consentverifier_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_performance_primes_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_search_audio_device_package_metadata.binarypb` (`1.6 KB`)
- `assets/phenotype/com_google_android_libraries_search_device_package_metadata.binarypb` (`1.6 KB`)
- `assets/phenotype/com_google_android_tts_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/tiktok_device_package_metadata.binarypb` (`4.2 KB`)
- `assets/phenotype/tiktok_directboot_package_metadata.binarypb` (`4.2 KB`)
- `assets/superpacks_manifest.json` (`95.6 KB`)
- `assets/voices-list-dsig.pb` (`75.7 KB`)
- `assets/voices/en-us/en-us-x-multi-r85.zvoice` (`14.05 MB`)

### `res/xml/` Configuration Files (`1`)

- `res/xml/splits0.xml` (`10592` B)

