> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`3,872` classes, `22,371` methods, `0` native libs)

# `com.xiaomi.finddevice`

> **Category**: `miui_core` | **Partition**: `system_ext` | **Target SDK**: `33` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Finddevice functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.xiaomi.finddevice`
- **Application UID / AppID**: `6110`
- **Shared User Setting**: `SharedUserSetting{3fd3cc2 android.uid.finddevice/6110}`
- **Installation Path**: `/system_ext/priv-app/FindDevice/FindDevice.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `20.0.1` (`2001`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `33` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE DIRECT_BOOT_AWARE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED SYSTEM_EXT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `5` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `16` | `System Event Listeners` |
| **Content Providers** | `9` | `IPC Data/Authority Endpoints` |

### Background & IPC Services
```
- .v2.push.FcmMessageReceiver
- .v2.service.SecurityDeviceCredentialService
- .v2.ui.FindDeviceKeyguardControlReceiver
- .v2.ui.FindDeviceNotificationReceiver
- com.google.firebase.messaging.FirebaseMessagingService
```

### Broadcast Receivers
```
- .v2.push.PushMessageReceiver
- .v2.receiver.AccountPostChangeReceiver
- .v2.receiver.BootCompletedReceiver
- .v2.receiver.FindDeviceLowBatteryReceiver
- .v2.receiver.FindDeviceTriggerLocateReceiver
- .v2.receiver.LastStatusChangedRelayReceiver
- .v2.receiver.PackageAddedRelayReceiver
- .v2.receiver.ProvisionCompletedRelayReceiver
- .v2.receiver.SIMActivateStatusChangedReceiver
- .v2.receiver.TelephonySIMRelayReceiver
- .v2.receiver.XSIMStateNotificationReceiver
- androidx.profileinstaller.ProfileInstallReceiver
- com.google.firebase.iid.FirebaseInstanceIdReceiver
- com.xiaomi.accountsdk.activate.ActivateStatusReceiver
- com.xiaomi.push.service.receivers.NetworkStatusReceiver
... and 1 more receivers.
```

### Content Providers
```
- .common.log.FindDeviceDumpFileProvider
- .v2.FindDeviceStatusManagerProvider
- .v2.devicecredential.CloudIdProvider
- .v2.fcsn.FcsnProvider
- .v2.provider.CloudControlConfigProvider
- .v2.provider.OfflineFindProvider
- androidx.startup.InitializationProvider
- com.google.firebase.provider.FirebaseInitProvider
- com.miui.bugreport.logprovider.DumpLogProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `miui.cloud.finddevice.AccessFindDevice` | `signature|privileged` |
| `miui.cloud.finddevice.ManageFindDevice` | `signature|privileged` |
| `miui.cloud.finddevice.ControlKeyguard` | `signature|privileged` |
| `miui.cloud.finddevice.Notification` | `signature|privileged` |
| `miui.cloud.finddevice.SysNotification` | `signature|privileged` |
| `miui.cloud.finddevice.RECEIVE_COMMAND` | `signature|privileged` |
| `miui.cloud.finddevice.SEND_COMMAND` | `signature|privileged` |
| `com.xiaomi.finddevice.permission.RECEIVE_STATIC_BROADCAST_RELAY` | `signature` |
| `com.xiaomi.finddevice.permission.SEND_STATIC_BROADCAST_RELAY` | `signature|privileged` |
| `com.xiaomi.finddevice.permission.MIPUSH_RECEIVE` | `signature` |
| `com.xiaomi.permission.fdpp` | `signature` |
| `com.xiaomi.permission.ACCESS_SECURITY_DEVICE_CREDENTIAL` | `signature|privileged` |
| `miui.cloud.securitypush.BIND_SECURITY_CONTEXT_MANAGER` | `signature|privileged` |
| `com.xiaomi.finddevice.SEND_FIND_DEVICE_LOCATE_BROADCAST` | `signature|privileged` |
| `com.xiaomi.service.X_PHONE_STATE_SERVICE` | `signature` |
| `com.xiaomi.finddevice.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

## 5. Shared Libraries & Native Linkage

- **Library File Dependencies**: `/system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk`, `/system_ext/framework/security-device-credential-sdk.jar`, `/system/framework/org.apache.http.legacy.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.xiaomi.finddevice
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.xiaomi.finddevice
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system_ext/priv-app/FindDevice/FindDevice.apk .` and decompile using `jadx -d out com.xiaomi.finddevice.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.xiaomi.finddevice` or shared UID `6110`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s finddevice:V`
