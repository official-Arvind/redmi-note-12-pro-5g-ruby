# Deep Reverse Engineering Analysis: `com.xiaomi.mi_connect_service`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.xiaomi.mi_connect_service` |
| **Label** | `Mi Connect` |
| **APK Path** | `/data/app/~~BA5XIKm7TVFzvcttDBuHdw==/com.xiaomi.mi_connect_service-uEZCZnM2YzltbnlOaDoQOg==/base.apk` |
| **APK Size** | `25.15 MB` (`26,368,079` bytes) |
| **SHA-256** | `7778afa869ff51ca90c48942fd0510a3baf1f8a704755b05c281681194483bef` |
| **Version** | `4.2.215.10` (code `4002215`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/PLATFORM.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `3`
- **Total Classes**: `17,503` | **Methods**: `106,754` | **Fields**: `169,150` | **Strings**: `119,677`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `org.bouncycastle.jcajce.provider` | `1301` |
| `com.google.android.material` | `606` |
| `com.google.common.collect` | `511` |
| `com.google.protobuf` | `358` |
| `com.xiaomi.continuity.netbus` | `290` |
| `com.xiaomi.continuity.proxy` | `258` |
| `org.bouncycastle.math.ec` | `228` |
| `androidx.appcompat.widget` | `212` |
| `com.xiaomi.mi_connect_service.proto` | `199` |
| `com.xiaomi.mi_connect_service` | `171` |
| `com.xiaomi.idm.compat` | `164` |
| `com.google.android.gms` | `153` |
| `org.bouncycastle.asn1` | `153` |
| `com.google.gson.internal` | `138` |
| `kotlinx.coroutines.flow` | `129` |
| `com.xiaomi.idm.api` | `115` |
| `androidx.fragment.app` | `113` |
| `androidx.recyclerview.widget` | `112` |
| `com.xiaomi.wearable.core` | `111` |
| `org.bouncycastle.cms` | `110` |
| `kotlinx.coroutines` | `103` |
| `no.nordicsemi.android.ble` | `98` |
| `com.xiaomi.continuity.staticmanager` | `96` |
| `org.bouncycastle.asn1.x509` | `95` |
| `androidx.room` | `92` |
| `org.bouncycastle.crypto.params` | `91` |
| `org.eclipse.californium.core` | `91` |
| `com.xiaomi.onetrack.util` | `89` |
| `com.xiaomi.continuity.messagecenter` | `85` |
| `org.bouncycastle.crypto.engines` | `84` |
| `retrofit2` | `83` |
| `com.xiaomi.idm.uwb` | `81` |
| `org.bouncycastle.cms.jcajce` | `81` |
| `h0` | `80` |
| `androidx.transition` | `79` |

### AIDL / Binder IPC Stubs

- `android.net.wifi.IMicarSoftApCallback$Stub`
- `android.net.wifi.IMicarSoftApCallback$Stub$Proxy`
- `android.net.wifi.IMicarWifiManager$Stub`
- `android.net.wifi.IMicarWifiManager$Stub$Proxy`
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
- `com.xiaomi.continuity.netbus.IDiscoveryListener$Stub`
- `com.xiaomi.continuity.netbus.IDiscoveryListener$Stub$Proxy`
- `com.xiaomi.continuity.netbus.IEventListener$Stub`
- `com.xiaomi.continuity.netbus.IEventListener$Stub$Proxy`
- `com.xiaomi.continuity.netbus.INetBusService$Stub`
- `com.xiaomi.continuity.netbus.INetBusService$Stub$Proxy`
- `com.xiaomi.continuity.netbus.IPayloadListener$Stub`
- `com.xiaomi.continuity.netbus.IPayloadListener$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `3` | **Services**: `16` | **Receivers**: `3` | **Providers**: `7`
- **Uses Permissions**: `52` | **Custom Permissions**: `10` | **Shared Libraries**: `6`

### Activities (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.mi_connect_service.nfc.NfcFieldOnPublisher` | `true` | `android.nfc.action.NDEF_DISCOVERED`, `android.intent.category.DEFAULT` |
| `pub.devrel.easypermissions.AppSettingsDialogHolderActivity` | `false` | — |
| `com.google.android.gms.common.api.GoogleApiActivity` | `false` | — |

### Services (`16`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.mi_connect_service.MiConnectService` | `true` | — |
| `com.xiaomi.mi_connect_service.jobs.MiConnectJobService` | `implicit` | — |
| `com.xiaomi.wearable.core.MiWearCoreService` | `true` | — |
| `com.xiaomi.dm.service.FcmService` | `false` | — |
| `com.xiaomi.continuity.proxy.ProxyServiceManagerService` | `false` | `android.bluetooth.action.BACKGROUND_SCANNING` |
| `com.xiaomi.continuity.ContinuityServiceManagerService` | `true` | — |
| `com.xiaomi.continuity.networking.service.NetworkingService` | `true` | `android.intent.category.DEFAULT` |
| `com.xiaomi.continuity.netbus.service.DeviceService` | `true` | — |
| `com.xiaomi.continuity.netbus.service.NetBusService` | `true` | — |
| `com.xiaomi.continuity.ContinuityJobService` | `true` | — |
| `com.wrapper.nfc.NfcRcvService` | `true` | `com.miui.nfc.action.MITOUCH_STATE_CHANGED`, `com.miui.nfc.action.MITOUCH_TRANSMIT_DONE`, `com.miui.nfc.action.MITOUCH_ERROR` |
| `com.google.firebase.messaging.FirebaseMessagingService` | `false` | — |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery` | `false` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService` | `false` | — |

### Broadcast Receivers (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.continuity.BootReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.google.firebase.iid.FirebaseInstanceIdReceiver` | `true` | `com.google.android.c2dm.intent.RECEIVE` |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |

### Content Providers (`7`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.xiaomi.continuity.startup.InitializationProvider` | `false` | — |
| `com.godeye.androidgodeye.engine.GodEyeInitContentProvider` | `false` | — |
| `com.miui.bugreport.logprovider.DumpLogProvider` | `true` | `com.miui.bugreport.intent.ACTION_DUMP_CACHED_LOG` |
| `com.xiaomi.dist.connstatus.provider.ConnStatusProvider` | `true` | — |
| `com.google.firebase.provider.FirebaseInitProvider` | `false` | — |
| `com.xiaomi.resourcemanager.lock.runtime.lock.LockContentProvider` | `true` | — |

### Custom Permissions Declared

- `android.hardware.bluetooth_le`
- `com.xiaomi.dist.permission.PACKAGE_CHANGE_LISTENER`
- `com.xiaomi.dist.permission.WRITE_CONN_STATUS`
- `com.xiaomi.mi_connect_service.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.xiaomi.mi_connect_service.permission.RECEIVE_ENDPOINT`
- `com.xiaomi.mi_connect_service.permission.RECEIVE_NFC_NOTIFICATION`
- `com.xiaomi.permission.BIND_CONTINUITY_LISTENER_SERVICE`
- `com.xiaomi.permission.BIND_CONTINUITY_SERVICE`
- `com.xiaomi.permission.BIND_CONTINUITY_SERVICE_INTERNAL`
- `com.xiaomi.permission.STATIC_BIND_SERVICE_BASED_ON_IDM`

### Shared & Native Library Dependencies

- `android.test.base`
- `android.test.mock`
- `android.test.runner`
- `com.nxp.uwb`
- `com.xiaomi.hardware.camera.companion-V1`
- `com.xiaomi.nfc`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.IDMEnableBluetoothRestricte`
- `persist.sys.background_blur_supported`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miconnect.running`
- `persist.sys.miui_optimization`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.support_view_smoothcorner`
- `persist.sys.viewpage.debug`
- `persist.vendor.bt.a2dp.notification`
- `ro.miui.cts`
- `ro.miui.cust_variant`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryscale`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.brand`
- `ro.product.bt_net`
- `ro.product.device`
- `ro.product.enterprisemode`
- `ro.product.first_api_level`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.product.model`
- `ro.product.name`
- `ro.vendor.dynamiccamera.ability_level`
- `ro.vendor.miot.cap`
- `ro.vendor.miot.pid`
- `ro.vendor.miot.rssi`
- `ro.vendor.qti.soc_id`
- `ro.vendor.qti.soc_model`
- `ro.vendor.wlan.local.iface`
- `ro.vendor.wlan.tethered.iface.name`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/class/net/eth0/address`
- `/sys/class/net/p2p0/address`
- `/sys/class/net/wlan0/address`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.lbe.security.miui.autostartmgr`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.analytics.OneTrackProvider/traceId`
- `content://com.vivo.vms.IdProvider/IdentifierId/OAID`
- `content://com.xiaomi.smarthome.ui.smart_home_provider/current_device_info`
- `content://lock.milink.com`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.MEDIA_BAD_REMOVAL`
- `android.intent.action.MEDIA_EJECT`
- `android.intent.action.MEDIA_MOUNTED`
- `android.intent.action.MEDIA_REMOVED`
- `android.intent.action.MEDIA_UNMOUNTED`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PACKAGE_REPLACED`
- `android.intent.action.REBOOT`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEARCH`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_BACKGROUND`
- `android.intent.action.USER_FOREGROUND`
- `android.intent.action.USER_PRESENT`
- `android.intent.action.USER_SWITCHED`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`
- `com.miui.action.edit_device_name`
- `com.miui.nfc.action.MITOUCH_ERROR`
- `com.miui.nfc.action.MITOUCH_STATE_CHANGED`
- `com.miui.nfc.action.MITOUCH_TRANSMIT_DONE`
- `com.xiaomi.account.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `com.xiaomi.continuity.action.ACCOUNTS_ACCOUNTS_UPDATED`
- `com.xiaomi.continuity.action.BLE_GATT_SERVER_CONNECTED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`8`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libidmservicemgr.so` | `2.27 MB` |
| `lib/arm64-v8a/libmicontinuity.so` | `12.29 MB` |
| `lib/arm64-v8a/libxcrash.so` | `74.3 KB` |
| `lib/arm64-v8a/libxcrash_dumper.so` | `110.8 KB` |
| `lib/arm64/libidmservicemgr.so (external)` | `2.27 MB` |
| `lib/arm64/libmicontinuity.so (external)` | `12.29 MB` |
| `lib/arm64/libxcrash.so (external)` | `74.3 KB` |
| `lib/arm64/libxcrash_dumper.so (external)` | `110.8 KB` |

### Bundled Assets (`87` total, top 40 shown)

- `assets/android-godeye-config/install_release.config` (`0.4 KB`)
- `assets/app_config/appconfig_automotive_debug.json` (`8.1 KB`)
- `assets/app_config/appconfig_phone_debug.json` (`27.1 KB`)
- `assets/app_config/appconfig_phone_release.json` (`32.0 KB`)
- `assets/app_config/appconfig_soundBox_debug.json` (`7.8 KB`)
- `assets/app_config/appconfig_soundBox_release.json` (`13.5 KB`)
- `assets/app_config/appconfig_tablet_debug.json` (`19.4 KB`)
- `assets/app_config/appconfig_tablet_release.json` (`24.7 KB`)
- `assets/app_config/appconfig_tv_debug.json` (`10.2 KB`)
- `assets/app_config/appconfig_tv_release.json` (`22.9 KB`)
- `assets/app_config/appconfig_watch_debug.json` (`2.7 KB`)
- `assets/app_config/appconfig_watch_release.json` (`3.3 KB`)
- `assets/block_list/blockList_phone_debug.json` (`1.1 KB`)
- `assets/block_list/blockList_phone_release.json` (`0.1 KB`)
- `assets/block_list/blockList_soundBox_debug.json` (`0.2 KB`)
- `assets/block_list/blockList_soundBox_release.json` (`0.1 KB`)
- `assets/block_list/blockList_tablet_debug.json` (`0.1 KB`)
- `assets/block_list/blockList_tablet_release.json` (`0.1 KB`)
- `assets/block_list/blockList_tv_debug.json` (`0.7 KB`)
- `assets/block_list/blockList_tv_release.json` (`0.4 KB`)
- `assets/block_list/blockList_watch_debug.json` (`0.2 KB`)
- `assets/block_list/blockList_watch_release.json` (`0.1 KB`)
- `assets/client.cer` (`1.2 KB`)
- `assets/client.p12` (`2.2 KB`)
- `assets/client.pem` (`1.5 KB`)
- `assets/client.truststore` (`0.9 KB`)
- `assets/config/appconfig_whitelist.json` (`0.3 KB`)
- `assets/config/ble_relay_config.json` (`0.4 KB`)
- `assets/config/nxpUwb_preferences.xml` (`3.8 KB`)
- `assets/create-keystores.sh` (`2.8 KB`)
- `assets/default-specs/urn_aiot-spec-v3_com.mi.idm_device_phone_1.0.1.json` (`3.6 KB`)
- `assets/default-specs/urn_miot-spec-v2_device_camera_0000A01C_chuangmi-ipc009_1.json` (`12.3 KB`)
- `assets/default-specs/urn_miot-spec-v2_device_camera_0000A01C_chuangmi-ipc019_1.json` (`11.0 KB`)
- `assets/default-specs/urn_miot-spec-v2_device_camera_0000A01C_isa-hlc6_1.json` (`4.8 KB`)
- `assets/default-specs/urn_miot-spec-v2_device_camera_0000A01C_mijia-v3_1.json` (`12.0 KB`)
- `assets/default-specs/urn_miot-spec-v2_device_light_0000A001_180-rgb001_1.json` (`6.0 KB`)
- `assets/default-specs/urn_miot-spec-v2_device_light_0000A001_yeelink-color1_1.json` (`5.1 KB`)
- `assets/dexopt/baseline.prof` (`1.6 KB`)
- `assets/dexopt/baseline.profm` (`0.2 KB`)
- `assets/discovery_device_lost_policy.json` (`1.7 KB`)

