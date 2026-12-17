> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`2,092` classes, `12,077` methods, `0` native libs)

# `com.google.android.partnersetup`

> **Category**: `google_services` | **Partition**: `data` | **Target SDK**: `36` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Partnersetup integration on Android 14.

- **Package Identifier**: `com.google.android.partnersetup`
- **Application UID / AppID**: `10133`
- **Installation Path**: `/data/app/~~3zUuJE5GrjeG1VgfHxKDjw==/com.google.android.partnersetup-1Kxvh-cgyIPx-1wX1vUOag==/base.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `100.966231907` (`17309`)
- **SDK Compatibility**: Min SDK `32` / Target SDK `36` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `2` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `9` | `System Event Listeners` |
| **Content Providers** | `2` | `IPC Data/Authority Endpoints` |

### Background & IPC Services
```
- com.google.android.build.data.PropertiesServiceHolder
- com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService
```

### Broadcast Receivers
```
- .BootReceiver
- .GservicesChangedReceiver
- .PhenotypeBroadcastReceiver
- .PhoneStateReceiver
- .RlzPingBroadcastReceiver
- .UpdateIntentReceiver
- com.google.android.libraries.appdoctor.AppDoctorReceiver
- com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver
- com.google.android.libraries.phenotype.client.stable.PhenotypeUpdateBackgroundBroadcastReceiver
```

### Content Providers
```
- .RlzAppProvider
- .RlzProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.google.android.partnersetup.permission.UPDATE_CLIENT_ID` | `signature|privileged` |
| `com.google.android.partnersetup.permission.ACCESS_PROVIDER` | `signature` |
| `com.google.android.partnersetup.permission.WRITE_APP_PROVIDER` | `signature|privileged` |
| `com.google.android.partnersetup.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Install Permissions
```
- com.google.android.providers.gsf.permission.READ_GSERVICES: granted=true
- android.permission.CHANGE_COMPONENT_ENABLED_STATE: granted=true
- com.google.android.providers.gsf.permission.WRITE_GSERVICES: granted=true
- android.permission.RECEIVE_BOOT_COMPLETED: granted=true
- com.google.android.providers.settings.permission.READ_GSETTINGS: granted=true
- android.permission.INTERNET: granted=true
- android.permission.GET_PACKAGE_SIZE: granted=true
- android.permission.READ_PRIVILEGED_PHONE_STATE: granted=true
- com.google.android.providers.settings.permission.WRITE_GSETTINGS: granted=true
- android.permission.ACCESS_NETWORK_STATE: granted=true
- android.permission.CHANGE_CONFIGURATION: granted=true
- android.permission.ACCESS_WIFI_STATE: granted=true
- android.permission.QUERY_ALL_PACKAGES: granted=true
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `org.apache.http.legacy`
- **Library File Dependencies**: `/system/framework/org.apache.http.legacy.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.partnersetup
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.partnersetup
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~3zUuJE5GrjeG1VgfHxKDjw==/com.google.android.partnersetup-1Kxvh-cgyIPx-1wX1vUOag==/base.apk .` and decompile using `jadx -d out com.google.android.partnersetup.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.partnersetup` or shared UID `10133`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s partnersetup:V`
