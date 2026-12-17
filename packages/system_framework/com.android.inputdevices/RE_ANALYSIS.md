# Deep Reverse Engineering Analysis: `com.android.inputdevices`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.inputdevices` |
| **Label** | `Input Devices` |
| **APK Path** | `/system/priv-app/InputDevices/InputDevices.apk` |
| **APK Size** | `268.2 KB` (`274,676` bytes) |
| **SHA-256** | `36d39b81dac4a6c4f4cbfb25fe467e0577c55f868e456a3649f3d831bb8d26c9` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `1` | **Methods**: `3` | **Fields**: `0` | **Strings**: `10`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.inputdevices` | `1` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `0` | **Receivers**: `1` | **Providers**: `0`
- **Uses Permissions**: `0` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.InputDeviceReceiver` | `true` | `android.hardware.input.action.QUERY_KEYBOARD_LAYOUTS` |

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`1`)

- `res/xml/keyboard_layouts.xml` (`9976` B)

