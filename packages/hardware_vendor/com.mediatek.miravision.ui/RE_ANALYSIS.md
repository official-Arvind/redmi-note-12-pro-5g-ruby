# Deep Reverse Engineering Analysis: `com.mediatek.miravision.ui`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `hardware_vendor` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.mediatek.miravision.ui` |
| **Label** | `MiraVision` |
| **APK Path** | `/system_ext/app/MiraVision/MiraVision.apk` |
| **APK Size** | `62.18 MB` (`65,204,438` bytes) |
| **SHA-256** | `60e42c232f0bf4f11f1fe8ec8796bf5f040503329be1de811fcaad80402b3a0c` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `1,661` | **Methods**: `14,293` | **Fields**: `10,093` | **Strings**: `15,282`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `android.support.v4.media` | `670` |
| `android.support.v4.app` | `178` |
| `android.support.v4.view` | `113` |
| `android.support.v4.widget` | `88` |
| `android.support.v4.content` | `56` |
| `android.support.annotation` | `54` |
| `com.mediatek.miravision.ui` | `45` |
| `android.arch.lifecycle` | `41` |
| `android.support.v4.graphics` | `33` |
| `android.support.v4.provider` | `33` |
| `android.support.v4.util` | `30` |
| `android.support.v4.os` | `26` |
| `android.support.v4.text` | `26` |
| `androidx.versionedparcelable` | `16` |
| `android.support.mediacompat` | `15` |
| `android.support.v13.view` | `14` |
| `android.support.asynclayoutinflater` | `12` |
| `android.support.compat` | `12` |
| `android.support.coordinatorlayout` | `12` |
| `android.support.coreui` | `12` |
| `android.support.coreutils` | `12` |
| `android.support.customview` | `12` |
| `android.support.design.widget` | `12` |
| `android.support.drawerlayout` | `12` |
| `android.support.fragment` | `12` |
| `android.support.loader` | `12` |
| `android.support.slidingpanelayout` | `12` |
| `android.support.swiperefreshlayout` | `12` |
| `android.support.v4` | `12` |
| `android.support.v7.viewpager` | `12` |
| `android.arch.core.internal` | `9` |
| `android.support.v4.print` | `7` |
| `android.support.v4.hardware` | `6` |
| `android.arch.core.executor` | `5` |
| `android.support.v4.net` | `5` |

### AIDL / Binder IPC Stubs

- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.media.IMediaController2$Stub`
- `android.support.v4.media.IMediaController2$Stub$Proxy`
- `android.support.v4.media.IMediaSession2$Stub`
- `android.support.v4.media.IMediaSession2$Stub$Proxy`
- `android.support.v4.media.MediaBrowserCompat$ConnectionCallback$StubApi21`
- `android.support.v4.media.MediaBrowserCompat$ItemCallback$StubApi23`
- `android.support.v4.media.MediaBrowserCompat$SubscriptionCallback$StubApi21`
- `android.support.v4.media.MediaBrowserCompat$SubscriptionCallback$StubApi26`
- `android.support.v4.media.session.IMediaControllerCallback$Stub`
- `android.support.v4.media.session.IMediaControllerCallback$Stub$Proxy`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubApi21`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat`
- `android.support.v4.media.session.MediaSessionCompat$Callback$StubApi21`
- `android.support.v4.media.session.MediaSessionCompat$Callback$StubApi23`
- `android.support.v4.media.session.MediaSessionCompat$Callback$StubApi24`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `1` | **Services**: `0` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `2` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Activities (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.mediatek.miravision.ui.MiraVisionActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT` |

### Custom Permissions Declared

- `com.mediatek.permission.MIRA_VISION`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `ro.vendor.mtk_aal_support`
- `ro.vendor.mtk_blulight_def_support`
- `ro.vendor.mtk_chameleon_support`
- `ro.vendor.mtk_pq_color_mode`

### Framework / Broadcast Actions

- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_BUTTON`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SEND`
- `android.intent.action.SEND_MULTIPLE`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`3` total, top 40 shown)

- `assets/dynamic_contrast.mp4` (`18.79 MB`)
- `assets/mdp_color_effect.mp4` (`18.85 MB`)
- `assets/over_drive.mp4` (`11.84 MB`)

### `res/xml/` Configuration Files (`3`)

- `res/xml/aal_settings.xml` (`1408` B)
- `res/xml/mira_vision_features.xml` (`3812` B)
- `res/xml/picture_mode_settings.xml` (`1236` B)

