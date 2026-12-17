# Deep Reverse Engineering Analysis: `com.google.android.inputmethod.latin`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.inputmethod.latin` |
| **Label** | `GboardWu` |
| **APK Path** | `/data/app/~~MAuODFrsfZHEdWSreiLZ7A==/com.google.android.inputmethod.latin-v4KSmw0xCGw8AiT0ePd6Ew==/base.apk` |
| **APK Size** | `86.41 MB` (`90,607,844` bytes) |
| **SHA-256** | `f55b049bbd565a49540f2b02ea9b2b2809fe399c045779dd72ff45136a6669a5` |
| **Version** | `18.5.4.993608717-release-arm64-v8a` (code `176049702`) |
| **SDK** | min `N/A` / target `37` |
| **Native ABIs** | `arm64-v8a` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `8`
- **Total Classes**: `26,631` | **Methods**: `200,050` | **Fields**: `121,601` | **Strings**: `184,959`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `(default)` | `20836` |
| `dev.jason.gboardpatches.extension` | `1901` |
| `com.google.android.libraries` | `354` |
| `com.google.android.apps` | `314` |
| `j$.util.stream` | `309` |
| `org.apache.mina.filter` | `158` |
| `org.apache.mina.core` | `150` |
| `kotlin.collections` | `135` |
| `kotlin` | `124` |
| `j$.util` | `102` |
| `kotlin.jvm.internal` | `98` |
| `kotlin.sequences` | `87` |
| `kotlin.text` | `83` |
| `org.chromium.support_lib_boundary` | `75` |
| `org.apache.ftpserver.command` | `73` |
| `org.chromium.net` | `66` |
| `kotlin.time` | `59` |
| `androidx.camera.camera2.compat` | `57` |
| `j$.nio.file` | `55` |
| `org.apache.mina.util` | `55` |
| `j$.nio.file.attribute` | `51` |
| `kotlin.reflect` | `51` |
| `com.google.android.material` | `44` |
| `org.apache.mina.transport` | `43` |
| `kotlin.ranges` | `42` |
| `org.apache.mina.proxy` | `40` |
| `kotlin.io` | `38` |
| `java.util.function` | `37` |
| `j$.time.chrono` | `36` |
| `com.google.android.gms` | `35` |
| `j$.time.format` | `35` |
| `kotlin.io.path` | `35` |
| `j$.time` | `34` |
| `j$.util.concurrent` | `32` |
| `org.apache.ftpserver.ftplet` | `27` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `32` | **Services**: `26` | **Receivers**: `13` | **Providers**: `12`
- **Uses Permissions**: `61` | **Custom Permissions**: `2` | **Shared Libraries**: `10`

### Activities (`32`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.libraries.inputmethod.launcher.LauncherActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER` |
| `com.google.android.apps.inputmethod.latin.firstrun.LatinFirstRunActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.inputmethod.latin.preference.SettingsActivity` | `true` | — |
| `com.google.android.apps.inputmethod.libs.sharing.SharingLinkReceiveActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.inputmethod.latin.sharing.LinkReceivingLauncherActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.google.android.apps.inputmethod.latin.spelling.LatinSpellCheckerSettingsActivity` | `true` | `android.intent.action.MAIN` |
| `com.google.android.apps.inputmethod.latin.stylus.StylusSettingsActivity` | `true` | — |
| `com.google.android.apps.inputmethod.libs.expression.imagefeedback.ui.ImageFeedbackActivity` | `implicit` | — |
| `com.google.android.apps.inputmethod.libs.search.sticker.StickerFavoritePacksReorderActivity` | `false` | — |
| `com.google.android.apps.inputmethod.libs.search.sticker.StickerPacksManagementActivity` | `false` | — |
| `com.google.android.apps.inputmethod.libs.swissarmyknife.DecoderStateReportActivity` | `false` | — |
| `com.google.android.apps.inputmethod.libs.swissarmyknife.QualityBugReportActivity` | `false` | — |
| `com.google.android.apps.inputmethod.libs.theme.builder.ThemeBuilderActivity` | `false` | — |
| `com.google.android.apps.inputmethod.libs.theme.builder.ThemeEditorActivity` | `false` | — |
| `com.google.android.apps.inputmethod.libs.universaldictation.utils.StartActivityForResult` | `false` | — |
| `com.google.android.play.core.common.PlayCoreDialogWrapperActivity` | `false` | — |
| `com.google.android.play.core.missingsplits.PlayCoreMissingSplitsActivity` | `false` | — |
| `com.google.android.gms.common.api.GoogleApiActivity` | `false` | — |
| `com.google.android.libraries.inputmethod.activitytransition.KeyboardActivityResultTrampolineActivity` | `false` | — |
| `com.google.android.libraries.inputmethod.blankactivity.BlankActivity` | `false` | — |
| `com.google.android.libraries.inputmethod.companionwidget.accesspoint.PhysicalKeyboardShortcutsActivity` | `false` | — |
| `com.google.android.libraries.inputmethod.featuresplit.debugactivity.FeatureSplitDebugActivity` | `false` | — |
| `com.google.android.libraries.inputmethod.featuresplit.ondemanddownload.ConfirmationActivity` | `false` | — |
| `com.google.android.libraries.inputmethod.permissions.PermissionsActivity` | `false` | — |
| `com.google.android.libraries.inputmethod.pksimulator.settings.PkSimulatorToggleActivity` | `false` | `android.intent.action.MAIN`, `android.intent.category.ACCESSIBILITY_SHORTCUT_TARGET` |
| `com.google.android.libraries.inputmethod.pksimulator.settings.PkSimulatorSettingActivity` | `false` | `com.google.android.libraries.inputmethod.pksimulator.intent.action.SETTINGS` |
| `com.google.android.libraries.inputmethod.workprofile.EmptyActivity` | `false` | — |
| `com.google.android.libraries.inputmethod.workprofile.TrampolineActivity` | `false` | — |
| `com.google.android.libraries.social.licenses.LicenseMenuActivity` | `true` | — |
| `com.google.android.libraries.social.licenses.LicenseActivity` | `false` | — |
| `dev.jason.gboardpatches.extension.settings.GboardPatchesSettingsActivity` | `false` | — |
| `dev.jason.gboardpatches.extension.settings.GboardTilePreferencesActivity` | `true` | `android.service.quicksettings.action.QS_TILE_PREFERENCES`, `android.intent.category.DEFAULT` |

### Services (`26`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.inputmethod.latin.LatinIME` | `true` | — |
| `com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService` | `false` | — |
| `com.android.inputmethod.latin.spellcheck.AndroidSpellCheckerService` | `true` | — |
| `com.google.android.gms.learning.internal.training.InAppTrainingService` | `false` | — |
| `com.google.android.apps.inputmethod.libs.dataservice.superpacks.SuperpacksForegroundTaskService` | `false` | — |
| `com.google.android.apps.inputmethod.libs.dataservice.superpacks.SuperpacksBackgroundJobService` | `false` | — |
| `com.google.android.apps.inputmethod.libs.trainingcache.examplestoreservice.ExampleStoreServiceMultiplexer` | `false` | — |
| `com.google.android.apps.inputmethod.libs.trainingcache.replaycache.precomputedfeature.speech.examplestoreservice.SpeechPrecomputedFeatureExampleStoreService` | `false` | — |
| `com.google.android.apps.inputmethod.libs.trainingcache.replaycache.sanitycheckeval.nwpp13n.examplestoreservice.NwpSanityCheckEvalExampleStoreService` | `false` | — |
| `com.google.android.gms.learning.internal.training.InAppJobService` | `false` | — |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `com.google.android.libraries.inputmethod.featuresplit.metrics.FeatureSplitMultiprocessMetricsService` | `false` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `com.google.android.libraries.inputmethod.trainingcache.localcomputation.LocalComputationResultHandlingService` | `false` | — |
| `com.google.android.libraries.inputmethod.trainingcache.trainer.dynamictrainer.FederatedResultHandlingService` | `false` | — |
| `com.google.android.enterprise.connectedapps.CrossProfileConnector_Service` | `false` | — |
| `com.google.mlkit.common.internal.MlKitComponentDiscoveryService` | `false` | — |
| `android.net.http.MetaDataHolder` | `false` | — |
| `androidx.camera.core.impl.MetadataHolderService` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `com.google.android.build.data.PropertiesServiceHolder` | `false` | — |
| `dev.jason.gboardpatches.extension.webclipboard.ClipboardSyncService` | `false` | — |
| `dev.jason.gboardpatches.extension.webclipboard.WebClipboardTileService` | `true` | `android.service.quicksettings.action.QS_TILE` |
| `dev.jason.gboardpatches.extension.lanftp.android.LanFtpService` | `false` | — |
| `dev.jason.gboardpatches.extension.lanftp.android.LanFtpTileService` | `true` | `android.service.quicksettings.action.QS_TILE` |

### Broadcast Receivers (`13`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.apps.inputmethod.latin.core.ApkUpdatedReceiver` | `false` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.inputmethod.libs.kcm.InputDeviceReceiver` | `true` | `android.hardware.input.action.QUERY_KEYBOARD_LAYOUTS` |
| `com.google.android.libraries.appdoctor.AppDoctorReceiver` | `true` | — |
| `com.google.android.libraries.inputmethod.accounts.checker.AccountsCapabilitiesChangedReceiver` | `false` | — |
| `com.google.android.libraries.inputmethod.pixelbundle.PixelBundleBroadcastReceiver` | `true` | — |
| `com.google.android.libraries.inputmethod.workprofile.CanInteractAcrossProfilesBroadcastReceiver` | `false` | `android.content.pm.action.CAN_INTERACT_ACROSS_PROFILES_CHANGED` |
| `com.google.android.libraries.performance.primes.transmitter.LifeboatReceiver` | `false` | — |
| `com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver` | `true` | `android.accounts.action.ACCOUNT_REMOVED` |
| `com.google.android.libraries.phenotype.client.stable.PhenotypeUpdateBackgroundBroadcastReceiver` | `true` | — |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |
| `dev.jason.gboardpatches.extension.webclipboard.WebClipboardPackageReplacedReceiver` | `false` | `android.intent.action.MY_PACKAGE_REPLACED` |

### Content Providers (`12`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.apps.inputmethod.latin.preference.SettingsSearchIndexablesProvider` | `true` | `android.content.action.SEARCH_INDEXABLES_PROVIDER` |
| `com.google.android.apps.inputmethod.libs.clipboard.ClipboardContentProvider` | `false` | — |
| `com.google.android.apps.inputmethod.libs.keyhound.InputActionFileProvider` | `false` | — |
| `com.google.android.apps.inputmethod.libs.swissarmyknife.CrashResistantSwissArmyKnifeFileProvider` | `false` | — |
| `com.google.android.libraries.inputmethod.startup.MainProcessInitializationProvider` | `false` | — |
| `com.google.android.libraries.inputmethod.fileprovider.CrashResistantFileProvider` | `false` | — |
| `com.google.android.libraries.inputmethod.tracing.ColdStartupTraceContentProvider` | `false` | — |
| `com.google.android.libraries.inputmethod.webdebugbridge.WebDebugBridgeContentProvider` | `true` | — |
| `com.google.mlkit.common.internal.MlKitInitProvider` | `false` | — |
| `dev.jason.gboardpatches.extension.lanftp.android.LanFtpStatusProvider` | `false` | — |
| `dev.jason.gboardpatches.extension.backuprestore.flagstore.GboardFlagStoreInitProvider` | `false` | — |
| `dev.jason.gboardpatches.extension.settings.GboardPatchesSettingsProvider` | `false` | — |

### Custom Permissions Declared

- `dev.jason.com.google.android.inputmethod.latin.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `dev.jason.com.google.android.inputmethod.latin.pixelbundle.RECEIVER`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `com.google.android.backup.api_key`
- `com.google.android.gms.version`
- `com.google.android.partnersetup.RLZ_BOUNTY_ACCESS_POINT`
- `libOpenCL-car.so`
- `libOpenCL-pixel.so`
- `libOpenCL.so`
- `libedgetpu_client.google.so`
- `libedgetpu_util.so`

## 4. System Integration & Hook Surface (Extracted from DEX)

### ContentProvider URIs

- `content://com.google.android.gms.common.appdoctor/fixes`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.google.android.setupwizard.deviceorigin`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.AIRPLANE_MODE`
- `android.intent.action.APPLICATION_RESTRICTIONS_CHANGED`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.CHOOSER`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DOCK_EVENT`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.MANAGED_PROFILE_AVAILABLE`
- `android.intent.action.MANAGED_PROFILE_UNAVAILABLE`
- `android.intent.action.MANAGED_PROFILE_UNLOCKED`
- `android.intent.action.MY_PACKAGE_REPLACED`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.OPEN_DOCUMENT_TREE`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PACKAGE_REPLACED`
- `android.intent.action.PICK`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`15`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libandroidx.graphics.path.so` | `10.1 KB` |
| `lib/arm64-v8a/libexpressive_concepts_model_less_predictor_jni_native.so` | `18.1 KB` |
| `lib/arm64-v8a/libfilterframework_jni.so` | `68.3 KB` |
| `lib/arm64-v8a/libgboard_pipeline_jni.so` | `18.1 KB` |
| `lib/arm64-v8a/libgrammar-checker_jni.so` | `18.1 KB` |
| `lib/arm64-v8a/libgraphics-core.so` | `237.8 KB` |
| `lib/arm64-v8a/libimage_processing_util_jni.so` | `31.8 KB` |
| `lib/arm64-v8a/libintegrated_shared_object.so` | `33.60 MB` |
| `lib/arm64-v8a/libjni_signalinitializer.so` | `52.3 KB` |
| `lib/arm64-v8a/libnative_crash_handler_jni.so` | `52.5 KB` |
| `lib/arm64-v8a/libogg_opus_encoder.so` | `18.1 KB` |
| `lib/arm64-v8a/libscam_partition.so` | `18.1 KB` |
| `lib/arm64-v8a/libscam_partitioner.so` | `18.1 KB` |
| `lib/arm64-v8a/libscam_scorer.so` | `18.1 KB` |
| `lib/arm64-v8a/libsurface_util_jni.so` | `4.8 KB` |

### Bundled Assets (`191` total, top 40 shown)

- `assets/art-profile/baseline.prof` (`15.5 KB`)
- `assets/decision_rules.bin` (`0.1 KB`)
- `assets/dexopt/baseline.prof` (`15.8 KB`)
- `assets/dexopt/baseline.profm` (`0.3 KB`)
- `assets/emoji_en_us_20250115185814.zip` (`88.5 KB`)
- `assets/emoji_superpacks_manifest_20250115185814.json` (`0.4 KB`)
- `assets/empty_asset_generated_by_bazel~` (`0.0 KB`)
- `assets/gboard-custom-themes/catalog.json` (`220.3 KB`)
- `assets/interstitial_background_bubbles.gif` (`29.7 KB`)
- `assets/interstitial_foreground_beaker.gif` (`33.3 KB`)
- `assets/language-models/delight-versions.json` (`48.1 KB`)
- `assets/language-models/hmm-versions.json` (`0.3 KB`)
- `assets/language-models/target-bindings.json` (`2.0 KB`)
- `assets/no_suggestions_background_ghost.gif` (`48.1 KB`)
- `assets/oscillating_ghost.gif` (`19.5 KB`)
- `assets/phenotype/com_google_android_gms_auth_account_client_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_gms_clearcut_client_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_gms_droidguardclient_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_gms_icing_mdd_package_metadata.binarypb` (`0.0 KB`)
- `assets/phenotype/com_google_android_gms_learning_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_inputmethod_latin_package_metadata.binarypb` (`0.2 KB`)
- `assets/phenotype/com_google_android_libraries_consentverifier_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_performance_primes_package_metadata.binarypb` (`0.1 KB`)
- `assets/settings-previews/accessibilitylayout/06_accessibility_keyboard.png` (`112.2 KB`)
- `assets/settings-previews/accessibilitylayout/07_accessibility_layout_setting.jpg` (`181.5 KB`)
- `assets/settings-previews/accesspointcount/enabled.png` (`89.3 KB`)
- `assets/settings-previews/accesspointsmenu/03_access_points_legacy.png` (`68.1 KB`)
- `assets/settings-previews/accesspointsmenu/04_access_points_redesigned.png` (`65.0 KB`)
- `assets/settings-previews/clipboard/column_count_one.png` (`378.2 KB`)
- `assets/settings-previews/clipboard/column_count_three.png` (`240.9 KB`)
- `assets/settings-previews/clipboard/preview_lines_default_5.png` (`176.5 KB`)
- `assets/settings-previews/clipboard/preview_lines_extended_8.png` (`222.6 KB`)
- `assets/settings-previews/clipboard/select_all_in_edit_mode.png` (`21.0 KB`)
- `assets/settings-previews/clipboard/show_creation_time.png` (`165.9 KB`)
- `assets/settings-previews/clipboard/show_expiry_countdown.png` (`173.6 KB`)
- `assets/settings-previews/clipboard/show_order_index.png` (`250.5 KB`)
- `assets/settings-previews/clipboard/show_sensitive_content_disabled.png` (`24.2 KB`)
- `assets/settings-previews/clipboard/show_sensitive_content_enabled.png` (`36.7 KB`)
- `assets/settings-previews/closeproactivesuggestions/01_close_proactive_suggestions.png` (`84.6 KB`)
- `assets/settings-previews/cursortrackpad/01_cursor_trackpad_mode.png` (`28.2 KB`)

### `res/xml/` Configuration Files (`3`)

- `res/xml/gboard_patches_lan_ftp_backup_rules.xml` (`312` B)
- `res/xml/gboard_patches_lan_ftp_data_extraction_rules.xml` (`576` B)
- `res/xml/splits0.xml` (`9388` B)

