# Deep Reverse Engineering Analysis: `miui.systemui.plugin`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `miui.systemui.plugin` |
| **Label** | `System UI Plug-in` |
| **APK Path** | `/product/app/MIUISystemUIPlugin/MIUISystemUIPlugin.apk` |
| **APK Size** | `18.36 MB` (`19,252,265` bytes) |
| **SHA-256** | `abaf9d27f8efa61af984a890033bf9035a0b78864be4355c91ad655a6f7ff730` |
| **Version** | `15.5.3.92.0` (code `155039200`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `3`
- **Total Classes**: `9,952` | **Methods**: `80,694` | **Fields**: `172,576` | **Strings**: `105,491`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `miui.systemui.controlcenter.panel` | `484` |
| `com.android.systemui.miui` | `278` |
| `androidx.appcompat.widget` | `246` |
| `androidx.recyclerview.widget` | `212` |
| `com.android.systemui` | `201` |
| `androidx.core.view` | `197` |
| `com.google.android.material` | `197` |
| `androidx.fragment.app` | `151` |
| `androidx.core.app` | `149` |
| `androidx.transition` | `149` |
| `androidx.mediarouter.media` | `146` |
| `androidx.lifecycle` | `133` |
| `p2` | `118` |
| `androidx.preference` | `115` |
| `miuix.appcompat.internal.app` | `109` |
| `androidx.appcompat.app` | `106` |
| `miui.systemui.devicecontrols.ui` | `104` |
| `miui.systemui.devicecontrols.controller` | `96` |
| `miui.systemui.util` | `90` |
| `miuix.appcompat.app` | `90` |
| `miui.systemui.devicecontrols.management` | `89` |
| `androidx.media` | `88` |
| `com.xiaomi.onetrack.util` | `88` |
| `miuix.appcompat.internal.view` | `84` |
| `android.support.v4.media` | `80` |
| `androidx.constraintlayout.core.motion` | `79` |
| `androidx.mediarouter.app` | `77` |
| `androidx.annotation` | `75` |
| `miui.systemui.notification.focus` | `74` |
| `androidx.core.content` | `73` |
| `l0` | `71` |
| `androidx.window.layout` | `64` |
| `androidx.core.widget` | `62` |
| `com.xiaomi.mirror.synergy` | `62` |
| `androidx.emoji2.text` | `60` |

### AIDL / Binder IPC Stubs

- `android.service.controls.IControlsActionCallback$Stub`
- `android.service.controls.IControlsActionCallback$Stub$Proxy`
- `android.service.controls.IControlsSubscriber$Stub`
- `android.service.controls.IControlsSubscriber$Stub$Proxy`
- `android.service.controls.IControlsSubscription$Stub`
- `android.service.controls.IControlsSubscription$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$Proxy`
- `com.xiaomi.cast.api.ICastService$Stub`
- `com.xiaomi.cast.api.ICastService$Stub$Proxy`
- `com.xiaomi.mirror.ICallRelayListener$Stub`
- `com.xiaomi.mirror.ICallRelayListener$Stub$Proxy`
- `com.xiaomi.mirror.ICallRelayService$Stub`
- `com.xiaomi.mirror.ICallRelayService$Stub$Proxy`
- `com.xiaomi.mirror.IMediaRelayCallback$Stub`
- `com.xiaomi.mirror.IMediaRelayCallback$Stub$Proxy`
- `com.xiaomi.mirror.IMirrorAdvConnectionCallback$Stub`
- `com.xiaomi.mirror.IMirrorAdvConnectionCallback$Stub$Proxy`
- `com.xiaomi.mirror.IMirrorDeviceStatusCallback$Stub`
- `com.xiaomi.mirror.IMirrorDeviceStatusCallback$Stub$Proxy`
- `com.xiaomi.mirror.IMirrorShareCallback$Stub`
- `com.xiaomi.mirror.IMirrorShareCallback$Stub$Proxy`
- `com.xiaomi.mirror.IMirrorTakePhotoCallback$Stub`
- `com.xiaomi.mirror.IMirrorTakePhotoCallback$Stub$Proxy`
- `com.xiaomi.mirror.ISameAccountApCallback$Stub`
- `com.xiaomi.mirror.ISameAccountApCallback$Stub$Proxy`
- `miui.service.controls.IControlsProvider$Stub`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub$Proxy`
- `miuix.appcompat.app.floatingactivity.multiapp.IServiceNotify$Stub`
- `miuix.appcompat.app.floatingactivity.multiapp.IServiceNotify$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `9` | **Services**: `8` | **Receivers**: `0` | **Providers**: `2`
- **Uses Permissions**: `35` | **Custom Permissions**: `4` | **Shared Libraries**: `5`

### Activities (`9`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `miui.systemui.MainActivity` | `false` | — |
| `miui.systemui.quicksettings.wireless.WirelessChargingConfirmActivity` | `true` | `miui.intent.action.ACTIVITY_WIRELESS_CHG_CONFIRM`, `android.intent.category.DEFAULT` |
| `miui.systemui.quicksettings.wireless.WirelessChargingWarningActivity` | `true` | `miui.intent.action.ACTIVITY_WIRELESS_CHG_WARNING`, `android.intent.category.DEFAULT` |
| `miui.systemui.quicksettings.wireless.WirelessChargingDailogActivity` | `true` | `miui.intent.action.ACTIVITY_WIRELESS_CHG_DIALOG`, `android.intent.category.DEFAULT` |
| `miui.systemui.quicksettings.hearingassist.HearingAssistConfirmActivity` | `true` | `miui.intent.action.ACTIVITY_HEARING_ASSIST_CONFIRM`, `android.intent.category.DEFAULT` |
| `miui.systemui.miplay.MiPlayDetailActivity` | `true` | `miui.intent.action.ACTIVITY_MIPLAY_DETAIL`, `android.intent.category.DEFAULT`, `android.intent.action.MAIN` |
| `com.android.systemui.activity.BluetoothAudioShareActivity` | `true` | `miui.intent.action.ACTIVITY_MIPLAY_BLUETOOTH_SHARE`, `android.intent.category.DEFAULT` |
| `com.android.systemui.activity.MiplayInvisibleModeActivityDialog` | `true` | `miui.intent.action.ACTIVITY_MIPLAY_INVISIBLE_MODE_DIALOG`, `android.intent.category.DEFAULT` |
| `com.android.systemui.miui.volume.SafeWarningActivity` | `true` | `miui.intent.action.ACTIVITY_VOLUME_SAFETY_DIALOG`, `android.intent.category.DEFAULT` |

### Services (`8`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `miui.systemui.quicksettings.LocalMiuiQSTilePlugin` | `true` | `com.android.systemui.action.PLUGIN_MIUI_QS_TILE` |
| `miui.systemui.miplay.MiPlayPluginImpl` | `true` | `com.android.systemui.action.PLUGIN_MIPLAY` |
| `miui.systemui.globalactions.GlobalActionsPlugin` | `true` | `com.android.systemui.action.PLUGIN_GLOBAL_ACTIONS` |
| `miui.systemui.volume.VolumeDialogPlugin` | `true` | `com.android.systemui.action.PLUGIN_VOLUME` |
| `miui.systemui.notification.unimportant.UnimportantSdkPluginImpl` | `true` | `miui.notification.action.PLUGIN_SDK_UNIMPORTANT` |
| `miui.systemui.controlcenter.MiuiControlCenter` | `true` | `com.android.systemui.action.PLUGIN_MIUI_CONTROL_CENTER` |
| `miui.systemui.notification.FocusNotificationPluginImpl` | `true` | `com.android.systemui.action.PLUGIN_NOTIFICATION_ASSISTANT` |
| `miui.systemui.notification.NotificationStatPluginImpl` | `true` | `miui.notification.action.PLUGIN_NOTIFICATION_STAT` |

### Content Providers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.miui.bugreport.logprovider.DumpLogProvider` | `true` | `com.miui.bugreport.intent.ACTION_DUMP_CACHED_LOG` |

### Custom Permissions Declared

- `android.permission.BIND_CONTROLS`
- `com.xiaomi.miui.mi_play.permission.DETAIL`
- `miui.systemui.permission.CONTROL_CENTER_STATE`
- `miui.systemui.plugin.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `recyclerview`
- `recyclerview_animator`
- `springback`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.button_jack_profile`
- `persist.sys.button_jack_switch`
- `persist.sys.device_name`
- `persist.sys.mi.ep.activated`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_optimization`
- `persist.sys.muiltdisplay_type`
- `persist.sys.screenshot_mode`
- `persist.sys.support_view_smoothcorner`
- `persist.vendor.audio.button_jack.profile`
- `persist.vendor.audio.button_jack.switch`
- `persist.vendor.revchg.shutmotor`
- `ro.miui.build.region`
- `ro.miui.cts`
- `ro.miui.cust_variant`
- `ro.miui.customized.region`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryscale`
- `ro.miui.gota`
- `ro.miui.notch`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.product.brand`
- `ro.product.device`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.product.model`
- `ro.product.name`
- `ro.vendor.audio.bluetooth.support.misound`
- `ro.vendor.audio.dolby.dax.support`
- `ro.vendor.audio.fweffect`
- `ro.vendor.audio.hifi`
- `ro.vendor.audio.nosupport_bt_dolby`
- `ro.vendor.audio.sfx.earadj`
- `ro.vendor.audio.sfx.harmankardon`
- `ro.vendor.audio.soundfx.type`
- `ro.vendor.audio.soundfx.usb`

### Referenced Sysfs / Vendor / Proc Paths

- `/product/etc/ccm.xml`
- `/product/etc/device_features`
- `/product/etc/device_features/vermeer.xml`
- `/product/etc/removable_apk_info.xml`
- `/sys/devices/system/cpu/`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.android.bluetooth.btservice.BluetoothDeviceTypeProvider/btdevicetype`
- `content://com.android.settings.cloud.CloudSettings/cloud_all_data/notify`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.analytics.OneTrackProvider/traceId`
- `content://com.vivo.vms.IdProvider/IdentifierId/OAID`
- `content://com.xiaomi.aiasst.vision/VoiceTransitionState`
- `content://com.xiaomi.aiasst.vision/pickSoundState`
- `content://com.xiaomi.smarthome.control_state`
- `content://statusbar.notification`

### Framework / Broadcast Actions

- `android.intent.action.ACCESS_CONTROL_CHANGED`
- `android.intent.action.ADD_FIREWALL`
- `android.intent.action.APPLICATION_MESSAGE_QUERY`
- `android.intent.action.APPLICATION_MESSAGE_UPDATE`
- `android.intent.action.ASSIST`
- `android.intent.action.AUTO_REVOKE_PERMISSIONS`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BLUETOOTH_HANDSFREE_BATTERY_CHANGED`
- `android.intent.action.CALL_EMERGENCY`
- `android.intent.action.CAPTURE_PARTIAL_SCREENSHOT`
- `android.intent.action.CAPTURE_SCREENSHOT`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.CLOUD_RESTORE`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.CREATE_REMINDER`
- `android.intent.action.CROP_SET_LOCKSCREEN_WALLPAPER`
- `android.intent.action.CROP_SET_WALLPAPER`
- `android.intent.action.ENTER_INCALL_SCREEN_DURING_CALL`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.HEADSET_PLUG`
- `android.intent.action.KEYCODE_MUTE`
- `android.intent.action.KEYCODE_POWER_UP`
- `android.intent.action.LEAVE_INCALL_SCREEN_DURING_CALL`
- `android.intent.action.MAIN`
- `android.intent.action.MANAGED_PROFILE_AVAILABLE`
- `android.intent.action.MANAGED_PROFILE_REMOVED`
- `android.intent.action.MANAGED_PROFILE_UNAVAILABLE`
- `android.intent.action.MEDIA_BUTTON`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.OPEN_DOCUMENT_TREE`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`3` total, top 40 shown)

- `assets/MiClock-Light.otf` (`21.1 KB`)
- `assets/dexopt/baseline.prof` (`2.4 KB`)
- `assets/dexopt/baseline.profm` (`0.3 KB`)

