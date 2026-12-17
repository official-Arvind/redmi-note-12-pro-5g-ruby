> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`6,434` classes, `46,649` methods, `3` native libs)

# `com.miui.msa.global`

> **Category**: `miui_core` | **Partition**: `product` | **Target SDK**: `34` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

MIUI System Ads service daemon responsible for fetching, caching, and serving contextual ads across stock apps.

- **Package Identifier**: `com.miui.msa.global`
- **Application UID / AppID**: `10188`
- **Installation Path**: `/product/app/MSA-Global/MSA-Global.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `2024.01.02.00-release` (`2024010200`)
- **SDK Compatibility**: Min SDK `24` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP ]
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
| **Broadcast Receivers** | `4` | `System Event Listeners` |
| **Content Providers** | `8` | `IPC Data/Authority Endpoints` |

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
- com.miui.zeus.msa.gameTurbo.GTBroadcast
- com.miui.zeus.msa.pub.notificationad.receiver.NotificationAdReceiver
- com.xiaomi.ad.debug.DebuggerReceiver
- com.xiaomi.ad.server.AdReceiver
```

### Content Providers
```
- com.google.firebase.provider.FirebaseInitProvider
- com.liulishuo.okdownload.OkDownloadProvider
- com.miui.zeus.msa.app.adSwitch.AdSwitchContentProvider
- com.miui.zeus.msa.app.privacyRevoke.PrivacyInitProvider
- com.miui.zeus.msa.localad.LocalAdProvider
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

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ GRANTED_BY_DEFAULT]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.WRITE_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_UPGRADE_EXEMPT]
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Analytics/Ad/Store daemon. Safe to disable or uninstall for User 0 to save RAM and battery.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.miui.msa.global
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.miui.msa.global
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/app/MSA-Global/MSA-Global.apk .` and decompile using `jadx -d out com.miui.msa.global.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.msa.global` or shared UID `10188`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s global:V`
