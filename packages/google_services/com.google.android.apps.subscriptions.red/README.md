> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`20,152` classes, `132,802` methods, `2` native libs)

# `com.google.android.apps.subscriptions.red`

> **Category**: `google_services` | **Partition**: `data` | **Target SDK**: `37` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Red integration on Android 14.

- **Package Identifier**: `com.google.android.apps.subscriptions.red`
- **Application UID / AppID**: `10212`
- **Installation Path**: `/data/app/~~9e-XL0iLjk8F5niHf33uMQ==/com.google.android.apps.subscriptions.red-Xer-Ktta0dSiZZs2jC73-g==/base.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `1.338.1033710907` (`685214`)
- **SDK Compatibility**: Min SDK `32` / Target SDK `37` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE HAS_DOMAIN_URLS PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.android.vending, com.google.android.apps.docs, com.google.android.apps.messaging, com.google.android.apps.nbu.files, com.google.android.apps.photos, com.google.android.gm, com.google.android.gms, com.google.android.apps.chrome...`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `3` | `Exported/Internal UI` |
| **Services** | `4` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `16` | `System Event Listeners` |
| **Content Providers** | `1` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .LauncherActivity
- .deeplink.DeepLink
- .setup.SetupWizardActivity
```

### Background & IPC Services
```
- com.google.android.build.data.PropertiesServiceHolder
- com.google.android.libraries.notifications.platform.entrypoints.firebase.FirebaseMessagingServiceImpl
- com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService
- com.google.firebase.messaging.FirebaseMessagingService
```

### Broadcast Receivers
```
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
- com.google.android.libraries.appdoctor.AppDoctorReceiver
- com.google.android.libraries.internal.growth.growthkit.internal.debug.TestingToolsBroadcastReceiver
- com.google.android.libraries.notifications.entrypoints.blockstatechanged.BlockStateChangedReceiver
- com.google.android.libraries.notifications.platform.entrypoints.accountchanged.AccountChangedReceiver
- com.google.android.libraries.notifications.platform.entrypoints.localechanged.LocaleChangedReceiver
- com.google.android.libraries.notifications.platform.entrypoints.push.PushReceiver
- com.google.android.libraries.notifications.platform.entrypoints.restart.RestartReceiver
- com.google.android.libraries.notifications.platform.entrypoints.timezonechanged.TimezoneChangedReceiver
- com.google.android.libraries.notifications.platform.entrypoints.update.UpdateReceiver
- com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver
- com.google.android.libraries.phenotype.client.stable.PhenotypeUpdateBackgroundBroadcastReceiver
- com.google.apps.tiktok.account.data.device.DeviceAccountsChangedReceiver_Receiver
- com.google.apps.tiktok.experiments.phenotype.ConfigurationUpdatedReceiver_Receiver
... and 1 more receivers.
```

### Content Providers
```
- com.google.android.libraries.notifications.platform.media.GnpFileProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.google.android.apps.subscriptions.red.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- enabledComponents:
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.background.systemjob.SystemJobService
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `android.ext.adservices`, `androidx.window.extensions`, `androidx.window.sidecar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.apps.subscriptions.red
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.apps.subscriptions.red
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~9e-XL0iLjk8F5niHf33uMQ==/com.google.android.apps.subscriptions.red-Xer-Ktta0dSiZZs2jC73-g==/base.apk .` and decompile using `jadx -d out com.google.android.apps.subscriptions.red.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.apps.subscriptions.red` or shared UID `10212`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s red:V`
