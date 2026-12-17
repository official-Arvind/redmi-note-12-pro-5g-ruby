# Deep Reverse Engineering Analysis: `com.google.android.apps.subscriptions.red`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.apps.subscriptions.red` |
| **Label** | `Google One` |
| **APK Path** | `/data/app/~~9e-XL0iLjk8F5niHf33uMQ==/com.google.android.apps.subscriptions.red-Xer-Ktta0dSiZZs2jC73-g==/base.apk` |
| **APK Size** | `19.39 MB` (`20,329,793` bytes) |
| **SHA-256** | `d111b63d697007c36df3bab7d2c14dfc6bae6ebe110c0a557b16727e5f7d09ea` |
| **Version** | `1.338.1033710907` (code `685214`) |
| **SDK** | min `N/A` / target `37` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `4`
- **Total Classes**: `20,152` | **Methods**: `132,802` | **Fields**: `85,432` | **Strings**: `84,105`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `(default)` | `18759` |
| `com.google.android.libraries` | `327` |
| `j$.util.stream` | `109` |
| `com.google.android.apps` | `96` |
| `com.google.android.gms` | `89` |
| `j$.util` | `72` |
| `org.chromium.net` | `66` |
| `j$.nio.file` | `52` |
| `j$.nio.file.attribute` | `49` |
| `com.google.android.material` | `40` |
| `j$.time.chrono` | `36` |
| `j$.time` | `35` |
| `j$.util.concurrent` | `31` |
| `j$.time.format` | `25` |
| `j$.time.temporal` | `22` |
| `android.support.v7.widget` | `21` |
| `java.util.function` | `20` |
| `j$.desugar.sun.nio` | `19` |
| `androidx.preference` | `15` |
| `j$.util.function` | `14` |
| `com.google.apps.tiktok` | `12` |
| `android.support.rastermill` | `9` |
| `androidx.media` | `9` |
| `com.google.protos.youtube` | `8` |
| `java.nio.file` | `8` |
| `j$.nio.channels` | `8` |
| `j$.time.zone` | `8` |
| `android.view` | `6` |
| `com.facebook.litho` | `6` |
| `android.media` | `5` |
| `androidx.work` | `5` |
| `android.net.http` | `5` |
| `androidx.media3.ui` | `4` |
| `com.android.billingclient.api` | `4` |
| `com.facebook.litho.widget` | `4` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `50` | **Services**: `15` | **Receivers**: `20` | **Providers**: `1`
- **Uses Permissions**: `31` | **Custom Permissions**: `2` | **Shared Libraries**: `3`

### Activities (`50`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.apps.tiktok.account.ui.onegoogle.expresssignin.selector.ExpressSignInActivity` | `false` | — |
| `com.google.android.play.core.common.PlayCoreDialogWrapperActivity` | `false` | — |
| `com.google.android.apps.subscriptions.red.account.recoverable.RecoverableAccountActivity` | `false` | — |
| `com.google.android.apps.subscriptions.red.account.unicorn.UnicornActivity` | `false` | — |
| `com.google.android.apps.subscriptions.red.backup.BackupDetailsActivity` | `false` | — |
| `com.google.android.apps.subscriptions.red.backup.AppBreakdownInfoActivity` | `false` | — |
| `com.google.android.apps.subscriptions.red.congrats.CongratsPageActivity` | `false` | — |
| `com.google.android.apps.subscriptions.red.error.network.NetworkErrorActivity` | `false` | — |
| `com.google.android.apps.subscriptions.red.main.MainActivity` | `true` | — |
| `com.google.android.apps.subscriptions.red.LauncherActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER` |
| `com.google.android.apps.subscriptions.red.partnership.onboarding.flow.PartnerOnboardingActivity` | `false` | — |
| `com.google.android.apps.subscriptions.red.partnership.onboarding.flow.fopgated.LaunchRedeemFopgatedOfferPageActivity` | `false` | — |
| `com.google.android.apps.subscriptions.red.partnership.onboarding.flow.fopless.RedeemFoplessOfferActivity` | `false` | — |
| `com.google.android.apps.subscriptions.red.partnership.onboarding.flow.fopless.LaunchRedeemFoplessOfferPageActivity` | `false` | — |
| `com.google.android.apps.subscriptions.red.perks.history.PerkHistoryActivity` | `false` | — |
| `com.google.android.apps.subscriptions.red.perks.redeem.PerkRedeemActivity` | `false` | — |
| `com.google.android.apps.subscriptions.red.referral.ReferralToolActivity` | `false` | — |
| `com.google.android.apps.subscriptions.red.sdk.GoogleOneSdkActivity` | `false` | — |
| `com.google.android.apps.subscriptions.red.sdk.TransparentGoogleOneSdkActivity` | `false` | — |
| `com.google.android.apps.subscriptions.red.settings.backup.BackupSettingsActivity` | `false` | — |
| `com.google.android.apps.subscriptions.red.settings.directmessaging.DirectMessagingSettingsActivity` | `false` | — |
| `com.google.android.apps.subscriptions.red.settings.family.FamilyActivity` | `false` | — |
| `com.google.android.apps.subscriptions.red.settings.nonmember.SettingsNMActivity` | `false` | — |
| `com.google.android.apps.subscriptions.red.settings.notifications.NotificationsActivity` | `false` | — |
| `com.google.android.apps.subscriptions.red.settings.SettingsActivity` | `false` | — |
| `com.google.android.apps.subscriptions.red.settings.storage.nonmember.StorageChangeNMActivity` | `false` | — |
| `com.google.android.apps.subscriptions.red.settings.storage.playpass.details.PlayPassDetailsActivity` | `false` | — |
| `com.google.android.apps.subscriptions.red.settings.storage.StorageChangeActivity` | `false` | — |
| `com.google.android.apps.subscriptions.red.setup.backup.BackupActivity` | `false` | — |
| `com.google.android.apps.subscriptions.red.setup.partner.PartnerOnboardActivity` | `false` | — |
| `com.google.android.apps.subscriptions.red.setup.SetupWizardActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.apps.subscriptions.red.update.RecommendedUpdateActivity` | `false` | — |
| `com.google.android.apps.subscriptions.red.update.ImmediateUpdateActivity` | `false` | — |
| `com.google.android.apps.subscriptions.red.webview.WebViewActivity` | `false` | — |
| `com.google.android.apps.subscriptions.red.welcome.WelcomeActivity` | `false` | — |
| `com.google.android.gms.common.api.GoogleApiActivity` | `false` | — |
| `com.google.android.libraries.families.FamilyActivity` | `false` | — |
| `com.google.android.libraries.notifications.entrypoints.systemtray.SystemTrayActivity` | `false` | — |
| `com.google.android.libraries.onegoogle.accountmanagement.AddAccountActivity` | `false` | — |
| `com.android.billingclient.api.ProxyBillingActivity` | `false` | — |
| `com.android.billingclient.api.ProxyBillingActivityV2` | `false` | — |
| `com.google.android.libraries.social.licenses.LicenseMenuActivity` | `true` | — |
| `com.google.android.libraries.social.licenses.LicenseActivity` | `false` | — |
| `com.google.android.libraries.surveys.internal.view.SurveyActivity` | `false` | — |
| `com.google.apps.tiktok.account.ui.modalselector.SelectAccountActivity` | `false` | — |

*...and 5 additional activities omitted for brevity.*

### Services (`15`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementJobService` | `false` | — |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `com.google.android.libraries.directboot.DirectBootHelperService` | `false` | — |
| `com.google.android.libraries.notifications.entrypoints.scheduled.ScheduledTaskService` | `false` | — |
| `com.google.android.libraries.notifications.platform.entrypoints.firebase.FirebaseMessagingServiceImpl` | `false` | — |
| `com.google.apps.tiktok.concurrent.AndroidFuturesService` | `false` | — |
| `com.google.apps.tiktok.concurrent.InternalForegroundService` | `false` | — |
| `android.net.http.MetaDataHolder` | `false` | — |
| `com.google.firebase.messaging.FirebaseMessagingService` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `com.google.android.build.data.PropertiesServiceHolder` | `false` | — |

### Broadcast Receivers (`20`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.gms.measurement.AppMeasurementReceiver` | `false` | — |
| `com.google.android.libraries.appdoctor.AppDoctorReceiver` | `true` | — |
| `com.google.android.libraries.internal.growth.growthkit.internal.debug.TestingToolsBroadcastReceiver` | `true` | — |
| `com.google.android.libraries.notifications.entrypoints.blockstatechanged.BlockStateChangedReceiver` | `true` | `android.app.action.APP_BLOCK_STATE_CHANGED`, `android.app.action.NOTIFICATION_CHANNEL_BLOCK_STATE_CHANGED`, `android.app.action.NOTIFICATION_CHANNEL_GROUP_BLOCK_STATE_CHANGED` |
| `com.google.android.libraries.notifications.entrypoints.systemtray.SystemTrayBroadcastReceiver` | `false` | — |
| `com.google.android.libraries.notifications.platform.entrypoints.accountchanged.AccountChangedReceiver` | `true` | — |
| `com.google.android.libraries.notifications.platform.entrypoints.localechanged.LocaleChangedReceiver` | `true` | `android.intent.action.LOCALE_CHANGED` |
| `com.google.android.libraries.notifications.platform.entrypoints.push.PushReceiver` | `true` | `com.google.android.c2dm.intent.RECEIVE` |
| `com.google.android.libraries.notifications.platform.entrypoints.restart.RestartReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `com.google.android.libraries.notifications.platform.entrypoints.timezonechanged.TimezoneChangedReceiver` | `true` | `android.intent.action.TIMEZONE_CHANGED` |
| `com.google.android.libraries.notifications.platform.entrypoints.update.UpdateReceiver` | `true` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.libraries.performance.primes.transmitter.LifeboatReceiver` | `false` | — |
| `com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver` | `true` | `android.accounts.action.ACCOUNT_REMOVED` |
| `com.google.android.libraries.phenotype.client.stable.PhenotypeUpdateBackgroundBroadcastReceiver` | `true` | — |
| `com.google.apps.tiktok.account.data.device.DeviceAccountsChangedReceiver_Receiver` | `true` | — |
| `com.google.apps.tiktok.experiments.phenotype.ConfigurationUpdatedReceiver_Receiver` | `true` | — |
| `com.google.firebase.iid.FirebaseInstanceIdReceiver` | `true` | `com.google.android.c2dm.intent.RECEIVE` |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.libraries.notifications.platform.media.GnpFileProvider` | `false` | — |

### Custom Permissions Declared

- `com.google.android.apps.subscriptions.red.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.google.android.apps.subscriptions.red.Red_Application`

### Shared & Native Library Dependencies

- `android.ext.adservices`
- `androidx.window.extensions`
- `androidx.window.sidecar`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `ro.vendor.api_level`

### ContentProvider URIs

- `content://com.android.people`
- `content://com.google.android.gms.common.appdoctor/fixes`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.google.settings/partner`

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
- `android.intent.action.DIAL`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.MY_PACKAGE_REPLACED`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PACKAGE_REPLACED`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SEND`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`2`)

| Library | Size |
| :--- | :--- |
| `lib/arm64/libandroidx.graphics.path.so (external)` | `10.0 KB` |
| `lib/arm64/libframesequence.so (external)` | `277.9 KB` |

### Bundled Assets (`565` total, top 40 shown)

- `assets/AltFormats_255` (`0.1 KB`)
- `assets/AltFormats_27` (`0.0 KB`)
- `assets/AltFormats_30` (`0.0 KB`)
- `assets/AltFormats_31` (`0.2 KB`)
- `assets/AltFormats_34` (`0.1 KB`)
- `assets/AltFormats_350` (`0.0 KB`)
- `assets/AltFormats_351` (`0.1 KB`)
- `assets/AltFormats_352` (`0.0 KB`)
- `assets/AltFormats_358` (`0.2 KB`)
- `assets/AltFormats_359` (`0.1 KB`)
- `assets/AltFormats_36` (`0.1 KB`)
- `assets/AltFormats_372` (`0.1 KB`)
- `assets/AltFormats_373` (`0.1 KB`)
- `assets/AltFormats_380` (`0.3 KB`)
- `assets/AltFormats_381` (`0.2 KB`)
- `assets/AltFormats_385` (`0.2 KB`)
- `assets/AltFormats_39` (`0.1 KB`)
- `assets/AltFormats_43` (`0.8 KB`)
- `assets/AltFormats_44` (`0.3 KB`)
- `assets/AltFormats_49` (`11.6 KB`)
- `assets/AltFormats_505` (`0.0 KB`)
- `assets/AltFormats_506` (`0.0 KB`)
- `assets/AltFormats_52` (`0.2 KB`)
- `assets/AltFormats_54` (`0.4 KB`)
- `assets/AltFormats_55` (`0.1 KB`)
- `assets/AltFormats_58` (`0.0 KB`)
- `assets/AltFormats_595` (`0.2 KB`)
- `assets/AltFormats_61` (`0.1 KB`)
- `assets/AltFormats_62` (`0.3 KB`)
- `assets/AltFormats_64` (`0.1 KB`)
- `assets/AltFormats_66` (`0.0 KB`)
- `assets/AltFormats_675` (`0.0 KB`)
- `assets/AltFormats_676` (`0.0 KB`)
- `assets/AltFormats_679` (`0.0 KB`)
- `assets/AltFormats_7` (`0.6 KB`)
- `assets/AltFormats_81` (`0.2 KB`)
- `assets/AltFormats_84` (`0.1 KB`)
- `assets/AltFormats_855` (`0.1 KB`)
- `assets/AltFormats_856` (`0.1 KB`)
- `assets/AltFormats_90` (`0.1 KB`)

### `res/xml/` Configuration Files (`1`)

- `res/xml/splits0.xml` (`9840` B)

