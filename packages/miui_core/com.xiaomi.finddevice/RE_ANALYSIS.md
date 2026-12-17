# Deep Reverse Engineering Analysis: `com.xiaomi.finddevice`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.xiaomi.finddevice` |
| **Label** | `Find device` |
| **APK Path** | `/system_ext/priv-app/FindDevice/FindDevice.apk` |
| **APK Size** | `4.50 MB` (`4,723,793` bytes) |
| **SHA-256** | `82f9806c04c0f1dc4d58b2c8dcef222ac5af0c4829a7a75efa25d6a82d14c193` |
| **Version** | `20.0.1` (code `2001`) |
| **SDK** | min `N/A` / target `33` |
| **Shared User ID** | `android.uid.finddevice` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `3,872` | **Methods**: `22,371` | **Fields**: `9,385` | **Strings**: `25,449`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.gms` | `843` |
| `com.xiaomi.finddevice.v2` | `359` |
| `com.xiaomi.push` | `325` |
| `com.google.android.datatransport` | `250` |
| `com.xiaomi.push.service` | `154` |
| `com.xiaomi.finddevice.common` | `122` |
| `androidx.fragment.app` | `119` |
| `com.google.gson.internal` | `99` |
| `com.google.firebase.messaging` | `88` |
| `com.xiaomi.mipush.sdk` | `85` |
| `com.xiaomi.onetrack.util` | `73` |
| `androidx.lifecycle` | `67` |
| `com.xiaomi.accountsdk.account` | `61` |
| `com.google.firebase.installations` | `48` |
| `android.support.v4.media` | `47` |
| `com.google.firebase.components` | `45` |
| `com.xiaomi.accountsdk.utils` | `44` |
| `com.xiaomi.accountsdk.request` | `43` |
| `androidx.core.app` | `36` |
| `com.google.firebase.concurrent` | `34` |
| `com.google.gson` | `32` |
| `androidx.core.view` | `31` |
| `com.google.firebase.encoders` | `31` |
| `androidx.profileinstaller` | `30` |
| `xcrash` | `30` |
| `com.xiaomi.onetrack.api` | `29` |
| `kotlin.collections` | `28` |
| `androidx.activity` | `27` |
| `com.xiaomi.passport.uicontroller` | `24` |
| `kotlin.jvm.functions` | `23` |
| `miui.cloud.net` | `22` |
| `com.xiaomi.onetrack.c` | `21` |
| `micloud.compat.independent.request` | `20` |
| `miui.cloud.common` | `20` |
| `com.xiaomi.finddevice.adapter` | `19` |

### AIDL / Binder IPC Stubs

- `android.support.v4.media.session.IMediaControllerCallback$Stub`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `com.google.android.gms.common.internal.IAccountAccessor$Stub`
- `com.google.android.gms.dynamic.IObjectWrapper$Stub`
- `com.miui.analytics.ITrack$Stub`
- `com.miui.analytics.ITrack$Stub$Proxy`
- `com.xiaomi.account.remoteui.IRemoteDialogCallback$Stub`
- `com.xiaomi.account.remoteui.IRemoteDialogCallback$Stub$Proxy`
- `com.xiaomi.accountsdk.account.IFindDeviceRemoveAccountService$Stub`
- `com.xiaomi.accountsdk.account.IFindDeviceRemoveAccountService$Stub$Proxy`
- `com.xiaomi.accountsdk.account.IXiaomiAccountService$Stub`
- `com.xiaomi.accountsdk.account.IXiaomiAccountService$Stub$Proxy`
- `com.xiaomi.passport.uicontroller.IMiPassportUIControllerService$Stub`
- `com.xiaomi.passport.uicontroller.IMiPassportUIControllerService$Stub$Proxy`
- `main.java.com.xiaomi.bspsecurity.IMSCInterface$Stub`
- `main.java.com.xiaomi.bspsecurity.IMSCInterface$Stub$Proxy`
- `vendor.xiaomi.hardware.aidl.mtdservice.IMTService$Stub`
- `vendor.xiaomi.hardware.aidl.mtdservice.IMTService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `2` | **Services**: `21` | **Receivers**: `19` | **Providers**: `9`
- **Uses Permissions**: `68` | **Custom Permissions**: `16` | **Shared Libraries**: `9`

### Activities (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.mipush.sdk.NotificationClickedActivity` | `true` | — |
| `com.google.android.gms.common.api.GoogleApiActivity` | `false` | — |

### Services (`21`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.finddevice.v2.FindDeviceStatusManagerService` | `true` | — |
| `com.xiaomi.finddevice.v2.push.FcmMessageReceiver` | `false` | — |
| `com.xiaomi.finddevice.v2.FindDeviceAsyncControlService` | `true` | — |
| `com.xiaomi.finddevice.v2.ui.FindDeviceKeyguardControlReceiver` | `true` | — |
| `com.xiaomi.finddevice.v2.ui.FindDeviceNotificationReceiver` | `true` | — |
| `com.xiaomi.finddevice.v2.ui.FindDeviceSysNotificationReceiver` | `true` | — |
| `com.xiaomi.push.service.XMPushService` | `implicit` | — |
| `com.xiaomi.mipush.sdk.PushMessageHandler` | `true` | — |
| `com.xiaomi.mipush.sdk.MessageHandleService` | `implicit` | — |
| `com.xiaomi.finddevice.v2.command.CommandService` | `false` | — |
| `com.xiaomi.finddevice.v2.command.NoiseService` | `false` | — |
| `com.xiaomi.finddevice.v2.SystemControlService` | `false` | — |
| `com.xiaomi.finddevice.v2.time.TimeCorrectionReceiver` | `false` | — |
| `com.xiaomi.finddevice.test.PersistentAppTaskManagerTestService` | `false` | — |
| `com.xiaomi.finddevice.v2.service.SecurityDeviceCredentialService` | `true` | `com.xiaomi.finddevice.action.BIND_SECURITY_DEVICE_CREDENTIAL` |
| `com.xiaomi.finddevice.v2.job.BatchJobService` | `true` | — |
| `com.xiaomi.push.service.XMJobService` | `false` | — |
| `com.google.firebase.messaging.FirebaseMessagingService` | `false` | — |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery` | `false` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService` | `false` | — |

### Broadcast Receivers (`19`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.finddevice.v2.receiver.AlarmReceiver` | `false` | — |
| `com.xiaomi.finddevice.v2.receiver.XSIMStateNotificationReceiver` | `true` | — |
| `com.xiaomi.accountsdk.activate.ActivateStatusReceiver` | `true` | `com.xiaomi.action.ACTIVATE_STATUS_CHANGED` |
| `com.xiaomi.finddevice.v2.receiver.SIMActivateStatusChangedReceiver` | `true` | `com.xiaomi.action.ACTIVATE_STATUS_CHANGED`, `com.xiaomi.action.MICLOUD_SIM_STATE_CHANGED` |
| `com.xiaomi.push.service.receivers.NetworkStatusReceiver` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.push.service.receivers.PingReceiver` | `false` | — |
| `com.xiaomi.finddevice.v2.push.PushMessageReceiver` | `true` | — |
| `com.xiaomi.finddevice.v2.command.CommandReceiver` | `true` | — |
| `com.xiaomi.finddevice.v2.receiver.BootCompletedReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.LOCKED_BOOT_COMPLETED` |
| `com.xiaomi.finddevice.v2.receiver.ProvisionCompletedRelayReceiver` | `true` | `android.provision.action.PROVISION_COMPLETE` |
| `com.xiaomi.finddevice.v2.receiver.AccountPostChangeReceiver` | `true` | — |
| `com.xiaomi.finddevice.v2.receiver.LastStatusChangedRelayReceiver` | `false` | `com.xiaomi.finddevice.action.LAST_STATUS_CHANGED` |
| `com.xiaomi.finddevice.v2.receiver.FindDeviceTriggerLocateReceiver` | `true` | `miui.intent.action.FIND_DEVICE_LOCATE` |
| `com.xiaomi.finddevice.v2.receiver.FindDeviceLowBatteryReceiver` | `true` | — |
| `com.xiaomi.finddevice.v2.receiver.TelephonySIMRelayReceiver` | `true` | `android.intent.action.SIM_STATE_CHANGED` |
| `com.xiaomi.finddevice.v2.receiver.PackageAddedRelayReceiver` | `true` | `android.intent.action.PACKAGE_ADDED`, `android.intent.action.PACKAGE_REMOVED`, `android.intent.action.PACKAGE_CHANGED` |
| `com.google.firebase.iid.FirebaseInstanceIdReceiver` | `true` | `com.google.android.c2dm.intent.RECEIVE` |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`9`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.finddevice.v2.provider.CloudControlConfigProvider` | `true` | — |
| `com.xiaomi.finddevice.v2.provider.OfflineFindProvider` | `true` | — |
| `com.xiaomi.finddevice.v2.FindDeviceStatusManagerProvider` | `true` | — |
| `com.xiaomi.finddevice.v2.fcsn.FcsnProvider` | `true` | — |
| `com.xiaomi.finddevice.v2.devicecredential.CloudIdProvider` | `true` | — |
| `com.xiaomi.finddevice.common.log.FindDeviceDumpFileProvider` | `true` | `com.miui.action.ACTION_DUMP_CLOUD_FILE`, `com.miui.core.intent.ACTION_DUMP_APP_LOG` |
| `com.miui.bugreport.logprovider.DumpLogProvider` | `true` | `com.miui.bugreport.intent.ACTION_DUMP_CACHED_LOG` |
| `com.google.firebase.provider.FirebaseInitProvider` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.xiaomi.finddevice.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.xiaomi.finddevice.SEND_FIND_DEVICE_LOCATE_BROADCAST`
- `com.xiaomi.finddevice.permission.MIPUSH_RECEIVE`
- `com.xiaomi.finddevice.permission.RECEIVE_STATIC_BROADCAST_RELAY`
- `com.xiaomi.finddevice.permission.SEND_STATIC_BROADCAST_RELAY`
- `com.xiaomi.permission.ACCESS_SECURITY_DEVICE_CREDENTIAL`
- `com.xiaomi.permission.fdpp`
- `com.xiaomi.service.X_PHONE_STATE_SERVICE`
- `miui.cloud.finddevice.AccessFindDevice`
- `miui.cloud.finddevice.ControlKeyguard`
- `miui.cloud.finddevice.ManageFindDevice`
- `miui.cloud.finddevice.Notification`
- `miui.cloud.finddevice.RECEIVE_COMMAND`
- `miui.cloud.finddevice.SEND_COMMAND`
- `miui.cloud.finddevice.SysNotification`
- `miui.cloud.securitypush.BIND_SECURITY_CONTEXT_MANAGER`

### Shared & Native Library Dependencies

- `com.miui.bugreport.LOG_DIR`
- `firebase_analytics_collection_enabled`
- `firebase_messaging_auto_init_enabled`
- `micloud-sdk`
- `org.apache.http.legacy`
- `required_permissions`
- `security-device-credential-sdk.jar`
- `show_permission_instruction`
- `support_fcm`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.country`
- `persist.sys.identifierid.supported`
- `persist.sys.muiltdisplay_type`
- `persist.sys.oem.region`
- `persist.sys.oppo.region`
- `ro.miui.cust_variant`
- `ro.miui.notch`
- `ro.miui.region`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.brand`
- `ro.product.country.region`
- `ro.product.locale.region`
- `ro.product.manufacturer`
- `ro.product.marketname`
- `ro.product.model`
- `ro.vendor.oplus.regionmark`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.android.bluetooth.ble.app.headsetdata.provider`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.vivo.vms.IdProvider/IdentifierId/`
- `content://com.vivo.vms.IdProvider/IdentifierId/OAID`
- `content://com.xiaomi.cloud.cloudidprovider`
- `content://statusbar.notification`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BIND_FIND_DEVICE_REMOVE_ACCOUNT_SERVICE`
- `android.intent.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.FACTORY_RESET`
- `android.intent.action.LOCKED_BOOT_COMPLETED`
- `android.intent.action.MASTER_CLEAR`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PHONE_STATE`
- `android.intent.action.RADIO_TECHNOLOGY`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SIM_STATE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`
- `com.miui.cloudservice.action.RECEIVE_NET_STAT_PARAM`
- `com.xiaomi.account.action.BIND_FIND_DEVICE_REMOVE_ACCOUNT_SERVICE`
- `com.xiaomi.account.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `com.xiaomi.account.action.REMOTE_DIALOG_ACTIVITY`
- `com.xiaomi.account.action.UI_CONTROLLER_SERVICE`
- `com.xiaomi.action.ACTIVATE_STATUS_CHANGED`
- `com.xiaomi.action.DATA_IN_TRANSFER`
- `com.xiaomi.action.MICLOUD_FIND_DEVICE_GUIDE`
- `com.xiaomi.action.MICLOUD_FIND_DEVICE_VERIFY`
- `com.xiaomi.action.MICLOUD_STAT`
- `com.xiaomi.action.PRIVACY_DENIED`
- `com.xiaomi.finddevice.action.LAST_STATUS_CHANGED`
- `miui.intent.action.FIND_DEVICE_LOCATE`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`2`)

- `res/xml/log_paths.xml` (`304` B)
- `res/xml/network_security_config.xml` (`528` B)

