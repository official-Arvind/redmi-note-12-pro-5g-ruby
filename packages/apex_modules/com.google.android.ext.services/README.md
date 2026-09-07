# `com.google.android.ext.services`

> **Category**: `apex_modules` | **Partition**: `apex` | **Target SDK**: `37` | **Debloat Rating**: `CRITICAL_DO_NOT_REMOVE`

## 1. Overview

Updatable Android APEX mainline module providing modular Services runtime components.

- **Package Identifier**: `com.google.android.ext.services`
- **Application UID / AppID**: `10256`
- **Installation Path**: `/apex/com.android.extservices/priv-app/GoogleExtServices@372733400/GoogleExtServices.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `aml_372733400` (`372733400`)
- **SDK Compatibility**: Min SDK `31` / Target SDK `37` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `8` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `5` | `System Event Listeners` |
| **Content Providers** | `0` | `None` |

### Background & IPC Services
```
- android.ext.services.autofill.AutofillFieldClassificationServiceImpl
- android.ext.services.autofill.InlineSuggestionRenderServiceImpl
- android.ext.services.displayhash.DisplayHashingServiceImpl
- android.ext.services.notification.Assistant
- android.ext.services.resolver.LRResolverRankerService
- android.ext.services.storage.CacheQuotaServiceImpl
- android.ext.services.watchdog.ExplicitHealthCheckServiceImpl
- com.android.textclassifier.DefaultTextClassifierService
```

### Broadcast Receivers
```
- android.ext.services.common.AdServicesFilesCleanupBootCompleteReceiver
- android.ext.services.smsretriever.BootReceiver
- androidx.profileinstaller.ProfileInstallReceiver
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `android.ext.services.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.ACCESS_COARSE_LOCATION: granted=true, flags=[ GRANTED_BY_DEFAULT]
- disabledComponents:
- android.ext.services.common.AdServicesFilesCleanupBootCompleteReceiver
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `CRITICAL_DO_NOT_REMOVE`
- **Impact Assessment**: Core APEX runtime module. Removal causes immediate bootloop.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.google.android.ext.services
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.google.android.ext.services
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /apex/com.android.extservices/priv-app/GoogleExtServices@372733400/GoogleExtServices.apk .` and decompile using `jadx -d out com.google.android.ext.services.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.ext.services` or shared UID `10256`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s services:V`
