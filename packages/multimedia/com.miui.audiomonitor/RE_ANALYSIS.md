# Deep Reverse Engineering Analysis: `com.miui.audiomonitor`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `multimedia` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.audiomonitor` |
| **Label** | `Recording assistant` |
| **APK Path** | `/system_ext/app/MiuiAudioMonitor/MiuiAudioMonitor.apk` |
| **APK Size** | `8.66 MB` (`9,085,840` bytes) |
| **SHA-256** | `bc9cfc00fcec2c0bf4e693d9fb0c4be83822483ecfa2b3ef2b5218cda2a9c8d9` |
| **Version** | `14` (code `20240722`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `10`
- **Total Classes**: `7,904` | **Methods**: `73,235` | **Fields**: `565,823` | **Strings**: `176,506`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.xiaomi.continuity.netbus` | `270` |
| `androidx.recyclerview.widget` | `213` |
| `androidx.appcompat.widget` | `204` |
| `androidx.core.view` | `191` |
| `androidx.transition` | `156` |
| `androidx.fragment.app` | `153` |
| `com.google.gson.internal` | `149` |
| `androidx.core.app` | `146` |
| `kotlin.collections` | `135` |
| `androidx.preference` | `123` |
| `com.xiaomi.dist.hardware` | `118` |
| `miuix.appcompat.internal.app` | `117` |
| `kotlin` | `110` |
| `miuix.preference` | `109` |
| `com.xiaomi.json.rpc` | `100` |
| `miuix.appcompat.app` | `97` |
| `androidx.lifecycle` | `96` |
| `com.miui.audiomonitor.distaudio` | `96` |
| `androidx.appcompat.app` | `90` |
| `kotlin.jvm.internal` | `87` |
| `com.xiaomi.dist.utils` | `85` |
| `kotlin.sequences` | `85` |
| `miuix.appcompat.internal.view` | `82` |
| `androidx.constraintlayout.core.motion` | `79` |
| `androidx.annotation` | `69` |
| `kotlin.text` | `69` |
| `androidx.window.layout` | `64` |
| `miuix.animation` | `63` |
| `androidx.core.widget` | `62` |
| `com.xiaomi.continuity.channel` | `58` |
| `miuix.appcompat.app.floatingactivity` | `58` |
| `androidx.constraintlayout.motion.widget` | `56` |
| `androidx.constraintlayout.widget` | `56` |
| `com.xiaomi.continuity.networking` | `56` |
| `androidx.core.graphics` | `53` |

### AIDL / Binder IPC Stubs

- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$Proxy`
- `com.miui.audiomonitor.distaudio.IDistAudioCallback$Stub`
- `com.miui.audiomonitor.distaudio.IDistAudioCallback$Stub$Proxy`
- `com.miui.audiomonitor.distaudio.IDistAudioService$Stub`
- `com.miui.audiomonitor.distaudio.IDistAudioService$Stub$Proxy`
- `com.xiaomi.continuity.IContinuityConnectionManager$Stub`
- `com.xiaomi.continuity.IContinuityConnectionManager$Stub$Proxy`
- `com.xiaomi.continuity.IContinuityServiceManager$Stub`
- `com.xiaomi.continuity.IContinuityServiceManager$Stub$Proxy`
- `com.xiaomi.continuity.IStaticConfigService$Stub`
- `com.xiaomi.continuity.IStaticConfigService$Stub$Proxy`
- `com.xiaomi.continuity.IUniversalFeatureManager$Stub`
- `com.xiaomi.continuity.IUniversalFeatureManager$Stub$Proxy`
- `com.xiaomi.continuity.channel.IChannelInnerListener$Stub`
- `com.xiaomi.continuity.channel.IChannelInnerListener$Stub$Proxy`
- `com.xiaomi.continuity.channel.ISendResultCallback$Stub`
- `com.xiaomi.continuity.channel.ISendResultCallback$Stub$Proxy`
- `com.xiaomi.continuity.messagecenter.IMessageCenter$Stub`
- `com.xiaomi.continuity.messagecenter.IMessageCenter$Stub$Proxy`
- `com.xiaomi.continuity.messagecenter.ISubscriberListener$Stub`
- `com.xiaomi.continuity.messagecenter.ISubscriberListener$Stub$Proxy`
- `com.xiaomi.continuity.messagecenter.ISubscriberListenerV2$Stub`
- `com.xiaomi.continuity.messagecenter.ISubscriberListenerV2$Stub$Proxy`
- `com.xiaomi.continuity.messagecenter.PublishResult$Stub`
- `com.xiaomi.continuity.messagecenter.PublishResult$Stub$Proxy`
- `com.xiaomi.continuity.messagecenter.PublishResultV2$Stub`
- `com.xiaomi.continuity.messagecenter.PublishResultV2$Stub$Proxy`
- `com.xiaomi.continuity.netbus.IClientConnectionListener$Stub`
- `com.xiaomi.continuity.netbus.IClientConnectionListener$Stub$Proxy`
- `com.xiaomi.continuity.netbus.ICommandService$Stub`
- `com.xiaomi.continuity.netbus.ICommandService$Stub$Proxy`
- `com.xiaomi.continuity.netbus.IDeviceService$Stub`
- `com.xiaomi.continuity.netbus.IDeviceService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `4` | **Receivers**: `0` | **Providers**: `1`
- **Uses Permissions**: `31` | **Custom Permissions**: `3` | **Shared Libraries**: `9`

### Services (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.audiomonitor.MiuiCameraBTRecordService` | `true` | — |
| `com.miui.audiomonitor.distaudio.service.DistAudioService` | `true` | `com.miui.audiomonitor.action.DistAudioService` |
| `com.miui.audiomonitor.distaudio.service.MetaDataService` | `true` | `com.xiaomi.dist.action.DIST_HARDWARE_SERVICE` |
| `com.miui.audiomonitor.distaudio.message.StaticConfigService` | `true` | `com.xiaomi.continuity.action.STATIC_CONFIG_ACTION` |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.continuity.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.miui.audiomonitor.permission.ACCESS_DIST_AUDIO_SERVICE`
- `com.miui.permission.AUDIO_RECORD_STATE_CHANGED_ACTION`
- `com.miui.permission.AUDIO_VOIP_RECORD_STATE_CHANGED_ACTION`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `cardview`
- `com.miui.system`
- `flexible`
- `recyclerview`
- `recyclerview_animator`
- `recyclerview_card`
- `spring`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.screenshot_mode`
- `persist.sys.support_view_smoothcorner`
- `persist.sys.voip_record.always_on`
- `persist.sys.voip_record.open`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.notch`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.product.mod_device`
- `ro.vendor.audio.miui.karaoke.show`
- `ro.vendor.audio.miui.karaoke.tencent.show`
- `ro.vendor.audio.voip.assistant`
- `ro.vendor.display.dynamic_refresh_rate`
- `ro.vendor.display.type`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/devices/system/cpu/`

### Framework / Broadcast Actions

- `android.intent.action.ACCESS_CONTROL_CHANGED`
- `android.intent.action.ADD_FIREWALL`
- `android.intent.action.APPLICATION_MESSAGE_QUERY`
- `android.intent.action.APPLICATION_MESSAGE_UPDATE`
- `android.intent.action.ASSIST`
- `android.intent.action.AUTO_REVOKE_PERMISSIONS`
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
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.OPEN_DOCUMENT_TREE`
- `android.intent.action.PICK`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SEARCH`
- `android.intent.action.SEND`
- `android.intent.action.SEND_MULTIPLE`
- `android.intent.action.SET_LOCKSCREEN_WALLPAPER`
- `android.intent.action.SHOW_MAGNIFIER`
- `android.intent.action.SYSTEM_UI_VISIBILITY_CHANGED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`2`)

| Library | Size |
| :--- | :--- |
| `lib/arm64/libCastSdk-jni.so (external)` | `633.9 KB` |
| `lib/arm64/libmivc_rx.so (external)` | `91.3 KB` |

### `res/xml/` Configuration Files (`4`)

- `res/xml/mi_voice_opti.xml` (`720` B)
- `res/xml/static_networking_service_list.xml` (`312` B)
- `res/xml/voip_assistant_settings.xml` (`3552` B)
- `res/xml/voip_settings.xml` (`1624` B)

