# Deep Reverse Engineering Analysis: `com.mi.android.globalFileexplorer`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.mi.android.globalFileexplorer` |
| **Label** | `File Manager` |
| **APK Path** | `/product/app/MIUIFileExplorerGlobal/MIUIFileExplorerGlobal.apk` |
| **APK Size** | `29.69 MB` (`31,129,952` bytes) |
| **SHA-256** | `af0211c7909657e6e36b72bc1b94e9aa3f3ecc705641d10b0d463db7248cdbd7` |
| **Version** | `V1-240037` (code `20240037`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `5`
- **Total Classes**: `34,729` | **Methods**: `219,914` | **Fields**: `283,554` | **Strings**: `239,670`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.gms` | `7643` |
| `com.yandex.mobile.ads` | `3814` |
| `com.yandex.div2` | `2070` |
| `com.yandex.metrica.impl` | `1958` |
| `com.yandex.div.core` | `987` |
| `com.zeus.gmc.sdk` | `836` |
| `com.google.android.material` | `668` |
| `com.bumptech.glide.load` | `396` |
| `com.android.fileexplorer.view` | `380` |
| `com.android.fileexplorer.fragment` | `291` |
| `com.google.firebase.crashlytics` | `287` |
| `com.google.android.datatransport` | `269` |
| `com.android.fileexplorer.mirror` | `263` |
| `androidx.appcompat.widget` | `202` |
| `com.miui.maml.elements` | `194` |
| `com.yandex.div.evaluable` | `191` |
| `com.android.fileexplorer.adapter` | `190` |
| `com.android.fileexplorer.util` | `170` |
| `org.jaudiotagger.tag.id3` | `168` |
| `com.miui.maml` | `165` |
| `com.micloud.midrive.session` | `140` |
| `androidx.recyclerview.widget` | `138` |
| `com.google.gson.internal` | `138` |
| `org.jacoco.core.internal` | `122` |
| `androidx.fragment.app` | `120` |
| `com.android.fileexplorer.model` | `112` |
| `com.yandex.div.json` | `111` |
| `com.xiaomi.miglobaladsdk.nativead` | `108` |
| `miuix.preference` | `107` |
| `androidx.preference` | `106` |
| `jcifs.smb` | `103` |
| `miuix.navigator` | `102` |
| `q0` | `101` |
| `miuix.appcompat.internal.app` | `101` |
| `com.android.fileexplorer.activity` | `99` |

### AIDL / Binder IPC Stubs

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
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `android.support.v4.os.IResultReceiver2$Stub`
- `android.support.v4.os.IResultReceiver2$Stub$Proxy`
- `com.android.fileexplorer.service.IDirParse$Stub`
- `com.android.fileexplorer.service.IDirParse$Stub$Proxy`
- `com.android.fileexplorer.service.IInitCallback$Stub`
- `com.android.fileexplorer.service.IInitCallback$Stub$Proxy`
- `com.android.fileexplorer.service.IQueryCallBack$Stub`
- `com.android.fileexplorer.service.IQueryCallBack$Stub$Proxy`
- `com.android.fileexplorer.service.IRecentManager$Stub`
- `com.android.fileexplorer.service.IRecentManager$Stub$Proxy`
- `com.android.fileexplorer.service.IThumbnailCallback$Stub`
- `com.android.fileexplorer.service.IThumbnailCallback$Stub$Proxy`
- `com.cleanmaster.sdk.IAdDirCallback$Stub`
- `com.cleanmaster.sdk.IAdDirCallback$Stub$Proxy`
- `com.cleanmaster.sdk.IAppPrivacyCallback$Stub`
- `com.cleanmaster.sdk.IAppPrivacyCallback$Stub$Proxy`
- `com.cleanmaster.sdk.IBrowserPrivacyCallback$Stub`
- `com.cleanmaster.sdk.IBrowserPrivacyCallback$Stub$Proxy`
- `com.cleanmaster.sdk.ICacheCallback$Stub`
- `com.cleanmaster.sdk.ICacheCallback$Stub$Proxy`
- `com.cleanmaster.sdk.ICallPrivacyCallback$Stub`
- `com.cleanmaster.sdk.ICallPrivacyCallback$Stub$Proxy`
- `com.cleanmaster.sdk.ICmSdkUpdateCallback$Stub`
- `com.cleanmaster.sdk.ICmSdkUpdateCallback$Stub$Proxy`
- `com.cleanmaster.sdk.IHistoryPrivacyCallback$Stub`
- `com.cleanmaster.sdk.IHistoryPrivacyCallback$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `42` | **Services**: `24` | **Receivers**: `15` | **Providers**: `14`
- **Uses Permissions**: `77` | **Custom Permissions**: `4` | **Shared Libraries**: `6`

### Activities (`42`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.fileexplorer.activity.ProfessionalFileActivity` | `false` | — |
| `com.android.fileexplorer.activity.PermissionPreferenceActivity` | `true` | — |
| `com.android.fileexplorer.FileExplorerTabActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.android.fileexplorer.MyAiActionActivity` | `true` | `hyperos.action.AIACTION_ACTIVITY`, `android.intent.category.DEFAULT` |
| `com.android.fileexplorer.MainActivity` | `true` | — |
| `com.android.fileexplorer.mirror.MirrorFileExplorerTabActivity` | `true` | `miui.intent.action.OUTBOUND_APP`, `android.intent.category.DEFAULT`, `miui.intent.category.OUTBOUND_APP` |
| `com.android.fileexplorer.activity.FileActivity` | `true` | `android.intent.action.PICK`, `android.intent.category.DEFAULT`, `android.intent.action.MEDIA_MOUNTED` |
| `com.android.fileexplorer.activity.ExtractFileActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.android.fileexplorer.activity.FileCategoryActivity` | `true` | `miui.intent.action.PICK_INSTALLED_APPS`, `android.intent.category.OPENABLE`, `android.intent.category.DEFAULT` |
| `com.android.fileexplorer.activity.PickFileActivity` | `true` | `android.intent.action.PICK`, `android.intent.category.DEFAULT`, `android.intent.category.OPENABLE` |
| `com.android.fileexplorer.activity.PickPdfActivity` | `true` | `android.intent.action.PICK`, `android.intent.action.GET_CONTENT`, `android.intent.category.DEFAULT` |
| `com.android.fileexplorer.activity.PickAudioActivity` | `true` | `android.intent.action.PICK`, `android.intent.action.GET_CONTENT`, `android.intent.category.DEFAULT` |
| `com.android.fileexplorer.activity.PickVideoActivity` | `true` | `android.intent.action.PICK`, `android.intent.action.GET_CONTENT`, `android.intent.category.DEFAULT` |
| `com.android.fileexplorer.activity.PickImageActivity` | `true` | `miui.intent.action.PICK_MULTIPLE`, `android.intent.category.OPENABLE`, `android.intent.category.DEFAULT` |
| `com.android.fileexplorer.activity.WidgetChooseActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.android.fileexplorer.activity.PadWidgetChooseActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.android.fileexplorer.activity.ServerControlActivity` | `implicit` | — |
| `com.android.fileexplorer.activity.ServerControlPreference` | `implicit` | — |
| `com.android.fileexplorer.activity.AppTagActivity` | `true` | — |
| `com.android.fileexplorer.activity.SearchDetailActivity` | `implicit` | — |
| `com.android.fileexplorer.activity.PrivateFolderActivity` | `true` | — |
| `com.android.fileexplorer.activity.StorageInfoActivity` | `implicit` | — |
| `com.android.fileexplorer.activity.ViewLargeActivity` | `implicit` | — |
| `com.android.fileexplorer.activity.ImagePreviewActivity` | `implicit` | — |
| `com.android.fileexplorer.view.crop.CropImageActivity` | `implicit` | — |
| `com.android.fileexplorer.activity.SettingActivity` | `implicit` | — |
| `com.android.fileexplorer.activity.ExtendServiceActivity` | `implicit` | — |
| `com.android.cloud.activity.RevokeOrLogoutActivity` | `implicit` | — |
| `com.android.fileexplorer.activity.CategoryDetailActivity` | `false` | — |
| `com.android.cloud.activity.LocalPPTTOPDFActivity` | `implicit` | — |
| `com.android.fileexplorer.activity.RequestPermissionActivity` | `false` | — |
| `com.google.android.gms.ads.AdActivity` | `false` | — |
| `com.android.globalpad.ui.PrivacyActivity` | `false` | `fe.intent.action.PRIVACY`, `android.intent.category.DEFAULT` |
| `com.android.globalpad.ui.GlobalPadSettingActivity` | `false` | `global.pad.intent.action.setting`, `android.intent.category.DEFAULT` |
| `com.yandex.mobile.ads.common.AdActivity` | `implicit` | — |
| `com.facebook.ads.AudienceNetworkActivity` | `false` | — |
| `com.google.android.gms.ads.OutOfContextTestingActivity` | `false` | — |
| `com.google.android.gms.common.api.GoogleApiActivity` | `false` | — |
| `com.zeus.gmc.sdk.mobileads.columbus.ad.videoads.player.GMCAdActivity` | `false` | — |
| `com.zeus.gmc.sdk.mobileads.columbus.ad.interstitialad.ColumbusActivity` | `false` | — |
| `com.xiaomi.miglobaladsdk.appopenad.OpenNativeAdActivity` | `false` | — |
| `com.zeus.gmc.sdk.mobileads.msa.adjump.AdJumperLoadingActivity` | `implicit` | — |

### Services (`24`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.fileexplorer.service.FileUploadService` | `false` | — |
| `com.android.fileexplorer.service.FTPServerService` | `implicit` | — |
| `com.android.cloud.service.ReportCloudDriveSwitchStatusJobService` | `implicit` | — |
| `com.android.fileexplorer.smb.StreamService` | `implicit` | — |
| `com.android.fileexplorer.service.DirParseService` | `true` | — |
| `com.android.fileexplorer.service.RecentManagerService` | `true` | — |
| `com.micloud.midrive.session.service.DownloadSessionService` | `implicit` | — |
| `com.micloud.midrive.session.service.UploadSessionService` | `implicit` | — |
| `com.micloud.midrive.session.service.SyncSessionService` | `implicit` | — |
| `com.micloud.midrive.session.service.SyncSessionJobService` | `implicit` | — |
| `com.google.android.gms.ads.AdService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementJobService` | `false` | — |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `com.yandex.metrica.MetricaService` | `false` | `android.intent.category.DEFAULT` |
| `com.yandex.metrica.ConfigurationService` | `false` | — |
| `com.yandex.metrica.ConfigurationJobService` | `false` | — |
| `androidx.work.impl.background.systemalarm.SystemAlarmService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery` | `false` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `com.miui.zeus.monitor.crash.CrashMonitorService` | `false` | — |

### Broadcast Receivers (`15`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.fileexplorer.PackageReplaceReceiver` | `true` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.android.cloud.receiver.AccountChangedReceiver` | `true` | — |
| `com.android.fileexplorer.LanguageReceiver` | `true` | `android.intent.action.LOCALE_CHANGED` |
| `com.android.fileexplorer.widget.SimplePinFileWidget` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE` |
| `com.micloud.midrive.push.PushReceiver` | `true` | — |
| `com.google.android.gms.measurement.AppMeasurementReceiver` | `false` | — |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` | `false` | `android.intent.action.ACTION_POWER_CONNECTED`, `android.intent.action.ACTION_POWER_DISCONNECTED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` | `false` | `android.intent.action.BATTERY_OKAY`, `android.intent.action.BATTERY_LOW` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` | `false` | `android.intent.action.DEVICE_STORAGE_LOW`, `android.intent.action.DEVICE_STORAGE_OK` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` | `false` | — |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |

### Content Providers (`14`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.fileexplorer.provider.FileContentProvider` | `true` | — |
| `com.android.fileexplorer.provider.SearchExportProvider` | `true` | — |
| `com.android.fileexplorer.provider.ScanProvider` | `true` | — |
| `com.android.fileexplorer.provider.LazyFileProvider` | `false` | — |
| `com.android.fileexplorer.provider.SystemAdContentProvider` | `true` | — |
| `com.android.fileexplorer.provider.FileExplorerFileProvider` | `false` | — |
| `miui.cloud.common.DumpFileProvider` | `true` | `com.miui.action.ACTION_DUMP_CLOUD_FILE`, `com.miui.core.intent.ACTION_DUMP_APP_LOG` |
| `com.yandex.mobile.ads.core.initializer.MobileAdsInitializeProvider` | `false` | — |
| `com.facebook.ads.AudienceNetworkContentProvider` | `false` | — |
| `com.google.android.gms.ads.MobileAdsInitProvider` | `false` | — |
| `com.yandex.metrica.PreloadInfoContentProvider` | `true` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.miui.bugreport.logprovider.DumpLogProvider` | `true` | `com.miui.bugreport.intent.ACTION_DUMP_CACHED_LOG` |
| `com.xiaomi.miglobaladsdk.SdkInitProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.fileexplorer.permission.ACCESS_FILE_CONTENT`
- `com.android.fileexplorer.permission.DIRPARSE`
- `com.mi.android.globalFileexplorer.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.miui.securitycenter.permission.SYSTEM_PERMISSION_DECLARE`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `com.miui.bugreport.LOG_DIR`
- `micloud-sdk`
- `nestedheader`
- `org.apache.http.legacy`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.cota.carrier`
- `persist.sys.country`
- `persist.sys.language`
- `persist.sys.lpa.decode`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.screenshot_mode`
- `persist.sys.support_super_clipboard`
- `persist.sys.support_view_smoothcorner`
- `persist.vendor.EnableP3ColorSpace`
- `ro.miui.build.region`
- `ro.miui.cta`
- `ro.miui.cust_variant`
- `ro.miui.customized.region`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.google.csp`
- `ro.miui.internal.storage`
- `ro.miui.notch`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.miui.version.code_time`
- `ro.product.device`
- `ro.product.locale.region`
- `ro.product.manufacturer`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.product.model`
- `ro.product.model.real`
- `ro.product.name`
- `ro.vendor.display.dynamic_refresh_rate`
- `ro.vendor.display.type`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/class/net/eth0/address`
- `/sys/class/net/wlan0/address`
- `/sys/devices/system/cpu/`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/synceddata`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/unsynceddata`
- `content://com.android.externalstorage.documents/root/primary`
- `content://com.android.fileexplorer.dao.filecontent.provider/`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.huawei.appmarket.commondata/item/5`
- `content://com.lbe.security.miui.autostartmgr`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.analytics.server.AnalyticsProvider/aaid`
- `content://com.miui.browser.global`
- `content://com.miui.cloudservice.StatProvider/open_sync_phone_state`
- `content://com.miui.cloudservice.StatProvider/open_sync_result`
- `content://com.miui.cloudservice.StatProvider/open_sync_time_consume`
- `content://com.miui.cloudservice.hybrid.HybridTokenProvider`
- `content://com.miui.cloudservice.sync.SyncLogProvider`
- `content://com.miui.gallery.open_api`
- `content://com.miui.gallery.search/copyNativeLib`
- `content://com.miui.home.app.hide`
- `content://com.miui.home.launcher.settings`
- `content://com.miui.home.launcher.settings/favorites`
- `content://com.miui.maml.provider`
- `content://com.miui.micloud/status_info`
- `content://com.miui.micloud/sync_result`
- `content://com.miui.personalassistant.widget.external`
- `content://com.miui.systemAdSolution.adSwitch/adSwitch/`
- `content://com.miui.systemAdSolution.adSwitch/splashModel/`

### Framework / Broadcast Actions

- `android.intent.action.ACCESS_CONTROL_CHANGED`
- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.ADD_FIREWALL`
- `android.intent.action.AIRPLANE_MODE`
- `android.intent.action.APPLICATION_MESSAGE_QUERY`
- `android.intent.action.APPLICATION_MESSAGE_UPDATE`
- `android.intent.action.ASSIST`
- `android.intent.action.ATTACH_DATA`
- `android.intent.action.AUTO_REVOKE_PERMISSIONS`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `android.intent.action.BLUETOOTH_HANDSFREE_BATTERY_CHANGED`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CAPTURE_PARTIAL_SCREENSHOT`
- `android.intent.action.CAPTURE_SCREENSHOT`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.CLOUD_RESTORE`
- `android.intent.action.CONFIGURATION_CHANGED`
- `android.intent.action.CREATE_REMINDER`
- `android.intent.action.CROP_SET_LOCKSCREEN_WALLPAPER`
- `android.intent.action.CROP_SET_WALLPAPER`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DIAL`
- `android.intent.action.DREAMING_STARTED`
- `android.intent.action.DREAMING_STOPPED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`4`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/lib7-Zip-JBinding.so` | `2.46 MB` |
| `lib/arm64-v8a/libpl_droidsonroids_gif.so` | `40.1 KB` |
| `lib/arm64-v8a/libxcrash.so` | `86.3 KB` |
| `lib/arm64-v8a/libxcrash_dumper.so` | `126.3 KB` |

### Bundled Assets (`267` total, top 40 shown)

- `assets/Linux-arm/sevenzipjbinding-lib.properties` (`0.1 KB`)
- `assets/META-INF/MANIFEST.MF` (`0.2 KB`)
- `assets/app_garbase_database.sqlite3` (`72.0 KB`)
- `assets/app_icon/bbc.mobile.news.ww.webp` (`4.0 KB`)
- `assets/app_icon/bubei.tingshu.webp` (`3.2 KB`)
- `assets/app_icon/cn.andouya.webp` (`1.6 KB`)
- `assets/app_icon/cn.ibuka.manga.ui.webp` (`4.4 KB`)
- `assets/app_icon/cn.kuwo.player.webp` (`2.4 KB`)
- `assets/app_icon/cn.wps.moffice_eng.webp` (`2.2 KB`)
- `assets/app_icon/co.runner.app.webp` (`2.7 KB`)
- `assets/app_icon/com.Qunar.webp` (`3.1 KB`)
- `assets/app_icon/com.UCMobile.webp` (`3.1 KB`)
- `assets/app_icon/com.achievo.vipshop.webp` (`3.6 KB`)
- `assets/app_icon/com.airbnb.android.webp` (`3.2 KB`)
- `assets/app_icon/com.android.comicsisland.activity.webp` (`1.4 KB`)
- `assets/app_icon/com.android.fileexplorer.webp` (`1.1 KB`)
- `assets/app_icon/com.android.providers.downloads.ui.webp` (`14.5 KB`)
- `assets/app_icon/com.android.providers.downloads.ui_mirror.webp` (`2.2 KB`)
- `assets/app_icon/com.apusapps.launcher.webp` (`5.8 KB`)
- `assets/app_icon/com.autonavi.minimap.webp` (`2.5 KB`)
- `assets/app_icon/com.baidu.123.webp` (`3.3 KB`)
- `assets/app_icon/com.baidu.BaiduMap.webp` (`2.1 KB`)
- `assets/app_icon/com.baidu.appsearch.webp` (`2.0 KB`)
- `assets/app_icon/com.baidu.homework.webp` (`2.5 KB`)
- `assets/app_icon/com.baidu.input_mi.webp` (`4.7 KB`)
- `assets/app_icon/com.baidu.netdisk.webp` (`2.7 KB`)
- `assets/app_icon/com.baidu.searchbox.webp` (`2.8 KB`)
- `assets/app_icon/com.baidu.tieba.webp` (`2.2 KB`)
- `assets/app_icon/com.baidu.tieba_mini.webp` (`2.9 KB`)
- `assets/app_icon/com.baidu.travel.webp` (`4.6 KB`)
- `assets/app_icon/com.baidu.video.webp` (`3.1 KB`)
- `assets/app_icon/com.baidu.wenku.webp` (`1.8 KB`)
- `assets/app_icon/com.baozoumanhua.android.webp` (`4.6 KB`)
- `assets/app_icon/com.boohee.one.webp` (`3.1 KB`)
- `assets/app_icon/com.breadtrip.webp` (`1.4 KB`)
- `assets/app_icon/com.brianbaek.popstar.webp` (`6.6 KB`)
- `assets/app_icon/com.bsb.hike.webp` (`2.5 KB`)
- `assets/app_icon/com.budejie.www.webp` (`1.6 KB`)
- `assets/app_icon/com.changba.webp` (`2.2 KB`)
- `assets/app_icon/com.chanyouji.birth.webp` (`0.8 KB`)

