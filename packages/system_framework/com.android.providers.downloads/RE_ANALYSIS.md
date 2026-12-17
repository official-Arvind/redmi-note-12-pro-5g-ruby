# Deep Reverse Engineering Analysis: `com.android.providers.downloads`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.providers.downloads` |
| **Label** | `Downloads` |
| **APK Path** | `/system/priv-app/DownloadProvider/DownloadProvider.apk` |
| **APK Size** | `3.01 MB` (`3,155,457` bytes) |
| **SHA-256** | `582be9fcf9bf97a189c5d69eb74fc51abae464d74b874b173d346671f0c4a754` |
| **Version** | `22.11.14.106` (code `221114106`) |
| **SDK** | min `N/A` / target `33` |
| **Shared User ID** | `android.media` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `2,357` | **Methods**: `20,458` | **Fields**: `5,003` | **Strings**: `18,954`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.common.collect` | `835` |
| `com.google.common.util` | `310` |
| `com.google.common.base` | `165` |
| `com.google.common.graph` | `126` |
| `com.google.common.cache` | `122` |
| `com.google.gson.internal` | `100` |
| `com.android.providers.downloads` | `93` |
| `com.google.common.hash` | `91` |
| `com.google.common.io` | `81` |
| `com.google.common.reflect` | `74` |
| `com.google.common.primitives` | `66` |
| `com.michael.corelib.internet` | `51` |
| `com.google.gson` | `42` |
| `com.google.common.math` | `36` |
| `com.google.common.eventbus` | `28` |
| `javax.annotation` | `24` |
| `com.michael.corelib.coreutils` | `21` |
| `com.google.common.escape` | `19` |
| `com.google.common.net` | `16` |
| `com.michael.corelib.filedownload` | `9` |
| `javax.annotation.meta` | `7` |
| `com.google.gson.stream` | `6` |
| `com.google.common.annotations` | `4` |
| `com.google.common.html` | `4` |
| `com.google.common.xml` | `4` |
| `com.google.gson.annotations` | `4` |
| `com.michael.corelib.io` | `4` |
| `javax.annotation.concurrent` | `4` |
| `com.google.thirdparty.publicsuffix` | `3` |
| `com.michael.corelib.aop` | `2` |
| `com.michael.corelib.config` | `2` |
| `com.michael.corelib.corelog` | `2` |
| `com.google.gson.reflect` | `1` |
| `com.michael.corelib` | `1` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `2` | **Receivers**: `1` | **Providers**: `2`
- **Uses Permissions**: `19` | **Custom Permissions**: `6` | **Shared Libraries**: `0`

### Services (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.DownloadJobService` | `true` | — |
| `.DownloadIdleService` | `true` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.DownloadReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.UID_REMOVED`, `android.intent.action.MEDIA_MOUNTED` |

### Content Providers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.DownloadProvider` | `true` | — |
| `.DownloadStorageProvider` | `true` | `android.content.action.DOCUMENTS_PROVIDER` |

### Custom Permissions Declared

- `android.permission.ACCESS_ALL_DOWNLOADS`
- `android.permission.ACCESS_DOWNLOAD_MANAGER`
- `android.permission.ACCESS_DOWNLOAD_MANAGER_ADVANCED`
- `android.permission.DOWNLOAD_CACHE_NON_PURGEABLE`
- `android.permission.DOWNLOAD_WITHOUT_NOTIFICATION`
- `android.permission.SEND_DOWNLOAD_COMPLETED_INTENTS`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.DOWNLOAD_CANCEL`
- `android.intent.action.DOWNLOAD_COMPLETE`
- `android.intent.action.DOWNLOAD_COMPLETED`
- `android.intent.action.DOWNLOAD_HIDE`
- `android.intent.action.DOWNLOAD_LIST`
- `android.intent.action.DOWNLOAD_NOTIFICATION_CLICKED`
- `android.intent.action.DOWNLOAD_OPEN`
- `android.intent.action.MEDIA_MOUNTED`
- `android.intent.action.MEDIA_SCANNER_SCAN_FILE`
- `android.intent.action.NETWORK_STATE_TIP_HIDE`
- `android.intent.action.UID_REMOVED`
- `android.intent.action.VIEW`
- `android.intent.action.VIEW_DOWNLOADS`
- `miui.intent.action.MIUI_REGION_CHANGED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`1` total, top 40 shown)

- `assets/setting.cfg` (`0.5 KB`)

