# Deep Reverse Engineering Analysis: `com.miui.accessibility`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.accessibility` |
| **Label** | `Mi Ditto` |
| **APK Path** | `/data/app/~~AuI5LCwFmBO7O9Dy4s_Ynw==/com.miui.accessibility-2N2uzMQRHQyVAGeirowQDw==/base.apk` |
| **APK Size** | `4.42 MB` (`4,637,647` bytes) |
| **SHA-256** | `78a1e3988f63a30e39b0946e8ce2caf35aed4bb230b328e81ad18ca006bf2137` |
| **Version** | `V0.5.1.GL` (code `225031420`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/RELEASEK.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `2,924` | **Methods**: `20,386` | **Fields**: `10,348` | **Strings**: `16,003`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `androidx.recyclerview.widget` | `111` |
| `androidx.fragment.app` | `92` |
| `com.xiaomi.onetrack.util` | `89` |
| `g0` | `79` |
| `androidx.appcompat.widget` | `76` |
| `j` | `75` |
| `miuix.appcompat.internal.app` | `72` |
| `f1` | `67` |
| `miuix.appcompat.app` | `65` |
| `com.miui.accessibility.common` | `64` |
| `androidx.preference` | `61` |
| `com.xiaomi.onetrack.api` | `60` |
| `miuix.animation.controller` | `54` |
| `y0` | `52` |
| `androidx.lifecycle` | `48` |
| `miuix.animation.internal` | `47` |
| `e1` | `46` |
| `miuix.animation` | `45` |
| `miuix.preference` | `45` |
| `miuix.appcompat.internal.view` | `44` |
| `com.xiaomi.onetrack.c` | `41` |
| `d` | `41` |
| `c1` | `38` |
| `miuix.animation.property` | `37` |
| `com.miui.accessibility.simultaneous` | `36` |
| `miuix.animation.utils` | `34` |
| `miuix.pickerwidget.widget` | `33` |
| `miuix.animation.physics` | `32` |
| `androidx.appcompat.view.menu` | `31` |
| `com.xiaomi.ai.vision` | `31` |
| `miuix.animation.easing` | `31` |
| `miuix.animation.function` | `28` |
| `miuix.animation.motion` | `27` |
| `com.xiaomi.onetrack` | `26` |
| `n4` | `25` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `4` | **Services**: `3` | **Receivers**: `1` | **Providers**: `2`
- **Uses Permissions**: `29` | **Custom Permissions**: `2` | **Shared Libraries**: `24`

### Activities (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.accessibility.simultaneous.interpretation.TransparentActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.miui.accessibility.simultaneous.interpretation.ui.fullscreen.FullScreenActivity` | `false` | `miui.intent.action.SI_FULL_MODE`, `android.intent.category.DEFAULT` |
| `com.miui.accessibility.simultaneous.interpretation.ui.fullscreen.SiSettingsActivity` | `false` | `miui.intent.action.A11Y_SI_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.miui.accessibility.simultaneous.interpretation.translate.VoiceTranslateSettings` | `true` | `com.android.settings.action.AI_ENHANCED_SETTINGS`, `android.intent.category.DEFAULT` |

### Services (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.accessibility.simultaneous.interpretation.SiRecognitionService` | `false` | — |
| `com.miui.accessibility.simultaneous.interpretation.TransparentService` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.accessibility.simultaneous.interpretation.ui.floatwindow.FloatWindowService` | `false` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.accessibility.simultaneous.interpretation.TranslateStateProvider` | `true` | — |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.miui.accessibility.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.miui.accessibility.permission.ACCESS_SI`

### Shared & Native Library Dependencies

- `androidbasewidget`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `animation`
- `cardview`
- `core`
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
- `viewpager`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.support_view_smoothcorner`
- `ro.miui.cust_variant`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.brand`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.vendor.audio.onlinesi.mute.support`
- `ro.vendor.display.dynamic_refresh_rate`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.lbe.security.miui.autostartmgr`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.analytics.OneTrackProvider/traceId`
- `content://com.miui.simultaneous.interpretation`
- `content://com.vivo.vms.IdProvider/IdentifierId/OAID`

### Framework / Broadcast Actions

- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEARCH`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.VIEW`
- `com.miui.accessibility.action.PRIVACY_REVOKE`
- `com.miui.accessibility.action.PRIVACY_UPDATE`
- `com.miui.action.RESIZABLE_ACTIONBAR`
- `miui.action.SI_VOIP_RECORD_STATE_CHANGED`
- `miui.intent.action.APP_PERM_EDITOR`
- `miui.intent.action.PRIVACY_DECLARE`
- `miui.intent.action.SYSTEM_PERMISSION_DECLARE_NEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`2` total, top 40 shown)

- `assets/dexopt/baseline.prof` (`0.2 KB`)
- `assets/dexopt/baseline.profm` (`0.0 KB`)

