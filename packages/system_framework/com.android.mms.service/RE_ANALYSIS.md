# Deep Reverse Engineering Analysis: `com.android.mms.service`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.mms.service` |
| **Label** | `MmsService` |
| **APK Path** | `/system/priv-app/MtkMmsService/MtkMmsService.apk` |
| **APK Size** | `381.6 KB` (`390,717` bytes) |
| **SHA-256** | `c6f59d7d1f2c4ea1de0a803e5671697ee7102f24adca71072e81e81aae812375` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.phone` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `219` | **Methods**: `2,752` | **Fields**: `601` | **Strings**: `3,209`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.protobuf` | `156` |
| `com.android.mms.service` | `49` |
| `com.android.mms` | `13` |
| `androidx.annotation` | `1` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `1` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `10` | **Custom Permissions**: `0` | **Shared Libraries**: `1`

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.MmsService` | `true` | — |

### Shared & Native Library Dependencies

- `org.apache.http.legacy`

## 4. System Integration & Hook Surface (Extracted from DEX)

### ContentProvider URIs

- `content://mms/`
- `content://sms/`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`1`)

- `res/xml/mms_config.xml` (`156` B)

