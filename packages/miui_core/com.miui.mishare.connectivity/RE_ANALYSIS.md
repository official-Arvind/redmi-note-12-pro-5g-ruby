# Deep Reverse Engineering Analysis: `com.miui.mishare.connectivity`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.mishare.connectivity` |
| **Label** | `Xiaomi Share` |
| **APK Path** | `/product/priv-app/MIShareGlobal/MIShareGlobal.apk` |
| **APK Size** | `12.99 MB` (`13,619,243` bytes) |
| **SHA-256** | `a90d9c3d4e4e54237257f2238d99dce067d158dcac64749e52edacd97f1864c1` |
| **Version** | `3.3.2.global` (code `30302`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `2`
- **Total Classes**: `9,596` | **Methods**: `85,073` | **Fields**: `36,602` | **Strings**: `56,064`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `io.netty.handler.codec` | `594` |
| `org.apache.commons.compress` | `560` |
| `com.xiaomi.continuity.netbus` | `347` |
| `com.google.protobuf` | `265` |
| `io.netty.handler.ssl` | `260` |
| `io.netty.util.internal` | `209` |
| `androidx.appcompat.widget` | `208` |
| `com.miui.mishare.connectivity` | `195` |
| `io.netty.channel` | `182` |
| `com.google.gson.internal` | `138` |
| `androidx.recyclerview.widget` | `133` |
| `androidx.core.view` | `130` |
| `io.netty.buffer` | `123` |
| `androidx.fragment.app` | `120` |
| `com.xiaomi.mi_connect_service.proto` | `111` |
| `okhttp3` | `105` |
| `com.miui.mishare` | `102` |
| `io.netty.util` | `100` |
| `io.netty.util.collection` | `95` |
| `com.xiaomi.idm.service` | `93` |
| `e4` | `93` |
| `androidx.lifecycle` | `90` |
| `miuix.appcompat.internal.app` | `89` |
| `io.netty.util.concurrent` | `86` |
| `androidx.preference` | `85` |
| `retrofit2` | `84` |
| `m0` | `76` |
| `androidx.appcompat.app` | `73` |
| `miuix.appcompat.app` | `73` |
| `com.miui.mishare.view` | `71` |
| `com.xiaomi.idm.api` | `69` |
| `com.milink.api.v1` | `67` |
| `com.xiaomi.continuity.channel` | `67` |
| `okio` | `64` |
| `com.xiaomi.continuity.networking` | `58` |

### AIDL / Binder IPC Stubs

- `com.android.bluetooth.ble.app.IMiuiNearbyApiService$Stub`
- `com.android.bluetooth.ble.app.IMiuiNearbyApiService$Stub$Proxy`
- `com.android.bluetooth.ble.app.IMiuiNearbyScanCallback$Stub`
- `com.android.bluetooth.ble.app.IMiuiNearbyScanCallback$Stub$Proxy`
- `com.milink.api.v1.aidl.IMcs$Stub`
- `com.milink.api.v1.aidl.IMcs$Stub$Proxy`
- `com.milink.api.v1.aidl.IMcsDataSource$Stub`
- `com.milink.api.v1.aidl.IMcsDataSource$Stub$Proxy`
- `com.milink.api.v1.aidl.IMcsDelegate$Stub`
- `com.milink.api.v1.aidl.IMcsDelegate$Stub$Proxy`
- `com.milink.api.v1.aidl.IMcsDeviceListener$Stub`
- `com.milink.api.v1.aidl.IMcsDeviceListener$Stub$Proxy`
- `com.milink.api.v1.aidl.IMcsMiracastConnectCallback$Stub`
- `com.milink.api.v1.aidl.IMcsMiracastConnectCallback$Stub$Proxy`
- `com.milink.api.v1.aidl.IMcsOpenMiracastListener$Stub`
- `com.milink.api.v1.aidl.IMcsOpenMiracastListener$Stub$Proxy`
- `com.milink.api.v1.aidl.IMcsScanListCallback$Stub`
- `com.milink.api.v1.aidl.IMcsScanListCallback$Stub$Proxy`
- `com.milink.sdk.cast.IMiLinkCastCallback$Stub`
- `com.milink.sdk.cast.IMiLinkCastCallback$Stub$Proxy`
- `com.milink.sdk.cast.IMiLinkDeviceListener$Stub`
- `com.milink.sdk.cast.IMiLinkDeviceListener$Stub$Proxy`
- `com.milink.sdk.cast.IMiLinkMediaCallback$Stub`
- `com.milink.sdk.cast.IMiLinkMediaCallback$Stub$Proxy`
- `com.milink.sdk.cast.IMiLinkPhotoSource$Stub`
- `com.milink.sdk.cast.IMiLinkPhotoSource$Stub$Proxy`
- `com.milink.sdk.cast.v2.IMiLinkCastServiceV2$Stub`
- `com.milink.sdk.cast.v2.IMiLinkCastServiceV2$Stub$Proxy`
- `com.milink.sdk.photo.IPhotoCastCallback$Stub`
- `com.milink.sdk.photo.IPhotoCastCallback$Stub$Proxy`
- `com.milink.sdk.photo.IPhotoCastDataSource$Stub`
- `com.milink.sdk.photo.IPhotoCastDataSource$Stub$Proxy`
- `com.milink.sdk.photo.IPhotoCastService$Stub`
- `com.milink.sdk.photo.IPhotoCastService$Stub$Proxy`
- `com.miui.mishare.IMiShareDiscoverCallback$Stub`
- `com.miui.mishare.IMiShareDiscoverCallback$Stub$Proxy`
- `com.miui.mishare.IMiShareListener$Stub`
- `com.miui.mishare.IMiShareListener$Stub$Proxy`
- `com.miui.mishare.IMiShareService$Stub`
- `com.miui.mishare.IMiShareService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `8` | **Services**: `5` | **Receivers**: `1` | **Providers**: `4`
- **Uses Permissions**: `50` | **Custom Permissions**: `4` | **Shared Libraries**: `3`

### Activities (`8`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.mishare.activity.MiShareActivity` | `true` | `android.intent.category.DEFAULT`, `android.intent.action.SEND`, `android.intent.action.SEND_MULTIPLE` |
| `com.miui.mishare.activity.MiShareSettingsActivity` | `true` | `com.miui.mishare.action.MiShareSettings`, `android.intent.category.DEFAULT`, `android.intent.action.VIEW` |
| `com.miui.mishare.activity.MiShareSupportDevicesActivity` | `false` | — |
| `com.miui.mishare.activity.MiSharePrivacySettingActivity` | `false` | — |
| `com.miui.mishare.activity.MiShareUwbActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.miui.mishare.activity.MiShareHelpActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.mishare.activity.MiSharePermissionActivity` | `false` | — |
| `com.miui.mishare.activity.TransActivity` | `true` | — |

### Services (`5`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.mishare.connectivity.tile.MiShareTileService` | `true` | `android.service.quicksettings.action.QS_TILE` |
| `com.miui.mishare.connectivity.ConnectivityService` | `implicit` | — |
| `com.miui.mishare.connectivity.MiShareService` | `true` | — |
| `com.miui.mishare.connectivity.refactor.lyra.LyraShareListenerService` | `true` | `com.xiaomi.continuity.action.STATIC_CONFIG_ACTION` |
| `com.miui.mishare.nfcshare.service.NfcShareService` | `true` | `com.miui.mishare.action.NFC_TOUCH_TRANSFER` |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.core.content.FileProvider` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.miui.bugreport.logprovider.DumpLogProvider` | `true` | `com.miui.bugreport.intent.ACTION_DUMP_CACHED_LOG` |
| `com.xiaomi.continuity.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.miui.mishare.PERMISSION.ALL`
- `com.miui.mishare.PERMISSION.NFC`
- `com.miui.mishare.connectivity.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.miui.mishare.permission.GUIDE`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `com.miui.bugreport.DEFAULT_LOG_DIR`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.device_name`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.support_view_smoothcorner`
- `ro.miui.customized.region`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.notch`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.vendor.display.dynamic_refresh_rate`

### Framework / Broadcast Actions

- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.MAIN`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEARCH`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.VIEW`
- `com.miui.action.edit_device_name`
- `com.miui.mishare.action.CTA_AGREED`
- `com.miui.mishare.action.DENY_NFC_TOUCH_PERMISSION`
- `com.miui.mishare.action.DENY_PERMISSION`
- `com.miui.mishare.action.GRANT_NFC_TOUCH_PERMISSION`
- `com.miui.mishare.action.GRANT_PERMISSION`
- `com.miui.mishare.action.MiShareSettings`
- `com.miui.mishare.action.NFC_CTA_AGREED`
- `com.miui.mishare.action.NFC_TOUCH_TRANSFER`
- `com.miui.mishare.action.NOTIFICATION_CANCEL_CLICK`
- `com.miui.mishare.action.NOTIFICATION_RECEIVE_CLICK`
- `com.miui.mishare.action.NOTIFICATION_RETRY`
- `com.miui.mishare.action.NOTIFICATION_SEND_CLICK`
- `com.miui.mishare.action.RECEIVE_TASK`
- `com.miui.mishare.action.REFUSE_TASK`
- `com.miui.mishare.action.RESTART_MISHARE`
- `com.miui.mishare.action.SEND_TASK`
- `com.miui.mishare.action.START_MISHARE_FOREGROUND`
- `com.miui.mishare.action.TURBO_MODE_CHANGE`
- `com.miui.mishare.action.VISIBILITY_CHANGED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`2`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libmicontinuity_sdk.so` | `1.91 MB` |
| `lib/arm64-v8a/libmiexpress-jni.so` | `1.96 MB` |

### Bundled Assets (`2` total, top 40 shown)

- `assets/dexopt/baseline.prof` (`1.3 KB`)
- `assets/dexopt/baseline.profm` (`0.2 KB`)

