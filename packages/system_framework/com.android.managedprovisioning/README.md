> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`3,117` classes, `25,247` methods, `0` native libs)

# `com.android.managedprovisioning`

> **Category**: `system_framework` | **Partition**: `system` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Managedprovisioning support services.

- **Package Identifier**: `com.android.managedprovisioning`
- **Application UID / AppID**: `10098`
- **Installation Path**: `/system/priv-app/ManagedProvisioning/ManagedProvisioning.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `14` (`34`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `7` | `Exported/Internal UI` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `6` | `System Event Listeners` |
| **Content Providers** | `0` | `None` |

### Key Activities
```
- .PreProvisioningActivityAfterEncryption
- .PreProvisioningActivityViaTrustedApp
- .finalization.FinalizationForwarderActivity
- .networkconnection.EstablishNetworkConnectionActivity
- .preprovisioning.PostEncryptionActivity
- .preprovisioning.PreProvisioningActivity
- .preprovisioning.PreProvisioningActivityViaNfc
```

### Broadcast Receivers
```
- .BootReminder
- .ota.PreBootListener
- .provisioning.SilentDeviceOwnerProvisioningReceiver
- .provisioninglisteners.ManagedUserRemovalListener
- .provisioninglisteners.ProvisioningCompletedListener
- androidx.profileinstaller.ProfileInstallReceiver
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `android.permission.PROVISION_MANAGED_DEVICE_SILENTLY` | `signature|preinstalled` |
| `com.android.managedprovisioning.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ GRANTED_BY_DEFAULT]
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `androidx.window.extensions`, `androidx.window.sidecar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.android.managedprovisioning
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.android.managedprovisioning
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system/priv-app/ManagedProvisioning/ManagedProvisioning.apk .` and decompile using `jadx -d out com.android.managedprovisioning.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.managedprovisioning` or shared UID `10098`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s managedprovisioning:V`
