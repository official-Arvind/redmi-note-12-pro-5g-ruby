# Deep Reverse Engineering Analysis: `com.google.android.youtube`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.youtube` |
| **Label** | `YouTube` |
| **APK Path** | `/data/app/~~Ezfp6t01VVjZ7H44bomEKA==/com.google.android.youtube-jEtX5qHixWtWH0Spj35OLg==/base.apk` |
| **APK Size** | `212.70 MB` (`223,031,581` bytes) |
| **SHA-256** | `5f55d2afd4df0a35fb9c3076e568df3587169024d7b2c7c1e800674caadeb925` |
| **Version** | `21.35.448` (code `1561295329`) |
| **SDK** | min `N/A` / target `37` |
| **Native ABIs** | `arm64-v8a armeabi-v7a x86 x86_64` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `15`
- **Total Classes**: `66,501` | **Methods**: `613,903` | **Fields**: `443,116` | **Strings**: `430,422`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `(default)` | `50551` |
| `app.morphe.extension.youtube` | `5773` |
| `app.morphe.extension.shared` | `2791` |
| `com.google.android.libraries` | `1103` |
| `com.google.common.collect` | `844` |
| `com.google.protobuf` | `536` |
| `com.google.common.util` | `313` |
| `app.rive.runtime.kotlin` | `292` |
| `app.rive` | `262` |
| `com.google.android.apps` | `214` |
| `meow.nyx.quackjs` | `199` |
| `app.rive.core` | `175` |
| `j$.util.stream` | `174` |
| `com.google.gson.internal` | `170` |
| `com.google.common.base` | `167` |
| `org.webrtc` | `143` |
| `androidx.car.app.model` | `132` |
| `com.google.common.graph` | `127` |
| `org.chromium.net` | `126` |
| `com.google.common.cache` | `122` |
| `com.google.cardboard.sdk` | `105` |
| `com.google.common.io` | `97` |
| `j$.util` | `92` |
| `com.google.common.hash` | `92` |
| `com.google.android.gms` | `89` |
| `com.google.common.reflect` | `75` |
| `org.chromium.support_lib_boundary` | `72` |
| `com.google.common.primitives` | `66` |
| `androidx.camera.camera2.compat` | `56` |
| `com.google.gson` | `56` |
| `j$.nio.file` | `55` |
| `j$.nio.file.attribute` | `50` |
| `com.google.protos.youtube` | `47` |
| `com.google.android.material` | `43` |
| `androidx.car.app` | `41` |

### AIDL / Binder IPC Stubs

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
- `androidx.car.app.model.ISearchCallback$Stub`
- `androidx.car.app.model.ISearchCallback$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `76` | **Services**: `36` | **Receivers**: `25` | **Providers**: `7`
- **Uses Permissions**: `58` | **Custom Permissions**: `7` | **Shared Libraries**: `5`

### Activities (`76`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.libraries.youtube.player.features.gl.vr.VrWelcomeActivity` | `false` | — |
| `com.google.android.libraries.youtube.edit.gallery.GalleryActivity` | `false` | — |
| `com.google.android.libraries.youtube.account.image.CropActivity` | `false` | — |
| `com.google.android.apps.youtube.app.extensions.posts.creation.image.ImageGalleryActivity` | `false` | — |
| `com.google.android.libraries.accountlinking.activity.AccountLinkingActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.google.android.libraries.youtube.notification.push.optoutdialog.NotificationOptOutDialogActivity` | `false` | — |
| `com.google.android.play.core.hsdp.service.HsdpShimActivity` | `false` | — |
| `com.google.android.play.core.common.PlayCoreDialogWrapperActivity` | `false` | — |
| `com.google.android.play.core.missingsplits.PlayCoreMissingSplitsActivity` | `false` | — |
| `com.google.android.apps.youtube.app.application.Shell_UrlActivity` | `true` | — |
| `com.google.android.apps.youtube.app.application.Shell$UrlActivity` | `true` | — |
| `com.google.android.youtube.UrlActivity` | `true` | `android.intent.action.VIEW`, `android.media.action.MEDIA_PLAY_FROM_SEARCH`, `android.intent.category.DEFAULT` |
| `com.google.android.youtube.InternalUrlActivity` | `false` | — |
| `com.google.android.apps.youtube.app.application.Shell_ResultsActivity` | `true` | — |
| `com.google.android.apps.youtube.app.application.Shell$ResultsActivity` | `true` | `android.intent.action.SEARCH`, `android.intent.action.MEDIA_SEARCH`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.youtube.app.application.Shell_MediaSearchActivity` | `true` | `android.media.action.MEDIA_PLAY_FROM_SEARCH`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.youtube.app.application.Shell$MediaSearchActivity` | `true` | — |
| `com.google.android.apps.youtube.app.application.Shell_UploadActivity` | `true` | `com.google.android.youtube.intent.action.UPLOAD`, `android.intent.category.DEFAULT`, `com.google.android.youtube.intent.action.SHARE_SINGLE_VIDEO_FROM_1P` |
| `com.google.android.youtube.UploadIntentHandlingActivity` | `true` | — |
| `com.google.android.apps.youtube.app.application.Shell$UploadActivity` | `true` | — |
| `com.google.android.apps.youtube.app.application.Shell_MultipleUploadsActivity` | `true` | `android.intent.action.SEND_MULTIPLE`, `android.intent.category.ALTERNATIVE`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.youtube.app.application.Shell_LiveCreationActivity` | `true` | `com.google.android.youtube.intent.action.CREATE_LIVE_STREAM`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.youtube.app.application.Shell$LiveCreationActivity` | `true` | — |
| `com.google.android.apps.youtube.app.application.Shell_SettingsActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.NOTIFICATION_PREFERENCES` |
| `com.google.android.apps.youtube.app.application.Shell$SettingsActivity` | `true` | — |
| `com.google.android.youtube.ManageNetworkUsageActivity` | `true` | `android.intent.action.MANAGE_NETWORK_USAGE`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.youtube.app.application.upgrade.NewVersionAvailableActivity` | `false` | — |
| `com.google.android.apps.youtube.app.extensions.creationmodes.main.CreationModesActivity` | `false` | — |
| `com.google.android.apps.youtube.app.extensions.posts.creation.PostsCreationActivity` | `false` | — |
| `com.google.android.apps.youtube.app.extensions.upload.EditVideoActivity` | `false` | — |
| `com.google.android.apps.youtube.app.extensions.upload.UploadActivity` | `false` | `com.google.android.youtube.intent.action.INTERNAL_UPLOAD`, `android.intent.category.DEFAULT`, `com.google.android.youtube.intent.action.ON_ACTIVITY_RESULT_UPLOAD` |
| `com.google.android.apps.youtube.app.playlist.customthumbnail.CustomThumbnailCreationActivity` | `false` | — |
| `com.google.android.apps.youtube.app.playlist.customthumbnail.generatedthumbnail.GeneratedThumbnailActivity` | `false` | — |
| `com.google.android.apps.youtube.app.search.voice.VoiceSearchActivity` | `false` | — |
| `com.google.android.apps.youtube.app.search.voice.VoiceSearchActivityV2` | `false` | — |
| `com.google.android.apps.youtube.app.settings.offline.activity.SmartDownloadsStorageControlsActivity` | `false` | — |
| `com.google.android.apps.youtube.app.settings.SettingsActivity` | `false` | — |
| `com.google.android.apps.youtube.app.vr.LaunchYouTubeVrActivity` | `false` | — |
| `com.google.android.apps.youtube.app.watchwhile.MainActivity` | `false` | — |
| `com.google.android.apps.youtube.app.application.InternalShell_HomeActivity` | `false` | — |
| `com.google.android.apps.youtube.app.application.Shell_HomeActivity` | `true` | — |
| `com.google.android.youtube.HomeActivity` | `true` | — |
| `com.google.android.youtube.app.application.Shell$HomeActivity` | `true` | — |
| `com.google.android.youtube.app.honeycomb.Shell$HomeActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.google.android.apps.youtube.app.watchwhile.WatchWhileActivity` | `true` | `android.intent.action.SEARCH`, `android.intent.category.DEFAULT`, `com.google.android.apps.wellbeing.action.VIEW_WIND_DOWN_STATE_CONFIGURATION_SETTINGS` |

*...and 31 additional activities omitted for brevity.*

### Services (`36`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.libraries.mdi.download.foreground.sting.ForegroundDownloadService` | `false` | — |
| `com.google.android.libraries.youtube.offline.transfer.service.OfflineKeepAliveService` | `false` | — |
| `com.google.android.libraries.youtube.upload.service.UploadService` | `false` | — |
| `com.google.android.libraries.youtube.player.background.service.BackgroundPlayerService` | `false` | — |
| `com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService` | `false` | — |
| `com.google.android.apps.youtube.app.common.devicecapabilities.devicecapabilitytest.GlCapabilityCheckService` | `false` | `android.intent.action.TEST`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.youtube.app.common.devicecapabilities.devicecapabilitytest.XenoCapabilityCheckService` | `false` | `android.intent.action.TEST`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.youtube.app.common.devicecapabilities.devicecapabilitytest.MediaEngineCapabilityCheckService` | `false` | `android.intent.action.TEST`, `android.intent.category.DEFAULT` |
| `com.google.android.apps.youtube.app.common.notification.FcmMessageListenerService` | `false` | — |
| `com.google.android.apps.youtube.app.extensions.mediabrowser.impl.MainAppMediaBrowserService` | `true` | — |
| `com.google.android.gms.measurement.AppMeasurementService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementJobService` | `false` | — |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `com.google.android.libraries.directboot.DirectBootHelperService` | `false` | — |
| `android.support.v7.app.AppLocalesMetadataHolderService` | `false` | — |
| `com.google.android.libraries.mediaprovenance.service.MediaProvenanceService` | `false` | `com.google.android.libraries.mediaprovenance.action.BIND_MEDIA_PROVENANCE_SERVICE` |
| `com.google.mlkit.common.internal.MlKitComponentDiscoveryService` | `false` | — |
| `com.google.android.libraries.notifications.entrypoints.scheduled.ScheduledTaskService` | `false` | — |
| `com.google.android.libraries.notifications.platform.executor.impl.GnpExecutorApiService` | `false` | — |
| `com.google.android.libraries.youtube.account.service.AccountsChangedJobIntentService` | `false` | — |
| `com.google.android.libraries.youtube.creation.composition.service.TransferService` | `false` | — |
| `com.google.android.libraries.youtube.creation.publish.ClientSideRenderingService` | `false` | — |
| `com.google.android.libraries.youtube.creation.trim.SegmentProcessingService` | `false` | — |
| `com.google.android.libraries.youtube.livecreation.screencast.ScreencastHostService` | `false` | — |
| `com.google.android.libraries.youtube.mdx.mediaroute.providerservice.MdxMediaRouteProviderService` | `false` | — |
| `com.google.android.libraries.youtube.mdx.mediaroute.service.RemotePlaybackControlsService` | `false` | — |
| `com.google.android.libraries.youtube.offline.transfer.service.OfflineUserInitiatedDataTransferJobService` | `false` | — |
| `com.google.apps.tiktok.concurrent.AndroidFuturesService` | `false` | — |
| `com.google.apps.tiktok.concurrent.InternalForegroundService` | `false` | — |
| `android.net.http.MetaDataHolder` | `false` | — |
| `com.google.firebase.messaging.FirebaseMessagingService` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `com.google.android.build.data.PropertiesServiceHolder` | `false` | — |
| `app.morphe.extension.youtube.cast.CastAdFreeService` | `false` | — |

### Broadcast Receivers (`25`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.libraries.youtube.upload.service.UploadsBootReceiver` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `com.google.android.libraries.youtube.player.ui.mediasession.MediaButtonIntentReceiverProvider$DefaultMediaButtonIntentReceiver` | `true` | `android.intent.action.MEDIA_BUTTON` |
| `com.google.android.libraries.youtube.notification.NotificationInteractionBroadcastReceiver` | `false` | — |
| `com.google.android.apps.youtube.app.application.backup.PackageReplacedReceiver` | `false` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.android.apps.youtube.app.widget.YtQuickActionsWidgetProvider` | `false` | `android.appwidget.action.APPWIDGET_UPDATE` |
| `com.google.android.apps.youtube.app.widget.YtSearchWidgetProvider` | `false` | `android.appwidget.action.APPWIDGET_UPDATE` |
| `com.google.android.gms.measurement.AppMeasurementReceiver` | `false` | — |
| `com.google.android.libraries.notifications.entrypoints.systemtray.SystemTrayBroadcastReceiver` | `false` | — |
| `com.google.android.libraries.performance.primes.transmitter.LifeboatReceiver` | `false` | — |
| `com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver` | `true` | `android.accounts.action.ACCOUNT_REMOVED` |
| `com.google.android.libraries.phenotype.client.stable.PhenotypeUpdateBackgroundBroadcastReceiver` | `true` | — |
| `com.google.android.libraries.youtube.account.service.AccountsChangedReceiver` | `true` | — |
| `com.google.android.libraries.youtube.common.locale.LocaleChangedBroadcastReceiver` | `true` | `android.intent.action.LOCALE_CHANGED` |
| `com.google.android.libraries.youtube.mdx.background.MdxBackgroundScanBootReceiver` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `com.google.android.libraries.youtube.mdx.background.MdxBackgroundPlaybackBroadcastReceiver` | `false` | — |
| `androidx.mediarouter.media.MediaTransferReceiver` | `false` | — |
| `com.google.android.libraries.youtube.mdx.notification.continueontv.ContinueWatchingOnTvNotificationBroadcastReceiver` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `com.google.android.libraries.youtube.rendering.customtabs.CustomTabsReceiver` | `false` | — |
| `com.google.android.libraries.youtube.share.endpoint.ShareLoggingBroadcastReceiver` | `false` | — |
| `com.google.firebase.iid.FirebaseInstanceIdReceiver` | `true` | `com.google.android.c2dm.intent.RECEIVE` |
| `androidx.car.app.notification.CarAppNotificationBroadcastReceiver` | `false` | — |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |
| `app.morphe.extension.youtube.patches.VideoDelayReceiver` | `true` | — |

### Content Providers (`7`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.car.app.connection.provider` | `implicit` | — |
| `androidx.lifecycle.ProcessLifecycleOwnerInitializer` | `false` | — |
| `com.google.android.apps.youtube.app.common.util.MainAppFileProviderCompat` | `false` | — |
| `com.google.android.apps.youtube.app.search.suggest.YouTubeSuggestionProvider` | `false` | — |
| `com.google.mlkit.common.internal.MlKitInitProvider` | `false` | — |
| `com.google.android.libraries.notifications.platform.media.GnpFileProvider` | `false` | — |
| `com.google.android.libraries.user.profile.photopicker.common.fileprovider.PhotoPickerFileProvider` | `false` | — |

### Custom Permissions Declared

- `android.max_aspect`
- `com.google.android.apps.youtube.app.YouTubeTikTokRoot_Application`
- `com.google.android.apps.youtube.config.BuildType`
- `com.google.android.backup.api_key`
- `com.google.android.youtube.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.google.android.youtube.permission.C2D_MESSAGE`
- `to.dualscreen`

### Shared & Native Library Dependencies

- `android.ext.adservices`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `libopenxr.google.so`
- `org.apache.http.legacy`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `ro.vendor.api_level`
- `ro.vendor.build.fingerprint`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/devices/system/cpu/`
- `/sys/devices/system/cpu/possible`
- `/sys/devices/system/cpu/present`

### ContentProvider URIs

- `content://androidx.car.app.connection`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.sec.badge/apps`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.BADGE_COUNT_UPDATE`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DIAL`
- `android.intent.action.EDIT`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.HEADSET_PLUG`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.LOCKED_BOOT_COMPLETED`
- `android.intent.action.MAIN`
- `android.intent.action.MANAGE_NETWORK_USAGE`
- `android.intent.action.MEDIA_BUTTON`
- `android.intent.action.MEDIA_MOUNTED`
- `android.intent.action.MEDIA_SEARCH`
- `android.intent.action.MEDIA_UNMOUNTED`
- `android.intent.action.MY_PACKAGE_REPLACED`
- `android.intent.action.MY_PACKAGE_SUSPENDED`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.OPEN_DOCUMENT_TREE`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_REMOVED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`185`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libGfxPluginCardboard_only_gles2.so` | `117.7 KB` |
| `lib/arm64-v8a/libandroid_gif_drawable_jni.so` | `34.8 KB` |
| `lib/arm64-v8a/libandroidx.graphics.path.so` | `9.7 KB` |
| `lib/arm64-v8a/libavif_android.so` | `929.3 KB` |
| `lib/arm64-v8a/libc2pa_embedder.so` | `18.2 KB` |
| `lib/arm64-v8a/libc2pajni_prod.so` | `18.2 KB` |
| `lib/arm64-v8a/libcardboard_sdk_jni.so` | `117.6 KB` |
| `lib/arm64-v8a/libcomposition.so` | `18.2 KB` |
| `lib/arm64-v8a/libcronet.151.0.7922.83.so` | `6.82 MB` |
| `lib/arm64-v8a/libdatastore_shared_counter.so` | `10.4 KB` |
| `lib/arm64-v8a/libdav1dJNI.so` | `729.5 KB` |
| `lib/arm64-v8a/libdrishti_jni_native.so` | `18.2 KB` |
| `lib/arm64-v8a/libelements.so` | `18.3 KB` |
| `lib/arm64-v8a/libelements2.so` | `18.2 KB` |
| `lib/arm64-v8a/libenvoy_jni.so` | `18.2 KB` |
| `lib/arm64-v8a/libfaceviewer_jni_native.so` | `18.2 KB` |
| `lib/arm64-v8a/libfilterframework_jni.so` | `67.7 KB` |
| `lib/arm64-v8a/libframesequence.so` | `261.5 KB` |
| `lib/arm64-v8a/libgoogle3.so` | `62.22 MB` |
| `lib/arm64-v8a/libgvr_audio.so` | `843.9 KB` |
| `lib/arm64-v8a/libimage_processing_util_jni.so` | `31.8 KB` |
| `lib/arm64-v8a/libjingle_peerconnection_so.so` | `18.2 KB` |
| `lib/arm64-v8a/liblogsampler.so` | `18.2 KB` |
| `lib/arm64-v8a/libmemorymappedbufferjni.so` | `18.2 KB` |
| `lib/arm64-v8a/libmutatecomposition.so` | `18.2 KB` |
| `lib/arm64-v8a/libnative_crash_handler_jni.so` | `51.8 KB` |
| `lib/arm64-v8a/libnativecrashdetectorutil.so` | `18.2 KB` |
| `lib/arm64-v8a/libopusV2JNI.so` | `165.1 KB` |
| `lib/arm64-v8a/libplatypus.so` | `18.2 KB` |
| `lib/arm64-v8a/librenderer_gl_android.so` | `18.0 KB` |
| `lib/arm64-v8a/libresampler.so` | `351.6 KB` |
| `lib/arm64-v8a/librive-android.so` | `18.3 KB` |
| `lib/arm64-v8a/libsurface_util_jni.so` | `4.8 KB` |
| `lib/arm64-v8a/libvpx.so` | `405.0 KB` |
| `lib/arm64-v8a/libvpxV2JNI.so` | `52.1 KB` |
| `lib/arm64-v8a/libxeno_capabilities_manifest.so` | `18.2 KB` |
| `lib/arm64-v8a/libxmp_data_handler.so` | `18.2 KB` |
| `lib/arm64/libGfxPluginCardboard_only_gles2.so (external)` | `117.7 KB` |
| `lib/arm64/libandroid_gif_drawable_jni.so (external)` | `34.8 KB` |
| `lib/arm64/libandroidx.graphics.path.so (external)` | `9.7 KB` |
| `lib/arm64/libavif_android.so (external)` | `929.3 KB` |
| `lib/arm64/libc2pa_embedder.so (external)` | `18.2 KB` |
| `lib/arm64/libc2pajni_prod.so (external)` | `18.2 KB` |
| `lib/arm64/libcardboard_sdk_jni.so (external)` | `117.6 KB` |
| `lib/arm64/libcomposition.so (external)` | `18.2 KB` |
| `lib/arm64/libcronet.151.0.7922.83.so (external)` | `6.82 MB` |
| `lib/arm64/libdatastore_shared_counter.so (external)` | `10.4 KB` |
| `lib/arm64/libdav1dJNI.so (external)` | `729.5 KB` |
| `lib/arm64/libdrishti_jni_native.so (external)` | `18.2 KB` |
| `lib/arm64/libelements.so (external)` | `18.3 KB` |

### Bundled Assets (`548` total, top 40 shown)

- `assets/YTSans-Medium.otf` (`34.6 KB`)
- `assets/android_builtin_effects_settings.binarypb` (`12.5 KB`)
- `assets/android_shorts_timeline_builtin_effects_settings.binarypb` (`15.6 KB`)
- `assets/art-profile/baseline.prof` (`33.1 KB`)
- `assets/datapush_release_version.binarypb` (`0.0 KB`)
- `assets/dexopt/baseline.prof` (`33.6 KB`)
- `assets/dexopt/baseline.profm` (`1.8 KB`)
- `assets/embedded_filegroups_embedded_datapush_proto.dat` (`146.4 KB`)
- `assets/empty_asset_generated_by_bazel~` (`0.0 KB`)
- `assets/fonts/CarroisGothicSC-Regular.ttf` (`23.2 KB`)
- `assets/fonts/ComingSoon-Regular.ttf` (`47.3 KB`)
- `assets/fonts/DancingScript-Regular.ttf` (`53.6 KB`)
- `assets/fonts/MonoSerif-Regular.ttf` (`36.6 KB`)
- `assets/image_preview_supergraph.binarypb` (`1.9 KB`)
- `assets/kazoo/dream_plasma_overlay_alpha.png` (`6.7 KB`)
- `assets/kazoo/dream_time_blur_weights.png` (`9.4 KB`)
- `assets/kazoo/frame_blurred.png` (`9.8 KB`)
- `assets/kazoo/lut_BEAM.png` (`1.7 KB`)
- `assets/kazoo/lut_BEAM_2.png` (`4.6 KB`)
- `assets/kazoo/lut_BLUSH.png` (`3.8 KB`)
- `assets/kazoo/lut_CRUSH.png` (`3.8 KB`)
- `assets/kazoo/lut_DAWN.png` (`1.9 KB`)
- `assets/kazoo/lut_DOCUMENTARY.png` (`6.0 KB`)
- `assets/kazoo/lut_GLAMOUR.png` (`4.0 KB`)
- `assets/kazoo/lut_GLOW.png` (`4.4 KB`)
- `assets/kazoo/lut_NOIR.png` (`1.6 KB`)
- `assets/kazoo/lut_POP.png` (`4.8 KB`)
- `assets/kazoo/lut_SILVERSCREEN.png` (`2.9 KB`)
- `assets/kazoo/lut_SLATE.png` (`2.2 KB`)
- `assets/kazoo/lut_SUPER8.png` (`4.1 KB`)
- `assets/kazoo/silver_screen_grain.png` (`7.4 KB`)
- `assets/kazoo/super8_frame.png` (`2.2 KB`)
- `assets/kazoo/super8_grain.png` (`7.9 KB`)
- `assets/kazoo/vignette.png` (`12.3 KB`)
- `assets/mainapp_filegroup/_srs_resources_eml_bundle/account_link_button.eml-js_df17ff98d722cab6` (`3.4 KB`)
- `assets/mainapp_filegroup/_srs_resources_eml_bundle/action_button.eml_9fb82559ff232f92` (`2.7 KB`)
- `assets/mainapp_filegroup/_srs_resources_eml_bundle/action_sheet_survey.eml_f2f0eaa1011dc464` (`12.8 KB`)
- `assets/mainapp_filegroup/_srs_resources_eml_bundle/ad_badge.eml_806100c49dc56e08` (`33.1 KB`)
- `assets/mainapp_filegroup/_srs_resources_eml_bundle/advanced_quality_sheet_content.eml-js_c5ce946cbedbe869` (`5.5 KB`)
- `assets/mainapp_filegroup/_srs_resources_eml_bundle/advanced_quality_sheet_content_controller_a9bf14f6685b6642` (`2.5 KB`)

### `res/xml/` Configuration Files (`4`)

- `res/xml/morphe_prefs.xml` (`157712` B)
- `res/xml/morphe_prefs_icons.xml` (`158956` B)
- `res/xml/morphe_prefs_icons_bold.xml` (`158956` B)
- `res/xml/splits0.xml` (`8404` B)

