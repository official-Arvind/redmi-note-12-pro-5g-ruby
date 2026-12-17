# Deep Reverse Engineering Analysis: `com.xiaomi.mirror`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.xiaomi.mirror` |
| **Label** | `Device interconnectivity services` |
| **APK Path** | `/product/priv-app/MirrorOS2Global/MirrorOS2Global.apk` |
| **APK Size** | `17.54 MB` (`18,387,021` bytes) |
| **SHA-256** | `58b0cabceadd2a6a5ddc82b6362d200388cbcb802b9bbc4de4d68e702992040a` |
| **Version** | `global-16.00.30.3` (code `160030`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `3`
- **Total Classes**: `18,492` | **Methods**: `150,992` | **Fields**: `114,244` | **Strings**: `122,872`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `io.netty.handler.codec` | `1245` |
| `org.spongycastle.jcajce.provider` | `1047` |
| `g0` | `445` |
| `com.google.protobuf` | `381` |
| `k0` | `321` |
| `io.netty.handler.ssl` | `278` |
| `com.xiaomi.mirror.sink` | `253` |
| `h4` | `236` |
| `androidx.recyclerview.widget` | `213` |
| `io.netty.util.internal` | `209` |
| `androidx.appcompat.widget` | `204` |
| `androidx.core.view` | `194` |
| `io.netty.channel` | `184` |
| `org.spongycastle.crypto.tls` | `175` |
| `org.spongycastle.pqc.crypto` | `162` |
| `b1` | `158` |
| `org.spongycastle.math.ec` | `158` |
| `androidx.fragment.app` | `153` |
| `androidx.core.app` | `151` |
| `androidx.transition` | `149` |
| `a1` | `135` |
| `io.netty.buffer` | `123` |
| `androidx.preference` | `115` |
| `miuix.appcompat.internal.app` | `112` |
| `com.xiaomi.idm.compat` | `108` |
| `miuix.preference` | `108` |
| `io.netty.resolver.dns` | `105` |
| `org.spongycastle.cms` | `105` |
| `org.spongycastle.asn1` | `104` |
| `y4` | `102` |
| `org.spongycastle.pqc.jcajce` | `102` |
| `io.netty.util` | `101` |
| `g4` | `99` |
| `c6` | `99` |
| `androidx.lifecycle` | `97` |

### AIDL / Binder IPC Stubs

- `android.app.ITaskStackListener$Stub`
- `android.app.ITaskStackListener$Stub$Proxy`
- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `android.view.IRotationWatcher$Stub`
- `android.view.IRotationWatcher$Stub$Proxy`
- `android.view.IWindowManager$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$Proxy`
- `com.miui.window.IMiuiEmbeddingWindow$Stub`
- `com.miui.window.IMiuiEmbeddingWindow$Stub$Proxy`
- `com.xiaomi.mirror.IMirrorAppService$Stub`
- `miui.app.IFreeformCallback$Stub`
- `miui.process.IForegroundInfoListener$Stub`
- `miui.process.IForegroundInfoListener$Stub$Proxy`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub$Proxy`
- `miuix.appcompat.app.floatingactivity.multiapp.IServiceNotify$Stub`
- `miuix.appcompat.app.floatingactivity.multiapp.IServiceNotify$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `11` | **Services**: `7` | **Receivers**: `4` | **Providers**: `8`
- **Uses Permissions**: `61` | **Custom Permissions**: `6` | **Shared Libraries**: `4`

### Activities (`11`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.mirror.activity.LoadFileBridgeActivity` | `true` | — |
| `com.xiaomi.mirror.settings.SettingsPageActivity` | `true` | — |
| `com.xiaomi.mirror.settings.SettingsLogOptionsActivity` | `true` | — |
| `com.xiaomi.mirror.settings.PortraitSettingsLogOptionsActivity` | `false` | — |
| `com.xiaomi.mirror.settings.nfc.NFCGuideActivity` | `true` | — |
| `com.xiaomi.mirror.sink.SinkActivity` | `true` | — |
| `com.xiaomi.mirror.sink.SubScreen1MirrorActivity` | `implicit` | — |
| `com.xiaomi.mirror.sink.SubScreen2MirrorActivity` | `implicit` | — |
| `com.xiaomi.mirror.activity.CheckPermissionActivity` | `false` | — |
| `com.xiaomi.mirror.activity.PermissionDialogActivity` | `false` | — |
| `com.xiaomi.mirror.search.MirrorSearchActivity` | `true` | `android.intent.action.SEARCH`, `android.intent.action.VIEW` |

### Services (`7`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.mirror.MainService` | `false` | — |
| `com.xiaomi.mirror.distdata.NotifyService` | `true` | `com.xiaomi.dist.data.action.NOTIFY_SERVICE` |
| `com.xiaomi.mirror.job.KeepAliveJobService` | `true` | — |
| `com.xiaomi.mirror.idm.IDMNotifyService` | `true` | `com.xiaomi.mi_connect_service.action.STATIC_CONFIG_ACTION` |
| `com.google.android.gms.measurement.AppMeasurementService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementJobService` | `false` | — |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |

### Broadcast Receivers (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.mirror.GeneralReceiver` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `com.xiaomi.mirror.PkgReplaceReceiver` | `false` | `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.xiaomi.mirror.device.AccountChangedReceiver` | `true` | `android.intent.category.DEFAULT` |
| `com.google.android.gms.measurement.AppMeasurementReceiver` | `false` | — |

### Content Providers (`8`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.mirror.provider.RemoteProvider` | `true` | — |
| `com.xiaomi.mirror.provider.CallProvider` | `true` | — |
| `androidx.core.content.FileProvider` | `false` | — |
| `com.xiaomi.mirror.settings.SettingsPageSearchProvider` | `true` | `miui.intent.action.SETTINGS_SEARCH_PROVIDER` |
| `com.xiaomi.mirror.search.MirrorSearchProvider` | `true` | — |
| `com.miui.bugreport.logprovider.DumpLogProvider` | `true` | `com.miui.bugreport.intent.ACTION_DUMP_CACHED_LOG` |
| `com.xiaomi.continuity.InitializationProvider` | `false` | — |
| `com.google.firebase.provider.FirebaseInitProvider` | `false` | — |

### Custom Permissions Declared

- `com.xiaomi.mirror.permission.CONTROL_DOWNLOAD_DIALOG`
- `com.xiaomi.mirror.permission.MIRROR_CUSTOM_STATE`
- `com.xiaomi.mirror.permission.MIRROR_DEVICE_CHANGED`
- `com.xiaomi.mirror.permission.MIRROR_PIN_APP_CHANGED`
- `com.xiaomi.mirror.permission.RECEIVE_REMOTE_BROADCAST`
- `com.xiaomi.mirror.permission.SEND_REMOTE_BROADCAST`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `animation`
- `theme`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui.power.version`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.screenshot_mode`
- `persist.sys.support_view_smoothcorner`
- `ro.miui.build.region`
- `ro.miui.cust_incremental`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.notch`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.product.device`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.product.model`
- `ro.vendor.display.dynamic_refresh_rate`
- `ro.vendor.display.type`
- `ro.vendor.mi_sf.support_source_p3_ProjectionScreen`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/devices/soc0/machine_name`
- `/sys/devices/system/cpu/`

### ContentProvider URIs

- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.miui.permissions.acrossterminal`
- `content://com.xiaomi.dist.data.collector.pkgInfoProvider/data`
- `content://com.xiaomi.dist.data.service`
- `content://com.xiaomi.dist.provider.app_meta`
- `content://com.xiaomi.lyra/conn_status`

### Framework / Broadcast Actions

- `android.intent.action.ACCESS_CONTROL_CHANGED`
- `android.intent.action.ADD_FIREWALL`
- `android.intent.action.APPLICATION_MESSAGE_QUERY`
- `android.intent.action.APPLICATION_MESSAGE_UPDATE`
- `android.intent.action.ASSIST`
- `android.intent.action.AUTO_REVOKE_PERMISSIONS`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BLUETOOTH_HANDSFREE_BATTERY_CHANGED`
- `android.intent.action.CAPTURE_PARTIAL_SCREENSHOT`
- `android.intent.action.CAPTURE_SCREENSHOT`
- `android.intent.action.CLOUD_RESTORE`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.CREATE_REMINDER`
- `android.intent.action.CROP_SET_LOCKSCREEN_WALLPAPER`
- `android.intent.action.CROP_SET_WALLPAPER`
- `android.intent.action.ENTER_INCALL_SCREEN_DURING_CALL`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.KEYCODE_MUTE`
- `android.intent.action.KEYCODE_POWER_UP`
- `android.intent.action.LEAVE_INCALL_SCREEN_DURING_CALL`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_SCANNER_SCAN_FILE`
- `android.intent.action.MY_PACKAGE_REPLACED`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.OPEN_DOCUMENT_TREE`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PICK`
- `android.intent.action.PROCESS_TEXT`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`2`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libmicontinuity_sdk.so` | `1.91 MB` |
| `lib/arm64-v8a/libmirror-jni.so` | `3.60 MB` |

### Bundled Assets (`6` total, top 40 shown)

- `assets/APPRelay_RTL.json` (`17.3 KB`)
- `assets/APPRelay_RTL_Dark.json` (`17.5 KB`)
- `assets/GestureBack.json` (`4.2 KB`)
- `assets/handoff_app.json` (`17.2 KB`)
- `assets/handoff_app_dm.json` (`17.2 KB`)
- `assets/pinyinindex.idf` (`52.9 KB`)

