# Deep Reverse Engineering Analysis: `com.tencent.soter.soterserver`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `vendor`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.tencent.soter.soterserver` |
| **Label** | `SoterService` |
| **APK Path** | `/vendor/app/SoterService/SoterService.apk` |
| **APK Size** | `16.4 KB` (`16,791` bytes) |
| **SHA-256** | `cecabdb38ba87e769dc6f7f9afa7c908864d920d07ed9237f02ee72a18c89812` |
| **Version** | `12` (code `31`) |
| **SDK** | min `N/A` / target `32` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `25` | **Methods**: `185` | **Fields**: `29` | **Strings**: `271`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.tencent.soter.soterserver` | `18` |
| `vendor.microtrust.hardware.soter` | `7` |

### AIDL / Binder IPC Stubs

- `com.tencent.soter.soterserver.ISoterService$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `1` | **Receivers**: `1` | **Providers**: `0`
- **Uses Permissions**: `0` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.tencent.soter.soterserver.SoterService` | `true` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.tencent.soter.soterserver.SoterService$UserAppUninstallReceiver` | `true` | `android.intent.action.PACKAGE_FULLY_REMOVED` |

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.PACKAGE_FULLY_REMOVED`

