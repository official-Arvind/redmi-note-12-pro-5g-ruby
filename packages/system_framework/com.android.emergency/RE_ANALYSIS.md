# Deep Reverse Engineering Analysis: `com.android.emergency`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.emergency` |
| **APK Path** | `/system_ext/priv-app/EmergencyInfoGms/EmergencyInfoGms.apk` |
| **APK Size** | `3.62 MB` (`3,799,796` bytes) |
| **SHA-256** | `61e9a2603a07c727c7ccc16cd97a7018b400f5fcc00bf77105b247debea4502c` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `com.android.emergency.uid` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `2,002` | **Methods**: `16,665` | **Fields**: `8,191` | **Strings**: `18,028`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.material` | `378` |
| `androidx.appcompat.widget` | `132` |
| `androidx.fragment.app` | `119` |
| `androidx.recyclerview.widget` | `110` |
| `androidx.core.view` | `82` |
| `androidx.lifecycle` | `78` |
| `androidx.transition` | `75` |
| `android.support.v4.app` | `70` |
| `android.support.v4.media` | `64` |
| `androidx.emoji2.text` | `56` |
| `androidx.appcompat.view.menu` | `41` |
| `androidx.constraintlayout.core.widgets` | `41` |
| `kotlin.collections` | `37` |
| `androidx.activity` | `35` |
| `android.arch.lifecycle` | `33` |
| `androidx.profileinstaller` | `30` |
| `androidx.constraintlayout.widget` | `28` |
| `androidx.core.view.accessibility` | `28` |
| `androidx.core.widget` | `28` |
| `androidx.core.provider` | `23` |
| `kotlin.jvm.functions` | `23` |
| `androidx.core.content.res` | `19` |
| `androidx.collection` | `17` |
| `androidx.emoji2.viewsintegration` | `17` |
| `android.support.v4.util` | `16` |
| `androidx.constraintlayout.core` | `16` |
| `kotlin` | `15` |
| `kotlin.text` | `15` |
| `androidx.core.graphics` | `14` |
| `androidx.core.text` | `14` |
| `androidx.coordinatorlayout.widget` | `13` |
| `androidx.fragment.app.strictmode` | `13` |
| `androidx.savedstate` | `13` |
| `com.android.emergency` | `13` |
| `androidx.concurrent.futures` | `12` |

### AIDL / Binder IPC Stubs

- `android.support.v4.media.IMediaSession2$Stub`
- `android.support.v4.media.IMediaSession2$Stub$Proxy`
- `android.support.v4.media.session.IMediaControllerCallback$Stub`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubApi21`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `2` | **Services**: `1` | **Receivers**: `2` | **Providers**: `3`
- **Uses Permissions**: `11` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Activities (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.emergency.action.EmergencyActionActivity` | `false` | — |
| `com.android.emergency.action.EmergencyAction` | `true` | `com.android.systemui.action.LAUNCH_EMERGENCY`, `android.intent.category.DEFAULT` |

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.emergency.action.service.EmergencyActionForegroundService` | `false` | — |

### Broadcast Receivers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.emergency.action.broadcast.EmergencyActionBroadcastReceiver` | `false` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.emergency.RestoreProvider` | `true` | — |
| `com.android.emergency.EmergencyGestureContentProvider` | `true` | — |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.emergency.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.PROCESS_TEXT`

