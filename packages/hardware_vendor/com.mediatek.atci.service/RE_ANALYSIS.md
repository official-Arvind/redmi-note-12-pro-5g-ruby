# Deep Reverse Engineering Analysis: `com.mediatek.atci.service`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `hardware_vendor` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.mediatek.atci.service` |
| **Label** | `Atci_service` |
| **APK Path** | `/system_ext/priv-app/AtciService/AtciService.apk` |
| **APK Size** | `1.89 MB` (`1,982,246` bytes) |
| **SHA-256** | `c1a646dc897f3993d56332e08f6c7ce657d6633bb1b5e556054000618d1cce93` |
| **Version** | `1.0` (code `1`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `1,681` | **Methods**: `15,068` | **Fields**: `8,561` | **Strings**: `18,435`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `android.support.v4.media` | `670` |
| `android.support.v4.app` | `178` |
| `android.support.v4.view` | `113` |
| `android.support.v4.widget` | `88` |
| `android.support.v4.content` | `56` |
| `android.support.annotation` | `54` |
| `com.mediatek.atci.service` | `47` |
| `android.arch.lifecycle` | `41` |
| `android.support.v4.graphics` | `33` |
| `android.support.v4.provider` | `33` |
| `android.support.v4.util` | `30` |
| `android.support.v4.os` | `26` |
| `android.support.v4.text` | `26` |
| `vendor.mediatek.hardware.atci` | `21` |
| `androidx.versionedparcelable` | `16` |
| `android.support.mediacompat` | `14` |
| `android.support.v13.view` | `14` |
| `android.support.design.widget` | `12` |
| `android.support.asynclayoutinflater` | `11` |
| `android.support.compat` | `11` |
| `android.support.coordinatorlayout` | `11` |
| `android.support.coreui` | `11` |
| `android.support.coreutils` | `11` |
| `android.support.customview` | `11` |
| `android.support.drawerlayout` | `11` |
| `android.support.fragment` | `11` |
| `android.support.loader` | `11` |
| `android.support.slidingpanelayout` | `11` |
| `android.support.swiperefreshlayout` | `11` |
| `android.support.v4` | `11` |
| `android.support.v7.viewpager` | `11` |
| `android.arch.core.internal` | `9` |
| `android.support.v4.print` | `7` |
| `vendor.mediatek.hardware.netdagent` | `7` |
| `android.support.v4.hardware` | `6` |

### AIDL / Binder IPC Stubs

- `android.hidl.base.V1_0.IBase$Stub`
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
- `vendor.mediatek.hardware.atci.IAtcid$Stub`
- `vendor.mediatek.hardware.atci.IAtcid$Stub$Proxy`
- `vendor.mediatek.hardware.atci.IAtcidCommandHandler$Stub`
- `vendor.mediatek.hardware.atci.IAtcidCommandHandler$Stub$Proxy`
- `vendor.mediatek.hardware.atci.IAtcidResponse$Stub`
- `vendor.mediatek.hardware.atci.IAtcidResponse$Stub$Proxy`
- `vendor.mediatek.hardware.atci.V1_0.IAtcid$Stub`
- `vendor.mediatek.hardware.atci.V1_0.IAtcidCommandHandler$Stub`
- `vendor.mediatek.hardware.atci.V1_0.IAtcidResponse$Stub`
- `vendor.mediatek.hardware.netdagent.INetdagents$Stub`
- `vendor.mediatek.hardware.netdagent.INetdagents$Stub$Proxy`
- `vendor.mediatek.hardware.netdagent.V1_0.INetdagent$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `2` | **Receivers**: `1` | **Providers**: `0`
- **Uses Permissions**: `7` | **Custom Permissions**: `2` | **Shared Libraries**: `0`

### Services (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.mediatek.atci.service.AtciService` | `false` | — |
| `com.mediatek.atci.service.AtciImsService` | `false` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.mediatek.atci.service.AtciIntentReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.category.HOME` |

### Custom Permissions Declared

- `com.mediatek.atci.service.PERMISSION.START`
- `com.mediatek.permission.SUPPLEMENTARY_SERVICE_UT_TEST`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.vendor.service.atci.autostart`
- `persist.vendor.service.atci.usermode`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_SUPPLEMENTARY_SERVICE_UT_TEST`
- `android.intent.action.AIRPLANE_MODE`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CALL_PRIVILEGED`
- `android.intent.action.DIAL`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_BUTTON`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SEND`
- `android.intent.action.SEND_MULTIPLE`
- `android.intent.action.VIEW`

