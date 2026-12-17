# Deep Reverse Engineering Analysis: `com.milink.service`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.milink.service` |
| **Label** | `Interconnectivity services` |
| **APK Path** | `/product/app/MiLinkOS2Global/MiLinkOS2Global.apk` |
| **APK Size** | `74.65 MB` (`78,279,622` bytes) |
| **SHA-256** | `df72200e55e0c03f48d8a68981606e235663b11ab6f23683848736908c75cd94` |
| **Version** | `16.1.7.0.2509111903-global` (code `1516010700`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `7`
- **Total Classes**: `32,471` | **Methods**: `234,561` | **Fields**: `434,558` | **Strings**: `267,955`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.gms` | `3317` |
| `com.miui.circulate.world` | `1006` |
| `org.spongycastle.jcajce.provider` | `867` |
| `com.google.android.material` | `704` |
| `com.google.protobuf` | `461` |
| `com.xiaomi.dist.camera` | `416` |
| `com.miui.headset.runtime` | `398` |
| `com.google.android.recaptcha` | `371` |
| `com.xiaomi.continuity.netbus` | `347` |
| `com.miui.miplay.audio` | `319` |
| `com.miui.circulate.api` | `288` |
| `com.xiaomi.dist.handoff` | `271` |
| `io.netty.handler.ssl` | `253` |
| `com.xiaomi.aivsbluetoothsdk.protocol` | `243` |
| `com.google.common.collect` | `239` |
| `com.miui.circulate.wear` | `233` |
| `com.google.firestore.v1` | `227` |
| `androidx.appcompat.widget` | `217` |
| `com.google.api` | `216` |
| `io.netty.handler.codec` | `212` |
| `io.netty.util.internal` | `207` |
| `com.xiaomi.miplay.client` | `201` |
| `com.miui.circulate.device` | `189` |
| `com.xiaomi.dist.data` | `186` |
| `io.netty.channel` | `184` |
| `com.xiaomi.idm.api` | `180` |
| `com.bumptech.glide.load` | `174` |
| `com.miui.circulate.ringfind` | `172` |
| `org.spongycastle.crypto.tls` | `169` |
| `com.xiaomi.idm.compat` | `164` |
| `com.xiaomi.dist.universalclipboardservice` | `164` |
| `com.google.firebase.auth` | `157` |
| `org.eclipse.jetty.server` | `157` |
| `org.spongycastle.math.ec` | `154` |
| `org.eclipse.jetty.util` | `152` |

### AIDL / Binder IPC Stubs

- `android.support.customtabs.ICustomTabsCallback$Stub`
- `android.support.customtabs.ICustomTabsCallback$Stub$Proxy`
- `android.support.customtabs.ICustomTabsService$Stub`
- `android.support.customtabs.ICustomTabsService$Stub$Proxy`
- `android.support.customtabs.IPostMessageService$Stub`
- `android.support.customtabs.IPostMessageService$Stub$Proxy`
- `android.support.customtabs.trusted.ITrustedWebActivityCallback$Stub`
- `android.support.customtabs.trusted.ITrustedWebActivityCallback$Stub$Proxy`
- `android.support.customtabs.trusted.ITrustedWebActivityService$Stub`
- `android.support.customtabs.trusted.ITrustedWebActivityService$Stub$Proxy`
- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.media.session.IMediaControllerCallback$Stub`
- `android.support.v4.media.session.IMediaControllerCallback$Stub$Proxy`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `android.view.IRotationWatcher$Stub`
- `android.view.IRotationWatcher$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationService$Stub`
- `androidx.room.IMultiInstanceInvalidationService$Stub$Proxy`
- `com.android.bluetooth.ble.app.IEasyTetherCoreCallback$Stub`
- `com.android.bluetooth.ble.app.IEasyTetherCoreCallback$Stub$Proxy`
- `com.android.bluetooth.ble.app.IMiuiHeadsetCallback$Stub`
- `com.android.bluetooth.ble.app.IMiuiHeadsetCallback$Stub$Proxy`
- `com.android.bluetooth.ble.app.IMiuiHeadsetService$Stub`
- `com.android.bluetooth.ble.app.IMiuiHeadsetService$Stub$Proxy`
- `com.android.bluetooth.ble.app.IMiuiNearbyApiService$Stub`
- `com.android.bluetooth.ble.app.IMiuiNearbyApiService$Stub$Proxy`
- `com.android.bluetooth.ble.app.IMiuiNearbyScanCallback$Stub`
- `com.android.bluetooth.ble.app.IMiuiNearbyScanCallback$Stub$Proxy`
- `com.android.services.telephony.relay.IDeviceChangeCallback$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `54` | **Services**: `58` | **Receivers**: `23` | **Providers**: `21`
- **Uses Permissions**: `123` | **Custom Permissions**: `24` | **Shared Libraries**: `15`

### Activities (`54`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.milink.ui.activity.GlobalCtaActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.milink.ui.activity.ChooseActivity` | `implicit` | — |
| `com.milink.ui.activity.ConfigWifiActivity` | `implicit` | — |
| `com.milink.ui.activity.ConnectWifiActivity` | `implicit` | — |
| `com.milink.ui.activity.ScanWifiActivity` | `implicit` | — |
| `com.milink.ui.setting.PermissionDescriptionActivity` | `implicit` | — |
| `com.milink.ui.activity.RevokeLelinkPrivacyActivity` | `implicit` | — |
| `com.milink.ui.activity.InvisibleModeActivity` | `implicit` | — |
| `com.milink.ui.setting.PrivacySettingActivity` | `implicit` | — |
| `com.milink.ui.activity.DisplayDialogActivity` | `implicit` | — |
| `com.milink.ui.activity.DualWifiActivity` | `implicit` | — |
| `com.milink.ui.activity.TetheringActivity` | `implicit` | — |
| `com.milink.ui.activity.OpenWifiBleActivity` | `implicit` | — |
| `com.milink.ui.feature.HangUpTipActivity` | `implicit` | — |
| `com.milink.ui.activity.MiPlayPermissionActivity` | `implicit` | — |
| `com.milink.ui.activity.RequirePermissionActivity` | `implicit` | — |
| `com.milink.ui.activity.PermissionActivity` | `implicit` | — |
| `com.milink.ui.floating.FloatActivity` | `implicit` | — |
| `com.milink.ui.feature.SmallWindowTipActivity` | `implicit` | — |
| `com.milink.ui.activity.CtaActivity` | `implicit` | — |
| `com.milink.ui.activity.PrivacyActivity` | `implicit` | — |
| `com.milink.ui.activity.BroadcastLoadingActivity` | `implicit` | — |
| `com.milink.ui.setting.SettingActivity` | `true` | `miui.intent.action.MILINK_SETTING`, `android.intent.category.DEFAULT`, `android.service.quicksettings.action.QS_TILE_PREFERENCES` |
| `com.milink.ui.setting.ExampleSettingActivity` | `true` | `miui.intent.action.MILINK_EXAMPLE_SETTING`, `android.intent.category.DEFAULT` |
| `com.milink.ui.activity.SpecificationActivity` | `true` | `android.intent.category.DEFAULT`, `android.intent.action.VIEW` |
| `com.milink.ui.activity.SpecificationActivity$Float` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.milink.ui.activity.SpecificationOptActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.milink.ui.activity.SpecificationOptActivity$FloatOpt` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT` |
| `com.milink.ui.setting.QuestionAnswerActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.milink.ui.setting.BrandHelpActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.milink.ui.setting.DebugModeActivity` | `implicit` | — |
| `com.milink.router.RouterActivity` | `true` | `android.intent.action.VIEW`, `android.intent.category.DEFAULT`, `android.intent.category.BROWSABLE` |
| `com.miui.circulate.world.AppCirculateActivity` | `false` | `android.intent.category.DEFAULT` |
| `com.miui.circulate.world.CirculateWorldActivity` | `false` | `android.intent.category.DEFAULT`, `android.intent.action.VIEW` |
| `com.miui.circulate.world.CtaActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.circulate.world.permission.global.RequirePermissionActivity` | `implicit` | — |
| `com.miui.circulate.world.permission.global.PermissionActivity` | `implicit` | — |
| `com.miui.circulate.world.ui.upgrade.UpgradeActivity` | `true` | — |
| `com.miui.circulate.world.sticker.FullscreenPopupDialogActivity` | `false` | — |
| `com.miui.circulate.world.ui.upgrade.HelpActivity` | `false` | — |
| `com.miui.circulate.world.ui.connectivitysettings.CrossDeviceNotifyActivity` | `true` | — |
| `com.miui.circulate.world.ui.connectivitysettings.ConnectivityActivity` | `true` | `miui.intent.action.MIRROR_SETTING`, `android.intent.category.DEFAULT` |
| `com.miui.circulate.world.ui.connectivitysettings.PrivacyActivity` | `true` | — |
| `com.miui.circulate.world.ui.connectivitysettings.ConnectionPrivacyActivity` | `false` | — |
| `com.xiaomi.miplay.client.permission.PermissionActivity` | `implicit` | — |

*...and 9 additional activities omitted for brevity.*

### Services (`58`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.dist.handoff.HandoffContinuityService` | `true` | `com.xiaomi.continuity.action.STATIC_CONFIG_ACTION` |
| `com.xiaomi.dist.handoff.SysHandoffControlService` | `true` | `com.xiaomi.dist.intent.action.HANDOFF_CONTROL` |
| `com.xiaomi.dist.handoff.AppHandoffService` | `true` | `com.xiaomi.dist.intent.action.APP_HANDOFF` |
| `com.duokan.airkan.rc_sdk.airkan.AirkanService` | `false` | — |
| `com.milink.ui.service.ProjectionService` | `implicit` | — |
| `com.milink.server.MiLinkServerService` | `false` | — |
| `com.milink.client.ClientService` | `true` | — |
| `com.milink.client.ClientV2Service` | `true` | — |
| `com.milink.client.ClientV2PublicService` | `true` | — |
| `com.milink.client.ClientPhotoService` | `true` | — |
| `com.milink.ui.service.MiLinkTileService` | `true` | `android.service.quicksettings.action.QS_TILE` |
| `com.miui.circulateplus.world.onehop.MirrorService` | `implicit` | — |
| `com.miui.circulate.world.MLCardViewHostService` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.miplay.audio.service.CoreService` | `true` | — |
| `com.miui.circulate.wear.agent.transport.MessageTransportService` | `true` | `com.xiaomi.continuity.action.STATIC_CONFIG_ACTION` |
| `com.miui.circulate.wear.agent.WearInputService` | `true` | `com.xiaomi.continuity.action.STATIC_CONFIG_ACTION` |
| `com.miui.circulate.nfc.relay.NfcRelayService` | `false` | — |
| `com.miui.circulate.nfc.relay.OneHopService` | `false` | — |
| `com.xiaomi.miplay.client.MiPlayService` | `true` | `com.xiaomi.miplay.action.MIPLAY_CLIENT_SERVICE`, `com.xiaomi.miplay.action.MIPLAY_CLIENT_SERVICE_V2` |
| `com.miui.headset.runtime.HeadsetLocalService` | `true` | — |
| `com.miui.headset.runtime.HeadsetRemoteService` | `false` | — |
| `com.miui.headset.runtime.HeadsetCirculateSessionService` | `false` | — |
| `com.miui.circulate.ringfind.runtime.miuiplus.RingFindRpcService` | `false` | — |
| `com.miui.circulate.ringfind.runtime.sharechannel.RequestHandlerService` | `false` | — |
| `com.milink.deviceprofile.service.DeviceProfileManagerProxy` | `false` | — |
| `com.milink.deviceprofile.service.DeviceProfileManagerService` | `false` | — |
| `com.miui.circulate.ringfind.sc.channel.ResponseHandlerService` | `false` | — |
| `com.miui.circulate.ringfind.sc.ui2client.UICommunicateServer` | `false` | — |
| `com.miui.circulate.channel.SharedChannelService` | `false` | — |
| `com.miui.circulate.channel.SharedChannelReceiver` | `false` | `com.xiaomi.continuity.action.STATIC_CONFIG_ACTION` |
| `com.xiaomi.cast.service.MediaRouterService` | `true` | — |
| `com.xiaomi.cast.service.CastService` | `false` | — |
| `com.xiaomi.dist.universalclipboardservice.UniversalClipboardService` | `true` | — |
| `com.xiaomi.dist.universalclipboardservice.InstService` | `true` | `com.xiaomi.continuity.action.STATIC_CONFIG_ACTION` |
| `com.xiaomi.dist.hardware.service.DistributedHardwareService` | `true` | `com.xiaomi.dist.hardware.service.action.HARDWARE_SERVICE`, `com.xiaomi.dist.hardware.service.action.CROSS_DEVICE_PERMISSION_REVOKED` |
| `com.xiaomi.dist.hardware.service.StaticConfigService` | `true` | `com.xiaomi.continuity.action.STATIC_CONFIG_ACTION` |
| `com.xiaomi.dist.camera.kit.CameraControllerService` | `true` | `com.xiaomi.dist.hardware.action.CONTROLLER` |
| `com.xiaomi.vtcamera.dist.DistCameraService` | `true` | `com.xiaomi.dist.action.DIST_HARDWARE_SERVICE` |
| `com.xiaomi.vtcamera.VirtualCameraService` | `true` | `com.xiaomi.camera.companion.action.VIRTUAL_CAMERA_SERVICE_BIND` |
| `com.xiaomi.vtcamera.injection.VirtualCamera2Service` | `true` | `com.xiaomi.vtcamera.action.VIRTUAL_CAMERA_SERVICE_BIND` |
| `com.xiaomi.vtcamera.rpc.jsonrpc.StaticConfigService` | `true` | `com.xiaomi.continuity.action.STATIC_CONFIG_ACTION` |
| `com.xiaomi.vtcamera.VirtualForegroundService` | `false` | — |
| `com.xiaomi.vtcamera.cloud.bean2.DebugUtilService` | `false` | — |
| `com.xiaomi.vtcamera.VirtualAppCameraService` | `true` | `com.xiaomi.camera.action.VIRTUAL_APP_CAMERA_SERVICE_BIND` |
| `com.xiaomi.dist.camera.view.CameraPickerService` | `true` | `com.xiaomi.vtcamera.action.OPEN_CAMERA_PICKER`, `android.intent.category.DEFAULT` |

*...and 13 additional services omitted for brevity.*

### Broadcast Receivers (`23`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.dist.handoff.HandoffSettingReceiver` | `false` | `android.provision.action.PROVISION_COMPLETE`, `com.xiaomi.dist.intent.action.HAS_DEVICE_NEARBY`, `com.xiaomi.dist.intent.action.NO_DEVICE_NEARBY` |
| `com.milink.ui.receiver.MiLinkStartupReceiver` | `true` | `com.miui.onehop.action.TVCAST` |
| `com.milink.ui.receiver.MilinkCtaRevocateReceiver` | `false` | — |
| `com.miui.circulateplus.world.onehop.MirrorReceiver` | `true` | `com.miui.onehop.action.MIRROR` |
| `com.miui.circulateplus.world.MirrorCapabilityReceiver` | `true` | `com.xiaomi.mirror.action.QUERY_CAPABILITY` |
| `com.miui.circulate.nfc.relay.NfcTransportReceiver` | `true` | `com.xiaomi.nfc.action.TAG_DISCOVERED` |
| `com.miui.headset.runtime.HeadsetRemoteRegistry` | `true` | — |
| `com.miui.headset.runtime.HeadsetShareChannelRegistry` | `false` | `com.miui.circulate.channel.action.RECEIVE_SHARE_CHANNEL` |
| `com.miui.circulate.ringfind.runtime.miuiplus.RingFindMIUIPlusForward` | `true` | — |
| `com.miui.circulate.ringfind.runtime.sharechannel.RequestReceiver` | `false` | `com.miui.circulate.channel.action.RECEIVE_SHARE_CHANNEL` |
| `com.milink.deviceprofile.service.SharedChannelReceiver` | `false` | `com.miui.circulate.channel.action.RECEIVE_SHARE_CHANNEL` |
| `com.xiaomi.dist.universalclipboardservice.SystemSettingReceiver` | `true` | `android.provision.action.PROVISION_COMPLETE` |
| `com.xiaomi.dist.hardware.cta.PrivacyBroadcastReceiver` | `true` | — |
| `com.xiaomi.vtcamera.utils.NotificationReceiver` | `false` | — |
| `com.xiaomi.vtcamera.usbcamera.UsbCameraManager$UsbDeviceReceiver` | `true` | `android.hardware.usb.action.USB_DEVICE_ATTACHED`, `android.hardware.usb.action.USB_DEVICE_DETACHED` |
| `com.xiaomi.dist.permission.PermissionReceiver` | `true` | `miui.intent.action.DEVICE_PERMISSIONS_CHANGED`, `com.mi.car.intent.action.DEVICE_PERMISSIONS_CHANGED` |
| `com.google.android.gms.cast.framework.media.MediaIntentReceiver` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementReceiver` | `false` | — |
| `com.xiaomi.dist.data.cta.DistPrivacyReceiver` | `true` | — |
| `com.xiaomi.dist.data.collector.cta.PkgInfoPrivacyReceiver` | `true` | — |
| `com.xiaomi.dist.handoff.system.ServiceStartReceiver` | `false` | — |
| `com.xiaomi.dist.handoff.system.PackageReceiver` | `false` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |

### Content Providers (`21`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `` | `implicit` | — |
| `` | `implicit` | — |
| `` | `implicit` | — |
| `com.xiaomi.dist.handoff.AppMetaContentProvider` | `true` | — |
| `com.milink.data.MiLinkProvider` | `false` | — |
| `com.milink.data.PublicMiLinkProvider` | `true` | — |
| `com.milink.data.SettingSearchProvider` | `true` | `miui.intent.action.SETTINGS_SEARCH_PROVIDER` |
| `com.miui.circulate.world.CtaProvider` | `false` | — |
| `com.miui.circulate.world.permission.CirculateProvider` | `true` | — |
| `com.miui.circulate.device.service.DeviceControlProvider` | `true` | — |
| `com.xiaomi.dist.universalclipboardservice.UniversalClipboardProvider` | `true` | — |
| `androidx.core.content.FileProvider` | `false` | — |
| `com.xiaomi.vtcamera.dist.DistCameraProvider` | `true` | — |
| `com.milink.runtime.lock.LockContentProvider` | `true` | — |
| `com.milink.runtime.provider.DataContentProvider` | `true` | — |
| `com.google.firebase.provider.FirebaseInitProvider` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.xiaomi.dist.data.DistributedDataProvider` | `true` | — |
| `com.xiaomi.dist.data.collector.InfoCollectProvider` | `true` | — |
| `com.xiaomi.continuity.InitializationProvider` | `false` | — |
| `com.miui.bugreport.logprovider.DumpLogProvider` | `true` | `com.miui.bugreport.intent.ACTION_DUMP_CACHED_LOG` |

### Custom Permissions Declared

- `  miui.permission.USE_INTERNAL_GENERAL_API  `
- `android.media.browse.MediaBrowserService`
- `com.mi.systemui.permission.SEND_CAMERA_BROADCAST`
- `com.miui.circulate.device.PERSIST`
- `com.miui.circulate.world.permission.SHOW_CARD`
- `com.miui.miplay.audio.ACCESS_STATE`
- `com.miui.onehop.permission.MIRROR`
- `com.xiaomi.cast.ACCESS_MY_SERVICE`
- `com.xiaomi.dist.permission.ACCESS_APP_HANDOFF`
- `com.xiaomi.dist.permission.ACCESS_APP_META`
- `com.xiaomi.dist.permission.ACCESS_HANDOFF_CLIENT`
- `com.xiaomi.dist.permission.ACCESS_HANDOFF_CONTROL`
- `com.xiaomi.dist.permission.BIND_DIST_DATA_LISTENER_SERVICE`
- `com.xiaomi.dist.permission.DIST_DATA_SERVICE`
- `com.xiaomi.dist.permission.DIST_HARDWARE_SERVICE`
- `com.xiaomi.dist.permission.VIRTUAL_CAMERA_CONTROLLER`
- `com.xiaomi.mico`
- `com.xiaomi.vtcamera.permission.ACTIVITY_PERMISSION_DECLARE`
- `milink.intent.action.CLIENT_CALLBACK_SERVICE`
- `milink.intent.action.RUNTIME_SENTRY`
- `miui.permission.ACCESS_CAST_PROVIDER`
- `miui.permission.ACCESS_HEADSET_LOCAL`
- `miui.permission.ACCESS_MILINK_CAST`
- `miui.permission.USE_CTA_VERIFICATION`

### Shared & Native Library Dependencies

- `android.supports_size_changes`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `camerax-vendor-extensions.jar`
- `cardview`
- `com.miui.core`
- `com.xiaomi.hardware.camera.companion-V1`
- `is_support_handoff`
- `miui.deviceLevels`
- `miui.screenOrientation`
- `miui.supportAppContinuity`
- `miui.supportConnectionSettingsPage`
- `recyclerview_card`
- `required_permissions`
- `show_permission_instruction`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.debug.app.clipdata`
- `persist.sys.device_name`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui.cam.log_level`
- `persist.sys.miui.cam.tmp_level`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.support_view_smoothcorner`
- `ro.miui.build.region`
- `ro.miui.cust_variant`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.notch`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.device`
- `ro.product.locale.region`
- `ro.product.manufacturer`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.product.model`
- `ro.product.model.real`
- `ro.product.name`
- `ro.vendor.audio.multiroute`
- `ro.vendor.display.dynamic_refresh_rate`
- `ro.vendor.dynamiccamera.ability_level`

### Referenced Sysfs / Vendor / Proc Paths

- `/product/etc/ccm.xml`
- `/product/etc/device_features`
- `/product/etc/device_features/vermeer.xml`
- `/product/etc/removable_apk_info.xml`
- `/sys/class/net/eth0/address`
- `/sys/class/net/p2p0/address`
- `/sys/class/net/wlan0/address`
- `/sys/devices/soc0/machine_name`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/deviceinfo`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.mi.car.permissions.acrossterminal`
- `content://com.mi.health.provider.device/status`
- `content://com.milink.service.circulate`
- `content://com.milink.service/device`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.analytics.server.AnalyticsProvider/aaid`
- `content://com.miui.permissions.acrossterminal`
- `content://com.miui.securitycenter.remoteprovider`
- `content://com.vivo.vms.IdProvider/IdentifierId/OAID`
- `content://com.xiaomi.dist.data.service`
- `content://com.xiaomi.dist.provider.app_meta`
- `content://com.xiaomi.lyra/conn_status`
- `content://com.xiaomi.smarthome.control_state`
- `content://provider.milink.mi.com`
- `content://provider.milink.mi.com/messenger/register`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.HEADSET_PLUG`
- `android.intent.action.KEYCODE_POWER_UP`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_BUTTON`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PACKAGE_REPLACED`
- `android.intent.action.PACKAGE_RESTARTED`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.REBOOT`
- `android.intent.action.RUN`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEARCH`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_PRESENT`
- `android.intent.action.USER_SWITCHED`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`
- `com.miui.action.edit_device_name`
- `com.miui.circulate.channel.action.RECEIVE_SHARE_CHANNEL`
- `com.miui.gallery.action.VIEW_ALBUM`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`16`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libCastRuntime-jni.so` | `2.59 MB` |
| `lib/arm64-v8a/libCastSdk-jni.so` | `638.3 KB` |
| `lib/arm64-v8a/libaivsopus.so` | `326.0 KB` |
| `lib/arm64-v8a/libaudiomirror-jni.so` | `3.03 MB` |
| `lib/arm64-v8a/libhttpserver.so` | `74.8 KB` |
| `lib/arm64-v8a/libidmsdk.so` | `1.99 MB` |
| `lib/arm64-v8a/libjlspeex.so` | `142.0 KB` |
| `lib/arm64-v8a/libmicontinuity_sdk.so` | `1.91 MB` |
| `lib/arm64-v8a/libmilink.so` | `818.9 KB` |
| `lib/arm64-v8a/libmilinkrt.so` | `1.36 MB` |
| `lib/arm64-v8a/libmirror-jni.so` | `3.01 MB` |
| `lib/arm64-v8a/librpc.so` | `719.4 KB` |
| `lib/arm64-v8a/libstackblur_jni.so` | `6.4 KB` |
| `lib/arm64-v8a/libsystem_wrapper.so` | `334.1 KB` |
| `lib/arm64-v8a/libutils.so` | `283.1 KB` |
| `lib/arm64-v8a/libxm_bluetooth.so` | `14.1 KB` |

### Bundled Assets (`789` total, top 40 shown)

- `assets/0017f7ed2f4f14342967c8bea6fdee06bc00a7fee.webp` (`1.8 KB`)
- `assets/00194c54cbc874fc23a30e1379f6b8a57ff08b6f5.webp` (`16.0 KB`)
- `assets/003dc1ee91b1f4571b7ad10a7685e542377d95661.webp` (`8.5 KB`)
- `assets/004bfab5583394ae5b3db0afdda00d164cf11dca3.webp` (`7.9 KB`)
- `assets/006282189ad674537b8974736b1d91b5dab5d64bc.webp` (`5.0 KB`)
- `assets/009139ff8e032439a81f43a5924cc78cc3d3053e6.webp` (`6.5 KB`)
- `assets/009366b2847374b57ab295e3a858661d987c14557.webp` (`12.9 KB`)
- `assets/0098b70b63c174711bc1cdd92a68279b3904efa4d.webp` (`5.0 KB`)
- `assets/009a78ce134404275b2c5b1097850f3bb08b34bf0.webp` (`10.1 KB`)
- `assets/00b19f12a3d624b53bce043c298dfbe90879e1a30.webp` (`6.6 KB`)
- `assets/00b30099b1edc487fb18ce24c81cc381cb52faba4.webp` (`4.8 KB`)
- `assets/00b5bb5da341f46fe1b032fd2a759603d44f0fb13.webp` (`5.3 KB`)
- `assets/00c2592f0f94c43e1b128ff2835b2ff2b612cdf33.webp` (`4.6 KB`)
- `assets/00ccd9309ba61456eb07a12ebc5cbc2d3758b4cbc.webp` (`4.9 KB`)
- `assets/00de20267ff8841dcaad20b4dbaf4ae28776c4564.webp` (`5.6 KB`)
- `assets/00dfaa5616cfe4975349b7b7a76e0f7b6ed37ad49.webp` (`3.8 KB`)
- `assets/00f0f1f63cc4d4df2a583aaea712436753b826ef0.webp` (`3.0 KB`)
- `assets/00fd8220b3e3d4e14ae0d7645bcc50b77baf14161.webp` (`5.4 KB`)
- `assets/00fe625a0e423444f1b1bf7a672acf341ea4f59dd.webp` (`3.2 KB`)
- `assets/01005448dd7a24b08b7cbeacee9898fae117801ca.webp` (`5.1 KB`)
- `assets/011044b388dad471c90acd1b74737e258f50dc592.webp` (`11.4 KB`)
- `assets/01123903233d3438589730aafde6f483ea31c25f9.webp` (`7.1 KB`)
- `assets/0113de5f19cb74adebdf5fb3a7c8146bb507715f3.webp` (`7.7 KB`)
- `assets/011fca72183194174a2919be39deda4633b749924.webp` (`7.0 KB`)
- `assets/0121efd2b95d041e699b14c472c142d3944390250.webp` (`6.2 KB`)
- `assets/012734068566a6b44a2d1679c33a4e80d03439722.webp` (`2.5 KB`)
- `assets/013cf54dc160790bc23acd03e535af996ea43919a.webp` (`4.7 KB`)
- `assets/013e1724cf1944db1a1789a002f7b48d428f7a3a9.webp` (`24.0 KB`)
- `assets/013f8e5f9e03b4707a4d986ee38840b93151084fc.webp` (`4.2 KB`)
- `assets/0141b7b633d3e46108820bcee1351dd748e02fb7f.webp` (`5.2 KB`)
- `assets/0147d4f840bb71f347dc5f00cb09b71b22141b852.webp` (`4.9 KB`)
- `assets/0148555009c614dfc30cbbc98680a93b261746013.webp` (`10.0 KB`)
- `assets/0150a4bf21fce4dcb9730621f1cf3aeac2e3f54f1.webp` (`2.8 KB`)
- `assets/01575c44cf30f46f61be7d38c7dc4b73ab1384b89.webp` (`2.9 KB`)
- `assets/015a8922db13f46e9b2ff4e391a540117260f057e.webp` (`8.6 KB`)
- `assets/015aaef91a95d45f4983daa2ea7dbfc4ce6c108eb.webp` (`2.7 KB`)
- `assets/015f92be851f34e6b8a1e818a165d478cb07e5527.webp` (`2.6 KB`)
- `assets/017168e1c5df243a4ad197f5582c0931759596cdd.webp` (`10.2 KB`)
- `assets/01741683b591b4152afdfa50b79258fb96c4f0ab5.webp` (`12.5 KB`)
- `assets/0176a542940a042410ca73312999c819b0865f989.webp` (`11.2 KB`)

