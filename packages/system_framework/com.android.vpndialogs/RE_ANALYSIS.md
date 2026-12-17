# Deep Reverse Engineering Analysis: `com.android.vpndialogs`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.vpndialogs` |
| **Label** | `VpnDialogs` |
| **APK Path** | `/system_ext/priv-app/MiuiVpnDialogs/MiuiVpnDialogs.apk` |
| **APK Size** | `4.43 MB` (`4,641,150` bytes) |
| **SHA-256** | `5bdde3ff53f5e20aadc202d9d9971f72c85d4af59bc2b40803d5471ec66dc856` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `1,658` | **Methods**: `13,852` | **Fields**: `12,561` | **Strings**: `20,763`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `androidx.appcompat.widget` | `148` |
| `miuix.appcompat.internal.app` | `74` |
| `androidx.fragment.app` | `72` |
| `miuix.appcompat.internal.view` | `66` |
| `androidx.lifecycle` | `64` |
| `androidx.appcompat.app` | `54` |
| `androidx.core.view` | `54` |
| `miuix.appcompat.app` | `54` |
| `miuix.animation` | `52` |
| `miuix.appcompat.app.floatingactivity` | `46` |
| `androidx.appcompat.view.menu` | `43` |
| `androidx.emoji2.text` | `41` |
| `miuix.animation.controller` | `38` |
| `androidx.constraintlayout.core.widgets` | `35` |
| `miuix.pickerwidget.widget` | `35` |
| `miuix.animation.property` | `34` |
| `miuix.animation.internal` | `33` |
| `miuix.animation.utils` | `27` |
| `androidx.constraintlayout.widget` | `25` |
| `miuix.animation.physics` | `25` |
| `kotlin.jvm.functions` | `23` |
| `androidx.activity` | `22` |
| `miuix.view.animation` | `21` |
| `androidx.core.provider` | `20` |
| `androidx.emoji2.viewsintegration` | `17` |
| `miuix.core.util` | `17` |
| `miuix.autodensity` | `16` |
| `miuix.internal.view` | `16` |
| `miuix.view` | `16` |
| `androidx.collection` | `15` |
| `androidx.core.content.res` | `15` |
| `androidx.core.view.accessibility` | `15` |
| `androidx.appcompat.view` | `14` |
| `androidx.core.app` | `14` |
| `miuix.internal.widget` | `14` |

### AIDL / Binder IPC Stubs

- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub$Proxy`
- `miuix.appcompat.app.floatingactivity.multiapp.IServiceNotify$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `4` | **Services**: `0` | **Receivers**: `0` | **Providers**: `1`
- **Uses Permissions**: `6` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Activities (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.vpndialogs.ConfirmDialog` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT` |
| `com.android.vpndialogs.PlatformVpnConfirmDialog` | `true` | — |
| `com.android.vpndialogs.ManageDialog` | `true` | — |
| `com.android.vpndialogs.AlwaysOnDisconnectedDialog` | `true` | — |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.vpndialogs.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.support_view_smoothcorner`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryscale`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.product.device`
- `ro.product.mod_device`

### Framework / Broadcast Actions

- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`

