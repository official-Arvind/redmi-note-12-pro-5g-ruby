# Deep Reverse Engineering Analysis: `com.miui.securityadd`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.securityadd` |
| **Label** | `System service plugin` |
| **APK Path** | `/data/app/~~T1yakKUIxArAoNk2i_3-FQ==/com.miui.securityadd-OQrSLlp1XbQ6DKXINOkV1Q==/base.apk` |
| **APK Size** | `17.99 MB` (`18,865,214` bytes) |
| **SHA-256** | `d15a31b42cc80c43f78583a5ac79e723bef94449604c982e51fd371ff802f2c2` |
| **Version** | `9.11.96-251014.1.1` (code `91196`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/PLATFORM.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `2`
- **Total Classes**: `10,219` | **Methods**: `75,676` | **Fields**: `123,762` | **Strings**: `81,993`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.gms` | `820` |
| `com.google.android.material` | `378` |
| `androidx.core.app` | `214` |
| `androidx.recyclerview.widget` | `213` |
| `androidx.appcompat.widget` | `204` |
| `androidx.core.view` | `201` |
| `androidx.fragment.app` | `153` |
| `androidx.transition` | `149` |
| `androidx.lifecycle` | `141` |
| `com.miui.gamebooster.active` | `132` |
| `h2` | `119` |
| `androidx.preference` | `115` |
| `kotlinx.coroutines` | `107` |
| `miuix.appcompat.internal.app` | `106` |
| `com.market.sdk` | `92` |
| `miuix.appcompat.app` | `92` |
| `androidx.appcompat.app` | `90` |
| `androidx.constraintlayout.core.motion` | `87` |
| `com.miui.gamebooster` | `81` |
| `androidx.annotation` | `77` |
| `com.google.firebase.crashlytics` | `77` |
| `miuix.preference` | `75` |
| `androidx.core.content` | `69` |
| `e3` | `69` |
| `com.airbnb.lottie` | `67` |
| `androidx.window.layout` | `65` |
| `com.google.android.datatransport` | `65` |
| `com.google.firebase.installations` | `63` |
| `miuix.appcompat.internal.view` | `62` |
| `okhttp3` | `61` |
| `androidx.core.util` | `60` |
| `retrofit2` | `59` |
| `androidx.core.location` | `58` |
| `androidx.constraintlayout.motion.widget` | `56` |
| `androidx.core.graphics` | `55` |

### AIDL / Binder IPC Stubs

- `android.content.pm.IPackageDataObserver$Stub`
- `android.content.pm.IPackageDataObserver$Stub$Proxy`
- `android.content.pm.IPackageDeleteObserver$Stub`
- `android.content.pm.IPackageDeleteObserver$Stub$Proxy`
- `android.content.pm.IPackageManager$Stub`
- `android.content.pm.IPackageManager$Stub$Proxy`
- `android.content.pm.IPackageMoveObserver$Stub`
- `android.content.pm.IPackageMoveObserver$Stub$Proxy`
- `android.content.pm.IPackageStatsObserver$Stub`
- `android.content.pm.IPackageStatsObserver$Stub$Proxy`
- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `android.support.v4.os.IResultReceiver2$Stub`
- `android.support.v4.os.IResultReceiver2$Stub$Proxy`
- `android.view.IDisplayFoldListener$Stub`
- `android.view.IDisplayFoldListener$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$Proxy`
- `com.android.systemui.fsgesture.IFsGestureCallback$Stub`
- `com.android.systemui.fsgesture.IFsGestureCallback$Stub$a`
- `com.android.systemui.fsgesture.IFsGestureService$Stub`
- `com.android.systemui.fsgesture.IFsGestureService$Stub$a`
- `com.google.android.gms.common.internal.IAccountAccessor$Stub`
- `com.google.android.gms.common.internal.IAccountAccessor$Stub$zza`
- `com.google.android.gms.common.internal.ICancelToken$Stub`
- `com.google.android.gms.common.internal.ICancelToken$Stub$zza`
- `com.google.android.gms.common.internal.IGmsServiceBroker$Stub`
- `com.google.android.gms.common.internal.IGmsServiceBroker$Stub$a`
- `com.google.android.gms.dynamic.IFragmentWrapper$Stub`
- `com.google.android.gms.dynamic.IFragmentWrapper$Stub$zza`
- `com.google.android.gms.dynamic.IObjectWrapper$Stub`
- `com.google.android.gms.dynamic.IObjectWrapper$Stub$zza`
- `com.market.pm.IMarketInstallerService$Stub`
- `com.market.pm.IMarketInstallerService$Stub$Proxy`
- `com.market.sdk.IDesktopRecommendResponse$Stub`
- `com.market.sdk.IDesktopRecommendResponse$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `13` | **Services**: `8` | **Receivers**: `3` | **Providers**: `5`
- **Uses Permissions**: `79` | **Custom Permissions**: `9` | **Shared Libraries**: `9`

### Activities (`13`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.cleanmaster.NewsActivity` | `true` | `miui.intent.action.CLEAN_MASTER_SECURITY_WEB_VIEW`, `android.intent.category.DEFAULT` |
| `com.miui.common.activity.CommonWebActivity` | `true` | `miui.intent.action.COMMON_WEB_ACTIVITY`, `android.intent.category.DEFAULT` |
| `com.miui.gamebooster.WebViewActivity` | `true` | `miui.intent.action.GAMEBOOSTER_SECURITY_WEB_VIEW`, `android.intent.category.DEFAULT` |
| `com.miui.gamebooster.LandWebViewActivity` | `true` | `miui.intent.action.GAMEBOOSTER_SECURITY_WEB_VIEW_LAND`, `android.intent.category.DEFAULT` |
| `com.miui.permcenter.RootManagerNote` | `true` | `miui.intent.action.PERMISSION_CENTER_SECURITY_WEB_VIEW`, `android.intent.category.DEFAULT` |
| `com.miui.powercenter.BatterySaveActivity` | `true` | `miui.intent.action.POWER_CENTER_WEBVIEW`, `android.intent.category.DEFAULT`, `miui.intent.action.POWER_CENTER_WEBVIEW2` |
| `com.miui.gamebooster.GameBoosterRichWebActivity` | `true` | `miui.gamebooster.action.GAMEBOX`, `android.intent.category.DEFAULT` |
| `com.miui.gamebooster.pannel.PannelControlActivity` | `true` | — |
| `com.miui.securityadd.ui.activity.XSpaceAppStartActivity` | `true` | `miui.intent.action.START_DUAL_ANIMATION`, `android.intent.category.DEFAULT` |
| `com.miui.superpower.SuperPowerLauncherActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.HOME`, `android.intent.category.DEFAULT` |
| `com.miui.superpower.AppSelectActivity` | `false` | — |
| `com.miui.globalsatisfaction.GlobalSatisfactionWebViewActivity` | `true` | `miui.intent.action.globalsatisfaction`, `android.intent.category.DEFAULT` |
| `com.miui.gamebooster.ParentVerifyActivity` | `true` | `com.miui.gamebooster.action.PARENT_VERIFY`, `android.intent.category.DEFAULT` |

### Services (`8`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.gamebooster.service.WebService` | `false` | — |
| `com.miui.ad.SecurityAddServices` | `false` | — |
| `com.miui.gamebooster.service.ActiveService` | `true` | `miui.intent.action.ACTIVE_MANAGER` |
| `com.google.android.gms.measurement.AppMeasurementService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementJobService` | `false` | — |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery` | `false` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService` | `false` | — |

### Broadcast Receivers (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.android.gms.measurement.AppMeasurementReceiver` | `false` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`5`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.gamebooster.GameBoosterProvider` | `true` | — |
| `androidx.core.content.FileProvider` | `false` | — |
| `com.miui.superpower.SuperLauncherProvider` | `true` | — |
| `com.google.firebase.provider.FirebaseInitProvider` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `android.hardware.camera`
- `android.hardware.camera.autofocus`
- `com.miui.gamebooster.permission.PARENT_VERIFY`
- `com.miui.gameturbo.permission.ACTIVE_MANAGER`
- `com.miui.securityadd.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.miui.securityadd.permission.GAMEBOOSTER_PROVIDER`
- `com.miui.securityadd.permission.MIPUSH_RECEIVE`
- `com.miui.securityadd.permission.SUPERPOWER_RECEIVE`
- `com.miui.securitycenter.permission.CONTROL_VPN`

### Shared & Native Library Dependencies

- `active_float_version`
- `android.view.PROPERTY_MIUI_SMOOTH_CORNER_ENABLED`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `com.miui.system`
- `game_turbo_api_version`
- `game_turbo_iap`
- `miui_private_label`
- `support_game_turbo_func_flags`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.auto.vrs`
- `persist.sys.background_blur_supported`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.power.fuel.gauge`
- `persist.sys.power.satellite.bat.life`
- `persist.sys.power.ultimate.save.bat.life`
- `persist.sys.smartop.support_ysre`
- `persist.sys.support_view_smoothcorner`
- `persist.vendor.touchfeature.gameturbotool.version`
- `ro.miui.build.region`
- `ro.miui.customized.region`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.notch`
- `ro.miui.region`
- `ro.miui.support.system.app.uninstall.v2`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.product.device`
- `ro.product.manufacturer`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.product.model`
- `ro.vendor.audio.game.effect`
- `ro.vendor.audio.game.vibrate`
- `ro.vendor.audio.voice.change.youme.support`
- `ro.vendor.display.dynamic_refresh_rate`
- `ro.vendor.qcom.adreno.qgl.FPSCap`
- `ro.vendor.qcom.adreno.qgl.MaxSamples`
- `ro.vendor.qcom.adreno.qgl.MaxTextureAnisotropy`
- `ro.vendor.qcom.adreno.qgl.TextureFilteringQuality`
- `ro.vendor.touchfeature.type`

### ContentProvider URIs

- `content://com.google.android.gms.chimera/`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.miui.gamebooster/gamebooster`
- `content://com.miui.gamebooster/gamebooster/1`
- `content://com.miui.powercenter.powersaver`
- `content://com.miui.powercenter.provider`
- `content://com.miui.powerkeeper.configure`
- `content://com.miui.securitycenter.gamebooster/gamebooster`
- `content://com.miui.securitycenter.gamebooster/gamebooster/1`
- `content://com.miui.securitycenter.gamebooster/gamebooster_analysis`
- `content://com.miui.securitycenter.gamebooster/gamebooster_getcpu`
- `content://com.miui.securitycenter.gamebooster/gamebooster_getgpu`
- `content://com.miui.securitycenter.gamebooster/gamebooster_xunyoubooster`
- `content://com.miui.securitycenter.provider/allownetwork`
- `content://com.miui.securitycenter.remoteprovider`
- `content://com.xiaomi.discover.preferences`
- `content://com.xiaomi.market.provider.DirectMailProvider`
- `content://com.xiaomi.mipicks.dbcache`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_REQUEST_SHUTDOWN`
- `android.intent.action.AUTO_REVOKE_PERMISSIONS`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.CALL_PRIVILEGED`
- `android.intent.action.CONFIGURATION_CHANGED`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.CREATE_REMINDER`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.INSERT`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.OPEN_DOCUMENT_TREE`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PACKAGE_REPLACED`
- `android.intent.action.PICK`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SEARCH`
- `android.intent.action.SEND`
- `android.intent.action.SENDTO`
- `android.intent.action.SEND_MULTIPLE`
- `android.intent.action.SIM_STATE_CHANGED`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`
- `android.intent.action.XIAOMI_ACTIVATE_PHONE`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`19` total, top 40 shown)

- `assets/anim_gb_webview_active_loading.json` (`10.4 KB`)
- `assets/anim_gb_webview_active_loading_images/img_load.png` (`6.8 KB`)
- `assets/animation.json` (`12.1 KB`)
- `assets/dexopt/baseline.prof` (`0.4 KB`)
- `assets/dexopt/baseline.profm` (`0.0 KB`)
- `assets/fonts/Mitype2018-80.otf` (`4.3 KB`)
- `assets/fonts/Mitype2018-clock.otf` (`5.9 KB`)
- `assets/gamebooster_start_lottie/images/img_0.png` (`2.5 KB`)
- `assets/gamebooster_start_lottie/images/img_1.png` (`19.6 KB`)
- `assets/gamebooster_start_lottie/images/img_2.png` (`13.7 KB`)
- `assets/gamebooster_start_lottie/images/img_3.png` (`44.7 KB`)
- `assets/gamebooster_start_lottie/images/img_4.png` (`258.7 KB`)
- `assets/gamebooster_start_lottie/images/img_5.png` (`176.4 KB`)
- `assets/gamebooster_start_lottie/images/img_6.png` (`278.7 KB`)
- `assets/gamebooster_start_lottie/images/img_7.png` (`4.1 KB`)
- `assets/gamebooster_start_lottie/startUpAnimation.json` (`14.0 KB`)
- `assets/pinyinindex.idf` (`52.9 KB`)
- `assets/top_200_games.json` (`5.6 KB`)
- `assets/transform_config.xml` (`0.4 KB`)

