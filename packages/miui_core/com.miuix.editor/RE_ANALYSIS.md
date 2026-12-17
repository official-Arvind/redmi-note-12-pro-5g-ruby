# Deep Reverse Engineering Analysis: `com.miuix.editor`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miuix.editor` |
| **Label** | `textaction` |
| **APK Path** | `/system_ext/app/MiuixEditor_global/MiuixEditor_global.apk` |
| **APK Size** | `4.64 MB` (`4,865,117` bytes) |
| **SHA-256** | `214048f70b5100e7f3139b1445676dd588945b0ed7b1d72ab1107838282f440b` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `2,928` | **Methods**: `26,776` | **Fields**: `14,362` | **Strings**: `32,914`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `androidx.core.app` | `224` |
| `androidx.core.view` | `184` |
| `kotlin.collections` | `132` |
| `kotlin` | `112` |
| `kotlin.jvm.internal` | `92` |
| `kotlin.sequences` | `84` |
| `androidx.annotation` | `77` |
| `androidx.core.content` | `72` |
| `kotlin.text` | `69` |
| `androidx.core.location` | `55` |
| `androidx.core.widget` | `54` |
| `com.google.i18n.phonenumbers` | `51` |
| `kotlin.reflect` | `51` |
| `miuix.core.util` | `50` |
| `androidx.core.os` | `48` |
| `miuix.animation` | `48` |
| `miuix.textaction` | `45` |
| `androidx.core.graphics` | `42` |
| `kotlin.ranges` | `42` |
| `androidx.core.view.accessibility` | `41` |
| `miuix.animation.controller` | `40` |
| `kotlin.io` | `38` |
| `androidx.core.provider` | `37` |
| `miuix.toolbar.internal` | `35` |
| `miuix.animation.property` | `34` |
| `androidx.collection` | `33` |
| `miuix.animation.internal` | `33` |
| `kotlin.io.path` | `32` |
| `kotlin.time` | `31` |
| `miuix.view.animation` | `31` |
| `androidx.core.content.res` | `30` |
| `androidx.lifecycle` | `30` |
| `miuix.animation.utils` | `27` |
| `androidx.core.util` | `25` |
| `miuix.animation.physics` | `25` |

### AIDL / Binder IPC Stubs

- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `android.support.v4.os.IResultReceiver2$Stub`
- `android.support.v4.os.IResultReceiver2$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$Proxy`
- `miuix.textaction.IPhraseInterface$Stub`
- `miuix.textaction.IPhraseInterface$Stub$Proxy`
- `miuix.textaction.IPhrasePopCallback$Stub`
- `miuix.textaction.IPhrasePopCallback$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `0` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `13` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Custom Permissions Declared

- `com.miuix.editor.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.mi_shadow_supported`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.screenshot_mode`
- `ro.miui.build.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.product.device`
- `ro.product.mod_device`
- `ro.vendor.display.type`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/devices/system/cpu/`

### ContentProvider URIs

- `content://miui.phrase/phrase`
- `content://miui.phrase/phrase/words`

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
- `android.intent.action.CREATE_REMINDER`
- `android.intent.action.CROP_SET_LOCKSCREEN_WALLPAPER`
- `android.intent.action.CROP_SET_WALLPAPER`
- `android.intent.action.ENTER_INCALL_SCREEN_DURING_CALL`
- `android.intent.action.KEYCODE_MUTE`
- `android.intent.action.KEYCODE_POWER_UP`
- `android.intent.action.LEAVE_INCALL_SCREEN_DURING_CALL`
- `android.intent.action.MAIN`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SEND`
- `android.intent.action.SEND_MULTIPLE`
- `android.intent.action.SET_LOCKSCREEN_WALLPAPER`
- `android.intent.action.SHOW_MAGNIFIER`
- `android.intent.action.SYSTEM_UI_VISIBILITY_CHANGED`
- `android.intent.action.VIEW_CONTACT_SHORTCUT`
- `android.intent.action.WALLPAPER_PROGRESS_QUERY`
- `android.intent.action.WALLPAPER_PROGRESS_UPDATE`
- `android.intent.action.WEB_SEARCH`
- `android.intent.action.XIAOMI_ACTIVATE_PHONE`
- `com.miui.action.OPEN_WIFI_LOGIN`

