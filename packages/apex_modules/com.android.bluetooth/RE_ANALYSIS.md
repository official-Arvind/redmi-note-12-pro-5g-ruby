# Deep Reverse Engineering Analysis: `com.android.bluetooth`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `apex_modules` | **Partition**: `apex`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.bluetooth` |
| **Label** | `Bluetooth` |
| **APK Path** | `/apex/com.android.btservices/app/Bluetooth@UP1A.231005.007/Bluetooth.apk` |
| **APK Size** | `10.32 MB` (`10,824,718` bytes) |
| **SHA-256** | `3912d37771cd134a6f2149728324256213c86a85b4486dae5ddd5f30944d9eb0` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.bluetooth` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `4,182` | **Methods**: `40,352` | **Fields**: `39,771` | **Strings**: `61,966`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.bluetooth.btservice` | `178` |
| `com.google.protobuf` | `168` |
| `androidx.appcompat.widget` | `147` |
| `com.android.bluetooth` | `121` |
| `androidx.fragment.app` | `112` |
| `com.android.bluetooth.x` | `99` |
| `miuix.appcompat.internal.app` | `94` |
| `com.android.bluetooth.gatt` | `84` |
| `miuix.appcompat.internal.view` | `83` |
| `androidx.core.view` | `78` |
| `android.support.v4.media` | `74` |
| `com.android.bluetooth.map` | `70` |
| `com.android.bluetooth.audio_util` | `69` |
| `com.android.bluetooth.hfp` | `69` |
| `com.android.bluetooth.opp` | `67` |
| `miuix.animation` | `65` |
| `androidx.room` | `63` |
| `miuix.appcompat.app` | `62` |
| `androidx.appcompat.app` | `59` |
| `com.android.bluetooth.mapclient` | `56` |
| `miuix.appcompat.app.floatingactivity` | `56` |
| `com.android.bluetooth.avrcpcontroller` | `54` |
| `miuix.animation.controller` | `53` |
| `androidx.lifecycle` | `51` |
| `androidx.media` | `51` |
| `com.android.bluetooth.mcp` | `51` |
| `miuix.animation.internal` | `48` |
| `com.android.bluetooth.util` | `46` |
| `com.android.vcard` | `46` |
| `com.android.bluetooth.le_audio` | `45` |
| `com.android.bluetooth.avrcp` | `44` |
| `androidx.appcompat.view.menu` | `43` |
| `androidx.constraintlayout.core.widgets` | `41` |
| `com.android.bluetooth.pbap` | `41` |
| `com.android.bluetooth.tbs` | `39` |

### AIDL / Binder IPC Stubs

- `android.hardware.radio.V1_0.ISapCallback$Stub`
- `android.hardware.radio.sap.ISap$Stub`
- `android.hardware.radio.sap.ISap$Stub$Proxy`
- `android.hardware.radio.sap.ISapCallback$Stub`
- `android.hardware.radio.sap.ISapCallback$Stub$Proxy`
- `android.net.INetworkStackConnector$Stub`
- `android.net.INetworkStackConnector$Stub$Proxy`
- `android.net.ip.IIpClient$Stub`
- `android.net.ip.IIpClient$Stub$Proxy`
- `android.net.ip.IIpClientCallbacks$Stub`
- `android.support.v4.media.session.IMediaControllerCallback$Stub`
- `android.support.v4.media.session.IMediaControllerCallback$Stub$Proxy`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationService$Stub`
- `androidx.room.IMultiInstanceInvalidationService$Stub$Proxy`
- `com.android.bluetooth.x.com.android.modules.utils.ISynchronousResultReceiver$Stub`
- `com.android.bluetooth.x.com.android.modules.utils.ISynchronousResultReceiver$Stub$Proxy`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub`
- `miuix.appcompat.app.floatingactivity.multiapp.IFloatingService$Stub$Proxy`
- `miuix.appcompat.app.floatingactivity.multiapp.IServiceNotify$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `14` | **Services**: `33` | **Receivers**: `2` | **Providers**: `5`
- **Uses Permissions**: `81` | **Custom Permissions**: `7` | **Shared Libraries**: `0`

### Activities (`14`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.bluetooth.BluetoothPrefs` | `true` | `android.intent.action.APPLICATION_PREFERENCES` |
| `com.android.bluetooth.MiuiAudioRouterChooserActivity` | `implicit` | — |
| `com.android.bluetooth.MiuiFlipBudsProActivity` | `false` | `com.miui.bluetooth.action.MiuiFlipBudsPro`, `android.intent.category.DEFAULT` |
| `com.android.bluetooth.map.BluetoothMapSettings` | `implicit` | — |
| `com.android.bluetooth.opp.BluetoothOppLauncherActivity` | `true` | `android.intent.action.SEND`, `android.intent.category.DEFAULT`, `android.intent.action.SEND_MULTIPLE` |
| `com.android.bluetooth.opp.BluetoothOppBtEnableActivity` | `implicit` | — |
| `com.android.bluetooth.opp.BluetoothOppBtErrorActivity` | `implicit` | — |
| `com.android.bluetooth.opp.BluetoothOppBtEnablingActivity` | `implicit` | — |
| `com.android.bluetooth.opp.BluetoothOppIncomingFileConfirmActivity` | `implicit` | — |
| `com.android.bluetooth.opp.BluetoothOppTransferActivity` | `implicit` | — |
| `com.android.bluetooth.opp.MiuiBluetoothOppTransferHistory` | `true` | `com.android.bluetooth.action.TransferHistory`, `android.intent.category.DEFAULT` |
| `com.android.bluetooth.opp.BluetoothOppTransferHistory` | `implicit` | — |
| `com.android.bluetooth.pbap.BluetoothPbapActivity` | `implicit` | — |
| `com.android.bluetooth.util.BtInfoActivity` | `true` | — |

### Services (`33`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.bluetooth.btservice.AdapterService` | `true` | — |
| `com.android.bluetooth.a2dp.A2dpService` | `true` | — |
| `com.android.bluetooth.a2dpsink.A2dpSinkService` | `true` | — |
| `com.android.bluetooth.hearingaid.HearingAidService` | `true` | — |
| `com.android.bluetooth.avrcp.AvrcpTargetService` | `true` | — |
| `com.android.bluetooth.avrcpcontroller.AvrcpControllerService` | `true` | — |
| `com.android.bluetooth.avrcpcontroller.BluetoothMediaBrowserService` | `true` | — |
| `com.android.bluetooth.le_audio.LeAudioService` | `true` | — |
| `com.android.bluetooth.bass_client.BassClientService` | `true` | — |
| `com.android.bluetooth.bas.BatteryService` | `true` | — |
| `com.android.bluetooth.csip.CsipSetCoordinatorService` | `true` | — |
| `com.android.bluetooth.gatt.GattService` | `true` | — |
| `com.android.bluetooth.hap.HapClientService` | `true` | — |
| `com.android.bluetooth.hfp.HeadsetService` | `true` | — |
| `com.android.bluetooth.telephony.BluetoothInCallService` | `true` | — |
| `com.android.bluetooth.hfpclient.HeadsetClientService` | `true` | — |
| `com.android.bluetooth.hfpclient.HfpClientConnectionService` | `true` | — |
| `com.android.bluetooth.hid.HidHostService` | `true` | — |
| `com.android.bluetooth.hid.HidDeviceService` | `true` | — |
| `com.android.bluetooth.map.BluetoothMapService` | `true` | `android.btmap.intent.action.SHOW_MAPS_SETTINGS` |
| `com.android.bluetooth.mapclient.MapClientService` | `true` | — |
| `com.android.bluetooth.mcp.McpService` | `true` | — |
| `com.android.bluetooth.opp.BluetoothOppService` | `true` | — |
| `com.android.bluetooth.pan.PanService` | `true` | — |
| `com.android.bluetooth.pbap.BluetoothPbapService` | `true` | — |
| `com.android.bluetooth.pbapclient.PbapClientService` | `true` | — |
| `com.android.bluetooth.pbapclient.AuthenticationService` | `true` | — |
| `com.android.bluetooth.sap.SapService` | `true` | — |
| `com.android.bluetooth.tbs.TbsService` | `true` | — |
| `com.android.bluetooth.vc.VolumeControlService` | `true` | — |
| `com.android.bluetooth.mesh.MeshService` | `true` | — |
| `com.android.bluetooth.util.AppAcceptList` | `true` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |

### Broadcast Receivers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.bluetooth.opp.BluetoothOppReceiver` | `true` | `android.btopp.intent.action.OPEN_RECEIVED_FILES`, `android.intent.action.MEDIA_EJECT` |
| `com.android.bluetooth.opp.BluetoothOppHandoverReceiver` | `true` | `android.btopp.intent.action.ACCEPTLIST_DEVICE`, `android.btopp.intent.action.STOP_HANDOVER_TRANSFER`, `android.nfc.handover.intent.action.HANDOVER_SEND` |

### Content Providers (`5`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.bluetooth.avrcpcontroller.AvrcpCoverArtProvider` | `true` | — |
| `com.android.bluetooth.map.MmsFileProvider` | `false` | — |
| `com.android.bluetooth.opp.BluetoothOppProvider` | `true` | — |
| `com.android.bluetooth.provider.BTDeviceInfoContentProvider` | `true` | — |
| `com.android.bluetooth.btservice.BluetoothDeviceTypeProvider` | `true` | — |

### Custom Permissions Declared

- `android.permission.ACCESS_BLUETOOTH_SHARE`
- `com.android.bluetooth.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.android.permission.ALLOWLIST_BLUETOOTH_DEVICE`
- `com.android.permission.HANDOVER_STATUS`
- `com.mediatek.bluetooth.START`
- `com.tencent.bluetooth.permissions.SHORTCUT_ACTION`
- `miui.permission.READ_BLUETOOTH_DEVICE_INFO`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.bt_local_name`
- `persist.sys.fflag.override.`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.opp`
- `persist.sys.support_view_smoothcorner`
- `persist.vendor.bluetooth.blemesh_enable`
- `persist.vendor.bluetooth.broadcaster.enabled`
- `persist.vendor.bluetooth.hfp.vol`
- `persist.vendor.bluetooth.hostloglevel`
- `persist.vendor.bluetooth.leaudio_mode`
- `persist.vendor.bluetooth.state`
- `persist.vendor.bt.a2dp.lhdc.whitelist`
- `persist.vendor.service.bt.defNoPAS`
- `persist.vendor.service.bt.forceSB`
- `persist.vendor.service.bt.wl`
- `ro.miui.customized.region`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.product.device`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.product.model`
- `ro.vendor.bt.connac3`

### ContentProvider URIs

- `content://bluetooth_legacy.provider/bluetooth_db`
- `content://bluetooth_legacy.provider/btopp.db`
- `content://com.android.bluetooth.avrcpcontroller.AvrcpCoverArtProvider`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/device_classify/bluetoothaddress_soundbox`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/device_classify/insert`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/deviceinfo`
- `content://com.android.bluetooth.ble.whitelistprovider/whitelist`
- `content://com.android.bluetooth.deviceinfo_provider/deviceinfo`
- `content://com.android.bluetooth.map.MmsFileProvider`
- `content://com.android.bluetooth.opp/btopp`
- `content://com.android.settings.cloud.CloudSettings/cloud_all_data/notify`
- `content://icc/adn`
- `content://mms-sms/canonical-address/`
- `content://mms/`
- `content://mms/9223372036854775807/part`
- `content://mms/part/`

### Framework / Broadcast Actions

- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BLUETOOTH_HANDSFREE_BATTERY_CHANGED`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CALL_PRIVILEGED`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MEDIA_BUTTON`
- `android.intent.action.MEDIA_EJECT`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_DATA_CLEARED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PHONE_STATE`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEARCH`
- `android.intent.action.SEND`
- `android.intent.action.SEND_MULTIPLE`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_PRESENT`
- `android.intent.action.USER_SWITCHED`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`
- `android.intent.action.VOICE_COMMAND`
- `com.mediatek.bluetooth.nanble.action.GET_ALL_OWN_ADDRESS`
- `com.mediatek.bluetooth.nanble.action.READ_ALL_OWN_ADDRESS`
- `com.mediatek.bluetooth.nanble.action.SEND_ALL_OWN_ADDRESS`
- `com.mediatek.bt.action.AUDIO_STATE_CHANGED`
- `com.xiaomi.mis.intent.action.MIS_CAR_CONNECT`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`1` total, top 40 shown)

- `assets/gatt_local_service` (`0.5 KB`)

### `res/xml/` Configuration Files (`2`)

- `res/xml/authenticator.xml` (`360` B)
- `res/xml/file_paths.xml` (`396` B)

