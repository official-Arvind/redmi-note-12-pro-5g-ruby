# Deep Reverse Engineering Analysis: `com.android.settings.intelligence`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.settings.intelligence` |
| **Label** | `Settings Suggestions` |
| **APK Path** | `/product/priv-app/SettingsIntelligence/SettingsIntelligence.apk` |
| **APK Size** | `2.43 MB` (`2,545,299` bytes) |
| **SHA-256** | `6d705e09853cea1389d726138bcfcc393af3b3209ede8c7fd120dd29d891dca7` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `31` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `1,676` | **Methods**: `14,497` | **Fields**: `5,784` | **Strings**: `15,810`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `androidx.appcompat.widget` | `207` |
| `androidx.fragment.app` | `116` |
| `androidx.recyclerview.widget` | `116` |
| `com.android.settings.intelligence` | `96` |
| `androidx.core.view` | `82` |
| `androidx.lifecycle` | `77` |
| `androidx.appcompat.app` | `68` |
| `androidx.emoji2.text` | `56` |
| `android.support.v4.media` | `47` |
| `androidx.appcompat.view.menu` | `44` |
| `androidx.activity` | `37` |
| `kotlin.collections` | `37` |
| `androidx.core.widget` | `35` |
| `androidx.preference` | `33` |
| `androidx.profileinstaller` | `30` |
| `androidx.core.app` | `23` |
| `androidx.core.provider` | `23` |
| `kotlin.jvm.functions` | `23` |
| `androidx.core.content.res` | `22` |
| `androidx.viewpager.widget` | `22` |
| `androidx.core.view.accessibility` | `20` |
| `androidx.swiperefreshlayout.widget` | `20` |
| `androidx.appcompat.view` | `18` |
| `androidx.core.os` | `18` |
| `androidx.collection` | `17` |
| `androidx.emoji2.viewsintegration` | `17` |
| `kotlin` | `15` |
| `kotlin.text` | `15` |
| `androidx.activity.result` | `14` |
| `androidx.coordinatorlayout.widget` | `13` |
| `androidx.drawerlayout.widget` | `13` |
| `androidx.fragment.app.strictmode` | `13` |
| `androidx.savedstate` | `13` |
| `androidx.concurrent.futures` | `12` |
| `androidx.core.graphics` | `11` |

### AIDL / Binder IPC Stubs

- `android.support.v4.media.session.IMediaControllerCallback$Stub`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `1` | **Services**: `1` | **Receivers**: `1` | **Providers**: `1`
- **Uses Permissions**: `10` | **Custom Permissions**: `1` | **Shared Libraries**: `3`

### Activities (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.settings.intelligence.search.SearchActivity` | `true` | `com.android.settings.action.SETTINGS_SEARCH`, `android.intent.category.DEFAULT` |

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.settings.intelligence.suggestions.SuggestionService` | `true` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.settings.intelligence.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `org.apache.http.legacy`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.MAIN`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SEARCH`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`

