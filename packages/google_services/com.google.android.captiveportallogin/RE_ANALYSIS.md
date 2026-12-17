# Deep Reverse Engineering Analysis: `com.google.android.captiveportallogin`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.captiveportallogin` |
| **Label** | `Captive Portal Login` |
| **APK Path** | `/system/app/CaptivePortalLoginGoogle/CaptivePortalLoginGoogle.apk` |
| **APK Size** | `703.2 KB` (`720,082` bytes) |
| **SHA-256** | `3064fe19ea90c71fc55abcfdb79ad1ff47b36659d57a3aa3e510edb60464c300` |
| **Version** | `15` (code `351510000`) |
| **SDK** | min `N/A` / target `35` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `204` | **Methods**: `1,857` | **Fields**: `568` | **Strings**: `2,636`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.captiveportallogin` | `31` |
| `androidx.profileinstaller` | `29` |
| `androidx.browser.customtabs` | `23` |
| `com.android.captiveportallogin.com` | `22` |
| `androidx.swiperefreshlayout.widget` | `19` |
| `androidx.concurrent.futures` | `11` |
| `androidx.core.view` | `11` |
| `com.android.captiveportallogin.android` | `9` |
| `com.android.captiveportallogin.kotlin` | `7` |
| `androidx.versionedparcelable` | `6` |
| `androidx.core.content` | `5` |
| `androidx.lifecycle` | `5` |
| `androidx.startup` | `5` |
| `androidx.core.graphics.drawable` | `4` |
| `androidx.core.app` | `3` |
| `androidx.collection.internal` | `2` |
| `androidx.core.util` | `2` |
| `androidx.interpolator.view.animation` | `2` |
| `androidx.tracing` | `2` |
| `androidx.annotation` | `1` |
| `androidx.browser` | `1` |
| `androidx.browser.browseractions` | `1` |
| `androidx.collection` | `1` |
| `androidx.core` | `1` |
| `androidx.swiperefreshlayout` | `1` |

### AIDL / Binder IPC Stubs

- `com.android.captiveportallogin.android.support.customtabs.ICustomTabsCallback$Stub`
- `com.android.captiveportallogin.android.support.customtabs.ICustomTabsService$Stub`
- `com.android.captiveportallogin.android.support.customtabs.ICustomTabsService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `1` | **Services**: `1` | **Receivers**: `1` | **Providers**: `2`
- **Uses Permissions**: `12` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Activities (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.captiveportallogin.CaptivePortalLoginActivity` | `true` | `android.intent.category.DEFAULT` |

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.captiveportallogin.DownloadService` | `false` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.core.content.FileProvider` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.captiveportallogin.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.DIAL`
- `android.intent.action.PROXY_CHANGE`
- `android.intent.action.SENDTO`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`2` total, top 40 shown)

- `assets/NOTICE.html.gz` (`83.6 KB`)
- `assets/quantum_ic_warning_amber_96.png` (`0.7 KB`)

### `res/xml/` Configuration Files (`3`)

- `res/xml/file_paths.xml` (`400` B)
- `res/xml/image_share_filepaths.xml` (`308` B)
- `res/xml/splits0.xml` (`8404` B)

