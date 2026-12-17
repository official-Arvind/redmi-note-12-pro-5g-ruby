# Deep Reverse Engineering Analysis: `com.miui.screenshot`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.screenshot` |
| **Label** | `Screenshot` |
| **APK Path** | `/product/app/MIUIScreenshot/MIUIScreenshot.apk` |
| **APK Size** | `8.27 MB` (`8,667,061` bytes) |
| **SHA-256** | `1c22451b852691be2682642fab4075e61bdd126d369280e138d440cdbc129f3a` |
| **Version** | `RELEASE-1.4.2.128-12042055` (code `10402128`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `2`
- **Total Classes**: `6,504` | **Methods**: `48,701` | **Fields**: `74,665` | **Strings**: `47,943`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.miui.gallery.editor` | `382` |
| `androidx.appcompat.widget` | `159` |
| `com.miui.screenshot` | `137` |
| `androidx.fragment.app` | `126` |
| `androidx.recyclerview.widget` | `122` |
| `miuix.appcompat.internal.app` | `111` |
| `miuix.preference` | `107` |
| `miuix.appcompat.app` | `97` |
| `com.miui.mishare.app` | `89` |
| `com.miui.annotation.app` | `87` |
| `androidx.core.view` | `86` |
| `androidx.preference` | `84` |
| `miuix.appcompat.internal.view` | `82` |
| `com.miui.mishare` | `72` |
| `androidx.lifecycle` | `71` |
| `n0` | `68` |
| `s7` | `62` |
| `v1` | `62` |
| `androidx.work` | `61` |
| `miuix.appcompat.app.floatingactivity` | `58` |
| `androidx.appcompat.app` | `56` |
| `miuix.popupwidget.widget` | `52` |
| `miuix.animation.controller` | `51` |
| `miuix.core.util` | `50` |
| `miuix.animation.internal` | `48` |
| `m4` | `46` |
| `x0` | `46` |
| `miuix.animation` | `45` |
| `com.google.gson.internal` | `42` |
| `androidx.room` | `41` |
| `miuix.overscroller.internal.dynamicanimation` | `40` |
| `miuix.pickerwidget.widget` | `38` |
| `miuix.view.animation` | `38` |
| `l1` | `37` |
| `miuix.animation.property` | `37` |

### AIDL / Binder IPC Stubs

- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `com.miui.mishare.IMiShareDiscoverCallback$Stub`
- `com.miui.mishare.IMiShareDiscoverCallback$Stub$Proxy`
- `com.miui.mishare.IMiShareListener$Stub`
- `com.miui.mishare.IMiShareListener$Stub$Proxy`
- `com.miui.mishare.IMiShareService$Stub`
- `com.miui.mishare.IMiShareService$Stub$Proxy`
- `com.miui.mishare.IMiShareStateListener$Stub`
- `com.miui.mishare.IMiShareStateListener$Stub$Proxy`
- `com.miui.mishare.IMiShareTaskStateListener$Stub`
- `com.miui.mishare.IMiShareTaskStateListener$Stub$Proxy`
- `com.miui.mishare.IScreenThrowListener$Stub`
- `com.miui.mishare.IScreenThrowListener$Stub$Proxy`
- `com.miui.mishare.IThumbnailCallback$Stub`
- `com.miui.mishare.IThumbnailCallback$Stub$Proxy`
- `com.xiaomi.aicr.IAiCrCoreService$Stub`
- `com.xiaomi.aicr.IAiCrCoreService$Stub$Proxy`
- `com.xiaomi.aicr.ICoreServiceCallback$Stub`
- `com.xiaomi.aicr.ICoreServiceCallback$Stub$Proxy`
- `com.xiaomi.aicr.IDownloadCallback$Stub`
- `com.xiaomi.aicr.IDownloadCallback$Stub$Proxy`
- `com.xiaomi.aicr.IDownloadListener$Stub`
- `com.xiaomi.aicr.IDownloadListener$Stub$Proxy`
- `com.xiaomi.aicr.plugin.IImageExpansionService$Stub`
- `com.xiaomi.aicr.plugin.IImageExpansionService$Stub$Proxy`
- `com.xiaomi.aicr.plugin.IImageExpansionStatusCallback$Stub`
- `com.xiaomi.aicr.plugin.IImageExpansionStatusCallback$Stub$Proxy`
- `com.xiaomi.aicr.plugin.IImageSegmentService$Stub`
- `com.xiaomi.aicr.plugin.IImageSegmentService$Stub$Proxy`
- `com.xiaomi.aicr.plugin.IMIotAlgoService$Stub`
- `com.xiaomi.aicr.plugin.IMIotAlgoService$Stub$Proxy`
- `com.xiaomi.aicr.plugin.INerService$Stub`
- `com.xiaomi.aicr.plugin.INerService$Stub$Proxy`
- `com.xiaomi.aicr.plugin.IVisionService$Stub`
- `com.xiaomi.aicr.plugin.IVisionService$Stub$Proxy`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `2` | **Services**: `9` | **Receivers**: `8` | **Providers**: `3`
- **Uses Permissions**: `43` | **Custom Permissions**: `2` | **Shared Libraries**: `11`

### Activities (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.gallery.editor.photo.screen.home.ScreenEditorActivity` | `false` | `com.miui.screenshot.intent.action.SCREEN_EDIT`, `android.intent.category.DEFAULT` |
| `com.miui.gallery.editor.photo.screen.home.ScreenEditorNoTranslucentActivity` | `implicit` | — |

### Services (`9`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.screenshot.TakeScreenshotService` | `false` | — |
| `com.miui.screenshot.AiTranslateScreenshotService` | `true` | — |
| `com.miui.screenshot.interact.InteractImageService` | `true` | — |
| `com.miui.gallery.editor.photo.screen.home.ScreenShotService` | `false` | `com.miui.screenshot.action.SCREENSHOT`, `android.intent.category.DEFAULT` |
| `androidx.work.multiprocess.RemoteWorkManagerService` | `false` | — |
| `androidx.work.impl.background.systemalarm.SystemAlarmService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |

### Broadcast Receivers (`8`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` | `false` | `android.intent.action.ACTION_POWER_CONNECTED`, `android.intent.action.ACTION_POWER_DISCONNECTED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` | `false` | `android.intent.action.BATTERY_OKAY`, `android.intent.action.BATTERY_LOW` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` | `false` | `android.intent.action.DEVICE_STORAGE_LOW`, `android.intent.action.DEVICE_STORAGE_OK` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` | `false` | — |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |

### Content Providers (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.mediaeditor.provider.PhotoShopFileProvider` | `false` | — |
| `androidx.lifecycle.ProcessLifecycleOwnerInitializer` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.miui.mishare.PERMISSION.ALL`
- `com.miui.miuiscreenshot.permission.SCREEMSHOT_MODE_ACCESS`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `com.miui.rom`
- `com.miui.system`
- `is_support_miui_super_clipboard`
- `micloud-sdk`
- `miui.screenshot.supportEditor`
- `miui.supportAppContinuity`
- `miui.supportRequiredModifiable`
- `org.apache.http.legacy`
- `required_permissions`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `debug.miui.screenshot`
- `persist.sys.background_blur_supported`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.screenshot_mode`
- `persist.sys.support_super_clipboard`
- `persist.sys.support_view_smoothcorner`
- `persist.vendor.EnableP3ColorSpace`
- `ro.miui.build.region`
- `ro.miui.cust_variant`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.notch`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.vendor.display.dynamic_refresh_rate`
- `ro.vendor.display.is_standard_mode`
- `ro.vendor.display.type`
- `sys.miui.screentshot.partial.shape`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/devices/system/cpu/`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.google.android.gallery3d`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.gallery.mediaeditor.authority`
- `content://com.miui.privacycomputing.provider.mlkitprovider`
- `content://com.miui.screeshot.provider.fileProvider/`
- `content://com.vivo.vms.IdProvider/IdentifierId/OAID`

### Framework / Broadcast Actions

- `android.intent.action.ACCESS_CONTROL_CHANGED`
- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.ADD_FIREWALL`
- `android.intent.action.APPLICATION_MESSAGE_QUERY`
- `android.intent.action.APPLICATION_MESSAGE_UPDATE`
- `android.intent.action.ASSIST`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `android.intent.action.BLUETOOTH_HANDSFREE_BATTERY_CHANGED`
- `android.intent.action.CAPTURE_PARTIAL_SCREENSHOT`
- `android.intent.action.CAPTURE_SCREENSHOT`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.CLOUD_RESTORE`
- `android.intent.action.CONFIGURATION_CHANGED`
- `android.intent.action.CROP_SET_LOCKSCREEN_WALLPAPER`
- `android.intent.action.CROP_SET_WALLPAPER`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.EDIT`
- `android.intent.action.ENTER_INCALL_SCREEN_DURING_CALL`
- `android.intent.action.KEYCODE_MUTE`
- `android.intent.action.KEYCODE_POWER_UP`
- `android.intent.action.LEAVE_INCALL_SCREEN_DURING_CALL`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_REPLACED`
- `android.intent.action.PHONE_STATE`
- `android.intent.action.SCREEN_OFF`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`2`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libxcrash.so` | `86.3 KB` |
| `lib/arm64-v8a/libxcrash_dumper.so` | `126.3 KB` |

### Bundled Assets (`28` total, top 40 shown)

- `assets/icc/mi_dci_p3.icc` (`0.6 KB`)
- `assets/image_ellipse/img_0.png` (`2.9 KB`)
- `assets/image_ellipse/img_1.png` (`3.0 KB`)
- `assets/image_ellipse/img_2.png` (`5.9 KB`)
- `assets/image_irregular/img_0.png` (`2.8 KB`)
- `assets/image_irregular/img_1.png` (`2.9 KB`)
- `assets/image_rect/img_0.png` (`2.9 KB`)
- `assets/image_rect/img_1.png` (`2.0 KB`)
- `assets/image_rect/img_2.png` (`2.3 KB`)
- `assets/image_rect/img_3.png` (`2.1 KB`)
- `assets/screen_mosaic/entities/00_bitmap_privacy/config.json` (`0.1 KB`)
- `assets/screen_mosaic/entities/00_bitmap_privacy/icon.png` (`3.5 KB`)
- `assets/screen_mosaic/entities/00_bitmap_privacy/icon_night.png` (`3.2 KB`)
- `assets/screen_mosaic/entities/01_eraser/config.json` (`0.0 KB`)
- `assets/screen_mosaic/entities/01_eraser/icon.png` (`1.4 KB`)
- `assets/screen_mosaic/entities/02_mosaic_normal/config.json` (`0.1 KB`)
- `assets/screen_mosaic/entities/02_mosaic_normal/icon.png` (`13.0 KB`)
- `assets/screen_mosaic/entities/03_mosaic_triangle/config.json` (`0.1 KB`)
- `assets/screen_mosaic/entities/03_mosaic_triangle/icon.png` (`15.9 KB`)
- `assets/screen_mosaic/entities/05_mosaic_blur/config.json` (`0.1 KB`)
- `assets/screen_mosaic/entities/05_mosaic_blur/icon.png` (`11.9 KB`)
- `assets/screen_mosaic/entities/06_bitmap_dot/config.json` (`0.1 KB`)
- `assets/screen_mosaic/entities/06_bitmap_dot/icon.png` (`11.8 KB`)
- `assets/screen_mosaic/entities/06_bitmap_dot/resource.png` (`3.0 KB`)
- `assets/screen_mosaic/entities/07_bitmap_love/config.json` (`0.1 KB`)
- `assets/screen_mosaic/entities/07_bitmap_love/icon.png` (`10.0 KB`)
- `assets/screen_mosaic/entities/07_bitmap_love/resource.png` (`14.7 KB`)
- `assets/screen_mosaic/pen/pen_mask.png` (`9.4 KB`)

