# Deep Reverse Engineering Analysis: `com.google.android.connectivity.resources`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `apex_modules` | **Partition**: `apex`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.connectivity.resources` |
| **Label** | `System Connectivity Resources` |
| **APK Path** | `/apex/com.android.tethering/priv-app/ServiceConnectivityResourcesGoogle@351510080/ServiceConnectivityResourcesGoogle.apk` |
| **APK Size** | `253.0 KB` (`259,040` bytes) |
| **SHA-256** | `8d99d10a449ac6ace527db671012d63587a251fe3d3720de2b2d9456d0d1dcdc` |
| **Version** | `S-initial` (code `1`) |
| **SDK** | min `N/A` / target `35` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Code Layout**: Resource-only / RRO overlay APK (zero embedded DEX bytecode).

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `1` | **Services**: `0` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `0` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Activities (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `android.app.Activity` | `true` | `com.android.server.connectivity.intent.action.SERVICE_CONNECTIVITY_RESOURCES_APK` |

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`1` total, top 40 shown)

- `assets/NOTICE.html.gz` (`61.3 KB`)

