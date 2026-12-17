> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`7,754` classes, `32,451` methods, `0` native libs)

# `com.google.android.healthconnect.controller`

> **Category**: `apex_modules` | **Partition**: `apex` | **Target SDK**: `35` | **Debloat Rating**: `CRITICAL_DO_NOT_REMOVE`

## 1. Overview

Updatable Android APEX mainline module providing modular Controller runtime components.

- **Package Identifier**: `com.google.android.healthconnect.controller`
- **Application UID / AppID**: `10253`
- **Installation Path**: `/apex/com.android.healthfitness/priv-app/HealthConnectControllerGoogle@351511060/HealthConnectControllerGoogle.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `15` (`35`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `35` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `8` | `Exported/Internal UI` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `2` | `System Event Listeners` |
| **Content Providers** | `2` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.android.healthconnect.controller.LegacySettingsEntryPoint
- com.android.healthconnect.controller.PermissionControllerEntryPoint
- com.android.healthconnect.controller.exportimport.ExportSetupActivity
- com.android.healthconnect.controller.exportimport.ImportFlowActivity
- com.android.healthconnect.controller.migration.MigrationActivity
- com.android.healthconnect.controller.navigation.TrampolineActivity
- com.android.healthconnect.controller.permissions.request.PermissionsActivity
- com.android.healthconnect.controller.route.RouteRequestActivity
```

### Broadcast Receivers
```
- androidx.profileinstaller.ProfileInstallReceiver
- com.android.healthconnect.controller.safetycenter.SafetySourceBroadcastReceiver
```

### Content Providers
```
- androidx.startup.InitializationProvider
- com.android.healthconnect.controller.searchindexables.HealthConnectSearchIndexablesProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `android.permission.health.READ_HEALTH_DATA_IN_BACKGROUND` | `dangerous` |
| `android.permission.health.READ_HEALTH_DATA_HISTORY` | `dangerous` |
| `android.permission.health.READ_ACTIVE_CALORIES_BURNED` | `dangerous` |
| `android.permission.health.READ_ACTIVITY_INTENSITY` | `dangerous` |
| `android.permission.health.READ_DISTANCE` | `dangerous` |
| `android.permission.health.READ_ELEVATION_GAINED` | `dangerous` |
| `android.permission.health.READ_EXERCISE` | `dangerous` |
| `android.permission.health.READ_EXERCISE_ROUTES` | `dangerous` |
| `android.permission.health.READ_EXERCISE_ROUTE` | `signature` |
| `android.permission.health.READ_FLOORS_CLIMBED` | `dangerous` |
| `android.permission.health.READ_STEPS` | `dangerous` |
| `android.permission.health.READ_TOTAL_CALORIES_BURNED` | `dangerous` |
| `android.permission.health.READ_VO2_MAX` | `dangerous` |
| `android.permission.health.READ_WHEELCHAIR_PUSHES` | `dangerous` |
| `android.permission.health.READ_POWER` | `dangerous` |
| `android.permission.health.READ_SPEED` | `dangerous` |
| `android.permission.health.READ_BASAL_METABOLIC_RATE` | `dangerous` |
| `android.permission.health.READ_BODY_FAT` | `dangerous` |
| `android.permission.health.READ_BODY_WATER_MASS` | `dangerous` |
| `android.permission.health.READ_BONE_MASS` | `dangerous` |
| *... and 80 more* | *...* |

### Granted Runtime Permissions
```
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_PHONE_STATE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.WRITE_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_UPGRADE_EXEMPT]
- enabledComponents:
- com.android.healthconnect.controller.LegacySettingsEntryPoint
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `org.apache.http.legacy`, `androidx.window.extensions`, `androidx.window.sidecar`, `wear-sdk`
- **Library File Dependencies**: `/system/framework/org.apache.http.legacy.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `CRITICAL_DO_NOT_REMOVE`
- **Impact Assessment**: Core APEX runtime module. Removal causes immediate bootloop.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.healthconnect.controller
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.healthconnect.controller
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /apex/com.android.healthfitness/priv-app/HealthConnectControllerGoogle@351511060/HealthConnectControllerGoogle.apk .` and decompile using `jadx -d out com.google.android.healthconnect.controller.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.healthconnect.controller` or shared UID `10253`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s controller:V`
