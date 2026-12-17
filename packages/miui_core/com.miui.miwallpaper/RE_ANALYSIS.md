# Deep Reverse Engineering Analysis: `com.miui.miwallpaper`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.miwallpaper` |
| **Label** | `MiWallpaper` |
| **APK Path** | `/product/app/WallpaperOS2/WallpaperOS2.apk` |
| **APK Size** | `17.50 MB` (`18,350,891` bytes) |
| **SHA-256** | `5acce3d438c1f7fa0fa1dcda53ecb646a2b70d012aed61c28c80ce9007a792e4` |
| **Version** | `4.7.0-ALPHA-08061305` (code `500470000`) |
| **SDK** | min `N/A` / target `35` |
| **Native ABIs** | `arm64-v8a` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `7,287` | **Methods**: `62,532` | **Fields**: `47,497` | **Strings**: `64,195`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `kotlinx.coroutines.flow` | `307` |
| `androidx.appcompat.widget` | `232` |
| `com.miui.maml.elements` | `200` |
| `com.miui.maml` | `182` |
| `kotlinx.coroutines` | `181` |
| `androidx.core.view` | `179` |
| `com.google.gson.internal` | `149` |
| `androidx.core.app` | `146` |
| `androidx.fragment.app` | `142` |
| `com.miui.miwallpaper.wallpaperservice` | `138` |
| `kotlin.collections` | `133` |
| `kotlinx.coroutines.channels` | `128` |
| `kotlin` | `114` |
| `com.miui.miwallpaper.opengl` | `107` |
| `com.miui.maml.data` | `100` |
| `kotlin.jvm.internal` | `92` |
| `androidx.appcompat.app` | `91` |
| `com.airbnb.lottie` | `91` |
| `com.miui.maml.util` | `85` |
| `kotlin.sequences` | `85` |
| `kotlin.text` | `84` |
| `com.xiaomi.onetrack.util` | `79` |
| `androidx.lifecycle` | `76` |
| `kotlinx.coroutines.internal` | `75` |
| `miuix.mgl` | `73` |
| `androidx.annotation` | `69` |
| `com.airbnb.lottie.model` | `69` |
| `com.miui.miwallpaper` | `69` |
| `com.miui.miwallpaper.material` | `65` |
| `com.miui.miwallpaper.utils` | `65` |
| `kotlinx.coroutines.flow.internal` | `62` |
| `com.airbnb.lottie.parser` | `61` |
| `kotlin.reflect` | `57` |
| `androidx.emoji2.text` | `55` |
| `com.airbnb.lottie.animation` | `55` |

### AIDL / Binder IPC Stubs

- `android.app.ILocalWallpaperColorConsumer$Stub`
- `android.app.ILocalWallpaperColorConsumer$Stub$Proxy`
- `android.app.IWallpaperManagerCallback$Stub`
- `android.app.IWallpaperManagerCallback$Stub$Proxy`
- `android.service.wallpaper.IWallpaperConnection$Stub`
- `android.service.wallpaper.IWallpaperConnection$Stub$Proxy`
- `android.service.wallpaper.IWallpaperEngine$Stub`
- `android.service.wallpaper.IWallpaperEngine$Stub$Proxy`
- `android.service.wallpaper.IWallpaperService$Stub`
- `android.service.wallpaper.IWallpaperService$Stub$Proxy`
- `android.service.wallpaper.IWallpaperServiceU$Stub`
- `android.service.wallpaper.IWallpaperServiceU$Stub$Proxy`
- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `android.view.IDisplayFoldListener$Stub`
- `android.view.IDisplayFoldListener$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$Proxy`
- `com.miui.analytics.ITrack$Stub`
- `com.miui.analytics.ITrack$Stub$Proxy`
- `com.miui.miwallpaper.IMiuiKeyguardWallpaperCallback$Stub`
- `com.miui.miwallpaper.IMiuiKeyguardWallpaperCallback$Stub$Proxy`
- `com.miui.miwallpaper.IMiuiWallpaperManagerCallback$Stub`
- `com.miui.miwallpaper.IMiuiWallpaperManagerCallback$Stub$Proxy`
- `com.miui.miwallpaper.IMiuiWallpaperManagerService$Stub`
- `com.miui.miwallpaper.IMiuiWallpaperManagerService$Stub$Proxy`
- `com.miui.miwallpaper.IRemoteAnimationFinishedCallback$Stub`
- `com.miui.miwallpaper.IRemoteAnimationFinishedCallback$Stub$Proxy`
- `com.miui.miwallpaper.keyguard.IMiuiKeyguardWallpaperService$Stub`
- `com.miui.miwallpaper.keyguard.IMiuiKeyguardWallpaperService$Stub$Proxy`
- `com.xiaomi.mimotion.IMimotionModeCallback$Stub`
- `com.xiaomi.mimotion.IMimotionModeCallback$Stub$Proxy`
- `com.xiaomi.mimotion.IMimotionModeService$Stub`
- `com.xiaomi.mimotion.IMimotionModeService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `1` | **Services**: `8` | **Receivers**: `0` | **Providers**: `7`
- **Uses Permissions**: `58` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Activities (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.miwallpaper.MiWallpaperPreview` | `true` | — |

### Services (`8`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.miwallpaper.wallpaperservice.ImageWallpaper` | `true` | — |
| `com.miui.miwallpaper.wallpaperservice.MiuiKeyguardPictorialWallpaper` | `true` | — |
| `com.miui.miwallpaper.MiuiKeyguardWallpaperRemoteService` | `true` | — |
| `com.miui.miwallpaper.keyguard.MiuiKeyguardWallpaperRemoteService` | `true` | — |
| `com.miui.miwallpaper.MiWallpaper` | `true` | — |
| `com.miui.miwallpaper.maml.DaemonWallPaperService` | `implicit` | — |
| `com.miui.miwallpaper.server.MiuiWallPaperControllerService` | `true` | — |
| `com.miui.miwallpaper.wallpaperservice.LinkWallpaperPreview` | `true` | — |

### Content Providers (`7`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.core.content.FileProvider` | `false` | — |
| `com.miui.miwallpaper.fashiongallery.WallpaperProvider` | `true` | — |
| `com.miui.superwallpaper.SuperWPSettingsSearchProvider` | `true` | `miui.intent.action.SETTINGS_SEARCH_PROVIDER` |
| `com.miui.superwallpaper.WallpaperProvider` | `true` | — |
| `com.miui.superwallpaper.SuperWallpaperResourceProvider` | `true` | — |
| `com.miui.bugreport.logprovider.DumpLogProvider` | `true` | `com.miui.bugreport.intent.ACTION_DUMP_CACHED_LOG` |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.miui.miwallpaper.permission.BROADCAST`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.lpa.decode`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_optimization`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.screenshot_mode`
- `ro.miui.cts`
- `ro.miui.cust_variant`
- `ro.miui.customized.region`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.product.model`
- `ro.vendor.display.is_standard_mode`
- `ro.vendor.display.type`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/devices/system/cpu/`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.android.thememanager.check_miui_version`
- `content://com.android.thememanager.notify_theme_superwallpaper_restore_default`
- `content://com.android.thememanager.otaupdate.provider`
- `content://com.android.thememanager.theme_auto_change_wallpaper`
- `content://com.android.thememanager.theme_provider`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.analytics.OneTrackProvider/traceId`
- `content://com.miui.aod.superwallpaper`
- `content://com.miui.maml.provider`
- `content://com.vivo.vms.IdProvider/IdentifierId/OAID`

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
- `android.intent.action.AUTO_REVOKE_PERMISSIONS`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BLUETOOTH_HANDSFREE_BATTERY_CHANGED`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CAPTURE_PARTIAL_SCREENSHOT`
- `android.intent.action.CAPTURE_SCREENSHOT`
- `android.intent.action.CLOUD_RESTORE`
- `android.intent.action.CONFIGURATION_CHANGED`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.CREATE_REMINDER`
- `android.intent.action.CROP_SET_LOCKSCREEN_WALLPAPER`
- `android.intent.action.CROP_SET_WALLPAPER`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DREAMING_STARTED`
- `android.intent.action.DREAMING_STOPPED`
- `android.intent.action.ENTER_INCALL_SCREEN_DURING_CALL`
- `android.intent.action.EXTERNAL_APPLICATIONS_AVAILABLE`
- `android.intent.action.EXTERNAL_APPLICATIONS_UNAVAILABLE`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`6`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libMiMainColor.so` | `354.2 KB` |
| `lib/arm64-v8a/libfastplayer.so` | `599.1 KB` |
| `lib/arm64-v8a/libmglnative.so` | `1011.9 KB` |
| `lib/arm64-v8a/libmiffmpeg_fastplayer.so` | `3.36 MB` |
| `lib/arm64-v8a/libxcrash.so` | `74.3 KB` |
| `lib/arm64-v8a/libxcrash_dumper.so` | `110.8 KB` |

### Bundled Assets (`3` total, top 40 shown)

- `assets/black_wallpaper.webp` (`0.1 KB`)
- `assets/dexopt/baseline.prof` (`1.1 KB`)
- `assets/dexopt/baseline.profm` (`0.2 KB`)

