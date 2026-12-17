# Deep Reverse Engineering Analysis: `com.android.externalstorage`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.externalstorage` |
| **Label** | `External Storage` |
| **APK Path** | `/system/priv-app/ExternalStorageProvider/ExternalStorageProvider.apk` |
| **APK Size** | `60.4 KB` (`61,854` bytes) |
| **SHA-256** | `80737872ee85de12e6c3191c3af88cf86aa4163e5f4dffb4664c1be81a9c4ff2` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `11` | **Methods**: `258` | **Fields**: `43` | **Strings**: `501`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.externalstorage` | `11` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `0` | **Receivers**: `1` | **Providers**: `2`
- **Uses Permissions**: `5` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.MountReceiver` | `true` | `android.os.storage.action.VOLUME_STATE_CHANGED` |

### Content Providers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.ExternalStorageProvider` | `true` | `android.content.action.DOCUMENTS_PROVIDER` |
| `.TestDocumentsProvider` | `true` | `android.content.action.DOCUMENTS_PROVIDER` |

