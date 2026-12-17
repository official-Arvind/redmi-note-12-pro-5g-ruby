# Deep Reverse Engineering Analysis: `com.android.incallui`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.incallui` |
| **Label** | `Phone` |
| **APK Path** | `/product/priv-app/InCallUIPhoneGlobalHyperOS/InCallUIPhoneGlobalHyperOS.apk` |
| **APK Size** | `9.02 MB` (`9,454,877` bytes) |
| **SHA-256** | `c9a9519975907b4af4599d381e8173720b108fb803a4e80358f7a1626b49f34f` |
| **Version** | `4.0.1.147` (code `3754`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `2`
- **Total Classes**: `9,020` | **Methods**: `84,618` | **Fields**: `81,603` | **Strings**: `90,390`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `io.reactivex.internal.operators` | `1196` |
| `com.amap.api.col` | `600` |
| `com.android.incallui` | `299` |
| `androidx.appcompat.widget` | `232` |
| `androidx.core.view` | `179` |
| `com.amap.api.services` | `148` |
| `androidx.core.app` | `146` |
| `androidx.fragment.app` | `142` |
| `kotlin.collections` | `134` |
| `com.android.incallui.view` | `132` |
| `miuix.appcompat.internal.app` | `117` |
| `kotlin` | `113` |
| `org.codeaurora.ims` | `103` |
| `miuix.appcompat.app` | `97` |
| `androidx.appcompat.app` | `91` |
| `kotlin.jvm.internal` | `91` |
| `kotlin.sequences` | `84` |
| `miuix.appcompat.internal.view` | `82` |
| `com.xiaomi.onetrack.util` | `80` |
| `androidx.constraintlayout.core.motion` | `79` |
| `com.amap.api.maps2d` | `77` |
| `androidx.lifecycle` | `76` |
| `androidx.annotation` | `69` |
| `kotlin.text` | `69` |
| `miuix.appcompat.app.floatingactivity` | `58` |
| `androidx.constraintlayout.motion.widget` | `56` |
| `androidx.emoji2.text` | `55` |
| `androidx.core.widget` | `54` |
| `miuix.popupwidget.widget` | `52` |
| `androidx.core.location` | `51` |
| `kotlin.reflect` | `51` |
| `miuix.animation.controller` | `51` |
| `androidx.constraintlayout.widget` | `50` |
| `androidx.emoji2.text.flatbuffer` | `50` |
| `miuix.core.util` | `50` |

### AIDL / Binder IPC Stubs

- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `android.view.IDisplayFoldListener$Stub`
- `android.view.IDisplayFoldListener$Stub$Proxy`
- `android.view.IRotationWatcher$Stub`
- `android.view.IRotationWatcher$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$Proxy`
- `com.android.incallui.relay.IRelayState$Stub`
- `com.android.incallui.relay.IRelayState$Stub$Proxy`
- `com.android.incallui.relay.IRelayStateChangeCallback$Stub`
- `com.android.incallui.relay.IRelayStateChangeCallback$Stub$Proxy`
- `com.android.services.telephony.relay.IDeviceChangeCallback$Stub`
- `com.android.services.telephony.relay.IDeviceChangeCallback$Stub$Proxy`
- `com.android.services.telephony.relay.IRelayService$Stub`
- `com.android.services.telephony.relay.IRelayService$Stub$Proxy`
- `com.android.soundrecorder.ai.base.IAIRecognizeCallback$Stub`
- `com.android.soundrecorder.ai.base.IAIRecognizeCallback$Stub$Proxy`
- `com.android.soundrecorder.ai.base.IAIRecordService$Stub`
- `com.android.soundrecorder.ai.base.IAIRecordService$Stub$Proxy`
- `com.android.soundrecorder.ai.base.IAIRecorderClientStub$Stub`
- `com.android.soundrecorder.ai.base.IAIRecorderClientStub$Stub$Proxy`
- `com.android.soundrecorder.ai.base.IAIRecorderServiceCallback$Stub`
- `com.android.soundrecorder.ai.base.IAIRecorderServiceCallback$Stub$Proxy`
- `com.miui.analytics.ITrack$Stub`
- `com.miui.analytics.ITrack$Stub$Proxy`
- `com.miui.audiomonitor.distaudio.IDistAudioCallback$Stub`
- `com.miui.audiomonitor.distaudio.IDistAudioCallback$Stub$Proxy`
- `com.miui.audiomonitor.distaudio.IDistAudioService$Stub`
- `com.miui.audiomonitor.distaudio.IDistAudioService$Stub$Proxy`
- `com.miui.miwallpaper.IMiuiKeyguardWallpaperCallback$Stub`
- `com.miui.miwallpaper.IMiuiKeyguardWallpaperCallback$Stub$Proxy`
- `com.miui.miwallpaper.IMiuiWallpaperManagerCallback$Stub`
- `com.miui.miwallpaper.IMiuiWallpaperManagerCallback$Stub$Proxy`
- `com.miui.miwallpaper.IMiuiWallpaperManagerService$Stub`
- `com.miui.miwallpaper.IMiuiWallpaperManagerService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `3` | **Services**: `9` | **Receivers**: `1` | **Providers**: `2`
- **Uses Permissions**: `57` | **Custom Permissions**: `3` | **Shared Libraries**: `18`

### Activities (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.incallui.InCallActivity` | `false` | — |
| `com.android.incallui.SatelliteDialogActivity` | `true` | — |
| `com.android.incallui.FlipActivity` | `false` | — |

### Services (`9`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.incallui.InCallServiceImpl` | `true` | — |
| `com.android.incallui.recorder.CallRecorderService` | `implicit` | — |
| `com.android.incallui.satellite.SatelliteService` | `implicit` | — |
| `com.android.incallui.mqs.MqsIntentService` | `implicit` | — |
| `com.android.incallui.satellite.SatelliteSensorService` | `implicit` | — |
| `com.android.incallui.relay.RelayStateService` | `true` | — |
| `com.android.incallui.screenshare.ScreenShareService` | `true` | — |
| `com.android.incallui.arcall.QtiImsArCallService` | `true` | — |
| `com.android.incallui.arcall.MiArCallService` | `true` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.incallui.NotificationBroadcastReceiver` | `false` | — |

### Content Providers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.incallui.InCallProvider` | `true` | — |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.incallui.ACCESS_INCALLUI_SERVICE`
- `com.android.incallui.permission.SET_RECORDER`
- `com.android.satellite.permission.NTN_GPS`

### Shared & Native Library Dependencies

- `android.max_aspect`
- `android.supports_size_changes`
- `app_disable_description_content`
- `app_disable_description_title`
- `com.miui.system`
- `global_call_recorder`
- `incall.supportRelay`
- `incall_ai_assistant`
- `incall_incoming_show`
- `incall_mirror`
- `incall_retry`
- `miui.focusNotificationVersion`
- `miui.supportAppContinuity`
- `miui.supportDisabled`
- `miui.supportFlipFullScreen`
- `miui.supportRequiredModifiable`
- `miui.useFocusNotification`
- `required_permissions`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.country`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui.pcmode`
- `persist.sys.miui_optimization`
- `persist.sys.miui_resolution`
- `persist.sys.modem`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.screenshot_mode`
- `persist.sys.support_view_smoothcorner`
- `persist.vendor.audio.voice.spk_super_volume`
- `persist.vendor.radio.atel.carrier`
- `ro.miui.build.region`
- `ro.miui.cust_variant`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.notch`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.font.mi_font_path`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.locale.region`
- `ro.product.manufacturer`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.product.model`
- `ro.product.model.real`
- `ro.product.name`
- `ro.vendor.audio.us.proximity`
- `ro.vendor.display.type`
- `ro.vendor.miui.support_esim`
- `ro.vendor.miui.use_google_lpa`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/class/net/eth0/address`
- `/sys/class/net/wlan0/address`
- `/sys/devices/system/cpu/`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.android.contacts/data`
- `content://com.android.contacts/data/phones`
- `content://com.android.contacts/phone_lookup`
- `content://com.android.thememanager.incall`
- `content://com.lbe.security.miui.autostartmgr`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.analytics.server.AnalyticsProvider/aaid`
- `content://com.miui.virtualsim.provider.virtualsimInfo`
- `content://com.vivo.permissionmanager.provider.permission/fuzzy_location_apps`
- `content://com.vivo.vms.IdProvider/IdentifierId/OAID`
- `content://com.xiaomi.aiasst.service.aicall.provider`
- `content://icc/fdn`
- `content://incallprovider/audio_change`
- `content://miui.statusbar.notification.public`
- `content://records/recognition_sentence`
- `content://records/summary`
- `content://telephony/carriers/preferapn`

### Framework / Broadcast Actions

- `android.intent.action.ACCESS_CONTROL_CHANGED`
- `android.intent.action.ACTION_IMS_REGISTED`
- `android.intent.action.ADD_FIREWALL`
- `android.intent.action.APPLICATION_MESSAGE_QUERY`
- `android.intent.action.APPLICATION_MESSAGE_UPDATE`
- `android.intent.action.ASSIST`
- `android.intent.action.AUTO_REVOKE_PERMISSIONS`
- `android.intent.action.BLUETOOTH_HANDSFREE_BATTERY_CHANGED`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CALL_PRIVILEGED`
- `android.intent.action.CAPTURE_PARTIAL_SCREENSHOT`
- `android.intent.action.CAPTURE_SCREENSHOT`
- `android.intent.action.CLOUD_RESTORE`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.CREATE_REMINDER`
- `android.intent.action.CROP_SET_LOCKSCREEN_WALLPAPER`
- `android.intent.action.CROP_SET_WALLPAPER`
- `android.intent.action.DIAL`
- `android.intent.action.ENTER_INCALL_SCREEN_DURING_CALL`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.INSERT_OR_EDIT`
- `android.intent.action.KEYCODE_MUTE`
- `android.intent.action.KEYCODE_POWER_UP`
- `android.intent.action.LEAVE_INCALL_SCREEN_DURING_CALL`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_EJECT`
- `android.intent.action.MEDIA_UNMOUNTED`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.OPEN_DOCUMENT_TREE`
- `android.intent.action.PACKAGE_ADDED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`2`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libmievent.so` | `4.3 KB` |
| `lib/arm64-v8a/libmp3_encoder.so` | `226.1 KB` |

### Bundled Assets (`2` total, top 40 shown)

- `assets/ap12d.data` (`6.3 KB`)
- `assets/ap2d.data` (`6.4 KB`)

