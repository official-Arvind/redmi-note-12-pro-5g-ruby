# Deep Reverse Engineering Analysis: `com.android.stk`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.stk` |
| **Label** | `SIM Toolkit` |
| **APK Path** | `/system/priv-app/Stk1/Stk1.apk` |
| **APK Size** | `6.65 MB` (`6,975,768` bytes) |
| **SHA-256** | `92e63ca021e4eec2fae2d0cb3970593ca9ed1b865312202260fc16dc0d5a5919` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.phone` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `3,107` | **Methods**: `26,844` | **Fields**: `30,241` | **Strings**: `38,000`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.material` | `384` |
| `androidx.appcompat.widget` | `150` |
| `androidx.fragment.app` | `119` |
| `androidx.recyclerview.widget` | `117` |
| `miuix.appcompat.internal.app` | `93` |
| `androidx.core.view` | `88` |
| `miuix.appcompat.internal.view` | `83` |
| `com.android.stk` | `76` |
| `androidx.lifecycle` | `68` |
| `androidx.transition` | `68` |
| `androidx.appcompat.app` | `65` |
| `miuix.animation` | `63` |
| `miuix.appcompat.app` | `62` |
| `miuix.appcompat.app.floatingactivity` | `56` |
| `miuix.animation.controller` | `53` |
| `miuix.animation.internal` | `48` |
| `androidx.emoji2.text` | `46` |
| `androidx.appcompat.view.menu` | `43` |
| `androidx.constraintlayout.core.widgets` | `41` |
| `miuix.preference` | `40` |
| `miuix.animation.property` | `37` |
| `miuix.appcompat.widget` | `36` |
| `miuix.pickerwidget.widget` | `36` |
| `androidx.preference` | `34` |
| `miuix.overscroller.internal.dynamicanimation` | `34` |
| `miuix.animation.function` | `33` |
| `miuix.animation.utils` | `33` |
| `miuix.animation.physics` | `32` |
| `miuix.animation.easing` | `31` |
| `androidx.core.widget` | `30` |
| `androidx.profileinstaller` | `30` |
| `miuix.animation.motion` | `28` |
| `androidx.constraintlayout.widget` | `27` |
| `androidx.core.view.accessibility` | `27` |
| `miuix.view.animation` | `24` |

### AIDL / Binder IPC Stubs

- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub$Proxy`
- `miuix.appcompat.app.floatingactivity.multiapp.IServiceNotify$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `7` | **Services**: `1` | **Receivers**: `3` | **Providers**: `1`
- **Uses Permissions**: `15` | **Custom Permissions**: `1` | **Shared Libraries**: `34`

### Activities (`7`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.stk.StkMain` | `true` | `android.intent.action.MAIN`, `android.intent.category.LAUNCHER` |
| `com.android.stk.StkLauncherActivity` | `false` | `android.intent.action.VIEW`, `android.intent.action.PICK`, `android.intent.category.DEFAULT` |
| `com.android.stk.StkMenuActivity` | `false` | `android.intent.action.VIEW`, `android.intent.action.PICK`, `android.intent.category.DEFAULT` |
| `com.android.stk.StkInputActivity` | `false` | `android.intent.action.VIEW`, `android.intent.action.EDIT`, `android.intent.category.DEFAULT` |
| `com.android.stk.StkDialogActivity` | `false` | — |
| `com.android.stk.ToneDialog` | `false` | — |
| `com.android.stk.StkMainHide` | `true` | `miui.intent.action.StkMainHide` |

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.stk.StkAppService` | `implicit` | — |

### Broadcast Receivers (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.stk.StkCmdReceiver` | `true` | — |
| `com.android.stk.BootCompletedReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.SIM_STATE_CHANGED`, `android.intent.action.USER_INITIALIZE` |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.stk.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

### Shared & Native Library Dependencies

- `androidbasewidget`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `animation`
- `app_description_content`
- `app_description_title`
- `app_hide_enable`
- `appcompat`
- `cardview`
- `com.miui.system`
- `core`
- `devicebaseinfo`
- `dynamicoverscroller`
- `flexible`
- `folme`
- `graphics`
- `haptic`
- `miui.supportAppContinuity`
- `miuixbasewidget`
- `miuixpreference`
- `miuixstretchablewidget`
- `nest`
- `os_private_label`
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
- `persist.vendor.operator.optr`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.product.mod_device`
- `ro.vendor.display.dynamic_refresh_rate`

### Framework / Broadcast Actions

- `android.intent.action.AIRPLANE_MODE`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.SEARCH`
- `android.intent.action.SIM_STATE_CHANGED`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_ACTIVITY_NOTIFICATION`
- `android.intent.action.USER_INITIALIZE`
- `android.intent.action.USER_PRESENT`
- `android.intent.action.VIEW`
- `android.intent.action.stk.finish_activity`
- `com.mediatek.intent.action.ACTION_SUBINFO_RECORD_UPDATED`
- `com.mediatek.intent.action.RADIO_STATE_CHANGED`
- `miui.intent.action.STK_STATISTIC`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`1`)

- `res/xml/menu_conf.xml` (`572` B)

