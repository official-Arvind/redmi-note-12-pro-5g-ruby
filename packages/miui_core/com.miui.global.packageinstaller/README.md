> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`45,649` classes, `271,856` methods, `14` native libs)

# `com.miui.global.packageinstaller`

> **Category**: `miui_core` | **Partition**: `data` | **Target SDK**: `36` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Packageinstaller functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.miui.global.packageinstaller`
- **Application UID / AppID**: `10175`
- **Installation Path**: `/data/app/~~VWTwQuzllSkV3_cz5ytVpQ==/com.miui.global.packageinstaller-uHVoOuFcCBzxlR3nFDoUKw==/base.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `3.9.4` (`394`)
- **SDK Compatibility**: Min SDK `24` / Target SDK `36` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.facebook.katana, com.android.chrome`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `4` | `Exported/Internal UI` |
| **Services** | `3` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `10` | `System Event Listeners` |
| **Content Providers** | `9` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .JoinActivity
- .SettingsActivity
- .activity.RiskDialogActivity
- .activity.ScanActivity
```

### Background & IPC Services
```
- .service.DebugService
- .service.ScanDispatchService
- io.appmetrica.analytics.internal.AppMetricaService
```

### Broadcast Receivers
```
- .PackageAddReceiver
- .PackageVerificationReceiver
- androidx.profileinstaller.ProfileInstallReceiver
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
```

### Content Providers
```
- androidx.startup.InitializationProvider
- com.facebook.ads.AudienceNetworkContentProvider
- com.google.android.gms.ads.MobileAdsInitProvider
- com.my.target.common.MyTargetContentProvider
- com.xiaomi.miglobaladsdk.SdkInitProvider
- com.yandex.mobile.ads.core.initializer.MobileAdsInitializeProvider
- com.yandex.mobile.ads.features.debugpanel.data.local.DebugPanelFileProvider
- com.zeus.gmc.sdk.mobileads.columbus.common.SdkInitProvider
- io.appmetrica.analytics.internal.PreloadInfoContentProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.miui.securitycenter.permission.GLOBAL_PACKAGEINSTALLER` | `signature` |
| `com.miui.global.packageinstaller.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Install Permissions
```
- com.android.settings.permission.CLOUD_SETTINGS_PROVIDER: granted=true
- com.google.android.finsky.permission.BIND_GET_INSTALL_REFERRER_SERVICE: granted=true
- android.permission.ACCESS_ADSERVICES_TOPICS: granted=true
- android.permission.SYSTEM_ALERT_WINDOW: granted=true
- android.permission.CHANGE_NETWORK_STATE: granted=true
- android.permission.FOREGROUND_SERVICE: granted=true
- android.permission.ACCESS_ADSERVICES_AD_ID: granted=true
- com.anroid.settings.permission.PRIVACY_AUTHORIZATION_DIALOG: granted=true
- android.permission.INTERNET: granted=true
- com.miui.systemAdSolution.adSwitch.PROVIDER: granted=true
- com.xiaomi.permission.ACCESS_SECURITY_DEVICE_CREDENTIAL: granted=true
- android.permission.WRITE_SECURE_SETTINGS: granted=true
- com.miui.securitycenter.permission.GLOBAL_PACKAGEINSTALLER: granted=true
- android.permission.ACCESS_NETWORK_STATE: granted=true
- android.permission.INTERACT_ACROSS_USERS: granted=true
... and 10 more install permissions.
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `android.ext.adservices`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.miui.global.packageinstaller
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.miui.global.packageinstaller
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~VWTwQuzllSkV3_cz5ytVpQ==/com.miui.global.packageinstaller-uHVoOuFcCBzxlR3nFDoUKw==/base.apk .` and decompile using `jadx -d out com.miui.global.packageinstaller.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.global.packageinstaller` or shared UID `10175`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s packageinstaller:V`
