# Deep Reverse Engineering Analysis: `com.xiaomi.xmsfkeeper`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.xiaomi.xmsfkeeper` |
| **Label** | `Xiaomi Service Framework Keeper` |
| **APK Path** | `/product/app/XMSFKeeperAll/XMSFKeeperAll.apk` |
| **APK Size** | `28.6 KB` (`29,254` bytes) |
| **SHA-256** | `01ed09894db4d6347ad5c8dab12a0dcfc9817e7b2bef6c469a4211da0478d55e` |
| **Version** | `1.0.6` (code `10006`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `17` | **Methods**: `117` | **Fields**: `46` | **Strings**: `244`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.xiaomi.xmsfkeeper` | `17` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `1` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `0` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.xmsfkeeper.KeeperService` | `false` | — |

