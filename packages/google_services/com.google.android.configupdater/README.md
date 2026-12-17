> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`1,009` classes, `5,726` methods, `0` native libs)

# `com.google.android.configupdater`

> **Category**: `google_services` | **Partition**: `product` | **Target SDK**: `33` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Configupdater integration on Android 14.

- **Package Identifier**: `com.google.android.configupdater`
- **Application UID / AppID**: `10129`
- **Installation Path**: `/product/priv-app/ConfigUpdater/ConfigUpdater.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `14-11896256` (`34`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `33` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `1` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `16` | `System Event Listeners` |
| **Content Providers** | `2` | `IPC Data/Authority Endpoints` |

### Background & IPC Services
```
- com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService
```

### Broadcast Receivers
```
- .ApnDb.ApnDbUpdateRequestReceiver
- .CTLogs.CTLogsUpdateRequestReceiver
- .CarrierId.CarrierIdUpdateRequestReceiver
- .CarrierProvisioningUrls.CarrierProvisioningUrlsUpdateRequestReceiver
- .CertPin.CertPinUpdateRequestReceiver
- .ConversationActions.ConversationActionsUpdateRequestReceiver
- .EmergencyNumberDb.EmergencyNumberDbUpdateRequestReceiver
- .IntentFirewall.IntentFirewallUpdateRequestReceiver
- .LangId.LangIdUpdateRequestReceiver
- .MainReceiver
- .NetworkWatchlist.NetworkWatchlistUpdateRequestReceiver
- .PhenotypeBroadcastReceiver
- .SmartSelection.SmartSelectionUpdateRequestReceiver
- .SmsShortCodes.SmsShortCodesUpdateRequestReceiver
- .TelephonyConfigUpdate.TelephonyConfigUpdateRequestReceiver
... and 1 more receivers.
```

### Content Providers
```
- androidx.core.content.FileProvider
- androidx.startup.InitializationProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `androidx.legacy.v4.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Install Permissions
```
- android.permission.DOWNLOAD_WITHOUT_NOTIFICATION: granted=true
- com.google.android.providers.gsf.permission.READ_GSERVICES: granted=true
- android.permission.RECEIVE_BOOT_COMPLETED: granted=true
- android.permission.INTERNET: granted=true
- android.permission.UPDATE_CONFIG: granted=true
- androidx.legacy.v4.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION: granted=false
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.configupdater
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.configupdater
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/priv-app/ConfigUpdater/ConfigUpdater.apk .` and decompile using `jadx -d out com.google.android.configupdater.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.configupdater` or shared UID `10129`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s configupdater:V`
