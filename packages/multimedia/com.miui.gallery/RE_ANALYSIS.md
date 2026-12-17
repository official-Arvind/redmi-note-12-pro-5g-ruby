# Deep Reverse Engineering Analysis: `com.miui.gallery`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `multimedia` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.gallery` |
| **Label** | `Gallery` |
| **APK Path** | `/data/app/~~j8w6pIgqFKBim96J0kJ4Og==/com.miui.gallery-IgXpRV4WHuPC43iRK-sukQ==/base.apk` |
| **APK Size** | `93.71 MB` (`98,264,308` bytes) |
| **SHA-256** | `27c3e3fd828daade4916d92da73bdd90141157fce70a74e2cfa32500b8f881d5` |
| **Version** | `4.2.3.7-global` (code `528487`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a armeabi-v7a` |
| **Signing Certs** | `META-INF/PLATFORM.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `4`
- **Total Classes**: `29,936` | **Methods**: `214,821` | **Fields**: `97,508` | **Strings**: `258,029`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.miui.gallery.ui` | `3233` |
| `com.google.android.gms` | `1899` |
| `com.miui.gallery.provider` | `828` |
| `com.miui.gallery.util` | `773` |
| `com.miui.gallery.search` | `638` |
| `org.apache.lucene.search` | `613` |
| `com.miui.gallery.widget` | `538` |
| `org.apache.lucene.analysis` | `518` |
| `com.miui.gallery.biz` | `439` |
| `com.miui.gallery.card` | `394` |
| `com.miui.gallery.cloud` | `374` |
| `com.google.protobuf` | `358` |
| `com.bumptech.glide.load` | `351` |
| `org.apache.lucene.index` | `346` |
| `com.miui.gallery.share` | `333` |
| `ch.qos.logback.core` | `332` |
| `com.miui.gallery.picker` | `332` |
| `org.apache.lucene.util` | `331` |
| `com.google.firebase.crashlytics` | `294` |
| `com.miui.gallery.gallerywidget` | `292` |
| `com.miui.gallery.adapter` | `289` |
| `org.apache.lucene.codecs` | `275` |
| `com.miui.gallery.scanner` | `271` |
| `com.miui.gallery.model` | `268` |
| `com.google.android.datatransport` | `252` |
| `org.apache.lucene.queryparser` | `248` |
| `com.xiaomi.passport.ui` | `247` |
| `com.miui.gallery.assistant` | `224` |
| `androidx.appcompat.widget` | `210` |
| `com.miui.gallery.activity` | `203` |
| `com.xiaomi.push` | `191` |
| `(default)` | `189` |
| `androidx.recyclerview.widget` | `184` |
| `com.miui.gallery.base` | `177` |
| `com.miui.gallery.storage` | `177` |

### AIDL / Binder IPC Stubs

- `android.support.v4.media.session.IMediaControllerCallback$Stub`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubApi21`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationService$Stub`
- `androidx.room.IMultiInstanceInvalidationService$Stub$Proxy`
- `com.google.android.gms.common.internal.IAccountAccessor$Stub`
- `com.google.android.gms.dynamic.IObjectWrapper$Stub`
- `com.milink.api.v1.aidl.IMcs$Stub`
- `com.milink.api.v1.aidl.IMcs$Stub$Proxy`
- `com.milink.api.v1.aidl.IMcsDataSource$Stub`
- `com.milink.api.v1.aidl.IMcsDelegate$Stub`
- `com.milink.api.v1.aidl.IMcsDeviceListener$Stub`
- `com.milink.api.v1.aidl.IMcsMiracastConnectCallback$Stub`
- `com.milink.api.v1.aidl.IMcsOpenMiracastListener$Stub`
- `com.milink.api.v1.aidl.IMcsScanListCallback$Stub`
- `com.milink.sdk.cast.IMiLinkCastCallback$Stub`
- `com.milink.sdk.cast.IMiLinkDataCallback$Stub`
- `com.milink.sdk.cast.IMiLinkDeviceListener$Stub`
- `com.milink.sdk.cast.IMiLinkMediaCallback$Stub`
- `com.milink.sdk.cast.IMiLinkPhotoSource$Stub`
- `com.milink.sdk.cast.v2.IMiLinkCastServiceV2$Stub`
- `com.milink.sdk.cast.v2.IMiLinkCastServiceV2$Stub$Proxy`
- `com.milink.sdk.photo.IPhotoCastCallback$Stub`
- `com.milink.sdk.photo.IPhotoCastDataSource$Stub`
- `com.milink.sdk.photo.IPhotoCastService$Stub`
- `com.milink.sdk.photo.IPhotoCastService$Stub$Proxy`
- `com.miui.gallery.data.IExternalSettingSecretInterface$Stub`
- `com.miui.gallery.scanner.core.IMediaScannerController$Stub`
- `com.miui.gallery.scanner.core.IMediaScannerController$Stub$Proxy`
- `com.miui.mishare.IMiShareDiscoverCallback$Stub`
- `com.miui.mishare.IMiShareService$Stub`
- `com.miui.mishare.IMiShareService$Stub$Proxy`
- `com.miui.mishare.IMiShareStateListener$Stub`
- `com.miui.mishare.IMiShareTaskStateListener$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `108` | **Services**: `33` | **Receivers**: `38` | **Providers**: `21`
- **Uses Permissions**: `113` | **Custom Permissions**: `20` | **Shared Libraries**: `64`

### Activities (`108`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.gallery.activity.HomePageActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.miui.gallery.pinned.activity.GalleryPinnedActivity` | `implicit` | — |
| `com.miui.gallery.activity.PhotoPreviewSelectActivity` | `implicit` | — |
| `com.miui.gallery.activity.PicToPdfPreviewActivity` | `implicit` | — |
| `com.miui.gallery.activity.InternalPhotoPageActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.miui.gallery.ui.addtoalbum.AddToAlbumPageActivity` | `false` | `com.miui.gallery.action.ACTION_ADD_TO_ALBUM_PAGE`, `android.intent.category.DEFAULT` |
| `com.miui.gallery.ui.addtoalbum.AiAddToAlbumPageActivity` | `false` | — |
| `com.miui.gallery.ui.addtoalbum.AiAddToAlbumPageActivity` | `true` | `hyperos.action.AIACTION_ACTIVITY`, `android.intent.category.DEFAULT` |
| `com.miui.gallery.activity.GalleryMiplayActivity` | `false` | — |
| `com.miui.gallery.activity.ProjectVideoActivity` | `false` | — |
| `com.miui.gallery.activity.TranslucentExternalPhotoPageActivity` | `true` | `com.miui.camera.action.REVIEW`, `com.miui.camera.action.REVIEWX`, `android.intent.category.DEFAULT` |
| `com.miui.gallery.activity.ExternalPhotoPageActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `com.android.camera.action.REVIEW` |
| `com.miui.gallery.activity.ExternalPhotoPageActivity` | `true` | `hyperos.action.AIACTION_ACTIVITY`, `android.intent.category.DEFAULT` |
| `com.miui.gallery.activity.ExternalSplitScreenPhotoPageActivity` | `true` | `com.android.camera.action.SPILIT_SCREEN_REVIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.miui.gallery.activity.AlbumDetailActivity` | `true` | `com.miui.gallery.action.VIEW_ALBUM_DETAIL`, `android.intent.category.DEFAULT`, `com.miui.gallery.action.VIEW_SHARED_ALBUM` |
| `com.miui.gallery.activity.AlbumDetailActivity` | `true` | `hyperos.action.AIACTION_ACTIVITY`, `android.intent.category.DEFAULT` |
| `com.miui.gallery.activity.SecretAlbumDetailActivity` | `true` | `com.miui.gallery.action.VIEW_SECRET_ALBUM_DETAIL`, `android.intent.category.DEFAULT` |
| `com.miui.gallery.activity.AllPhotosActivity` | `true` | `com.miui.gallery.action.VIEW_RECENT`, `android.intent.category.DEFAULT`, `android.intent.action.VIEW` |
| `com.miui.gallery.activity.PhotoDetailActivity` | `true` | — |
| `com.miui.gallery.activity.BackupDetailActivity` | `true` | `com.miui.gallery.action.VIEW_BACKUP_DETAIL` |
| `com.miui.gallery.activity.CloudSpaceStatusActivity` | `true` | `com.miui.gallery.action.VIEW_CLOUD_SPACE`, `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.miui.gallery.activity.AlbumNewPhotoDetailActivity` | `true` | `com.miui.gallery.action.VIEW_ALBUM_NEW_PHOTO`, `android.intent.category.DEFAULT` |
| `com.miui.gallery.share.ShareAlbumDetailActivity` | `true` | `com.miui.gallery.action.VIEW_SHARED_BABY_ALBUM`, `android.intent.category.DEFAULT` |
| `com.miui.gallery.activity.TrashActivity` | `true` | `com.miui.gallery.action.VIEW_TRASH`, `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.miui.gallery.biz.journey.ui.list.JourneyCollectionListActivity` | `false` | — |
| `com.miui.gallery.biz.journey.ui.detail.JourneyDetailActivity` | `false` | — |
| `com.miui.gallery.biz.story.detail.StoryDetailActivity` | `false` | — |
| `com.miui.gallery.activity.facebaby.FacePageActivity` | `implicit` | — |
| `com.miui.gallery.activity.facebaby.RecommendFacePageActivity` | `implicit` | — |
| `com.miui.gallery.activity.PeoplePageActivity` | `true` | `com.miui.gallery.action.VIEW_PEOPLE`, `android.intent.category.DEFAULT`, `android.intent.action.VIEW` |
| `com.miui.gallery.activity.facebaby.IgnorePeoplePageActivity` | `true` | `com.miui.gallery.action.VIEW_IGNORE_PEOPLE`, `android.intent.category.DEFAULT` |
| `com.miui.gallery.hybrid.GalleryHybridActivity` | `true` | `com.miui.gallery.action.VIEW_WEB`, `android.intent.category.DEFAULT`, `com.miui.gallery.action.VIEW_WEB_RECOMMEND` |
| `com.miui.gallery.search.SearchActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.miui.gallery.search.SearchActivity` | `true` | `hyperos.action.AIACTION_ACTIVITY`, `android.intent.category.DEFAULT` |
| `com.miui.gallery.activity.TextEditActivity` | `implicit` | — |
| `com.miui.gallery.search.resultpage.SearchResultActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.miui.gallery.ui.renameface.PeopleFaceMergeActivity` | `false` | — |
| `com.miui.gallery.picker.PickGalleryActivity` | `true` | `android.intent.category.DEFAULT`, `android.intent.action.GET_CONTENT`, `android.intent.category.OPENABLE` |
| `com.miui.gallery.picker.PickGalleryActivity` | `true` | `hyperos.action.AIACTION_ACTIVITY`, `android.intent.category.DEFAULT` |
| `com.miui.gallery.crop.CropperActivity` | `true` | `com.android.camera.action.CROP`, `android.intent.category.DEFAULT`, `android.intent.category.ALTERNATIVE` |
| `com.miui.gallery.privacywatermark.PrivacyWatermarkActivity` | `true` | `com.miui.gallery.action.WATERMARK`, `android.intent.category.DEFAULT` |
| `com.miui.gallery.picker.PickAlbumDetailActivity` | `true` | `com.hyper.gallery.action.PICK_ALBUM`, `android.intent.category.DEFAULT` |
| `com.miui.gallery.picker.PickPreviewActivity` | `false` | — |
| `com.miui.gallery.picker.PickTipOffPicActivity` | `implicit` | — |
| `com.miui.gallery.picker.PickFaceAlbumActivity` | `true` | `com.miui.gallery.action.PICK_FACE`, `android.intent.category.DEFAULT` |

*...and 63 additional activities omitted for brevity.*

### Services (`33`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.gallery.search.statistics.SearchStatReportService` | `implicit` | — |
| `com.miui.gallery.search.history.SearchHistoryService` | `implicit` | — |
| `com.miui.gallery.scanner.core.MediaScannerService` | `true` | `com.miui.gallery.action.SCAN` |
| `com.miui.gallery.base.service.AsyncUpDownloadService` | `false` | — |
| `com.miui.gallery.base.service.GallerySyncService` | `true` | — |
| `com.miui.gallery.provider.cloudmanager.handleFile.FileHandleService` | `implicit` | — |
| `com.miui.gallery.cloud.account.AccountChangeService` | `implicit` | — |
| `com.miui.gallery.data.BackgroundJobService` | `implicit` | — |
| `com.miui.gallery.data.ExternalSettingSecretService` | `true` | — |
| `com.miui.gallery.settingsbackup.GallerySettingsBackupService` | `true` | `miui.action.CLOUD_BACKUP_SETTINGS`, `miui.action.CLOUD_RESTORE_SETTINGS` |
| `com.miui.gallery.base.service.GallerySyncCommandService` | `true` | `com.xiaomi.micloud.action.SYNC_COMMAND` |
| `com.miui.gallery.pendingtask.base.PendingTaskService` | `implicit` | — |
| `com.miui.gallery.provider.MediaOperationService` | `implicit` | — |
| `com.miui.gallery.util.GalleryBackgroundService` | `true` | `com.miui.gallery.action.BIND_SERVICE` |
| `miuix.appcompat.app.floatingactivity.multiapp.FloatingService` | `true` | — |
| `com.xiaomi.push.service.XMJobService` | `false` | — |
| `com.xiaomi.push.service.XMPushService` | `implicit` | — |
| `com.miui.gallery.gallerywidget.service.RecommendWidgetService` | `implicit` | — |
| `com.miui.gallery.gallerywidget.service.CustomWidgetService` | `implicit` | — |
| `com.xiaomi.dist.handoff.sdk.HandoffClientService` | `true` | `com.xiaomi.dist.intent.action.HANDOFF_CLIENT` |
| `com.xiaomi.mipush.sdk.PushMessageHandler` | `true` | — |
| `com.xiaomi.mipush.sdk.MessageHandleService` | `implicit` | — |
| `com.xiaomi.passport.accountmanager.OwnAppXiaomiAccountAuthenticatorService` | `false` | — |
| `com.xiaomi.account.service.AppAccountExchangeService` | `true` | `com.xiaomi.account.action.BIND_ACCOUNT_EXCHANGE_SERVICE_V2` |
| `com.google.android.gms.measurement.AppMeasurementService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementJobService` | `false` | — |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `androidx.work.impl.background.systemalarm.SystemAlarmService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery` | `false` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService` | `false` | — |

### Broadcast Receivers (`38`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.gallery.receiver.MiuiCameraCaptureReceiver` | `true` | — |
| `com.miui.gallery.receiver.MediaScannerReceiver` | `true` | `com.miui.gallery.action.MEDIA_SCANNER_SCAN_FILE` |
| `com.miui.gallery.receiver.MiMoverBroadcastReceiver` | `true` | `huanji.action.transfer.start`, `huanji.action.transfer.end` |
| `com.miui.gallery.cleaner.slim.SlimUpgradeUtils$VipPurchaseSuccessReceiver` | `true` | — |
| `com.miui.gallery.share.AlbumShareInvitationReceiver` | `true` | — |
| `com.miui.gallery.share.AlbumShareOpenInvitationReceiver` | `true` | `com.miui.gallery.intent.action.OPEN_INVIATAION` |
| `com.miui.gallery.util.PriorityStorageBroadcastReceiver` | `true` | `miui.intent.action.PRIORITY_STORAGE`, `miui.intent.extra.SET_PRIORITY_DEFAULT`, `miui.intent.extra.PRIORITY_STORAGE_KILL_APP` |
| `com.miui.gallery.cloud.account.AccountBroadcastReceiver` | `true` | — |
| `com.miui.gallery.cloud.TimeSetReceiver` | `implicit` | — |
| `com.miui.gallery.base.receiver.GalleryResumeSyncReceiver` | `true` | — |
| `com.miui.gallery.cloud.space.MiCloudStatusInfoReceiver` | `true` | `com.xiaomi.action.MICLOUD_STATUS_INFO_CHANGED` |
| `com.miui.gallery.receiver.DeleteImageReceiver` | `true` | `com.miui.gallery.intent.action.DELETE_IMAGE_BY_SHA1`, `com.miui.gallery.intent.action.DELETE_IMAGE_BY_PATH` |
| `com.miui.gallery.base.receiver.GallerySyncCommandReceiver` | `true` | `com.xiaomi.micloud.action.SYNC_COMMAND` |
| `com.miui.gallery.receiver.GalleryTestReceiver` | `true` | `com.miui.gallery.action.REQUEST_CLOUD_CONTROL_DATA`, `com.miui.gallery.action.REQUEST_SYNC_SETTINGS`, `com.miui.gallery.action.REQUEST_CARD_GENERATED` |
| `com.xiaomi.push.service.receivers.PingReceiver` | `false` | — |
| `com.miui.gallery.push.GalleryPushReceiver` | `true` | — |
| `com.miui.gallery.base.receiver.CloudPrivacyAgreementDeniedReceiver` | `true` | `com.xiaomi.action.MICLOUD_PRIVACY_DENIED` |
| `com.miui.gallery.receiver.MiCloudPushReceiver` | `true` | — |
| `com.miui.extraphoto.sdk.ExtraPhotoStatReceiver` | `true` | `com.miui.motionphoto.action.EXTRA_PHOTO_STAT` |
| `com.miui.gallery.gallerywidget.CustomWidgetProvider2_2` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE` |
| `com.miui.gallery.gallerywidget.CustomWidgetProvider2_3` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE` |
| `com.miui.gallery.gallerywidget.CustomWidgetProvider4_2` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE` |
| `com.miui.gallery.gallerywidget.CustomWidgetProvider4_4` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE` |
| `com.miui.gallery.gallerywidget.RecommendWidgetProvider2_2` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE` |
| `com.miui.gallery.gallerywidget.RecommendWidgetProvider2_3` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE` |
| `com.miui.gallery.gallerywidget.RecommendWidgetProvider4_2` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE` |
| `com.miui.gallery.gallerywidget.RecommendWidgetProvider4_4` | `true` | `android.appwidget.action.APPWIDGET_UPDATE`, `miui.appwidget.action.APPWIDGET_UPDATE` |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED` |
| `com.google.android.gms.measurement.AppMeasurementReceiver` | `false` | — |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` | `false` | `android.intent.action.ACTION_POWER_CONNECTED`, `android.intent.action.ACTION_POWER_DISCONNECTED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` | `false` | `android.intent.action.BATTERY_OKAY`, `android.intent.action.BATTERY_LOW` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` | `false` | `android.intent.action.DEVICE_STORAGE_LOW`, `android.intent.action.DEVICE_STORAGE_OK` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` | `false` | — |
| `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` | `false` | — |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |
| `miui.settings.commonlib.ApplicationReceiverStub` | `true` | `miui.intent.action.RESTART_APP_STUB`, `android.intent.category.DEFAULT` |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |

### Content Providers (`21`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.core.content.FileProvider` | `false` | — |
| `com.miui.gallery.provider.aiaciton.AIActionProvider` | `true` | `hyperos.action.AIACTION_PROVIDER`, `android.intent.category.DEFAULT` |
| `com.miui.gallery.provider.GalleryOpenHelperProvider` | `true` | — |
| `com.miui.gallery.provider.GalleryProviderForAiToolbox` | `true` | — |
| `com.miui.mediaeditor.api.GalleryProviderForMediaEditor` | `true` | — |
| `com.miui.gallery.provider.GalleryProvider` | `true` | — |
| `com.miui.gallery.provider.GalleryOpenApiProvider` | `true` | — |
| `com.miui.gallery.provider.GalleryOpenProvider` | `false` | — |
| `com.miui.gallery.provider.SearchProvider` | `true` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.miui.gallery.startup.WidgetInitializationProvider` | `false` | — |
| `com.miui.gallery.startup.EditorInitializationProvider` | `false` | — |
| `com.miui.gallery.provider.BabyLockWallpaperProvider` | `true` | `miui.intent.action.LOCKWALLPAPER_PROVIDER` |
| `com.miui.gallery.provider.SettingsSearchProvider` | `true` | `miui.intent.action.SETTINGS_SEARCH_PROVIDER` |
| `com.miui.gallery.scanner.provider.GalleryMediaScannerProvider` | `true` | — |
| `com.miui.gallery.provider.GalleryWidgetOpenProvider` | `true` | — |
| `com.miui.gallery.provider.mishow.MiShowProvider` | `true` | — |
| `com.xiaomi.channel.commonutils.android.MIPushProvider` | `false` | — |
| `com.miui.bugreport.logprovider.DumpLogProvider` | `true` | `com.miui.bugreport.intent.ACTION_DUMP_CACHED_LOG` |
| `com.xiaomi.passport.ui.settings.provider.PassportFileProvider` | `false` | — |
| `com.google.firebase.provider.FirebaseInitProvider` | `false` | — |

### Custom Permissions Declared

- `com.miui.gallery.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.miui.gallery.intent.action.SEND_STAT`
- `com.miui.gallery.permission.ACCESS_AI_TOOLBOX`
- `com.miui.gallery.permission.ALBUM_PICK`
- `com.miui.gallery.permission.BIND_SERVICE`
- `com.miui.gallery.permission.CAMERA_CAPTURE`
- `com.miui.gallery.permission.CLEAN_PHOTO`
- `com.miui.gallery.permission.DELETE_IMAGE`
- `com.miui.gallery.permission.MEDIA_SCANNER`
- `com.miui.gallery.permission.MIPUSH_RECEIVE`
- `com.miui.gallery.permission.MI_SHOW`
- `com.miui.gallery.permission.SCAN`
- `com.miui.gallery.permission.SEARCH`
- `com.miui.gallery.permission.SECRET_ALBUM`
- `com.miui.gallery.permission.SEND_STAT`
- `com.miui.gallery.permission.SHOW_IMAGE_INFO`
- `com.miui.gallery.permission.SHOW_TRASH`
- `com.miui.gallery.permission.USE_API`
- `com.miui.mishare.PERMISSION.ALL`
- `com.xiaomi.gallery.permission.CLOUD`

### Shared & Native Library Dependencies

- `WEIXIN_APP_ID`
- `android.max_aspect`
- `android.view.PROPERTY_MIUI_SMOOTH_CORNER_ENABLED`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `app_description_content`
- `app_description_title`
- `cardview`
- `com.baidu.lbsapi.API_KEY`
- `com.google.android.gms.version`
- `com.miui.bugreport.LOG_DIR`
- `com.miui.gallery.EDIT_CAPABILITIES`
- `com.miui.gallery.SCREEN_AI_MODE`
- `com.miui.rom`
- `com.miui.system`
- `core`
- `firebase_analytics_collection_enabled`
- `firebase_crashlytics_collection_enabled`
- `graphics`
- `haptic`
- `ld-android.so`
- `libOpenCL.so`
- `libSNPE.so`
- `libadsprpc.so`
- `libapuwareutils_v2.mtk.so`
- `libbase.so`
- `libbinder.so`
- `libc++.so`
- `libcdsprpc.so`
- `libcgrouprc.so`
- `libcutils.so`
- `libdl_android.so`
- `libdmabufheap.so`
- `libhardware.so`
- `libhidlbase.so`
- `libneuronusdk_adapter.mtk.so`
- `libprocessgroup.so`
- `libqape.qti.so`
- `libsdsprpc.so`
- `libutils.so`
- `libvmmem.so`
- `libvndksupport.so`
- `micloud-sdk`
- `miui-cameraopt`
- `miui.blurRelaunch`
- `miui.screenshot.supportEditor`
- `miui.supportAppContinuity`
- `miui.supportRequiredModifiable`
- `miuiHomeGestureSlideSupport`
- `miuiWidgetVersion`
- `nest`
- `nestedheader`
- `notch.config`
- `org.apache.http.legacy`
- `pinyin`
- `recyclerview`
- `recyclerview_animator`
- `recyclerview_card`
- `required_permissions`
- `smooth`
- `springback`
- `supportGlobalTrash`
- `textutilities`
- `vendor.qti.hardware.dsp@1.0..so`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.carrier.name`
- `persist.sys.cota.carrier`
- `persist.sys.country`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.modem`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.oem.region`
- `persist.sys.oppo.region`
- `persist.sys.support_super_clipboard`
- `persist.sys.support_view_smoothcorner`
- `persist.vendor.EnableP3ColorSpace`
- `persist.vendor.XDRVersion`
- `ro.miui.build.region`
- `ro.miui.carrier.cota`
- `ro.miui.customized.region`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.notch`
- `ro.miui.product.home`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.font.mi_font_path`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.country.region`
- `ro.product.cpu.abilist`
- `ro.product.device`
- `ro.product.locale.region`
- `ro.product.manufacturer`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.product.model`
- `ro.product.name`
- `ro.vendor.display.dynamic_refresh_rate`
- `ro.vendor.oplus.regionmark`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/class/thermal/thermal_message/board_sensor_temp`
- `/sys/devices/system/cpu/`

### ContentProvider URIs

- `content:///`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/synceddata`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/unsynceddata`
- `content://com.android.externalstorage.documents/document/`
- `content://com.android.thememanager.theme_provider`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.lbe.security.miui.autostartmgr`
- `content://com.microsoft.skydrive.content.MediaStorageBackupStatus`
- `content://com.miui.browser.global`
- `content://com.miui.cloudservice.GalleryProxySecurityDeviceCredentialProvider`
- `content://com.miui.cloudservice.StatProvider/open_sync_phone_state`
- `content://com.miui.cloudservice.StatProvider/open_sync_result`
- `content://com.miui.cloudservice.StatProvider/open_sync_time_consume`
- `content://com.miui.cloudservice.sync.SyncLogProvider`
- `content://com.miui.extraphoto.accessprovider`
- `content://com.miui.gallery.cloud.baby.wallpaper_provider`
- `content://com.miui.gallery.cloud.provider`
- `content://com.miui.gallery.open/raw`
- `content://com.miui.gallery.scanner`
- `content://com.miui.gallery.search`
- `content://com.miui.gallery.search/copyNativeLib`
- `content://com.miui.gallery.storagetest.storage_test_result`
- `content://com.miui.gallery.widget`
- `content://com.miui.huanji.transfer.TransferStatusProvider/transfer_status`
- `content://com.miui.mediaeditor.action.provider`
- `content://com.miui.mediaeditor.api`
- `content://com.miui.micloud/sync_result`
- `content://com.miui.miwallpaper.keyguard.wallpaper`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.ATTACH_DATA`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.DATE_CHANGED`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DIAL`
- `android.intent.action.DOWNLOAD_COMPLETE`
- `android.intent.action.EDIT`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.INSTALL_PACKAGE`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_BAD_REMOVAL`
- `android.intent.action.MEDIA_MOUNTED`
- `android.intent.action.MEDIA_SCANNER_FINISHED`
- `android.intent.action.MEDIA_SCANNER_SCAN_FILE`
- `android.intent.action.MEDIA_UNMOUNTED`
- `android.intent.action.OPEN_DOCUMENT_TREE`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PACKAGE_REPLACED`
- `android.intent.action.PICK`
- `android.intent.action.PROCESS_TEXT`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`41`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libClipPostSDK.so` | `34.0 KB` |
| `lib/arm64-v8a/libGalleryFrameRetriever.so` | `194.0 KB` |
| `lib/arm64-v8a/libHDR.so` | `206.0 KB` |
| `lib/arm64-v8a/libMiMainColor.so` | `354.2 KB` |
| `lib/arm64-v8a/libVideoRetrieval.so` | `194.1 KB` |
| `lib/arm64-v8a/libbindcore.so` | `5.6 KB` |
| `lib/arm64-v8a/libc++_shared.so` | `1003.3 KB` |
| `lib/arm64-v8a/libgallery_block_sdk.so` | `9.7 KB` |
| `lib/arm64-v8a/libmigalleryffmpeg.so` | `10.85 MB` |
| `lib/arm64-v8a/libmiocr.so` | `14.90 MB` |
| `lib/arm64-v8a/libmiocr_wrapper.so` | `362.1 KB` |
| `lib/arm64-v8a/libmmkv.so` | `509.8 KB` |
| `lib/arm64-v8a/libnexcralbody_mc_jb.so` | `762.7 KB` |
| `lib/arm64-v8a/libnexeditorsdk.so` | `5.14 MB` |
| `lib/arm64-v8a/libsqliteX.so` | `1.32 MB` |
| `lib/arm64/libClipPostSDK.so (external)` | `34.0 KB` |
| `lib/arm64/libGalleryFrameRetriever.so (external)` | `194.0 KB` |
| `lib/arm64/libHDR.so (external)` | `206.0 KB` |
| `lib/arm64/libMiMainColor.so (external)` | `354.2 KB` |
| `lib/arm64/libVideoRetrieval.so (external)` | `194.1 KB` |
| `lib/arm64/libbindcore.so (external)` | `5.6 KB` |
| `lib/arm64/libc++_shared.so (external)` | `1003.3 KB` |
| `lib/arm64/libgallery_block_sdk.so (external)` | `9.7 KB` |
| `lib/arm64/libmigalleryffmpeg.so (external)` | `10.85 MB` |
| `lib/arm64/libmiocr.so (external)` | `14.90 MB` |
| `lib/arm64/libmiocr_wrapper.so (external)` | `362.1 KB` |
| `lib/arm64/libmmkv.so (external)` | `509.8 KB` |
| `lib/arm64/libnexcralbody_mc_jb.so (external)` | `762.7 KB` |
| `lib/arm64/libnexeditorsdk.so (external)` | `5.14 MB` |
| `lib/arm64/libsqliteX.so (external)` | `1.32 MB` |
| `lib/armeabi-v7a/libGalleryFrameRetriever.so` | `89.6 KB` |
| `lib/armeabi-v7a/libHDR.so` | `105.6 KB` |
| `lib/armeabi-v7a/libMiMainColor.so` | `225.8 KB` |
| `lib/armeabi-v7a/libbindcore.so` | `13.5 KB` |
| `lib/armeabi-v7a/libc++_shared.so` | `561.8 KB` |
| `lib/armeabi-v7a/libgallery_block_sdk.so` | `13.5 KB` |
| `lib/armeabi-v7a/libmigalleryffmpeg.so` | `8.61 MB` |
| `lib/armeabi-v7a/libmmkv.so` | `312.9 KB` |
| `lib/armeabi-v7a/libnexcralbody_mc_jb.so` | `768.4 KB` |
| `lib/armeabi-v7a/libnexeditorsdk.so` | `3.79 MB` |
| `lib/armeabi-v7a/libsqliteX.so` | `931.2 KB` |

### Bundled Assets (`19` total, top 40 shown)

- `assets/dexopt/baseline.prof` (`2.5 KB`)
- `assets/filter/onekey/auto.png` (`68.8 KB`)
- `assets/filter/onekey/food.png` (`77.6 KB`)
- `assets/filter/onekey/portrait.png` (`46.4 KB`)
- `assets/filter/onekey/scene.png` (`68.0 KB`)
- `assets/fonts/MiSerifTextSC.ttf` (`103.8 KB`)
- `assets/fonts/MiSerifTextTC.ttf` (`116.6 KB`)
- `assets/guideword_text_res_map.csv` (`18.7 KB`)
- `assets/hack.HEIC` (`1.1 KB`)
- `assets/icc/mi_dci_p3.icc` (`0.6 KB`)
- `assets/light_map_style.sty` (`1.14 MB`)
- `assets/night_map_style.sty` (`1.21 MB`)
- `assets/nv/nvsdk.lic` (`0.5 KB`)
- `assets/pinyinindex.idf` (`52.9 KB`)
- `assets/scene_search_guide_word_tag_name.csv` (`0.5 KB`)
- `assets/scene_tags.csv` (`106.9 KB`)
- `assets/searchable_tags_name.csv` (`10.4 KB`)
- `assets/stickers.zip` (`11.98 MB`)
- `assets/template_select_form/TemplateSelectForm.json` (`36.6 KB`)

