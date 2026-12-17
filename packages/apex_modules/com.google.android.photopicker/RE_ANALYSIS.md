# Deep Reverse Engineering Analysis: `com.google.android.photopicker`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `apex_modules` | **Partition**: `apex`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.photopicker` |
| **Label** | `Photos & videos` |
| **APK Path** | `/apex/com.android.mediaprovider/priv-app/PhotopickerGoogle@351512220/PhotopickerGoogle.apk` |
| **APK Size** | `5.85 MB` (`6,137,777` bytes) |
| **SHA-256** | `787d1329a172ec792afb588bb9e54739708a7024c0a53bb1d65bf271059ad382` |
| **Version** | `15` (code `35`) |
| **SDK** | min `N/A` / target `35` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `7,673` | **Methods**: `28,340` | **Fields**: `21,283` | **Strings**: `31,882`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.photopicker.features` | `621` |
| `com.android.photopicker.core` | `382` |
| `androidx.compose.foundation.text` | `346` |
| `androidx.compose.material3` | `304` |
| `androidx.compose.ui.text` | `303` |
| `com.bumptech.glide.load` | `282` |
| `androidx.compose.ui.platform` | `259` |
| `androidx.compose.foundation.lazy` | `230` |
| `androidx.compose.foundation.gestures` | `209` |
| `androidx.paging` | `184` |
| `androidx.compose.runtime` | `177` |
| `androidx.compose.animation.core` | `162` |
| `androidx.compose.ui.graphics` | `161` |
| `androidx.compose.ui.node` | `148` |
| `androidx.compose.foundation` | `135` |
| `androidx.compose.material3.internal` | `132` |
| `androidx.compose.foundation.layout` | `131` |
| `androidx.compose.animation` | `113` |
| `kotlinx.coroutines` | `109` |
| `androidx.compose.ui.layout` | `101` |
| `androidx.compose.ui.input` | `97` |
| `kotlinx.coroutines.flow` | `95` |
| `com.android.photopicker.data` | `91` |
| `androidx.appcompat.widget` | `87` |
| `androidx.navigation` | `79` |
| `androidx.lifecycle` | `73` |
| `androidx.compose.foundation.pager` | `73` |
| `androidx.collection` | `65` |
| `androidx.room` | `63` |
| `androidx.navigation.compose` | `61` |
| `com.bumptech.glide.integration` | `59` |
| `androidx.core.view` | `56` |
| `androidx.compose.ui.window` | `56` |
| `androidx.media3.extractor` | `56` |
| `androidx.compose.ui.focus` | `55` |

### AIDL / Binder IPC Stubs

- `androidx.room.IMultiInstanceInvalidationCallback$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `3` | **Services**: `2` | **Receivers**: `2` | **Providers**: `1`
- **Uses Permissions**: `7` | **Custom Permissions**: `1` | **Shared Libraries**: `2`

### Activities (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.photopicker.MainActivity` | `true` | `android.provider.action.PICK_IMAGES`, `android.intent.category.DEFAULT` |
| `com.android.photopicker.PhotopickerUserSelectActivity` | `true` | `android.provider.action.USER_SELECT_IMAGES_FOR_APP`, `android.intent.category.DEFAULT` |
| `com.android.photopicker.PhotopickerGetContentActivity` | `true` | `android.intent.action.GET_CONTENT`, `android.intent.category.OPENABLE`, `android.intent.category.DEFAULT` |

### Services (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.photopicker.core.embedded.EmbeddedService` | `true` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |

### Broadcast Receivers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.photopicker.PhotopickerDeviceConfigReceiver` | `true` | `android.intent.action.MAIN` |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.photopicker.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.GET_CONTENT`
- `android.intent.action.MANAGED_PROFILE_AVAILABLE`
- `android.intent.action.MANAGED_PROFILE_UNAVAILABLE`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.PROFILE_ACCESSIBLE`
- `android.intent.action.PROFILE_INACCESSIBLE`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`1` total, top 40 shown)

- `assets/NOTICE.html.gz` (`79.6 KB`)

