> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`17,503` classes, `106,754` methods, `8` native libs)

# `com.xiaomi.mi_connect_service`

> **Category**: `miui_core` | **Partition**: `data` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Mi Connect Service functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.xiaomi.mi_connect_service`
- **Application UID / AppID**: `1000`
- **Shared User Setting**: `SharedUserSetting{983d5fb android.uid.system/1000}`
- **Installation Path**: `/data/app/~~BA5XIKm7TVFzvcttDBuHdw==/com.xiaomi.mi_connect_service-uEZCZnM2YzltbnlOaDoQOg==/base.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `4.2.215.10` (`4002215`)
- **SDK Compatibility**: Min SDK `28` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `1` | `Exported/Internal UI` |
| **Services** | `7` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `2` | `System Event Listeners` |
| **Content Providers** | `7` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .nfc.NfcFieldOnPublisher
```

### Background & IPC Services
```
- .MiConnectService
- com.google.firebase.messaging.FirebaseMessagingService
- com.wrapper.nfc.NfcRcvService
- com.xiaomi.continuity.networking.service.NetworkingService
- com.xiaomi.continuity.proxy.ProxyServiceManagerService
- com.xiaomi.dm.service.FcmService
- com.xiaomi.wearable.core.MiWearCoreService
```

### Broadcast Receivers
```
- com.google.firebase.iid.FirebaseInstanceIdReceiver
- com.xiaomi.continuity.BootReceiver
```

### Content Providers
```
- androidx.startup.InitializationProvider
- com.godeye.androidgodeye.engine.GodEyeInitContentProvider
- com.google.firebase.provider.FirebaseInitProvider
- com.miui.bugreport.logprovider.DumpLogProvider
- com.xiaomi.continuity.startup.InitializationProvider
- com.xiaomi.dist.connstatus.provider.ConnStatusProvider
- com.xiaomi.resourcemanager.lock.runtime.lock.LockContentProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.xiaomi.mi_connect_service.permission.RECEIVE_ENDPOINT` | `normal` |
| `com.xiaomi.mi_connect_service.permission.RECEIVE_NFC_NOTIFICATION` | `normal` |
| `com.xiaomi.permission.STATIC_BIND_SERVICE_BASED_ON_IDM` | `signature|privileged` |
| `com.xiaomi.permission.BIND_CONTINUITY_SERVICE` | `normal` |
| `com.xiaomi.permission.BIND_CONTINUITY_SERVICE_INTERNAL` | `signature|privileged` |
| `com.xiaomi.permission.BIND_CONTINUITY_LISTENER_SERVICE` | `signature|privileged` |
| `com.xiaomi.dist.permission.WRITE_CONN_STATUS` | `signature|privileged` |
| `com.xiaomi.dist.permission.PACKAGE_CHANGE_LISTENER` | `signature|privileged` |
| `com.xiaomi.mi_connect_service.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `android.test.runner`, `android.test.base`, `android.test.mock`, `com.nxp.uwb`, `com.xiaomi.nfc`, `com.xiaomi.hardware.camera.companion-V1`
- **Library File Dependencies**: `/system/framework/android.test.runner.jar`, `/system/framework/android.test.base.jar`, `/system/framework/android.test.mock.jar`, `/system/framework/com.xiaomi.nfc.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.xiaomi.mi_connect_service
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.xiaomi.mi_connect_service
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~BA5XIKm7TVFzvcttDBuHdw==/com.xiaomi.mi_connect_service-uEZCZnM2YzltbnlOaDoQOg==/base.apk .` and decompile using `jadx -d out com.xiaomi.mi_connect_service.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.xiaomi.mi_connect_service` or shared UID `1000`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s mi_connect_service:V`
