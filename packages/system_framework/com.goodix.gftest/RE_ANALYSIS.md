# Deep Reverse Engineering Analysis: `com.goodix.gftest`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.goodix.gftest` |
| **Label** | `Fingerpirnt test` |
| **APK Path** | `/product/app/GFTest_ruby/GFTest_ruby.apk` |
| **APK Size** | `2.74 MB` (`2,875,141` bytes) |
| **SHA-256** | `61c7a10a518b8b5e75e25df8182f39761835563b93c6325d05d3685202e42ec1` |
| **Version** | `1.1.01` (code `11`) |
| **SDK** | min `N/A` / target `30` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `2,039` | **Methods**: `17,060` | **Fields**: `27,019` | **Strings**: `22,500`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `android.support.v4.media` | `670` |
| `android.support.v4.app` | `178` |
| `com.goodix.gftest` | `172` |
| `android.support.v4.view` | `113` |
| `android.support.v4.widget` | `88` |
| `com.goodix.fingerprint` | `58` |
| `android.support.v4.content` | `56` |
| `android.support.annotation` | `54` |
| `android.arch.lifecycle` | `41` |
| `com.goodix.fingerprint.service` | `40` |
| `android.support.v4.graphics` | `33` |
| `android.support.v4.provider` | `33` |
| `android.support.v4.util` | `30` |
| `android.support.v4.os` | `26` |
| `android.support.v4.text` | `26` |
| `com.goodix.gftest.memmanager` | `22` |
| `com.goodix.gftest.utils` | `22` |
| `android.support.mediacompat` | `20` |
| `android.support.asynclayoutinflater` | `17` |
| `android.support.compat` | `17` |
| `android.support.coordinatorlayout` | `17` |
| `android.support.coreui` | `17` |
| `android.support.coreutils` | `17` |
| `android.support.customview` | `17` |
| `android.support.drawerlayout` | `17` |
| `android.support.fragment` | `17` |
| `android.support.loader` | `17` |
| `android.support.slidingpanelayout` | `17` |
| `android.support.swiperefreshlayout` | `17` |
| `android.support.v4` | `17` |
| `android.support.v7.viewpager` | `17` |
| `androidx.versionedparcelable` | `16` |
| `android.support.v13.view` | `14` |
| `com.goodix.fingerprint.proxy` | `13` |
| `android.support.design.widget` | `12` |

### AIDL / Binder IPC Stubs

- `android.hardware.fingerprint.IMiFxTunnel$Stub`
- `android.hardware.fingerprint.IMiFxTunnel$Stub$Proxy`
- `android.hardware.fingerprint.IMiFxTunnelCallback$Stub`
- `android.hardware.fingerprint.IMiFxTunnelCallback$Stub$Proxy`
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
- `com.goodix.fingerprint.service.IGoodixFingerprintCallback$Stub`
- `com.goodix.fingerprint.service.IGoodixFingerprintCallback$Stub$Proxy`
- `com.goodix.fingerprint.service.IGoodixFingerprintDumpCallback$Stub`
- `com.goodix.fingerprint.service.IGoodixFingerprintDumpCallback$Stub$Proxy`
- `com.goodix.fingerprint.service.IGoodixFingerprintInterface$Stub`
- `com.goodix.fingerprint.service.IGoodixFingerprintInterface$Stub$Proxy`
- `vendor.xiaomi.hardware.fx.tunnel.V1_0.IMiFxTunnel$Stub`
- `vendor.xiaomi.hardware.fx.tunnel.V1_0.IMiFxTunnel$Stub$1`
- `vendor.xiaomi.hardware.fx.tunnel.V1_0.IMiFxTunnelCallback$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `30` | **Services**: `2` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `3` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Activities (`30`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.goodix.gftest.MainActivity` | `implicit` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT` |
| `com.goodix.gftest.HomeActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT` |
| `com.goodix.gftest.DetailActivity` | `implicit` | — |
| `com.goodix.gftest.PerformanceTestActivity` | `implicit` | — |
| `com.goodix.gftest.SpiPerformanceTestActivity` | `implicit` | — |
| `com.goodix.gftest.SpiTestActivity` | `implicit` | — |
| `com.goodix.gftest.ResetPinTestActivity` | `implicit` | — |
| `com.goodix.gftest.InterruptPinTestActivity` | `implicit` | — |
| `com.goodix.gftest.PixelTestActivity` | `implicit` | — |
| `com.goodix.gftest.BadPointTestActivity` | `implicit` | — |
| `com.goodix.gftest.LockoutActivity` | `implicit` | — |
| `com.goodix.gftest.AboutActivity` | `implicit` | — |
| `com.goodix.gftest.DownloadFwCfgTestActivity` | `implicit` | — |
| `com.goodix.gftest.InternalTestActivity` | `implicit` | — |
| `com.goodix.gftest.DumpActivity` | `implicit` | — |
| `com.goodix.gftest.DumpFunctionalTestActivity` | `implicit` | — |
| `com.goodix.gftest.MemoryActivity` | `implicit` | — |
| `com.goodix.gftest.MemoryNodesActivity` | `implicit` | — |
| `com.goodix.gftest.NodesDetailActivity` | `implicit` | — |
| `com.goodix.gftest.MemorySettingActivity` | `implicit` | — |
| `com.goodix.gftest.MemoryFragmentActivity` | `implicit` | — |
| `com.goodix.gftest.MemoryNodeDistributionActivity` | `implicit` | — |
| `com.goodix.gftest.FRRDatabaseActivity` | `implicit` | — |
| `com.goodix.gftest.FRRDatabaseDetailActivity` | `implicit` | — |
| `com.goodix.gftest.UntrustedFingerprintActivity` | `implicit` | — |
| `com.goodix.gftest.PauseAndResumeEnrollActivity` | `implicit` | — |
| `com.goodix.gftest.SensorFineTestActivity` | `implicit` | — |
| `com.goodix.gftest.CalibrationParaRetestActivity` | `implicit` | — |
| `com.goodix.gftest.SNRTestActivity` | `implicit` | — |
| `com.goodix.gftest.AuthRatioActivity` | `implicit` | — |

### Services (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.goodix.fingerprint.service.GoodixFingerprintLocalService` | `implicit` | — |
| `com.goodix.gftest.service.DumpService` | `implicit` | — |

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_BUTTON`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SEND`
- `android.intent.action.SEND_MULTIPLE`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`1` total, top 40 shown)

- `assets/GF5236_FpcEn.cfg` (`0.4 KB`)

### `res/xml/` Configuration Files (`2`)

- `res/xml/internal_test.xml` (`10476` B)
- `res/xml/memory_setting.xml` (`1568` B)

