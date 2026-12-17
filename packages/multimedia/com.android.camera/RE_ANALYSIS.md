# Deep Reverse Engineering Analysis: `com.android.camera`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `multimedia` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.camera` |
| **Label** | `Camera` |
| **APK Path** | `/product/priv-app/MiuiCamera/MiuiCamera.apk` |
| **APK Size** | `174.82 MB` (`183,308,137` bytes) |
| **SHA-256** | `140aff4e7d1f182d6c9fea9d04e847020e308a565c36d32379f1ba9b333e80d0` |
| **Version** | `5.1.001370.1` (code `510013701`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `6`
- **Total Classes**: `38,857` | **Methods**: `384,996` | **Fields**: `263,659` | **Strings**: `367,618`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.gms` | `2437` |
| `com.google.android.exoplayer2` | `2270` |
| `com.xiaomi.ai.api` | `1468` |
| `com.android.camera.fragment` | `1299` |
| `org.apache.xmlbeans.impl` | `1293` |
| `io.reactivex.internal.operators` | `1165` |
| `com.android.camera.module` | `874` |
| `com.google.common.collect` | `833` |
| `org.openxmlformats.schemas.drawingml` | `776` |
| `com.android.camera2.vendortag` | `668` |
| `org.apache.poi.ss` | `549` |
| `org.openxmlformats.schemas.wordprocessingml` | `489` |
| `org.openxmlformats.schemas.spreadsheetml` | `475` |
| `org.apache.poi.hssf` | `463` |
| `com.android.camera.ui` | `459` |
| `com.bumptech.glide.load` | `393` |
| `com.android.camera.dualvideo` | `377` |
| `com.faceunity.core.avatar` | `363` |
| `com.google.protobuf` | `358` |
| `com.google.firebase.crashlytics` | `353` |
| `com.xiaomi.mimoji.mimojifu2` | `336` |
| `com.google.common.util` | `311` |
| `com.google.android.datatransport` | `308` |
| `com.fasterxml.jackson.databind` | `306` |
| `com.android.camera` | `301` |
| `com.faceunity.core.support` | `275` |
| `com.android.camera.features` | `266` |
| `OoooO00` | `258` |
| `com.android.camera2.compat` | `240` |
| `org.apache.poi.hwpf` | `229` |
| `com.android.camera2` | `225` |
| `androidx.core.view` | `220` |
| `androidx.recyclerview.widget` | `211` |
| `androidx.appcompat.widget` | `199` |
| `org.apache.poi.xslf` | `192` |

### AIDL / Binder IPC Stubs

- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.media.session.IMediaControllerCallback$Stub`
- `android.support.v4.media.session.IMediaControllerCallback$Stub$Proxy`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$Proxy`
- `com.android.camera.module.impl.component.IMiuiMultiDisplayManager$Stub`
- `com.android.camera.module.impl.component.IMiuiMultiDisplayManager$Stub$Proxy`
- `com.android.camera.module.impl.component.IMiuiSubScreenManager$Stub`
- `com.android.camera.module.impl.component.IMiuiSubScreenManager$Stub$Proxy`
- `com.google.android.gms.common.api.internal.IStatusCallback$Stub`
- `com.google.android.gms.common.internal.IAccountAccessor$Stub`
- `com.google.android.gms.common.internal.ICancelToken$Stub`
- `com.google.android.gms.common.internal.IGmsServiceBroker$Stub`
- `com.google.android.gms.dynamic.IFragmentWrapper$Stub`
- `com.google.android.gms.dynamic.IObjectWrapper$Stub`
- `com.iqiyi.android.qigsaw.core.splitinstall.protocol.ISplitInstallService$Stub`
- `com.iqiyi.android.qigsaw.core.splitinstall.protocol.ISplitInstallService$Stub$Proxy`
- `com.iqiyi.android.qigsaw.core.splitinstall.protocol.ISplitInstallServiceCallback$Stub`
- `com.iqiyi.android.qigsaw.core.splitinstall.protocol.ISplitInstallServiceCallback$Stub$Proxy`
- `com.xiaomi.camera.rcs.BluetoothListener$Callback$Stub`
- `com.xiaomi.camera.rcs.IRemoteControl$Stub`
- `com.xiaomi.camera.rcs.IRemoteControl$Stub$Proxy`
- `com.xiaomi.camera.rcs.IRemoteControlClient$Stub`
- `com.xiaomi.camera.rcs.IRemoteControlClient$Stub$Proxy`
- `com.xiaomi.mi_connect_service.IApStateCallback$Stub`
- `com.xiaomi.mi_connect_service.IApStateCallback$Stub$Proxy`
- `com.xiaomi.mi_connect_service.IConnectionCallback$Stub`
- `com.xiaomi.mi_connect_service.IConnectionCallback$Stub$Proxy`
- `com.xiaomi.mi_connect_service.IDeviceMessageListener$Stub`
- `com.xiaomi.mi_connect_service.IDeviceMessageListener$Stub$Proxy`
- `com.xiaomi.mi_connect_service.IDeviceScannerCallback$Stub`
- `com.xiaomi.mi_connect_service.IDeviceScannerCallback$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `23` | **Services**: `13` | **Receivers**: `9` | **Providers**: `7`
- **Uses Permissions**: `77` | **Custom Permissions**: `4` | **Shared Libraries**: `15`

### Activities (`23`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.camera.Camera` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.LAUNCHER` |
| `com.android.camera.VideoCamera` | `true` | `android.media.action.VIDEO_CAMERA`, `android.intent.category.DEFAULT` |
| `com.android.camera.VoiceCamera` | `true` | `android.media.action.VOICE_COMMAND`, `android.intent.category.DEFAULT`, `android.intent.category.VOICE` |
| `com.android.camera.OneShotCamera` | `true` | `android.media.action.IMAGE_CAPTURE`, `android.intent.category.DEFAULT`, `android.media.action.IMAGE_CAPTURE_SECURE` |
| `com.android.camera.AssistantCamera` | `true` | `android.media.action.STILL_IMAGE_CAMERA`, `android.intent.category.DEFAULT`, `android.intent.category.VOICE` |
| `com.android.camera.CameraPreferenceActivity` | `true` | `miui.intent.action.APP_SETTINGS`, `android.intent.action.SEARCH`, `android.service.quicksettings.action.QS_TILE_PREFERENCES` |
| `com.android.camera.fragment.settings.PreferenceExtraActivity` | `true` | `android.intent.action.SEARCH`, `android.service.quicksettings.action.QS_TILE_PREFERENCES`, `android.intent.category.DEFAULT` |
| `com.android.camera.fragment.settings.CustomizationExtraActivity` | `implicit` | — |
| `com.android.camera.fragment.videoprompter.VideoPrompterEditActivity` | `implicit` | — |
| `com.android.camera.privacywatermark.PrivacyWatermarkPrefActivity` | `implicit` | — |
| `com.android.camera.privacywatermark.PrivacyWatermarkEditActivity` | `implicit` | — |
| `com.android.camera.customization.CustomTintActivity` | `implicit` | — |
| `com.android.camera.ModeEditorActivity` | `implicit` | — |
| `com.android.camera.EffectComparison3dDActivity` | `implicit` | — |
| `com.android.camera.fragment.music.LiveMusicActivity` | `implicit` | — |
| `com.android.camera.fragment.vv.VVWorkspaceActivity` | `implicit` | — |
| `com.android.camera.fragment.vlogpro.VPWorkspaceActivity` | `implicit` | — |
| `com.android.camera.WebViewActivity` | `implicit` | — |
| `com.xiaomi.camera.videocast.DiagnoseActivity` | `implicit` | — |
| `com.xiaomi.camera.videocast.AuthoriseActivity` | `implicit` | — |
| `com.xiaomi.camera.videocast.WaitingActivity` | `implicit` | — |
| `com.iqiyi.android.qigsaw.core.DefaultObtainUserConfirmationDialog` | `false` | — |
| `com.google.android.gms.common.api.GoogleApiActivity` | `false` | — |

### Services (`13`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.camera.snap.SnapService` | `false` | — |
| `com.android.camera.statistic.SettingUploadJobService` | `implicit` | — |
| `com.xiaomi.camera.rcs.service.RemoteControlService` | `true` | — |
| `com.xiaomi.camera.videocast.VideoCastService` | `false` | — |
| `com.xiaomi.camera.mivi.MIVIParallelService` | `true` | — |
| `com.xiaomi.camera.videocast.VideoCastTileService` | `true` | `android.service.quicksettings.action.QS_TILE` |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `com.google.mlkit.common.internal.MlKitComponentDiscoveryService` | `false` | — |
| `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery` | `false` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService` | `false` | — |
| `com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitUpdateService` | `false` | — |
| `com.iqiyi.android.qigsaw.core.splitinstall.remote.SplitInstallService` | `false` | — |
| `com.iqiyi.android.qigsaw.core.splitinstall.SplitCleanService` | `false` | — |

### Broadcast Receivers (`9`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.camera.snap.SnapKeyReceiver` | `true` | `miui.intent.action.CAMERA_KEY_BUTTON` |
| `com.android.camera.CameraButtonIntentReceiver` | `true` | `android.intent.action.CAMERA_BUTTON` |
| `com.android.camera.PreloadReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `miui.intent.action.POPUP_UPDOWN_FAILED` |
| `com.android.camera.storage.PriorityStorageBroadcastReceiver` | `true` | `miui.intent.action.PRIORITY_STORAGE`, `miui.intent.extra.PRIORITY_STORAGE_KILL_APP`, `miui.intent.extra.PRIORITY_STORAGE_HIDE` |
| `com.android.camera.preferences.ResetPreferenceBroadcastReceiver` | `true` | `miui.intent.action.RESET_CAMERA_PREF` |
| `com.android.camera2.compat.theme.custom.cv.widget.CameraFiltersWidgetProvider` | `true` | `android.appwidget.action.APPWIDGET_UPDATE` |
| `com.android.camera2.compat.theme.custom.cv.widget.CameraLensWidgetProvider` | `true` | `android.appwidget.action.APPWIDGET_UPDATE` |
| `com.android.camera2.compat.theme.custom.cv.widget.CameraLens2WidgetProvider` | `true` | `android.appwidget.action.APPWIDGET_UPDATE` |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |

### Content Providers (`7`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.camera.settings.CameraSettingsSearchProvider` | `true` | `miui.intent.action.SETTINGS_SEARCH_PROVIDER` |
| `com.android.camera.provider.SplashProvider` | `true` | — |
| `com.android.camera.external.mivi.MiviInfoContentProvider` | `true` | — |
| `androidx.core.content.FileProvider` | `false` | — |
| `com.xiaomi.camera.parallelservice.provider.ParallelProcessProvider` | `true` | — |
| `com.miui.bugreport.logprovider.DumpLogProvider` | `true` | `com.miui.bugreport.intent.ACTION_DUMP_CACHED_LOG` |
| `com.google.firebase.provider.FirebaseInitProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.camera.permission.CAMERA_STATUS`
- `com.android.camera.permission.RESET_PREF`
- `com.android.camera.permission.SPLASH`
- `com.xiaomi.camera.AUX_CONTROL`

### Shared & Native Library Dependencies

- `libOpenCL.so`
- `libSNPE.so`
- `libcamera_algoup_jni.xiaomi.so`
- `libcamera_imagecodec_jni.xiaomi.so`
- `libcamera_ispinterface_jni.xiaomi.so`
- `libcamera_jpegutil_jni.xiaomi.so`
- `libcdsprpc.so`
- `libmialgo_ai_vision.so`
- `libmialgo_utils.so`
- `libmiocr.so`
- `libneuron_adapter.so`
- `libneuron_adapter_mgvi.so`
- `libneuronusdk_adapter.mtk.so`
- `libxmi_slow_motion_mein.so`
- `miui-cameraopt`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `debug.camera.compatsdk.enable`
- `debug.camera.withoutalgo.depthimage.enble`
- `persist.sys.cam_3glowmem_restart`
- `persist.sys.cam_4glowmem_restart`
- `persist.sys.invisible_mode`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.vendor.camera.EnableP3ColorSpace`
- `persist.vendor.camera.mivi.version`
- `persist.vendor.low.cutoff`
- `ro.miui.build.region`
- `ro.miui.cust_variant`
- `ro.miui.customized.region`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryscale`
- `ro.miui.notch`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.font.mi_font_path`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.miui.xms.version`
- `ro.product.device`
- `ro.product.locale.region`
- `ro.product.manufacturer`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.product.model`
- `ro.product.model.real`
- `ro.product.name`
- `ro.vendor.audio.us.proximity`
- `ro.vendor.display.dynamic_refresh_rate`
- `ro.vendor.display.type`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/class/net/eth0/address`
- `/sys/class/net/wlan0/address`
- `/sys/devices/system/cpu/`
- `/vendor/etc/camera`
- `/vendor/etc/camera/dualcamera.png`
- `/vendor/etc/screen_light.xml`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.android.settings.cloud.CloudSettings/cloud_all_data/notify`
- `content://com.arcsoft.content.provider.avatar2.content.provider/`
- `content://com.arcsoft.content.provider.avatar2.content.provider/avatar_db`
- `content://com.lbe.security.miui.autostartmgr`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.analytics.server.AnalyticsProvider/aaid`
- `content://com.miui.riskcontrol/censorResult`
- `content://com.vivo.vms.IdProvider/IdentifierId/OAID`
- `content://com.xiaomi.camera.parallelservice.provider.SpecialTypesProvider/processing`
- `content://downloads/public_downloads`
- `content://media/external/audio/albumart`
- `content://media/external/audio/media/`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.AUTO_REVOKE_PERMISSIONS`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.CREATE_REMINDER`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DOWNLOAD_COMPLETE`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.HEADSET_PLUG`
- `android.intent.action.KEYCODE_POWER_UP`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_BUTTON`
- `android.intent.action.MEDIA_EJECT`
- `android.intent.action.MEDIA_MOUNTED`
- `android.intent.action.MEDIA_SCANNER_FINISHED`
- `android.intent.action.MEDIA_SCANNER_SCAN_FILE`
- `android.intent.action.MEDIA_SCANNER_STARTED`
- `android.intent.action.MEDIA_UNMOUNTED`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.OPEN_DOCUMENT_TREE`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PICK`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.REBOOT`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`32`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libAIPOSE.so` | `1.54 MB` |
| `lib/arm64-v8a/libCameraEffectJNI.so` | `33.4 KB` |
| `lib/arm64-v8a/libDocumentProcess.so` | `9.28 MB` |
| `lib/arm64-v8a/libOCR.so` | `3.78 MB` |
| `lib/arm64-v8a/libYuvWatermark.so` | `9.8 KB` |
| `lib/arm64-v8a/libbarhopper_v3.so` | `4.21 MB` |
| `lib/arm64-v8a/libc++.so` | `822.1 KB` |
| `lib/arm64-v8a/libc++_shared.so` | `890.3 KB` |
| `lib/arm64-v8a/libcamera_memory_util_jni.so` | `786.2 KB` |
| `lib/arm64-v8a/libcamera_mi_handgesture.so` | `30.1 KB` |
| `lib/arm64-v8a/libcamera_requestutil_jni.so` | `1.98 MB` |
| `lib/arm64-v8a/libcamera_video_mein_algo_jni.so` | `9.8 KB` |
| `lib/arm64-v8a/libcamera_yuv_jni.so` | `18.1 KB` |
| `lib/arm64-v8a/libcrashlytics-common.so` | `738.2 KB` |
| `lib/arm64-v8a/libcrashlytics-handler.so` | `181.6 KB` |
| `lib/arm64-v8a/libcrashlytics-trampoline.so` | `4.7 KB` |
| `lib/arm64-v8a/libcrashlytics.so` | `191.0 KB` |
| `lib/arm64-v8a/libdmabufheap.so` | `85.4 KB` |
| `lib/arm64-v8a/libijkffmpeg.so` | `3.55 MB` |
| `lib/arm64-v8a/libijkplayer.so` | `360.4 KB` |
| `lib/arm64-v8a/libijksdl.so` | `470.1 KB` |
| `lib/arm64-v8a/libion.so` | `14.8 KB` |
| `lib/arm64-v8a/libjpeg.so` | `358.0 KB` |
| `lib/arm64-v8a/libmialgo_saliency.so` | `829.5 KB` |
| `lib/arm64-v8a/libmialgo_saliency_jni.so` | `66.0 KB` |
| `lib/arm64-v8a/libmiuiblursdk.so` | `930.4 KB` |
| `lib/arm64-v8a/libmulti-wakeup-engine.so` | `3.35 MB` |
| `lib/arm64-v8a/libtailor.so` | `222.1 KB` |
| `lib/arm64-v8a/libturbojpeg.so` | `458.3 KB` |
| `lib/arm64-v8a/libvideo_extra_color_converter.so` | `9.5 KB` |
| `lib/arm64-v8a/libvideo_extra_interpolator.so` | `697.6 KB` |
| `lib/arm64-v8a/libyuv.so` | `409.8 KB` |

### Bundled Assets (`86` total, top 40 shown)

- `assets/ambilight/ambilight_parameter.xml` (`2.2 KB`)
- `assets/ambilight/apollo/ambilight_parameter.xml` (`2.2 KB`)
- `assets/ambilight/gauguin/ambilight_parameter.xml` (`2.2 KB`)
- `assets/ambilight/surya/ambilight_parameter.xml` (`2.2 KB`)
- `assets/authpack/authpack.bin` (`1.1 KB`)
- `assets/clone_freeze_frame_mode_use_guide_cv.mp4` (`902.2 KB`)
- `assets/clone_freeze_frame_mode_use_guide_en_cv.mp4` (`904.6 KB`)
- `assets/clone_photo_mode_use_guide_cv.mp4` (`632.1 KB`)
- `assets/clone_photo_mode_use_guide_en_cv.mp4` (`634.0 KB`)
- `assets/clone_video_mode_use_guide_cv.mp4` (`1.34 MB`)
- `assets/clone_video_mode_use_guide_en_cv.mp4` (`1.34 MB`)
- `assets/dollyzoom/dolly_zoom_mode_use_guide_cv.mp4` (`871.7 KB`)
- `assets/dollyzoom/dolly_zoom_mode_use_guide_en_cv.mp4` (`900.2 KB`)
- `assets/effect/light_effect/BRIGHT_RED.webp` (`23.3 KB`)
- `assets/effect/light_effect/DARK.webp` (`0.3 KB`)
- `assets/effect/light_effect/DAZZLING.webp` (`37.2 KB`)
- `assets/effect/light_effect/DREAMLAND.webp` (`20.7 KB`)
- `assets/effect/light_effect/GORGEOUS.webp` (`28.3 KB`)
- `assets/effect/light_effect/LANSHAN.webp` (`63.1 KB`)
- `assets/effect/light_effect/NEON.webp` (`15.6 KB`)
- `assets/effect/light_effect/NOSTALGIA.webp` (`16.3 KB`)
- `assets/effect/light_effect/NOSTALGIA_NOISE.webp` (`435.0 KB`)
- `assets/effect/light_effect/PHANTOM.webp` (`40.5 KB`)
- `assets/effect/light_effect/RAINBOW.webp` (`30.6 KB`)
- `assets/features/cam_plugin.xml` (`4.2 KB`)
- `assets/features/f3m_cam_plugin.xml` (`0.1 KB`)
- `assets/filter/normal/madrid_dark.png` (`90.6 KB`)
- `assets/fonts/LG1055-Light.ttf` (`54.2 KB`)
- `assets/gif_subtitle/3336a65c52528c9c368e942d3dd307f8-le64.cache-3` (`343.1 KB`)
- `assets/hand_gesture_model/gesture_detect.mnn` (`457.8 KB`)
- `assets/hand_gesture_model/gesture_landmark.mnn` (`353.0 KB`)
- `assets/hand_gesture_model/hand_tracker.mnn` (`272.4 KB`)
- `assets/iauth-dev.properties` (`0.4 KB`)
- `assets/iauth.properties` (`0.3 KB`)
- `assets/icc/wcg.icc` (`0.6 KB`)
- `assets/mlkit_barcode_models/barcode_ssd_mobilenet_v1_dmp25_quant.tflite` (`381.3 KB`)
- `assets/mlkit_barcode_models/oned_auto_regressor_mobile.tflite` (`208.9 KB`)
- `assets/mlkit_barcode_models/oned_feature_extractor_mobile.tflite` (`270.1 KB`)
- `assets/qigsaw_5.0.0.0_2.0.json` (`16.1 KB`)
- `assets/shading_script/cv_style.c` (`1.0 KB`)

