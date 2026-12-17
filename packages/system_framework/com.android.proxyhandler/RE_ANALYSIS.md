# Deep Reverse Engineering Analysis: `com.android.proxyhandler`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.proxyhandler` |
| **Label** | `ProxyHandler` |
| **APK Path** | `/system/priv-app/ProxyHandler/ProxyHandler.apk` |
| **APK Size** | `20.4 KB` (`20,894` bytes) |
| **SHA-256** | `c15476389a0e2fd803d6464c99bfc8e170b94828c5fbeb90e5f21de8b3b19525` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `6` | **Methods**: `97` | **Fields**: `12` | **Strings**: `180`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.proxyhandler` | `6` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `1` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `1` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.ProxyService` | `true` | — |

