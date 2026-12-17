> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`32,471` classes, `234,561` methods, `16` native libs)

# `com.milink.service`

> **Category**: `system_framework` | **Partition**: `product` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Service support services.

- **Package Identifier**: `com.milink.service`
- **Application UID / AppID**: `10192`
- **Installation Path**: `/product/app/MiLinkOS2Global/MiLinkOS2Global.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `16.1.7.0.2509111903-global` (`1516010700`)
- **SDK Compatibility**: Min SDK `28` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_UNRESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.xiaomi.mico`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `18` | `Exported/Internal UI` |
| **Services** | `29` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `18` | `System Event Listeners` |
| **Content Providers** | `18` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.google.firebase.auth.internal.GenericIdpActivity
- com.google.firebase.auth.internal.RecaptchaActivity
- com.milink.router.RouterActivity
- com.milink.ui.activity.GlobalCtaActivity
- com.milink.ui.activity.SpecificationActivity
- com.milink.ui.activity.SpecificationActivity$Float
- com.milink.ui.activity.SpecificationOptActivity
- com.milink.ui.activity.SpecificationOptActivity$FloatOpt
- com.milink.ui.setting.BrandHelpActivity
- com.milink.ui.setting.ExampleSettingActivity
- com.milink.ui.setting.QuestionAnswerActivity
- com.milink.ui.setting.SettingActivity
- com.miui.circulate.world.AppCirculateActivity
- com.miui.circulate.world.CirculateWorldActivity
- com.miui.circulate.world.CtaActivity
... and 3 more activities.
```

### Background & IPC Services
```
- com.milink.client.ClientPhotoService
- com.milink.client.ClientService
- com.milink.client.ClientV2PublicService
- com.milink.client.ClientV2Service
- com.milink.kit.MiLinkKitService
- com.milink.runtime.SentryService
- com.milink.runtime.messenger.MessengerService
- com.milink.ui.service.MiLinkTileService
- com.miui.circulate.channel.SharedChannelReceiver
- com.miui.circulate.wear.agent.WearInputService
- com.miui.circulate.wear.agent.transport.MessageTransportService
- com.miui.circulate.world.MLCardViewHostService
- com.xiaomi.dist.camera.kit.CameraControllerService
- com.xiaomi.dist.camera.view.CameraPickerService
- com.xiaomi.dist.data.communicate.ContinuityStaticConfigService
... and 14 more services.
```

### Broadcast Receivers
```
- com.milink.deviceprofile.service.SharedChannelReceiver
- com.milink.ui.receiver.MiLinkStartupReceiver
- com.milink.ui.receiver.MilinkCtaRevocateReceiver
- com.miui.circulate.nfc.relay.NfcTransportReceiver
- com.miui.circulate.ringfind.runtime.miuiplus.RingFindMIUIPlusForward
- com.miui.circulate.ringfind.runtime.sharechannel.RequestReceiver
- com.miui.circulateplus.world.MirrorCapabilityReceiver
- com.miui.circulateplus.world.onehop.MirrorReceiver
- com.miui.headset.runtime.HeadsetRemoteRegistry
- com.miui.headset.runtime.HeadsetShareChannelRegistry
- com.xiaomi.dist.data.collector.cta.PkgInfoPrivacyReceiver
- com.xiaomi.dist.data.cta.DistPrivacyReceiver
- com.xiaomi.dist.handoff.HandoffSettingReceiver
- com.xiaomi.dist.hardware.cta.PrivacyBroadcastReceiver
- com.xiaomi.dist.permission.PermissionReceiver
... and 3 more receivers.
```

### Content Providers
```
- androidx.core.content.FileProvider
- androidx.startup.InitializationProvider
- com.google.firebase.provider.FirebaseInitProvider
- com.milink.data.MiLinkProvider
- com.milink.data.PublicMiLinkProvider
- com.milink.data.SettingSearchProvider
- com.milink.runtime.lock.LockContentProvider
- com.milink.runtime.provider.DataContentProvider
- com.miui.bugreport.logprovider.DumpLogProvider
- com.miui.circulate.device.service.DeviceControlProvider
- com.miui.circulate.world.CtaProvider
- com.miui.circulate.world.permission.CirculateProvider
- com.xiaomi.continuity.InitializationProvider
- com.xiaomi.dist.data.DistributedDataProvider
- com.xiaomi.dist.data.collector.InfoCollectProvider
- com.xiaomi.dist.handoff.AppMetaContentProvider
- com.xiaomi.dist.universalclipboardservice.UniversalClipboardProvider
- com.xiaomi.vtcamera.dist.DistCameraProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `miui.permission.ACCESS_CAST_PROVIDER` | `signature|privileged` |
| `miui.permission.ACCESS_MILINK_CAST` | `signature|privileged` |
| `miui.permission.USE_CTA_VERIFICATION` | `signature|privileged` |
| `com.miui.circulate.world.permission.SHOW_CARD` | `signature|privileged` |
| `com.miui.miplay.audio.ACCESS_STATE` | `normal` |
| `com.miui.circulate.device.PERSIST` | `normal` |
| `com.miui.onehop.permission.MIRROR` | `signature` |
| `miui.permission.ACCESS_HEADSET_LOCAL` | `signature|privileged` |
| `com.xiaomi.cast.ACCESS_MY_SERVICE` | `signature|privileged` |
| `miui.permission.USE_INTERNAL_GENERAL_API` | `signature` |
| `com.xiaomi.dist.permission.DIST_HARDWARE_SERVICE` | `signature|privileged` |
| `com.mi.systemui.permission.SEND_CAMERA_BROADCAST` | `signature|privileged` |
| `com.xiaomi.dist.permission.VIRTUAL_CAMERA_CONTROLLER` | `signature|privileged` |
| `com.xiaomi.vtcamera.permission.ACTIVITY_PERMISSION_DECLARE` | `signature|privileged` |
| `com.xiaomi.dist.permission.DIST_DATA_SERVICE` | `normal` |
| `com.xiaomi.dist.permission.BIND_DIST_DATA_LISTENER_SERVICE` | `normal` |
| `com.xiaomi.dist.permission.ACCESS_HANDOFF_CONTROL` | `signature|privileged` |
| `com.xiaomi.dist.permission.ACCESS_APP_META` | `normal` |
| `com.xiaomi.dist.permission.ACCESS_APP_HANDOFF` | `normal` |
| `com.xiaomi.dist.permission.ACCESS_HANDOFF_CLIENT` | `signature|privileged` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ GRANTED_BY_DEFAULT]
- android.permission.READ_MEDIA_VISUAL_USER_SELECTED: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.NEARBY_WIFI_DEVICES: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.BLUETOOTH_CONNECT: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_PHONE_STATE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_MEDIA_IMAGES: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.CAMERA: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_MEDIA_AUDIO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_MEDIA_VIDEO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.BLUETOOTH_ADVERTISE: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED]
- android.permission.WRITE_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.RECORD_AUDIO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.BLUETOOTH_SCAN: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED]
- disabledComponents:
... and 7 more runtime permissions.
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.miui.core`, `com.xiaomi.hardware.camera.companion-V1`, `camerax-vendor-extensions.jar`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system_ext/framework/camerax-vendor-extensions.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.milink.service
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.milink.service
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/app/MiLinkOS2Global/MiLinkOS2Global.apk .` and decompile using `jadx -d out com.milink.service.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.milink.service` or shared UID `10192`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s service:V`
