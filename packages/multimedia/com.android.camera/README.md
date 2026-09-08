# `com.android.camera`

> **Category**: `multimedia` | **Partition**: `product` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Xiaomi stock Leica/AI camera application engineered specifically for the Sony IMX766 50MP sensor with OIS and MTK Imagiq 760 ISP.

- **Package Identifier**: `com.android.camera`
- **Application UID / AppID**: `10148`
- **Installation Path**: `/product/priv-app/MiuiCamera/MiuiCamera.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `5.1.001370.1` (`510013701`)
- **SDK Compatibility**: Min SDK `29` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA LARGE_HEAP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_UNRESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.android.contacts, com.xiaomi.scanner, com.android.htmlviewer, com.miui.gallery, com.xiaomi.wearable`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `7` | `Exported/Internal UI` |
| **Services** | `3` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `8` | `System Event Listeners` |
| **Content Providers** | `7` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .AssistantCamera
- .Camera
- .CameraPreferenceActivity
- .OneShotCamera
- .VideoCamera
- .VoiceCamera
- .fragment.settings.PreferenceExtraActivity
```

### Background & IPC Services
```
- com.iqiyi.android.qigsaw.core.splitinstall.remote.SplitInstallService
- com.xiaomi.camera.rcs.service.RemoteControlService
- com.xiaomi.camera.videocast.VideoCastTileService
```

### Broadcast Receivers
```
- .CameraButtonIntentReceiver
- .PreloadReceiver
- .preferences.ResetPreferenceBroadcastReceiver
- .snap.SnapKeyReceiver
- .storage.PriorityStorageBroadcastReceiver
- com.android.camera2.compat.theme.custom.cv.widget.CameraFiltersWidgetProvider
- com.android.camera2.compat.theme.custom.cv.widget.CameraLens2WidgetProvider
- com.android.camera2.compat.theme.custom.cv.widget.CameraLensWidgetProvider
```

### Content Providers
```
- .external.mivi.MiviInfoContentProvider
- .provider.SplashProvider
- .settings.CameraSettingsSearchProvider
- androidx.core.content.FileProvider
- com.google.firebase.provider.FirebaseInitProvider
- com.miui.bugreport.logprovider.DumpLogProvider
- com.xiaomi.camera.parallelservice.provider.ParallelProcessProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.android.camera.permission.RESET_PREF` | `normal` |
| `com.xiaomi.camera.AUX_CONTROL` | `signature|privileged` |
| `com.android.camera.permission.SPLASH` | `signature|privileged` |
| `com.android.camera.permission.CAMERA_STATUS` | `signature|privileged` |

### Granted Runtime Permissions
```
- android.permission.ACCESS_FINE_LOCATION: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_VISUAL_USER_SELECTED: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_EXTERNAL_STORAGE: granted=true, flags=[ GRANTED_BY_DEFAULT|REVOKE_WHEN_REQUESTED|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.ACCESS_COARSE_LOCATION: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_IMAGES: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.CAMERA: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_MEDIA_AUDIO: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_MEDIA_VIDEO: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.WRITE_EXTERNAL_STORAGE: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_SYSTEM_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.RECORD_AUDIO: granted=true, flags=[ GRANTED_BY_DEFAULT|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- disabledComponents:
- com.android.camera2.compat.theme.custom.cv.widget.CameraLensWidgetProvider
- com.android.camera2.compat.theme.custom.cv.widget.CameraLens2WidgetProvider
- com.google.mlkit.common.internal.MlKitComponentDiscoveryService
- com.android.camera2.compat.theme.custom.cv.widget.CameraFiltersWidgetProvider
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `miui-cameraopt`
- **Library File Dependencies**: `/system_ext/framework/miui-cameraopt.jar`, `libOpenCL.so`, `libmialgo_ai_vision.so`, `libmialgo_utils.so`, `libneuron_adapter.so`, `libneuronusdk_adapter.mtk.so`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.android.camera
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.android.camera
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /product/priv-app/MiuiCamera/MiuiCamera.apk .` and decompile using `jadx -d out com.android.camera.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.camera` or shared UID `10148`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s camera:V`

## 8. Unlocking 4K 60FPS Video Recording

While stock HyperOS limits `ruby` to 4K @ 30 FPS, hardware analysis of `c2.mtk.hevc.encoder` and the Sony IMX766 sensor confirmed native 4K 60FPS capability.

### 8.1 Key Bytecode Classes Intercepted
- `com.android.camera.data.data.config.ComponentConfigVideoQuality`:
  - `isSupport60FPS(3840, 2160)` $\rightarrow$ Returns `true`.
  - `filterInByInitLimitationAndSpecifiedRange(2108)` $\rightarrow$ Returns `true`.
  - `init4K(...)` $\rightarrow$ Injects quality integer `2108` (`"8,60"`).
  - `getSupportedVideoQualityList(...)` $\rightarrow$ Appends `2108`.
- `com.android.camera.data.data.config.ComponentConfigVideoSubFPS`:
  - `generateFPSItems(...)` $\rightarrow$ Injects 60 FPS toggle button for 4K.
- `com.android.camera.data.data.config.DataItemConfig`:
  - `supportVideoSubFPS(...)` $\rightarrow$ Returns `true`.

### 8.2 Dedicated Module & Release
The complete, signed LSPosed module and Magisk companion overlay are available at:
👉 **[official-Arvind/ruby-camera-4k60](https://github.com/official-Arvind/ruby-camera-4k60)**  
Full technical report: [docs/hal/camera_4k60_reverse_engineering.md](../../docs/hal/camera_4k60_reverse_engineering.md)

