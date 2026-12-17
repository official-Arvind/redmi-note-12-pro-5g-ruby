> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`5,770` classes, `38,754` methods, `2` native libs)

# `com.google.android.as.oss`

> **Category**: `google_services` | **Partition**: `data` | **Target SDK**: `35` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Oss integration on Android 14.

- **Package Identifier**: `com.google.android.as.oss`
- **Application UID / AppID**: `10165`
- **Installation Path**: `/data/app/~~kUsUBfFPj4tSHEm8N3Hmjw==/com.google.android.as.oss-YMxoWekMTiYF4EDZl5iSyA==/base.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `1.0.release.717856639` (`87047`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `35` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.google.android.aicore, com.google.android.as, com.google.android.odad`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `3` | `Exported/Internal UI` |
| **Services** | `5` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `3` | `System Event Listeners` |
| **Content Providers** | `0` | `None` |

### Key Activities
```
- com.google.android.apps.miphone.astrea.networkusage.ui.user.NetworkUsageItemDetailsActivity
- com.google.android.apps.miphone.astrea.networkusage.ui.user.NetworkUsageLogActivity
- com.google.android.apps.miphone.astrea.settings.ui.PcsSettingsActivity
```

### Background & IPC Services
```
- com.google.android.apps.miphone.astrea.fl.brella.service.AstreaExampleStoreService
- com.google.android.apps.miphone.astrea.fl.brella.service.AstreaResultHandlingService
- com.google.android.build.data.PropertiesServiceHolder
- com.google.android.gms.learning.internal.training.InAppTrainingService
- com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService
```

### Broadcast Receivers
```
- com.google.android.apps.miphone.astrea.common.broadcastreceivers.BootCompletedBroadcastReceiver
- com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver
- com.google.android.libraries.phenotype.client.stable.PhenotypeUpdateBackgroundBroadcastReceiver
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.google.android.as.oss.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Install Permissions
```
- android.permission.RECEIVE_BOOT_COMPLETED: granted=true
- android.permission.READ_RESTRICTED_STATS: granted=true
- android.permission.INTERNET: granted=true
- android.permission.ACCESS_NETWORK_STATE: granted=true
- android.permission.MANAGE_VIRTUAL_MACHINE: granted=true
- android.permission.READ_DEVICE_CONFIG: granted=true
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `androidx.window.extensions`, `androidx.window.sidecar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.as.oss
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.as.oss
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~kUsUBfFPj4tSHEm8N3Hmjw==/com.google.android.as.oss-YMxoWekMTiYF4EDZl5iSyA==/base.apk .` and decompile using `jadx -d out com.google.android.as.oss.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.as.oss` or shared UID `10165`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s oss:V`
