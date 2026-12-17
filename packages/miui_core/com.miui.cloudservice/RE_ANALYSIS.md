# Deep Reverse Engineering Analysis: `com.miui.cloudservice`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.cloudservice` |
| **Label** | `Xiaomi Cloud` |
| **APK Path** | `/product/app/MIUICloudServiceGlobal/MIUICloudServiceGlobal.apk` |
| **APK Size** | `18.77 MB` (`19,679,925` bytes) |
| **SHA-256** | `6350f05dd8d71488aa1cdd270939c246ef32749a6ee16a5eb969d43e068fc933` |
| **Version** | `1.12.0.4.21` (code `112000421`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `com.miui.cloudservice` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `7,088` | **Methods**: `49,138` | **Fields**: `23,317` | **Strings**: `29,765`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.miui.cloudservice.ui` | `245` |
| `androidx.appcompat.widget` | `169` |
| `j7` | `135` |
| `androidx.fragment.app` | `127` |
| `androidx.recyclerview.widget` | `115` |
| `p7` | `108` |
| `androidx.core.view` | `90` |
| `miuix.appcompat.internal.app` | `90` |
| `androidx.preference` | `85` |
| `qd` | `85` |
| `com.google.firebase.messaging` | `80` |
| `ca` | `77` |
| `miuix.appcompat.app` | `77` |
| `com.ot.pubsub.util` | `74` |
| `n1` | `74` |
| `c8` | `70` |
| `o0` | `68` |
| `e3` | `67` |
| `androidx.lifecycle` | `60` |
| `androidx.appcompat.app` | `58` |
| `c1` | `58` |
| `u5` | `55` |
| `androidx.core.app` | `52` |
| `miuix.animation.controller` | `51` |
| `com.google.android.gms` | `49` |
| `miuix.animation.internal` | `49` |
| `miuix.preference` | `49` |
| `p6` | `47` |
| `miuix.animation` | `46` |
| `miuix.appcompat.internal.view` | `46` |
| `d3` | `44` |
| `af` | `43` |
| `u0` | `43` |
| `g2` | `42` |
| `t0` | `40` |

### AIDL / Binder IPC Stubs

- `com.xiaomi.aicr.IAiCrCoreService$Stub`
- `com.xiaomi.aicr.IAiCrCoreService$Stub$Proxy`
- `com.xiaomi.aicr.ICoreServiceCallback$Stub`
- `com.xiaomi.aicr.ICoreServiceCallback$Stub$Proxy`
- `com.xiaomi.aicr.IDownloadCallback$Stub`
- `com.xiaomi.aicr.IDownloadCallback$Stub$Proxy`
- `com.xiaomi.aicr.IDownloadListener$Stub`
- `com.xiaomi.aicr.IDownloadListener$Stub$Proxy`
- `com.xiaomi.aicr.paintservice.IPaintService$Stub`
- `com.xiaomi.aicr.paintservice.IPaintService$Stub$Proxy`
- `com.xiaomi.aicr.paintservice.IPaintStatusCallback$Stub`
- `com.xiaomi.aicr.paintservice.IPaintStatusCallback$Stub$Proxy`
- `com.xiaomi.aicr.plugin.IImageSegmentService$Stub`
- `com.xiaomi.aicr.plugin.IImageSegmentService$Stub$Proxy`
- `com.xiaomi.aicr.plugin.IMIotAlgoService$Stub`
- `com.xiaomi.aicr.plugin.IMIotAlgoService$Stub$Proxy`
- `com.xiaomi.aicr.plugin.INerService$Stub`
- `com.xiaomi.aicr.plugin.INerService$Stub$Proxy`
- `com.xiaomi.aicr.plugin.IVisionService$Stub`
- `com.xiaomi.aicr.plugin.IVisionService$Stub$Proxy`
- `vendor.xiaomi.hardware.mtdservice.V1_0.IMTService$Stub`
- `vendor.xiaomi.hardware.mtdservice.V1_1.IMTService$Stub`
- `vendor.xiaomi.hardware.mtdservice.V1_1.IMTService$Stub$1`
- `vendor.xiaomi.hardware.mtdservice.V1_2.IMTService$Stub`
- `vendor.xiaomi.hardware.mtdservice.V1_2.IMTService$Stub$1`
- `vendor.xiaomi.hardware.mtdservice.V1_3.IMTService$Stub`
- `vendor.xiaomi.hardware.mtdservice.V1_3.IMTService$Stub$1`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `70` | **Services**: `39` | **Receivers**: `27` | **Providers**: `22`
- **Uses Permissions**: `100` | **Custom Permissions**: `17` | **Shared Libraries**: `12`

### Activities (`70`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.cloudservice.ui.MiCloudMainActivity` | `true` | `com.xiaomi.action.MICLOUD_MAIN`, `miui.intent.action.APP_SETTINGS`, `com.xiaomi.action.MICLOUD_INFO_SETTINGS` |
| `com.miui.cloudservice.ui.MiCloudManualActivity` | `true` | `com.xiaomi.action.MICLOUD_MANUAL_SYNC`, `android.intent.category.DEFAULT` |
| `com.miui.cloudservice.ui.SyncDataSettingsActivity` | `true` | `com.xiaomi.action.MICLOUD_SYNC_DATA_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.miui.cloudservice.ui.ProvisionSettingActivity` | `true` | — |
| `com.miui.cloudservice.keychain.ui.activity.E2EESettingActivity` | `true` | `com.xiaomi.action.MICLOUD_E2EE_SETTING`, `android.intent.category.DEFAULT` |
| `com.miui.cloudservice.keychain.ui.activity.DeviceVerificationActivity` | `implicit` | — |
| `com.miui.cloudservice.keychain.ui.activity.DeviceDetailActivity` | `false` | — |
| `com.miui.cloudservice.ui.FindDeviceSettingsActivity` | `true` | — |
| `com.miui.cloudservice.ui.deviceVerify.DeviceVerifyActivity` | `true` | — |
| `com.miui.cloudservice.ui.deviceVerify.DeviceSMSVerifyActivity` | `true` | — |
| `com.miui.cloudservice.ui.deviceVerify.DeviceVerifyDialogActivity` | `true` | — |
| `com.miui.cloudservice.ui.deviceVerify.DeviceVerifyTranslucentActivity` | `true` | — |
| `com.miui.cloudservice.finddevice.FindDeviceGuideActivity` | `true` | `com.xiaomi.action.MICLOUD_FIND_DEVICE_GUIDE`, `com.xiaomi.action.MICLOUD_FIND_DEVICE_VERIFY`, `android.intent.category.DEFAULT` |
| `com.miui.cloudservice.ui.MiCloudEntranceActivity` | `true` | `com.xiaomi.xmsf.action.MICLOUD_ENTRANCE`, `android.intent.category.DEFAULT` |
| `com.miui.cloudservice.ui.MiCloudSyncAlertActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.cloudservice.ui.StorageManageActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.miui.cloudservice.ui.MiCloudConfusionAlertActivity` | `implicit` | — |
| `com.miui.cloudservice.ui.MiCloudConfusionActivity` | `implicit` | — |
| `com.miui.cloudservice.ui.LicenseActivity` | `true` | `miui.intent.action.LICENSE_VIEW`, `android.intent.category.DEFAULT`, `android.intent.action.VIEW` |
| `com.miui.cloudservice.ui.MiCloudHybridActivity` | `true` | — |
| `com.miui.cloudservice.keychain.ui.activity.E2EEResultActivity` | `implicit` | — |
| `com.miui.cloudservice.keychain.ui.activity.SecurityKeyActivity` | `implicit` | — |
| `com.miui.cloudservice.keychain.ui.activity.RecoveryMethodActivity` | `implicit` | — |
| `com.miui.cloudservice.keychain.ui.activity.ExitAccountActivity` | `true` | `com.xiaomi.action.MICLOUD_EXIT_E2EE`, `android.intent.category.DEFAULT` |
| `com.miui.cloudservice.wxapi.WXEntryActivity` | `true` | `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE`, `android.intent.action.VIEW` |
| `com.miui.cloudservice.soundrecorder.CloudSettingsActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.cloudservice.ui.ActivateDeviceActivity` | `implicit` | — |
| `com.miui.cloudservice.contacts.ContactPickerActivity` | `implicit` | — |
| `com.miui.cloudservice.contacts.ContactCloudSettings` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.cloudservice.mms.MmsSyncSettingsActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.cloudservice.calllog.CallLogSyncSettingsActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.cloudservice.creation.CreationSyncSettingsActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.cloudservice.browser.BrowserSyncSettingsActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.cloudservice.keybag.activate.ActivateKeyBagActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.cloudservice.keybag.activate.MiCloudKeyBagInstallActivity` | `implicit` | — |
| `com.miui.cloudservice.keybag.autofill.AutoFillSyncSettingsActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.cloudservice.keybag.autofill.AutoFillSyncSettingsRouteActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.cloudservice.ui.MiCloudWipeDataConfirmActivity` | `true` | `com.xiaomi.action.MICLOUD_WIPE_DATA_CONFIRM`, `android.intent.category.DEFAULT` |
| `com.miui.cloudservice.lockScreen.LocalLockScreenActivity` | `false` | — |
| `com.miui.cloudservice.finddevice.FindDeviceFactoryCheckActivity` | `false` | — |
| `com.miui.cloudservice.ui.MiCloudFindDeviceStatusActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.cloudservice.finddevice.FindDevicePrivacyPolicyActivity` | `implicit` | — |
| `com.miui.cloudservice.finddevice.FindDevicePermissionDeclareActivity` | `implicit` | — |
| `com.miui.cloudservice.ui.GDPRLicenseActivity` | `true` | `android.intent.category.DEFAULT`, `android.intent.action.VIEW`, `android.intent.category.BROWSABLE` |
| `com.miui.cloudservice.ui.MiDriveAutoInstallActivity` | `implicit` | — |

*...and 25 additional activities omitted for brevity.*

### Services (`39`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.cloudservice.push.FcmPushMessageService` | `false` | — |
| `com.miui.cloudservice.upos.UPOService` | `true` | `com.xiaomi.action.ENABLE_UPOS_SERVICE` |
| `com.miui.cloudservice.stat.StatService` | `true` | — |
| `com.miui.cloudservice.finddevice.FindDeviceGuidePeriodicNotificationJob` | `false` | — |
| `com.miui.cloudservice.state.userinfo.PeriodicQueryCloudQuotaJobService` | `false` | — |
| `com.miui.cloudservice.state.userinfo.PeriodicQueryMemberInfoJobService` | `false` | — |
| `com.miui.cloudservice.state.userinfo.ImmediatelyQueryCloudQuotaJobService` | `false` | — |
| `com.miui.cloudservice.state.userinfo.ImmediatelyQueryMemberInfoJobService` | `false` | — |
| `com.miui.cloudservice.state.userinfo.PeriodicUploadSyncStatsJobService` | `false` | — |
| `com.miui.cloudservice.keybag.base.QueryKeyBagSupportJobService` | `false` | — |
| `com.miui.cloudservice.push.MicloudRegularSyncService` | `false` | — |
| `com.xiaomi.push.service.XMJobService` | `implicit` | — |
| `com.xiaomi.push.service.XMPushService` | `implicit` | — |
| `com.miui.cloudservice.securitypush.SecurityContextManager` | `true` | — |
| `com.miui.cloudservice.state.MiCloudSyncStateService` | `true` | `com.xiaomi.action.MICLOUD_SYNC_STATE` |
| `com.miui.cloudservice.notification.MiCloudSyncNotificationService` | `true` | — |
| `com.miui.cloudservice.privacy.PrivacyProvisionService` | `false` | — |
| `com.miui.cloudservice.dumplog.DumpCloudFileService` | `false` | — |
| `com.miui.cloudservice.alipay.provision.KeyStoreJobService` | `implicit` | — |
| `com.miui.cloudservice.sync.banner.BannerJobService` | `true` | — |
| `com.miui.cloudservice.cloudcontrol.InitialPrivacyCheckAndEnableSyncService` | `false` | — |
| `com.miui.cloudservice.push.MiCloudPushService` | `true` | — |
| `com.miui.cloudservice.sync.IntelligentSyncService` | `true` | — |
| `com.miui.cloudservice.cloudcontrol.FetchCloudConfigJobService` | `true` | — |
| `com.miui.cloudservice.privacy.FetchPrivacyPolicyJobService` | `implicit` | — |
| `com.miui.cloudservice.finddevice.FindDeviceMiServiceGuideNotificationJobService` | `implicit` | — |
| `com.miui.cloudservice.alipay.provision.PasspointService` | `true` | — |
| `com.miui.cloudservice.alipay.provision.HighPrecisePositionService` | `true` | — |
| `com.miui.cloudservice.cta.CTAStateCheckJobService` | `true` | — |
| `com.miui.cloudservice.keybag.binder.MiCloudKeyBagService` | `true` | — |
| `com.miui.cloudservice.stat.ReportAppSyncSwitchStatusJobService` | `implicit` | — |
| `com.miui.cloudservice.keybag.binder.KeyBagImportTAJobService` | `false` | — |
| `com.miui.cloudservice.lockScreen.PinUploadToCloudJobService` | `implicit` | — |
| `com.google.firebase.messaging.FirebaseMessagingService` | `false` | — |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `com.micloud.keychain.MiCloudKeyChainService` | `true` | `com.cloud.action.MICLOUD_KEYCHAIN` |
| `com.miui.micloudlockscreen.service.LockScreenUpdateService` | `true` | — |
| `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery` | `false` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService` | `false` | — |

### Broadcast Receivers (`27`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.cloudservice.stat.StatBroadcastReceiver` | `true` | `com.xiaomi.action.MICLOUD_STAT`, `android.intent.category.DEFAULT` |
| `com.miui.cloudservice.push.AlarmReceiver` | `true` | — |
| `com.miui.cloudservice.sync.BootCompletedReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `com.xiaomi.accountsdk.activate.ActivateStatusReceiver` | `true` | `com.xiaomi.action.ACTIVATE_STATUS_CHANGED`, `com.xiaomi.action.MICLOUD_SIM_STATE_CHANGED` |
| `com.miui.cloudservice.sync.LocaleChangedReceiver` | `true` | `android.intent.action.LOCALE_CHANGED`, `android.intent.category.DEFAULT` |
| `com.miui.cloudservice.sync.DataInTransferReceiver` | `true` | `com.xiaomi.action.DATA_IN_TRANSFER`, `android.intent.category.DEFAULT` |
| `com.miui.cloudservice.sync.AccountChangedReceiver` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.cloudservice.finddevice.FindDeviceGuideNotificationReceiver` | `true` | `miui.com.xiaomi.finddevice.action.LAST_STATUS_CHANGED` |
| `com.miui.cloudservice.finddevice.FindDeviceGuideNotifcationProvisionCompleteReceiver` | `true` | `miui.android.provision.action.PROVISION_COMPLETE` |
| `com.miui.cloudservice.keybag.receiver.KeyBagErrorReceiver` | `true` | — |
| `com.xiaomi.push.service.receivers.PingReceiver` | `implicit` | — |
| `com.miui.cloudservice.CloudActivateResultReceiver` | `true` | — |
| `com.miui.cloudservice.notification.MiCloudSyncNotificationService$ScheduleSyncNotificationBroadcastReceiver` | `false` | — |
| `com.miui.cloudservice.finddevice.FindDeviceFactoryCheckReceiver` | `true` | — |
| `com.miui.cloudservice.privacy.PrivacyDeniedReceiver` | `true` | `com.xiaomi.action.PRIVACY_DENIED` |
| `com.miui.cloudservice.stat.StatReceiver` | `true` | `com.miui.cloudservice.action.RECEIVE_NET_STAT_PARAM` |
| `com.miui.cloudservice.dumplog.DumpCloudFileReceiver` | `true` | — |
| `com.miui.cloudservice.alipay.provision.EventReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `com.miui.cloudservice.sync.RequestQueryMemberStatusReceiver` | `true` | `com.miui.cloudservice.action.QUERY_MEMBER_STATUS` |
| `com.miui.cloudservice.notification.MiCloudStatDeleteIntentReceiver` | `implicit` | — |
| `com.miui.cloudservice.ProvisionCompletedReceiver` | `true` | `android.provision.action.PROVISION_COMPLETE` |
| `com.miui.cloudservice.push.PushReceiver` | `true` | — |
| `com.miui.cloudservice.state.userinfo.CloudSpaceFullCheckReceiver` | `true` | — |
| `com.miui.cloudservice.servicetermination.GalleryServiceTerminationReceiver` | `true` | — |
| `com.miui.cloudservice.keybag.receiver.KeyBagBootCompletedReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `com.google.firebase.iid.FirebaseInstanceIdReceiver` | `true` | `com.google.android.c2dm.intent.RECEIVE` |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |

### Content Providers (`22`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.cloudservice.provider.LazyFileProvider` | `false` | — |
| `androidx.core.content.FileProvider` | `false` | — |
| `androidx.core.content.FileProvider` | `false` | — |
| `com.miui.cloudservice.provider.LogoutPageProvider` | `true` | `com.xiaomi.account.action.LOGOUT_PAGE_PROVIDER` |
| `com.miui.cloudservice.provider.LoginPageProvider` | `true` | `com.xiaomi.account.action.LOGIN_PAGE_PROVIDER` |
| `com.miui.cloudservice.provider.CTAStateCheckProvider` | `true` | `com.miui.browser.action.CTA_CHECK_PROVIDER` |
| `com.miui.cloudservice.provider.GalleryProxySecurityDeviceCredentialProvider` | `true` | — |
| `com.miui.cloudservice.provider.MasterAppKeyProvider` | `true` | — |
| `com.miui.cloudservice.push.SyncTagCacheProvider` | `true` | — |
| `com.miui.cloudservice.sync.SyncSettingStatusProvider` | `true` | — |
| `com.miui.cloudservice.provider.MiCloudProvider` | `true` | — |
| `com.miui.cloudservice.provider.MiCloudMemberInfoProvider` | `true` | — |
| `com.miui.cloudservice.provider.FindDeviceLocateMarkProvider` | `true` | — |
| `com.miui.cloudservice.provider.SettingsSnackBarProvider` | `true` | `miui.intent.action.SETTINGS_NOTIFICATION_PROVIDER` |
| `com.miui.cloudservice.stat.StatProvider` | `true` | — |
| `com.miui.cloudservice.provider.SettingsSearchProvider` | `true` | `miui.intent.action.SETTINGS_SEARCH_PROVIDER` |
| `com.miui.cloudservice.sync.SyncLogProvider` | `true` | — |
| `miui.cloud.common.DumpFileProvider` | `true` | `com.miui.action.ACTION_DUMP_CLOUD_FILE`, `com.miui.core.intent.ACTION_DUMP_APP_LOG` |
| `com.miui.cloudservice.hybrid.HybridTokenProvider` | `true` | — |
| `com.miui.cloudservice.provider.AccountLoginPostStartPagesInfoProvider` | `true` | `com.xiaomi.account.action.LOGIN_PAGE_PROVIDER` |
| `com.miui.bugreport.logprovider.DumpLogProvider` | `true` | `com.miui.bugreport.intent.ACTION_DUMP_CACHED_LOG` |
| `com.google.firebase.provider.FirebaseInitProvider` | `false` | — |

### Custom Permissions Declared

- `com.google.firebase.messaging.default_notification_icon`
- `com.miui.cloudserive.permission.USE_KEYCHAIN`
- `com.miui.cloudservice.CloudApp`
- `com.miui.cloudservice.lockScreen.permission.LOCKSCREEN_UPDATE_SERVICE`
- `com.miui.cloudservice.permission.MICLOUD_STATUS_SERVICE`
- `com.miui.cloudservice.permission.PROVISION_ACCESS_SYNC_STATUS`
- `com.miui.cloudservice.permission.RECEIVING_STATS`
- `com.xiaomi.aicr`
- `com.xiaomi.permission.MICLOUD_STATUS_INFO_CHANGED`
- `com.xiaomi.permission.SYNC_TAG_DATA`
- `com.xiaomi.permission.TOGGLE_FIND_DEVICE`
- `com.xiaomi.permission.USE_KEYBAG`
- `firebase_analytics_collection_enabled`
- `firebase_messaging_auto_init_enabled`
- `miui.cloud.cloudserive.permission.SECURITY_DEVICE_CREDENTIAL`
- `miui.cloud.finddevice.AccessFindDevice`
- `miui.cloud.finddevice.ManageFindDevice`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `animation`
- `com.miui.bugreport.LOG_DIR`
- `com.miui.system`
- `devicebaseinfo`
- `dynamicoverscroller`
- `folme`
- `micloud-sdk`
- `miui.screenInnerOrientation`
- `miui.supportAppContinuity`
- `org.apache.http.legacy`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.ifaa`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.pay.fido`
- `persist.sys.support_view_smoothcorner`
- `persist.vendor.sys.pay.fido`
- `persist.vendor.sys.pay.fido2`
- `persist.vendor.sys.pay.fido2key`
- `persist.vendor.sys.pay.fido2pass`
- `persist.vendor.sys.pay.fido2passkey`
- `persist.vendor.sys.pay.ifaa`
- `persist.vendor.sys.pay.widevine`
- `ro.miui.cust_variant`
- `ro.miui.customized.region`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.notch`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.miui.xms.version`
- `ro.product.cpu.abilist`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.vendor.display.dynamic_refresh_rate`
- `ro.vendor.gnss.edgnss.downloadQxwzAk`
- `ro.vendor.net.enable_passpoint_r1`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/synceddata`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/unsynceddata`
- `content://com.android.soundrecorder.cloudservices`
- `content://com.lbe.security.miui.autostartmgr`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.browser.global`
- `content://com.miui.cloudbackup/cloud_backup_info`
- `content://com.miui.cloudservice.hybrid.HybridTokenProvider`
- `content://com.miui.gallery.cloud.provider/uploadState`
- `content://com.miui.gallery.open_api/backup_strategy`
- `content://com.miui.gallery.open_api/check_cta`
- `content://com.miui.home.launcher.settings/favorites`
- `content://com.miui.micloud`
- `content://com.miui.micloud/sync_result`
- `content://com.miui.notes.cloudservices`
- `content://com.miui.privacycomputing.provider.mlkitprovider`
- `content://com.vivo.vms.IdProvider/IdentifierId/OAID`
- `content://com.xiaomi.account.provider.AccountDataProvider`
- `content://com.xiaomi.cloud.cloudidprovider`
- `content://miui.phrase/phrase/synced`
- `content://miui.phrase/phrase/unsynced`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.AIRPLANE_MODE`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.DEVICE_ID_READY`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.MAIN`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEARCH`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`
- `com.miui.action.ACTION_DUMP_CLOUD_FILE`
- `com.miui.cloudbackup.action.update`
- `com.miui.cloudservice.action.QUERY_MEMBER_STATUS`
- `com.miui.cloudservice.action.RECEIVE_NET_STAT_PARAM`
- `com.miui.cloudservice.action.USER_LEVEL_DETAIL`
- `com.miui.creation.action.HOME`
- `com.miui.gallery.intent.action.CLOUD_VIEW`
- `com.xiaomi.account.action.BIND_SECURITY_DEVICE_CREDENTIAL`
- `com.xiaomi.account.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `com.xiaomi.account.action.BIND_XIAOMI_UDEVID_SERVICE`

