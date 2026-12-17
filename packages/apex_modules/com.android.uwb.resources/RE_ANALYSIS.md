# Deep Reverse Engineering Analysis: `com.android.uwb.resources`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `apex_modules` | **Partition**: `apex`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.uwb.resources` |
| **Label** | `System UWB Resources` |
| **APK Path** | `/apex/com.android.uwb/priv-app/ServiceUwbResources@UP1A.231005.007/ServiceUwbResources.apk` |
| **APK Size** | `12.3 KB` (`12,638` bytes) |
| **SHA-256** | `4762f9c68fb9d7c8f30811d5a9a3293017f1bc9456842e61455fc713cbb1fa4f` |
| **Version** | `T-initial` (code `1`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Code Layout**: Resource-only / RRO overlay APK (zero embedded DEX bytecode).

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `1` | **Services**: `0` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `0` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Activities (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `android.app.Activity` | `true` | `com.android.server.uwb.intent.action.SERVICE_UWB_RESOURCES_APK` |

