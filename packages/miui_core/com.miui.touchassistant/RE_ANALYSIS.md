# Deep Reverse Engineering Analysis: `com.miui.touchassistant`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.touchassistant` |
| **Label** | `Quick ball` |
| **APK Path** | `/data/app/~~Xly1p8K-QqtpfymIPyae9Q==/com.miui.touchassistant-lioa9ZhUK33GkUVGUqGhNQ==/base.apk` |
| **APK Size** | `4.06 MB` (`4,259,013` bytes) |
| **SHA-256** | `c6a97cd0335f6193a68080f0b9dedbfe4577c64b0f0c15b67280ee4c7ea74eda` |
| **Version** | `15.4.0.1.0` (code `154000010`) |
| **SDK** | min `N/A` / target `35` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/PLATFORM.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `3,204` | **Methods**: `25,543` | **Fields**: `13,403` | **Strings**: `14,659`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `androidx.appcompat.widget` | `169` |
| `androidx.recyclerview.widget` | `127` |
| `androidx.core.view` | `124` |
| `androidx.fragment.app` | `121` |
| `miuix.appcompat.internal.app` | `94` |
| `miuix.appcompat.app` | `93` |
| `miuix.preference` | `90` |
| `androidx.preference` | `81` |
| `e0` | `75` |
| `miuix.appcompat.internal.view` | `57` |
| `androidx.appcompat.app` | `54` |
| `miuix.animation.controller` | `54` |
| `com.miui.touchassistant` | `51` |
| `androidx.lifecycle` | `50` |
| `miuix.animation.internal` | `48` |
| `miuix.animation` | `46` |
| `miuix.appcompat.widget` | `42` |
| `com.miui.touchassistant.util` | `41` |
| `miuix.pickerwidget.widget` | `38` |
| `miuix.animation.property` | `37` |
| `q2` | `36` |
| `com.miui.touchassistant.fragment` | `35` |
| `miuix.animation.physics` | `35` |
| `miuix.appcompat.app.floatingactivity` | `35` |
| `miuix.animation.utils` | `34` |
| `androidx.appcompat.view.menu` | `32` |
| `androidx.core.widget` | `31` |
| `com.miui.touchassistant.floating` | `31` |
| `miuix.animation.easing` | `31` |
| `androidx.core.view.accessibility` | `30` |
| `miuix.animation.function` | `28` |
| `miuix.animation.motion` | `28` |
| `miuix.androidbasewidget.widget` | `26` |
| `w0` | `26` |
| `androidx.constraintlayout.widget` | `25` |

### AIDL / Binder IPC Stubs

- `com.xiaomi.mimotion.IMimotionModeCallback$Stub`
- `com.xiaomi.mimotion.IMimotionModeCallback$Stub$Proxy`
- `com.xiaomi.mimotion.IMimotionModeService$Stub`
- `com.xiaomi.mimotion.IMimotionModeService$Stub$Proxy`
- `miui.app.IFreeformCallback$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `5` | **Services**: `2` | **Receivers**: `1` | **Providers**: `2`
- **Uses Permissions**: `28` | **Custom Permissions**: `2` | **Shared Libraries**: `7`

### Activities (`5`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.touchassistant.MainActivity` | `true` | `miui.intent.action.TOUCH_ASSISTANT_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.miui.touchassistant.EntryPickerActivity` | `true` | `miui.intent.action.TOUCH_ASSISTANT_ENTRYPICKER`, `android.intent.category.DEFAUL` |
| `com.miui.touchassistant.PayEntriesDialogActivity` | `implicit` | — |
| `com.miui.touchassistant.EdgeSettingsActivity` | `implicit` | — |
| `com.miui.touchassistant.PrivacySettingsActivity` | `implicit` | — |

### Services (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.touchassistant.CoreService` | `true` | — |
| `com.miui.touchassistant.cloudbackup.TACloudBackupService` | `true` | `miui.action.CLOUD_BACKUP_SETTINGS`, `miui.action.CLOUD_RESTORE_SETTINGS` |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.touchassistant.receiver.BootReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.LOCKED_BOOT_COMPLETED` |

### Content Providers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.touchassistant.settings.AssistantProvider` | `false` | — |
| `com.miui.touchassistant.SecSettingsSearchProvider` | `true` | `miui.intent.action.SETTINGS_SEARCH_PROVIDER` |

### Custom Permissions Declared

- `com.miui.touchassistant.permission.RESTORE_DATA`
- `miui.action.TOUCHASSISTANT_RESTORED_COMPLETED`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `animation`
- `devicebaseinfo`
- `gson.jar`
- `micloud-sdk`
- `theme`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.support_view_smoothcorner`
- `ro.miui.customized.region`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.has_handy_mode_sf`
- `ro.miui.notch`
- `ro.miui.support.system.app.uninstall.v2`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.product.mod_device`
- `ro.vendor.display.dynamic_refresh_rate`

### ContentProvider URIs

- `content://touchassistant`

### Framework / Broadcast Actions

- `android.intent.action.AIRPLANE_MODE`
- `android.intent.action.ASSIST`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CAPTURE_SCREENSHOT`
- `android.intent.action.CONFIGURATION_CHANGED`
- `android.intent.action.DATE_CHANGED`
- `android.intent.action.LOCKED_BOOT_COMPLETED`
- `android.intent.action.MAIN`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEARCH`
- `android.intent.action.SIM_STATE_CHANGED`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_BACKGROUND`
- `android.intent.action.USER_FOREGROUND`
- `android.intent.action.USER_PRESENT`
- `android.intent.action.USER_SWITCHED`
- `android.intent.action.VIEW`
- `com.miui.gallery.intent.action.SEND_STAT`
- `com.miui.intent.action.DOUBLE_CLICK`
- `miui.action.TOUCHASSISTANT_RESTORED_COMPLETED`
- `miui.action.handymode.changemode`
- `miui.intent.TAKE_SCREENSHOT`
- `miui.intent.action.APP_PERM_EDITOR_PRIVATE`
- `miui.intent.action.DIALER_VISIBLE_HEIGHT_CHANGED`
- `miui.intent.action.INPUT_METHOD_VISIBLE_HEIGHT_CHANGED`

