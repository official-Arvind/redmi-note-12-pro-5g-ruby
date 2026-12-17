# Deep Reverse Engineering Analysis: `com.android.keychain`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.keychain` |
| **Label** | `Key Chain` |
| **APK Path** | `/system/app/KeyChain/KeyChain.apk` |
| **APK Size** | `3.58 MB` (`3,751,704` bytes) |
| **SHA-256** | `0bbd5f77d6a41f93db8f33529cde7b93256bf8dfcc1e5c093aeb77187135d286` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `2,055` | **Methods**: `17,665` | **Fields**: `8,458` | **Strings**: `19,410`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.material` | `389` |
| `androidx.appcompat.widget` | `165` |
| `androidx.fragment.app` | `119` |
| `androidx.recyclerview.widget` | `110` |
| `androidx.core.view` | `89` |
| `org.bouncycastle.asn1` | `85` |
| `androidx.lifecycle` | `78` |
| `androidx.transition` | `75` |
| `androidx.appcompat.app` | `67` |
| `androidx.emoji2.text` | `56` |
| `androidx.appcompat.view.menu` | `44` |
| `androidx.constraintlayout.core.widgets` | `41` |
| `kotlin.collections` | `37` |
| `androidx.activity` | `35` |
| `androidx.core.widget` | `32` |
| `androidx.profileinstaller` | `30` |
| `com.android.keychain` | `30` |
| `androidx.constraintlayout.widget` | `28` |
| `androidx.core.view.accessibility` | `28` |
| `androidx.core.provider` | `23` |
| `kotlin.jvm.functions` | `23` |
| `androidx.core.content.res` | `21` |
| `androidx.core.app` | `19` |
| `androidx.appcompat.view` | `18` |
| `androidx.collection` | `17` |
| `androidx.emoji2.viewsintegration` | `17` |
| `androidx.constraintlayout.core` | `16` |
| `androidx.core.os` | `15` |
| `kotlin` | `15` |
| `kotlin.text` | `15` |
| `androidx.core.graphics` | `14` |
| `androidx.core.text` | `14` |
| `androidx.coordinatorlayout.widget` | `13` |
| `androidx.fragment.app.strictmode` | `13` |
| `androidx.savedstate` | `13` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `1` | **Services**: `1` | **Receivers**: `1` | **Providers**: `1`
- **Uses Permissions**: `3` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Activities (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.keychain.KeyChainActivity` | `true` | `android.intent.category.DEFAULT` |

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.keychain.KeyChainService` | `true` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.keychain.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`

