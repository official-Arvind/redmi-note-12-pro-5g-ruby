# Deep Reverse Engineering Analysis: `com.miui.securitycenter`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.securitycenter` |
| **Label** | `Security` |
| **APK Path** | `/data/app/~~N4pmHLGt3gnSlS-nIpsxDg==/com.miui.securitycenter-pOg5iVhSoECP3RB9gUjeBg==/base.apk` |
| **APK Size** | `104.78 MB` (`109,869,002` bytes) |
| **SHA-256** | `54cad6df21fceadbce84a59c2431a4af8bd4c97734d2772645a5a282c83b2877` |
| **Version** | `11.2.1-260701.1.1` (code `40001121`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a armeabi-v7a` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/PLATFORM.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `5`
- **Total Classes**: `41,541` | **Methods**: `280,033` | **Fields**: `178,359` | **Strings**: `251,455`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.yandex.mobile.ads` | `4247` |
| `com.yandex.div2` | `2297` |
| `com.google.android.exoplayer2` | `2031` |
| `com.google.android.gms` | `1578` |
| `jj` | `1333` |
| `io.appmetrica.analytics.impl` | `1276` |
| `com.zeus.gmc.sdk` | `1020` |
| `com.yandex.div.core` | `972` |
| `com.google.android.material` | `884` |
| `com.google.common.collect` | `842` |
| `com.miui.networkassistant.ui` | `740` |
| `com.my.target` | `486` |
| `com.google.common.util` | `313` |
| `com.miui.antivirus.activity` | `291` |
| `com.google.firebase.crashlytics` | `290` |
| `com.yandex.div.internal` | `282` |
| `com.yandex.div.evaluable` | `278` |
| `com.google.android.datatransport` | `269` |
| `com.xiaomi.continuity.netbus` | `267` |
| `com.google.protobuf` | `246` |
| `androidx.core.view` | `208` |
| `com.miui.gamebooster.ui` | `202` |
| `androidx.appcompat.widget` | `201` |
| `com.miui.maml.elements` | `197` |
| `sh` | `182` |
| `androidx.recyclerview.widget` | `181` |
| `com.xiaomi.miglobaladsdk.internal` | `178` |
| `l7` | `170` |
| `com.miui.maml` | `167` |
| `com.google.common.base` | `165` |
| `com.monetization.ads.exo` | `159` |
| `com.xiaomi.push.service` | `150` |
| `com.miui.earthquakewarning.ui` | `149` |
| `com.miui.networkassistant.service` | `147` |
| `com.miui.common.card` | `142` |

### AIDL / Binder IPC Stubs

- `android.app.IProcessObserver$Stub`
- `android.app.IProcessObserver$Stub$Proxy`
- `android.content.pm.IPackageDataObserver$Stub`
- `android.content.pm.IPackageDataObserver$Stub$Proxy`
- `android.content.pm.IPackageDeleteObserver$Stub`
- `android.content.pm.IPackageDeleteObserver$Stub$Proxy`
- `android.content.pm.IPackageInstallObserver$Stub`
- `android.content.pm.IPackageInstallObserver$Stub$Proxy`
- `android.content.pm.IPackageInstallObserver2$Stub`
- `android.content.pm.IPackageInstallObserver2$Stub$Proxy`
- `android.content.pm.IPackageStatsObserver$Stub`
- `android.content.pm.IPackageStatsObserver$Stub$Proxy`
- `android.net.IMiuiNetworkManager$Stub`
- `android.net.IMiuiNetworkManager$Stub$Proxy`
- `android.os.IMessenger$Stub`
- `android.os.IMessenger$Stub$Proxy`
- `android.support.customtabs.ICustomTabsCallback$Stub`
- `android.support.customtabs.ICustomTabsCallback$Stub$Proxy`
- `android.support.customtabs.ICustomTabsService$Stub`
- `android.support.customtabs.ICustomTabsService$Stub$Proxy`
- `android.support.customtabs.IPostMessageService$Stub`
- `android.support.customtabs.IPostMessageService$Stub$Proxy`
- `android.support.customtabs.trusted.ITrustedWebActivityCallback$Stub`
- `android.support.customtabs.trusted.ITrustedWebActivityCallback$Stub$Proxy`
- `android.support.customtabs.trusted.ITrustedWebActivityService$Stub`
- `android.support.customtabs.trusted.ITrustedWebActivityService$Stub$Proxy`
- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.media.session.IMediaControllerCallback$Stub`
- `android.support.v4.media.session.IMediaControllerCallback$Stub$Proxy`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `android.support.v4.os.IResultReceiver2$Stub`
- `android.support.v4.os.IResultReceiver2$Stub$Proxy`
- `android.view.IDisplayFoldListener$Stub`
- `android.view.IDisplayFoldListener$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$a`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `262` | **Services**: `59` | **Receivers**: `21` | **Providers**: `43`
- **Uses Permissions**: `145` | **Custom Permissions**: `76` | **Shared Libraries**: `13`

### Activities (`262`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.facebook.ads.InterstitialAdActivity` | `false` | — |
| `com.miui.earthquakewarning.ui.EarthquakeWarningMainActivity` | `true` | `miui.intent.action.EARTHQUAKE_WARNING_MAIN_ID`, `android.intent.category.DEFAULT` |
| `com.miui.permcenter.permissions.alertnative.AlterNativeActivity` | `true` | `miui.intent.action.SYSTEM_PERMISSION_ALERT_DECLARE`, `android.intent.category.DEFAULT` |
| `com.miui.permcenter.permissions.alertnative.AlterPermissionEditorActivity` | `true` | `miui.intent.action.SYSTEM_PERMISSION_ALERT_EDITOR`, `android.intent.category.DEFAULT` |
| `com.miui.permcenter.PrivacyDialogActivity` | `true` | `miui.intent.action.PRIVACY_DECLARE`, `android.intent.category.DEFAULT` |
| `com.miui.permcenter.autostart.AutoStartManagementActivity` | `true` | `miui.intent.action.OP_AUTO_START`, `android.intent.category.DEFAULT` |
| `com.miui.permcenter.privacycenter.PrivacySafetyActivity` | `true` | `miui.intent.action.PRIVACY_SETTINGS`, `miui.intent.action.SECURITY_CENTER_SETTINGS`, `miui.intent.action.PRIVACY_SAFETY` |
| `com.miui.permcenter.settings.PrivacySettingsActivity` | `true` | — |
| `com.miui.antivirus.activity.MainActivity` | `true` | `miui.intent.action.ANTI_VIRUS`, `android.intent.category.DEFAULT` |
| `com.miui.securityscan.MainActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER`, `mi.quicksearch.intent.action.RETRIEVE` |
| `com.miui.securityscan.OptimizeAndResultActivity` | `false` | — |
| `com.miui.securityscan.ui.settings.SettingsActivity` | `true` | `miui.intent.action.APP_SETTINGS`, `com.miui.securitycenter.action.SECURITYCENTER_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.miui.securityscan.ui.settings.SettingsPrivacyActivity` | `false` | — |
| `com.miui.firstaidkit.FirstAidKitActivity` | `true` | `com.miui.securitycenter.action.FIRST_AID_KIT`, `android.intent.category.DEFAULT` |
| `com.miui.securityscan.shortcut.ShortcutActivity` | `false` | — |
| `com.miui.securityscan.ui.settings.WhiteListActivity` | `false` | — |
| `com.miui.firstaidkit.FirstAidKitWhiteListActivity` | `false` | — |
| `com.miui.nativead.NativeInterstitialAdActivity` | `false` | — |
| `com.miui.antivirus.activity.SettingsActivity` | `true` | `com.miui.securitycenter.action.ANTIVIRUS_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.miui.antivirus.whitelist.WhiteListActivity` | `true` | `miui.intent.action.ANTI_VIRUS_WHITELIST`, `android.intent.category.DEFAULT` |
| `com.miui.antivirus.activity.VirusMonitorDialogActivity` | `false` | — |
| `com.miui.antivirus.activity.DangerousAlertActivity` | `false` | — |
| `com.miui.antivirus.activity.VirusDetailActivity` | `false` | — |
| `com.miui.permcenter.MainAcitivty` | `true` | `miui.intent.action.LICENSE_MANAGER`, `android.intent.category.DEFAULT` |
| `com.miui.permcenter.wakepath.WakePathManagerActivity` | `true` | — |
| `com.miui.permcenter.permissions.AppPermissionsTabActivity` | `true` | — |
| `com.miui.permcenter.permissions.PermissionsEditorActivity` | `true` | `miui.intent.action.APP_PERM_EDITOR_PRIVATE`, `android.intent.category.DEFAULT`, `miui.intent.action.APP_PERM_EDITOR` |
| `com.miui.permcenter.permissions.PermissionAppsEditorActivity` | `true` | `miui.intent.action.PERMISSION_APP_EDITOR_ACTIVITY`, `android.intent.category.DEFAULT` |
| `com.miui.devicepermission.editpermission.DevicePermissionSettingsActivity` | `true` | `miui.intent.action.DEVICE_PERMISSION_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.miui.devicepermission.editpermission.DevicePermissionModifyActivity` | `true` | — |
| `com.miui.devicepermission.editpermission.DevicePermissionEditorActivity` | `true` | `miui.intent.action.EDITOR_DEVICE_PERMISSIONS`, `android.intent.category.DEFAULT` |
| `com.miui.devicepermission.grantpermission.GrantDevicePermissionActivity` | `true` | `miui.intent.action.REQUEST_DEVICE_PERMISSIONS`, `android.intent.category.DEFAULT` |
| `com.miui.permcenter.permissions.SecondPermissionAppsActivity` | `false` | — |
| `com.miui.permcenter.root.RootManagementActivity` | `false` | — |
| `com.miui.permcenter.root.NotSupportRootActivity` | `false` | — |
| `com.miui.permcenter.root.RootApplyActivity` | `false` | — |
| `com.miui.permcenter.install.AdbInputApplyActivity` | `false` | `com.miui.securitycenter.action.ADB_INPUT_APPLY`, `android.intent.category.DEFAULT` |
| `com.miui.permcenter.privacymanager.DeviceManagerApplyActivity` | `false` | `com.miui.securitycenter.action.DEVICE_MANAGER_APPLY`, `android.intent.category.DEFAULT` |
| `com.miui.permcenter.install.AdbInstallVerifyActivity` | `false` | `com.miui.securitycenter.action.ADB_INSTALL_VERIFY`, `android.intent.category.DEFAULT` |
| `com.miui.permcenter.install.UnknownSourceVerifyActivity` | `false` | `com.miui.securitycenter.action.UNKNOWN_SOURCE_VERIFY`, `android.intent.category.DEFAULT` |
| `com.miui.permcenter.SettingsAcitivty` | `true` | `com.miui.securitycenter.action.PERMISSION_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.miui.permcenter.DebugSettingsAcitivty` | `false` | — |
| `com.miui.powercenter.PowerMainActivity` | `true` | `miui.intent.action.POWER_MANAGER`, `miui.intent.action.POWER_BATTERY`, `android.intent.action.POWER_USAGE_SUMMARY` |
| `com.miui.powercenter.wirelesscharge.WirelessChargeRemindActivity` | `false` | — |
| `com.miui.powercenter.PowerCenter` | `true` | `miui.intent.action.POWER_SCAN`, `android.intent.category.DEFAULT` |

*...and 217 additional activities omitted for brevity.*

### Services (`59`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.push.service.SecFirebaseMessagingService` | `false` | — |
| `com.miui.securitycenter.memory.MemoryCheckService` | `true` | `miui.intent.action.MEMORY_CHECK_SERVICE` |
| `com.miui.securitycenter.service.ConnectivityChangeJobService2` | `false` | — |
| `com.miui.securitycenter.service.AutoScanGameJobService` | `false` | — |
| `com.miui.securitycenter.service.CloudDataUpdateService` | `false` | — |
| `com.miui.securitycenter.cloudbackup.SettingsCloudBackupService` | `true` | `miui.action.CLOUD_BACKUP_SETTINGS`, `miui.action.CLOUD_RESTORE_SETTINGS` |
| `com.miui.powercenter.bootshutdown.ShutdownAlarmIntentService` | `false` | — |
| `com.miui.powercenter.bootshutdown.BootAlarmIntentService` | `false` | — |
| `com.miui.powercenter.provider.PowerSaveService` | `false` | — |
| `com.miui.powercenter.autotask.AutoTaskIntentService` | `false` | — |
| `com.miui.antivirus.service.GuardService` | `false` | — |
| `com.miui.antivirus.service.DialogService` | `false` | — |
| `com.miui.gamebooster.service.GameBoosterService` | `true` | — |
| `com.miui.gamebooster.gbservices.FrameRateDataService` | `false` | — |
| `com.miui.gamebooster.mutiwindow.FreeformWindowService` | `false` | — |
| `com.miui.gamebooster.service.VideoToolBoxService` | `true` | — |
| `com.miui.gamebooster.service.DockWindowManagerService` | `true` | — |
| `com.miui.gamebooster.service.GameBoosterTelecomManager` | `false` | — |
| `com.miui.gamebooster.gbservices.AntiMsgAccessibilityService` | `true` | — |
| `com.miui.gamebooster.service.NotificationListener` | `true` | — |
| `com.miui.antivirus.service.VirusAutoUpdateJobService` | `false` | — |
| `com.miui.securitycenter.service.NotificationLinkService` | `true` | `miui.action.service.NOTIFICTION_LINKAGE` |
| `com.miui.networkassistant.service.FirewallService` | `false` | — |
| `com.miui.networkassistant.service.tm.TrafficManageService` | `false` | — |
| `com.miui.networkassistant.service.TcSmsReportService` | `implicit` | — |
| `com.miui.networkassistant.vpn.miui.MiuiVpnManageService` | `true` | — |
| `com.miui.antispam.service.AntiSpamService` | `true` | — |
| `com.miui.securitycenter.service.CloudThirdDesktopService` | `true` | — |
| `com.miui.superpower.notification.SuperPowerTileService` | `true` | `android.service.quicksettings.action.QS_TILE` |
| `com.miui.earthquakewarning.service.EarthquakeWarningService` | `false` | — |
| `com.miui.cleanmaster.CleanerHandleService` | `true` | `miui.intent.action.CREATE_CM_SHORTCUT`, `miui.intent.action.CREATE_CLEANER_SHORTCUT` |
| `com.miui.warningcenter.disasterwarning.service.WarningCenterDisasterService` | `false` | — |
| `com.miui.permcenter.service.InvisibleModeService` | `false` | — |
| `com.miui.securityscan.job.ScanJobService` | `false` | — |
| `com.miui.dock.DockMonitorService` | `false` | — |
| `com.miui.gamebooster.beauty.BeautyService` | `false` | — |
| `com.miui.optimizecenter.storage.service.HandleTaskService` | `false` | — |
| `xiaomi.service.ToolBoxForwardService` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.optimizecenter.storage.fbo.FboJobService` | `false` | — |
| `com.miui.powercenter.powersaver.PerformanceModeTileService` | `true` | `android.service.quicksettings.action.QS_TILE` |
| `com.miui.powercenter.powersaver.PerformanceWildModeTileService` | `true` | `android.service.quicksettings.action.QS_TILE` |
| `com.miui.securitycenter.service.RemoteService` | `false` | — |
| `com.miui.securitycenter.service.NotificationService` | `true` | `com.miui.securitycenter.action.NOTIFICATION_SERVICE` |
| `com.miui.securitycenter.service.GameTurboCapabilityService` | `true` | — |
| `com.miui.bubbles.services.BubblesService` | `false` | — |

*...and 14 additional services omitted for brevity.*

### Broadcast Receivers (`21`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.permcenter.install.PackageVerificationReceiver` | `true` | `com.miui.action.PACKAGE_NEEDS_VERIFICATION` |
| `com.miui.permcenter.privacymanager.widget.BehaviorWidget` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE` |
| `com.miui.permcenter.DeviceOwnerChangedReceiver` | `true` | `android.app.action.DEVICE_OWNER_CHANGED` |
| `com.miui.securitycenter.receiver.CleanerReceiver` | `false` | — |
| `com.miui.permcenter.root.RootUpdateReceiver` | `true` | `com.android.updater.action.ACQUIRED_ROOT_SUCCESSED` |
| `com.miui.powercenter.provider.DateResetReceiver` | `true` | `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED`, `android.intent.action.LOCALE_CHANGED` |
| `com.miui.powercenter.provider.AlarmReceiver` | `false` | — |
| `com.miui.securitycenter.receiver.BootReceiver` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `com.miui.securitycenter.receiver.LauncherLoadingFinishedReceiver` | `true` | `com.miui.home.intent.action.LOADING_FINISHED` |
| `com.miui.antivirus.receiver.UpdaterReceiver` | `true` | `com.android.updater.action.UPDATE_SUCCESSED` |
| `com.miui.securityscan.cards.DownloadInstallReceiver` | `true` | — |
| `com.miui.powercenter.powerui.PowerReceiver` | `false` | — |
| `com.miui.powercenter.continuity.ContinuityReceiver` | `false` | — |
| `com.miui.analytics.RemoteAnalyticsReceiver` | `true` | — |
| `com.miui.securityadd.input.ProvisionCompleteReceiver` | `true` | `android.provision.action.PROVISION_COMPLETE` |
| `com.miui.securitycenter.receiver.MiShowResetReceiver` | `true` | `miui.intent.action.registerMishowResetTask`, `miui.intent.action.unregisterMishowResetTask` |
| `com.google.android.gms.measurement.AppMeasurementReceiver` | `false` | — |
| `com.google.firebase.iid.FirebaseInstanceIdReceiver` | `true` | `com.google.android.c2dm.intent.RECEIVE` |
| `com.xiaomi.push.service.receivers.PingReceiver` | `false` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |

### Content Providers (`43`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.permcenter.permissions.alertnative.AlterPermissionContentProvider` | `true` | — |
| `com.miui.monthreport.MonthReportProvider` | `true` | — |
| `com.miui.securitycenter.provider.SecurityCenterProvider` | `true` | — |
| `com.miui.securitycenter.provider.DeviceCredentialProvider` | `true` | — |
| `com.miui.common.persistence.RemoteProvider` | `true` | — |
| `com.miui.common.persistence.SidebarPositionProvider` | `true` | — |
| `com.miui.common.persistence.PinnedAppsProvider` | `true` | — |
| `com.miui.common.persistence.DataMigrateProvider` | `true` | — |
| `com.miui.powercenter.provider.PowerCenterProvider` | `true` | — |
| `com.miui.powercenter.autotask.AutoTaskProvider` | `false` | — |
| `com.miui.idprovider.IdProvider` | `true` | — |
| `com.miui.powercenter.batteryhistory.BatteryHistoryProvider` | `false` | — |
| `com.miui.networkassistant.provider.NetworkAssistantProvider` | `true` | — |
| `androidx.core.content.FileProvider` | `false` | — |
| `com.miui.powercenter.powersaver.PowerSaverProvider` | `true` | — |
| `com.miui.antispam.db.AntiSpamProvider` | `true` | — |
| `com.miui.gamebooster.provider.GameBoosterProvider` | `true` | — |
| `com.miui.sec.external.InstallProvider` | `true` | — |
| `com.miui.securitycenter.provider.SecSettingsSearchProvider` | `true` | `miui.intent.action.SETTINGS_SEARCH_PROVIDER` |
| `com.miui.securitycenter.provider.ThirdMonitorProvider` | `true` | — |
| `com.miui.earthquakewarning.db.EarthquakeContentProvider` | `false` | — |
| `com.miui.earthquakewarning.db.EarthquakeContentProvider2` | `false` | — |
| `com.miui.securityadd.input.InputProvider` | `true` | — |
| `com.miui.warningcenter.provider.WarningCenterProvider` | `true` | — |
| `com.miui.zman.ui.ZmanFileProvider` | `false` | — |
| `com.miui.zman.ZmanProvider` | `true` | — |
| `com.miui.warningcenter.disasterwarning.db.DisasterContentProvider` | `false` | — |
| `com.miui.warningcenter.disasterwarning.db.DisasterAreaProvider` | `false` | — |
| `com.miui.warningcenter.disasterwarning.db.DisasterSubscribeProvider` | `false` | — |
| `com.miui.securitycenter.SystemAdContentProvider` | `true` | — |
| `com.miui.securitycenter.WidgetProvider` | `true` | — |
| `com.miui.globalsatisfaction.provider.GsProvider` | `true` | `miui.intent.action.SETTINGS_NOTIFICATION_PROVIDER` |
| `com.miui.permcenter.permissions.acrossterminal.AcrossTerminalPermissionContentProvider` | `true` | — |
| `com.miui.privacyapps.PrivacyAppsProvider` | `true` | — |
| `com.yandex.mobile.ads.core.initializer.MobileAdsInitializeProvider` | `false` | — |
| `io.appmetrica.analytics.internal.PreloadInfoContentProvider` | `true` | — |
| `com.google.firebase.provider.FirebaseInitProvider` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.my.target.common.MyTargetContentProvider` | `false` | — |
| `com.xiaomi.miglobaladsdk.SdkInitProvider` | `false` | — |
| `com.facebook.ads.AudienceNetworkContentProvider` | `false` | — |
| `com.xiaomi.channel.commonutils.android.MIPushProvider` | `false` | — |
| `com.xiaomi.continuity.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `action_broadcast_allow_app_firewall`
- `action_broadcast_cancel_notification`
- `action_broadcast_tc_diagnostic_status`
- `action_broadcast_tc_sms_report_status`
- `action_refresh_data_usage_daily`
- `action_update_sc_network_allow`
- `com.miui.action.DATA_USAGE_AUTO_CORRECTION`
- `com.miui.action.NETWORK_POLICY_UPDATE`
- `com.miui.action.REFRESH_DATA_USAGE_DAILY`
- `com.miui.action.appcompatibility.update`
- `com.miui.antispam.SMS_AUTO_UPDATE`
- `com.miui.antispam.permission.CONTENTPROVIDER`
- `com.miui.antispam.permission.DATA_MONTH_REPORT`
- `com.miui.cleaner.permission.REMOTE_NOTIFICATION`
- `com.miui.cleaner.permission.UPDATE_CLEANER_SHORTCUT`
- `com.miui.cleanmaster.action.UPDATE_SHORTCUT`
- `com.miui.cleanmaster.permission.UPDATE_SHORTCUT`
- `com.miui.dock.permission.DOCK_EVENT`
- `com.miui.dock.permission.STATUS_CHANGE`
- `com.miui.gamebooster.access.ACTIVITY`
- `com.miui.gamebooster.permission.JOYSTICK`
- `com.miui.gamebooster.permission.PANNEL_OPEN`
- `com.miui.globalguard.permission.DEVICE_GUARD_EVENT`
- `com.miui.globalsatisfaction.permission.PROVIDER`
- `com.miui.luckymoney.ACTION_LUCKY_ALARM`
- `com.miui.luckymoney.ACTION_UPDATE_ALARM_CONFIG`
- `com.miui.luckymoney.ACTION_UPDATE_TIPS_CONFIG`
- `com.miui.monthreport.permission.DATA_MONTH_REPORT`
- `com.miui.powercenter.permission.POWER_COMMAND`
- `com.miui.powercenter.permission.POWER_DATA`

### Shared & Native Library Dependencies

- `android-support-v7-recyclerview.jar`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `com.miui.system`
- `micloud-sdk`
- `miui.screenInnerOrientation`
- `miui.supportAppContinuity`
- `miui.supportGetNumberOperator`
- `miuiWidgetVersion`
- `org.apache.http.legacy`
- `protobuf.jar`
- `securitycenter.support.mix.scan`
- `split.compatibility.solution`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.advanced_visual_release`
- `persist.sys.background_blur_supported`
- `persist.sys.background_blur_version`
- `persist.sys.carrier.name`
- `persist.sys.cota.carrier`
- `persist.sys.country`
- `persist.sys.ent_activated`
- `persist.sys.fp.fod.location.X_Y`
- `persist.sys.handwriting.enable.default`
- `persist.sys.invisible_mode`
- `persist.sys.language`
- `persist.sys.lpa.decode`
- `persist.sys.mi_isolated`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_optimization`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.oem.region`
- `persist.sys.oppo.region`
- `persist.sys.power.comp.bat.life`
- `persist.sys.power.default.powermode`
- `persist.sys.power.fuel.gauge`
- `persist.sys.power.normal.save.bat.life`
- `persist.sys.power.performance.bat.life`
- `persist.sys.power.ultimate.save.bat.life`
- `persist.sys.privacy_camera`
- `persist.sys.privacy_camera_radius_ratio`
- `persist.sys.privacy_camera_switch`
- `persist.sys.smartop.support_dynamic_performance`
- `persist.sys.smartop.support_ysre`
- `persist.sys.support_view_smoothcorner`
- `persist.sys.thermal.config`
- `persist.vendor.accelerate.charge`
- `persist.vendor.audio.cinema.support`
- `persist.vendor.audio.fpsop.game.effect.switch`
- `persist.vendor.audio.power.save.setting`
- `persist.vendor.audio.vpnr.config`
- `persist.vendor.battery.erp`
- `persist.vendor.battery.health`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/class/net/wlan0/address`
- `/sys/class/power_supply/battery/charge_full_design`
- `/sys/class/power_supply/battery/model_name`
- `/sys/class/power_supply/bms/rm`
- `/sys/class/power_supply/usb/type`
- `/sys/class/qcom-battery/fg1_rm`
- `/sys/class/qcom-battery/fg2_rm`
- `/sys/class/qcom-battery/lpd_charging`
- `/sys/class/qcom-battery/real_type`
- `/sys/class/qcom-battery/tx_adapter`
- `/sys/class/thermal/thermal_message/board_sensor_second_temp`
- `/sys/class/thermal/thermal_message/board_sensor_temp`
- `/sys/class/thermal/thermal_message/charger_temp`
- `/sys/class/thermal/thermal_message/sconfig`

### ContentProvider URIs

- `content://antispam`
- `content://antispam/log`
- `content://antispam/log_sms`
- `content://antispam/logconversation`
- `content://antispam/phone_list`
- `content://antispam/report_sms`
- `content://antispam/report_sms_pending`
- `content://antispam/synced_count`
- `content://antispam/unsynced_count`
- `content://cn.nubia.identity/identity`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/synceddata`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/unsynceddata`
- `content://com.android.contacts/`
- `content://com.android.settings.cloud.CloudSettings/cloud_all_data`
- `content://com.android.settings.cloud.CloudSettings/cloud_all_data/notify`
- `content://com.android.settings.cloud.CloudSettings/cloud_all_data/single`
- `content://com.android.thememanager.theme_provider`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.huawei.appmarket.commondata/item/5`
- `content://com.lbe.security.miui.permmgr`
- `content://com.lbe.security.miui.permmgr/StartActivityRuleList`
- `content://com.lbe.security.miui.permmgr/miui_permission_description_info`
- `content://com.lbe.security.miui.permmgr/miui_permission_record_info`
- `content://com.lbe.security.miui.permmgr/query/wakepath/whitelist`
- `content://com.lbe.security.miui.permmgr/update/wakepath/whitelist`
- `content://com.lbe.security.miui.storagepolicy`
- `content://com.lbe.security.miui.storagepolicy/storagePolicy`
- `content://com.meizu.flyme.openidsdk/`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.ACTION_REQUEST_SHUTDOWN`
- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.AIRPLANE_MODE`
- `android.intent.action.APPLICATION_PREFERENCES`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CALL`
- `android.intent.action.CALL_PRIVILEGED`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.CONFIGURATION_CHANGED`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DIAL`
- `android.intent.action.DOWNLOAD_COMPLETE`
- `android.intent.action.DREAMING_STARTED`
- `android.intent.action.DREAMING_STOPPED`
- `android.intent.action.EXTERNAL_APPLICATIONS_AVAILABLE`
- `android.intent.action.EXTERNAL_APPLICATIONS_UNAVAILABLE`
- `android.intent.action.FACTORY_RESET`
- `android.intent.action.HEADSET_PLUG`
- `android.intent.action.INSERT`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.MANAGED_PROFILE_ADDED`
- `android.intent.action.MANAGED_PROFILE_AVAILABLE`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`22`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libRsaSign.so` | `226.1 KB` |
| `lib/arm64-v8a/libfastplayer.so` | `442.9 KB` |
| `lib/arm64-v8a/libfca_detect.so` | `256.6 KB` |
| `lib/arm64-v8a/libfca_detect_jni.so` | `121.3 KB` |
| `lib/arm64-v8a/libjni_load_serinum.so` | `5.4 KB` |
| `lib/arm64-v8a/libjni_sound_effect.so` | `263.8 KB` |
| `lib/arm64-v8a/libjni_sound_effect_2_0.so` | `341.6 KB` |
| `lib/arm64-v8a/libmicontinuity_sdk.so` | `990.9 KB` |
| `lib/arm64-v8a/libmiffmpeg.so` | `2.29 MB` |
| `lib/arm64-v8a/libnap.so` | `5.4 KB` |
| `lib/arm64-v8a/libsec-common-utils.so` | `291.0 KB` |
| `lib/arm64-v8a/libtensorflowlite_jni.so` | `1.62 MB` |
| `lib/armeabi-v7a/libRsaSign.so` | `117.6 KB` |
| `lib/armeabi-v7a/libfastplayer.so` | `286.0 KB` |
| `lib/armeabi-v7a/libjni_load_serinum.so` | `5.0 KB` |
| `lib/armeabi-v7a/libjni_sound_effect.so` | `147.4 KB` |
| `lib/armeabi-v7a/libjni_sound_effect_2_0.so` | `273.3 KB` |
| `lib/armeabi-v7a/libmicontinuity_sdk.so` | `614.1 KB` |
| `lib/armeabi-v7a/libmiffmpeg.so` | `1.72 MB` |
| `lib/armeabi-v7a/libnap.so` | `5.1 KB` |
| `lib/armeabi-v7a/libsec-common-utils.so` | `154.2 KB` |
| `lib/armeabi-v7a/libtensorflowlite_jni.so` | `1.19 MB` |

### Bundled Assets (`262` total, top 40 shown)

- `assets/address.json` (`21.0 KB`)
- `assets/aisubtitle_support_activity_list.json` (`2.4 KB`)
- `assets/anim_accelerate_guide/data.json` (`1.7 KB`)
- `assets/anim_accelerate_guide/images/img_0.png` (`4.1 KB`)
- `assets/anim_accelerate_guide/images/img_1.png` (`0.5 KB`)
- `assets/anim_accelerate_guide/images/img_2.png` (`11.6 KB`)
- `assets/anim_casual_guide_arrow.json` (`1.9 KB`)
- `assets/anim_line_guide/data.json` (`7.1 KB`)
- `assets/anim_line_guide/images/img_0.png` (`17.2 KB`)
- `assets/anim_line_guide/images/img_1.png` (`142.1 KB`)
- `assets/audience_network.dex` (`3.41 MB`)
- `assets/beauty_face_support_activity_list.json` (`0.4 KB`)
- `assets/beauty_light_default_support_list.json` (`3.6 KB`)
- `assets/behavior_record_white.csv` (`3.8 KB`)
- `assets/car_sickness_demo_left_right_phone.json` (`39.0 KB`)
- `assets/car_sickness_demo_left_right_phone_dark.json` (`38.0 KB`)
- `assets/car_sickness_demo_left_tablet_dark.json` (`29.5 KB`)
- `assets/car_sickness_demo_up_down_phone.json` (`27.4 KB`)
- `assets/car_sickness_demo_up_down_phone_dark.json` (`26.6 KB`)
- `assets/car_sickness_demo_up_down_tablet.json` (`20.9 KB`)
- `assets/car_sickness_demo_up_down_tablet_dark.json` (`18.7 KB`)
- `assets/car_sickness_left_right_tablet.json` (`32.2 KB`)
- `assets/charge_current_config.json` (`8.7 KB`)
- `assets/charge_time_config.json` (`2.6 KB`)
- `assets/conversation_record_activity_list.json` (`0.9 KB`)
- `assets/dexopt/baseline.prof` (`1.3 KB`)
- `assets/dexopt/baseline.profm` (`0.1 KB`)
- `assets/dict` (`3.47 MB`)
- `assets/dock_settings_fold.json` (`61.9 KB`)
- `assets/dock_settings_fold_dark.json` (`62.2 KB`)
- `assets/dock_settings_fold_undrag.json` (`36.8 KB`)
- `assets/dock_settings_fold_undrag_dark.json` (`38.6 KB`)
- `assets/dock_settings_phone_sidebar.json` (`37.2 KB`)
- `assets/dock_settings_phone_sidebar_dark.json` (`37.3 KB`)
- `assets/dock_settings_phone_unsidebar.json` (`27.3 KB`)
- `assets/dock_settings_phone_unsidebar_dark.json` (`27.3 KB`)
- `assets/dock_tips.zip` (`205.8 KB`)
- `assets/externalDark.json` (`18.2 KB`)
- `assets/externalLight.json` (`18.0 KB`)
- `assets/financial_package_top` (`7.0 KB`)

