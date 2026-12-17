> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`130` classes, `1,061` methods, `0` native libs)

# `com.android.certinstaller`

> **Category**: `system_framework` | **Partition**: `system` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Certinstaller support services.

- **Package Identifier**: `com.android.certinstaller`
- **Application UID / AppID**: `10111`
- **Installation Path**: `/system/app/CertInstaller/CertInstaller.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `14` (`34`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `2` | `Exported/Internal UI` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `0` | `None` |
| **Content Providers** | `0` | `None` |

### Key Activities
```
- .CertInstallerMain
- .InstallCertAsUser
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.android.certinstaller.INSTALL_AS_USER` | `signature` |

### Install Permissions
```
- android.permission.ACCESS_ALL_DOWNLOADS: granted=true
- android.permission.CHANGE_WIFI_STATE: granted=true
- android.permission.MANAGE_USERS: granted=true
- android.permission.HIDE_NON_SYSTEM_OVERLAY_WINDOWS: granted=true
- android.permission.ACCESS_WIFI_STATE: granted=true
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.android.certinstaller
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.android.certinstaller
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system/app/CertInstaller/CertInstaller.apk .` and decompile using `jadx -d out com.android.certinstaller.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.certinstaller` or shared UID `10111`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s certinstaller:V`
