# `com.miui.miwallpaper`

> **Category**: `miui_core` | **Partition**: `data` | **Target SDK**: `37` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Miwallpaper functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.miui.miwallpaper`
- **Application UID / AppID**: `10199`
- **Installation Path**: `/data/app/~~frFEC5D4VECVSLrDQ6i9sQ==/com.miui.miwallpaper--_B2842nNNtSt0PVQlxB7Q==`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `7.0.5-ALPHA-08102201` (`500705003`)
- **SDK Compatibility**: Min SDK `33` / Target SDK `37` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `5` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `0` | `None` |
| **Content Providers** | `7` | `IPC Data/Authority Endpoints` |

### Background & IPC Services
```
- .MiWallpaper
- .MiuiKeyguardWallpaperRemoteService
- .keyguard.MiuiKeyguardWallpaperRemoteService
- .server.MiuiWallPaperControllerService
- .wallpaperservice.LinkWallpaperPreview
```

### Content Providers
```
- .fashiongallery.WallpaperProvider
- androidx.core.content.FileProvider
- androidx.startup.InitializationProvider
- com.miui.bugreport.logprovider.DumpLogProvider
- com.miui.superwallpaper.SuperWPSettingsSearchProvider
- com.miui.superwallpaper.SuperWallpaperResourceProvider
- com.miui.superwallpaper.WallpaperProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `hyper.permission.READ_WALLPAPER` | `signature` |
| `com.miui.miwallpaper.permission.BROADCAST` | `signature` |

### Granted Runtime Permissions
```
- android.permission.READ_CALENDAR: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_PHONE_STATE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.WRITE_CALENDAR: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.WRITE_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.miui.miwallpaper
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.miui.miwallpaper
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /data/app/~~frFEC5D4VECVSLrDQ6i9sQ==/com.miui.miwallpaper--_B2842nNNtSt0PVQlxB7Q== .` and decompile using `jadx -d out com.miui.miwallpaper.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.miwallpaper` or shared UID `10199`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s miwallpaper:V`
