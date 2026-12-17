> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`10,815` classes, `74,969` methods, `0` native libs)

# `com.google.android.permissioncontroller`

> **Category**: `apex_modules` | **Partition**: `apex` | **Target SDK**: `35` | **Debloat Rating**: `CRITICAL_DO_NOT_REMOVE`

## 1. Overview

Updatable Android APEX mainline module providing modular Permissioncontroller runtime components.

- **Package Identifier**: `com.google.android.permissioncontroller`
- **Application UID / AppID**: `10262`
- **Installation Path**: `/apex/com.android.permission/priv-app/GooglePermissionController@351512100/GooglePermissionController.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `aml_per_351512100` (`351512100`)
- **SDK Compatibility**: Min SDK `30` / Target SDK `35` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE DEFAULT_TO_DEVICE_PROTECTED_STORAGE DIRECT_BOOT_AWARE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `17` | `Exported/Internal UI` |
| **Services** | `4` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `16` | `System Event Listeners` |
| **Content Providers** | `6` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.android.permissioncontroller.ecm.EnhancedConfirmationDialogActivity
- com.android.permissioncontroller.permission.ui.GrantPermissionsActivity
- com.android.permissioncontroller.permission.ui.ManagePermissionsActivity
- com.android.permissioncontroller.permission.ui.ManagePermissionsActivityAlias
- com.android.permissioncontroller.permission.ui.ManagePermissionsActivityTrampoline
- com.android.permissioncontroller.permission.ui.ReviewAccessibilityServicesActivity
- com.android.permissioncontroller.permission.ui.ReviewOngoingUsageActivity
- com.android.permissioncontroller.permission.ui.ReviewPermissionsActivity
- com.android.permissioncontroller.role.ui.DefaultAppActivity
- com.android.permissioncontroller.role.ui.DefaultAppListActivity
- com.android.permissioncontroller.role.ui.HomeSettingsActivity
- com.android.permissioncontroller.role.ui.RequestRoleActivity
- com.android.permissioncontroller.role.ui.RoleSearchTrampolineActivity
- com.android.permissioncontroller.role.ui.SpecialAppAccessListActivity
- com.android.permissioncontroller.role.ui.v35.ChangeDefaultCardEmulationActivity
... and 2 more activities.
```

### Background & IPC Services
```
- com.android.permissioncontroller.permission.service.PermissionControllerServiceImpl
- com.android.permissioncontroller.permission.service.RuntimePermissionPresenterServiceLegacyImpl
- com.android.permissioncontroller.permission.service.v33.SafetyCenterQsTileService
- com.android.role.controller.service.RoleControllerServiceImpl
```

### Broadcast Receivers
```
- androidx.profileinstaller.ProfileInstallReceiver
- com.android.permissioncontroller.hibernation.HibernationBroadcastReceiver
- com.android.permissioncontroller.incident.ConfirmationReceiver
- com.android.permissioncontroller.permission.service.LocationAccessCheck$PackageResetHandler
- com.android.permissioncontroller.permission.service.LocationAccessCheck$SetupPeriodicBackgroundLocationAccessCheck
- com.android.permissioncontroller.permission.service.PermissionStorageTimeChangeReceiver
- com.android.permissioncontroller.permission.service.PersistedStoragePackageUninstalledReceiver
- com.android.permissioncontroller.permission.service.v34.SafetyLabelChangesJobService$Receiver
- com.android.permissioncontroller.privacysources.AccessibilityOnBootReceiver
- com.android.permissioncontroller.privacysources.AccessibilityPackageResetHandler
- com.android.permissioncontroller.privacysources.NotificationListenerPackageResetHandler
- com.android.permissioncontroller.privacysources.SafetyCenterReceiver
- com.android.permissioncontroller.privacysources.SetupPeriodicNotificationListenerCheck
- com.android.permissioncontroller.role.service.ClearUserDeniedReceiver
- com.android.permissioncontroller.safetycenter.service.SafetyCenterBackgroundRefreshJobService$SetupSafetyCenterBackgroundRefreshReceiver
... and 1 more receivers.
```

### Content Providers
```
- androidx.startup.InitializationProvider
- com.android.car.ui.core.CarUiInstaller
- com.android.car.ui.core.SearchResultsProvider
- com.android.permissioncontroller.permission.service.PermissionSearchIndexablesProvider
- com.android.permissioncontroller.role.service.RoleSearchIndexablesProvider
- com.android.permissioncontroller.safetycenter.service.SafetyCenterSearchIndexablesProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.android.permissioncontroller.permission.MANAGE_ROLES_FROM_CONTROLLER` | `signature` |
| `com.android.permissioncontroller.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ SYSTEM_FIXED|GRANTED_BY_DEFAULT]
- disabledComponents:
- com.android.permissioncontroller.role.ui.SpecialAppAccessListActivity
- com.android.permissioncontroller.permission.service.v33.SafetyCenterQsTileService
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `org.apache.http.legacy`, `androidx.window.extensions`, `androidx.window.sidecar`, `wear-sdk`
- **Library File Dependencies**: `/system/framework/org.apache.http.legacy.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `CRITICAL_DO_NOT_REMOVE`
- **Impact Assessment**: Core APEX runtime module. Removal causes immediate bootloop.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.permissioncontroller
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.permissioncontroller
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /apex/com.android.permission/priv-app/GooglePermissionController@351512100/GooglePermissionController.apk .` and decompile using `jadx -d out com.google.android.permissioncontroller.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.permissioncontroller` or shared UID `10262`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s permissioncontroller:V`
