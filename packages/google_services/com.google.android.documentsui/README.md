> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`3,622` classes, `29,872` methods, `0` native libs)

# `com.google.android.documentsui`

> **Category**: `google_services` | **Partition**: `system` | **Target SDK**: `35` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Documentsui integration on Android 14.

- **Package Identifier**: `com.google.android.documentsui`
- **Application UID / AppID**: `10094`
- **Installation Path**: `/system/priv-app/DocumentsUIGoogle/DocumentsUIGoogle.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `15` (`351513080`)
- **SDK Compatibility**: Min SDK `29` / Target SDK `35` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP KILL_AFTER_RESTORE ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `5` | `Exported/Internal UI` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `4` | `System Event Listeners` |
| **Content Providers** | `4` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.android.documentsui.LauncherActivity
- com.android.documentsui.ScopedAccessActivity
- com.android.documentsui.ViewDownloadsActivity
- com.android.documentsui.files.FilesActivity
- com.android.documentsui.picker.PickActivity
```

### Broadcast Receivers
```
- androidx.profileinstaller.ProfileInstallReceiver
- com.android.documentsui.PackageReceiver
- com.android.documentsui.PreBootReceiver
- com.android.documentsui.roots.BootReceiver
```

### Content Providers
```
- androidx.startup.InitializationProvider
- com.android.documentsui.archives.ArchivesProvider
- com.android.documentsui.picker.LastAccessedProvider
- com.android.documentsui.picker.PickCountRecordProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.google.android.documentsui.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ USER_SENSITIVE_WHEN_GRANTED|GRANTED_BY_ROLE]
- disabledComponents:
- com.android.documentsui.LauncherActivity
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.documentsui
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.documentsui
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system/priv-app/DocumentsUIGoogle/DocumentsUIGoogle.apk .` and decompile using `jadx -d out com.google.android.documentsui.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.documentsui` or shared UID `10094`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s documentsui:V`
