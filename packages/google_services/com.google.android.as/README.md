> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`8,643` classes, `49,701` methods, `14` native libs)

# `com.google.android.as`

> **Category**: `google_services` | **Partition**: `data` | **Target SDK**: `34` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting As integration on Android 14.

- **Package Identifier**: `com.google.android.as`
- **Application UID / AppID**: `10152`
- **Installation Path**: `/data/app/~~-PdVV1qIG0qm-J0DTe_I2w==/com.google.android.as-Am2jLuUOt-z8Yr9pjFJZhA==/base.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `U.42.playstore.oemminimal.718292094` (`10860952`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `5` | `Exported/Internal UI` |
| **Services** | `7` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `9` | `System Event Listeners` |
| **Content Providers** | `1` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.google.android.apps.miphone.aiai.settings.ui.quicksettings.QuickSettingsTileDispatchActivity
- com.google.android.apps.miphone.aiai.settings.ui.user.AsiSettingsActivity
- com.google.android.apps.miphone.aiai.settings.ui.user.UserSettingsActivity
- com.google.android.apps.miphone.aiai.speech.languagepacks.settings.ui.SettingsActivity
- com.google.android.libraries.strictmode.penalties.notification.FullStackTraceActivity
```

### Background & IPC Services
```
- com.google.android.apps.miphone.aiai.app.AiAiAugmentedAutofillService
- com.google.android.apps.miphone.aiai.app.AiAiContentCaptureService
- com.google.android.apps.miphone.aiai.app.AiAiSpeechRecognitionService
- com.google.android.apps.miphone.aiai.common.notification.service.AiAiNotificationListenerService
- com.google.android.apps.miphone.aiai.textclassifier.service.QAiaiTextClassifierService
- com.google.android.build.data.PropertiesServiceHolder
- com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService
```

### Broadcast Receivers
```
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
- com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver
- com.google.android.libraries.phenotype.client.stable.PhenotypeUpdateBackgroundBroadcastReceiver
```

### Content Providers
```
- androidx.startup.InitializationProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.google.android.as.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ USER_SENSITIVE_WHEN_GRANTED|GRANTED_BY_ROLE]
- android.permission.ACCESS_COARSE_LOCATION: granted=true, flags=[ GRANTED_BY_DEFAULT]
- android.permission.RECORD_AUDIO: granted=true, flags=[ GRANTED_BY_DEFAULT]
- android.permission.ACCESS_BACKGROUND_LOCATION: granted=true, flags=[ GRANTED_BY_DEFAULT|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- enabledComponents:
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.background.systemjob.SystemJobService
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `androidx.window.extensions`, `androidx.window.sidecar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.as
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.as
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~-PdVV1qIG0qm-J0DTe_I2w==/com.google.android.as-Am2jLuUOt-z8Yr9pjFJZhA==/base.apk .` and decompile using `jadx -d out com.google.android.as.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.as` or shared UID `10152`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s as:V`
