# Deep Reverse Engineering Analysis: `com.mediatek.smartratswitch.service`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `hardware_vendor` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.mediatek.smartratswitch.service` |
| **Label** | `SmartRatSwitch` |
| **APK Path** | `/system_ext/priv-app/SmartRatSwitch/SmartRatSwitch.apk` |
| **APK Size** | `395.2 KB` (`404,666` bytes) |
| **SHA-256** | `138594607de02c1eb3adc7c8f849b7d5db4c78efd2bbf5624be5bd4277d009ec` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `33` |
| **Shared User ID** | `android.uid.phone` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `224` | **Methods**: `1,721` | **Fields**: `549` | **Strings**: `2,861`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `android.support.v4.media` | `47` |
| `androidx.profileinstaller` | `30` |
| `com.mediatek.smartratswitch.SmartRAT` | `27` |
| `com.mediatek.smartratswitch.common` | `15` |
| `androidx.concurrent.futures` | `12` |
| `androidx.lifecycle` | `10` |
| `androidx.collection` | `9` |
| `androidx.media` | `9` |
| `android.support.v4.os` | `8` |
| `androidx.versionedparcelable` | `7` |
| `androidx.activity` | `5` |
| `androidx.core.app` | `5` |
| `androidx.startup` | `5` |
| `com.mediatek.smartratswitch.service` | `5` |
| `kotlin.collections` | `5` |
| `androidx.core.graphics.drawable` | `4` |
| `androidx.localbroadcastmanager.content` | `4` |
| `androidx.tracing` | `3` |
| `androidx.core.os` | `2` |
| `androidx.fragment.app` | `2` |
| `androidx.savedstate` | `2` |
| `kotlin.jvm.internal` | `2` |
| `androidx.activity.result` | `1` |
| `androidx.annotation` | `1` |
| `androidx.collection.internal` | `1` |
| `com.google.common.util` | `1` |
| `android.support.v4.app` | `1` |
| `android.support.v4.graphics` | `1` |

### AIDL / Binder IPC Stubs

- `android.support.v4.media.session.IMediaControllerCallback$Stub`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `1` | **Receivers**: `2` | **Providers**: `1`
- **Uses Permissions**: `4` | **Custom Permissions**: `1` | **Shared Libraries**: `1`

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.mediatek.smartratswitch.service.SmartRatSwitchService` | `false` | — |

### Broadcast Receivers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.mediatek.smartratswitch.SmartRAT.SmartRatSwitchReceiver` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.mediatek.smartratswitch.service.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

### Shared & Native Library Dependencies

- `org.apache.http.legacy`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.vendor.acf.mode`
- `persist.vendor.sss.ThrottlingTimer`
- `persist.vendor.sss.app_category_debug`
- `persist.vendor.sss.idleThreshold`
- `persist.vendor.sss.keepRat`
- `persist.vendor.sss.run`
- `persist.vendor.sss.switch.mode`
- `persist.vendor.sss.valuableTime`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_ADB_SMART_RAT_SWITCH`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CHINAMOBILE_OMS_GAME`
- `android.intent.action.DOWNLOAD_COMPLETE`
- `android.intent.action.DOWNLOAD_COMPLETED`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`

