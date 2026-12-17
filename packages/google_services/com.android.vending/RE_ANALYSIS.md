# Deep Reverse Engineering Analysis: `com.android.vending`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.vending` |
| **Label** | `Google Play Store` |
| **APK Path** | `/data/app/~~UaPRXCzCLu0d5Myy15OBqQ==/com.android.vending-jUeOdPYpWlzlszwp5DCaZA==/base.apk` |
| **APK Size** | `63.17 MB` (`66,242,371` bytes) |
| **SHA-256** | `f256f2ed07869b1b3548cec35584e51c1a536016bb5509eb3b2a19ec55fa75d3` |
| **Version** | `54.9.12-34 [0] [PR] 1037628243` (code `85491240`) |
| **SDK** | min `N/A` / target `37` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `8`
- **Total Classes**: `67,751` | **Methods**: `406,005` | **Fields**: `360,143` | **Strings**: `275,376`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `(default)` | `63056` |
| `com.google.android.finsky` | `1679` |
| `com.google.android.gms` | `678` |
| `com.google.android.libraries` | `275` |
| `j$.util.stream` | `207` |
| `org.webrtc` | `152` |
| `androidx.car.app.model` | `133` |
| `com.google.android.play` | `115` |
| `com.google.android.engage` | `109` |
| `j$.util` | `92` |
| `org.chromium.support_lib_boundary` | `82` |
| `com.google.android.wallet` | `62` |
| `j$.nio.file` | `52` |
| `j$.nio.file.attribute` | `49` |
| `com.google.android.material` | `42` |
| `androidx.car.app` | `41` |
| `com.google.android.setupdesign` | `41` |
| `j$.time.chrono` | `38` |
| `j$.time.format` | `37` |
| `j$.time` | `36` |
| `androidx.car.app.navigation` | `31` |
| `android.support.v7.widget` | `30` |
| `j$.util.concurrent` | `30` |
| `java.util.function` | `26` |
| `j$.time.temporal` | `24` |
| `j$.util.function` | `23` |
| `j$.desugar.sun.nio` | `20` |
| `androidx.car.app.hardware` | `15` |
| `androidx.preference` | `15` |
| `androidx.car.app.media` | `14` |
| `androidx.fragment.app.strictmode` | `12` |
| `androidx.appsearch.usagereporting` | `10` |
| `androidx.media3.datasource` | `10` |
| `androidx.car.app.serialization` | `9` |
| `androidx.media` | `9` |

### AIDL / Binder IPC Stubs

- `android.content.pm.IPackageDataObserver$Stub`
- `android.content.pm.IPackageDeleteObserver$Stub`
- `androidx.car.app.IAppHost$Stub`
- `androidx.car.app.IAppHost$Stub$Proxy`
- `androidx.car.app.IAppManager$Stub`
- `androidx.car.app.IAppManager$Stub$Proxy`
- `androidx.car.app.ICarApp$Stub`
- `androidx.car.app.ICarApp$Stub$Proxy`
- `androidx.car.app.ICarHost$Stub`
- `androidx.car.app.ICarHost$Stub$Proxy`
- `androidx.car.app.IOnDoneCallback$Stub`
- `androidx.car.app.IOnDoneCallback$Stub$Proxy`
- `androidx.car.app.IOnRequestPermissionsListener$Stub`
- `androidx.car.app.IOnRequestPermissionsListener$Stub$Proxy`
- `androidx.car.app.IStartCarApp$Stub`
- `androidx.car.app.IStartCarApp$Stub$Proxy`
- `androidx.car.app.ISurfaceCallback$Stub`
- `androidx.car.app.ISurfaceCallback$Stub$Proxy`
- `androidx.car.app.constraints.IConstraintHost$Stub`
- `androidx.car.app.constraints.IConstraintHost$Stub$Proxy`
- `androidx.car.app.media.ICarAudioCallback$Stub`
- `androidx.car.app.media.ICarAudioCallback$Stub$Proxy`
- `androidx.car.app.media.IMediaPlaybackHost$Stub`
- `androidx.car.app.media.IMediaPlaybackHost$Stub$Proxy`
- `androidx.car.app.messaging.model.IConversationCallback$Stub`
- `androidx.car.app.messaging.model.IConversationCallback$Stub$Proxy`
- `androidx.car.app.model.IAlertCallback$Stub`
- `androidx.car.app.model.IAlertCallback$Stub$Proxy`
- `androidx.car.app.model.IInputCallback$Stub`
- `androidx.car.app.model.IInputCallback$Stub$Proxy`
- `androidx.car.app.model.IOnCheckedChangeListener$Stub`
- `androidx.car.app.model.IOnCheckedChangeListener$Stub$Proxy`
- `androidx.car.app.model.IOnClickListener$Stub`
- `androidx.car.app.model.IOnClickListener$Stub$Proxy`
- `androidx.car.app.model.IOnContentRefreshListener$Stub`
- `androidx.car.app.model.IOnContentRefreshListener$Stub$Proxy`
- `androidx.car.app.model.IOnItemVisibilityChangedListener$Stub`
- `androidx.car.app.model.IOnItemVisibilityChangedListener$Stub$Proxy`
- `androidx.car.app.model.IOnSelectedListener$Stub`
- `androidx.car.app.model.IOnSelectedListener$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `114` | **Services**: `112` | **Receivers**: `63` | **Providers**: `9`
- **Uses Permissions**: `156` | **Custom Permissions**: `26` | **Shared Libraries**: `12`

### Activities (`114`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.finsky.sessiondetailsactivity.SessionDetailsActivity` | `true` | `android.content.pm.action.SESSION_DETAILS`, `android.intent.category.DEFAULT` |
| `com.google.android.finsky.inlinevideo.fullscreenactivity.FullscreenYoutubeActivity` | `false` | — |
| `com.google.android.finsky.installservice.BlockingUpdateFlowActivity` | `implicit` | — |
| `com.google.android.finsky.installservice.UpdateSplashScreenActivity` | `implicit` | — |
| `com.google.android.finsky.systemcomponentupdateui.common.SystemComponentUpdateActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.finsky.inlineappinstaller.InlineConsumptionAppInstallerActivity` | `false` | — |
| `com.google.android.finsky.ratereview.PublicReviewsActivity` | `implicit` | — |
| `com.google.android.finsky.appspermissions.AppsPermissionsActivity` | `false` | — |
| `com.google.android.finsky.billing.payments.InstrumentManagerActivity` | `implicit` | — |
| `com.google.android.finsky.billing.myaccount.CancelSubscriptionActivity` | `implicit` | — |
| `com.google.android.finsky.billing.myaccount.SubscriptionCancelSurveyActivity` | `implicit` | — |
| `com.google.android.finsky.billing.subscription.SubscriptionAskToPauseActivity` | `false` | — |
| `com.google.android.finsky.contentfilterui.GaiaPasswordVerificationDialog` | `implicit` | — |
| `com.google.android.finsky.billing.legacyauth.PurchaseAuthActivity` | `implicit` | — |
| `com.google.android.finsky.contentfilterui.PinEntryDialog` | `implicit` | — |
| `com.google.android.finsky.tos.TosActivity` | `implicit` | — |
| `com.google.android.finsky.marketingoptin.MarketingOptInActivity` | `implicit` | — |
| `com.google.android.finsky.settings.GaiaAuthActivity` | `implicit` | — |
| `com.google.android.finsky.activities.DebugActivity` | `implicit` | — |
| `com.google.android.finsky.appdiscoveryservice.AppDiscoveryLaunchActivity` | `true` | — |
| `com.google.android.finsky.screenshotsactivity.ScreenshotsActivityV2` | `implicit` | — |
| `com.google.android.finsky.multiinstall.MultiInstallActivity` | `false` | — |
| `com.google.android.finsky.setup.dse.impl.ChoiceScreenTrampolineActivity` | `true` | `android.search.action.CHOICE_SCREEN`, `android.intent.category.DEFAULT` |
| `com.google.android.finsky.playcoreacquisition.PlayCoreAcquisitionActivity` | `false` | — |
| `com.google.android.finsky.splitinstallservice.SplitInstallConfirmationDialogActivity` | `implicit` | — |
| `com.google.android.finsky.installservice.NonBlockingUpdateFlowDialogActivity` | `implicit` | — |
| `com.google.android.finsky.assetmoduleservice.AssetModuleConfirmationDialogActivity` | `false` | — |
| `com.google.android.finsky.protect.impl.PlayProtectHomeDeepLinkActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.google.android.finsky.unauthenticated.activity.UnauthenticatedMainActivity` | `implicit` | — |
| `com.google.android.finsky.accessrestricted.AccessRestrictedActivity` | `false` | — |
| `com.google.android.finsky.applaunch.LaunchAppDeepLinkActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.google.android.finsky.autoarchivingoptinactivity.AutoArchivingOptInActivity` | `false` | — |
| `com.google.android.finsky.billing.acquire.SheetUiBuilderHostActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.finsky.billing.acquire.LockToPortraitUiBuilderHostActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.finsky.billing.ageverification.AgeVerificationActivity` | `false` | — |
| `com.google.android.finsky.billing.authactivity.AuthenticatedWebViewActivity` | `false` | — |
| `com.google.android.finsky.billing.billingaccount.redirect.BillingAccountRedirectActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.BROWSABLE`, `android.intent.category.DEFAULT` |
| `com.google.android.finsky.billing.biometricsconsentactivity.BiometricsConsentActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.finsky.billing.lightpurchase.LightPurchaseFlowActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.finsky.contentfilterui.ContentFiltersActivity3` | `true` | `com.google.android.finsky.intent.action.PARENTAL_CONTROLS`, `android.intent.category.DEFAULT`, `android.app.supervision.action.VIEW_APP_FILTER_SETTINGS` |
| `com.google.android.finsky.deku.controller.notification.impl.DekuOpenDashboardTrampolineActivity` | `false` | — |
| `com.google.android.finsky.deku.gamerprofilecreation.GamerProfileCreatorActivity` | `false` | — |
| `com.google.android.finsky.dekupermissions.PermissionRequestActivity` | `false` | — |
| `com.google.android.finsky.deliveryprompt.DeliveryPromptActivity` | `false` | — |
| `com.google.android.finsky.family.management.FamilyMemberSettingsActivity` | `true` | `android.intent.category.DEFAULT` |

*...and 69 additional activities omitted for brevity.*

### Services (`112`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService` | `false` | — |
| `com.google.android.finsky.installservice.AppRecoveryUpdateService` | `true` | — |
| `com.google.android.finsky.services.LicensingService` | `true` | — |
| `com.google.android.finsky.licensingservice.background.BackgroundLicensingService` | `true` | — |
| `com.google.android.finsky.setup.RestoreServiceV2` | `implicit` | — |
| `com.google.android.finsky.setup.VpaService` | `implicit` | — |
| `com.google.android.finsky.wearsupport.WearSupportService` | `false` | — |
| `com.google.android.finsky.wearsupport.WearChangeListenerService` | `true` | — |
| `com.google.android.finsky.billing.legacyservice.BillingAccountService` | `false` | — |
| `com.google.android.finsky.setup.dse.impl.DseService` | `true` | — |
| `com.google.android.finsky.setup.PlaySetupServiceV2` | `true` | — |
| `com.google.android.finsky.setup.p2p.PlayP2pRestoreService` | `true` | — |
| `com.google.android.finsky.assetmoduleservice.AssetModuleService` | `true` | — |
| `com.google.android.finsky.splitinstallservice.SplitInstallService` | `true` | — |
| `com.google.android.finsky.services.MarketCatalogService` | `true` | — |
| `com.google.android.finsky.services.ReviewsService` | `true` | — |
| `com.google.android.finsky.contentfilterui.ContentFiltersService` | `true` | — |
| `com.google.android.finsky.services.DetailsService` | `true` | — |
| `com.google.android.finsky.appdiscoveryservice.AppDiscoveryService` | `true` | — |
| `com.google.android.finsky.recoverymode.safeselfupdate.SafeSelfUpdateService` | `false` | — |
| `com.google.android.finsky.emergencyselfupdate.EmergencySelfUpdateService` | `false` | — |
| `com.google.android.finsky.foregroundcoordinator.impl.ForegroundCoordinatorService` | `false` | — |
| `com.google.android.finsky.multiusercoordinator.MultiUserCoordinatorService` | `false` | — |
| `com.google.android.finsky.crossprofileinstallerservice.CrossProfileInstallerService` | `false` | — |
| `com.google.android.finsky.services.PlayGearheadService` | `true` | — |
| `com.google.android.finsky.services.PackageUpdateService` | `true` | — |
| `com.google.android.finsky.services.AdIdListener` | `true` | — |
| `com.google.android.finsky.zapp.PlayModuleService` | `true` | — |
| `com.google.android.finsky.installapi.PlayInstallService` | `true` | — |
| `com.google.android.finsky.installservice.InstallService` | `true` | — |
| `com.google.android.finsky.installservice.DevTriggeredUpdateService` | `true` | — |
| `com.google.android.finsky.externalreferrer.GetInstallReferrerService` | `true` | — |
| `com.google.android.finsky.enterprisedevicereport.AppStatesService` | `true` | `androidx.enterprise.feedback.action.APP_STATES` |
| `com.google.android.finsky.downloadservice.DownloadService` | `false` | — |
| `com.google.android.finsky.permissionrevocation.UnusedAppRestrictionsBackportService` | `true` | `android.support.unusedapprestrictions.action.CustomUnusedAppRestrictionsBackportService` |
| `com.google.android.finsky.shellservice.ProdShellService` | `true` | — |
| `com.google.android.finsky.prewarmservice.PrewarmService` | `true` | — |
| `android.net.http.MetaDataHolder` | `false` | — |
| `com.google.android.finsky.ageverification.service.AgeSignalsService` | `true` | — |
| `com.google.android.finsky.appcontentservice.engage.AppEngageService` | `true` | — |
| `com.google.android.finsky.appcontentservice.engage.AppEngageServiceV2` | `true` | — |
| `com.google.android.finsky.apperrors.PlayAppErrorsService` | `true` | — |
| `com.google.android.finsky.autoopen.notification.AutoOpenSchedulerService` | `false` | — |
| `com.google.android.finsky.billing.iab.InAppBillingService` | `true` | — |
| `com.google.android.finsky.billing.service.BillingService` | `true` | — |

*...and 67 additional services omitted for brevity.*

### Broadcast Receivers (`63`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.finsky.tos.TosAckedReceiver` | `true` | — |
| `com.google.android.finsky.userlanguages.LocaleChangedReceiver` | `false` | `android.intent.action.LOCALE_CHANGED` |
| `com.google.android.finsky.userlanguages.ApplicationLocaleChangedReceiver` | `false` | `android.intent.action.APPLICATION_LOCALE_CHANGED` |
| `com.google.android.finsky.packagemonitor.impl.PackageMonitorReceiverImpl$RegisteredReceiver` | `true` | `android.intent.action.PACKAGE_ADDED`, `android.intent.action.PACKAGE_REMOVED`, `android.intent.action.PACKAGE_FULLY_REMOVED` |
| `com.google.android.finsky.packagemonitor.backgroundimpl.BackgroundPackageMonitorReceiverImpl$RegisteredReceiver` | `true` | `android.intent.action.PACKAGE_ADDED`, `android.intent.action.PACKAGE_REMOVED`, `android.intent.action.PACKAGE_FULLY_REMOVED` |
| `com.google.android.finsky.boothandler.BootCompletedReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `com.google.android.finsky.rollbackmanager.RollbackReceiver` | `false` | — |
| `com.google.android.finsky.setup.RestoreFinishAckedReceiver` | `false` | — |
| `com.google.android.finsky.setup.notifiers.PaiNotificationInteractionReceiver` | `false` | — |
| `com.google.android.finsky.dsehelper.SearchWidgetDseChangeBroadcastReceiver` | `true` | `com.google.android.finsky.intent.action.UPDATE_DSE_APP_AGA` |
| `com.google.android.finsky.setup.LauncherConfigurationReceiver` | `true` | `com.android.launcher3.action.FIRST_SCREEN_ACTIVE_INSTALLS` |
| `com.google.android.finsky.accounts.impl.AccountsChangedReceiver` | `true` | — |
| `com.google.android.finsky.simhandler.SimStateReceiver` | `true` | `android.intent.action.SIM_STATE_CHANGED` |
| `com.google.android.finsky.recoverymode.download.impl.RecoveryModeDownloadBroadcastReceiver` | `true` | `android.intent.action.DOWNLOAD_COMPLETED` |
| `com.google.android.finsky.devicemanagement.receiver.DeviceManagementReceiver` | `false` | `android.app.action.DEVICE_OWNER_CHANGED`, `android.app.action.PROFILE_OWNER_CHANGED` |
| `com.google.android.finsky.downloadservice.DownloadNotificationActionReceiver` | `false` | `com.google.android.finsky.downloadservice.intent.action.NOTIFICATION_CANCEL`, `com.google.android.finsky.downloadservice.intent.action.NOTIFICATION_DISMISSED`, `com.google.android.finsky.downloadservice.intent.action.NOTIFICATION_USE_DATA` |
| `com.google.android.finsky.downloadservice.DownloadRetryActionReceiver` | `false` | `com.google.android.finsky.downloadservice.intent.action.DOWNLOAD_RETRY_DUE_ACTION` |
| `com.google.android.finsky.downloadserviceclient.DownloadServiceReceiver` | `false` | `com.google.android.finsky.downloadservice.intent.action.WAKING_STATE_UPDATE_BROADCAST_ACTION`, `com.google.android.finsky.downloadservice.intent.action.NOTIFICATION_CLICKED_ACTION` |
| `com.google.android.finsky.downloadserviceclient.DownloadServiceBackgroundReceiver` | `false` | `com.google.android.finsky.downloadservice.intent.action.WAKING_STATE_UPDATE_BROADCAST_BACKGROUND_ACTION`, `com.google.android.finsky.downloadservice.intent.action.NOTIFICATION_CLICKED_BACKGROUND_ACTION` |
| `com.google.android.finsky.shellservice.RootOnlyProdCommandReceiver` | `false` | — |
| `com.google.android.finsky.packageinstaller.main.AtomicInstallBroadcastReceiverMain` | `true` | `android.content.pm.action.SESSION_UPDATED` |
| `com.google.android.finsky.packageinstaller.background.AtomicInstallBroadcastReceiverBackground` | `true` | `android.content.pm.action.SESSION_UPDATED` |
| `com.google.android.finsky.appcontentservice.engage.broadcastreceiver.EngagePackageActionReceiver` | `false` | `android.intent.action.PACKAGE_CHANGED`, `android.intent.action.PACKAGE_FULLY_REMOVED`, `android.intent.action.PACKAGE_DATA_CLEARED` |
| `com.google.android.finsky.appdoctor.PhoneskyAppDoctorReceiver` | `true` | — |
| `com.google.android.finsky.appswidgetmanager.impl.AppWidgetPinnedReceiver` | `false` | — |
| `com.google.android.finsky.billing.common.ShareSheetResultReceiver` | `false` | — |
| `com.google.android.finsky.devicemanagement.backgroundreceiver.DeviceManagementReceiver` | `true` | `android.app.action.DEVICE_OWNER_CHANGED`, `android.app.action.PROFILE_OWNER_CHANGED` |
| `com.google.android.finsky.devicemanagement.quicklaunchreceiver.DeviceManagementReceiver` | `true` | `android.app.action.DEVICE_OWNER_CHANGED`, `android.app.action.PROFILE_OWNER_CHANGED` |
| `com.google.android.finsky.gamestreaks.notification.GameStreaksAlarmReceiver` | `false` | — |
| `com.google.android.finsky.gameusage.data.receiver.GameLifecycleChangeBroadcastReceiver` | `true` | — |
| `com.google.android.finsky.gearhead.receiver.CarKeyConnectionReceiver` | `true` | `com.google.android.gms.dck.action.DIGITAL_KEY_IN_USE` |
| `com.google.android.finsky.hibernation.receiver.UnarchivePackageReceiver` | `false` | `android.intent.action.UNARCHIVE_PACKAGE` |
| `com.google.android.finsky.installqueue.servicev2.broadcastreceiver.InstallQueueReceiver` | `false` | `com.google.android.finsky.installqueue.servicev2.intent.action.NOTIFICATION_CLICKED_BACKGROUND_ACTION`, `com.google.android.finsky.installqueue.servicev2.intent.action.NOTIFICATION_CANCEL`, `com.google.android.finsky.installqueue.servicev2.intent.action.NOTIFICATION_USE_DATA` |
| `com.google.android.finsky.notification.impl.NotificationReceiver` | `false` | — |
| `com.google.android.finsky.notification.impl.NotificationSettingsBroadcastReceiver` | `false` | `android.app.action.APP_BLOCK_STATE_CHANGED`, `android.app.action.NOTIFICATION_CHANNEL_BLOCK_STATE_CHANGED` |
| `com.google.android.finsky.playbioauth.PlayBioAuthReceiver` | `true` | — |
| `com.google.android.finsky.rollbackmanager.receiver.MultiRollbackCompletionReceiver` | `false` | — |
| `com.google.android.finsky.rubiks.cubes.widget.personalized.WatchWidgetProvider` | `false` | `android.appwidget.action.APPWIDGET_UPDATE` |
| `com.google.android.finsky.rubiks.cubes.widget.personalized.GamesWidgetProvider` | `false` | `android.appwidget.action.APPWIDGET_UPDATE` |
| `com.google.android.finsky.rubiks.cubes.widget.personalized.ReadWidgetProvider` | `false` | `android.appwidget.action.APPWIDGET_UPDATE` |
| `com.google.android.finsky.rubiks.cubes.widget.personalized.ListenWidgetProvider` | `false` | `android.appwidget.action.APPWIDGET_UPDATE` |
| `com.google.android.finsky.rubiks.cubes.widget.personalized.ShoppingWidgetProvider` | `false` | `android.appwidget.action.APPWIDGET_UPDATE` |
| `com.google.android.finsky.rubiks.cubes.widget.personalized.FoodWidgetProvider` | `false` | `android.appwidget.action.APPWIDGET_UPDATE` |
| `com.google.android.finsky.rubiks.cubes.widget.personalized.SocialWidgetProvider` | `false` | `android.appwidget.action.APPWIDGET_UPDATE` |
| `com.google.android.finsky.rubiks.cubes.widget.personalized.TravelWidgetProvider` | `false` | `android.appwidget.action.APPWIDGET_UPDATE` |

*...and 18 additional broadcast receivers omitted for brevity.*

### Content Providers (`9`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.car.app.connection.provider` | `implicit` | — |
| `com.google.android.finsky.setup.p2p.CachedPackageContentProvider` | `true` | — |
| `com.google.android.finsky.securityhub.SecurityHubContentProvider` | `true` | — |
| `com.google.android.finsky.searchsuggestions.RecentSuggestionsProvider` | `true` | — |
| `com.google.android.finsky.addtohomescreen.AddToHomeScreenSettingProvider` | `true` | — |
| `com.google.android.finsky.developersettingsscreen.settings.playdebugtrace.provider.PlayDebugTraceContentProvider` | `true` | — |
| `com.google.android.finsky.dumpsys.backgroundimpl.BackgroundDumpsysContentProvider` | `false` | — |
| `com.google.android.finsky.dumpsys.mainimpl.MainDumpsysContentProvider` | `false` | — |
| `com.google.android.finsky.fileprovider.FinskyFileProvider` | `false` | — |

### Custom Permissions Declared

- `android.hardware.screen.portrait`
- `com.android.vending`
- `com.android.vending.BILLING`
- `com.android.vending.BIOAUTH_CONSENT`
- `com.android.vending.CHECK_LICENSE`
- `com.android.vending.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.android.vending.TOS_ACKED`
- `com.android.vending.appdiscoveryservice.permission.ACCESS_APP_DISCOVERY_SERVICE`
- `com.android.vending.billing.ADD_CREDIT_CARD`
- `com.android.vending.billing.BILLING_ACCOUNT_SERVICE`
- `com.android.vending.billing.BILLING_SERVICE`
- `com.android.vending.billing.IN_APP_NOTIFY.permission.C2D_MESSAGE`
- `com.android.vending.permission.C2D_MESSAGE`
- `com.android.vending.setup.PLAY_SETUP_SERVICE`
- `com.google.android.apps.maps`
- `com.google.android.engage.REQUEST_ENGAGE_DATA`
- `com.google.android.finsky.permission.ACCESS_INSTANT_APP_NOTIFICATION_ENFORCEMENT`
- `com.google.android.finsky.permission.BIND_GET_INSTALL_REFERRER_SERVICE`
- `com.google.android.finsky.permission.DCK_BROADCAST`
- `com.google.android.finsky.permission.DEVELOPER_GROUP_ID_INFO`
- `com.google.android.finsky.permission.DSE`
- `com.google.android.finsky.permission.GEARHEAD_SERVICE`
- `com.google.android.finsky.permission.INSTANT_APP_STATE`
- `com.google.android.finsky.permission.INTERNAL_BROADCAST`
- `com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST`
- `com.google.android.vending.verifier.ACCESS_VERIFIER`

### Shared & Native Library Dependencies

- `REQUIRE_SECURE_ENV`
- `android.ext.adservices`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `com.android.installer.notification.color`
- `com.android.installer.notification.smallIcon`
- `com.google.android.gms.car.application`
- `com.google.android.gms.version`
- `com.google.android.safetynet.API_KEY`
- `com.google.vr.vrcore.PaymentsClientVersion`
- `org.apache.http.legacy`
- `vendor.google.libraries.desktop.serviceability`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `ro.miui.ui.version.code`
- `ro.product.device`
- `ro.product.first_api_level`
- `ro.product.manufacturer`
- `ro.vendor.api_level`
- `ro.vendor.build.fingerprint`

### Referenced Sysfs / Vendor / Proc Paths

- `/product/etc/felica/common.cfg`
- `/vendor/etc/felica/common.cfg`

### ContentProvider URIs

- `content://com.android.badge/badge`
- `content://com.android.launcher3.cornermark.unreadbadge`
- `content://com.android.people`
- `content://com.example/foo.apk`
- `content://com.google.android.finsky.securityhub.provider/getGppSecuritySourceData`
- `content://com.google.android.finsky.setup.p2p.CachedPackageContentProvider`
- `content://com.google.android.gms.common.appdoctor/fixes`
- `content://com.google.android.gms.instantapps.provider.api/`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gms.test.wallet.fileprovider`
- `content://com.google.android.gms.test.wallet.fileprovider/wallet_uitests/ow-tp2-responses/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.google.android.mediahome.video`
- `content://com.google.android.mediahome.video/channel`
- `content://com.google.android.mediahome.video/preview_program`
- `content://com.google.android.mediahome.video/watch_next_program`
- `content://com.google.android.setupwizard.deviceorigin`
- `content://com.google.settings/partner`
- `content://com.huawei.android.launcher.settings/badge/`
- `content://com.sonymobile.home.resourceprovider/badge`
- `content://com.teslacoilsw.notifier/unread_count`
- `content://downloads/my_downloads`
- `content://downloads/my_downloads/`
- `content://org.chromium.arc.apk_cache/api_version`
- `content://org.chromium.arc.apk_cache/cache_info`
- `content://org.chromium.arc.apk_cache/v2/file`
- `content://org.chromium.arc.apk_cache/v2/session`
- `content://sms/inbox`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.APPLICATION_LOCALE_CHANGED`
- `android.intent.action.APPLICATION_MESSAGE_UPDATE`
- `android.intent.action.APPLICATION_RESTRICTIONS_CHANGED`
- `android.intent.action.AUTO_REVOKE_PERMISSIONS`
- `android.intent.action.BADGE_COUNT_UPDATE`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.CONFIGURATION_CHANGED`
- `android.intent.action.DATE_CHANGED`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DIAL`
- `android.intent.action.DOWNLOAD_COMPLETE`
- `android.intent.action.DOWNLOAD_COMPLETED`
- `android.intent.action.EXTERNAL_APPLICATIONS_AVAILABLE`
- `android.intent.action.EXTERNAL_APPLICATIONS_UNAVAILABLE`
- `android.intent.action.HEADSET_PLUG`
- `android.intent.action.INSTALL_PACKAGE`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.LOOK_UP_TEXT`
- `android.intent.action.MAIN`
- `android.intent.action.MANAGED_PROFILE_AVAILABLE`
- `android.intent.action.MANAGED_PROFILE_UNAVAILABLE`
- `android.intent.action.MANAGED_PROFILE_UNLOCKED`
- `android.intent.action.MANAGE_PACKAGE_STORAGE`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`28` total, top 40 shown)

- `assets/ProductSans-Regular.ttf` (`136.3 KB`)
- `assets/dev_triggered_update_progress_animation.json` (`50.6 KB`)
- `assets/dexopt/baseline.prof` (`71.0 KB`)
- `assets/dexopt/baseline.profm` (`6.7 KB`)
- `assets/empty_asset_generated_by_bazel~` (`0.0 KB`)
- `assets/iarc_config_prod.binarypb` (`14.6 KB`)
- `assets/inlinevideo/OWNERS` (`0.1 KB`)
- `assets/inlinevideo/html/house_brand_player.html` (`15.9 KB`)
- `assets/inlinevideo/html/inline_player_async.html` (`2.3 KB`)
- `assets/inlinevideo/html/state_driven_inline_player.html` (`19.9 KB`)
- `assets/keys/dfe-response-auth/1` (`0.4 KB`)
- `assets/keys/dfe-response-auth/meta` (`0.1 KB`)
- `assets/models/notification_clickability.tflite` (`14.2 KB`)
- `assets/phenotype/com_google_android_finsky_stable_new_package_metadata.binarypb` (`0.0 KB`)
- `assets/phenotype/com_google_android_gms_auth_account_client_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_gms_clearcut_client_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_gms_droidguardclient_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_gms_gmscompliance_client_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_gms_kids_common_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_consentverifier_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_families_package_metadata.binarypb` (`0.0 KB`)
- `assets/phenotype/com_google_android_libraries_mdi_sync_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_onegoogle_consent_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_onegoogle_package_metadata.binarypb` (`0.2 KB`)
- `assets/phenotype/com_google_android_libraries_performance_primes_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_android_libraries_personalization_footprints_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/com_google_privacy_ptoken_ondevice_package_metadata.binarypb` (`0.1 KB`)
- `assets/phenotype/mobserve_package_metadata.binarypb` (`0.0 KB`)

### `res/xml/` Configuration Files (`1`)

- `res/xml/splits0.xml` (`9588` B)

