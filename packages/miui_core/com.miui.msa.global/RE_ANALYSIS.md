# Deep Reverse Engineering Analysis: `com.miui.msa.global`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.msa.global` |
| **Label** | `msa` |
| **APK Path** | `/product/app/MSA-Global/MSA-Global.apk` |
| **APK Size** | `8.94 MB` (`9,378,912` bytes) |
| **SHA-256** | `89a9c56d7479630a0c5415e5a97035f333a58e4d055b736153c1592f468062b3` |
| **Version** | `2024.01.02.00-release` (code `2024010200`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `6,434` | **Methods**: `46,649` | **Fields**: `27,474` | **Strings**: `39,055`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.gms` | `1184` |
| `com.google.crypto.tink` | `871` |
| `com.google.android.datatransport` | `309` |
| `com.google.firebase.crashlytics` | `308` |
| `com.xiaomi.ad.internal` | `283` |
| `com.miui.zeus.msa` | `238` |
| `androidx.appcompat.widget` | `168` |
| `com.google.gson.internal` | `128` |
| `androidx.fragment.app` | `120` |
| `b.c.a.b` | `88` |
| `retrofit2` | `83` |
| `com.google.firebase.installations` | `75` |
| `androidx.appcompat.app` | `73` |
| `com.google.firebase.remoteconfig` | `72` |
| `com.xiaomi.ad.entity` | `67` |
| `com.airbnb.lottie.model` | `66` |
| `okhttp3` | `65` |
| `a.e.j` | `63` |
| `androidx.core.app` | `59` |
| `com.airbnb.lottie` | `57` |
| `com.liulishuo.okdownload.g` | `53` |
| `com.xiaomi.ad.debug` | `52` |
| `androidx.lifecycle` | `51` |
| `com.airbnb.lottie.q0` | `51` |
| `com.google.firebase.components` | `47` |
| `androidx.appcompat.view.menu` | `43` |
| `com.airbnb.lottie.s0` | `42` |
| `androidx.constraintlayout.core.widgets` | `41` |
| `com.zeus.gmc.sdk` | `41` |
| `com.google.gson` | `40` |
| `okhttp3.internal.http2` | `39` |
| `com.google.firebase.encoders` | `38` |
| `com.google.firebase` | `37` |
| `b.b.b.b` | `35` |
| `f` | `34` |

### AIDL / Binder IPC Stubs

- `android.content.pm.IPackageDeleteObserver$Stub`
- `android.content.pm.IPackageDeleteObserver$Stub$Proxy`
- `android.content.pm.IPackageInstallObserver$Stub`
- `android.content.pm.IPackageInstallObserver$Stub$Proxy`
- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `com.google.android.gms.common.internal.IAccountAccessor$Stub`
- `com.google.android.gms.common.internal.ICancelToken$Stub`
- `com.google.android.gms.common.internal.IGmsServiceBroker$Stub`
- `com.google.android.gms.dynamic.IFragmentWrapper$Stub`
- `com.google.android.gms.dynamic.IObjectWrapper$Stub`
- `com.miui.analytics.district.IMarketingDistrictService$Stub`
- `com.miui.analytics.district.IMarketingDistrictService$Stub$Proxy`
- `com.miui.analytics.district.IMdsCallback$Stub`
- `com.miui.analytics.district.IMdsCallback$Stub$Proxy`
- `com.miui.calendar.thirdparty.IThirdPartyEventListener$Stub`
- `com.miui.calendar.thirdparty.IThirdPartyEventListener$Stub$Proxy`
- `com.miui.calendar.thirdparty.IThirdPartyEventService$Stub`
- `com.miui.calendar.thirdparty.IThirdPartyEventService$Stub$Proxy`
- `com.miui.msa.global.guessyoulike.v1.IGlobalGuessYouLikeAd$Stub`
- `com.miui.msa.global.guessyoulike.v1.IGlobalGuessYouLikeAd$Stub$a`
- `com.miui.msa.global.guessyoulike.v1.IGlobalImageCallback$Stub`
- `com.miui.msa.global.guessyoulike.v1.IGlobalImageCallback$Stub$a`
- `com.miui.msa.internal.preinstall.v1.IImageCallback$Stub`
- `com.miui.msa.internal.preinstall.v1.IImageCallback$Stub$a`
- `com.miui.msa.internal.preinstall.v1.IInternalPreInstallAd$Stub`
- `com.miui.msa.internal.preinstall.v1.IInternalPreInstallAd$Stub$a`
- `com.miui.msa.preinstall.v1.IPreinstallAd$Stub`
- `com.miui.msa.preinstall.v1.IPreinstallAd$Stub$Proxy`
- `com.miui.server.IPackageManagerDelegate$Stub`
- `com.miui.server.IPackageManagerDelegate$Stub$a`
- `com.miui.server.ISplashPackageCheckListener$Stub`
- `com.miui.server.ISplashPackageCheckListener$Stub$a`
- `com.miui.server.ISplashScreenService$Stub`
- `com.miui.server.ISplashScreenService$Stub$a`
- `com.miui.server.ISplashScreenServiceV2$Stub`
- `com.miui.server.ISplashScreenServiceV2$Stub$a`
- `com.miui.systemAdSolution.changeSkin.IChangeSkinService$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `6` | **Services**: `20` | **Receivers**: `6` | **Providers**: `8`
- **Uses Permissions**: `37` | **Custom Permissions**: `4` | **Shared Libraries**: `0`

### Activities (`6`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.ad.feedback.FeedbackLoadingActivity` | `false` | — |
| `com.xiaomi.ad.feedback.FeedbackReasonGlobalWindow` | `false` | — |
| `com.xiaomi.ad.feedback.FeedbackReasonGlobalReportIssueWindow` | `false` | — |
| `com.xiaomi.ad.feedback.AdServiceIntroductionActivity` | `false` | — |
| `com.xiaomi.ad.debug.DebuggerProxyActivity` | `false` | — |
| `com.zeus.gmc.sdk.mobileads.msa.adjump.AdJumperLoadingActivity` | `implicit` | — |

### Services (`20`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.ad.internal.server.WakeupService` | `true` | — |
| `com.miui.systemAdSolution.splashscreen.SplashScreenService` | `true` | — |
| `com.miui.systemAdSolution.splashscreen.SplashScreenServiceV2` | `true` | `miui.intent.action.ad.SYSTEM_SPLASH` |
| `com.xiaomi.ad.internal.splash.uiprocess.SplashUIService` | `false` | — |
| `com.miui.zeus.msa.gameTurbo.GtUIService` | `false` | — |
| `com.xiaomi.ad.internal.splash.uiprocess.TrackIntentService` | `false` | — |
| `com.xiaomi.ad.feedback.AdFeedbackService` | `true` | `miui.intent.action.ad.FEEDBACK_SERVICE` |
| `com.miui.systemAdSolution.changeSkin.ChangeSkinService` | `true` | `miui.intent.action.ad.CHANGE_SKIN` |
| `com.xiaomi.ad.internal.server.condition.ConditionService` | `true` | `miui.intent.action.CONDITION_SERVICE` |
| `com.xiaomi.ad.internal.nativestory.PullResourceService` | `true` | `miui.intent.action.ad.NATIVE_STORY_PULL_SOURCE` |
| `com.xiaomi.ad.internal.crashmonitor.CrashMonitorService` | `false` | — |
| `com.xiaomi.ad.mediationconfig.internal.MediationConfigProxyService` | `true` | `miui.intent.action.MSA_MEDIATON_CONFIG` |
| `com.miui.msa.preinstall.v1.PreinstallService` | `true` | `miui.intent.action.ad.PREINSTALL_SERVICE` |
| `com.miui.msa.internal.preinstall.v1.InternalPreInstallService` | `true` | `miui.intent.action.ad.INTERNAL_PREINSTALL_SERVICE` |
| `com.miui.msa.global.guessyoulike.v1.GlobalGuessYouLikeService` | `true` | `miui.intent.action.ad.GLOBAL_GUESS_YOU_LIKE_SERVICE` |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery` | `false` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementJobService` | `false` | — |

### Broadcast Receivers (`6`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.ad.server.AdReceiver` | `true` | `android.provision.action.PROVISION_COMPLETE`, `android.intent.action.ACTION_POWER_CONNECTED`, `android.intent.action.ACTION_POWER_DISCONNECTED` |
| `com.xiaomi.ad.debug.DebuggerReceiver` | `true` | — |
| `com.miui.zeus.msa.pub.notificationad.receiver.NotificationAdReceiver` | `true` | `miui.intent.miad.PUSH_AD.delete`, `miui.intent.miad.PUSH_AD` |
| `com.miui.zeus.msa.gameTurbo.GTBroadcast` | `true` | `com.miui.securitycenter.action.GT_START`, `com.miui.securitycenter.action.GT_STOP`, `com.miui.securitycenter.action.GT_ACCELERATE_ENABLED` |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementReceiver` | `false` | — |

### Content Providers (`8`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.ad.internal.common.SPContentProvider` | `false` | — |
| `com.miui.zeus.msa.app.privacyRevoke.PrivacyInitProvider` | `false` | — |
| `com.xiaomi.ad.server.lockscreen.LockScreenAdProvider` | `true` | — |
| `com.xiaomi.ad.internal.common.DelayFileProvider` | `false` | — |
| `com.miui.zeus.msa.app.adSwitch.AdSwitchContentProvider` | `true` | — |
| `com.miui.zeus.msa.localad.LocalAdProvider` | `true` | — |
| `com.liulishuo.okdownload.OkDownloadProvider` | `false` | — |
| `com.google.firebase.provider.FirebaseInitProvider` | `false` | — |

### Custom Permissions Declared

- `com.miui.msa.global.permission.MIPUSH_RECEIVE`
- `com.miui.systemAdSolution.LOCAL_AD_PROVIDER`
- `com.miui.systemAdSolution.adSwitch.PROVIDER`
- `miui.permission.AD_COMMON_PERMISSION_SYSTEM_OR_SIGNATURE`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.cota.carrier`
- `persist.sys.country`
- `persist.sys.language`
- `ro.miui.build.region`
- `ro.miui.cta`
- `ro.miui.customized.region`
- `ro.miui.notch`
- `ro.miui.product.home`
- `ro.miui.region`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.device`
- `ro.product.locale.region`
- `ro.product.mod_device`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/class/power_supply/battery/capacity`

### ContentProvider URIs

- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.securitycenter.remoteprovider`
- `content://com.miui.systemAdSolution.localad/deleteLocalAdInfos`
- `content://com.miui.systemAdSolution.localad/getLocalAdInfos`
- `content://com.miui.systemAdSolution.sp.contentProvider`
- `content://replaced.splashAd/splashEnable/`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.CONFIGURATION_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_REPLACED`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEARCH`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_PRESENT`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`
- `com.miui.securitycenter.action.GT_ACCELERATE_ENABLED`
- `com.xiaomi.ad.intent.DEBUG_OFF`
- `com.xiaomi.ad.intent.DEBUG_ON`
- `com.xiaomi.ad.intent.FETCH_LOCAL_AD`
- `com.xiaomi.ad.intent.FETCH_LOCAL_CONFIG`
- `com.xiaomi.ad.intent.FETCH_LOCKSCREEN_AD`
- `com.xiaomi.ad.intent.FETCH_OFFLINE_SPLASH_AD`
- `com.xiaomi.ad.intent.FETCH_PRECACHE_SPLASH_AD`
- `com.xiaomi.ad.intent.FETCH_PUSH_AD`
- `com.xiaomi.ad.intent.FETCH_PUSH_AD_DELAY`
- `com.xiaomi.ad.intent.FETCH_PUSH_CONFIG`
- `com.xiaomi.ad.intent.FETCH_PUSH_CONFIG_DATA`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`3`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libc++_shared.so` | `1.01 MB` |
| `lib/arm64-v8a/libmiapm_xlog.so` | `329.8 KB` |
| `lib/arm64-v8a/libpl_droidsonroids_gif.so` | `42.0 KB` |

### Bundled Assets (`8` total, top 40 shown)

- `assets/fragment.glsl` (`0.2 KB`)
- `assets/public_key.txt` (`0.2 KB`)
- `assets/splash/click_gesture/click_gesture.json` (`8.1 KB`)
- `assets/splash/shake_gesture/shake_gesture.json` (`9.6 KB`)
- `assets/splash/slide_gesture/images/img_0.png` (`5.3 KB`)
- `assets/splash/slide_gesture/slide_gesture.json` (`3.2 KB`)
- `assets/stub` (`0.0 KB`)
- `assets/vertex.glsl` (`0.2 KB`)

