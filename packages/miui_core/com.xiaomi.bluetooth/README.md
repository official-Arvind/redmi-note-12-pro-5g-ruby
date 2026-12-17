> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`7,954` classes, `64,209` methods, `3` native libs)

# `com.xiaomi.bluetooth`

> **Category**: `miui_core` | **Partition**: `system_ext` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Bluetooth functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.xiaomi.bluetooth`
- **Application UID / AppID**: `1002`
- **Shared User Setting**: `SharedUserSetting{af21cd9 android.uid.bluetooth/1002}`
- **Installation Path**: `/system_ext/app/BluetoothExtension/BluetoothExtension.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `14` (`34`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE DEFAULT_TO_DEVICE_PROTECTED_STORAGE DIRECT_BOOT_AWARE PRIVILEGED SYSTEM_EXT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.xiaomi.mi_connect_service`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `2` | `Exported/Internal UI` |
| **Services** | `15` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `2` | `System Event Listeners` |
| **Content Providers** | `10` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.android.bluetooth.ble.DevicePickerActivity
- com.android.bluetooth.ble.app.broadcast.MiuiMultiConnectActivity
```

### Background & IPC Services
```
- .MiuiBluetoothPlatformService
- .mma.MiuiMMAService
- .peripheral.MiuiPeripheralConnectionService
- .peripheral.MiuiPeripheralConnectionServiceReal
- com.android.bluetooth.ble.BluetoothMiBleService
- com.android.bluetooth.ble.BluetoothUnlockService
- com.android.bluetooth.ble.app.MiBleDeviceManagerService
- com.android.bluetooth.ble.app.MiuiNearbyDialogService
- com.android.bluetooth.ble.app.MiuiNearbyService
- com.android.bluetooth.ble.app.MiuiNearbyServiceV2
- com.android.bluetooth.ble.app.broadcast.MiuiBleAdvertiseService
- com.android.bluetooth.ble.app.headset.BluetoothHeadsetService
- com.android.bluetooth.ble.app.headset.BluetoothSyncService
- com.android.bluetooth.ble.app.minearby.MiuiBluetoothParamsConfigService
- com.iqiyi.android.qigsaw.core.splitinstall.remote.SplitInstallService
```

### Broadcast Receivers
```
- com.android.bluetooth.ble.app.MiuiBleAppReceiver
- com.android.bluetooth.ble.app.headset.PushReceiver
```

### Content Providers
```
- androidx.core.content.FileProvider
- com.android.bluetooth.ble.app.BleSettingsProvider
- com.android.bluetooth.ble.app.WhiteListProvider
- com.android.bluetooth.ble.app.confignet.ConfigNetContentProvider
- com.android.bluetooth.ble.app.headset.HeadsetProvider
- com.android.bluetooth.ble.app.headset.miuibluetoothprovider.MiuiBluetoothContentProvider
- com.android.bluetooth.ble.app.mihome.MiHomeContentProvider
- com.liulishuo.okdownload.OkDownloadProvider
- com.miui.bugreport.logprovider.DumpLogProvider
- com.xiaomi.continuity.InitializationProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `miui.permission.BLE_IMMEDIATE_ALERT` | `signature|privileged` |
| `miui.permission.ACCESS_BLE_SETTINGS` | `dangerous` |
| `miui.permission.ADMIN_BLE_SETTINGS` | `signature|privileged` |
| `com.xiaomi.bluetooth.permission.MIPUSH_RECEIVE` | `signature|privileged` |
| `com.xiaomi.bluetooth.permission.MMA_STATUS_CHANGED` | `signature|privileged` |
| `com.xiaomi.bluetooth.permission.WIFI_ACCOUNT_AP` | `signature|privileged` |
| `com.xiaomi.bluetooth.permission.NEW_VERSION_PLUGIN_UPGRADE` | `signature|privileged` |
| `com.xiaomi.permission.RECEIVE_LYRA_PROCESS_COMPLETED` | `normal` |
| `com.xiaomi.permission.START_CAR_SERVICE` | `normal` |
| `com.android.bluetooth.ble.whitelistprovideraccess` | `signature|privileged` |

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk`, `/system/framework/org.apache.http.legacy.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.xiaomi.bluetooth
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.xiaomi.bluetooth
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system_ext/app/BluetoothExtension/BluetoothExtension.apk .` and decompile using `jadx -d out com.xiaomi.bluetooth.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.xiaomi.bluetooth` or shared UID `1002`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s bluetooth:V`
