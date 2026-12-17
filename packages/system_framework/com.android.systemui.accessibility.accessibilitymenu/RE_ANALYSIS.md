# Deep Reverse Engineering Analysis: `com.android.systemui.accessibility.accessibilitymenu`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.systemui.accessibility.accessibilitymenu` |
| **APK Path** | `/system_ext/priv-app/AccessibilityMenu/AccessibilityMenu.apk` |
| **APK Size** | `1.50 MB` (`1,574,996` bytes) |
| **SHA-256** | `af7df4941d764666d2e6dd9604bd587d9789b9fd04d56e0621b9ff1ce1645bef` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `1,029` | **Methods**: `8,648` | **Fields**: `3,164` | **Strings**: `8,383`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `androidx.appcompat.widget` | `126` |
| `androidx.fragment.app` | `93` |
| `androidx.recyclerview.widget` | `79` |
| `androidx.preference` | `67` |
| `androidx.core.view` | `56` |
| `androidx.lifecycle` | `56` |
| `androidx.emoji2.text` | `43` |
| `androidx.appcompat.view.menu` | `42` |
| `androidx.appcompat.app` | `40` |
| `com.android.systemui.accessibility` | `29` |
| `androidx.activity` | `26` |
| `kotlin.jvm.functions` | `23` |
| `androidx.profileinstaller` | `18` |
| `kotlin.collections` | `18` |
| `androidx.core.provider` | `17` |
| `androidx.emoji2.viewsintegration` | `17` |
| `androidx.core.content.res` | `16` |
| `androidx.collection` | `15` |
| `androidx.appcompat.view` | `14` |
| `androidx.viewpager.widget` | `14` |
| `androidx.core.view.accessibility` | `13` |
| `androidx.fragment.app.strictmode` | `12` |
| `androidx.coordinatorlayout.widget` | `11` |
| `androidx.core.app` | `11` |
| `androidx.activity.result` | `10` |
| `kotlin` | `10` |
| `androidx.concurrent.futures` | `9` |
| `androidx.core.widget` | `9` |
| `kotlin.jvm.internal` | `9` |
| `androidx.core.graphics` | `8` |
| `androidx.core.os` | `8` |
| `androidx.savedstate` | `8` |
| `kotlin.coroutines.jvm.internal` | `8` |
| `androidx.arch.core.internal` | `7` |
| `androidx.lifecycle.viewmodel` | `7` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `1` | **Services**: `1` | **Receivers**: `1` | **Providers**: `1`
- **Uses Permissions**: `5` | **Custom Permissions**: `1` | **Shared Libraries**: `1`

### Activities (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.systemui.accessibility.accessibilitymenu.activity.A11yMenuSettingsActivity` | `true` | `android.intent.action.MAIN` |

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.systemui.accessibility.accessibilitymenu.AccessibilityMenuService` | `false` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.systemui.accessibility.accessibilitymenu.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

### Shared & Native Library Dependencies

- `org.apache.http.legacy`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.SCREEN_OFF`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.VIEW`
- `android.intent.action.VOICE_COMMAND`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`2`)

- `res/xml/accessibilitymenu_preferences.xml` (`756` B)
- `res/xml/accessibilitymenu_service.xml` (`720` B)

