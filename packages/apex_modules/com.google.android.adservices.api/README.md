> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`8,993` classes, `56,793` methods, `0` native libs)

# `com.google.android.adservices.api`

> **Category**: `apex_modules` | **Partition**: `apex` | **Target SDK**: `35` | **Debloat Rating**: `CRITICAL_DO_NOT_REMOVE`

## 1. Overview

Updatable Android APEX mainline module providing modular Api runtime components.

- **Package Identifier**: `com.google.android.adservices.api`
- **Application UID / AppID**: `10250`
- **Installation Path**: `/apex/com.android.adservices/priv-app/AdServicesApkGoogle@351524100/AdServicesApkGoogle.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `15` (`35`)
- **SDK Compatibility**: Min SDK `33` / Target SDK `35` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `7` | `Exported/Internal UI` |
| **Services** | `9` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `2` | `System Event Listeners` |
| **Content Providers** | `4` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.android.adservices.ui.notifications.ConsentNotificationActivity
- com.android.adservices.ui.settings.activities.AdServicesSettingsMainActivity
- com.android.adservices.ui.settings.activities.AppsActivity
- com.android.adservices.ui.settings.activities.BlockedAppsActivity
- com.android.adservices.ui.settings.activities.BlockedTopicsActivity
- com.android.adservices.ui.settings.activities.MeasurementActivity
- com.android.adservices.ui.settings.activities.TopicsActivity
```

### Background & IPC Services
```
- com.android.adservices.adid.AdIdService
- com.android.adservices.adselection.AdSelectionService
- com.android.adservices.appsetid.AppSetIdService
- com.android.adservices.common.AdServicesCommonService
- com.android.adservices.customaudience.CustomAudienceService
- com.android.adservices.measurement.MeasurementService
- com.android.adservices.shell.AdServicesShellCommandService
- com.android.adservices.signals.ProtectedSignalsService
- com.android.adservices.topics.TopicsService
```

### Broadcast Receivers
```
- androidx.profileinstaller.ProfileInstallReceiver
- com.android.adservices.service.common.PackageChangedReceiver
```

### Content Providers
```
- androidx.startup.InitializationProvider
- com.android.adservices.service.common.AdServicesInternalProvider
- com.android.adservices.service.measurement.attribution.TriggerContentProvider
- com.android.adservices.service.measurement.registration.AsyncRegistrationContentProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `android.permission.ACCESS_ADSERVICES_TOPICS` | `normal` |
| `android.permission.ACCESS_ADSERVICES_ATTRIBUTION` | `normal` |
| `android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE` | `normal` |
| `android.permission.ACCESS_ADSERVICES_AD_SELECTION` | `normal` |
| `android.permission.ACCESS_ADSERVICES_PROTECTED_SIGNALS` | `normal` |
| `android.permission.ACCESS_ADSERVICES_AD_ID` | `normal` |
| `android.permission.ACCESS_PRIVILEGED_AD_ID` | `signature` |
| `android.permission.ACCESS_PRIVILEGED_APP_SET_ID` | `signature` |
| `android.permission.ACCESS_PRIVILEGED_ADSERVICES_COBALT_UPLOAD` | `signature` |
| `android.permission.MODIFY_ADSERVICES_STATE` | `signature|configurator` |
| `android.permission.ACCESS_ADSERVICES_STATE` | `signature|configurator` |
| `android.permission.ACCESS_ADSERVICES_MANAGER` | `signature` |
| `android.permission.UPDATE_PRIVILEGED_AD_ID` | `signature|configurator` |
| `com.android.adservices.api.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ GRANTED_BY_DEFAULT]
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `android.ext.adservices`, `androidx.window.extensions`, `androidx.window.sidecar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `CRITICAL_DO_NOT_REMOVE`
- **Impact Assessment**: Core APEX runtime module. Removal causes immediate bootloop.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.adservices.api
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.adservices.api
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /apex/com.android.adservices/priv-app/AdServicesApkGoogle@351524100/AdServicesApkGoogle.apk .` and decompile using `jadx -d out com.google.android.adservices.api.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.adservices.api` or shared UID `10250`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s api:V`
