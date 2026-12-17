# Deep Reverse Engineering Analysis: `com.miui.freeform`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.freeform` |
| **Label** | `Floating windows` |
| **APK Path** | `/system_ext/priv-app/MiuiFreeformService/MiuiFreeformService.apk` |
| **APK Size** | `22.28 MB` (`23,366,439` bytes) |
| **SHA-256** | `46d24f6aae925169dc424c47f0a50a64d7abc14c1cbbedd01bccd9463246b692` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `8`
- **Total Classes**: `6,990` | **Methods**: `68,582` | **Fields**: `491,625` | **Strings**: `150,797`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `androidx.recyclerview.widget` | `212` |
| `androidx.appcompat.widget` | `204` |
| `androidx.core.view` | `191` |
| `androidx.fragment.app` | `173` |
| `androidx.transition` | `160` |
| `androidx.core.app` | `146` |
| `kotlin.collections` | `135` |
| `androidx.preference` | `123` |
| `miuix.appcompat.internal.app` | `116` |
| `kotlin` | `110` |
| `androidx.lifecycle` | `96` |
| `com.airbnb.lottie` | `94` |
| `miuix.appcompat.app` | `93` |
| `androidx.appcompat.app` | `90` |
| `miuix.preference` | `88` |
| `kotlin.jvm.internal` | `87` |
| `kotlin.sequences` | `85` |
| `miuix.appcompat.internal.view` | `84` |
| `androidx.constraintlayout.core.motion` | `79` |
| `com.xiaomi.onetrack.util` | `79` |
| `androidx.annotation` | `69` |
| `kotlin.text` | `69` |
| `com.airbnb.lottie.model` | `68` |
| `androidx.window.layout` | `64` |
| `miuix.transition` | `63` |
| `androidx.core.widget` | `62` |
| `com.airbnb.lottie.parser` | `61` |
| `miuix.appcompat.app.floatingactivity` | `58` |
| `androidx.constraintlayout.motion.widget` | `56` |
| `androidx.constraintlayout.widget` | `56` |
| `com.miui.freeform.settings` | `54` |
| `miuix.animation` | `54` |
| `androidx.core.graphics` | `53` |
| `com.xiaomi.onetrack.api` | `53` |
| `androidx.core.location` | `52` |

### AIDL / Binder IPC Stubs

- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$Proxy`
- `com.miui.analytics.ITrack$Stub`
- `com.miui.analytics.ITrack$Stub$Proxy`
- `miui.app.IMiuiFreeFormGuideTipServices$Stub`
- `miui.app.IMiuiFreeFormGuideTipServices$Stub$Proxy`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub$Proxy`
- `miuix.appcompat.app.floatingactivity.multiapp.IServiceNotify$Stub`
- `miuix.appcompat.app.floatingactivity.multiapp.IServiceNotify$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `6` | **Services**: `2` | **Receivers**: `0` | **Providers**: `1`
- **Uses Permissions**: `11` | **Custom Permissions**: `1` | **Shared Libraries**: `9`

### Activities (`6`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.freeform.settings.FreeformGuideSettingsActivity` | `true` | `com.miui.freeform.settings.action.FREEFORM_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.miui.freeform.settings.BubbleSettingsActivity` | `false` | `com.miui.freeform.settings.action.BUBBLES_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.miui.freeform.settings.BubbleAppManageActivity` | `false` | — |
| `com.miui.freeform.FreeformVedioTutorialActivity` | `true` | — |
| `com.miui.freeform.guide.MiuiDesktopModeGuideActivity` | `true` | — |
| `com.miui.freeform.guide.MiuiDesktopModeActivity` | `true` | `com.miui.freeform.settings.action.DESKTOP_SETTINGS` |

### Services (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.freeform.tips.MiuiFreeFormGuideTipService` | `true` | — |
| `com.miui.freeform.tips.MiuiFreeFormGuideTipController` | `true` | — |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.freeform.settings.search.provider.FreeformSettingsSearchProvider` | `true` | `miui.intent.action.SETTINGS_SEARCH_PROVIDER` |

### Custom Permissions Declared

- `miui.permission.MIUI_FREEFORM_WINDOW`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `cardview`
- `com.miui.system`
- `notch.config`
- `recyclerview`
- `recyclerview_animator`
- `spring`
- `transition`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_optimization`
- `persist.sys.muiltdisplay_type`
- `persist.sys.screenshot_mode`
- `persist.sys.support_view_smoothcorner`
- `ro.miui.cts`
- `ro.miui.cust_variant`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryscale`
- `ro.miui.notch`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.product.device`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.vendor.display.dynamic_refresh_rate`
- `ro.vendor.display.type`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/devices/system/cpu/`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.milink.service.circulate`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.analytics.OneTrackProvider/traceId`
- `content://com.miui.securitycenter.remoteprovider`
- `content://com.vivo.vms.IdProvider/IdentifierId/OAID`

### Framework / Broadcast Actions

- `android.intent.action.ACCESS_CONTROL_CHANGED`
- `android.intent.action.ADD_FIREWALL`
- `android.intent.action.APPLICATION_MESSAGE_QUERY`
- `android.intent.action.APPLICATION_MESSAGE_UPDATE`
- `android.intent.action.ASSIST`
- `android.intent.action.AUTO_REVOKE_PERMISSIONS`
- `android.intent.action.BLUETOOTH_HANDSFREE_BATTERY_CHANGED`
- `android.intent.action.CAPTURE_PARTIAL_SCREENSHOT`
- `android.intent.action.CAPTURE_SCREENSHOT`
- `android.intent.action.CLOUD_RESTORE`
- `android.intent.action.CONFIGURATION_CHANGED`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.CREATE_REMINDER`
- `android.intent.action.CROP_SET_LOCKSCREEN_WALLPAPER`
- `android.intent.action.CROP_SET_WALLPAPER`
- `android.intent.action.ENTER_INCALL_SCREEN_DURING_CALL`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.KEYCODE_MUTE`
- `android.intent.action.KEYCODE_POWER_UP`
- `android.intent.action.LEAVE_INCALL_SCREEN_DURING_CALL`
- `android.intent.action.MAIN`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.OPEN_DOCUMENT_TREE`
- `android.intent.action.PICK`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEARCH`
- `android.intent.action.SEND`
- `android.intent.action.SEND_MULTIPLE`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`1` total, top 40 shown)

- `assets/freeform_resolutions.json` (`5.4 KB`)

### `res/xml/` Configuration Files (`3`)

- `res/xml/desktop_mode_settings.xml` (`840` B)
- `res/xml/freeform_settings.xml` (`4512` B)
- `res/xml/preference_bubbles_settings.xml` (`1172` B)

