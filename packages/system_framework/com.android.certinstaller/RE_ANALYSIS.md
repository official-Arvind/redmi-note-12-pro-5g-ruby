# Deep Reverse Engineering Analysis: `com.android.certinstaller`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.certinstaller` |
| **Label** | `Certificate Installer` |
| **APK Path** | `/system/app/CertInstaller/CertInstaller.apk` |
| **APK Size** | `561.0 KB` (`574,446` bytes) |
| **SHA-256** | `07e2f5922e45bf8a5fabff1d3f51ce7567ca300f02f07080bcf0974aadff6db2` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `130` | **Methods**: `1,061` | **Fields**: `201` | **Strings**: `1,208`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `org.bouncycastle.asn1` | `82` |
| `com.android.certinstaller` | `34` |
| `org.bouncycastle.util` | `7` |
| `org.bouncycastle.util.encoders` | `4` |
| `org.bouncycastle.asn1.x509` | `2` |
| `org.bouncycastle.util.io` | `1` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `5` | **Services**: `0` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `5` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Activities (`5`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.CertInstallerMain` | `true` | `android.intent.category.DEFAULT`, `android.intent.action.VIEW` |
| `.InstallCertAsUser` | `true` | `android.intent.category.DEFAULT` |
| `.CertInstaller` | `false` | — |
| `.WiFiInstaller` | `false` | — |
| `.CredentialsInstallDialog` | `false` | — |

### Custom Permissions Declared

- `com.android.certinstaller.INSTALL_AS_USER`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`1`)

- `res/xml/pick_file_pref.xml` (`276` B)

