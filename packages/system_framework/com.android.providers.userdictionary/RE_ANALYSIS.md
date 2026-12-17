# Deep Reverse Engineering Analysis: `com.android.providers.userdictionary`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.providers.userdictionary` |
| **Label** | `User Dictionary` |
| **APK Path** | `/system/priv-app/UserDictionaryProvider/UserDictionaryProvider.apk` |
| **APK Size** | `32.4 KB` (`33,182` bytes) |
| **SHA-256** | `f947c9c75f8bf553bda114aa680df972c3a632ef793d8d7f7e8521978b46d5ea` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.shared` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `3` | **Methods**: `140` | **Fields**: `11` | **Strings**: `257`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.providers.userdictionary` | `3` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `0` | **Receivers**: `0` | **Providers**: `1`
- **Uses Permissions**: `1` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `UserDictionaryProvider` | `true` | — |

