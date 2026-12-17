# Deep Reverse Engineering Analysis: `android.autoinstalls.config.Xiaomi.model`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `android.autoinstalls.config.Xiaomi.model` |
| **Label** | `PlayAutoInstalls` |
| **APK Path** | `/data/app/~~pyJKR5leSEAC6LwEzlVOMg==/android.autoinstalls.config.Xiaomi.model-A4BjVQK8WZ7Q8Tu3CKrz1g==/base.apk` |
| **APK Size** | `32.5 KB` (`33,313` bytes) |
| **SHA-256** | `b77ca5e74385916ecacfa339705c636682bc097dce4746ecd27ddd62fd125b14` |
| **Version** | `1001` (code `1001`) |
| **SDK** | min `N/A` / target `33` |
| **Signing Certs** | `META-INF/PLATFORM.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `5` | **Methods**: `6` | **Fields**: `17` | **Strings**: `44`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `android.autoinstalls.config.Xiaomi` | `5` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `0` | **Receivers**: `1` | **Providers**: `0`
- **Uses Permissions**: `0` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `android.autoinstalls.config.Xiaomi.model.DummyReceiver` | `false` | `android.autoinstalls.config.action.PLAY_AUTO_INSTALL` |

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`2`)

- `res/xml/auto_install.xml` (`1824` B)
- `res/xml/default_layout.xml` (`160` B)

