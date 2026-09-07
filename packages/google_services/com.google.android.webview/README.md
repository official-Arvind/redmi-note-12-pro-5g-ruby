# `com.google.android.webview`

> **Category**: `google_services` | **Partition**: `data` | **Target SDK**: `36` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Webview integration on Android 14.

- **Package Identifier**: `com.google.android.webview`
- **Application UID / AppID**: `10201`
- **Installation Path**: `/data/app/~~kUEL_B3cdgqP1y71QL1leg==/com.google.android.webview-UMJbBiBbizIoSXwtVcZ4zQ==`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `151.0.7922.199` (`792219903`)
- **SDK Compatibility**: Min SDK `32` / Target SDK `36` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE ISOLATED_SPLIT_LOADING PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `2` | `Exported/Internal UI` |
| **Services** | `1` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `1` | `System Event Listeners` |
| **Content Providers** | `5` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- org.chromium.android_webview.devui.MainActivity
- org.chromium.android_webview.nonembedded.LicenseActivity
```

### Background & IPC Services
```
- com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService
```

### Broadcast Receivers
```
- com.android.webview.chromium.SafeModeAppDoctorReceiver
```

### Content Providers
```
- androidx.core.content.FileProvider
- org.chromium.android_webview.nonembedded.LicenseContentProvider
- org.chromium.android_webview.services.DeveloperModeContentProvider
- org.chromium.android_webview.services.SafeModeContentProvider
- org.chromium.android_webview.services.SafeModeVariationsSeedContentProvider
```

## 4. Permissions Architecture

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED]
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `android.test.base`, `androidx.window.extensions`, `android.ext.adservices`
- **Library File Dependencies**: `/system/framework/android.test.base.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.google.android.webview
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.google.android.webview
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /data/app/~~kUEL_B3cdgqP1y71QL1leg==/com.google.android.webview-UMJbBiBbizIoSXwtVcZ4zQ== .` and decompile using `jadx -d out com.google.android.webview.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.webview` or shared UID `10201`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s webview:V`
