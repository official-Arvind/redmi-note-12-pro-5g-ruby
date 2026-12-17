# Deep Reverse Engineering Analysis: `com.miui.mediaviewer`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.mediaviewer` |
| **Label** | `Media viewer` |
| **APK Path** | `/product/app/MediaViewerGlobal/MediaViewerGlobal.apk` |
| **APK Size** | `46.22 MB` (`48,469,982` bytes) |
| **SHA-256** | `3edc6ff82ed98ae80dd090fc89aff11a4db46b155e75c345767abc66ae183df1` |
| **Version** | `v2025013002(MediaViewer-Global-ROM)` (code `2025013002`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `5,499` | **Methods**: `40,877` | **Fields**: `38,948` | **Strings**: `47,143`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.miui.video.gallery` | `652` |
| `androidx.appcompat.widget` | `157` |
| `android.support.v4.media` | `131` |
| `com.google.gson.internal` | `128` |
| `com.google.android.material` | `122` |
| `androidx.fragment.app` | `116` |
| `androidx.recyclerview.widget` | `114` |
| `org.jcodec.containers.mp4` | `107` |
| `org.videolan.libvlc` | `101` |
| `retrofit2` | `84` |
| `k0` | `76` |
| `okhttp3` | `76` |
| `miuix.appcompat.internal.app` | `75` |
| `y1` | `71` |
| `miuix.appcompat.app` | `69` |
| `tv.danmaku.ijk.media` | `64` |
| `d4` | `62` |
| `androidx.lifecycle` | `61` |
| `miuix.appcompat.internal.view` | `54` |
| `u1` | `54` |
| `z0` | `54` |
| `miuix.animation.controller` | `53` |
| `androidx.appcompat.app` | `52` |
| `miuix.animation.internal` | `46` |
| `miuix.animation` | `44` |
| `okio` | `44` |
| `t` | `44` |
| `com.miui.base.common` | `43` |
| `b2` | `41` |
| `com.google.gson` | `40` |
| `com.airbnb.lottie` | `39` |
| `okhttp3.internal.http2` | `39` |
| `miuix.animation.property` | `37` |
| `androidx.media` | `36` |
| `com.danikula.galleryvideocache` | `36` |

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
- `com.miui.video.localvideoplayer.VideoFrameInterface$Stub`
- `com.miui.video.localvideoplayer.VideoFrameInterface$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `3` | **Services**: `1` | **Receivers**: `0` | **Providers**: `3`
- **Uses Permissions**: `22` | **Custom Permissions**: `0` | **Shared Libraries**: `6`

### Activities (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.video.gallery.galleryvideo.FrameLocalPlayActivity` | `true` | `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.miui.video.gallery.galleryvideo.GalleryEditActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.video.mediaplayer.VideoPlayerActivity` | `true` | `android.intent.category.DEFAULT` |

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.video.localvideoplayer.VideoFrameService` | `true` | — |

### Content Providers (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `` | `implicit` | — |
| `com.miui.base.utils.MediaViewFileProvider` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `cardview`
- `libmialgo_utils.so`
- `libxmi_slow_motion_mein.so`
- `recyclerview_card`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_optimization`
- `persist.sys.miui_resolution`
- `persist.sys.modem`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.support_view_smoothcorner`
- `persist.sys.user_mode`
- `persist.vendor.EnableP3ColorSpace`
- `ro.miui.cts`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.notch`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.font.mi_font_path`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.miui.userdata_version`
- `ro.product.board`
- `ro.product.brand`
- `ro.product.manufacturer`
- `ro.product.mod_device`
- `ro.vendor.audio.dolby.dax.support`
- `ro.vendor.camera.interpolation.mialgo.support`
- `ro.vendor.display.dynamic_refresh_rate`
- `ro.vendor.display.is_standard_mode`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq`

### ContentProvider URIs

- `content://com.miui.videoplayer.gallery/recommend`
- `content://downloads/public_downloads`

### Framework / Broadcast Actions

- `android.intent.action.AUTO_REVOKE_PERMISSIONS`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.MEDIA_BUTTON`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEARCH`
- `android.intent.action.SEND`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_PRESENT`
- `android.intent.action.VIEW`
- `com.miui.gallery.action.EDITOR_RETURN`
- `com.miui.gallery.action.GALLERY_SHOW_ITEM`
- `com.miui.gallery.action.MEDIA_SCANNER_SCAN_FILE`
- `com.miui.gallery.action.VIDEO_PLAYER_FINISH`
- `com.miui.gallery.action.VIDEO_PLAYER_RETURN`
- `com.miui.gallery.action.VIDEO_PLAYER_STARTED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`12`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libc++_shared.so` | `1.01 MB` |
| `lib/arm64-v8a/libimg_classify.so` | `11.00 MB` |
| `lib/arm64-v8a/libjniloader.so` | `5.7 KB` |
| `lib/arm64-v8a/libmiffmpeg.so` | `16.67 MB` |
| `lib/arm64-v8a/libmiscene.so` | `5.7 KB` |
| `lib/arm64-v8a/libmitranscoder.so` | `297.8 KB` |
| `lib/arm64-v8a/libretriever_phone.so` | `394.6 KB` |
| `lib/arm64-v8a/libvideo_converter.so` | `5.6 KB` |
| `lib/arm64-v8a/libvideo_extra_color_converter.so` | `13.7 KB` |
| `lib/arm64-v8a/libvideo_extra_interpolator.so` | `513.9 KB` |
| `lib/arm64-v8a/libvideo_extra_interpolator_mialgo.so` | `13.7 KB` |
| `lib/arm64-v8a/libvlcjni.so` | `4.80 MB` |

### Bundled Assets (`22` total, top 40 shown)

- `assets/dexopt/baseline.prof` (`0.1 KB`)
- `assets/dexopt/baseline.profm` (`0.0 KB`)
- `assets/music/1.1_a.aac` (`70.2 KB`)
- `assets/music/1.2_b.aac` (`66.0 KB`)
- `assets/music/1.3_c.aac` (`76.8 KB`)
- `assets/music/1.4_d.aac` (`74.6 KB`)
- `assets/music/1.5_e.aac` (`70.8 KB`)
- `assets/music/1.6_f.aac` (`62.9 KB`)
- `assets/music/1.7_g.aac` (`60.7 KB`)
- `assets/music/1.8_h.aac` (`74.1 KB`)
- `assets/music/1.9_i.aac` (`68.6 KB`)
- `assets/music/2.0_j.aac` (`64.5 KB`)
- `assets/music/2.1_k.aac` (`62.6 KB`)
- `assets/music/2.2_l.aac` (`68.3 KB`)
- `assets/music/2.3_m.aac` (`72.3 KB`)
- `assets/music/2.4_n.aac` (`64.8 KB`)
- `assets/music/2.5_o.aac` (`67.7 KB`)
- `assets/music/2.6_p.aac` (`58.8 KB`)
- `assets/music_3840/emotions.aac` (`137.5 KB`)
- `assets/music_3840/joy.aac` (`137.6 KB`)
- `assets/music_3840/memories.aac` (`137.6 KB`)
- `assets/music_3840/sunrise.aac` (`137.5 KB`)

