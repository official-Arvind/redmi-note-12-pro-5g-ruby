# Deep Reverse Engineering Analysis: `com.android.pacprocessor`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.pacprocessor` |
| **Label** | `PacProcessor` |
| **APK Path** | `/system/app/PacProcessor/PacProcessor.apk` |
| **APK Size** | `12.4 KB` (`12,702` bytes) |
| **SHA-256** | `7702e66d240eb89eae00f9448d4177268bd39fcbc3a31f70e04c188801e61d02` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `3` | **Methods**: `32` | **Fields**: `5` | **Strings**: `81`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.pacprocessor` | `3` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `1` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `2` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.PacService` | `true` | — |

