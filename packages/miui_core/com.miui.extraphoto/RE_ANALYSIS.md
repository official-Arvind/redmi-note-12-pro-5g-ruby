# Deep Reverse Engineering Analysis: `com.miui.extraphoto`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.extraphoto` |
| **Label** | `Bokeh` |
| **APK Path** | `/product/priv-app/ExtraPhotoGlobal/ExtraPhotoGlobal.apk` |
| **APK Size** | `232.45 MB` (`243,745,100` bytes) |
| **SHA-256** | `f38b922c53fdbef5a1a61cc964d123cb6a50393ecd5b0dc1550299f750799412` |
| **Version** | `1.8.7.1.0-global` (code `108070100`) |
| **SDK** | min `N/A` / target `33` |
| **Native ABIs** | `arm64-v8a` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `5,571` | **Methods**: `39,855` | **Fields**: `19,321` | **Strings**: `41,857`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.gms` | `949` |
| `com.bumptech.glide.load` | `358` |
| `com.google.firebase.crashlytics` | `278` |
| `com.google.android.datatransport` | `249` |
| `com.miui.extraphoto.docphoto` | `185` |
| `com.miui.extraphoto.refocus` | `184` |
| `androidx.appcompat.widget` | `159` |
| `com.miui.extraphoto.common` | `152` |
| `androidx.fragment.app` | `124` |
| `com.miui.extraphoto.motionphoto` | `120` |
| `androidx.recyclerview.widget` | `116` |
| `com.google.gson.internal` | `108` |
| `com.miui.mediaeditor.storage` | `91` |
| `com.miui.extraphoto.autocrop` | `90` |
| `miuix.appcompat.internal.app` | `74` |
| `com.airbnb.lottie.model` | `64` |
| `androidx.appcompat.app` | `63` |
| `androidx.core.view` | `62` |
| `miuix.appcompat.internal.view` | `60` |
| `miuix.appcompat.app.floatingactivity` | `52` |
| `miuix.appcompat.app` | `51` |
| `androidx.lifecycle` | `46` |
| `com.airbnb.lottie.animation` | `46` |
| `com.airbnb.lottie.parser` | `44` |
| `androidx.appcompat.view.menu` | `43` |
| `com.google.firebase.components` | `43` |
| `com.airbnb.lottie` | `42` |
| `androidx.constraintlayout.core.widgets` | `41` |
| `com.google.firebase.installations` | `40` |
| `miuix.pickerwidget.widget` | `39` |
| `miuix.animation.controller` | `37` |
| `com.google.gson` | `35` |
| `miuix.animation` | `35` |
| `miuix.overscroller.internal.dynamicanimation` | `35` |
| `miuix.animation.property` | `33` |

### AIDL / Binder IPC Stubs

- `com.google.android.gms.common.internal.IAccountAccessor$Stub`
- `com.google.android.gms.dynamic.IObjectWrapper$Stub`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub$Proxy`
- `miuix.appcompat.app.floatingactivity.multiapp.IServiceNotify$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `7` | **Services**: `5` | **Receivers**: `2` | **Providers**: `2`
- **Uses Permissions**: `17` | **Custom Permissions**: `1` | **Shared Libraries**: `15`

### Activities (`7`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.extraphoto.docphoto.document.DocPhotoActivity` | `true` | `com.miui.extraphoto.action.VIEW_DOCUMENT_PHOTO`, `android.intent.category.DEFAULT`, `android.intent.category.ALTERNATIVE` |
| `com.miui.extraphoto.docphoto.document.DocPhotoPostProcessingActivity` | `true` | `com.miui.extraphoto.action.EDIT_DOCUMENT_PHOTO`, `android.intent.category.DEFAULT`, `android.intent.category.ALTERNATIVE` |
| `com.miui.extraphoto.docphoto.idcard.IDCardPhotoPostProcessingActivity` | `true` | `com.miui.extraphoto.action.EDIT_IDCARD_PHOTO`, `android.intent.category.DEFAULT`, `android.intent.category.ALTERNATIVE` |
| `com.miui.extraphoto.motionphoto.MotionPhotoActivity` | `true` | `com.miui.extraphoto.action.MOTION_PHOTO_REPICK`, `android.intent.category.DEFAULT`, `android.intent.category.ALTERNATIVE` |
| `com.miui.extraphoto.refocus.RefocusActivity` | `true` | `com.miui.extraphoto.action.VIEW_ADVANCED_REFOCUS`, `android.intent.category.DEFAULT`, `android.intent.category.ALTERNATIVE` |
| `com.miui.extraphoto.autocrop.AutoCropActivity` | `true` | `com.miui.extraphoto.action.VIEW_AUTO_CROP`, `android.intent.category.DEFAULT`, `android.intent.category.ALTERNATIVE` |
| `com.miui.extraphoto.common.permission.StoragePermissionGuideActivity` | `implicit` | — |

### Services (`5`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementJobService` | `false` | — |
| `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery` | `false` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService` | `false` | — |

### Broadcast Receivers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.gms.measurement.AppMeasurementReceiver` | `false` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |

### Content Providers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.extraphoto.AccessProvider` | `true` | — |
| `com.google.firebase.provider.FirebaseInitProvider` | `false` | — |

### Custom Permissions Declared

- `com.miui.extraphoto.permission.EXTRA_PHOTO`

### Shared & Native Library Dependencies

- `android.max_aspect`
- `extraphoto_api_version_code`
- `firebaseMappingFileId`
- `gson.jar`
- `libOpenCL.so`
- `libcdsprpc.so`
- `libmialgo_ai_vision.so`
- `libmialgo_utils.so`
- `miui.supportRequiredModifiable`
- `notch.config`
- `required_permissions`
- `revision`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.vendor.EnableP3ColorSpace`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryscale`
- `ro.miui.notch`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.font.mi_font_path`
- `ro.miui.ui.version.code`
- `ro.product.device`
- `ro.product.mod_device`
- `ro.vendor.display.dynamic_refresh_rate`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/devices/system/cpu/`

### ContentProvider URIs

- `content://com.android.externalstorage.documents/document/`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.miui.gallery.mediaeditor.authority`

### Framework / Broadcast Actions

- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.OPEN_DOCUMENT_TREE`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SEARCH`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`
- `com.miui.gallery.action.EDITOR_RETURN`
- `com.miui.gallery.action.IMAGE_PREPARED`
- `miui.intent.action.APP_PERM_EDITOR`
- `miui.intent.action.MEDIA_SCANNER_SCAN_FOLDER`
- `miui.intent.action.PRIORITY_STORAGE`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`46`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libMNN.so` | `3.94 MB` |
| `lib/arm64-v8a/libauto_crop_c++_shared.so` | `954.4 KB` |
| `lib/arm64-v8a/libautocrop.so` | `410.0 KB` |
| `lib/arm64-v8a/libc++_shared.so` | `954.4 KB` |
| `lib/arm64-v8a/libcommon.so` | `5.7 KB` |
| `lib/arm64-v8a/libdoc_photo_c++_shared.so` | `1.01 MB` |
| `lib/arm64-v8a/libdoc_photo_process.so` | `23.87 MB` |
| `lib/arm64-v8a/libgallery_arcsoft_dualcam_refocus.so` | `3.42 MB` |
| `lib/arm64-v8a/libgallery_arcsoft_portrait_lighting.so` | `14.93 MB` |
| `lib/arm64-v8a/libgallery_arcsoft_portrait_lighting_c.so` | `11.16 MB` |
| `lib/arm64-v8a/libgallery_mpbase.so` | `5.1 KB` |
| `lib/arm64-v8a/libmegvii_bokeh_jni.so` | `254.0 KB` |
| `lib/arm64-v8a/libmialgo_ai_vision.so` | `234.3 KB` |
| `lib/arm64-v8a/libmialgo_autocrop_mtk.so` | `652.9 KB` |
| `lib/arm64-v8a/libmialgo_autocrop_qcom.so` | `717.3 KB` |
| `lib/arm64-v8a/libmialgo_portrait.so` | `766.2 KB` |
| `lib/arm64-v8a/libmialgo_utils_extraphoto.so` | `1.00 MB` |
| `lib/arm64-v8a/libmialgo_utils_mtk.so` | `130.2 KB` |
| `lib/arm64-v8a/libmibokeh_gallery.so` | `8.16 MB` |
| `lib/arm64-v8a/libmibokeh_gallery_mtk.so` | `7.73 MB` |
| `lib/arm64-v8a/libmibrain_relighting_jni.so` | `206.1 KB` |
| `lib/arm64-v8a/libmicamera_dual_bokeh_jni.so` | `214.1 KB` |
| `lib/arm64-v8a/libmiphone_bokeh_dynSpot.so` | `1.99 MB` |
| `lib/arm64-v8a/libmiphone_bokeh_effect.so` | `3.44 MB` |
| `lib/arm64-v8a/libmiphone_bokeh_effect_mtk.so` | `2.87 MB` |
| `lib/arm64-v8a/libmiphone_bokeh_gpf.so` | `732.2 KB` |
| `lib/arm64-v8a/libmiphone_bokeh_gpf_mtk.so` | `600.1 KB` |
| `lib/arm64-v8a/libmiphone_bokeh_proc.so` | `2.31 MB` |
| `lib/arm64-v8a/libmiphone_bokeh_proc_mtk.so` | `1.73 MB` |
| `lib/arm64-v8a/libmiphone_refocus_bokeh.so` | `5.02 MB` |
| `lib/arm64-v8a/libmisr.so` | `3.68 MB` |
| `lib/arm64-v8a/libmisr_mtk.so` | `4.97 MB` |
| `lib/arm64-v8a/libmiuiblursdk.so` | `930.4 KB` |
| `lib/arm64-v8a/libmotion_photo.so` | `21.9 KB` |
| `lib/arm64-v8a/libmotion_photo_c++_shared.so` | `1.01 MB` |
| `lib/arm64-v8a/libmotion_photo_mace.so` | `3.34 MB` |
| `lib/arm64-v8a/libmotion_photo_mtk.so` | `21.9 KB` |
| `lib/arm64-v8a/librefocus.so` | `214.1 KB` |
| `lib/arm64-v8a/librefocus_meitu.so` | `206.1 KB` |
| `lib/arm64-v8a/librefocus_mibokeh.so` | `210.1 KB` |
| `lib/arm64-v8a/librefocus_mibokeh_mtk.so` | `210.1 KB` |
| `lib/arm64-v8a/librelight_only_extraphoto.so` | `87.67 MB` |
| `lib/arm64-v8a/libselection.so` | `1.71 MB` |
| `lib/arm64-v8a/libselection_mtk.so` | `1.75 MB` |
| `lib/arm64-v8a/libwa_refocus_extraphoto.so` | `8.51 MB` |
| `lib/arm64-v8a/libyuv.so` | `569.8 KB` |

### Bundled Assets (`67` total, top 40 shown)

- `assets/autocrop_mnn_0914/aivsModel_15494FBF` (`1.80 MB`)
- `assets/autocrop_mnn_0914/aivsModel_6B25518A` (`3.38 MB`)
- `assets/autocrop_mnn_0914/aivsModel_A5C02A3B` (`1.55 MB`)
- `assets/common/doc_photo/doc_model/dlc/document_model.dlc` (`349.4 KB`)
- `assets/icc/mi_dci_p3.icc` (`0.6 KB`)
- `assets/refocus/dynamic/00_effect_none/config.json` (`0.1 KB`)
- `assets/refocus/dynamic/00_effect_none/icon.png` (`1.3 KB`)
- `assets/refocus/dynamic/01_motion_ring/config.json` (`0.3 KB`)
- `assets/refocus/dynamic/01_motion_ring/icon.png` (`1.4 KB`)
- `assets/refocus/dynamic/02_motion_degree/config.json` (`0.2 KB`)
- `assets/refocus/dynamic/02_motion_degree/icon.png` (`0.4 KB`)
- `assets/refocus/dynamic/03_motion_ring/config.json` (`0.3 KB`)
- `assets/refocus/dynamic/03_motion_ring/icon.png` (`3.8 KB`)
- `assets/refocus/dynamic/04_effect_basic/config.json` (`0.2 KB`)
- `assets/refocus/dynamic/04_effect_basic/icon.png` (`1.4 KB`)
- `assets/refocus/dynamic/04_effect_basic/mask.png` (`18.0 KB`)
- `assets/refocus/dynamic/05_effect_heart/config.json` (`0.2 KB`)
- `assets/refocus/dynamic/05_effect_heart/icon.png` (`0.9 KB`)
- `assets/refocus/dynamic/05_effect_heart/mask.png` (`18.2 KB`)
- `assets/refocus/dynamic/06_effect_star/config.json` (`0.2 KB`)
- `assets/refocus/dynamic/06_effect_star/icon.png` (`0.6 KB`)
- `assets/refocus/dynamic/06_effect_star/mask.png` (`21.2 KB`)
- `assets/refocus/micamera_dual_bokeh/dualcam_bokeh_params.json` (`3.5 KB`)
- `assets/refocus/movie_relighting/00_effect_basic/config.json` (`0.1 KB`)
- `assets/refocus/movie_relighting/00_effect_basic/icon.png` (`2.2 KB`)
- `assets/refocus/movie_relighting/01_effect_basic/config.json` (`0.2 KB`)
- `assets/refocus/movie_relighting/01_effect_basic/icon.png` (`31.8 KB`)
- `assets/refocus/movie_relighting/02_effect_basic/config.json` (`0.2 KB`)
- `assets/refocus/movie_relighting/02_effect_basic/icon.png` (`68.5 KB`)
- `assets/refocus/movie_relighting/03_effect_basic/config.json` (`0.3 KB`)
- `assets/refocus/movie_relighting/03_effect_basic/icon.png` (`21.7 KB`)
- `assets/refocus/movie_relighting/04_effect_basic/config.json` (`0.2 KB`)
- `assets/refocus/movie_relighting/04_effect_basic/icon.png` (`39.9 KB`)
- `assets/refocus/movie_relighting/05_effect_basic/config.json` (`0.2 KB`)
- `assets/refocus/movie_relighting/05_effect_basic/icon.png` (`46.9 KB`)
- `assets/refocus/movie_relighting/06_effect_basic/config.json` (`0.2 KB`)
- `assets/refocus/movie_relighting/06_effect_basic/icon.png` (`41.8 KB`)
- `assets/refocus/movie_relighting/07_effect_basic/config.json` (`0.2 KB`)
- `assets/refocus/movie_relighting/07_effect_basic/icon.png` (`35.8 KB`)
- `assets/refocus/movie_relighting/08_effect_basic/config.json` (`0.2 KB`)

