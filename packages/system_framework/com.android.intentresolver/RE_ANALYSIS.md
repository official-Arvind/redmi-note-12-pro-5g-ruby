# Deep Reverse Engineering Analysis: `com.android.intentresolver`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.intentresolver` |
| **Label** | `IntentResolver` |
| **APK Path** | `/system/priv-app/IntentResolver/IntentResolver.apk` |
| **APK Size** | `3.22 MB` (`3,373,593` bytes) |
| **SHA-256** | `698c0a5d2305620f6e65a3f43bb1dfc9a3752cfb3dfc50af015d6936e83932b3` |
| **Version** | `2021-11` (code `0`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `2,141` | **Methods**: `15,985` | **Fields**: `6,865` | **Strings**: `18,223`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.intentresolver` | `211` |
| `kotlinx.coroutines` | `127` |
| `androidx.appcompat.widget` | `126` |
| `androidx.fragment.app` | `119` |
| `androidx.recyclerview.widget` | `105` |
| `androidx.lifecycle` | `93` |
| `androidx.core.view` | `73` |
| `com.android.intentresolver.contentpreview` | `59` |
| `androidx.emoji2.text` | `56` |
| `com.android.intentresolver.widget` | `49` |
| `kotlinx.coroutines.internal` | `47` |
| `kotlin.collections` | `43` |
| `androidx.appcompat.view.menu` | `41` |
| `androidx.constraintlayout.core.widgets` | `41` |
| `kotlinx.coroutines.channels` | `40` |
| `androidx.activity` | `35` |
| `kotlinx.coroutines.flow.internal` | `34` |
| `kotlinx.coroutines.flow` | `33` |
| `androidx.profileinstaller` | `30` |
| `androidx.constraintlayout.widget` | `28` |
| `kotlin.jvm.internal` | `26` |
| `com.android.intentresolver.chooser` | `25` |
| `androidx.core.provider` | `23` |
| `androidx.core.widget` | `23` |
| `com.android.systemui.flags` | `23` |
| `kotlin.jvm.functions` | `23` |
| `kotlin.text` | `21` |
| `androidx.core.view.accessibility` | `20` |
| `kotlin` | `20` |
| `androidx.core.content.res` | `19` |
| `com.android.intentresolver.shortcuts` | `19` |
| `kotlin.collections.builders` | `19` |
| `kotlin.coroutines` | `19` |
| `kotlin.sequences` | `18` |
| `kotlinx.coroutines.scheduling` | `18` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `1` | **Services**: `0` | **Receivers**: `2` | **Providers**: `1`
- **Uses Permissions**: `15` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Activities (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.intentresolver.ChooserActivity` | `true` | `android.intent.action.CHOOSER`, `android.intent.category.DEFAULT`, `android.intent.category.VOICE` |

### Broadcast Receivers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.intentresolver.ChooserActivityReEnabler` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.intentresolver.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CALL`
- `android.intent.action.CALL_EMERGENCY`
- `android.intent.action.CALL_PRIVILEGED`
- `android.intent.action.CHOOSER`
- `android.intent.action.DIAL`
- `android.intent.action.EDIT`
- `android.intent.action.MAIN`
- `android.intent.action.MANAGED_PROFILE_AVAILABLE`
- `android.intent.action.MANAGED_PROFILE_UNAVAILABLE`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SEND`
- `android.intent.action.SENDTO`
- `android.intent.action.SEND_MULTIPLE`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`

