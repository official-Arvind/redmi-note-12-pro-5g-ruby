# Deep Reverse Engineering Analysis: `com.google.android.setupwizard`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.setupwizard` |
| **Label** | `Android Setup` |
| **APK Path** | `/system_ext/priv-app/SetupWizard/SetupWizard.apk` |
| **APK Size** | `12.78 MB` (`13,399,766` bytes) |
| **SHA-256** | `e12ab3647ada19ea567822269075849d2008ac4e0a066cd05df4d0e9dd5ba33d` |
| **Version** | `235.696410383` (code `32781`) |
| **SDK** | min `N/A` / target `35` |
| **Native ABIs** | `arm64-v8a` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `2`
- **Total Classes**: `7,856` | **Methods**: `50,729` | **Fields**: `24,551` | **Strings**: `32,864`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `(default)` | `6486` |
| `com.google.android.setupwizard` | `328` |
| `j$.util.stream` | `156` |
| `com.google.android.libraries` | `122` |
| `j$.util` | `84` |
| `androidx.camera.camera2.internal` | `48` |
| `org.chromium.support_lib_boundary` | `42` |
| `j$.nio.file` | `41` |
| `j$.time.chrono` | `38` |
| `j$.nio.file.attribute` | `35` |
| `j$.util.concurrent` | `34` |
| `j$.time` | `30` |
| `j$.time.format` | `28` |
| `com.google.android.material` | `26` |
| `com.google.android.setupdesign` | `26` |
| `androidx.camera.video.internal` | `23` |
| `j$.time.temporal` | `23` |
| `com.google.android.gms` | `20` |
| `android.support.v7.widget` | `19` |
| `j$.desugar.sun.nio` | `17` |
| `java.util.function` | `17` |
| `androidx.preference` | `15` |
| `androidx.camera.core.internal` | `12` |
| `j$.util.function` | `12` |
| `androidx.media` | `9` |
| `j$.time.zone` | `9` |
| `androidx.work.impl.background` | `8` |
| `com.google.android.setupcompat` | `8` |
| `java.nio.file` | `7` |
| `com.google.android.apps` | `6` |
| `androidx.work` | `5` |
| `com.android.settingslib.reflection` | `5` |
| `j$.sun.nio.cs` | `5` |
| `android.telephony` | `4` |
| `com.android.onboarding.contracts` | `4` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `124` | **Services**: `29` | **Receivers**: `18` | **Providers**: `12`
- **Uses Permissions**: `92` | **Custom Permissions**: `12` | **Shared Libraries**: `10`

### Activities (`124`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.setupwizard.SetupWizardActivity` | `true` | `android.intent.action.MAIN`, `android.intent.action.DEVICE_INITIALIZATION_WIZARD`, `android.intent.category.HOME` |
| `com.google.android.setupwizard.WizardManagerActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.SetupWizardOrchestratorActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.SetupWizardTestActivity` | `false` | — |
| `com.google.android.setupwizard.deferred.DeferredSetupWizardActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.restore.RestoreAnytimeSetupWizardActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.deferred.DeferredTrampolineActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.deferred.DeferredSettingsSuggestionActivity` | `true` | `android.intent.action.MAIN` |
| `com.google.android.setupwizard.restore.RestoreAnytimeTrampolineActivity` | `true` | `android.intent.category.DEFAULT`, `android.intent.category.SETTINGS_HERO`, `android.intent.category.NOTIFICATION` |
| `com.google.android.setupwizard.SetupWizardExitActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.pairing.DevicePairingWrapper` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.quickstart.CheckQuickStartActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.util.WebDialogActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.google.android.setupwizard.util.SecureInterceptActivity` | `true` | `android.intent.action.WEB_SEARCH`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.google.android.setupwizard.csat.CsatActivity` | `true` | — |
| `com.google.android.setupwizard.provision.EnterpriseProvisioningWrapper` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.provision.ShowProvisioningErrorActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.user.WelcomeActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.deferred.DeferredSetupWelcomeActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.user.UserWarningActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.user.DeviceOwnerUserSetupCompleteActivity` | `true` | `android.app.action.STATE_USER_SETUP_COMPLETE`, `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.carrier.MobileDataActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.carrier.CarrierSetupWrapper` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.account.PaiWrapper` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.carrier.EsimSetupWrapper` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.carrier.QuickSetupEsimSetupWrapper` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.carrier.SlotsSelectionActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.network.NetworkTimeoutActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.network.NoConnectionActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.network.WifiActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.network.NetworkActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.account.AccountSetupWrapper` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.account.SecondAccountSetupWrapper` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.account.AccountExistsActivity` | `false` | — |
| `com.google.android.setupwizard.user.LockScreenWrapper` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.user.BiometricLockWrapper` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.user.QsBiometricLockWrapper` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.accessibility.VoiceSetupWrapper` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.accessibility.VoiceDownloadWrapper` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.restore.IosSetupActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.restore.IosSetupActivityWrapper` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.restore.ChooseRestoreTokenWrapper` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.restore.GetRestoreFlowActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.restore.RestoreProgressActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.setupwizard.restore.D2dMigrationWrapper` | `false` | `android.intent.category.DEFAULT` |

*...and 79 additional activities omitted for brevity.*

### Services (`29`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.setupwizard.restore.RestoreService` | `false` | — |
| `com.google.android.setupwizard.pairing.NearbyBackupService` | `true` | — |
| `com.google.android.setupwizard.logging.ScreenOnClock` | `false` | — |
| `com.google.android.setupwizard.logging.ClearcutLogsUploaderService` | `false` | — |
| `com.google.android.setupwizard.initialsetup.InitialOngoingJobService` | `true` | — |
| `com.google.android.setupwizard.deferred.DeferredSetupScheduler` | `true` | — |
| `com.google.android.setupwizard.deferred.DeferredSetupNotificationSchedulerService` | `true` | — |
| `com.google.android.setupwizard.SetupWizardCleanUpJobService` | `true` | — |
| `com.google.android.setupwizard.deviceorigin.provider.DeviceOriginWipeOutJobService` | `true` | — |
| `com.google.android.setupwizard.deferred.DeferredOngoingService` | `false` | — |
| `com.google.android.setupwizard.initialsetup.InitialOngoingService` | `false` | — |
| `com.google.android.setupwizard.carrier.PartnerSetupService` | `true` | — |
| `com.google.android.setupwizard.compat.SetupCompatService` | `true` | — |
| `com.google.android.setupwizard.util.NetworkInterceptService` | `true` | — |
| `com.google.android.setupwizard.predeferred.PreDeferredLifecycleScheduler` | `implicit` | — |
| `com.google.android.setupwizard.predeferred.PreDeferredServiceScheduler` | `implicit` | — |
| `com.google.android.setupwizard.predeferred.PreDeferredUpdateService` | `implicit` | — |
| `com.google.android.setupwizard.notification.SetupNotificationService` | `true` | — |
| `com.google.android.enterprise.connectedapps.CrossProfileConnector_Service` | `false` | — |
| `com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService` | `false` | — |
| `com.google.android.setupwizard.tasks.SetupWizardOnboardingTaskManagerService` | `true` | — |
| `android.net.http.MetaDataHolder` | `false` | — |
| `com.android.onboarding.process.onboardinghost.KeepAliveControllerService` | `true` | — |
| `androidx.camera.core.impl.MetadataHolderService` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `androidx.work.impl.background.systemalarm.SystemAlarmService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `com.google.android.build.data.PropertiesServiceHolder` | `false` | — |

### Broadcast Receivers (`18`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.setupwizard.pairing.PairingBootReceiver` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `com.google.android.setupwizard.util.SetupWizardUserInitReceiver` | `true` | `android.intent.action.USER_INITIALIZE` |
| `com.google.android.setupwizard.deferred.ComponentStateMitigationReceiver` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `com.google.android.setupwizard.deferred.PostSetupLifecycleBootReceiver` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `com.google.android.setupwizard.PackageUpdatedBroadcastReceiver` | `false` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.setupwizard.deferred.DeferredNotificationDismissedReceiver` | `false` | — |
| `com.google.android.setupwizard.notification.NotificationDeleteReceiver` | `false` | — |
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

### Content Providers (`12`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.setupwizard.deviceorigin.provider.DeviceOriginProvider` | `true` | — |
| `com.google.android.setupwizard.deferred.DeferredSuggestionSummaryProvider` | `true` | `com.android.settings.action.SUGGESTION_STATE_PROVIDER` |
| `com.google.android.setupwizard.partner.PartnerCustomizationProvider` | `true` | — |
| `com.google.android.setupwizard.phenotype.PhenotypeProvider` | `true` | — |
| `com.google.android.setupwizard.account.CapabilityProvider` | `true` | — |
| `com.google.android.setupwizard.account.AccountProvider` | `true` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.google.android.setupwizard.SetupWizardStateProvider` | `false` | — |
| `com.google.android.setupwizard.feature.FeatureStateProvider` | `true` | — |
| `com.google.android.setupwizard.util.PhysicalMetricLogProvider` | `true` | — |
| `com.google.android.setupwizard.provision.provider.SilentProvisioningProvider` | `true` | — |
| `com.android.onboarding.bedsteadonboarding.providers.TestContentProvider` | `true` | — |

### Custom Permissions Declared

- `com.google.android.setupwizard.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.google.android.setupwizard.PARTNER_SETUP`
- `com.google.android.setupwizard.READ_DEFERRED_SETUP_REASON`
- `com.google.android.setupwizard.READ_DEVICE_ORIGIN`
- `com.google.android.setupwizard.READ_DEVICE_ORIGIN_FIRST_PARTY`
- `com.google.android.setupwizard.SETUP`
- `com.google.android.setupwizard.SETUP_BTS`
- `com.google.android.setupwizard.SETUP_COMPAT_SERVICE`
- `com.google.android.setupwizard.SETUP_PROGRESS_SERVICE`
- `com.google.android.setupwizard.SetupWizardApplication`
- `com.google.android.setupwizard.WRITE_DEVICE_ORIGIN`
- `com.google.android.setupwizard.pairing.NEARBY_BACKUP_SERVICE`

### Shared & Native Library Dependencies

- `android.SETUP_VERSION`
- `android.app.extra.PROVISIONING_DISCLAIMER_CONTENT`
- `android.app.extra.PROVISIONING_DISCLAIMER_HEADER`
- `android.max_aspect`
- `android.nfc.disable_beam_default`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `com.google.android.gms.version`
- `com.google.android.gms.vision.DEPENDENCIES`
- `org.apache.http.legacy`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `ro.product.model`

### ContentProvider URIs

- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.google.android.setupwizard.deferred/getsummary`
- `content://com.google.android.setupwizard.deviceorigin`
- `content://com.google.settings/partner`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED`
- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CARRIER_SETUP`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.FACTORY_RESET`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.MANAGED_PROFILE_AVAILABLE`
- `android.intent.action.MANAGED_PROFILE_UNAVAILABLE`
- `android.intent.action.MANAGED_PROFILE_UNLOCKED`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SIM_STATE_CHANGED`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_INITIALIZE`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`2`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libbarhopper_qr_only_jni.so` | `180.1 KB` |
| `lib/arm64-v8a/libimage_processing_util_jni.so` | `28.9 KB` |

### Bundled Assets (`10` total, top 40 shown)

- `assets/dexopt/baseline.prof` (`1.1 KB`)
- `assets/dexopt/baseline.profm` (`0.2 KB`)
- `assets/empty_asset_generated_by_bazel~` (`0.0 KB`)
- `assets/phenotype/com_google_android_libraries_consentverifier_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_mdi_sync_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_onboarding_package_metadata.binarypb` (`0.0 KB`)
- `assets/phenotype/com_google_android_libraries_onegoogle_package_metadata.binarypb` (`0.2 KB`)
- `assets/phenotype/com_google_android_libraries_performance_primes_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_surveys_package_metadata.binarypb` (`0.0 KB`)
- `assets/phenotype/com_google_android_setupwizard_package_metadata.binarypb` (`0.1 KB`)

