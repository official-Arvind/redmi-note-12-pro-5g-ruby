# Deep Reverse Engineering Analysis: `com.android.soundpicker`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.soundpicker` |
| **Label** | `Sounds` |
| **APK Path** | `/system/priv-app/SoundPicker/SoundPicker.apk` |
| **APK Size** | `1.17 MB` (`1,225,045` bytes) |
| **SHA-256** | `0655222378646063b951f600594bfe4d964a9cae1dfb9c332e3673102d635c3e` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.media` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `616` | **Methods**: `5,698` | **Fields**: `1,972` | **Strings**: `6,197`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `androidx.appcompat.widget` | `126` |
| `androidx.emoji2.text` | `56` |
| `androidx.core.view` | `55` |
| `androidx.lifecycle` | `43` |
| `androidx.appcompat.view.menu` | `41` |
| `androidx.profileinstaller` | `30` |
| `androidx.core.provider` | `23` |
| `androidx.core.widget` | `23` |
| `androidx.core.content.res` | `19` |
| `androidx.emoji2.viewsintegration` | `17` |
| `androidx.core.view.accessibility` | `16` |
| `kotlin.collections` | `16` |
| `androidx.concurrent.futures` | `12` |
| `androidx.core.graphics` | `11` |
| `androidx.collection` | `10` |
| `com.android.soundpicker` | `9` |
| `androidx.appcompat` | `8` |
| `androidx.arch.core.internal` | `8` |
| `androidx.arch.core.executor` | `7` |
| `androidx.core.graphics.drawable` | `7` |
| `androidx.activity` | `6` |
| `androidx.versionedparcelable` | `6` |
| `androidx.appcompat.view` | `5` |
| `androidx.emoji2.text.flatbuffer` | `5` |
| `androidx.startup` | `5` |
| `androidx.core.app` | `4` |
| `androidx.core.os` | `4` |
| `androidx.core.util` | `4` |
| `androidx.collection.internal` | `3` |
| `androidx.core` | `3` |
| `androidx.core.internal.view` | `3` |
| `androidx.customview.view` | `3` |
| `androidx.fragment.app` | `3` |
| `androidx.tracing` | `3` |
| `androidx.appcompat.app` | `2` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `1` | **Services**: `1` | **Receivers**: `2` | **Providers**: `1`
- **Uses Permissions**: `6` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Activities (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.soundpicker.RingtonePickerActivity` | `true` | `android.intent.action.RINGTONE_PICKER`, `android.intent.category.DEFAULT` |

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.soundpicker.RingtoneOverlayService` | `implicit` | — |

### Broadcast Receivers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.soundpicker.RingtoneReceiver` | `true` | `android.intent.action.DEVICE_CUSTOMIZATION_READY` |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.soundpicker.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.DEVICE_CUSTOMIZATION_READY`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.PROCESS_TEXT`

