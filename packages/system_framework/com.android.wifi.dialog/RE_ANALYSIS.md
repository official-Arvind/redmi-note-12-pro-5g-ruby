# Deep Reverse Engineering Analysis: `com.android.wifi.dialog`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.wifi.dialog` |
| **APK Path** | `/system_ext/priv-app/MiuiWifiDialog/MiuiWifiDialog.apk` |
| **APK Size** | `4.63 MB` (`4,852,602` bytes) |
| **SHA-256** | `419be5f044e20bec6dc950e3e65ce992ee27abf1afd7940daaaab8ff9e25f036` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `33` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `1,618` | **Methods**: `13,281` | **Fields**: `11,719` | **Strings**: `19,901`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `androidx.appcompat.widget` | `148` |
| `androidx.fragment.app` | `79` |
| `androidx.lifecycle` | `65` |
| `miuix.appcompat.internal.app` | `60` |
| `androidx.appcompat.app` | `54` |
| `miuix.appcompat.internal.view` | `54` |
| `androidx.core.view` | `53` |
| `miuix.animation` | `52` |
| `miuix.appcompat.app.floatingactivity` | `48` |
| `androidx.emoji2.text` | `45` |
| `androidx.appcompat.view.menu` | `43` |
| `miuix.animation.controller` | `38` |
| `miuix.appcompat.app` | `38` |
| `androidx.constraintlayout.core.widgets` | `35` |
| `miuix.pickerwidget.widget` | `35` |
| `miuix.animation.property` | `33` |
| `miuix.animation.internal` | `32` |
| `com.android.wifi.dialog` | `31` |
| `miuix.animation.utils` | `27` |
| `androidx.activity` | `26` |
| `androidx.constraintlayout.widget` | `25` |
| `miuix.animation.physics` | `25` |
| `kotlin.jvm.functions` | `23` |
| `miuix.view.animation` | `21` |
| `androidx.core.provider` | `20` |
| `androidx.profileinstaller` | `19` |
| `kotlin.collections` | `18` |
| `androidx.emoji2.viewsintegration` | `17` |
| `androidx.collection` | `16` |
| `miuix.internal.view` | `16` |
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

- **Activities**: `2` | **Services**: `0` | **Receivers**: `1` | **Providers**: `1`
- **Uses Permissions**: `3` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Activities (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `android.app.Activity` | `true` | `com.android.server.wifi.intent.action.WIFI_DIALOG_APK` |
| `com.android.wifi.dialog.WifiDialogActivity` | `implicit` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.wifi.dialog.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.muiltdisplay_type`
- `ro.miui.ui.font.animation`
- `ro.product.device`
- `ro.product.mod_device`

### Framework / Broadcast Actions

- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`

