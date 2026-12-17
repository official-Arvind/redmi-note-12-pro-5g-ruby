# Deep Reverse Engineering Analysis: `com.miui.system`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.system` |
| **APK Path** | `/system_ext/app/miuisystem/miuisystem.apk` |
| **APK Size** | `1.94 MB` (`2,038,844` bytes) |
| **SHA-256** | `85669d9b8b9df2649b67031ee3d7217152cc488144b17a38e6f814f1aa0033f2` |
| **Version** | `1.15.0.0` (code `1150000`) |
| **SDK** | min `N/A` / target `33` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `503` | **Methods**: `3,811` | **Fields**: `3,409` | **Strings**: `7,817`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `miui.provider` | `119` |
| `miui.yellowpage` | `87` |
| `com.milink.api.v1` | `67` |
| `miui.bluetooth.ble` | `52` |
| `miui.util` | `33` |
| `miui.notification` | `22` |
| `miui.payment` | `20` |
| `miui.keyguard.clock` | `18` |
| `miui.system` | `14` |
| `com.miui.system.internal` | `12` |
| `com.miui.internal.yellowpage` | `8` |
| `android.os` | `6` |
| `miui.animation` | `6` |
| `miui.app` | `6` |
| `miui.date` | `5` |
| `miui.io` | `5` |
| `miui.content.res` | `4` |
| `miui.cloud.exception` | `3` |
| `miui.graphics` | `3` |
| `miui.util.concurrent` | `3` |
| `miui.os` | `2` |
| `miui.theme` | `2` |
| `com.milink.contants` | `1` |
| `com.miui.internal.app` | `1` |
| `miui.app.constants` | `1` |
| `miui.payment.exception` | `1` |
| `miui.telephony.exception` | `1` |
| `miui.widget` | `1` |

### AIDL / Binder IPC Stubs

- `android.os.IMiuiServiceManager$Stub`
- `android.os.IMiuiServiceManager$Stub$Proxy`
- `com.milink.api.v1.aidl.IMcs$Stub`
- `com.milink.api.v1.aidl.IMcs$Stub$Proxy`
- `com.milink.api.v1.aidl.IMcsDataSource$Stub`
- `com.milink.api.v1.aidl.IMcsDataSource$Stub$Proxy`
- `com.milink.api.v1.aidl.IMcsDelegate$Stub`
- `com.milink.api.v1.aidl.IMcsDelegate$Stub$Proxy`
- `com.milink.api.v1.aidl.IMcsDeviceListener$Stub`
- `com.milink.api.v1.aidl.IMcsDeviceListener$Stub$Proxy`
- `com.milink.api.v1.aidl.IMcsMiracastConnectCallback$Stub`
- `com.milink.api.v1.aidl.IMcsMiracastConnectCallback$Stub$Proxy`
- `com.milink.api.v1.aidl.IMcsOpenMiracastListener$Stub`
- `com.milink.api.v1.aidl.IMcsOpenMiracastListener$Stub$Proxy`
- `com.milink.api.v1.aidl.IMcsScanListCallback$Stub`
- `com.milink.api.v1.aidl.IMcsScanListCallback$Stub$Proxy`
- `miui.bluetooth.ble.IBleEventCallback$Stub`
- `miui.bluetooth.ble.IBleEventCallback$Stub$Proxy`
- `miui.bluetooth.ble.IBluetoothMiBle$Stub`
- `miui.bluetooth.ble.IBluetoothMiBle$Stub$Proxy`
- `miui.bluetooth.ble.IBluetoothMiBleCallback$Stub`
- `miui.bluetooth.ble.IBluetoothMiBleCallback$Stub$Proxy`
- `miui.bluetooth.ble.IBluetoothMiBlePropertyCallback$Stub`
- `miui.bluetooth.ble.IBluetoothMiBlePropertyCallback$Stub$Proxy`
- `miui.bluetooth.ble.IMiBleDeviceManager$Stub`
- `miui.bluetooth.ble.IMiBleDeviceManager$Stub$Proxy`
- `miui.bluetooth.ble.IScanDeviceCallback$Stub`
- `miui.bluetooth.ble.IScanDeviceCallback$Stub$Proxy`
- `miui.bluetooth.ble.ISystemNotificationCallback$Stub`
- `miui.bluetooth.ble.ISystemNotificationCallback$Stub$Proxy`
- `miui.content.res.IThemeService$Stub`
- `miui.content.res.IThemeService$Stub$Proxy`
- `miui.payment.IPaymentManagerResponse$Stub`
- `miui.payment.IPaymentManagerResponse$Stub$Proxy`
- `miui.payment.IPaymentManagerService$Stub`
- `miui.payment.IPaymentManagerService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `0` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `1` | **Custom Permissions**: `8` | **Shared Libraries**: `0`

### Custom Permissions Declared

- `android.max_aspect`
- `android.miui.permission.SHELL`
- `com.miui.internal.app.SystemApplication`
- `com.miui.sdk.critical`
- `com.miui.sdk.module`
- `com.miui.system`
- `com.xiaomi.permission.MT`
- `miui.permission.USE_INTERNAL_GENERAL_API`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `ro.miui.customized.region`

### ContentProvider URIs

- `content://call_log/calls_conversation`
- `content://call_log/calls_query`
- `content://call_log_shadow/calls`
- `content://com.android.contacts`
- `content://com.android.thememanager.provider`
- `content://com.miui.calendar`
- `content://com.miui.networkassistant.provider/bill_detail`
- `content://com.miui.networkassistant.provider/calltime_detail`
- `content://com.miui.networkassistant.provider/datausage_status`
- `content://com.miui.networkassistant.provider/na_traffic_purchase`
- `content://com.miui.networkassistant.provider/sms_correction`
- `content://com.miui.networkassistant.provider/traffic_distribution`
- `content://com.miui.voip`
- `content://conference_calls`
- `content://icc/adn`
- `content://icc/adnstroage`
- `content://icc/freeadn`
- `content://icc/isphonebookready`
- `content://icc/isusimphonebook`
- `content://icc/lasterror`
- `content://miui.yellowpage.invocation/`
- `content://miui.yellowpage/`
- `content://miui.yellowpage//hotword`
- `content://miui.yellowpage//number_identify`
- `content://miui.yellowpage//profile`
- `content://miui.yellowpage//t9_lookup`
- `content://miui.yellowpage//web_res`
- `content://miui.yellowpage//yellow_page_all`
- `content://miui.yellowpage/antispam_category`
- `content://miui.yellowpage/antispam_mark_number`

### Framework / Broadcast Actions

- `android.intent.action.MEDIA_SCANNER_SCAN_FILE`
- `android.intent.action.MIUI_MUSIC_PLAYER`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.VIEW`
- `com.miui.notes.action.REFRESH_ALARM`
- `com.miui.notes.action.REFRESH_WIDGET`
- `com.miui.voip.action.ACTIVATE_VOIP`
- `com.miui.voip.action.ACTIVATE_VOIP_ROUTER`
- `com.miui.voip.action.CALL_STATE_CHANGED`
- `com.miui.voip.action.LOAD_USER_DATA`
- `com.miui.voip.action.LOAD_USER_DATA_IMMEDIATELY`
- `com.miui.voip.action.MAKE_VOIP_CALL`
- `com.miui.voip.action.REACTIVATE_VOIP`
- `com.miui.voip.action.STATUS_CHANGED`
- `com.miui.voip.action.TURN_OFF_VOIP`
- `com.miui.voip.action.TURN_ON_VOIP`
- `com.miui.voip.action.VIEW_CONTACTS`
- `com.miui.yellowpage.action.PICK`
- `com.miui.yellowpage.action.VIEW`
- `com.miui.yellowpage.intent.action.LOCATION_SETTING`
- `com.miui.yellowpage.intent.action.USER_NOTICE`
- `com.xiaomi.action.ACTIVATION_SMS_2_RECEIVED`
- `com.xiaomi.action.ACTIVATION_SMS_RECEIVED`
- `com.xiaomi.xmsf.action.PAYMENT`
- `miui.bluetooth.action.PICK_DEVICE`
- `miui.intent.action.DISCARD_FIND_DEVICE_TOKEN`
- `miui.intent.action.LOCK_DEVICE`
- `miui.intent.action.NETWORKASSISTANT_MONTH_PACKAGE_SETTING`

