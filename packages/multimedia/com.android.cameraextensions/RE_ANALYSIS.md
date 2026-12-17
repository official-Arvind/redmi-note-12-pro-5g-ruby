# Deep Reverse Engineering Analysis: `com.android.cameraextensions`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `multimedia` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.cameraextensions` |
| **Label** | `CameraExtensionsProxy` |
| **APK Path** | `/system/app/CameraExtensionsProxy/CameraExtensionsProxy.apk` |
| **APK Size** | `60.4 KB` (`61,854` bytes) |
| **SHA-256** | `3ff69961d632b08fe63226d97b4b7c832f4278fdceb2bc3b99ee86dc63270428` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `29` | **Methods**: `470` | **Fields**: `149` | **Strings**: `638`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.cameraextensions` | `29` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `1` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `0` | **Custom Permissions**: `0` | **Shared Libraries**: `1`

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.CameraExtensionsProxyService` | `true` | — |

### Shared & Native Library Dependencies

- `androidx.camera.extensions.impl`

