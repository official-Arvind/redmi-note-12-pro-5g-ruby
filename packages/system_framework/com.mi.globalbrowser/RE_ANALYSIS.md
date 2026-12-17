# Deep Reverse Engineering Analysis: `com.mi.globalbrowser`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.mi.globalbrowser` |
| **Label** | `Mi Browser` |
| **APK Path** | `/product/priv-app/MIBrowserGlobal_builtin_before_2021/MIBrowserGlobal_builtin_before_2021.apk` |
| **APK Size** | `184.65 MB` (`193,618,383` bytes) |
| **SHA-256** | `bb730643922a9ce7a157655bc48dea803348270494eb870f3c471a915b3ec7b4` |
| **Version** | `14.39.0.3-gn` (code `202508010`) |
| **SDK** | min `N/A` / target `35` |
| **Native ABIs** | `arm64-v8a` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `11`
- **Total Classes**: `70,151` | **Methods**: `464,896` | **Fields**: `663,229` | **Strings**: `592,806`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.gms` | `8480` |
| `(default)` | `5613` |
| `com.yandex.mobile.ads` | `5044` |
| `com.zeus.gmc.sdk` | `3146` |
| `com.yandex.div2` | `3091` |
| `com.miui.org.chromium` | `2605` |
| `com.miui.com.google` | `2285` |
| `com.bytedance.sdk.openadsdk` | `1865` |
| `io.appmetrica.analytics.impl` | `1304` |
| `com.google.android.exoplayer2` | `1286` |
| `com.yandex.div.core` | `1119` |
| `com.android.browser.newhome` | `1077` |
| `com.google.android.material` | `825` |
| `io.reactivex.internal.operators` | `756` |
| `com.bytedance.sdk.component` | `716` |
| `com.google.common.collect` | `665` |
| `androidx.datastore.preferences.protobuf` | `523` |
| `com.bykv.vk.openvk` | `488` |
| `com.my.target` | `486` |
| `com.android.browser` | `470` |
| `com.bumptech.glide.load` | `393` |
| `com.yandex.div.evaluable` | `383` |
| `com.google.firebase.crashlytics` | `343` |
| `com.yandex.div.internal` | `318` |
| `kotlinx.coroutines.flow` | `277` |
| `com.google.android.datatransport` | `265` |
| `androidx.appcompat.widget` | `260` |
| `com.android.browser.tab` | `256` |
| `com.iab.omid.library` | `248` |
| `com.bytedance.adsdk.lottie` | `237` |
| `gamesdk` | `233` |
| `com.miui.com.android` | `232` |
| `com.miui.androidx.core` | `227` |
| `androidx.recyclerview.widget` | `216` |
| `androidx.core.app` | `210` |

### AIDL / Binder IPC Stubs

- `aidl.com.game.insweb.IGameInstantWebService$Stub`
- `aidl.com.game.insweb.IGameInstantWebService$Stub$Proxy`
- `android.support.customtabs.ICustomTabsCallback$Stub`
- `android.support.customtabs.ICustomTabsCallback$Stub$Proxy`
- `android.support.customtabs.ICustomTabsService$Stub`
- `android.support.customtabs.ICustomTabsService$Stub$Proxy`
- `android.support.customtabs.IEngagementSignalsCallback$Stub`
- `android.support.customtabs.IEngagementSignalsCallback$Stub$Proxy`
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
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `android.support.v4.os.IResultReceiver2$Stub`
- `android.support.v4.os.IResultReceiver2$Stub$Proxy`
- `android.widget.directwriting.IDirectWritingService$Stub`
- `android.widget.directwriting.IDirectWritingService$Stub$Proxy`
- `android.widget.directwriting.IDirectWritingServiceCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationService$Stub`
- `androidx.room.IMultiInstanceInvalidationService$Stub$Proxy`
- `androidx.work.multiprocess.IListenableWorkerImpl$Stub`
- `androidx.work.multiprocess.IListenableWorkerImpl$Stub$Proxy`
- `androidx.work.multiprocess.IWorkManagerImpl$Stub`
- `androidx.work.multiprocess.IWorkManagerImpl$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `159` | **Services**: `23` | **Receivers**: `16` | **Providers**: `17`
- **Uses Permissions**: `106` | **Custom Permissions**: `4` | **Shared Libraries**: `8`

### Activities (`159`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.browser.BrowserActivity` | `true` | — |
| `com.mi.globalbrowser.Main_icon_18` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.mi.globalbrowser.Main_icon_17` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.mi.globalbrowser.Main_icon_16` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.mi.globalbrowser.Main_icon_15` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.mi.globalbrowser.Main_icon_14` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.mi.globalbrowser.Main_icon_13` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.mi.globalbrowser.Main_icon_12` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.mi.globalbrowser.Main_icon_11` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.mi.globalbrowser.Main_icon_10` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.mi.globalbrowser.Main_icon_9` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.mi.globalbrowser.Main_icon_8` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.mi.globalbrowser.Main_icon_7` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.mi.globalbrowser.Main_icon_6` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.mi.globalbrowser.Main_icon_5` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.mi.globalbrowser.Main_icon_4` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.mi.globalbrowser.Main_icon_3` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.mi.globalbrowser.Main_icon_2` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.mi.globalbrowser.Main_icon_1` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.mi.globalbrowser.Main` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.android.browser.guide.UserGuideActivity` | `false` | — |
| `com.android.browser.BrowserSettingsActivity` | `true` | `miui.intent.action.APP_SETTINGS`, `android.intent.action.MANAGE_NETWORK_USAGE`, `android.intent.category.DEFAULT` |
| `com.android.browser.BookmarkSearchActivity` | `true` | `android.intent.action.SEARCH`, `android.intent.category.DEFAULT` |
| `com.android.browser.readmode.ReadModeActivity` | `false` | — |
| `com.android.browser.aisummery.SmartSummaryActivity` | `false` | — |
| `com.android.browser.readmode.ReadModeDispatchActivity` | `true` | — |
| `com.android.browser.BookmarkContentActivity` | `false` | — |
| `com.android.browser.BookmarkAndHistoryActivity` | `false` | — |
| `com.android.browser.FragmentContainerActivity` | `false` | — |
| `com.android.browser.AddQuickLinkMoreActivity` | `false` | — |
| `com.android.browser.SimpleMoreActivity` | `false` | — |
| `com.android.browser.AddQuickLinkOrBookmarkActivity` | `false` | — |
| `com.android.browser.qrcode.QRCodeActivity` | `false` | — |
| `com.android.browser.FilePicker` | `false` | — |
| `com.android.browser.notificationcard.CleanTrashActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.browser.MiSchemeDispatcherActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.android.browser.webapps.WebAppDispatcherActivity` | `true` | `android.intent.category.DEFAULT`, `android.intent.action.VIEW`, `android.intent.category.BROWSABLE` |
| `com.android.browser.webapps.app.WebApps$App0` | `false` | — |
| `com.android.browser.webapps.app.WebApps$App1` | `false` | — |
| `com.android.browser.webapps.app.WebApps$App2` | `false` | — |
| `com.android.browser.webapps.app.WebApps$App3` | `false` | — |
| `com.android.browser.webapps.app.WebApps$App4` | `false` | — |
| `com.android.browser.NativeGameCenterActivity` | `true` | `android.intent.category.DEFAULT`, `android.intent.action.VIEW`, `android.intent.category.BROWSABLE` |
| `com.android.browser.InsideGameCenterActivity` | `implicit` | — |
| `com.android.browser.GameVideoNFActivity` | `false` | — |

*...and 114 additional activities omitted for brevity.*

### Services (`23`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `miui.browser.cloud.BrowserSyncService` | `true` | — |
| `com.android.browser.backup.BrowserBackupService` | `true` | `miui.action.CLOUD_BACKUP_SETTINGS`, `miui.action.CLOUD_RESTORE_SETTINGS` |
| `com.android.browser.developmode.CommandService` | `true` | — |
| `com.android.browser.customtabs.CustomTabsConnectionService` | `true` | `com.mi.browser.customtabs.action.CustomTabsService` |
| `com.android.browser.download.DownloadHandler$DownloadService` | `true` | — |
| `com.xiaomi.dist.handoff.sdk.HandoffClientService` | `true` | `com.xiaomi.dist.intent.action.HANDOFF_CLIENT` |
| `miui.browser.download2.DownloadService` | `false` | — |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `com.google.firebase.messaging.FirebaseMessagingService` | `false` | — |
| `com.mict.instantweb.service.CustomTabsConnectionService` | `false` | `com.mi.browser.customtabs.action.CustomTabsService` |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `com.google.android.gms.ads.AdService` | `false` | — |
| `androidx.work.impl.background.systemalarm.SystemAlarmService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementJobService` | `false` | — |
| `com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService` | `implicit` | — |
| `io.appmetrica.analytics.internal.AppMetricaService` | `false` | `android.intent.category.DEFAULT` |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService` | `false` | — |
| `com.miui.org.chromium.content.app.SandboxedProcessService0` | `true` | — |
| `com.miui.zeus.monitor.crash.CrashMonitorService` | `false` | — |

### Broadcast Receivers (`16`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.browser.widget.ShortcurtsWidget` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE` |
| `com.android.browser.widget.DeskTopWidget` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE` |
| `com.android.browser.MiAccountsChangedReceiver` | `true` | `android.intent.category.DEFAULT` |
| `com.mig.play.game.shortcut.ShortcutReceiver` | `false` | — |
| `com.google.firebase.iid.FirebaseInstanceIdReceiver` | `true` | `com.google.android.c2dm.intent.RECEIVE` |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` | `false` | `android.intent.action.ACTION_POWER_CONNECTED`, `android.intent.action.ACTION_POWER_DISCONNECTED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` | `false` | `android.intent.action.BATTERY_OKAY`, `android.intent.action.BATTERY_LOW` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` | `false` | `android.intent.action.DEVICE_STORAGE_LOW`, `android.intent.action.DEVICE_STORAGE_OK` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` | `false` | — |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |
| `com.google.android.gms.measurement.AppMeasurementReceiver` | `false` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |

### Content Providers (`17`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.browser.provider.BrowserProvider2` | `true` | — |
| `com.android.browser.search.SearchEngineContentProvider` | `true` | — |
| `com.android.browser.provider.SnapshotProvider` | `false` | — |
| `com.android.browser.provider.QuicklinksContentProvider` | `false` | — |
| `androidx.core.content.FileProvider` | `false` | — |
| `com.android.browser.webapps.db.WebappsContentProvider` | `false` | — |
| `com.android.browser.data.provider.NewsFlowProvider` | `false` | — |
| `com.android.browser.data.provider.GameCenterProvider` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.android.fileexplorer.provider.FileContentProvider` | `false` | — |
| `com.android.fileexplorer.provider.FileExplorerFileProvider` | `false` | — |
| `com.yandex.mobile.ads.features.debugpanel.data.local.DebugPanelFileProvider` | `false` | — |
| `com.google.android.gms.ads.MobileAdsInitProvider` | `false` | — |
| `com.my.target.common.MyTargetContentProvider` | `false` | — |
| `com.facebook.ads.AudienceNetworkContentProvider` | `false` | — |
| `com.xiaomi.miglobaladsdk.SdkInitProvider` | `false` | — |
| `io.appmetrica.analytics.internal.PreloadInfoContentProvider` | `true` | — |

### Custom Permissions Declared

- `com.mi.globalbrowser.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.mi.globalbrowser.permission.CHILD_SERVICE`
- `com.mi.globalbrowser.permission.DOWNLOAD_SERVICE`
- `com.mi.globalbrowser.permission.WRITE_PROVIDER`

### Shared & Native Library Dependencies

- `android.ext.adservices`
- `android.view.PROPERTY_MIUI_SMOOTH_CORNER_ENABLED`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `com.android.qualcomm.modemwarmup`
- `micloud-sdk`
- `miui.supportFlipFullScreen`
- `org.apache.http.legacy`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.advanced_visual_release`
- `persist.sys.background_blur_status_default`
- `persist.sys.background_blur_supported`
- `persist.sys.background_blur_version`
- `persist.sys.carrier.name`
- `persist.sys.cota.carrier`
- `persist.sys.country`
- `persist.sys.language`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui.region`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.secondary_builtin_display_id`
- `persist.sys.support_super_clipboard`
- `persist.sys.support_view_smoothcorner`
- `ro.miui.build.region`
- `ro.miui.cta`
- `ro.miui.cust_device`
- `ro.miui.cust_variant`
- `ro.miui.customized.region`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.internal.storage`
- `ro.miui.notch`
- `ro.miui.product.home`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.brand`
- `ro.product.device`
- `ro.product.first_api_level`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.product.model`
- `ro.vendor.display.dynamic_refresh_rate`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/devices/system/cpu/`
- `/sys/devices/system/cpu/cpu`
- `/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq`
- `/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_min_freq`
- `/sys/devices/system/cpu/possible`
- `/sys/devices/system/cpu/present`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/synceddata`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/unsynceddata`
- `content://com.android.browser.searchengine.global/searchengine`
- `content://com.android.browser.snapshots.global`
- `content://com.android.thememanager.icon`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.google.settings/partner`
- `content://com.huawei.appmarket.commondata/item/5`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.analytics.OneTrackProvider/monitorConfig`
- `content://com.miui.analytics.OneTrackProvider/traceId`
- `content://com.miui.browser`
- `content://com.miui.browser.adblock/`
- `content://com.miui.browser.global`
- `content://com.miui.browser.newsflow`
- `content://com.miui.browser.privatefile`
- `content://com.miui.browser.quicklinks`
- `content://com.miui.browser.quicklinks.global`
- `content://com.miui.browser.sharedpreferences`
- `content://com.miui.cloudservice.StatProvider/open_sync_phone_state`
- `content://com.miui.cloudservice.StatProvider/open_sync_result`
- `content://com.miui.cloudservice.StatProvider/open_sync_time_consume`
- `content://com.miui.cloudservice.SyncTagCacheProvider`
- `content://com.miui.cloudservice.sync.SyncLogProvider`
- `content://com.miui.gallery.open_api`
- `content://com.miui.micloud/status_info`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.APPLICATION_RESTRICTIONS_CHANGED`
- `android.intent.action.AUTO_REVOKE_PERMISSIONS`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `android.intent.action.CHOOSER`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.CONFIGURATION_CHANGED`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.CREATE_REMINDER`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DIAL`
- `android.intent.action.EDIT`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.HEADSET_PLUG`
- `android.intent.action.INSERT`
- `android.intent.action.INSERT_OR_EDIT`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_BAD_REMOVAL`
- `android.intent.action.MEDIA_BUTTON`
- `android.intent.action.MEDIA_EJECT`
- `android.intent.action.MEDIA_MOUNTED`
- `android.intent.action.MEDIA_REMOVED`
- `android.intent.action.MEDIA_SCANNER_SCAN_FILE`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`22`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libapminsighta.so` | `106.4 KB` |
| `lib/arm64-v8a/libapminsightb.so` | `106.8 KB` |
| `lib/arm64-v8a/libbuffer_pg.so` | `9.8 KB` |
| `lib/arm64-v8a/libcrashlytics-common.so` | `844.4 KB` |
| `lib/arm64-v8a/libcrashlytics-handler.so` | `216.9 KB` |
| `lib/arm64-v8a/libcrashlytics-trampoline.so` | `9.0 KB` |
| `lib/arm64-v8a/libcrashlytics.so` | `226.5 KB` |
| `lib/arm64-v8a/libdatastore_shared_counter.so` | `6.9 KB` |
| `lib/arm64-v8a/libfile_lock_pg.so` | `9.8 KB` |
| `lib/arm64-v8a/libglide-webp.so` | `438.3 KB` |
| `lib/arm64-v8a/libmiui_chromium.so` | `124.16 MB` |
| `lib/arm64-v8a/libmiui_chromium_support-21.so` | `9.6 KB` |
| `lib/arm64-v8a/libmiui_chromium_support-22.so` | `9.6 KB` |
| `lib/arm64-v8a/libmiui_chromium_support-23.so` | `13.8 KB` |
| `lib/arm64-v8a/libmiui_chromium_support-24.so` | `10.1 KB` |
| `lib/arm64-v8a/libmiui_chromium_support-25.so` | `10.1 KB` |
| `lib/arm64-v8a/libmiui_chromium_support-26.so` | `233.2 KB` |
| `lib/arm64-v8a/libmiui_crashpad_handler.so` | `1.11 MB` |
| `lib/arm64-v8a/libnms.so` | `259.8 KB` |
| `lib/arm64-v8a/libpglarmor.so` | `54.2 KB` |
| `lib/arm64-v8a/libpl_droidsonroids_gif.so` | `42.0 KB` |
| `lib/arm64-v8a/libtobEmbedPagEncrypt.so` | `8.0 KB` |

### Bundled Assets (`93` total, top 40 shown)

- `assets/app_icon/com.android.providers.downloads.ui.webp` (`2.4 KB`)
- `assets/app_icon/com.facebook.katana.webp` (`0.5 KB`)
- `assets/app_icon/com.google.android.youtube.webp` (`0.7 KB`)
- `assets/app_icon/com.twitter.android.webp` (`1.2 KB`)
- `assets/app_icon/com.whatsapp.webp` (`2.0 KB`)
- `assets/app_icon/com.xlredapple.bluetooth.webp` (`2.7 KB`)
- `assets/app_icon/com.xlredapple.camera.webp` (`1.3 KB`)
- `assets/app_icon/com.xlredapple.downloadedrom.webp` (`1.4 KB`)
- `assets/app_icon/com.xlredapple.favorite.webp` (`1.5 KB`)
- `assets/app_icon/com.xlredapple.miui.webp` (`1.5 KB`)
- `assets/app_icon/com.xlredapple.miuimusic.webp` (`1.3 KB`)
- `assets/app_icon/com.xlredapple.miuiringtone.webp` (`1.4 KB`)
- `assets/app_icon/com.xlredapple.miuiwallpaper.webp` (`1.2 KB`)
- `assets/app_icon/com.xlredapple.router.webp` (`1.3 KB`)
- `assets/app_icon/com.xlredapple.screenshot.webp` (`1.4 KB`)
- `assets/app_icon/com.xlredapple.usb.webp` (`1.3 KB`)
- `assets/audience_network.dex` (`3.62 MB`)
- `assets/chrome_100_percent.pak` (`36.7 KB`)
- `assets/databases/parse.db` (`88.0 KB`)
- `assets/databases/scan.db` (`60.0 KB`)
- `assets/default-style-config.txt` (`1.3 KB`)
- `assets/dexopt/baseline.prof` (`6.1 KB`)
- `assets/dexopt/baseline.profm` (`0.5 KB`)
- `assets/dic` (`5.4 KB`)
- `assets/facebook/facebook_config.json` (`1.1 KB`)
- `assets/fastsearch/Bing.png` (`1.6 KB`)
- `assets/fastsearch/GooglePlay.png` (`2.2 KB`)
- `assets/fastsearch/Yahoo.png` (`1.8 KB`)
- `assets/fastsearch/Youtube.png` (`0.7 KB`)
- `assets/fastsearch/fastsearch.json` (`0.6 KB`)
- `assets/feed/vk_iframe_player_js.html` (`0.7 KB`)
- `assets/feed/youtube_iframe_player_js.html` (`3.6 KB`)
- `assets/feed/youtube_instructions_67.json` (`105.1 KB`)
- `assets/fonts/misymbol_vf.ttf` (`113.5 KB`)
- `assets/images/img_0.png` (`63.8 KB`)
- `assets/js_receiver.js` (`2.8 KB`)
- `assets/lottie/images/img_0.png` (`130.5 KB`)
- `assets/lottie/set_as_default_browser.json` (`41.3 KB`)
- `assets/lottie/shield_blink.zip` (`7.0 KB`)
- `assets/lottie/video_loading.json` (`7.7 KB`)

