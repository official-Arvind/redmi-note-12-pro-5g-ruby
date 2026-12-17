# Deep Reverse Engineering Analysis: `com.android.companiondevicemanager`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.companiondevicemanager` |
| **Label** | `Companion Device Manager` |
| **APK Path** | `/system/app/CompanionDeviceManager/CompanionDeviceManager.apk` |
| **APK Size** | `2.35 MB` (`2,466,136` bytes) |
| **SHA-256** | `91018a5f87b09b36f099207ea8eda27641e09a38d398fb11aa6bb9421b6c540c` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `1,246` | **Methods**: `10,322` | **Fields**: `4,713` | **Strings**: `12,294`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `androidx.appcompat.widget` | `126` |
| `androidx.fragment.app` | `119` |
| `androidx.recyclerview.widget` | `101` |
| `androidx.lifecycle` | `78` |
| `androidx.core.view` | `71` |
| `androidx.emoji2.text` | `56` |
| `androidx.appcompat.view.menu` | `41` |
| `androidx.constraintlayout.core.widgets` | `41` |
| `com.android.companiondevicemanager` | `40` |
| `kotlin.collections` | `37` |
| `androidx.activity` | `35` |
| `androidx.profileinstaller` | `30` |
| `androidx.constraintlayout.widget` | `28` |
| `androidx.core.provider` | `23` |
| `androidx.core.widget` | `23` |
| `kotlin.jvm.functions` | `23` |
| `androidx.core.view.accessibility` | `20` |
| `androidx.core.content.res` | `19` |
| `androidx.collection` | `17` |
| `androidx.emoji2.viewsintegration` | `17` |
| `androidx.constraintlayout.core` | `16` |
| `kotlin` | `15` |
| `kotlin.text` | `15` |
| `androidx.fragment.app.strictmode` | `13` |
| `androidx.savedstate` | `13` |
| `androidx.concurrent.futures` | `12` |
| `androidx.core.graphics` | `11` |
| `kotlin.jvm.internal` | `11` |
| `androidx.activity.result` | `10` |
| `androidx.core.app` | `10` |
| `androidx.core.os` | `10` |
| `kotlin.coroutines.jvm.internal` | `10` |
| `kotlin.sequences` | `10` |
| `androidx.appcompat` | `8` |
| `androidx.arch.core.internal` | `8` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `2` | **Services**: `1` | **Receivers**: `1` | **Providers**: `1`
- **Uses Permissions**: `14` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Activities (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.companiondevicemanager.CompanionDeviceActivity` | `true` | — |
| `com.android.companiondevicemanager.CompanionDeviceDataTransferActivity` | `true` | — |

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.companiondevicemanager.CompanionDeviceDiscoveryService` | `false` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.companiondevicemanager.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.PROCESS_TEXT`

