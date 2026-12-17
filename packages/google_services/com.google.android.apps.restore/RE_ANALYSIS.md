# Deep Reverse Engineering Analysis: `com.google.android.apps.restore`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.apps.restore` |
| **Label** | `Android Switch` |
| **APK Path** | `/data/app/~~Oh_TetMT5rVxgv8pMfziHQ==/com.google.android.apps.restore-ztrRPjqA81CkwBR9rI5oaw==/base.apk` |
| **APK Size** | `25.97 MB` (`27,233,044` bytes) |
| **SHA-256** | `8675b62956b1f2d419d1f8e106a13c917ca5efe679d9342ed9d8f8a1187111ec` |
| **Version** | `1.0.1029965438` (code `1194228`) |
| **SDK** | min `N/A` / target `37` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `4`
- **Total Classes**: `16,332` | **Methods**: `103,165` | **Fields**: `67,443` | **Strings**: `77,548`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `(default)` | `15081` |
| `com.google.android.apps` | `151` |
| `j$.util.stream` | `142` |
| `com.google.android.gms` | `88` |
| `j$.util` | `86` |
| `org.chromium.net` | `66` |
| `j$.nio.file` | `66` |
| `j$.nio.file.attribute` | `49` |
| `com.google.android.setupdesign` | `46` |
| `androidx.appsearch.builtintypes` | `40` |
| `com.google.android.material` | `40` |
| `j$.time.chrono` | `36` |
| `j$.time.format` | `36` |
| `j$.time` | `35` |
| `j$.util.concurrent` | `30` |
| `com.google.android.libraries` | `29` |
| `j$.time.temporal` | `24` |
| `java.util.function` | `21` |
| `android.support.v7.widget` | `20` |
| `j$.desugar.sun.nio` | `20` |
| `androidx.preference` | `15` |
| `j$.util.function` | `15` |
| `androidx.appsearch.usagereporting` | `10` |
| `com.google.apps.tiktok` | `10` |
| `java.nio.file` | `10` |
| `androidx.media` | `9` |
| `j$.nio.channels` | `9` |
| `com.google.android.setupcompat` | `8` |
| `j$.time.zone` | `8` |
| `com.android.onboarding.config` | `6` |
| `androidx.work` | `5` |
| `android.net.http` | `5` |
| `j$.sun.nio.cs` | `5` |
| `com.google.android.wizardmanager` | `4` |
| `j$.io` | `4` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `54` | **Services**: `35` | **Receivers**: `17` | **Providers**: `4`
- **Uses Permissions**: `53` | **Custom Permissions**: `10` | **Shared Libraries**: `2`

### Activities (`54`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.apps.restore.osmigration.data.credentials.importer.PasskeyRecoveryProxyActivity` | `false` | — |
| `com.google.android.apps.pixelmigrate.component.FlowChoiceActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.pixelmigrate.migrate.component.UsbD2dMigrateFlowActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.pixelmigrate.common.component.WorkProfileSetupActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.pixelmigrate.common.component.IosSetupActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.pixelmigrate.component.RestoreChoiceActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.pixelmigrate.migrate.component.MultiD2dMigrateFlowActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.pixelmigrate.cloudrestore.component.CloudRestoreFlowActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.pixelmigrate.migrate.component.D2dWizardManager` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.pixelmigrate.cloudrestore.component.KeyRecoveryLockScreenEntryActivity` | `true` | — |
| `com.google.android.apps.pixelmigrate.component.StubLauncherActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.HOME`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.pixelmigrate.cloudrestore.component.AppPickerHostActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.restore.backup.optin.navroot.NavRootActivity` | `false` | — |
| `com.google.android.apps.restore.crossoem.oemexportservice.CrossOemExportActivity` | `false` | — |
| `com.google.android.apps.restore.csat.RestoreCsatActivity` | `false` | — |
| `com.google.android.apps.restore.headstart.account.HeadStartAccountSelectorActivity` | `false` | — |
| `com.google.android.apps.restore.headstart.HeadStartRootActivity` | `false` | — |
| `com.google.android.apps.restore.onboarding.ace.ProactiveAssistanceActivity` | `false` | — |
| `com.google.android.apps.restore.onboarding.bestofgoogleai.BestOfGoogleAiActivity` | `false` | — |
| `com.google.android.apps.restore.onboarding.personalization.PersonalizationActivity` | `false` | — |
| `com.google.android.apps.restore.onboarding.setupcompanion.SetupCompanionActivity` | `false` | — |
| `com.google.android.apps.restore.onboarding.setupcompanion.trampoline.TrampolineActivity` | `false` | — |
| `com.google.android.apps.restore.onboarding.suggestedactions.SuggestedActionsActivity` | `false` | — |
| `com.google.android.apps.restore.osmigration.export.ExportActivity` | `false` | — |
| `com.google.android.apps.restore.osmigration.importer.accountapps.AccountAppsActivity` | `false` | — |
| `com.google.android.apps.restore.osmigration.importer.accountselector.AccountSelectionActivity` | `false` | — |
| `com.google.android.apps.restore.osmigration.importer.playtos.PlayTosActivity` | `false` | — |
| `com.google.android.apps.restore.qs.navroot.NavRootActivity` | `false` | — |
| `com.google.android.apps.restore.restoreanytime.intro.IntroActivity` | `false` | — |
| `com.google.android.apps.restore.restoreanytime.trampoline.TrampolineActivity` | `false` | — |
| `com.google.android.apps.restore.whatsappimport.entrypoint.WhatsappImportActivity` | `false` | — |
| `com.google.android.gms.common.api.GoogleApiActivity` | `false` | — |
| `com.google.android.libraries.surveys.internal.view.SurveyActivity` | `false` | — |
| `com.google.apps.tiktok.account.ui.modalselector.SelectAccountActivity` | `false` | — |
| `com.google.apps.tiktok.nav.gateway.AnimatedGatewayActivity` | `true` | — |
| `com.google.apps.tiktok.nav.gateway.GatewayActivity` | `true` | — |
| `com.google.android.apps.restore.backup.optin.general.GeneralOptIn` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.restore.crossoem.oemexportservice.CrossOemExportGateway` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.restore.headstart.HeadStart` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.google.android.apps.restore.onboarding.ace.ProactiveAssistance` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.restore.onboarding.bestofgoogleai.BestOfGoogleAi` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.restore.onboarding.personalization.PersonalizationOnboarding` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.restore.onboarding.setupcompanion.SetupCompanion` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.restore.onboarding.setupcompanion.trampoline.Trampoline` | `true` | `android.intent.action.MAIN` |
| `com.google.android.apps.restore.onboarding.suggestedactions.SuggestedActions` | `true` | `android.intent.category.DEFAULT` |

*...and 9 additional activities omitted for brevity.*

### Services (`35`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService` | `false` | — |
| `com.google.android.apps.pixelmigrate.migrate.component.UsbD2dMigrateService` | `true` | — |
| `com.google.android.apps.pixelmigrate.migrate.component.MultiTransportD2dMigrateServiceV2` | `implicit` | — |
| `com.google.android.apps.pixelmigrate.cloudrestore.service.RestoreService` | `implicit` | — |
| `com.google.android.apps.pixelmigrate.cloudrestore.component.CloudRestoreService` | `implicit` | — |
| `com.google.android.apps.pixelmigrate.migrate.utilities.PreservedFileCleanerService` | `implicit` | — |
| `com.google.android.apps.pixelmigrate.migrate.ios.appdatareader.AppDataReaderService` | `true` | — |
| `com.google.android.apps.pixelmigrate.migrate.ios.appdatatester.AppDataTesterService` | `true` | — |
| `com.google.android.apps.pixelmigrate.migrate.ios.appdatawriter.AppDataWriterService` | `true` | — |
| `com.google.android.apps.restore.backup.apiservice.BackupOptInApiEndpointService` | `true` | — |
| `com.google.android.apps.restore.backup.externalstorage.apiservice.ExternalStorageBackupApiEndpointService` | `true` | — |
| `com.google.android.apps.restore.backup.photos.apiservice.PhotosBackupApiEndpointService` | `true` | — |
| `com.google.android.apps.restore.crossoem.agent.CrossOemBackupAndRestoreService` | `true` | — |
| `com.google.android.apps.restore.crossoem.oemexportservice.CrossOemExportService` | `true` | `io.grpc.action.BIND` |
| `com.google.android.apps.restore.onboarding.ace.api.AgentUnderstanderApiEndpointService` | `true` | — |
| `com.google.android.apps.restore.osmigration.data.credentials.importer.recovery.CredentialRecoveryService` | `true` | `grpc.io.action.BIND` |
| `com.google.android.apps.restore.osmigration.export.ExportService` | `false` | — |
| `com.google.android.apps.restore.osmigration.oemimportflow.OemImportFlowService` | `true` | `io.grpc.action.BIND` |
| `com.google.android.apps.restore.restorechoices.api.RestoreChoicesApiEndpointService` | `true` | — |
| `com.google.android.apps.restore.restoreprogress.RestoreProgressService` | `true` | — |
| `com.google.android.apps.restore.restoresummary.RestoreSummaryEndpointService` | `true` | `grpc.io.action.BIND` |
| `com.google.android.apps.restore.systemrestore.SystemRestoreService` | `false` | — |
| `com.google.android.apps.restore.tasks.RestoreTaskManagerService` | `true` | — |
| `com.google.android.apps.restore.transport.BackupTransportService` | `false` | — |
| `com.google.android.gms.nearby.exposurenotification.WakeUpService` | `true` | — |
| `com.google.android.gms.tapandpay.issuer.GeneratePaymentCredentialsService` | `true` | — |
| `com.google.android.libraries.directboot.DirectBootHelperService` | `false` | — |
| `com.google.apps.tiktok.concurrent.AndroidFuturesService` | `false` | — |
| `com.google.apps.tiktok.concurrent.InternalForegroundService` | `false` | — |
| `com.google.frameworks.client.data.android.server.tiktok.MainProcessEndpointService` | `false` | — |
| `android.net.http.MetaDataHolder` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `com.google.android.build.data.PropertiesServiceHolder` | `false` | — |

### Broadcast Receivers (`17`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.apps.restore.osmigration.data.credentials.importer.SetupWizardFinishedReceiver_Receiver` | `true` | — |
| `com.google.android.apps.pixelmigrate.component.LauncherRestoreStartReceiver` | `true` | — |
| `com.google.android.apps.pixelmigrate.component.LauncherRestoreFinishReceiver` | `true` | — |
| `com.google.android.apps.restore.backup.photos.datastore.PhotosBackupAccountReceiver_Receiver` | `true` | `android.accounts.action.ACCOUNT_REMOVED` |
| `com.google.android.apps.restore.csat.RestoreCsatSetupWizardFinishedReceiver_Receiver` | `true` | — |
| `com.google.android.apps.restore.onboarding.personalization.AppInstallReceiver_Receiver` | `true` | — |
| `com.google.android.apps.restore.osmigration.oemvalidation.ValidationReceiver_Receiver` | `false` | `android.intent.action.VALIDATION_CAPABILITIES`, `android.intent.action.VALIDATION_IMPORT`, `android.intent.action.VALIDATION_EXPORT` |
| `com.google.android.apps.restore.restoreanytime.availability.SettingEntryUpdateReceiver_Receiver` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `com.google.android.libraries.appdoctor.AppDoctorReceiver` | `true` | — |
| `com.google.android.libraries.performance.primes.transmitter.LifeboatReceiver` | `false` | — |
| `com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver` | `true` | `android.accounts.action.ACCOUNT_REMOVED` |
| `com.google.android.libraries.phenotype.client.stable.PhenotypeUpdateBackgroundBroadcastReceiver` | `true` | — |
| `com.google.apps.tiktok.account.data.device.DeviceAccountsChangedReceiver_Receiver` | `true` | — |
| `com.google.apps.tiktok.experiments.phenotype.ConfigurationUpdatedReceiver_Receiver` | `true` | — |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |

### Content Providers (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.google.android.apps.pixelmigrate.common.component.LauncherLayoutContentProvider` | `true` | — |
| `com.google.android.apps.restore.fileprovider.RestoreFileProvider` | `false` | — |
| `com.google.android.apps.restore.settingscard.SuggestionCardStateProvider` | `true` | `com.android.settings.action.SUGGESTION_STATE_PROVIDER` |

### Custom Permissions Declared

- `android.app.PROPERTY_RESTRICT_USB_OVERLAY_ACTIVITIES`
- `android.intent.action.VIEW`
- `android.intent.category.BROWSABLE`
- `androidx.window.extensions.layout.EngagementModeService`
- `com.android.setupwizard.action.PARTNER_CUSTOMIZATION`
- `com.android.vending.setup.IPlayP2pRestoreService.BIND`
- `com.google.android.apps.restore.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.google.android.apps.restore.Restore_Application`
- `com.google.android.apps.restore.permission.INSTALL_SELECTED_APPS`
- `com.google.android.setupcompat.restore.restoreprogress.RESTORE_PROGRESS_SERVICE_ACTION`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `ro.product.first_api_level`
- `ro.product.model`

### ContentProvider URIs

- `content://com.android.people`
- `content://com.google.android.gms.common.appdoctor/fixes`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.google.android.setupwizard.deviceorigin`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.APPLICATION_PREFERENCES`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_SCANNER_SCAN_FILE`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PACKAGE_REPLACED`
- `android.intent.action.PACKAGE_RESTARTED`
- `android.intent.action.SET_WALLPAPER`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VALIDATION_CAPABILITIES`
- `android.intent.action.VALIDATION_EXPORT`
- `android.intent.action.VALIDATION_IMPORT`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`20` total, top 40 shown)

- `assets/dexopt/baseline.prof` (`1.9 KB`)
- `assets/dexopt/baseline.profm` (`0.1 KB`)
- `assets/empty_asset_generated_by_bazel~` (`0.0 KB`)
- `assets/phenotype/com_google_android_apps_pixelmigrate_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_euicc_package_metadata.binarypb` (`0.0 KB`)
- `assets/phenotype/com_google_android_gms_auth_account_client_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_gms_clearcut_client_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_gms_esim_package_metadata.binarypb` (`0.0 KB`)
- `assets/phenotype/com_google_android_libraries_consentverifier_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_mdi_sync_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_onboarding_package_metadata.binarypb` (`0.0 KB`)
- `assets/phenotype/com_google_android_libraries_onegoogle_package_metadata.binarypb` (`0.2 KB`)
- `assets/phenotype/com_google_android_libraries_performance_primes_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_personalization_footprints_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_surveys_package_metadata.binarypb` (`0.0 KB`)
- `assets/phenotype/com_google_privacy_ptoken_ondevice_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/restore_android_device_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/restore_android_device_testing_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/tiktok_device_package_metadata.binarypb` (`4.2 KB`)
- `assets/phenotype/tiktok_directboot_package_metadata.binarypb` (`4.2 KB`)

### `res/xml/` Configuration Files (`42`)

- `res/xml/com_google_android_apps_pixelmigrate_phenotype.xml` (`1060` B)
- `res/xml/com_google_android_euicc_phenotype.xml` (`688` B)
- `res/xml/com_google_android_gms_auth_account_client_phenotype.xml` (`712` B)
- `res/xml/com_google_android_gms_clearcut_client_phenotype.xml` (`1160` B)
- `res/xml/com_google_android_gms_esim_phenotype.xml` (`496` B)
- `res/xml/com_google_android_libraries_consentverifier_phenotype.xml` (`512` B)
- `res/xml/com_google_android_libraries_mdi_sync_phenotype.xml` (`840` B)
- `res/xml/com_google_android_libraries_onboarding_phenotype.xml` (`508` B)
- `res/xml/com_google_android_libraries_onegoogle_phenotype.xml` (`1728` B)
- `res/xml/com_google_android_libraries_performance_primes_phenotype.xml` (`840` B)
- `res/xml/com_google_android_libraries_personalization_footprints_phenotype.xml` (`724` B)
- `res/xml/com_google_android_libraries_surveys_phenotype.xml` (`624` B)
- `res/xml/com_google_privacy_ptoken_ondevice_phenotype.xml` (`708` B)
- `res/xml/fileprovider_paths.xml` (`440` B)
- `res/xml/items_app_data_failure_summary.xml` (`120` B)
- `res/xml/items_apps.xml` (`452` B)
- `res/xml/items_apps_v2.xml` (`120` B)
- `res/xml/items_choose_how_to_copy.xml` (`820` B)
- `res/xml/items_devices.xml` (`324` B)
- `res/xml/items_ios_hotspot_instruction.xml` (`1280` B)
- `res/xml/items_restore_choice.xml` (`704` B)
- `res/xml/items_restore_choice_expressive.xml` (`708` B)
- `res/xml/items_unmatched_apps.xml` (`120` B)
- `res/xml/m3_button_group_child_size_change.xml` (`572` B)
- `res/xml/m3_list_item_shape_state_list.xml` (`1484` B)
- `res/xml/m3_split_button_inner_corner_size_state_list.xml` (`740` B)
- `res/xml/m3expressive_button_shape_state_list.xml` (`748` B)
- `res/xml/m3expressive_connected_buttons_inner_corner_size_state_list.xml` (`740` B)
- `res/xml/restore_android_device_phenotype.xml` (`1044` B)
- `res/xml/restore_android_device_testing_phenotype.xml` (`928` B)

