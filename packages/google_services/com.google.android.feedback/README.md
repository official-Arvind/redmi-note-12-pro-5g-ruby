> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`54` classes, `743` methods, `0` native libs)

# `com.google.android.feedback`

> **Category**: `google_services` | **Partition**: `system_ext` | **Target SDK**: `33` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Feedback integration on Android 14.

- **Package Identifier**: `com.google.android.feedback`
- **Application UID / AppID**: `10222`
- **Installation Path**: `/system_ext/priv-app/GoogleFeedback/GoogleFeedback.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `14-10347885` (`34`)
- **SDK Compatibility**: Min SDK `23` / Target SDK `33` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVILEGED SYSTEM_EXT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `1` | `Exported/Internal UI` |
| **Services** | `1` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `0` | `None` |
| **Content Providers** | `0` | `None` |

### Key Activities
```
- .FeedbackActivity
```

### Background & IPC Services
```
- .BugReportService
```

## 4. Permissions Architecture

### Install Permissions
```
- com.google.android.providers.gsf.permission.READ_GSERVICES: granted=true
- android.permission.INTERNET: granted=true
- android.permission.PACKAGE_USAGE_STATS: granted=true
- android.permission.READ_PRIVILEGED_PHONE_STATE: granted=true
- android.permission.ACCESS_NETWORK_STATE: granted=true
- android.permission.READ_LOGS: granted=true
- android.permission.QUERY_ALL_PACKAGES: granted=true
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `org.apache.http.legacy`
- **Library File Dependencies**: `/system/framework/org.apache.http.legacy.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.feedback
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.feedback
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system_ext/priv-app/GoogleFeedback/GoogleFeedback.apk .` and decompile using `jadx -d out com.google.android.feedback.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.feedback` or shared UID `10222`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s feedback:V`
