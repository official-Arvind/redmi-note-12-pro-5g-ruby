# Deep Reverse Engineering Analysis: `com.xiaomi.joyose`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.xiaomi.joyose` |
| **Label** | `Joyose` |
| **APK Path** | `/product/app/Joyose/Joyose.apk` |
| **APK Size** | `2.22 MB` (`2,330,935` bytes) |
| **SHA-256** | `8b2113ca24dedb00511c48718d883a1259709c93508c37db3fb8e335d35a5d91` |
| **Version** | `2.4.45` (code `445`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `2,510` | **Methods**: `30,392` | **Fields**: `8,803` | **Strings**: `19,695`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.protobuf` | `635` |
| `com.google.gson.internal` | `128` |
| `com.xiaomi.joyose.smartop` | `85` |
| `com.xiaomi.onetrack.util` | `82` |
| `com.xiaomi.onetrack.api` | `53` |
| `com.xiaomi.joyose.utils` | `48` |
| `org.junit.internal.runners` | `43` |
| `p0` | `42` |
| `com.google.gson` | `40` |
| `c0` | `34` |
| `e` | `34` |
| `com.xiaomi.joyose` | `31` |
| `com.ot.pubsub.util` | `30` |
| `com.xiaomi.gpuprofile.manager` | `27` |
| `com.xiaomi.onetrack` | `27` |
| `org.junit.rules` | `27` |
| `com.xiaomi.joyose.securitycenter` | `25` |
| `org.intellij.lang.annotations` | `25` |
| `org.junit.experimental.theories` | `25` |
| `com.xiaomi.joyose.enhance` | `23` |
| `com.xiaomi.NetworkBoost` | `22` |
| `com.xiaomi.onetrack.c` | `22` |
| `com.xiaomi.teg.config` | `22` |
| `org.tensorflow` | `22` |
| `org.hamcrest` | `21` |
| `org.hamcrest.core` | `20` |
| `com.ot.pubsub.b` | `19` |
| `de.greenrobot.dao.query` | `19` |
| `org.junit.runner` | `19` |
| `com.google.protobuf.compiler` | `18` |
| `com.ot.pubsub.a` | `18` |
| `n0` | `18` |
| `com.xiaomi.onetrack.b` | `17` |
| `com.xiaomi.venus.gameaistartlib` | `17` |
| `k0` | `17` |

### AIDL / Binder IPC Stubs

- `android.os.irisconfig.IIrisConfigService$Stub`
- `android.os.irisconfig.IIrisConfigService$Stub$Proxy`
- `android.os.irisconfig.IIrisConfigStateListener$Stub`
- `android.os.irisconfig.IIrisConfigStateListener$Stub$Proxy`
- `com.android.server.ui.IUiService$Stub`
- `com.android.server.ui.IUiService$Stub$Proxy`
- `com.ihoc.tgpa.bgdownload.IBgPreDownloadServer$Stub`
- `com.ihoc.tgpa.bgdownload.IBgPreDownloadServer$Stub$Proxy`
- `com.ihoc.tgpa.bgdownload.IPreDownloadCallback$Stub`
- `com.ihoc.tgpa.bgdownload.IPreDownloadCallback$Stub$Proxy`
- `com.miHoYo.GameStateService.IGameStateService$Stub`
- `com.miHoYo.GameStateService.IGameStateService$Stub$Proxy`
- `com.miHoYo.GameStateService.IGameStateServiceReceiver$Stub`
- `com.miHoYo.GameStateService.IGameStateServiceReceiver$Stub$Proxy`
- `com.miHoYo.SRGameStateService.ISRGameStateService$Stub`
- `com.miHoYo.SRGameStateService.ISRGameStateService$Stub$Proxy`
- `com.miHoYo.SRGameStateService.ISRGameStateServiceReceiver$Stub`
- `com.miHoYo.SRGameStateService.ISRGameStateServiceReceiver$Stub$Proxy`
- `com.miui.analytics.ITrack$Stub`
- `com.miui.analytics.ITrack$Stub$Proxy`
- `com.miui.powerkeeper.IPowerKeeper$Stub`
- `com.miui.powerkeeper.IPowerKeeper$Stub$Proxy`
- `com.miui.powerkeeper.feedbackcontrol.IFeedbackControl$Stub`
- `com.miui.powerkeeper.feedbackcontrol.IFeedbackControl$Stub$Proxy`
- `com.miui.powerkeeper.feedbackcontrol.IFeedbackControlListener$Stub`
- `com.miui.powerkeeper.feedbackcontrol.IFeedbackControlListener$Stub$Proxy`
- `com.miui.powerkeeper.ui.IAppActiveUIChangedListener$Stub`
- `com.miui.powerkeeper.ui.IAppActiveUIChangedListener$Stub$Proxy`
- `com.xiaomi.NetworkBoost.IAIDLMiuiNetQoECallback$Stub`
- `com.xiaomi.NetworkBoost.IAIDLMiuiNetQoECallback$Stub$a`
- `com.xiaomi.NetworkBoost.IAIDLMiuiNetSelectCallback$Stub`
- `com.xiaomi.NetworkBoost.IAIDLMiuiNetSelectCallback$Stub$a`
- `com.xiaomi.NetworkBoost.IAIDLMiuiNetworkBoost$Stub`
- `com.xiaomi.NetworkBoost.IAIDLMiuiNetworkBoost$Stub$a`
- `com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback$Stub`
- `com.xiaomi.NetworkBoost.IAIDLMiuiNetworkCallback$Stub$a`
- `com.xiaomi.NetworkBoost.IAIDLMiuiWlanQoECallback$Stub`
- `com.xiaomi.NetworkBoost.IAIDLMiuiWlanQoECallback$Stub$a`
- `com.xiaomi.joyose.IGameEngineCallback$Stub`
- `com.xiaomi.joyose.IGameEngineCallback$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `1` | **Services**: `7` | **Receivers**: `3` | **Providers**: `2`
- **Uses Permissions**: `15` | **Custom Permissions**: `9` | **Shared Libraries**: `5`

### Activities (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.joyose.cloud.LocalCtrlActivity` | `implicit` | — |

### Services (`7`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.joyose.gameInfo.GameInfoService` | `true` | — |
| `com.xiaomi.joyose.smartop.SmartOpService` | `true` | — |
| `com.xiaomi.joyose.JoyoseJobScheduleService` | `false` | — |
| `com.xiaomi.joyose.predownload.PreDownloadJobScheduler` | `false` | — |
| `com.xiaomi.joyose.smartop.gamebooster.scenerecognize.SceneRecognizeService` | `true` | — |
| `com.xiaomi.joyose.securitycenter.GPUTunerService` | `true` | — |
| `com.xiaomi.joyose.ui.gunsight.GunSightService` | `true` | — |

### Broadcast Receivers (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.joyose.smartop.gamebooster.receiver.BoostRequestReceiver` | `true` | — |
| `com.xiaomi.joyose.JoyoseBroadCastReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `com.xiaomi.joyose.cloud.CloudServerReceiver` | `true` | — |

### Content Providers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.joyose.smartop.provider.GameInfoProvider` | `true` | — |
| `com.xiaomi.joyose.smartop.gamebooster.scenerecognize.OverloadStatusProvider` | `true` | — |

### Custom Permissions Declared

- `android.permission.GUN_SIGHT_SERVICE`
- `com.xiaomi.gamecenter`
- `com.xiaomi.joyose`
- `com.xiaomi.joyose.permission.CLOUD_SERVER_RECEIVER`
- `com.xiaomi.migameservice`
- `com.xiaomi.venus.gameai.RUNNING_SERVICE`
- `miui.permission.JOYOSE`
- `miui.permission.joyose.BOOST_REQUEST`
- `xiaomi.permission.joyose.OVERLOAD_STATUS`

### Shared & Native Library Dependencies

- `android.max_aspect`
- `com.android.location.provider`
- `joyose_game_turbo_api_version`
- `libupdateprof.qti.so`
- `miui_flashback_support`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.adaptive.targetfps.algorithm`
- `persist.sys.auto.vrs`
- `persist.sys.joyose.clouddebug`
- `persist.sys.joyose.debug`
- `persist.sys.joyose.predownload`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.resolutiontuner.enable`
- `persist.sys.sc_allow_conn`
- `persist.sys.smartop.debug`
- `persist.sys.smartop.mp_force_enable`
- `persist.sys.smartop.support_dynamic_performance`
- `persist.sys.smartop.support_ysre`
- `persist.sys.smartop.xlntfps.debug`
- `ro.miui.cust_variant`
- `ro.miui.region`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.brand`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.product.real_model`
- `ro.vendor.display.hyperos.miDualDPU_gamebox_version`
- `ro.vendor.display.iris_x7.support`
- `ro.vendor.gpp.frc.support`
- `ro.vendor.magt.mtk_magt_support`
- `ro.vendor.qcom.adreno.qgl.DisablePrivateProfileData`
- `ro.vendor.qcom.adreno.qgl.FPSCap`
- `ro.vendor.qcom.adreno.qgl.MaxSamples`
- `ro.vendor.qcom.adreno.qgl.MaxTextureAnisotropy`
- `ro.vendor.qcom.adreno.qgl.TextureFilteringQuality`
- `ro.vendor.xiaomi.sr.compat`
- `ro.vendor.xiaomi.sr.support`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/class/backlight/panel0-backlight/brightness`
- `/sys/class/kgsl/kgsl-3d0/devfreq/gpu_load`
- `/sys/class/kgsl/kgsl-3d0/gpu_busy_percentage`
- `/sys/class/kgsl/kgsl-3d0/gpuclk`
- `/sys/class/kgsl/kgsl-3d0/gpuload`
- `/sys/class/leds/lcd-backlight/brightness`
- `/sys/class/power_supply/battery/capacity`
- `/sys/class/power_supply/battery/charge_full`
- `/sys/class/power_supply/battery/current_now`
- `/sys/class/power_supply/battery/voltage_now`
- `/sys/class/thermal/`
- `/sys/class/thermal/thermal_message/sconfig`
- `/sys/class/thermal/thermal_zone`
- `/sys/devices/platform/10012000.dvfsrc/helio-dvfsrc/dvfsrc_force_vcore_dvfs_opp`
- `/sys/devices/soc0/machine`
- `/sys/devices/system/cpu/bus_dcvs/DDR/cur_freq`
- `/sys/devices/system/cpu/core_ctl_isolated`
- `/sys/devices/system/cpu/cpu`
- `/sys/devices/system/cpu/cpufreq`
- `/sys/devices/system/cpu/cpufreq/policy0/walt/target_loads`
- `/sys/devices/system/cpu/online`
- `/sys/devices/system/cpu/present`
- `/sys/kernel/fpsgo/fstb/fstb_self_ctrl_fps_enable`
- `/vendor/etc/default_fps.ini`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.android.settings.cloud.CloudSettings/cloud_all_data/notify`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.analytics.OneTrackProvider/traceId`
- `content://com.miui.idprovider`
- `content://com.miui.powerkeeper.configure/GlobalFeatureTable`
- `content://com.miui.securitycenter.remoteprovider`
- `content://com.vivo.vms.IdProvider/IdentifierId/OAID`
- `content://com.xiaomi.Joyose.provider`
- `content://com.xiaomi.Joyose.provider/game_supported_effects`
- `content://com.xiaomi.Joyose.providergame_filter_config`
- `content://com.xiaomi.Joyose.providergame_info`
- `content://com.xiaomi.Joyose.providergame_supported_effects`

### Framework / Broadcast Actions

- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.DOWNLOAD_COMPLETE`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.USER_PRESENT`
- `android.intent.action.joyose.predownload.COMPLETE`
- `android.intent.action.joyose.predownload.UPDATE`
- `android.intent.action.tgpa.PREDOWNLOAD`
- `com.xiaomi.joyose.action.GAME_STATUS_UPDATE`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`3`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libmievent.so` | `4.3 KB` |
| `lib/arm64-v8a/libmiwlc_jni_android.so` | `213.8 KB` |
| `lib/arm64-v8a/libprofilemanager-jni.so` | `210.0 KB` |

### Bundled Assets (`191` total, top 40 shown)

- `assets/21051182C/default_cloud_21051182C.json` (`24.6 KB`)
- `assets/2106118C/default_cloud_2106118C.json` (`32.8 KB`)
- `assets/2107113SG/default_cloud_2107113SG.json` (`46.9 KB`)
- `assets/2107113SR/default_cloud_2107113SR.json` (`46.9 KB`)
- `assets/2107119DC/default_cloud_2107119DC.json` (`26.7 KB`)
- `assets/21081111RG/default_cloud_21081111RG.json` (`2.6 KB`)
- `assets/21091116C/default_cloud_21091116C.json` (`5.2 KB`)
- `assets/21091116I/default_cloud_21091116I.json` (`2.9 KB`)
- `assets/21091116UC/default_cloud_21091116UC.json` (`5.2 KB`)
- `assets/21091116UG/default_cloud_21091116UG.json` (`2.9 KB`)
- `assets/21091116UI/default_cloud_21091116UI.json` (`2.9 KB`)
- `assets/2109119BC/default_cloud_2109119BC.json` (`29.1 KB`)
- `assets/2109119DG/default_cloud_2109119DG.json` (`29.9 KB`)
- `assets/2109119DI/default_cloud_2109119DI.json` (`29.9 KB`)
- `assets/21121210C/default_cloud_21121210C.json` (`94.0 KB`)
- `assets/21121210G/default_cloud_21121210G.json` (`193.1 KB`)
- `assets/2112123AC/default_cloud_2112123AC.json` (`38.0 KB`)
- `assets/2112123AG/default_cloud_2112123AG.json` (`43.6 KB`)
- `assets/22011211C/default_cloud_22011211C.json` (`13.7 KB`)
- `assets/2201122C/default_cloud_2201122C.json` (`100.4 KB`)
- `assets/2201122G/default_cloud_2201122G.json` (`64.4 KB`)
- `assets/2201123C/default_cloud_2201123C.json` (`113.0 KB`)
- `assets/2201123G/default_cloud_2201123G.json` (`65.3 KB`)
- `assets/22021211RC/default_cloud_22021211RC.json` (`36.3 KB`)
- `assets/22021211RG/default_cloud_22021211RG.json` (`45.7 KB`)
- `assets/22021211RI/default_cloud_22021211RI.json` (`45.7 KB`)
- `assets/2203121C/default_cloud_2203121C.json` (`130.5 KB`)
- `assets/2203129G/default_cloud_2203129G.json` (`20.9 KB`)
- `assets/22041211AC/default_cloud_22041211AC.json` (`3.5 KB`)
- `assets/22041216C/default_cloud_22041216C.json` (`17.2 KB`)
- `assets/22041216G/default_cloud_22041216G.json` (`19.4 KB`)
- `assets/22041216I/default_cloud_22041216I.json` (`19.4 KB`)
- `assets/22041216UC/default_cloud_22041216UC.json` (`17.2 KB`)
- `assets/22061218C/default_cloud_22061218C.json` (`114.4 KB`)
- `assets/2206122SC/default_cloud_2206122SC.json` (`236.8 KB`)
- `assets/2206123SC/default_cloud_2206123SC.json` (`172.6 KB`)
- `assets/22071212AG/default_cloud_22071212AG.json` (`18.3 KB`)
- `assets/2207122MC/default_cloud_2207122MC.json` (`46.2 KB`)
- `assets/22081212C/default_cloud_22081212C.json` (`277.6 KB`)
- `assets/22081212R/default_cloud_22081212R.json` (`179.8 KB`)

