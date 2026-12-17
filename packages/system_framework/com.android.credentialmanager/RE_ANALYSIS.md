# Deep Reverse Engineering Analysis: `com.android.credentialmanager`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.credentialmanager` |
| **Label** | `Credential Manager` |
| **APK Path** | `/system/priv-app/CredentialManager/CredentialManager.apk` |
| **APK Size** | `4.80 MB` (`5,037,228` bytes) |
| **SHA-256** | `3e3e86b308b6e056239491dccedce86b95e0944c337946abd167a697f09924d0` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `4,764` | **Methods**: `28,274` | **Fields**: `12,239` | **Strings**: `27,028`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `androidx.compose.ui.text` | `342` |
| `androidx.compose.ui.graphics` | `260` |
| `androidx.compose.ui.platform` | `205` |
| `androidx.compose.material` | `185` |
| `androidx.compose.runtime` | `174` |
| `androidx.compose.ui.node` | `153` |
| `androidx.compose.foundation.lazy` | `147` |
| `androidx.compose.foundation.gestures` | `142` |
| `com.android.credentialmanager.common` | `136` |
| `androidx.compose.foundation.layout` | `133` |
| `kotlinx.coroutines` | `126` |
| `androidx.appcompat.widget` | `125` |
| `androidx.compose.foundation` | `122` |
| `androidx.compose.material3` | `122` |
| `com.android.credentialmanager.createflow` | `116` |
| `androidx.compose.ui.input` | `105` |
| `androidx.compose.ui.layout` | `100` |
| `androidx.compose.animation.core` | `99` |
| `com.android.credentialmanager.getflow` | `86` |
| `androidx.lifecycle` | `83` |
| `androidx.core.view` | `70` |
| `kotlinx.coroutines.flow` | `66` |
| `androidx.compose.runtime.external` | `63` |
| `androidx.compose.runtime.snapshots` | `62` |
| `androidx.compose.ui.focus` | `61` |
| `androidx.compose.foundation.text` | `56` |
| `androidx.emoji2.text` | `56` |
| `kotlin.collections` | `50` |
| `androidx.compose.ui.semantics` | `49` |
| `kotlinx.coroutines.internal` | `44` |
| `kotlinx.coroutines.channels` | `43` |
| `androidx.compose.material.ripple` | `36` |
| `kotlin.jvm.internal` | `35` |
| `kotlinx.coroutines.flow.internal` | `35` |
| `androidx.activity` | `34` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `2` | **Services**: `0` | **Receivers**: `1` | **Providers**: `1`
- **Uses Permissions**: `4` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Activities (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.credentialmanager.CredentialSelectorActivity` | `true` | — |
| `androidx.compose.ui.tooling.PreviewActivity` | `true` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.credentialmanager.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`2`)

- `res/xml/backup_rules.xml` (`132` B)
- `res/xml/data_extraction_rules.xml` (`212` B)

