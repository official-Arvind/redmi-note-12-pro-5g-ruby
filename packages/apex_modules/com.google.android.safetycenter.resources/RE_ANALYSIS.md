# Deep Reverse Engineering Analysis: `com.google.android.safetycenter.resources`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `apex_modules` | **Partition**: `apex`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.safetycenter.resources` |
| **Label** | `Google Safety Center Resources` |
| **APK Path** | `/apex/com.android.permission/priv-app/GoogleSafetyCenterResources@351512100/GoogleSafetyCenterResources.apk` |
| **APK Size** | `1.16 MB` (`1,212,069` bytes) |
| **SHA-256** | `b77eb94355eb71916c7bf6ccb6fdadd9e370b03157357fe892b961683999a6e5` |
| **Version** | `33 system image` (code `339999900`) |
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
| `android.app.Activity` | `true` | `com.android.safetycenter.intent.action.SAFETY_CENTER_RESOURCES_APK` |

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`1` total, top 40 shown)

- `assets/NOTICE.html.gz` (`61.3 KB`)

