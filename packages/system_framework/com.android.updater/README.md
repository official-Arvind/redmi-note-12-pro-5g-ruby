# `com.android.updater`

> **Category**: `system_framework` | **Partition**: `data` | **Target SDK**: `35` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Updater support services.

- **Package Identifier**: `com.android.updater`
- **Application UID / AppID**: `6102`
- **Shared User Setting**: `SharedUserSetting{81db252 android.uid.updater/6102}`
- **Installation Path**: `/data/app/~~x4Jxt5KorZ-r59cHYY-O8g==/com.android.updater-yPJjTsm6rxMfCBI-Xyws7g==`
- **Primary CPU Architecture**: `null`
- **Version String**: `9.1.0` (`910`)
- **SDK Compatibility**: Min SDK `27` / Target SDK `35` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_UNRESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `3` | `Exported/Internal UI` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `8` | `System Event Listeners` |
| **Content Providers** | `4` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .CurrentLogActivity
- .MainActivity
- .UpdateSettingActivity
```

### Broadcast Receivers
```
- .receiver.AccountChangedReceiver
- .receiver.BootCompletedReceiver
- .receiver.DailyCheckReceiver
- .receiver.LanguageReceiver
- .receiver.LauncherDialogReceiver
- .receiver.SimChangeReceiver
- .receiver.UrlChangeReceiver
- androidx.profileinstaller.ProfileInstallReceiver
```

### Content Providers
```
- .provider.UpdateProvider
- androidx.startup.InitializationProvider
- com.miui.bugreport.logprovider.DumpLogProvider
- com.squareup.picasso.PicassoProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.android.updater.receiver.UrlChangeReceiver` | `signature` |
| `com.android.updater.permission.ACCESS_UPDATESERVICE` | `signature|privileged` |
| `com.android.updater.permission.RECEIVE_BROADCAST` | `signature|privileged` |
| `com.android.updater.permission.UPDATE_PROVIDER` | `signature|privileged` |
| `com.android.updater.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `org.apache.http.legacy`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk`, `/system_ext/framework/gson.jar`, `/system/framework/org.apache.http.legacy.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.android.updater
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.android.updater
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /data/app/~~x4Jxt5KorZ-r59cHYY-O8g==/com.android.updater-yPJjTsm6rxMfCBI-Xyws7g== .` and decompile using `jadx -d out com.android.updater.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.updater` or shared UID `6102`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s updater:V`
