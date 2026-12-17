# Deep Reverse Engineering Analysis: `com.android.overlay.systemui`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.overlay.systemui` |
| **APK Path** | `/product/overlay/GmsSystemUIOverlay.apk` |
| **APK Size** | `8.3 KB` (`8,542` bytes) |
| **SHA-256** | `14d20ad232875b199ef8c983a55d0a599db3b0b540cba08f8a939be4fddca78f` |
| **Version** | `1.0` (code `1`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Code Layout**: Resource-only / RRO overlay APK (zero embedded DEX bytecode).

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `0` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `0` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

