# Deep Reverse Engineering Analysis: `com.android.providers.settings`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.providers.settings` |
| **Label** | `Settings Storage` |
| **APK Path** | `/system/priv-app/SettingsProvider/SettingsProvider.apk` |
| **APK Size** | `434.5 KB` (`444,963` bytes) |
| **SHA-256** | `724e60b207b03b245c4c357213564cf5ce4da7da2790ebf5350b75fa3895c2a6` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `96` | **Methods**: `1,452` | **Fields**: `270` | **Strings**: `3,531`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.providers.settings` | `41` |
| `android.provider.settings.validators` | `36` |
| `com.android.settingslib.devicestate` | `6` |
| `android.provider.settings.backup` | `5` |
| `kotlin.collections` | `5` |
| `com.android.settingslib.display` | `2` |
| `kotlin.jvm.internal` | `1` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `1` | **Receivers**: `0` | **Providers**: `1`
- **Uses Permissions**: `2` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.providers.settings.WriteFallbackSettingsFilesJobService` | `true` | — |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.providers.settings.SettingsProvider` | `true` | — |

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.vendor.gnss.hpLocSetUI`
- `ro.product.marketname`

### Framework / Broadcast Actions

- `android.intent.action.MAIN`
- `android.intent.action.USER_REMOVED`
- `android.intent.action.USER_STOPPED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`1`)

- `res/xml/bookmarks.xml` (`1368` B)

