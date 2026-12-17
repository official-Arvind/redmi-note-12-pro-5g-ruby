> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`178` classes, `1,170` methods, `0` native libs)

# `com.google.android.onetimeinitializer`

> **Category**: `google_services` | **Partition**: `product` | **Target SDK**: `34` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Onetimeinitializer integration on Android 14.

- **Package Identifier**: `com.google.android.onetimeinitializer`
- **Application UID / AppID**: `10132`
- **Installation Path**: `/product/priv-app/GoogleOneTimeInitializer/GoogleOneTimeInitializer.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `14-10347885` (`34`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`
- **Declared Queries (Android 11+ Package Visibility)**: `com.google.android.apps.enterprise.dmagent`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `2` | `System Event Listeners` |
| **Content Providers** | `1` | `IPC Data/Authority Endpoints` |

### Broadcast Receivers
```
- .OneTimeInitializerReceiver
- androidx.profileinstaller.ProfileInstallReceiver
```

### Content Providers
```
- androidx.startup.InitializationProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.google.android.onetimeinitializer.permission.ONE_TIME_INITIALIZED` | `signature` |
| `com.google.android.onetimeinitializer.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Install Permissions
```
- com.google.android.providers.gsf.permission.READ_GSERVICES: granted=true
- android.permission.CHANGE_COMPONENT_ENABLED_STATE: granted=true
- com.google.android.gms.permission.CHECKIN_NOW: granted=true
- android.permission.RECEIVE_BOOT_COMPLETED: granted=true
- com.google.android.onetimeinitializer.permission.ONE_TIME_INITIALIZED: granted=true
- com.google.android.onetimeinitializer.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION: granted=true
- android.permission.ACCESS_NETWORK_STATE: granted=true
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.onetimeinitializer
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.onetimeinitializer
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/priv-app/GoogleOneTimeInitializer/GoogleOneTimeInitializer.apk .` and decompile using `jadx -d out com.google.android.onetimeinitializer.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.onetimeinitializer` or shared UID `10132`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s onetimeinitializer:V`
