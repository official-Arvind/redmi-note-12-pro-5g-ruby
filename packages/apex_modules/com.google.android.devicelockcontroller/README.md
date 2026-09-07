# `com.google.android.devicelockcontroller`

> **Category**: `apex_modules` | **Partition**: `apex` | **Target SDK**: `35` | **Debloat Rating**: `CRITICAL_DO_NOT_REMOVE`

## 1. Overview

Updatable Android APEX mainline module providing modular Devicelockcontroller runtime components.

- **Package Identifier**: `com.google.android.devicelockcontroller`
- **Application UID / AppID**: `10252`
- **Installation Path**: `/apex/com.android.devicelock/priv-app/DeviceLockControllerGoogle@343201000/DeviceLockControllerGoogle.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `16` (`35`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `35` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `7` | `Exported/Internal UI` |
| **Services** | `4` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `14` | `System Event Listeners` |
| **Content Providers** | `1` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.android.devicelockcontroller.activities.DeviceFinancingDeferredProvisioningLandingActivity
- com.android.devicelockcontroller.activities.DeviceFinancingSecondaryUserLandingActivity
- com.android.devicelockcontroller.activities.DeviceLockSettingsActivity
- com.android.devicelockcontroller.activities.DeviceSubsidyDeferredProvisioningLandingActivity
- com.android.devicelockcontroller.activities.DeviceSubsidyProvisioningLandingActivity
- com.android.devicelockcontroller.activities.LandingActivity
- com.android.devicelockcontroller.activities.LockedHomeActivity
```

### Background & IPC Services
```
- com.android.devicelockcontroller.DeviceLockControllerService
- com.android.devicelockcontroller.services.DeviceLockFirebaseMessagingService
- com.android.devicelockcontroller.services.DeviceLockKeepAliveService
- com.google.firebase.messaging.FirebaseMessagingService
```

### Broadcast Receivers
```
- androidx.profileinstaller.ProfileInstallReceiver
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
- com.android.devicelockcontroller.receivers.CheckInBootCompletedReceiver
- com.android.devicelockcontroller.receivers.FinalizationBootCompletedReceiver
- com.android.devicelockcontroller.receivers.FirebaseInstanceIdReceiver
- com.android.devicelockcontroller.receivers.LockedBootCompletedReceiver
- com.android.devicelockcontroller.receivers.RecordBootTimestampReceiver
- com.android.devicelockcontroller.receivers.TimeChangedBroadcastReceiver
```

### Content Providers
```
- com.google.firebase.provider.FirebaseInitProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.google.android.devicelockcontroller.permission.C2D_MESSAGE` | `signature` |
| `com.android.devicelockcontroller.permission.MANAGE_DEVICE_LOCK_SERVICE_FROM_CONTROLLER` | `signature` |
| `com.android.devicelock.permission.RECEIVE_CLEAR_BROADCAST` | `signature` |
| `com.android.devicelock.permission.START_KIOSK_SETUP_ACTIVITY` | `signature` |
| `com.android.devicelockcontroller.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- disabledComponents:
- com.google.android.gms.measurement.AppMeasurementJobService
- com.google.android.gms.measurement.AppMeasurementService
- com.google.android.gms.measurement.AppMeasurementReceiver
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- enabledComponents:
- com.android.devicelockcontroller.receivers.FinalizationBootCompletedReceiver
- androidx.work.impl.background.systemjob.SystemJobService
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system/framework/org.apache.http.legacy.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `CRITICAL_DO_NOT_REMOVE`
- **Impact Assessment**: Core APEX runtime module. Removal causes immediate bootloop.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.google.android.devicelockcontroller
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.google.android.devicelockcontroller
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /apex/com.android.devicelock/priv-app/DeviceLockControllerGoogle@343201000/DeviceLockControllerGoogle.apk .` and decompile using `jadx -d out com.google.android.devicelockcontroller.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.devicelockcontroller` or shared UID `10252`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s devicelockcontroller:V`
