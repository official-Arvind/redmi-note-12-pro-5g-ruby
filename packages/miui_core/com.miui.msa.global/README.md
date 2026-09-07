# `com.miui.msa.global`

> **Category**: `miui_core` | **Partition**: `data` | **Target SDK**: `36` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

MIUI System Ads service daemon responsible for fetching, caching, and serving contextual ads across stock apps.

- **Package Identifier**: `com.miui.msa.global`
- **Application UID / AppID**: `10188`
- **Installation Path**: `/data/app/~~Qr_QjPXsbzzX7uTvoL4HdQ==/com.miui.msa.global-wOMfVz7vKGCdYkLOf5Se5A==`
- **Primary CPU Architecture**: `null`
- **Version String**: `2026.08.21.00-release` (`2026082100`)
- **SDK Compatibility**: Min SDK `24` / Target SDK `36` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `9` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `3` | `System Event Listeners` |
| **Content Providers** | `10` | `IPC Data/Authority Endpoints` |

### Background & IPC Services
```
- .guessyoulike.v1.GlobalGuessYouLikeService
- com.miui.msa.internal.preinstall.v1.InternalPreInstallService
- com.miui.msa.preinstall.v1.PreinstallService
- com.miui.systemAdSolution.changeSkin.ChangeSkinService
- com.miui.systemAdSolution.splashscreen.SplashScreenServiceV2
- com.xiaomi.ad.feedback.AdFeedbackService
- com.xiaomi.ad.internal.nativestory.PullResourceService
- com.xiaomi.ad.internal.server.condition.ConditionService
- com.xiaomi.ad.mediationconfig.internal.MediationConfigProxyService
```

### Broadcast Receivers
```
- com.miui.zeus.msa.pub.notificationad.receiver.NotificationAdReceiver
- com.xiaomi.ad.debug.DebuggerReceiver
- com.xiaomi.ad.server.AdReceiver
```

### Content Providers
```
- com.liulishuo.okdownload.OkDownloadProvider
- com.miui.msa.provider.OnDeviceIntelligenceContentProvider
- com.miui.zeus.msa.app.adSwitch.AdSwitchContentProvider
- com.miui.zeus.msa.app.privacyRevoke.PrivacyInitProvider
- com.miui.zeus.msa.app.sharedcache.SharedCacheProvider
- com.miui.zeus.msa.localad.LocalAdProvider
- com.miui.zeus.msa.monitorRetry.RetryBufferProvider
- com.xiaomi.ad.internal.common.DelayFileProvider
- com.xiaomi.ad.internal.common.SPContentProvider
- com.xiaomi.ad.server.lockscreen.LockScreenAdProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.miui.msa.global.permission.MIPUSH_RECEIVE` | `signature` |
| `miui.permission.AD_COMMON_PERMISSION_SYSTEM_OR_SIGNATURE` | `signature|privileged` |
| `com.miui.systemAdSolution.adSwitch.PROVIDER` | `normal` |
| `com.miui.systemAdSolution.LOCAL_AD_PROVIDER` | `signature` |
| `com.miui.systemAdSolution.SHARED_CACHE_PROVIDER` | `signature` |
| `com.msa.permission.RETRY_BUFFER` | `signature` |
| `com.zeus.gmc.sdk.mobileads.msa.odi.permission.ONDEVICE_INTELLIGENCE_PROVIDER` | `signature|privileged` |
| `com.miui.msa.global.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ USER_SET|GRANTED_BY_DEFAULT]
- disabledComponents:
- com.google.android.gms.measurement.AppMeasurementJobService
- com.google.android.gms.measurement.AppMeasurementService
- com.google.android.gms.measurement.AppMeasurementReceiver
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `android.ext.adservices`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Analytics/Ad/Store daemon. Safe to disable or uninstall for User 0 to save RAM and battery.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.miui.msa.global
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.miui.msa.global
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /data/app/~~Qr_QjPXsbzzX7uTvoL4HdQ==/com.miui.msa.global-wOMfVz7vKGCdYkLOf5Se5A== .` and decompile using `jadx -d out com.miui.msa.global.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.msa.global` or shared UID `10188`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s global:V`
