> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`1,243` classes, `10,680` methods, `0` native libs)

# `com.google.android.packageinstaller`

> **Category**: `google_services` | **Partition**: `system` | **Target SDK**: `34` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Packageinstaller integration on Android 14.

- **Package Identifier**: `com.google.android.packageinstaller`
- **Application UID / AppID**: `10093`
- **Installation Path**: `/system/priv-app/GooglePackageInstaller/GooglePackageInstaller.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `14-12909335` (`34`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE DEFAULT_TO_DEVICE_PROTECTED_STORAGE DIRECT_BOOT_AWARE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `2` | `Exported/Internal UI` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `4` | `System Event Listeners` |
| **Content Providers** | `3` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.android.packageinstaller.InstallStart
- com.android.packageinstaller.UninstallerActivity
```

### Broadcast Receivers
```
- com.android.packageinstaller.InstallEventReceiver
- com.android.packageinstaller.PackageInstalledReceiver
- com.android.packageinstaller.TemporaryFileManager
- com.android.packageinstaller.UninstallEventReceiver
```

### Content Providers
```
- androidx.startup.InitializationProvider
- com.android.packageinstaller.InstallStart
- com.android.packageinstaller.wear.WearPackageIconProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.android.packageinstaller.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ SYSTEM_FIXED|GRANTED_BY_DEFAULT]
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.packageinstaller
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.packageinstaller
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system/priv-app/GooglePackageInstaller/GooglePackageInstaller.apk .` and decompile using `jadx -d out com.google.android.packageinstaller.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.packageinstaller` or shared UID `10093`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s packageinstaller:V`
