# Deep Reverse Engineering Analysis: `com.google.android.apps.safetyhub`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.apps.safetyhub` |
| **Label** | `Personal Safety` |
| **APK Path** | `/data/app/~~ZrNuNOZ5y4v-jWCE_lZ7Vg==/com.google.android.apps.safetyhub-TenHmIEQScX7ukurml7Seg==/base.apk` |
| **APK Size** | `23.56 MB` (`24,702,243` bytes) |
| **SHA-256** | `e0756851fab8f31ccec0b954844da373d6b3cc4952a03a617fbef36108b65b60` |
| **Version** | `2026.10.01.991548865.0-release_gms` (code `100918613`) |
| **SDK** | min `N/A` / target `36` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `4`
- **Total Classes**: `17,634` | **Methods**: `117,723` | **Fields**: `67,743` | **Strings**: `69,059`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `(default)` | `16434` |
| `j$.util.stream` | `136` |
| `com.google.android.apps` | `115` |
| `j$.util` | `80` |
| `com.google.android.libraries` | `74` |
| `com.google.android.gms` | `67` |
| `org.chromium.net` | `66` |
| `j$.nio.file` | `52` |
| `j$.nio.file.attribute` | `51` |
| `com.google.android.material` | `50` |
| `com.google.android.setupdesign` | `40` |
| `j$.time` | `37` |
| `j$.time.chrono` | `36` |
| `j$.util.concurrent` | `28` |
| `j$.time.format` | `26` |
| `com.android.settingslib.widget` | `25` |
| `android.support.v7.widget` | `23` |
| `j$.time.temporal` | `21` |
| `java.util.function` | `20` |
| `j$.util.function` | `18` |
| `j$.desugar.sun.nio` | `17` |
| `androidx.preference` | `15` |
| `com.google.apps.tiktok` | `10` |
| `androidx.media` | `9` |
| `androidx.slice` | `8` |
| `java.nio.file` | `8` |
| `j$.time.zone` | `8` |
| `j$.nio.channels` | `7` |
| `com.android.onboarding.config` | `6` |
| `com.google.android.setupcompat` | `6` |
| `android.net.http` | `5` |
| `androidx.work` | `5` |
| `j$.sun.nio.cs` | `5` |
| `androidx.slice.widget` | `4` |
| `com.google.android.wizardmanager` | `4` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `59` | **Services**: `22` | **Receivers**: `30` | **Providers**: `9`
- **Uses Permissions**: `43` | **Custom Permissions**: `3` | **Shared Libraries**: `2`

### Activities (`59`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.apps.safetyhub.common.account.errorhandler.AccountErrorActivity` | `false` | — |
| `com.google.android.apps.safetyhub.common.account.selector.ui.SafetyHubSelectAccountActivity` | `false` | — |
| `com.google.android.apps.safetyhub.common.account.selector.ui.SafetyHubPseudonymousOnlySignInActivity` | `false` | — |
| `com.google.android.apps.safetyhub.common.permission.impl.RuntimePermissionDialogActivity` | `false` | — |
| `com.google.android.apps.safetyhub.demo.ui.FeatureDemoActivity` | `false` | — |
| `com.google.android.apps.safetyhub.emergencycall.settings.LegacyEmergencyCallSettingsActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.safetyhub.emergencycontacts.settings.EmergencyContactsSettingsActivity` | `false` | — |
| `com.google.android.apps.safetyhub.emergencycontacts.settings.EmergencyContactsReorderActivity` | `false` | — |
| `com.google.android.apps.safetyhub.emergencycontacts.settings.EditEmergencyContactsSettingsActivity` | `false` | — |
| `com.google.android.apps.safetyhub.emergencydialer.ui.EmergencyDialerActivity` | `true` | `android.intent.action.DIAL_EMERGENCY`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.safetyhub.emergencydialer.ui.DialPadActivity` | `false` | — |
| `com.google.android.apps.safetyhub.emergencyrecording.settings.EmergencyRecordingSettingsActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.safetyhub.emergencyrecording.ui.EmergencySosVideoRecordingActivity` | `false` | — |
| `com.google.android.apps.safetyhub.emergencysharing.checkin.CheckinActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.safetyhub.emergencysharing.onboarding.IncidentOnboardingActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.safetyhub.emergencysharing.settings.EmergencySharingSettingsActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.safetyhub.emergencysharing.settings.SafetyCheckSettingsActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.safetyhub.emergencysharing.ui.CurrentIncidentActivity` | `false` | `com.google.android.apps.safetyhub.onalert.action.ESCALATE_ONALERT`, `com.google.android.apps.safetyhub.onalert.action.EXTEND_ONALERT`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.safetyhub.emergencysharing.ui.LsrConsentActivity` | `false` | — |
| `com.google.android.apps.safetyhub.emergencysharing.ui.MdrNoticeActivity` | `false` | — |
| `com.google.android.apps.safetyhub.emergencysos.onboarding.ui.EmergencySosOnboardingActivity` | `false` | — |
| `com.google.android.apps.safetyhub.emergencysos.settings.EmergencySosSettingsActivity` | `false` | `com.android.google.apps.safetyhub.action.esos_settings_internal`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.safetyhub.emergencysos.ui.EmergencySosActivity` | `false` | `com.android.systemui.action.LAUNCH_EMERGENCY`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.safetyhub.home.HomeActivity` | `false` | — |
| `com.google.android.apps.safetyhub.LauncherActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER` |
| `com.google.android.apps.safetyhub.lockscreen.LockScreenActivity` | `true` | `android.telephony.action.EMERGENCY_ASSISTANCE`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.safetyhub.main.errors.ErrorsActivity` | `false` | — |
| `com.google.android.apps.safetyhub.main.updates.UpdatesActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.safetyhub.medicalinfo.ui.LegacyMedicalInfoSettingsActivity` | `false` | — |
| `com.google.android.apps.safetyhub.medicalinfo.ui.MedicalInfoSettingsActivity` | `false` | — |
| `com.google.android.apps.safetyhub.settings.emergencyinfoaccess.EmergencyInfoAccessSettingsActivity` | `false` | — |
| `com.google.android.apps.safetyhub.settings.ui.MainSettingsActivity` | `false` | — |
| `com.google.android.apps.safetyhub.settings.ui.DemoSettingsActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.safetyhub.setupflow.suw.SuwEntryActivity` | `false` | — |
| `com.google.android.apps.safetyhub.setupflow.suw.SuwFlowActivity` | `false` | — |
| `com.google.android.apps.safetyhub.setupflow.suw.SafetySuwActivity` | `false` | — |
| `com.google.android.apps.safetyhub.videorecording.gallery.ui.RecordingGalleryActivity` | `false` | — |
| `com.google.android.gms.common.api.GoogleApiActivity` | `false` | — |
| `com.google.android.libraries.notifications.entrypoints.systemtray.SystemTrayActivity` | `false` | — |
| `com.google.android.libraries.onegoogle.accountmanagement.AddAccountActivity` | `false` | — |
| `com.google.android.libraries.social.licenses.LicenseMenuActivity` | `true` | — |
| `com.google.android.libraries.social.licenses.LicenseActivity` | `false` | — |
| `com.google.android.libraries.surveys.internal.view.SurveyActivity` | `false` | — |
| `com.google.apps.tiktok.account.ui.modalselector.SelectAccountActivity` | `false` | — |
| `com.google.apps.tiktok.nav.gateway.AnimatedGatewayActivity` | `true` | — |

*...and 14 additional activities omitted for brevity.*

### Services (`22`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService` | `false` | — |
| `com.google.android.apps.safetyhub.els.SafetyHubProvideAdditionalEmergencyInformationService` | `true` | `grpc.io.action.BIND` |
| `com.google.android.apps.safetyhub.emergencycontacts.dataservice.impl.Cp2PendingUpdateObserver` | `true` | — |
| `com.google.android.apps.safetyhub.emergencyrecording.postprocess.impl.RecordingPostProcessService` | `false` | `com.google.android.apps.safetyhub.action.service.UPLOAD_EMERGENCY_RECORDING`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.safetyhub.emergencysharing.foregroundservice.IncidentForegroundService` | `false` | `com.google.android.apps.safetyhub.action.service.CHECK_IN`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.safetyhub.emergencysos.demo.ui.EmergencySosDemoForegroundService` | `false` | — |
| `com.google.android.apps.safetyhub.emergencysos.ui.EmergencySosCountdownForegroundService` | `false` | — |
| `com.google.android.apps.safetyhub.fcmreceiver.FcmReceiverService` | `false` | — |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `com.google.android.apps.safetyhub.setupflow.safetysuw.tasks.SafetyOnboardingTaskManagerService` | `true` | — |
| `com.google.android.apps.safetyhub.videorecording.controller.impl.service.CameraForegroundService` | `false` | — |
| `com.google.android.apps.safetyhub.wearappbridge.listener.service.ExportedEndpointService` | `true` | — |
| `com.google.android.libraries.directboot.DirectBootHelperService` | `false` | — |
| `com.google.android.libraries.notifications.entrypoints.scheduled.ScheduledTaskService` | `false` | — |
| `com.google.apps.tiktok.concurrent.AndroidFuturesService` | `false` | — |
| `com.google.apps.tiktok.concurrent.InternalForegroundService` | `false` | — |
| `android.net.http.MetaDataHolder` | `false` | — |
| `com.google.firebase.messaging.FirebaseMessagingService` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `com.google.android.build.data.PropertiesServiceHolder` | `false` | — |

### Broadcast Receivers (`30`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.apps.safetyhub.common.devicestatus.dataservice.impl.DeviceStatusBroadcastReceiver_Receiver` | `false` | `android.os.action.POWER_SAVE_MODE_CHANGED` |
| `com.google.android.apps.safetyhub.common.notification.impl.NotificationDismissalReceiver_Receiver` | `false` | — |
| `android.content.BroadcastReceiver` | `true` | `com.google.android.gms.supervision.action.PARENTAL_CONTROLS_SUPPORT` |
| `com.google.android.apps.safetyhub.emergencycall.receiver.ESosEmergencyCallEndBroadcastReceiver_Receiver` | `false` | `com.google.android.apps.safetyhub.emergencysos.action.ECALL_ENDED` |
| `com.google.android.apps.safetyhub.emergencydialer.ui.ImeiOnLockscreenCapabilityReceiver` | `true` | `com.google.android.gms.personalsafety.action.DISPLAYS_IMEI_ON_LOCK_SCREEN` |
| `com.google.android.apps.safetyhub.emergencysharing.receiver.IncidentTimezoneChangedBroadcastReceiver_Receiver` | `true` | `android.intent.action.TIMEZONE_CHANGED` |
| `com.google.android.apps.safetyhub.emergencysharing.receiver.LsrBroadcastReceiver_Receiver` | `true` | — |
| `com.google.android.apps.safetyhub.emergencysharing.receiver.IncidentCommandBroadcastReceiver_Receiver` | `false` | `com.google.android.apps.safetyhub.onalert.action.LAUNCH_CHECK_IN`, `com.google.android.apps.safetyhub.onalert.action.CANCEL_CHECK_IN_NOTIFICATION`, `com.google.android.apps.safetyhub.onalert.action.PRE_CHECK_IN` |
| `com.google.android.apps.safetyhub.emergencysos.receiver.EsosDontShowNotificationAgainReceiver_Receiver` | `false` | `com.google.android.apps.safetyhub.emergencysos.action.DONT_SHOW_NOTIFICATION_AGAIN` |
| `com.google.android.apps.safetyhub.localechange.LocaleChangedBroadcastReceiver_Receiver` | `true` | `android.intent.action.LOCALE_CHANGED` |
| `com.google.android.apps.safetyhub.startup.StartupBroadcastReceiver_Receiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.safetyhub.userpref.backup.impl.UserPrefInitBroadcastReceiver_Receiver` | `false` | `com.google.android.apps.safetyhub.userepref.action.INITIALIZATION` |
| `com.google.android.libraries.appdoctor.AppDoctorReceiver` | `true` | — |
| `com.google.android.libraries.notifications.entrypoints.blockstatechanged.BlockStateChangedReceiver` | `true` | `android.app.action.APP_BLOCK_STATE_CHANGED`, `android.app.action.NOTIFICATION_CHANNEL_BLOCK_STATE_CHANGED`, `android.app.action.NOTIFICATION_CHANNEL_GROUP_BLOCK_STATE_CHANGED` |
| `com.google.android.libraries.notifications.entrypoints.systemtray.SystemTrayBroadcastReceiver` | `false` | — |
| `com.google.android.libraries.notifications.platform.entrypoints.accountchanged.AccountChangedReceiver` | `true` | — |
| `com.google.android.libraries.notifications.platform.entrypoints.localechanged.LocaleChangedReceiver` | `true` | `android.intent.action.LOCALE_CHANGED` |
| `com.google.android.libraries.notifications.platform.entrypoints.restart.RestartReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `com.google.android.libraries.notifications.platform.entrypoints.timezonechanged.TimezoneChangedReceiver` | `true` | `android.intent.action.TIMEZONE_CHANGED` |
| `com.google.android.libraries.notifications.platform.entrypoints.update.UpdateReceiver` | `true` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.libraries.performance.primes.transmitter.LifeboatReceiver` | `false` | — |
| `com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver` | `true` | `android.accounts.action.ACCOUNT_REMOVED` |
| `com.google.android.libraries.phenotype.client.stable.PhenotypeUpdateBackgroundBroadcastReceiver` | `true` | — |
| `com.google.apps.tiktok.account.data.device.DeviceAccountsChangedReceiver_Receiver` | `true` | — |
| `com.google.apps.tiktok.experiments.phenotype.ConfigurationUpdatedReceiver_Receiver` | `true` | — |
| `com.google.firebase.iid.FirebaseInstanceIdReceiver` | `true` | `com.google.android.c2dm.intent.RECEIVE` |
| `androidx.remotecallback.ProviderRelayReceiver` | `false` | — |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |

### Content Providers (`9`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `` | `implicit` | — |
| `com.google.android.apps.safetyhub.common.debug.DebugProvider` | `false` | — |
| `com.google.android.apps.safetyhub.emergencycontacts.settings.EmergencyContactsSettingSummaryContentProvider` | `false` | — |
| `com.google.android.apps.safetyhub.emergencyrecording.data.impl.EmergencyRecordingFileProvider` | `false` | — |
| `com.google.firebase.provider.FirebaseInitProvider` | `false` | — |
| `androidx.core.content.FileProvider` | `false` | — |
| `com.google.android.apps.safetyhub.platformsettings.EmergencyInfoSuggestionStateProvider` | `true` | `com.android.settings.action.SUGGESTION_STATE_PROVIDER` |
| `com.google.android.apps.safetyhub.platformsettings.search.EmergencySearchIndexablesProvider` | `true` | `android.content.action.SEARCH_INDEXABLES_PROVIDER` |
| `com.google.android.libraries.notifications.platform.media.GnpFileProvider` | `false` | — |

### Custom Permissions Declared

- `android.telephony.PROPERTY_SATELLITE_DATA_OPTIMIZED`
- `com.google.android.apps.safetyhub.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.google.android.apps.safetyhub.SafetyHub_Application`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `ro.vendor.api_level`

### ContentProvider URIs

- `content://com.android.emergency.gesture`
- `content://com.android.emergency.restore`
- `content://com.android.emergency.restore/emergencycontact`
- `content://com.android.emergency.restore/medicalinfo`
- `content://com.google.android.gms.common.appdoctor/fixes`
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
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DIAL_EMERGENCY`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.INSERT`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.MY_PACKAGE_REPLACED`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PACKAGE_REPLACED`
- `android.intent.action.PICK`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SEND`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`1`)

| Library | Size |
| :--- | :--- |
| `lib/arm64/libandroidx.graphics.path.so (external)` | `10.1 KB` |

### Bundled Assets (`15` total, top 40 shown)

- `assets/dexopt/baseline.prof` (`5.2 KB`)
- `assets/dexopt/baseline.profm` (`0.1 KB`)
- `assets/empty_asset_generated_by_bazel~` (`0.0 KB`)
- `assets/phenotype/com_google_android_apps_safetyhub_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_gms_auth_account_client_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_gms_clearcut_client_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_gms_droidguardclient_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_consentverifier_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_mdi_sync_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_notifications_platform_package_metadata.binarypb` (`1.0 KB`)
- `assets/phenotype/com_google_android_libraries_onegoogle_package_metadata.binarypb` (`0.2 KB`)
- `assets/phenotype/com_google_android_libraries_performance_primes_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_surveys_package_metadata.binarypb` (`0.0 KB`)
- `assets/phenotype/tiktok_device_package_metadata.binarypb` (`4.1 KB`)
- `assets/phenotype/tiktok_directboot_package_metadata.binarypb` (`4.1 KB`)

### `res/xml/` Configuration Files (`1`)

- `res/xml/splits0.xml` (`8624` B)

