# Deep Reverse Engineering Analysis: `com.miui.systemui.carriers.overlay`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.systemui.carriers.overlay` |
| **Label** | `MccMncOverlay` |
| **APK Path** | `/product/overlay/MccMncOverlay.apk` |
| **APK Size** | `48.3 KB` (`49,502` bytes) |
| **SHA-256** | `ba2120141153dd7cbd430be54c695243161d8fc80caf9cbb4624f4be2d52512c` |
| **Version** | `1.0` (code `1`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Code Layout**: Resource-only / RRO overlay APK (zero embedded DEX bytecode).

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `0` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `0` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

