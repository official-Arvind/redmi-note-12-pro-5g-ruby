# Deep Reverse Engineering Analysis: `com.android.wifi.resources`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `apex_modules` | **Partition**: `apex`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.wifi.resources` |
| **Label** | `System Wi-Fi Resources` |
| **APK Path** | `/apex/com.android.wifi/priv-app/ServiceWifiResources@UP1A.231005.007/ServiceWifiResources.apk` |
| **APK Size** | `1.09 MB` (`1,139,361` bytes) |
| **SHA-256** | `bdccaf1df44cf3348aaccc2a02b14b90510369ee32bc29f3b9bbd96ca4e60974` |
| **Version** | `R-initial` (code `1`) |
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
| `android.app.Activity` | `true` | `com.android.server.wifi.intent.action.SERVICE_WIFI_RESOURCES_APK` |

