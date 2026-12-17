# Deep Reverse Engineering Analysis: `com.android.compos.payload`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `apex_modules` | **Partition**: `apex`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.compos.payload` |
| **APK Path** | `/apex/com.android.compos/app/CompOSPayloadApp@UP1A.231005.007/CompOSPayloadApp.apk` |
| **APK Size** | `12.6 KB` (`12,942` bytes) |
| **SHA-256** | `a8bd915f32233620e0463bfee0f9229ca6e1e27a65a47098adb4e51609b2cb16` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Code Layout**: Resource-only / RRO overlay APK (zero embedded DEX bytecode).

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `0` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `0` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`4` total, top 40 shown)

- `assets/vm_config.json` (`0.5 KB`)
- `assets/vm_config_staged.json` (`0.5 KB`)
- `assets/vm_config_system_ext.json` (`0.6 KB`)
- `assets/vm_config_system_ext_staged.json` (`0.6 KB`)

