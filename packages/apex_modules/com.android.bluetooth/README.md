> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`4,182` classes, `40,352` methods, `0` native libs)

# `com.android.bluetooth`

> **Category**: `apex_modules` | **Partition**: `apex` | **Target SDK**: `34` | **Debloat Rating**: `CRITICAL_DO_NOT_REMOVE`

## 1. Overview

Updatable Android APEX mainline module providing modular Bluetooth runtime components.

- **Package Identifier**: `com.android.bluetooth`
- **Application UID / AppID**: `1002`
- **Shared User Setting**: `SharedUserSetting{af21cd9 android.uid.bluetooth/1002}`
- **Installation Path**: `/apex/com.android.btservices/app/Bluetooth@UP1A.231005.007/Bluetooth.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `14` (`34`)
- **SDK Compatibility**: Min SDK `33` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE DEFAULT_TO_DEVICE_PROTECTED_STORAGE DIRECT_BOOT_AWARE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.xiaomi.smarthome`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `5` | `Exported/Internal UI` |
| **Services** | `31` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `2` | `System Event Listeners` |
| **Content Providers** | `5` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .BluetoothPrefs
- .MiuiFlipBudsProActivity
- .opp.BluetoothOppLauncherActivity
- .opp.MiuiBluetoothOppTransferHistory
- .util.BtInfoActivity
```

### Background & IPC Services
```
- .a2dp.A2dpService
- .a2dpsink.A2dpSinkService
- .avrcp.AvrcpTargetService
- .avrcpcontroller.AvrcpControllerService
- .avrcpcontroller.BluetoothMediaBrowserService
- .bas.BatteryService
- .bass_client.BassClientService
- .btservice.AdapterService
- .csip.CsipSetCoordinatorService
- .gatt.GattService
- .hap.HapClientService
- .hearingaid.HearingAidService
- .hfp.HeadsetService
- .hfpclient.HeadsetClientService
- .hfpclient.HfpClientConnectionService
... and 16 more services.
```

### Broadcast Receivers
```
- .opp.BluetoothOppHandoverReceiver
- .opp.BluetoothOppReceiver
```

### Content Providers
```
- .avrcpcontroller.AvrcpCoverArtProvider
- .btservice.BluetoothDeviceTypeProvider
- .map.MmsFileProvider
- .opp.BluetoothOppProvider
- .provider.BTDeviceInfoContentProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `android.permission.ACCESS_BLUETOOTH_SHARE` | `signature|privileged` |
| `com.android.permission.ALLOWLIST_BLUETOOTH_DEVICE` | `signature|privileged` |
| `com.mediatek.bluetooth.START` | `normal` |
| `com.android.permission.HANDOVER_STATUS` | `signature` |
| `miui.permission.READ_BLUETOOTH_DEVICE_INFO` | `signature|privileged` |
| `com.tencent.bluetooth.permissions.SHORTCUT_ACTION` | `normal` |
| `com.android.bluetooth.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `CRITICAL_DO_NOT_REMOVE`
- **Impact Assessment**: Core APEX runtime module. Removal causes immediate bootloop.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.android.bluetooth
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.android.bluetooth
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /apex/com.android.btservices/app/Bluetooth@UP1A.231005.007/Bluetooth.apk .` and decompile using `jadx -d out com.android.bluetooth.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.bluetooth` or shared UID `1002`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s bluetooth:V`
