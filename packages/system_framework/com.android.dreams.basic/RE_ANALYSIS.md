# Deep Reverse Engineering Analysis: `com.android.dreams.basic`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.dreams.basic` |
| **Label** | `Basic Daydreams` |
| **APK Path** | `/system/app/BasicDreams/BasicDreams.apk` |
| **APK Size** | `185.1 KB` (`189,578` bytes) |
| **SHA-256** | `663df2d4e7b61c06c4418a4261fc3d09c11f01b7c2c5ede7292db06295a97793` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `6` | **Methods**: `125` | **Fields**: `45` | **Strings**: `268`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.dreams.basic` | `6` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `1` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `0` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `Colors` | `true` | `android.intent.category.DEFAULT` |

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`1`)

- `res/xml/screensaver_info.xml` (`272` B)

