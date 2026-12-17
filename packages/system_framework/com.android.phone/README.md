> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`7,265` classes, `58,687` methods, `1` native libs)

# `com.android.phone`

> **Category**: `system_framework` | **Partition**: `system` | **Target SDK**: `34` | **Debloat Rating**: `CRITICAL_DO_NOT_REMOVE`

## 1. Overview

Android 14 / HyperOS core framework package providing Phone support services.

- **Package Identifier**: `com.android.phone`
- **Application UID / AppID**: `1001`
- **Shared User Setting**: `SharedUserSetting{7a094f6 android.uid.phone/1001}`
- **Installation Path**: `/system/priv-app/MtkTeleService/MtkTeleService.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `14` (`34`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE PERSISTENT ALLOW_CLEAR_USER_DATA ALLOW_BACKUP KILL_AFTER_RESTORE ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE DEFAULT_TO_DEVICE_PROTECTED_STORAGE DIRECT_BOOT_AWARE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.xiaomi.mi_connect_service, com.miui.audiomonitor`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `48` | `Exported/Internal UI` |
| **Services** | `14` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `6` | `System Event Listeners` |
| **Content Providers** | `7` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .CallFeaturesSetting
- .CallForwardType
- .CdmaCallForwardOptions
- .CdmaCallOptions
- .ChangeIccPinScreen
- .EmergencyCallbackModeExitDialog
- .EmergencyDialer
- .EnableIccPinScreen
- .GsmUmtsAdditionalCallOptions
- .GsmUmtsCallBarringOptions
- .GsmUmtsCallForwardOptions
- .GsmUmtsCallOptions
- .NRDisplayActivity
- .NetworkSelectSettingActivity
- .SatDisplayActivity
... and 33 more activities.
```

### Background & IPC Services
```
- .DataLowLatencyServiceEnhanced
- .LowLatencyAidlService
- .ModemSmartEngineService
- .TelephonyDebugService
- .dcservice.MiDcService
- .otasp.OtaspActivationService
- .settings.cloudbackup.PhoneSettingsCloudBackupService
- com.android.internal.telephony.CellularNetworkService
- com.android.internal.telephony.data.CellularDataService
- com.android.services.telephony.TelephonyConnectionService
- com.android.services.telephony.relay.phonecall.RelayConnectionService
- com.mediatek.internal.telephony.IWlanNetworkService
- com.mediatek.internal.telephony.data.IwlanDataService
- com.mediatek.internal.telephony.data.MtkQualifiedNetworksService
```

### Broadcast Receivers
```
- .ResetRadioReceiver
- .SimUnLockReceiver
- .otasp.OtaspSimStateReceiver
- .vvm.VvmSimStateTracker
- .vvm.VvmSmsReceiver
- androidx.profileinstaller.ProfileInstallReceiver
```

### Content Providers
```
- .IccProvider
- .ServiceStateProvider
- .SimPhonebookProvider
- .settings.search.provider.PhoneStatusSearchProvider
- androidx.startup.InitializationProvider
- com.android.ims.rcs.uce.eab.EabProvider
- com.xiaomi.continuity.InitializationProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.android.phone.permission.ACCESS_LAST_KNOWN_CELL_ID` | `signature` |
| `miui.permission.RESET_RADIO` | `signature|privileged` |
| `com.newcall.permission.BIND_DC_SERVICE` | `normal` |
| `com.android.phone.permission.ACCESS_RELAY_SERVICE` | `signature|privileged` |
| `miui.modemsmart.permission.ACCESS_MSE` | `dangerous` |
| `com.android.phone.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `org.apache.http.legacy`, `com.miui.core`, `micloud-sdk`, `gson.jar`, `MiuiSettingsSearchLib.jar`, `com.miui.system`, `datachannellib`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system/framework/org.apache.http.legacy.jar`, `/system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk`, `/system_ext/framework/gson.jar`, `/system_ext/framework/MiuiSettingsSearchLib.jar`, `/system_ext/app/miuisystem/miuisystem.apk`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `CRITICAL_DO_NOT_REMOVE`
- **Impact Assessment**: Core Android OS component. Device will fail to boot or SystemUI will continually crash.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.android.phone
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.android.phone
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system/priv-app/MtkTeleService/MtkTeleService.apk .` and decompile using `jadx -d out com.android.phone.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.phone` or shared UID `1001`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s phone:V`
