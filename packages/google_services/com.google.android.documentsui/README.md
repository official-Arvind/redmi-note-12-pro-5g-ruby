# `com.google.android.documentsui`

> **Category**: `google_services` | **Partition**: `data` | **Target SDK**: `37` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Documentsui integration on Android 14.

- **Package Identifier**: `com.google.android.documentsui`
- **Application UID / AppID**: `10096`
- **Installation Path**: `/data/app/~~jmTbcn3m00xnauUV1GDTxQ==/com.google.android.documentsui-ucRt_dyu1SDhfX3CqBC3pQ==`
- **Primary CPU Architecture**: `null`
- **Version String**: `17` (`372733480`)
- **SDK Compatibility**: Min SDK `31` / Target SDK `37` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP KILL_AFTER_RESTORE ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `7` | `Exported/Internal UI` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `5` | `System Event Listeners` |
| **Content Providers** | `3` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.android.documentsui.LauncherActivity
- com.android.documentsui.ScopedAccessActivity
- com.android.documentsui.ViewDownloadsActivity
- com.android.documentsui.ViewTrashActivity
- com.android.documentsui.files.FilesActivity
- com.android.documentsui.picker.PickActivity
- com.android.documentsui.picker.TrampolineActivity
```

### Broadcast Receivers
```
- androidx.profileinstaller.ProfileInstallReceiver
- com.android.documentsui.PackageReceiver
- com.android.documentsui.PackageReplacedReceiver
- com.android.documentsui.PreBootReceiver
- com.android.documentsui.roots.BootReceiver
```

### Content Providers
```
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
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|GRANTED_BY_ROLE]
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.google.android.documentsui
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.google.android.documentsui
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /data/app/~~jmTbcn3m00xnauUV1GDTxQ==/com.google.android.documentsui-ucRt_dyu1SDhfX3CqBC3pQ== .` and decompile using `jadx -d out com.google.android.documentsui.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.documentsui` or shared UID `10096`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s documentsui:V`
