# Deep Reverse Engineering Analysis: `com.google.android.marvin.talkback`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.marvin.talkback` |
| **Label** | `Android Accessibility Suite` |
| **APK Path** | `/data/app/~~cBNyJ09Gx6HfnqykISvUTQ==/com.google.android.marvin.talkback-YjI6JQ8WWDQCHA_SvSIgSg==/base.apk` |
| **APK Size** | `40.15 MB` (`42,104,200` bytes) |
| **SHA-256** | `207d4590dc44bebdf030ad196b81f4e6da04398b35b639fafd5a37eff9bc18e1` |
| **Version** | `17.2.0.1032531236` (code `60254042`) |
| **SDK** | min `N/A` / target `37` |
| **Shared User ID** | `com.google.android.marvin.feedback` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `3`
- **Total Classes**: `10,501` | **Methods**: `68,492` | **Fields**: `40,718` | **Strings**: `76,357`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.accessibility` | `2464` |
| `com.google.android.libraries` | `1032` |
| `com.google.android.gms` | `551` |
| `com.google.mlkit.logging` | `503` |
| `com.google.android.material` | `392` |
| `io.grpc.internal` | `214` |
| `android.support.v7.widget` | `178` |
| `com.google.android.apps` | `159` |
| `com.google.common.collect` | `154` |
| `io.grpc` | `128` |
| `com.google.common.flogger` | `108` |
| `j$.util.stream` | `108` |
| `logs.proto.wireless.performance` | `105` |
| `com.google.protobuf` | `104` |
| `com.google.gson.internal` | `104` |
| `kotlinx.coroutines` | `100` |
| `androidx.core.view` | `91` |
| `android.support.v4.app` | `84` |
| `org.chromium.net.internal` | `82` |
| `googledata.experiments.mobile.accessibility_suite` | `80` |
| `com.google.common.util` | `76` |
| `com.google.android.play` | `73` |
| `j$.util` | `73` |
| `org.chromium.net` | `71` |
| `org.chromium.net.impl` | `71` |
| `com.google.scone.proto` | `68` |
| `com.google.protos.uservoice` | `65` |
| `com.android.settingslib.widget` | `63` |
| `com.google.frameworks.client` | `62` |
| `androidx.work.impl` | `61` |
| `j$.nio.file` | `61` |
| `androidx.navigation` | `58` |
| `androidx.preference` | `57` |
| `com.google.common.cache` | `55` |
| `androidx.lifecycle` | `52` |

### AIDL / Binder IPC Stubs

- `androidx.core.app.INotificationSideChannel$Stub$Proxy`
- `androidx.core.os.IResultReceiver$Stub`
- `androidx.core.os.IResultReceiver$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationService$Stub`
- `com.google.android.apps.aicore.aidl.IAICoreService$Stub$Proxy`
- `com.google.android.apps.aicore.aidl.IAiCoreServiceProvider$Stub$Proxy`
- `com.google.android.apps.aicore.aidl.IAiCoreServiceProviderCallback$Stub`
- `com.google.android.apps.aicore.aidl.ICancellationCallback$Stub`
- `com.google.android.apps.aicore.aidl.ICancellationCallback$Stub$Proxy`
- `com.google.android.apps.aicore.aidl.IDownloadListener2$Stub`
- `com.google.android.apps.aicore.aidl.IImageDescriptionResultCallback$Stub`
- `com.google.android.apps.aicore.aidl.IImageDescriptionService$Stub$Proxy`
- `com.google.android.apps.aicore.aidl.IImageDescriptionStreamingCallback$Stub$Proxy`
- `com.google.android.apps.aicore.aidl.IImageEmbeddingCallback$Stub$Proxy`
- `com.google.android.apps.aicore.aidl.IInferenceStateCallback$Stub`
- `com.google.android.apps.aicore.aidl.IInferenceStateCallback$Stub$Proxy`
- `com.google.android.apps.aicore.aidl.ILLMResultWithInfoCallback$Stub`
- `com.google.android.apps.aicore.aidl.ILLMService$Stub$Proxy`
- `com.google.android.apps.aicore.aidl.ILLMStreamingCallback$Stub$Proxy`
- `com.google.android.apps.aicore.aidl.IPrepareInferenceEngineCallback$Stub`
- `com.google.android.auth.IAuthManagerService$Stub$Proxy`
- `com.google.android.gms.auth.aang.internal.IGoogleAuthAangCallbacks$Stub`
- `com.google.android.gms.auth.aang.internal.IGoogleAuthAangService$Stub$Proxy`
- `com.google.android.gms.auth.api.internal.IAuthCallbacks$Stub`
- `com.google.android.gms.auth.api.internal.IAuthService$Stub$Proxy`
- `com.google.android.gms.clearcut.internal.IClearcutLoggerCallbacks$Stub`
- `com.google.android.gms.clearcut.internal.IClearcutLoggerService$Stub$Proxy`
- `com.google.android.gms.common.internal.IAccountAccessor$Stub$Proxy`
- `com.google.android.gms.common.internal.ICertData$Stub`
- `com.google.android.gms.common.internal.IGmsCallbacks$Stub`
- `com.google.android.gms.common.internal.IGmsServiceBroker$Stub$Proxy`
- `com.google.android.gms.common.internal.IGoogleCertificatesApi$Stub$Proxy`
- `com.google.android.gms.common.internal.service.IClientNotificationTelemetryService$Stub$Proxy`
- `com.google.android.gms.common.internal.service.IClientTelemetryService$Stub$Proxy`
- `com.google.android.gms.common.internal.service.IClientThrottlingTelemetryService$Stub$Proxy`
- `com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks$Stub`
- `com.google.android.gms.common.moduleinstall.internal.IModuleInstallService$Stub$Proxy`
- `com.google.android.gms.dynamic.IObjectWrapper$Stub`
- `com.google.android.gms.dynamic.IObjectWrapper$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `43` | **Services**: `14` | **Receivers**: `9` | **Providers**: `8`
- **Uses Permissions**: `31` | **Custom Permissions**: `3` | **Shared Libraries**: `2`

### Activities (`43`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.talkback.TalkBackPreferencesActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.talkback.TalkBackPreferencesActivity$TalkBackSubSettings` | `false` | — |
| `com.google.android.accessibility.talkback.permission.PermissionRequestActivity` | `false` | — |
| `com.google.android.accessibility.talkback.migration.DataMigrationOnboardingActivity` | `false` | — |
| `com.google.android.accessibility.talkback.trainingcommon.TrainingActivity` | `true` | `android.intent.category.DEFAULT`, `com.google.android.intent.action.TALKBACK_TUTORIAL` |
| `com.google.android.accessibility.talkback.trainingcommon.TutorialChooserActivity` | `false` | — |
| `com.google.android.accessibility.talkback.trainingcommon.SecondaryTrainingActivity` | `true` | — |
| `com.google.android.accessibility.talkback.labeling.LabelImportActivity` | `true` | — |
| `com.google.android.accessibility.talkback.labeling.LabelManagerSummaryActivity` | `false` | — |
| `com.google.android.accessibility.talkback.labeling.LabelManagerPackageActivity` | `false` | — |
| `com.google.android.accessibility.talkback.preference.GestureChangeNotificationActivity` | `true` | `android.intent.action.MAIN` |
| `com.google.android.accessibility.talkback.NotificationActivity` | `true` | `android.intent.action.MAIN` |
| `com.google.android.accessibility.accessibilitymenu.activity.A11yMenuSettingsActivity` | `true` | `android.intent.action.MAIN` |
| `com.google.android.accessibility.braille.brailledisplay.settings.BrailleDisplaySettingsActivity` | `true` | — |
| `com.google.android.accessibility.braille.brailledisplay.settings.KeyBindingsActivity` | `false` | — |
| `com.google.android.accessibility.braille.brailledisplay.settings.KeyBindingsCommandActivity` | `false` | — |
| `com.google.android.accessibility.braille.brailledisplay.settings.BrailleElementsActivity` | `false` | — |
| `com.google.android.accessibility.braille.brailledisplay.settings.BrailleLearningModeActivity` | `false` | — |
| `com.google.android.accessibility.braille.brailledisplay.BrailleDisplayImeUnavailableActivity` | `false` | — |
| `com.google.android.accessibility.braille.brailledisplay.settings.AutoScrollActivity` | `false` | — |
| `com.google.android.accessibility.braille.brailledisplay.settings.AdvancedSettingsActivity` | `false` | — |
| `com.google.android.accessibility.brailleime.settings.BrailleImePreferencesActivity` | `true` | — |
| `com.google.android.accessibility.brailleime.KeyboardDisabledWarningActivity` | `false` | — |
| `com.google.android.accessibility.braille.common.settings.BrailleLanguagesActivity` | `false` | — |
| `com.google.android.accessibility.braille.common.settings.LocaleLanguageActivity` | `false` | — |
| `com.google.android.accessibility.braille.common.settings.AddLanguageActivity` | `false` | — |
| `com.google.android.accessibility.braille.common.settings.BrailleGradeActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.accessibility.selecttospeak.activities.SelectToSpeakPreferencesActivity` | `true` | `android.intent.action.MAIN`, `android.service.quicksettings.action.QS_TILE_PREFERENCES` |
| `com.google.android.accessibility.selecttospeak.activities.S2SDeveloperSettingsPreferenceActivity` | `implicit` | — |
| `com.google.android.accessibility.selecttospeak.activities.ScreenCaptureNotificationActivity` | `false` | — |
| `com.google.android.accessibility.selecttospeak.popup.SelectToSpeakPopupActivity` | `true` | `android.intent.action.PROCESS_TEXT`, `android.intent.category.DEFAULT`, `android.intent.action.SEND` |
| `com.google.android.accessibility.selecttospeak.logging.S2sHaTsActivity` | `false` | — |
| `com.google.android.accessibility.utils.WebActivity` | `false` | — |
| `com.google.android.accessibility.selecttospeak.activities.ShowOverlayActivity` | `true` | — |
| `com.google.android.accessibility.selecttospeak.activities.WelcomeActivity` | `true` | — |
| `com.google.android.play.core.common.PlayCoreDialogWrapperActivity` | `false` | — |
| `com.google.android.play.core.missingsplits.PlayCoreMissingSplitsActivity` | `false` | — |
| `com.google.android.gms.common.api.GoogleApiActivity` | `false` | — |
| `com.google.android.libraries.accessibility.utils.screencapture.ScreenshotAuthProxyActivity` | `false` | — |
| `com.google.android.libraries.mdi.download.debug.dagger.MddDebugActivity` | `false` | — |
| `com.google.android.libraries.social.licenses.LicenseMenuActivity` | `true` | — |
| `com.google.android.libraries.social.licenses.LicenseActivity` | `false` | — |
| `com.google.android.libraries.surveys.internal.view.SurveyActivity` | `false` | — |

### Services (`14`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.marvin.talkback.TalkBackService` | `true` | — |
| `com.google.android.accessibility.talkback.ipc.IpcService` | `false` | — |
| `com.google.android.accessibility.accessibilitymenu.AccessibilityMenuService` | `false` | — |
| `com.google.android.accessibility.accessibilitymenu.analytics.MenuJobService` | `false` | — |
| `com.google.android.accessibility.brailleime.BrailleIme` | `true` | — |
| `com.google.android.accessibility.selecttospeak.SelectToSpeakService` | `true` | — |
| `com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService` | `false` | — |
| `com.google.android.accessibility.selecttospeak.system.TileService` | `true` | `android.service.quicksettings.action.QS_TILE` |
| `com.google.mlkit.common.internal.MlKitComponentDiscoveryService` | `false` | — |
| `android.net.http.MetaDataHolder` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `com.google.android.build.data.PropertiesServiceHolder` | `false` | — |

### Broadcast Receivers (`9`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.libraries.appdoctor.AppDoctorReceiver` | `true` | — |
| `com.google.android.accessibility.brailleime.MyPackageReplacedReceiver` | `true` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.accessibility.selecttospeak.preferences.SelectToSpeakUpgradeReceiver` | `true` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.libraries.performance.primes.transmitter.LifeboatReceiver` | `false` | — |
| `com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver` | `true` | `android.accounts.action.ACCOUNT_REMOVED` |
| `com.google.android.libraries.phenotype.client.stable.PhenotypeUpdateBackgroundBroadcastReceiver` | `true` | — |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |

### Content Providers (`8`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.accessibility.talkback.preference.search.TalkBackSettingsSearchIndexablesProvider` | `true` | `android.content.action.SEARCH_INDEXABLES_PROVIDER` |
| `com.google.android.accessibility.talkback.labeling.LabelProvider` | `false` | — |
| `androidx.core.content.FileProvider` | `false` | — |
| `com.google.android.accessibility.braille.brailledisplay.settings.search.BrailleDisplaySettingsSearchIndexablesProvider` | `true` | `android.content.action.SEARCH_INDEXABLES_PROVIDER` |
| `com.google.android.accessibility.brailleime.settings.search.BrailleImeSettingsSearchIndexablesProvider` | `true` | `android.content.action.SEARCH_INDEXABLES_PROVIDER` |
| `com.google.android.accessibility.switchaccesslegacy.migration.MigrationProvider` | `true` | — |
| `com.google.mlkit.common.internal.MlKitInitProvider` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.google.android.accessibility.talkback.TalkBackApplication`
- `com.google.android.marvin.talkback.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.google.android.marvin.talkback.permission.ACCESS_AAS_SWITCH_ACCESS_MIGRATION`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`

## 4. System Integration & Hook Surface (Extracted from DEX)

### ContentProvider URIs

- `content://com.google.android.gms.common.appdoctor/fixes`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.samsung.android.accessibility.talkback.providers.MigrationProvider/custom_labels`
- `content://com.samsung.android.accessibility.talkback.providers.MigrationProvider/preference_all`
- `content://com.samsung.android.accessibility.talkback.providers.MigrationProvider/preference_braille_display`
- `content://com.samsung.android.accessibility.talkback.providers.MigrationProvider/preference_braille_keyboard`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.ASSIST`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.INPUT_METHOD_CHANGED`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.LOCKED_BOOT_COMPLETED`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_MOUNTED`
- `android.intent.action.MEDIA_UNMOUNTED`
- `android.intent.action.MY_PACKAGE_REPLACED`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PACKAGE_REPLACED`
- `android.intent.action.PHONE_STATE`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEND`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`149` total, top 40 shown)

- `assets/completed_hangul.txt` (`9.2 KB`)
- `assets/decision_rules.bin` (`0.1 KB`)
- `assets/dexopt/baseline.prof` (`0.5 KB`)
- `assets/dexopt/baseline.profm` (`0.1 KB`)
- `assets/empty_asset_generated_by_bazel~` (`0.0 KB`)
- `assets/mathcat_rules/Rules/Braille/ASCIIMath-fi/ASCIIMath_Rules.yaml` (`22.0 KB`)
- `assets/mathcat_rules/Rules/Braille/ASCIIMath-fi/definitions.yaml` (`1.2 KB`)
- `assets/mathcat_rules/Rules/Braille/ASCIIMath-fi/unicode-full.yaml` (`4.7 KB`)
- `assets/mathcat_rules/Rules/Braille/ASCIIMath-fi/unicode.yaml` (`12.1 KB`)
- `assets/mathcat_rules/Rules/Braille/ASCIIMath/ASCIIMath_Rules.yaml` (`22.0 KB`)
- `assets/mathcat_rules/Rules/Braille/ASCIIMath/definitions.yaml` (`1.1 KB`)
- `assets/mathcat_rules/Rules/Braille/ASCIIMath/unicode-full.yaml` (`4.7 KB`)
- `assets/mathcat_rules/Rules/Braille/ASCIIMath/unicode.yaml` (`11.6 KB`)
- `assets/mathcat_rules/Rules/Braille/CMU/CMU_Rules.yaml` (`51.5 KB`)
- `assets/mathcat_rules/Rules/Braille/CMU/definitions.yaml` (`1.7 KB`)
- `assets/mathcat_rules/Rules/Braille/CMU/unicode-full.yaml` (`49.3 KB`)
- `assets/mathcat_rules/Rules/Braille/CMU/unicode.yaml` (`41.9 KB`)
- `assets/mathcat_rules/Rules/Braille/LaTeX/LaTeX_Rules.yaml` (`21.5 KB`)
- `assets/mathcat_rules/Rules/Braille/LaTeX/definitions.yaml` (`1.0 KB`)
- `assets/mathcat_rules/Rules/Braille/LaTeX/unicode-full.yaml` (`190.5 KB`)
- `assets/mathcat_rules/Rules/Braille/LaTeX/unicode.yaml` (`19.5 KB`)
- `assets/mathcat_rules/Rules/Braille/Nemeth/Nemeth_Rules.yaml` (`45.4 KB`)
- `assets/mathcat_rules/Rules/Braille/Nemeth/definitions.yaml` (`0.4 KB`)
- `assets/mathcat_rules/Rules/Braille/Nemeth/unicode-full.yaml` (`117.7 KB`)
- `assets/mathcat_rules/Rules/Braille/Nemeth/unicode.yaml` (`20.2 KB`)
- `assets/mathcat_rules/Rules/Braille/Swedish/Swedish_Rules.yaml` (`30.6 KB`)
- `assets/mathcat_rules/Rules/Braille/Swedish/definitions.yaml` (`0.9 KB`)
- `assets/mathcat_rules/Rules/Braille/Swedish/unicode-full.yaml` (`46.6 KB`)
- `assets/mathcat_rules/Rules/Braille/Swedish/unicode.yaml` (`25.5 KB`)
- `assets/mathcat_rules/Rules/Braille/UEB/UEB_Rules.yaml` (`27.8 KB`)
- `assets/mathcat_rules/Rules/Braille/UEB/definitions.yaml` (`0.0 KB`)
- `assets/mathcat_rules/Rules/Braille/UEB/unicode-full.yaml` (`48.4 KB`)
- `assets/mathcat_rules/Rules/Braille/UEB/unicode.yaml` (`27.5 KB`)
- `assets/mathcat_rules/Rules/Braille/Vietnam/Vietnam_Rules.yaml` (`42.8 KB`)
- `assets/mathcat_rules/Rules/Braille/Vietnam/definitions.yaml` (`0.2 KB`)
- `assets/mathcat_rules/Rules/Braille/Vietnam/unicode-full.yaml` (`48.2 KB`)
- `assets/mathcat_rules/Rules/Braille/Vietnam/unicode.yaml` (`30.6 KB`)
- `assets/mathcat_rules/Rules/Braille/definitions.yaml` (`5.9 KB`)
- `assets/mathcat_rules/Rules/Intent/calculus.yaml` (`1.8 KB`)
- `assets/mathcat_rules/Rules/Intent/general.yaml` (`27.7 KB`)

### `res/xml/` Configuration Files (`1`)

- `res/xml/splits0.xml` (`8840` B)

