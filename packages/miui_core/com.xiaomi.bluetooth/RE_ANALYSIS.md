# Deep Reverse Engineering Analysis: `com.xiaomi.bluetooth`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.xiaomi.bluetooth` |
| **Label** | `Bluetooth Extension` |
| **APK Path** | `/system_ext/app/BluetoothExtension/BluetoothExtension.apk` |
| **APK Size** | `20.96 MB` (`21,980,384` bytes) |
| **SHA-256** | `3cfa04d0e4fadeb6dd4e1e8be371f41cdf4bdf94e4d640f5615b92a47c7112b8` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.bluetooth` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `7,954` | **Methods**: `64,209` | **Fields**: `39,721` | **Strings**: `57,532`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.common.collect` | `863` |
| `com.android.bluetooth.ble` | `595` |
| `com.xiaomi.aivsbluetoothsdk.protocol` | `247` |
| `com.xiaomi.infra.galaxy` | `205` |
| `com.google.common.util` | `201` |
| `com.iqiyi.android.qigsaw` | `180` |
| `androidx.appcompat.widget` | `157` |
| `com.google.common.base` | `144` |
| `androidx.fragment.app` | `130` |
| `com.google.common.cache` | `119` |
| `androidx.recyclerview.widget` | `112` |
| `miuix.appcompat.internal.app` | `105` |
| `com.liulishuo.okdownload.core` | `102` |
| `com.google.gson.internal` | `100` |
| `androidx.preference` | `98` |
| `miuix.appcompat.app` | `97` |
| `com.android.settingslib.bluetooth` | `95` |
| `com.google.common.io` | `88` |
| `com.xiaomi.aivsbluetoothsdk.impl` | `85` |
| `com.google.android.play` | `82` |
| `H` | `81` |
| `miuix.preference` | `79` |
| `okhttp3` | `78` |
| `androidx.appcompat.app` | `71` |
| `R` | `68` |
| `com.google.common.reflect` | `68` |
| `com.google.common.hash` | `65` |
| `miuix.animation` | `64` |
| `com.xiaomi.continuity.netbus` | `62` |
| `miuix.appcompat.app.floatingactivity` | `61` |
| `androidx.lifecycle` | `59` |
| `com.xiaomi.bluetooth.qigsaw` | `53` |
| `miuix.animation.controller` | `53` |
| `com.xiaomi.micloudsdk.utils` | `49` |
| `miui.cloud.provider` | `48` |

### AIDL / Binder IPC Stubs

- `com.android.bluetooth.ble.app.IMiuiNearbyApiServiceV2$Stub`
- `com.android.bluetooth.ble.app.IMiuiNearbyApiServiceV2$Stub$Proxy`
- `com.android.bluetooth.ble.app.IMiuiNearbyScanCallbackParaV2$Stub`
- `com.android.bluetooth.ble.app.IMiuiNearbyScanCallbackParaV2$Stub$Proxy`
- `com.iqiyi.android.qigsaw.core.splitinstall.protocol.ISplitInstallService$Stub`
- `com.iqiyi.android.qigsaw.core.splitinstall.protocol.ISplitInstallServiceCallback$Stub`
- `com.xiaomi.bluetooth.peripheral.IPCServiceEventCallback$Stub`
- `com.xiaomi.bluetooth.peripheral.IPCServiceEventCallback$Stub$Proxy`
- `com.xiaomi.bluetooth.peripheral.IPeripheralConnectionServiceReal$Stub`
- `com.xiaomi.bluetooth.peripheral.IPeripheralConnectionServiceReal$Stub$Proxy`
- `miui.cloud.finddevice.IFindDeviceStatusManager$Stub`
- `miui.cloud.sync.IRemoteFileSyncLogger$Stub`
- `miui.cloud.sync.IRemoteFileSyncLogger$Stub$Proxy`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub`
- `miuix.appcompat.app.floatingactivity.multiapp.IServiceNotify$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `18` | **Services**: `23` | **Receivers**: `2` | **Providers**: `10`
- **Uses Permissions**: `61` | **Custom Permissions**: `10` | **Shared Libraries**: `29`

### Activities (`18`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.bluetooth.qigsaw.MainActivity` | `true` | — |
| `com.android.bluetooth.ble.app.confignet.MiuiConfigNetActivity` | `true` | — |
| `com.xiaomi.bluetooth.qigsaw.QigsawInstaller` | `false` | — |
| `com.xiaomi.bluetooth.qigsaw.SampleObtainUserConfirmationDialog` | `false` | — |
| `com.iqiyi.android.qigsaw.core.DefaultObtainUserConfirmationDialog` | `false` | — |
| `com.xiaomi.bluetooth.sample.hello.HelloSampleActivity` | `false` | — |
| `com.android.bluetooth.ble.app.plugin.MiuiUpdatePluginsAlertActivity` | `true` | — |
| `com.android.bluetooth.ble.app.fastconnect.MiuiFastConnectActivity` | `true` | — |
| `com.android.bluetooth.ble.DevicePickerActivity` | `true` | `miui.bluetooth.action.PICK_DEVICE`, `android.intent.category.DEFAULT` |
| `com.android.bluetooth.ble.app.broadcast.MiuiMultiConnectActivity` | `true` | `miui.bluetooth.action.MIUI_MULTICONNECT`, `android.intent.category.DEFAULT` |
| `com.android.bluetooth.ble.app.MiKeyAlertFullScreenActivity` | `implicit` | — |
| `com.android.bluetooth.ble.app.MiuiBleAppAlertActivity` | `implicit` | — |
| `com.android.bluetooth.ble.app.MiuiFastConnectActivity` | `implicit` | — |
| `com.android.bluetooth.ble.app.mihome.MiuiMiHomeActivity` | `implicit` | — |
| `com.android.bluetooth.ble.app.EasytetherAutoConnectActivity` | `false` | — |
| `com.android.bluetooth.ble.app.headset.ota.FirmwareUpdateActivity` | `true` | — |
| `com.android.bluetooth.ble.MiuiBluetoothUpdateActivity` | `true` | — |
| `com.android.bluetooth.ble.MiuiBluetoothForceUpdateActivity` | `true` | — |

### Services (`23`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.iqiyi.android.qigsaw.core.splitinstall.remote.SplitInstallService` | `false` | — |
| `com.iqiyi.android.qigsaw.core.splitinstall.SplitCleanService` | `false` | — |
| `com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitUpdateService` | `false` | — |
| `com.xiaomi.bluetooth.peripheral.MiuiPeripheralConnectionService` | `true` | — |
| `com.xiaomi.bluetooth.peripheral.MiuiPeripheralConnectionServiceReal` | `false` | — |
| `com.xiaomi.bluetooth.peripheral.MiuiPlatformService` | `implicit` | — |
| `com.android.bluetooth.ble.app.plugin.MiuiPluginService` | `implicit` | — |
| `com.android.bluetooth.ble.app.fastconnect.MiuiFastConnectService` | `implicit` | — |
| `com.android.bluetooth.ble.BluetoothMiBleService` | `true` | — |
| `com.android.bluetooth.ble.app.MiBleDeviceManagerService` | `true` | — |
| `com.android.bluetooth.ble.app.MiuiBleAppService` | `implicit` | — |
| `com.android.bluetooth.ble.app.MiuiFastConnectService` | `implicit` | — |
| `com.android.bluetooth.ble.jobs.ReconnectionJobService` | `implicit` | — |
| `com.android.bluetooth.ble.app.MiuiNearbyService` | `true` | — |
| `com.android.bluetooth.ble.app.MiuiNearbyServiceV2` | `true` | — |
| `com.xiaomi.bluetooth.mma.MiuiMMAService` | `true` | — |
| `com.android.bluetooth.ble.app.MiuiNearbyDialogService` | `true` | — |
| `com.android.bluetooth.ble.BluetoothUnlockService` | `true` | — |
| `com.android.bluetooth.ble.app.broadcast.MiuiBleAdvertiseService` | `true` | — |
| `com.android.bluetooth.ble.app.headset.BluetoothHeadsetService` | `true` | — |
| `com.android.bluetooth.ble.app.headset.BluetoothSyncService` | `true` | — |
| `com.android.bluetooth.ble.app.minearby.MiuiBluetoothParamsConfigService` | `false` | — |
| `com.xiaomi.bluetooth.MiuiBluetoothPlatformService` | `true` | — |

### Broadcast Receivers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.bluetooth.ble.app.MiuiBleAppReceiver` | `true` | `android.bluetooth.adapter.action.STATE_CHANGED`, `android.bluetooth.adapter.action.PRIVATE_STATE_CHANGED`, `android.bluetooth.device.action.BLE_ADV_DATA` |
| `com.android.bluetooth.ble.app.headset.PushReceiver` | `true` | — |

### Content Providers (`10`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.bluetooth.ble.app.confignet.ConfigNetContentProvider` | `true` | — |
| `com.liulishuo.okdownload.OkDownloadProvider` | `false` | — |
| `com.android.bluetooth.ble.app.BleSettingsProvider` | `true` | — |
| `com.android.bluetooth.ble.app.headset.HeadsetProvider` | `true` | — |
| `com.android.bluetooth.ble.app.WhiteListProvider` | `true` | — |
| `com.android.bluetooth.ble.app.mihome.MiHomeContentProvider` | `true` | — |
| `com.android.bluetooth.ble.app.headset.miuibluetoothprovider.MiuiBluetoothContentProvider` | `true` | — |
| `androidx.core.content.FileProvider` | `false` | — |
| `com.miui.bugreport.logprovider.DumpLogProvider` | `true` | `com.miui.bugreport.intent.ACTION_DUMP_CACHED_LOG` |
| `com.xiaomi.continuity.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.bluetooth.ble.whitelistprovideraccess`
- `com.xiaomi.bluetooth.permission.MIPUSH_RECEIVE`
- `com.xiaomi.bluetooth.permission.MMA_STATUS_CHANGED`
- `com.xiaomi.bluetooth.permission.NEW_VERSION_PLUGIN_UPGRADE`
- `com.xiaomi.bluetooth.permission.WIFI_ACCOUNT_AP`
- `com.xiaomi.permission.RECEIVE_LYRA_PROCESS_COMPLETED`
- `com.xiaomi.permission.START_CAR_SERVICE`
- `miui.permission.ACCESS_BLE_SETTINGS`
- `miui.permission.ADMIN_BLE_SETTINGS`
- `miui.permission.BLE_IMMEDIATE_ALERT`

### Shared & Native Library Dependencies

- `androidbasewidget`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `animation`
- `appcompat`
- `cardview`
- `core`
- `devicebaseinfo`
- `dynamicoverscroller`
- `flexible`
- `folme`
- `graphics`
- `haptic`
- `micloud-sdk`
- `miuixbasewidget`
- `miuixstretchablewidget`
- `nest`
- `org.apache.http.legacy`
- `pickerwidget`
- `popupwidget`
- `recyclerview`
- `recyclerview_animator`
- `recyclerview_card`
- `slidingwidget`
- `smooth`
- `spring`
- `springback`
- `theme`
- `viewpager`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.support_view_smoothcorner`
- `persist.vendor.audio.3dsurround.enable`
- `persist.vendor.audio.spatial.enable`
- `persist.vendor.bluetooth.leaudio_mode`
- `persist.vendor.btstack.enable.twsplus`
- `ro.miui.build.region`
- `ro.miui.cust_variant`
- `ro.miui.customized.region`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.device`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.product.model`
- `ro.product.vendor.name`
- `ro.vendor.build.version.release`
- `ro.vendor.display.dynamic_refresh_rate`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.android.bluetooth.ble.app.confignet.provider/confignet`
- `content://com.android.bluetooth.ble.app.confignet.provider/confignet/`
- `content://com.android.bluetooth.ble.app.confignet.provider/confignet/deviceaddress`
- `content://com.android.bluetooth.ble.app.headset.provider`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/bt_deviceplugininfo`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/bt_grayreleaseplugininfo`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/deviceinfo`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/deviceplugininfo`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/grayreleaseplugininfo`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/mmadeviceinfo`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/multi_dispatch_sync`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/multi_dispatch_unsync`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/synceddata`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/targeted_bt_plugin`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/unsynceddata`
- `content://com.android.bluetooth.ble.app.mihome.provider/mihome`
- `content://com.android.bluetooth.ble.app.mihome.provider/mihome/`
- `content://com.android.bluetooth.ble.app.mihome.provider/mihome/deviceaddress`
- `content://com.android.bluetooth.ble.app.mihome.provider/mihome/times`
- `content://com.android.bluetooth.ble.app.mihome.provider/mihome/wifimac`
- `content://com.android.bluetooth.ble.settingsprovider/devices`
- `content://com.android.bluetooth.ble.whitelistprovider/whitelist`
- `content://com.android.bluetooth.ble.whitelistprovider/whitelist/`
- `content://com.android.settings.bluetooth.MiuiFastConnectResourceProvider/temp_`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.browser.global`
- `content://com.miui.cloudservice.StatProvider/open_sync_phone_state`
- `content://com.miui.cloudservice.StatProvider/open_sync_result`

### Framework / Broadcast Actions

- `android.intent.action.AIRPLANE_MODE`
- `android.intent.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `android.intent.action.BLUETOOTH_HANDSFREE_BATTERY_CHANGED`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CELLUAR_TETHER_STATE_CHANGED`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.DATE_CHANGED`
- `android.intent.action.DOWNLOAD_COMPLETE`
- `android.intent.action.HEADSET_PLUG`
- `android.intent.action.HMCoreService`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.NEW_OUTGOING_CALL`
- `android.intent.action.PACKAGE_FULLY_REMOVED`
- `android.intent.action.PHONE_STATE`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEARCH`
- `android.intent.action.SIM_STATE_CHANGED`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_FOREGROUND`
- `android.intent.action.USER_PRESENT`
- `android.intent.action.USER_SWITCHED`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`
- `android.intent.action.VOICE_COMMAND`
- `com.miui.bluetooth.action.MiuiFlipBudsPro`
- `com.miui.cloudservice.action.RECEIVE_NET_STAT_PARAM`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`3`)

| Library | Size |
| :--- | :--- |
| `lib/arm64/libaivsopus.so (external)` | `321.8 KB` |
| `lib/arm64/libjlspeex.so (external)` | `133.8 KB` |
| `lib/arm64/libxm_bluetooth.so (external)` | `13.8 KB` |

### Bundled Assets (`7` total, top 40 shown)

- `assets/ConfigNetDeviceInfo.json` (`0.7 KB`)
- `assets/MiHomeCountryAreaList.json` (`270.8 KB`)
- `assets/MiHomeDeviceInfoList.json` (`0.2 KB`)
- `assets/base.app.cpu.abilist.properties` (`0.0 KB`)
- `assets/qigsaw/fc-master.zip` (`37.0 KB`)
- `assets/qigsaw/preloadedFeature-master.zip` (`5.10 MB`)
- `assets/qigsaw/qigsaw_1.1_1.26.json` (`0.7 KB`)

### `res/xml/` Configuration Files (`8`)

- `res/xml/default_log_paths.xml` (`300` B)
- `res/xml/device_picker.xml` (`324` B)
- `res/xml/device_profile.xml` (`1268` B)
- `res/xml/file_paths.xml` (`1276` B)
- `res/xml/log_paths.xml` (`440` B)
- `res/xml/micloud_push.xml` (`560` B)
- `res/xml/network_security_config.xml` (`536` B)
- `res/xml/syncadapter_bluetooth.xml` (`520` B)

