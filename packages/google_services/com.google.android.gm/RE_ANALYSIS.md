# Deep Reverse Engineering Analysis: `com.google.android.gm`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.gm` |
| **Label** | `Gmail` |
| **APK Path** | `/data/app/~~eoAfaXmV4qu-eo_74dlogA==/com.google.android.gm-qGgfmiV8Yu7WlMTLbar1Ug==/base.apk` |
| **APK Size** | `84.64 MB` (`88,747,251` bytes) |
| **SHA-256** | `f5093ca159683d2805f0d7b489a976c6a2df2257caa5f387bdc2f8d911f20a3e` |
| **Version** | `2026.11.30.1039695588.Release` (code `66239184`) |
| **SDK** | min `N/A` / target `37` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `10`
- **Total Classes**: `76,083` | **Methods**: `575,009` | **Fields**: `443,457` | **Strings**: `406,786`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `(default)` | `71102` |
| `com.google.android.gms` | `1253` |
| `com.google.android.libraries` | `881` |
| `com.google.android.apps` | `586` |
| `j$.util.stream` | `305` |
| `org.webrtc` | `145` |
| `j$.util` | `111` |
| `com.google.android.material` | `104` |
| `org.chromium.support_lib_boundary` | `82` |
| `com.google.communication.g3rtc` | `70` |
| `org.chromium.net` | `66` |
| `androidx.camera.camera2.compat` | `59` |
| `j$.nio.file` | `53` |
| `j$.nio.file.attribute` | `49` |
| `com.google.android.setupdesign` | `43` |
| `java.util.function` | `39` |
| `android.support.v7.widget` | `38` |
| `j$.time.chrono` | `38` |
| `j$.time.format` | `37` |
| `j$.time` | `36` |
| `j$.util.concurrent` | `31` |
| `com.google.android.gm` | `30` |
| `com.google.research.xeno` | `27` |
| `com.android.email.activity` | `26` |
| `j$.util.function` | `26` |
| `com.google.apps.tiktok` | `25` |
| `com.google.communication.harmony` | `25` |
| `j$.time.temporal` | `24` |
| `androidx.preference` | `22` |
| `com.android.mail.browse` | `20` |
| `com.android.email.service` | `18` |
| `com.android.email.job` | `17` |
| `j$.desugar.sun.nio` | `16` |
| `androidx.work.multiprocess.parcelable` | `16` |
| `com.google.android.gsuite` | `16` |

### AIDL / Binder IPC Stubs

- `android.support.customtabs.ICustomTabsCallback$Stub`
- `android.support.customtabs.ICustomTabsCallback$Stub$Proxy`
- `android.support.customtabs.ICustomTabsService$Stub`
- `android.support.customtabs.ICustomTabsService$Stub$Proxy`
- `android.support.customtabs.IPostMessageService$Stub`
- `android.support.customtabs.IPostMessageService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `213` | **Services**: `98` | **Receivers**: `53` | **Providers**: `22`
- **Uses Permissions**: `110` | **Custom Permissions**: `12` | **Shared Libraries**: `16`

### Activities (`213`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.apps.gmail.libraries.composev2.intents.ComposeV2GatewayActivity` | `implicit` | — |
| `com.android.email.activity.setup.OAuthAuthenticationActivity` | `false` | — |
| `com.android.email.activity.setup.AccountCredentials` | `false` | — |
| `com.google.android.apps.gmail.libraries.setup.AccountSetupFinalGmail` | `true` | `android.intent.category.DEFAULT`, `android.intent.action.MAIN` |
| `com.google.android.gm.setup.AccountSetupFinalGmailSuggestions` | `true` | `android.intent.action.MAIN` |
| `com.google.android.apps.gmail.libraries.autoactivation.AccountSetupAutoActivation` | `false` | — |
| `com.google.android.apps.gmail.libraries.autoactivation.AccountManagementActivity` | `true` | — |
| `com.google.android.gm.autoactivation.AccountManagementActivity` | `true` | — |
| `com.google.android.apps.gmail.libraries.autoactivation.AddAccountDisallowedByAdminActivity` | `true` | — |
| `com.google.android.gm.autoactivation.AddAccountDisallowedByAdminActivity` | `true` | — |
| `com.android.email.activity.setup.AccountServerSettingsActivity` | `false` | — |
| `com.android.email.activity.setup.HeadlessAccountSettingsLoader` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.android.email.activity.setup.AccountSecurity` | `false` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.android.email.activity.setup.AccountSyncSettingsActivity` | `false` | — |
| `com.google.android.apps.gmail.libraries.composeuploader.SendOrUploadFailureActivity` | `false` | — |
| `com.android.email.activity.setup.RequestIgnoreBatteryOptimizationsBootstrapActivity` | `false` | — |
| `com.android.email.activity.setup.EmailFolderSettingsActivity` | `false` | — |
| `com.google.android.apps.gmail.libraries.retailmode.RetailModeActivity` | `false` | — |
| `com.google.android.apps.gmail.libraries.dataprotection.compose.MessageSecurityDetailsActivity` | `false` | — |
| `com.android.mail.dataprotection.compose.MessageSecurityDetailsActivity` | `false` | — |
| `com.android.email.activity.setup.InvalidCertInfoActivity` | `false` | — |
| `com.google.android.gm.AutoSendActivity` | `true` | `com.google.android.gm.action.AUTO_SEND`, `android.intent.category.DEFAULT`, `com.android.mail.intent.action.GIG_ACTION_REPLY_TO_ITEM_NOTIFICATION` |
| `com.google.android.apps.gmail.libraries.shortcuts.ShortcutNameActivity` | `false` | — |
| `com.android.mail.ui.ShortcutNameActivity` | `false` | — |
| `com.google.android.gm.ui.MailboxSelectionActivityGmail` | `true` | `android.appwidget.action.APPWIDGET_CONFIGURE` |
| `com.android.mail.ui.MailboxSelectionActivity` | `true` | `android.appwidget.action.APPWIDGET_CONFIGURE` |
| `com.google.android.apps.gmail.libraries.folders.ui.FolderSelectionActivityGmail` | `false` | — |
| `com.google.android.apps.gmail.libraries.settings.LabelSettingsActivity` | `false` | — |
| `com.google.android.gm.preference.LabelSettingsActivity` | `false` | — |
| `com.google.android.apps.gmail.libraries.settings.LabelSynchronizationActivity` | `false` | — |
| `com.google.android.gm.preference.LabelSynchronizationActivity` | `false` | — |
| `com.google.android.apps.gmail.libraries.settings.PublicPreferenceActivity` | `true` | `android.intent.category.DEFAULT`, `android.intent.action.MANAGE_NETWORK_USAGE`, `android.intent.action.MAIN` |
| `com.android.mail.ui.settings.PublicPreferenceActivity` | `true` | — |
| `com.google.android.apps.gmail.libraries.auth.ui.ReauthenticateActivity` | `false` | — |
| `com.google.android.gm.ReauthenticateActivity` | `false` | — |
| `com.google.android.apps.gmail.libraries.mailactivity.MailActivityGmail` | `true` | `android.intent.action.SEARCH`, `android.intent.category.DEFAULT`, `android.intent.action.VIEW` |
| `com.google.android.gm.ui.MailActivityGmail` | `true` | — |
| `com.google.android.gm.ConversationListActivityGmail` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.google.android.gm.InterceptedAppLinkAlias` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.google.android.gm.ConversationListActivityGoogleMail` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.google.android.gm.GmailActivity` | `true` | `android.intent.action.MAIN` |
| `com.google.android.gm.PublicGmailActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.gmail.libraries.photos.GmailPhotoViewActivity` | `false` | — |
| `com.google.android.gm.EmlViewerActivityGmail` | `false` | — |
| `com.android.email.vacation.ExchangeVacationResponderActivity` | `false` | — |

*...and 168 additional activities omitted for brevity.*

### Services (`98`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.gm.job.GoogleMailWidgetAndShortcutSwitchJob$GoogleMailWidgetAndShortcutSwitchJobService` | `false` | — |
| `com.google.android.gm.provider.MailSyncAdapterService` | `true` | — |
| `com.google.android.apps.gmail.libraries.backupandrestore.accounttransfer.EmailAccountTransferService` | `false` | — |
| `com.google.android.gm.GmailIntentService` | `false` | — |
| `com.google.android.apps.gmail.libraries.intent.GmailIntentService` | `false` | `com.android.mail.action.RESEND_NOTIFICATIONS`, `com.android.mail.action.MARK_READ_RESEND_NOTIFICATIONS`, `com.android.mail.action.SEND_SET_NEW_EMAIL_INDICATOR` |
| `com.google.android.gm.job.ProviderCreatedJob$ProviderCreatedJobService` | `false` | — |
| `com.google.android.gm.job.LocaleChangedJobService` | `false` | — |
| `com.google.android.gm.job.LoginAccountsChangedJob$LoginAccountsChangedJobService` | `false` | — |
| `com.google.android.gm.job.AccountRemovedJob$AccountRemovedJobService` | `false` | — |
| `com.google.android.gm.job.GmailInitialSetupJob$GmailInitialSetupJobService` | `false` | — |
| `com.google.android.gm.job.BackupDataChangedJob$BackupDataChangedJobService` | `false` | — |
| `com.google.android.gm.job.ResendNotificationsJob$ResendNotificationsJobService` | `false` | — |
| `com.google.android.gm.job.SendSetNewEmailIndicatorJob$SendSetNewEmailIndicatorJobService` | `false` | — |
| `com.android.email.service.EmailBroadcastProcessorService` | `false` | — |
| `com.android.email.job.LocaleChangedJobService` | `false` | — |
| `com.android.email.job.UpdateAuthNotificationJob$UpdateAuthNotificationJobService` | `false` | — |
| `com.android.email.job.DevicePolicyJob$DevicePolicyJobService` | `false` | — |
| `com.android.email.job.MigrateDaJob$MigrateDaJobService` | `false` | — |
| `com.android.email.job.UpgradeJob$UpgradeJobService` | `false` | — |
| `com.android.email.job.BootCompletedJob$BootCompletedJobService` | `false` | — |
| `com.google.android.gm.job.RegisterNotificationSoundsJob$RegisterNotificationSoundsJobService` | `false` | — |
| `com.android.email.job.LoginAccountsChangedJob$LoginAccountsChangedJobService` | `false` | — |
| `com.android.email.job.UpdateNotificationJob$UpdateNotificationJobService` | `false` | — |
| `com.android.email.service.AttachmentService` | `false` | — |
| `com.android.email.service.Pop3AuthenticatorService` | `true` | — |
| `com.google.android.gm.provider.GmailPop3SyncAdapterService` | `true` | — |
| `com.google.android.gm.provider.GmailImapSyncAdapterService` | `true` | — |
| `com.android.email.service.PolicyService` | `true` | — |
| `com.android.email.service.AccountService` | `true` | — |
| `com.android.email.service.ImapService` | `true` | — |
| `com.android.email.service.Pop3Service` | `true` | — |
| `com.android.email.service.EasAuthenticatorService` | `true` | — |
| `com.android.email.service.LegacyImapAuthenticatorService` | `false` | — |
| `com.android.mail.widget.BaseGmailWidgetProviderService` | `false` | — |
| `com.google.android.apps.gmail.libraries.appwidget.BaseGmailWidgetProviderService` | `false` | — |
| `com.android.mail.widget.NotifyDatasetChangedJob$NotifyDatasetChangedJobService` | `false` | — |
| `com.google.android.apps.gmail.libraries.appwidget.NotifyDatasetChangedJob$NotifyDatasetChangedJobService` | `false` | — |
| `com.android.mail.widget.UpdateWidgetJob$UpdateWidgetJobService` | `false` | — |
| `com.google.android.apps.gmail.libraries.appwidget.UpdateWidgetJob$UpdateWidgetJobService` | `false` | — |
| `com.android.mail.widget.AppWidgetUpdateJob$AppWidgetUpdateJobService` | `false` | — |
| `com.google.android.apps.gmail.libraries.appwidget.AppWidgetUpdateJob$AppWidgetUpdateJobService` | `false` | — |
| `com.android.mail.widget.GmailWidgetService` | `false` | — |
| `com.google.android.apps.gmail.libraries.appwidget.GmailWidgetService` | `false` | — |
| `com.google.android.gm.GmailNotificationActionIntentService` | `false` | — |
| `com.google.android.apps.gmail.libraries.notifications.GmailNotificationActionIntentService` | `false` | `com.android.mail.action.notification.ARCHIVE`, `com.android.mail.action.notification.DELETE`, `com.android.mail.action.notification.UNDO` |

*...and 53 additional services omitted for brevity.*

### Broadcast Receivers (`53`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.gm.GoogleMailDeviceStartupReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `com.google.android.gm.GoogleMailPackageReplaceReceiver` | `true` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.android.email.timezone.TimeZoneDataBaseUpgradeReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `com.google.android.gm.AccountsChangedReceiver` | `true` | `android.accounts.action.ACCOUNT_REMOVED` |
| `com.google.android.gm.MailIntentReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.DEVICE_STORAGE_LOW`, `android.intent.action.DEVICE_STORAGE_OK` |
| `com.android.email.service.AttachmentService$AttachmentWatchdog` | `false` | — |
| `com.android.email.service.EmailUpgradeBroadcastReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.android.email.service.MigrateDaBroadcastReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.android.email.service.AuthNotificationReceiver` | `true` | — |
| `com.android.email.service.UpdateNotificationBroadcastReceiver` | `false` | `com.android.mail.action.update_notification` |
| `com.android.email.service.EmailBroadcastReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.DEVICE_STORAGE_LOW`, `android.intent.action.DEVICE_STORAGE_OK` |
| `com.android.email.SecurityPolicy$PolicyAdmin` | `true` | `android.app.action.DEVICE_ADMIN_ENABLED` |
| `com.google.android.gm.widget.GmailWidgetProvider` | `false` | `android.intent.action.LOCALE_CHANGED`, `android.appwidget.action.APPWIDGET_UPDATE`, `android.appwidget.action.APPWIDGET_RESTORED` |
| `com.google.android.apps.gmail.libraries.appwidget.glance.GlanceGmailWidgetDelegate` | `false` | — |
| `com.android.mail.widget.ActionGmailWidgetReceiver` | `false` | — |
| `com.google.android.apps.gmail.libraries.appwidget.ActionGmailWidgetReceiver` | `false` | — |
| `com.google.android.gm.widget.GoogleMailWidgetProvider` | `false` | `android.appwidget.action.APPWIDGET_UPDATE`, `android.appwidget.action.APPWIDGET_RESTORED` |
| `com.google.android.apps.gmail.libraries.contentprovider.publiccontentprovider.PublicContentProviderUserAllowedReceiver` | `false` | — |
| `com.google.android.apps.gmail.libraries.contentprovider.publiccontentprovider.PublicContentProviderDismissedReceiver` | `false` | — |
| `com.android.exchange.ExchangeBroadcastReceiver` | `true` | — |
| `com.google.android.apps.gmail.libraries.exchange.ExchangeUpgradeReceiver` | `false` | `android.intent.action.MY_PACKAGE_REPLACED`, `android.intent.action.BOOT_COMPLETED`, `android.intent.action.PACKAGE_REPLACED` |
| `com.google.android.apps.gmail.libraries.backupandrestore.accounttransfer.EmailAccountTransferReceiver` | `true` | — |
| `com.google.android.apps.gmail.featurelibraries.hybridtwa.impl.ComponentConfigurationBroadcastReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.libraries.appdoctor.AppDoctorReceiver` | `true` | — |
| `com.google.android.libraries.communications.conference.ui.callui.pip.PipRemoteControlReceiver_Receiver` | `false` | — |
| `com.google.android.libraries.communications.conference.ui.notification.incallalerts.companion.RoomPairingNotificationReceiver_Receiver` | `false` | — |
| `com.google.android.libraries.communications.conference.ui.notification.incallalerts.DismissNotificationReceiver_Receiver` | `false` | — |
| `com.google.android.libraries.communications.conference.ui.notification.incallalerts.lonelymeeting.LonelyMeetingNotificationReceiver_Receiver` | `false` | — |
| `com.google.android.libraries.communications.conference.ui.notification.ongoingconference.LeaveConferenceReceiver_Receiver` | `false` | — |
| `com.google.android.libraries.communications.conference.ui.notification.ongoingconference.StopScreenSharingReceiver_Receiver` | `false` | — |
| `com.google.android.libraries.communications.conference.ui.notification.ringing.RingingNotificationReceiver_Receiver` | `false` | — |
| `com.google.android.libraries.hub.account.accountmanager.impl.AccountChangedReceiver` | `true` | — |
| `com.google.android.libraries.internal.growth.growthkit.internal.debug.TestingToolsBroadcastReceiver` | `true` | — |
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

*...and 8 additional broadcast receivers omitted for brevity.*

### Content Providers (`22`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `` | `false` | — |
| `androidx.test.services.storage.outputfiles.ExportedContentProvider` | `false` | — |
| `com.android.email.provider.EmailProvider` | `true` | — |
| `com.android.mail.browse.common.item.ConversationProvider` | `false` | — |
| `com.google.android.gm.provider.MailProvider` | `true` | — |
| `com.google.android.gm.provider.PublicContentProvider` | `true` | — |
| `com.google.android.gm.provider.CombinedAccountsProvider` | `false` | — |
| `com.google.android.apps.gmail.libraries.hub.contentprovider.HubFeatureStatusContentProvider` | `true` | — |
| `com.google.android.gm.provider.StubProvider` | `false` | — |
| `androidx.core.content.FileProvider` | `false` | — |
| `com.android.mail.providers.GmailAccountCacheProvider` | `false` | — |
| `com.android.mail.providers.EmlAttachmentProvider` | `false` | — |
| `com.android.email.provider.AttachmentProvider` | `true` | — |
| `com.android.exchange.provider.ExchangeDirectoryProvider` | `true` | — |
| `com.google.android.gm.sapi.SapiUiProvider` | `false` | — |
| `com.google.android.apps.gmail.libraries.compose.service.ComposeImageFileProvider` | `false` | — |
| `com.google.android.libraries.appselements.generativeai.render.image.GenerativeAiFileProvider` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.google.android.libraries.hub.media.viewer.data.storage.filesystem.fileprovider.FileProvider` | `false` | — |
| `com.google.android.libraries.inputmethod.tracing.ColdStartupTraceContentProvider` | `false` | — |
| `com.google.android.libraries.notifications.platform.media.GnpFileProvider` | `false` | — |
| `androidx.lifecycle.ProcessLifecycleOwnerInitializer` | `false` | — |

### Custom Permissions Declared

- `com.google.android.gm.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.google.android.gm.email.permission.ACCESS_PROVIDER`
- `com.google.android.gm.email.permission.GET_WIDGET_UPDATE`
- `com.google.android.gm.email.permission.READ_ATTACHMENT`
- `com.google.android.gm.email.permission.UPDATE_AUTH_NOTIFICATION`
- `com.google.android.gm.permission.AUTO_SEND`
- `com.google.android.gm.permission.BROADCAST_INTERNAL`
- `com.google.android.gm.permission.READ_CONTENT_PROVIDER`
- `com.google.android.gm.permission.READ_GMAIL`
- `com.google.android.gm.permission.READ_HUB_FEATURE_STATUS`
- `com.google.android.gm.permission.WRITE_GMAIL`

### Shared & Native Library Dependencies

- `android.app.default_searchable`
- `android.content.APP_RESTRICTIONS`
- `android.ext.adservices`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `com.google.android.backup.api_key`
- `com.google.android.gms.version`
- `libOpenCL-car.so`
- `libOpenCL-pixel.so`
- `libOpenCL.so`
- `libcdsprpc.so`
- `libedgetpu_client.google.so`
- `libedgetpu_litert.so`
- `libedgetpu_util.so`
- `libgxp.so`
- `org.apache.http.legacy`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `ro.vendor.api_level`
- `ro.vendor.build.fingerprint`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/devices/system/cpu/`
- `/sys/devices/system/cpu/cpu`
- `/sys/devices/system/cpu/present`

### ContentProvider URIs

- `content://com.android.email.partnerprovider/v1/account_setup_entry`
- `content://com.android.email.partnerprovider/v1/global_signature`
- `content://com.android.email.partnerprovider/v1/providers`
- `content://com.android.people`
- `content://com.google.android.apps.dynamite.notifications.NotificationSettingsContentProvider`
- `content://com.google.android.gm.hub.features/chat_feature_status`
- `content://com.google.android.gms.common.appdoctor/fixes`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://gmail-ofls/`
- `content://gmail/proxy`
- `content://ui.email.android.com`
- `content://ui.email2.android.com`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.APPLICATION_RESTRICTIONS_CHANGED`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CALL`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.CONFIGURATION_CHANGED`
- `android.intent.action.CREATE_SHORTCUT`
- `android.intent.action.DELETE`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DIAL`
- `android.intent.action.EDIT`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.INSERT`
- `android.intent.action.INSERT_OR_EDIT`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.LOOK_UP_TEXT`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_SCANNER_SCAN_FILE`
- `android.intent.action.MY_PACKAGE_REPLACED`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PACKAGE_REPLACED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`603` total, top 40 shown)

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

- `res/xml/splits0.xml` (`9588` B)

