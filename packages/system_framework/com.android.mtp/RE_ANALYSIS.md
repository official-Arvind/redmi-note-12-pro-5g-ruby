# Deep Reverse Engineering Analysis: `com.android.mtp`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.mtp` |
| **Label** | `MTP Host` |
| **APK Path** | `/system/priv-app/MtpService/MtpService.apk` |
| **APK Size** | `1.24 MB` (`1,303,140` bytes) |
| **SHA-256** | `216297ae227bdea671d27faa4f212fc7f5c5fbaa3b4b2830742070b74a9f3123` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.media` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `646` | **Methods**: `5,999` | **Fields**: `2,028` | **Strings**: `6,660`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `androidx.appcompat.widget` | `126` |
| `androidx.emoji2.text` | `56` |
| `androidx.core.view` | `55` |
| `androidx.lifecycle` | `43` |
| `androidx.appcompat.view.menu` | `41` |
| `com.android.mtp` | `39` |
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

- **Activities**: `1` | **Services**: `2` | **Receivers**: `3` | **Providers**: `2`
- **Uses Permissions**: `11` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Activities (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.mtp.ReceiverActivity` | `true` | `android.hardware.usb.action.USB_DEVICE_ATTACHED` |

### Services (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.mtp.MtpDocumentsService` | `implicit` | — |
| `com.android.mtp.MtpService` | `false` | — |

### Broadcast Receivers (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.mtp.UsbIntentReceiver` | `true` | `android.hardware.usb.action.USB_DEVICE_ATTACHED`, `android.hardware.usb.action.USB_DEVICE_DETACHED` |
| `com.android.mtp.MtpReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.hardware.usb.action.USB_STATE` |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.mtp.MtpDocumentsProvider` | `true` | `android.content.action.DOCUMENTS_PROVIDER` |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.mtp.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `ro.product.marketname`

### Framework / Broadcast Actions

- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`1`)

- `res/xml/device_filter.xml` (`420` B)

