# Deep Reverse Engineering Analysis: `com.android.wifi.resources.overlay`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `vendor`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.wifi.resources.overlay` |
| **APK Path** | `/vendor/overlay/WifiResOverlay/WifiResOverlay.apk` |
| **APK Size** | `12.3 KB` (`12,638` bytes) |
| **SHA-256** | `df8bd5f6cc9c04dbff3b9d2697ebf7da9afcbe83b1ce0d6a00c21b1b2512686c` |
| **Version** | `1.0` (code `1`) |
| **SDK** | min `N/A` / target `31` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Code Layout**: Resource-only / RRO overlay APK (zero embedded DEX bytecode).

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `0` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `0` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

