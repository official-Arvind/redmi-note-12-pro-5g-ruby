# Deep Reverse Engineering Analysis: `com.android.musicfx`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.musicfx` |
| **Label** | `MusicFX` |
| **APK Path** | `/system/priv-app/MusicFX/MusicFX.apk` |
| **APK Size** | `156.9 KB` (`160,621` bytes) |
| **SHA-256** | `11cfeea8ed3de83b420ac43fc4d0e93f353f466b309a3c3172de6334616ec125` |
| **Version** | `1.4` (code `10400`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `22` | **Methods**: `353` | **Fields**: `113` | **Strings**: `658`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.musicfx` | `22` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `3` | **Services**: `1` | **Receivers**: `2` | **Providers**: `0`
- **Uses Permissions**: `2` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Activities (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.ActivityMusic` | `true` | `android.media.action.DISPLAY_AUDIO_EFFECT_CONTROL_PANEL`, `android.intent.category.DEFAULT`, `android.intent.category.CATEGORY_CONTENT_MUSIC` |
| `.ControlPanelPicker` | `implicit` | — |
| `Compatibility$Redirector` | `true` | `android.media.action.DISPLAY_AUDIO_EFFECT_CONTROL_PANEL`, `android.intent.category.DEFAULT` |

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `Compatibility$Service` | `false` | — |

### Broadcast Receivers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.ControlPanelReceiver` | `true` | `android.media.action.OPEN_AUDIO_EFFECT_CONTROL_SESSION`, `android.media.action.CLOSE_AUDIO_EFFECT_CONTROL_SESSION`, `android.intent.category.DEFAULT` |
| `Compatibility$Receiver` | `true` | `android.intent.action.PACKAGE_ADDED`, `android.intent.action.PACKAGE_REPLACED`, `android.intent.action.PACKAGE_REMOVED` |

