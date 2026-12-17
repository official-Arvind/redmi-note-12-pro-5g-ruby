# Deep Reverse Engineering Analysis: `com.modemdebug`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.modemdebug` |
| **APK Path** | `/system/app/XiaomiModemDebugService/XiaomiModemDebugService.apk` |
| **APK Size** | `12.4 KB` (`12,702` bytes) |
| **SHA-256** | `f88a0946048c13d5a6936c2576940d1e5bcc88080dcb0a41198f0294543e392e` |
| **Version** | `3.0` (code `3`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `3` | **Methods**: `38` | **Fields**: `3` | **Strings**: `92`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.modemdebug` | `3` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `1` | **Receivers**: `1` | **Providers**: `0`
- **Uses Permissions**: `2` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.ModemDebugService` | `false` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.ModemDebugReceiver` | `true` | — |

