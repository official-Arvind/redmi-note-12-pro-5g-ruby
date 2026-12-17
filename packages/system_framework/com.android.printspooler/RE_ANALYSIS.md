# Deep Reverse Engineering Analysis: `com.android.printspooler`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.printspooler` |
| **Label** | `Print Spooler` |
| **APK Path** | `/system_ext/app/MiuiPrintSpooler/MiuiPrintSpooler.apk` |
| **APK Size** | `5.80 MB` (`6,077,324` bytes) |
| **SHA-256** | `ecba3aa86d9c463b5f6569e70a6b43a21111ecebe7e7c53900d017a572133a59` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `2,719` | **Methods**: `22,486` | **Fields**: `36,959` | **Strings**: `24,362`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.printspooler.ui` | `229` |
| `androidx.appcompat.widget` | `142` |
| `androidx.fragment.app` | `107` |
| `androidx.recyclerview.widget` | `98` |
| `androidx.lifecycle` | `74` |
| `miuix.appcompat.app` | `65` |
| `miuix.animation` | `64` |
| `com.android.printspooler.model` | `63` |
| `miuix.appcompat.internal.app` | `62` |
| `F` | `59` |
| `miuix.animation.controller` | `52` |
| `U` | `48` |
| `miuix.animation.internal` | `46` |
| `androidx.emoji2.text` | `44` |
| `miuix.animation.property` | `37` |
| `miuix.appcompat.internal.view` | `34` |
| `androidx.appcompat.view.menu` | `33` |
| `miuix.animation.utils` | `33` |
| `miuix.animation.physics` | `32` |
| `miuix.animation.easing` | `31` |
| `androidx.appcompat.app` | `29` |
| `androidx.activity` | `28` |
| `miuix.animation.function` | `28` |
| `miuix.pickerwidget.widget` | `28` |
| `miuix.animation.motion` | `27` |
| `com.android.printspooler.util` | `26` |
| `com.android.printspooler` | `24` |
| `z1` | `24` |
| `h0` | `23` |
| `com.android.printspooler.widget` | `22` |
| `miuix.appcompat.app.floatingactivity` | `22` |
| `miuix.flexible.template` | `22` |
| `miuix.preference` | `22` |
| `com.android.printspooler.library` | `21` |
| `a1` | `20` |

### AIDL / Binder IPC Stubs

- `com.android.printspooler.renderer.IPdfEditor$Stub`
- `com.android.printspooler.renderer.IPdfEditor$Stub$Proxy`
- `com.android.printspooler.renderer.IPdfRenderer$Stub`
- `com.android.printspooler.renderer.IPdfRenderer$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `8` | **Services**: `3` | **Receivers**: `3` | **Providers**: `2`
- **Uses Permissions**: `17` | **Custom Permissions**: `3` | **Shared Libraries**: `27`

### Activities (`8`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.printspooler.ui.PrintActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.printspooler.ui.SelectPrinterActivity` | `false` | — |
| `com.android.printspooler.ui.AddPrinterActivity` | `false` | — |
| `com.android.printspooler.ui.MiuiPrintActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.printspooler.ui.MiuiSelectPrinterActivity` | `implicit` | — |
| `com.android.printspooler.ui.MiuiAddPrinterActivity` | `false` | — |
| `com.android.printspooler.ui.MiuiPrintHelpActivity` | `true` | — |
| `com.android.printspooler.convertpdf.ConvertPdfAlertActivity` | `true` | — |

### Services (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.printspooler.model.PrintSpoolerService` | `true` | — |
| `com.android.printspooler.renderer.PdfManipulationService` | `implicit` | — |
| `com.android.printspooler.model.FloatDialogServices` | `true` | — |

### Broadcast Receivers (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.printspooler.model.NotificationController$NotificationBroadcastReceiver` | `false` | — |
| `com.android.printspooler.model.MiuiNotificationController$NotificationBroadcastReceiver` | `true` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |
| `androidx.core.content.FileProvider` | `false` | — |

### Custom Permissions Declared

- `android.permission.START_PRINT_SERVICE_CONFIG_ACTIVITY`
- `com.android.printspooler.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.android.printspooler.permission.ACCESS_ALL_PRINT_JOBS`

### Shared & Native Library Dependencies

- `androidbasewidget`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `animation`
- `appcompat`
- `cardview`
- `core`
- `devicebaseinfo`
- `dynamicoverscroller`
- `flexible`
- `folme`
- `graphics`
- `haptic`
- `miuixbasewidget`
- `miuixstretchablewidget`
- `nest`
- `pickerwidget`
- `popupwidget`
- `recyclerview`
- `recyclerview_animator`
- `recyclerview_card`
- `slidingwidget`
- `smooth`
- `spring`
- `springback`
- `theme`
- `viewpager`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.support_view_smoothcorner`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.product.mod_device`
- `ro.vendor.display.dynamic_refresh_rate`

### Framework / Broadcast Actions

- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.MAIN`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.VIEW`
- `com.miui.mishare.action.PRINT_CONTROL`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`1`)

- `res/xml/provider_paths.xml` (`412` B)

