# HyperOS & Android 14 System Package Architecture (`ruby`)

> Complete reverse-engineered package catalog for Xiaomi Redmi Note 12 Pro 5G (`ruby` / `ruby_id`, MT6877 Dimensity 1080) running HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`).

## Architecture Overview

The HyperOS operating system on the MediaTek Dimensity 1080 platform separates software responsibilities across distinct privilege rings and mount tiers:
1. **Core MIUI / HyperOS Subsystem (`miui_core`)**: System-level daemons (`com.miui.securitycenter`, `joyose`, `powerkeeper`, `xmsf`) running under `android.uid.system` or dedicated system UIDs. They control thermal management, power profiles, app startup, and security verification.
2. **Hardware Vendor Daemons (`hardware_vendor`)**: MediaTek HAL services and RIL daemons located in `/vendor` controlling the MT6877 baseband, MiraVision display engine, APU NeuroPilot, and sensor hub.
3. **System Framework (`system_framework`)**: Core Android and HyperOS UI and infrastructure packages (`com.android.systemui`, `com.android.settings`, Telecom, Providers).
4. **Multimedia Stack (`multimedia`)**: Camera application (`com.android.camera`), gallery, video editors, Dirac audio processing, and screen recorders.
5. **HyperOS Apps (`hyperos_apps`)**: Stock user-facing utilities (Notes, Weather, Calculator, Scanner, Themes).
6. **Google Mobile Services (`google_services`)**: GMS Core, Play Store, and Google system components.
7. **APEX Mainline Modules (`apex_modules`)**: Modular system runtime updates (`com.android.art`, `com.android.media`, etc.).

## Package Summary Statistics

| Category | Package Count | Primary Mount Tier | Description |
| :--- | :--- | :--- | :--- |
| [`miui_core`](#1-core-hyperos--miui-services) | `94` | `/system_ext`, `/product` | HyperOS security, battery, joyose, and cloud daemons |
| [`hardware_vendor`](#2-mediatek-mt6877-hardware-vendor-services) | `26` | `/vendor` | MediaTek MT6877 SoC HALs, RIL, IMS, APU, and sensors |
| [`system_framework`](#3-android--hyperos-system-framework) | `116` | `/system`, `/system_ext` | Android 14 OS framework, SystemUI, Settings, Providers |
| [`multimedia`](#4-multimedia--camera-stack) | `7` | `/product`, `/system` | Leica/IMX766 Camera, Gallery, Dirac Audio, Media |
| [`hyperos_apps`](#5-stock-hyperos-applications) | `9` | `/product` | Notes, Weather, Calculator, Themes, Scanner |
| [`google_services`](#6-google-mobile-services-gms) | `62` | `/product`, `/system_ext` | Play Services, Play Store, Carrier Services |
| [`apex_modules`](#7-apex-mainline-modules) | `28` | `/apex` | Modular Android Runtime and system core APEXes |

## 1. Core HyperOS & MIUI Services

| Package Name | UID | Version | Target SDK | Debloat Safety | Documentation |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `android.miui.home.launcher.res` | `10043` | `14` | `34` | `MODERATE_DEPENDENCY` | [android.miui.home.launcher.res](miui_core/android.miui.home.launcher.res/README.md) |
| `android.miui.overlay` | `10039` | `14` | `34` | `MODERATE_DEPENDENCY` | [android.miui.overlay](miui_core/android.miui.overlay/README.md) |
| `android.miui.overlay.telephony` | `10040` | `14` | `34` | `MODERATE_DEPENDENCY` | [android.miui.overlay.telephony](miui_core/android.miui.overlay.telephony/README.md) |
| `com.android.carrierconfig.overlay.miui` | `10036` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.carrierconfig.overlay.miui](miui_core/com.android.carrierconfig.overlay.miui/README.md) |
| `com.android.inputsettings.overlay.miui` | `10045` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.inputsettings.overlay.miui](miui_core/com.android.inputsettings.overlay.miui/README.md) |
| `com.android.networkstack.overlay.miui` | `10060` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.networkstack.overlay.miui](miui_core/com.android.networkstack.overlay.miui/README.md) |
| `com.android.phone.overlay.miui` | `10052` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.phone.overlay.miui](miui_core/com.android.phone.overlay.miui/README.md) |
| `com.android.providers.telephony.overlay.miui` | `10051` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.providers.telephony.overlay.miui](miui_core/com.android.providers.telephony.overlay.miui/README.md) |
| `com.android.server.telecom.overlay.miui` | `10050` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.server.telecom.overlay.miui](miui_core/com.android.server.telecom.overlay.miui/README.md) |
| `com.android.settings.overlay.miui` | `10047` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.settings.overlay.miui](miui_core/com.android.settings.overlay.miui/README.md) |
| `com.android.stk.overlay.miui` | `10073` | `1.0.3` | `34` | `MODERATE_DEPENDENCY` | [com.android.stk.overlay.miui](miui_core/com.android.stk.overlay.miui/README.md) |
| `com.android.systemui.overlay.miui` | `10049` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.systemui.overlay.miui](miui_core/com.android.systemui.overlay.miui/README.md) |
| `com.android.wifi.resources.xiaomi` | `10004` | `1.0` | `34` | `MODERATE_DEPENDENCY` | [com.android.wifi.resources.xiaomi](miui_core/com.android.wifi.resources.xiaomi/README.md) |
| `com.lbe.security.miui` | `10220` | `1.8.4` | `34` | `MODERATE_DEPENDENCY` | [com.lbe.security.miui](miui_core/com.lbe.security.miui/README.md) |
| `com.miui.accessibility` | `10140` | `V0.5.1.GL` | `34` | `MODERATE_DEPENDENCY` | [com.miui.accessibility](miui_core/com.miui.accessibility/README.md) |
| `com.miui.analytics` | `10169` | `6.33.0` | `36` | `SAFE_TO_DEBLOAT` | [com.miui.analytics](miui_core/com.miui.analytics/README.md) |
| `com.miui.aod` | `1000` | `RELEASE-2232.1.0.0-04282009` | `34` | `MODERATE_DEPENDENCY` | [com.miui.aod](miui_core/com.miui.aod/README.md) |
| `com.miui.backup` | `6100` | `6.5.5.9-OS2` | `34` | `MODERATE_DEPENDENCY` | [com.miui.backup](miui_core/com.miui.backup/README.md) |
| `com.miui.bugreport` | `1000` | `17.0.7.10` | `35` | `MODERATE_DEPENDENCY` | [com.miui.bugreport](miui_core/com.miui.bugreport/README.md) |
| `com.miui.cit` | `1000` | `1.8.0` | `36` | `MODERATE_DEPENDENCY` | [com.miui.cit](miui_core/com.miui.cit/README.md) |
| `com.miui.cleaner` | `10142` | `820.1.250814.release` | `34` | `MODERATE_DEPENDENCY` | [com.miui.cleaner](miui_core/com.miui.cleaner/README.md) |
| `com.miui.cloudbackup` | `10143` | `1.12.1.6.25.0` | `34` | `MODERATE_DEPENDENCY` | [com.miui.cloudbackup](miui_core/com.miui.cloudbackup/README.md) |
| `com.miui.cloudservice` | `10178` | `1.12.0.4.21` | `34` | `MODERATE_DEPENDENCY` | [com.miui.cloudservice](miui_core/com.miui.cloudservice/README.md) |
| `com.miui.core` | `10208` | `1.20.2.5-6` | `34` | `MODERATE_DEPENDENCY` | [com.miui.core](miui_core/com.miui.core/README.md) |
| `com.miui.core.internal.services` | `10046` | `2.0` | `31` | `MODERATE_DEPENDENCY` | [com.miui.core.internal.services](miui_core/com.miui.core.internal.services/README.md) |
| `com.miui.daemon` | `1000` | `2.1` | `33` | `MODERATE_DEPENDENCY` | [com.miui.daemon](miui_core/com.miui.daemon/README.md) |
| `com.miui.extraphoto` | `10134` | `1.8.7.1.0-global` | `33` | `MODERATE_DEPENDENCY` | [com.miui.extraphoto](miui_core/com.miui.extraphoto/README.md) |
| `com.miui.face` | `1000` | `1.37.3-A140027` | `34` | `MODERATE_DEPENDENCY` | [com.miui.face](miui_core/com.miui.face/README.md) |
| `com.miui.freeform` | `1000` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.miui.freeform](miui_core/com.miui.freeform/README.md) |
| `com.miui.global.packageinstaller` | `10175` | `3.9.4` | `36` | `MODERATE_DEPENDENCY` | [com.miui.global.packageinstaller](miui_core/com.miui.global.packageinstaller/README.md) |
| `com.miui.guardprovider` | `10183` | `3.0.1-20260708.1` | `36` | `MODERATE_DEPENDENCY` | [com.miui.guardprovider](miui_core/com.miui.guardprovider/README.md) |
| `com.miui.home` | `10147` | `RELEASE-5.39.31.10408-01142159` | `34` | `RISKY_ADVANCED_ONLY` | [com.miui.home](miui_core/com.miui.home/README.md) |
| `com.miui.mediaviewer` | `10190` | `v2025013002(MediaViewer-Global-ROM)` | `34` | `MODERATE_DEPENDENCY` | [com.miui.mediaviewer](miui_core/com.miui.mediaviewer/README.md) |
| `com.miui.micloudsync` | `10178` | `1.12.0.1.15` | `34` | `MODERATE_DEPENDENCY` | [com.miui.micloudsync](miui_core/com.miui.micloudsync/README.md) |
| `com.miui.miservice` | `10138` | `15.0.0.6.gb` | `34` | `MODERATE_DEPENDENCY` | [com.miui.miservice](miui_core/com.miui.miservice/README.md) |
| `com.miui.mishare.connectivity` | `10139` | `3.3.2.global` | `34` | `MODERATE_DEPENDENCY` | [com.miui.mishare.connectivity](miui_core/com.miui.mishare.connectivity/README.md) |
| `com.miui.misightservice` | `1000` | `0.9.5` | `34` | `MODERATE_DEPENDENCY` | [com.miui.misightservice](miui_core/com.miui.misightservice/README.md) |
| `com.miui.miwallpaper` | `10200` | `4.7.0-ALPHA-08061305` | `35` | `MODERATE_DEPENDENCY` | [com.miui.miwallpaper](miui_core/com.miui.miwallpaper/README.md) |
| `com.miui.miwallpaper.config.overlay` | `10031` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.miui.miwallpaper.config.overlay](miui_core/com.miui.miwallpaper.config.overlay/README.md) |
| `com.miui.miwallpaper.overlay` | `10041` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.miui.miwallpaper.overlay](miui_core/com.miui.miwallpaper.overlay/README.md) |
| `com.miui.miwallpaper.overlay.customize` | `10037` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.miui.miwallpaper.overlay.customize](miui_core/com.miui.miwallpaper.overlay.customize/README.md) |
| `com.miui.msa.global` | `10188` | `2024.01.02.00-release` | `34` | `SAFE_TO_DEBLOAT` | [com.miui.msa.global](miui_core/com.miui.msa.global/README.md) |
| `com.miui.notification` | `1000` | `1.1.6.76` | `34` | `MODERATE_DEPENDENCY` | [com.miui.notification](miui_core/com.miui.notification/README.md) |
| `com.miui.permissioncontroller.overlay` | `10044` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.miui.permissioncontroller.overlay](miui_core/com.miui.permissioncontroller.overlay/README.md) |
| `com.miui.phone.carriers.overlay.h3g` | `10026` | `1.0` | `34` | `MODERATE_DEPENDENCY` | [com.miui.phone.carriers.overlay.h3g](miui_core/com.miui.phone.carriers.overlay.h3g/README.md) |
| `com.miui.phone.carriers.overlay.vodafone` | `10066` | `1.0` | `34` | `MODERATE_DEPENDENCY` | [com.miui.phone.carriers.overlay.vodafone](miui_core/com.miui.phone.carriers.overlay.vodafone/README.md) |
| `com.miui.phrase` | `10180` | `4.0.9` | `34` | `MODERATE_DEPENDENCY` | [com.miui.phrase](miui_core/com.miui.phrase/README.md) |
| `com.miui.player` | `10146` | `9.38.01.060119i` | `36` | `MODERATE_DEPENDENCY` | [com.miui.player](miui_core/com.miui.player/README.md) |
| `com.miui.powerkeeper` | `1000` | `4.2.00` | `33` | `RISKY_ADVANCED_ONLY` | [com.miui.powerkeeper](miui_core/com.miui.powerkeeper/README.md) |
| `com.miui.qr` | `1000` | `2024_12_25_16_22` | `35` | `MODERATE_DEPENDENCY` | [com.miui.qr](miui_core/com.miui.qr/README.md) |
| `com.miui.rom` | `10084` | `1.11.0.0` | `34` | `MODERATE_DEPENDENCY` | [com.miui.rom](miui_core/com.miui.rom/README.md) |
| `com.miui.screenshot` | `10184` | `RELEASE-1.4.2.128-12042055` | `34` | `MODERATE_DEPENDENCY` | [com.miui.screenshot](miui_core/com.miui.screenshot/README.md) |
| `com.miui.securityadd` | `10185` | `9.11.96-251014.1.1` | `34` | `MODERATE_DEPENDENCY` | [com.miui.securityadd](miui_core/com.miui.securityadd/README.md) |
| `com.miui.securitycenter` | `1000` | `11.2.1-260701.1.1` | `34` | `RISKY_ADVANCED_ONLY` | [com.miui.securitycenter](miui_core/com.miui.securitycenter/README.md) |
| `com.miui.securitycore` | `1000` | `2.2.9-2-250408` | `34` | `MODERATE_DEPENDENCY` | [com.miui.securitycore](miui_core/com.miui.securitycore/README.md) |
| `com.miui.settings.rro.device.hide.statusbar.overlay` | `10063` | `1.0` | `34` | `MODERATE_DEPENDENCY` | [com.miui.settings.rro.device.hide.statusbar.overlay](miui_core/com.miui.settings.rro.device.hide.statusbar.overlay/README.md) |
| `com.miui.settings.rro.device.type.overlay` | `10065` | `1.0` | `34` | `MODERATE_DEPENDENCY` | [com.miui.settings.rro.device.type.overlay](miui_core/com.miui.settings.rro.device.type.overlay/README.md) |
| `com.miui.system` | `10241` | `1.15.0.0` | `33` | `MODERATE_DEPENDENCY` | [com.miui.system](miui_core/com.miui.system/README.md) |
| `com.miui.system.overlay` | `10048` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.miui.system.overlay](miui_core/com.miui.system.overlay/README.md) |
| `com.miui.systemui.carriers.overlay` | `10032` | `1.0` | `34` | `MODERATE_DEPENDENCY` | [com.miui.systemui.carriers.overlay](miui_core/com.miui.systemui.carriers.overlay/README.md) |
| `com.miui.systemui.devices.overlay` | `10008` | `1.0` | `34` | `MODERATE_DEPENDENCY` | [com.miui.systemui.devices.overlay](miui_core/com.miui.systemui.devices.overlay/README.md) |
| `com.miui.systemui.overlay.devices.android` | `10005` | `1.0` | `34` | `MODERATE_DEPENDENCY` | [com.miui.systemui.overlay.devices.android](miui_core/com.miui.systemui.overlay.devices.android/README.md) |
| `com.miui.touchassistant` | `1000` | `15.4.0.1.0` | `35` | `MODERATE_DEPENDENCY` | [com.miui.touchassistant](miui_core/com.miui.touchassistant/README.md) |
| `com.miui.vsimcore` | `1001` | `1.1.0` | `35` | `MODERATE_DEPENDENCY` | [com.miui.vsimcore](miui_core/com.miui.vsimcore/README.md) |
| `com.miui.wallpaper.overlay` | `10042` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.miui.wallpaper.overlay](miui_core/com.miui.wallpaper.overlay/README.md) |
| `com.miui.wallpaper.overlay.customize` | `10038` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.miui.wallpaper.overlay.customize](miui_core/com.miui.wallpaper.overlay.customize/README.md) |
| `com.miui.yellowpage` | `10162` | `16.202505080` | `34` | `SAFE_TO_DEBLOAT` | [com.miui.yellowpage](miui_core/com.miui.yellowpage/README.md) |
| `com.miuix.editor` | `10238` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.miuix.editor](miui_core/com.miuix.editor/README.md) |
| `com.tencent.soter.soterserver` | `10126` | `12` | `32` | `MODERATE_DEPENDENCY` | [com.tencent.soter.soterserver](miui_core/com.tencent.soter.soterserver/README.md) |
| `com.xiaomi.account` | `10189` | `RG-26.10.10.00` | `36` | `MODERATE_DEPENDENCY` | [com.xiaomi.account](miui_core/com.xiaomi.account/README.md) |
| `com.xiaomi.aiasst.vision` | `1000` | `0.0.0` | `34` | `MODERATE_DEPENDENCY` | [com.xiaomi.aiasst.vision](miui_core/com.xiaomi.aiasst.vision/README.md) |
| `com.xiaomi.aicr` | `10141` | `2.3.2-2025041415` | `34` | `MODERATE_DEPENDENCY` | [com.xiaomi.aicr](miui_core/com.xiaomi.aicr/README.md) |
| `com.xiaomi.android.overlay.ruby` | `10077` | `12` | `31` | `MODERATE_DEPENDENCY` | [com.xiaomi.android.overlay.ruby](miui_core/com.xiaomi.android.overlay.ruby/README.md) |
| `com.xiaomi.barrage` | `1000` | `1.1.9` | `34` | `MODERATE_DEPENDENCY` | [com.xiaomi.barrage](miui_core/com.xiaomi.barrage/README.md) |
| `com.xiaomi.bluetooth` | `1002` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.xiaomi.bluetooth](miui_core/com.xiaomi.bluetooth/README.md) |
| `com.xiaomi.discover` | `10187` | `26.10.21.892` | `36` | `SAFE_TO_DEBLOAT` | [com.xiaomi.discover](miui_core/com.xiaomi.discover/README.md) |
| `com.xiaomi.finddevice` | `6110` | `20.0.1` | `33` | `MODERATE_DEPENDENCY` | [com.xiaomi.finddevice](miui_core/com.xiaomi.finddevice/README.md) |
| `com.xiaomi.glgm` | `10210` | `3.6.7.9` | `34` | `MODERATE_DEPENDENCY` | [com.xiaomi.glgm](miui_core/com.xiaomi.glgm/README.md) |
| `com.xiaomi.joyose` | `1000` | `2.4.45` | `34` | `RISKY_ADVANCED_ONLY` | [com.xiaomi.joyose](miui_core/com.xiaomi.joyose/README.md) |
| `com.xiaomi.mi_connect_service` | `1000` | `4.2.215.10` | `34` | `MODERATE_DEPENDENCY` | [com.xiaomi.mi_connect_service](miui_core/com.xiaomi.mi_connect_service/README.md) |
| `com.xiaomi.micloud.sdk` | `10226` | `2.0.0.0` | `34` | `MODERATE_DEPENDENCY` | [com.xiaomi.micloud.sdk](miui_core/com.xiaomi.micloud.sdk/README.md) |
| `com.xiaomi.mipicks` | `10215` | `39.6.6.1` | `35` | `SAFE_TO_DEBLOAT` | [com.xiaomi.mipicks](miui_core/com.xiaomi.mipicks/README.md) |
| `com.xiaomi.mircs` | `10160` | `15.0.0.2` | `34` | `MODERATE_DEPENDENCY` | [com.xiaomi.mircs](miui_core/com.xiaomi.mircs/README.md) |
| `com.xiaomi.mirror` | `1000` | `global-16.00.30.3` | `34` | `MODERATE_DEPENDENCY` | [com.xiaomi.mirror](miui_core/com.xiaomi.mirror/README.md) |
| `com.xiaomi.misettings` | `1000` | `14.232.92.7360-phone` | `34` | `MODERATE_DEPENDENCY` | [com.xiaomi.misettings](miui_core/com.xiaomi.misettings/README.md) |
| `com.xiaomi.mtb` | `1000` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.xiaomi.mtb](miui_core/com.xiaomi.mtb/README.md) |
| `com.xiaomi.payment` | `10214` | `1.13.0-global` | `34` | `MODERATE_DEPENDENCY` | [com.xiaomi.payment](miui_core/com.xiaomi.payment/README.md) |
| `com.xiaomi.phone.overlay` | `10035` | `1.0.3` | `34` | `MODERATE_DEPENDENCY` | [com.xiaomi.phone.overlay](miui_core/com.xiaomi.phone.overlay/README.md) |
| `com.xiaomi.simactivate.service` | `10195` | `26.08.04-R` | `36` | `MODERATE_DEPENDENCY` | [com.xiaomi.simactivate.service](miui_core/com.xiaomi.simactivate.service/README.md) |
| `com.xiaomi.trustservice` | `1000` | `1.2.241203` | `34` | `MODERATE_DEPENDENCY` | [com.xiaomi.trustservice](miui_core/com.xiaomi.trustservice/README.md) |
| `com.xiaomi.ugd` | `10207` | `1.2.1` | `34` | `MODERATE_DEPENDENCY` | [com.xiaomi.ugd](miui_core/com.xiaomi.ugd/README.md) |
| `com.xiaomi.xmsf` | `10202` | `6.2.67-G` | `36` | `MODERATE_DEPENDENCY` | [com.xiaomi.xmsf](miui_core/com.xiaomi.xmsf/README.md) |
| `com.xiaomi.xmsfkeeper` | `10201` | `1.0.6` | `34` | `MODERATE_DEPENDENCY` | [com.xiaomi.xmsfkeeper](miui_core/com.xiaomi.xmsfkeeper/README.md) |
| `miui.systemui.plugin` | `1000` | `15.5.3.92.0` | `34` | `MODERATE_DEPENDENCY` | [miui.systemui.plugin](miui_core/miui.systemui.plugin/README.md) |

## 2. MediaTek MT6877 Hardware Vendor Services

| Package Name | UID | Version | Target SDK | Debloat Safety | Documentation |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `com.mediatek` | `1000` | `14` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.mediatek](hardware_vendor/com.mediatek/README.md) |
| `com.mediatek.FrameworkResOverlayExt` | `10076` | `12` | `31` | `CRITICAL_DO_NOT_REMOVE` | [com.mediatek.FrameworkResOverlayExt](hardware_vendor/com.mediatek.FrameworkResOverlayExt/README.md) |
| `com.mediatek.MtkSettingsResOverlay` | `10078` | `12` | `31` | `CRITICAL_DO_NOT_REMOVE` | [com.mediatek.MtkSettingsResOverlay](hardware_vendor/com.mediatek.MtkSettingsResOverlay/README.md) |
| `com.mediatek.SettingsProviderResOverlay` | `10079` | `12` | `31` | `CRITICAL_DO_NOT_REMOVE` | [com.mediatek.SettingsProviderResOverlay](hardware_vendor/com.mediatek.SettingsProviderResOverlay/README.md) |
| `com.mediatek.atci.service` | `1000` | `1.0` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.mediatek.atci.service](hardware_vendor/com.mediatek.atci.service/README.md) |
| `com.mediatek.batterywarning` | `10231` | `14` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.mediatek.batterywarning](hardware_vendor/com.mediatek.batterywarning/README.md) |
| `com.mediatek.callrecorder` | `10216` | `14` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.mediatek.callrecorder](hardware_vendor/com.mediatek.callrecorder/README.md) |
| `com.mediatek.capctrl.service` | `1001` | `14` | `33` | `CRITICAL_DO_NOT_REMOVE` | [com.mediatek.capctrl.service](hardware_vendor/com.mediatek.capctrl.service/README.md) |
| `com.mediatek.cellbroadcastuiresoverlay` | `10075` | `1.0` | `31` | `CRITICAL_DO_NOT_REMOVE` | [com.mediatek.cellbroadcastuiresoverlay](hardware_vendor/com.mediatek.cellbroadcastuiresoverlay/README.md) |
| `com.mediatek.duraspeed` | `10221` | `3.0` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.mediatek.duraspeed](hardware_vendor/com.mediatek.duraspeed/README.md) |
| `com.mediatek.engineermode` | `10235` | `1.0` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.mediatek.engineermode](hardware_vendor/com.mediatek.engineermode/README.md) |
| `com.mediatek.frameworkresoverlay` | `10083` | `12` | `31` | `CRITICAL_DO_NOT_REMOVE` | [com.mediatek.frameworkresoverlay](hardware_vendor/com.mediatek.frameworkresoverlay/README.md) |
| `com.mediatek.gbaservice` | `1001` | `14` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.mediatek.gbaservice](hardware_vendor/com.mediatek.gbaservice/README.md) |
| `com.mediatek.ims` | `1001` | `14` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.mediatek.ims](hardware_vendor/com.mediatek.ims/README.md) |
| `com.mediatek.lbs.em2.ui` | `10234` | `1.0` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.mediatek.lbs.em2.ui](hardware_vendor/com.mediatek.lbs.em2.ui/README.md) |
| `com.mediatek.location.lppe.main` | `1000` | `1.0` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.mediatek.location.lppe.main](hardware_vendor/com.mediatek.location.lppe.main/README.md) |
| `com.mediatek.mdmconfig` | `10233` | `14` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.mediatek.mdmconfig](hardware_vendor/com.mediatek.mdmconfig/README.md) |
| `com.mediatek.mdmlsample` | `10236` | `14` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.mediatek.mdmlsample](hardware_vendor/com.mediatek.mdmlsample/README.md) |
| `com.mediatek.miravision.ui` | `10237` | `14` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.mediatek.miravision.ui](hardware_vendor/com.mediatek.miravision.ui/README.md) |
| `com.mediatek.smartratswitch.service` | `1001` | `14` | `33` | `CRITICAL_DO_NOT_REMOVE` | [com.mediatek.smartratswitch.service](hardware_vendor/com.mediatek.smartratswitch.service/README.md) |
| `com.mediatek.systemuiresoverlay` | `10081` | `12` | `31` | `CRITICAL_DO_NOT_REMOVE` | [com.mediatek.systemuiresoverlay](hardware_vendor/com.mediatek.systemuiresoverlay/README.md) |
| `com.mediatek.telephony` | `1001` | `14` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.mediatek.telephony](hardware_vendor/com.mediatek.telephony/README.md) |
| `com.mediatek.voicecommand` | `1000` | `1.0` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.mediatek.voicecommand](hardware_vendor/com.mediatek.voicecommand/README.md) |
| `com.mediatek.voiceunlock` | `10229` | `14` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.mediatek.voiceunlock](hardware_vendor/com.mediatek.voiceunlock/README.md) |
| `com.mediatek.ygps` | `10239` | `1.1` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.mediatek.ygps](hardware_vendor/com.mediatek.ygps/README.md) |
| `com.xiaomi.touchservice` | `1000` | `14` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.xiaomi.touchservice](hardware_vendor/com.xiaomi.touchservice/README.md) |

## 3. Android & HyperOS System Framework

| Package Name | UID | Version | Target SDK | Debloat Safety | Documentation |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `android` | `1000` | `14` | `34` | `CRITICAL_DO_NOT_REMOVE` | [android](system_framework/android/README.md) |
| `android.aosp.overlay` | `10000` | `14` | `34` | `MODERATE_DEPENDENCY` | [android.aosp.overlay](system_framework/android.aosp.overlay/README.md) |
| `android.aosp.overlay.telephony` | `10003` | `14` | `34` | `MODERATE_DEPENDENCY` | [android.aosp.overlay.telephony](system_framework/android.aosp.overlay.telephony/README.md) |
| `android.autoinstalls.config.Xiaomi.model` | `10194` | `1001` | `33` | `MODERATE_DEPENDENCY` | [android.autoinstalls.config.Xiaomi.model](system_framework/android.autoinstalls.config.Xiaomi.model/README.md) |
| `com.android.apps.tag` | `10104` | `1.1` | `34` | `MODERATE_DEPENDENCY` | [com.android.apps.tag](system_framework/com.android.apps.tag/README.md) |
| `com.android.backupconfirm` | `10086` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.backupconfirm](system_framework/com.android.backupconfirm/README.md) |
| `com.android.bips` | `10088` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.bips](system_framework/com.android.bips/README.md) |
| `com.android.bluetooth.overlay` | `10001` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.bluetooth.overlay](system_framework/com.android.bluetooth.overlay/README.md) |
| `com.android.bluetoothmidiservice` | `10106` | `14` | `30` | `MODERATE_DEPENDENCY` | [com.android.bluetoothmidiservice](system_framework/com.android.bluetoothmidiservice/README.md) |
| `com.android.bookmarkprovider` | `10107` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.bookmarkprovider](system_framework/com.android.bookmarkprovider/README.md) |
| `com.android.calllogbackup` | `10085` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.calllogbackup](system_framework/com.android.calllogbackup/README.md) |
| `com.android.carrierconfig` | `10217` | `1.0.0` | `34` | `MODERATE_DEPENDENCY` | [com.android.carrierconfig](system_framework/com.android.carrierconfig/README.md) |
| `com.android.carrierdefaultapp` | `10110` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.carrierdefaultapp](system_framework/com.android.carrierdefaultapp/README.md) |
| `com.android.cellbroadcastreceiver` | `10089` | `R-initial` | `34` | `MODERATE_DEPENDENCY` | [com.android.cellbroadcastreceiver](system_framework/com.android.cellbroadcastreceiver/README.md) |
| `com.android.certinstaller` | `10111` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.certinstaller](system_framework/com.android.certinstaller/README.md) |
| `com.android.companiondevicemanager` | `10114` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.companiondevicemanager](system_framework/com.android.companiondevicemanager/README.md) |
| `com.android.contacts` | `10159` | `16.6.5.15` | `34` | `MODERATE_DEPENDENCY` | [com.android.contacts](system_framework/com.android.contacts/README.md) |
| `com.android.credentialmanager` | `10090` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.credentialmanager](system_framework/com.android.credentialmanager/README.md) |
| `com.android.dreams.basic` | `10109` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.dreams.basic](system_framework/com.android.dreams.basic/README.md) |
| `com.android.dynsystem` | `1000` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.dynsystem](system_framework/com.android.dynsystem/README.md) |
| `com.android.egg` | `10112` | `1.0` | `34` | `MODERATE_DEPENDENCY` | [com.android.egg](system_framework/com.android.egg/README.md) |
| `com.android.emergency` | `10223` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.emergency](system_framework/com.android.emergency/README.md) |
| `com.android.externalstorage` | `10091` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.externalstorage](system_framework/com.android.externalstorage/README.md) |
| `com.android.htmlviewer` | `10095` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.htmlviewer](system_framework/com.android.htmlviewer/README.md) |
| `com.android.incallui` | `10157` | `4.0.1.147` | `34` | `MODERATE_DEPENDENCY` | [com.android.incallui](system_framework/com.android.incallui/README.md) |
| `com.android.inputdevices` | `1000` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.inputdevices](system_framework/com.android.inputdevices/README.md) |
| `com.android.intentresolver` | `10096` | `2021-11` | `34` | `MODERATE_DEPENDENCY` | [com.android.intentresolver](system_framework/com.android.intentresolver/README.md) |
| `com.android.internal.display.cutout.emulation.corner` | `10009` | `1.0` | `34` | `MODERATE_DEPENDENCY` | [com.android.internal.display.cutout.emulation.corner](system_framework/com.android.internal.display.cutout.emulation.corner/README.md) |
| `com.android.internal.display.cutout.emulation.double` | `10007` | `1.0` | `34` | `MODERATE_DEPENDENCY` | [com.android.internal.display.cutout.emulation.double](system_framework/com.android.internal.display.cutout.emulation.double/README.md) |
| `com.android.internal.display.cutout.emulation.hole` | `10011` | `1.0` | `34` | `MODERATE_DEPENDENCY` | [com.android.internal.display.cutout.emulation.hole](system_framework/com.android.internal.display.cutout.emulation.hole/README.md) |
| `com.android.internal.display.cutout.emulation.tall` | `10010` | `1.0` | `34` | `MODERATE_DEPENDENCY` | [com.android.internal.display.cutout.emulation.tall](system_framework/com.android.internal.display.cutout.emulation.tall/README.md) |
| `com.android.internal.display.cutout.emulation.waterfall` | `10016` | `1.0` | `34` | `MODERATE_DEPENDENCY` | [com.android.internal.display.cutout.emulation.waterfall](system_framework/com.android.internal.display.cutout.emulation.waterfall/README.md) |
| `com.android.internal.systemui.navbar.gestural` | `10056` | `1.0` | `34` | `MODERATE_DEPENDENCY` | [com.android.internal.systemui.navbar.gestural](system_framework/com.android.internal.systemui.navbar.gestural/README.md) |
| `com.android.internal.systemui.navbar.gestural_extra_wide_back` | `10057` | `1.0` | `34` | `MODERATE_DEPENDENCY` | [com.android.internal.systemui.navbar.gestural_extra_wide_back](system_framework/com.android.internal.systemui.navbar.gestural_extra_wide_back/README.md) |
| `com.android.internal.systemui.navbar.gestural_narrow_back` | `10058` | `1.0` | `34` | `MODERATE_DEPENDENCY` | [com.android.internal.systemui.navbar.gestural_narrow_back](system_framework/com.android.internal.systemui.navbar.gestural_narrow_back/README.md) |
| `com.android.internal.systemui.navbar.gestural_wide_back` | `10059` | `1.0` | `34` | `MODERATE_DEPENDENCY` | [com.android.internal.systemui.navbar.gestural_wide_back](system_framework/com.android.internal.systemui.navbar.gestural_wide_back/README.md) |
| `com.android.internal.systemui.navbar.threebutton` | `10055` | `1.0` | `34` | `MODERATE_DEPENDENCY` | [com.android.internal.systemui.navbar.threebutton](system_framework/com.android.internal.systemui.navbar.threebutton/README.md) |
| `com.android.internal.systemui.navbar.transparent` | `10064` | `1.0` | `34` | `MODERATE_DEPENDENCY` | [com.android.internal.systemui.navbar.transparent](system_framework/com.android.internal.systemui.navbar.transparent/README.md) |
| `com.android.keychain` | `1000` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.keychain](system_framework/com.android.keychain/README.md) |
| `com.android.localtransport` | `1000` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.localtransport](system_framework/com.android.localtransport/README.md) |
| `com.android.location.fused` | `1000` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.location.fused](system_framework/com.android.location.fused/README.md) |
| `com.android.managedprovisioning` | `10098` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.managedprovisioning](system_framework/com.android.managedprovisioning/README.md) |
| `com.android.managedprovisioning.overlay` | `10028` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.managedprovisioning.overlay](system_framework/com.android.managedprovisioning.overlay/README.md) |
| `com.android.mms` | `10167` | `15.0.1.0` | `34` | `MODERATE_DEPENDENCY` | [com.android.mms](system_framework/com.android.mms/README.md) |
| `com.android.mms.service` | `1001` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.mms.service](system_framework/com.android.mms.service/README.md) |
| `com.android.mtp` | `10092` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.mtp](system_framework/com.android.mtp/README.md) |
| `com.android.musicfx` | `10099` | `1.4` | `34` | `MODERATE_DEPENDENCY` | [com.android.musicfx](system_framework/com.android.musicfx/README.md) |
| `com.android.networkstack.tethering.inprocess.overlay` | `10122` | `12` | `31` | `MODERATE_DEPENDENCY` | [com.android.networkstack.tethering.inprocess.overlay](system_framework/com.android.networkstack.tethering.inprocess.overlay/README.md) |
| `com.android.networkstack.tethering.overlay` | `10127` | `12` | `31` | `MODERATE_DEPENDENCY` | [com.android.networkstack.tethering.overlay](system_framework/com.android.networkstack.tethering.overlay/README.md) |
| `com.android.nfc` | `1027` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.nfc](system_framework/com.android.nfc/README.md) |
| `com.android.ons` | `1001` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.ons](system_framework/com.android.ons/README.md) |
| `com.android.overlay.gmscontactprovider` | `10022` | `1.0` | `34` | `MODERATE_DEPENDENCY` | [com.android.overlay.gmscontactprovider](system_framework/com.android.overlay.gmscontactprovider/README.md) |
| `com.android.overlay.gmssettingprovider` | `10024` | `1.0` | `34` | `MODERATE_DEPENDENCY` | [com.android.overlay.gmssettingprovider](system_framework/com.android.overlay.gmssettingprovider/README.md) |
| `com.android.overlay.gmssettings` | `10021` | `1.0` | `34` | `MODERATE_DEPENDENCY` | [com.android.overlay.gmssettings](system_framework/com.android.overlay.gmssettings/README.md) |
| `com.android.overlay.gmstelecomm` | `10071` | `1.0` | `40` | `MODERATE_DEPENDENCY` | [com.android.overlay.gmstelecomm](system_framework/com.android.overlay.gmstelecomm/README.md) |
| `com.android.overlay.gmstelephony` | `10072` | `1.0` | `40` | `MODERATE_DEPENDENCY` | [com.android.overlay.gmstelephony](system_framework/com.android.overlay.gmstelephony/README.md) |
| `com.android.overlay.systemui` | `10020` | `1.0` | `34` | `MODERATE_DEPENDENCY` | [com.android.overlay.systemui](system_framework/com.android.overlay.systemui/README.md) |
| `com.android.pacprocessor` | `10118` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.pacprocessor](system_framework/com.android.pacprocessor/README.md) |
| `com.android.phone` | `1001` | `14` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.android.phone](system_framework/com.android.phone/README.md) |
| `com.android.printspooler` | `10240` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.printspooler](system_framework/com.android.printspooler/README.md) |
| `com.android.providers.blockednumber` | `10085` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.providers.blockednumber](system_framework/com.android.providers.blockednumber/README.md) |
| `com.android.providers.contacts` | `10085` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.providers.contacts](system_framework/com.android.providers.contacts/README.md) |
| `com.android.providers.downloads` | `10092` | `22.11.14.106` | `33` | `MODERATE_DEPENDENCY` | [com.android.providers.downloads](system_framework/com.android.providers.downloads/README.md) |
| `com.android.providers.downloads.ui` | `10092` | `24.09.06.106` | `34` | `MODERATE_DEPENDENCY` | [com.android.providers.downloads.ui](system_framework/com.android.providers.downloads.ui/README.md) |
| `com.android.providers.media` | `10092` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.providers.media](system_framework/com.android.providers.media/README.md) |
| `com.android.providers.partnerbookmarks` | `10117` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.providers.partnerbookmarks](system_framework/com.android.providers.partnerbookmarks/README.md) |
| `com.android.providers.settings` | `1000` | `14` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.android.providers.settings](system_framework/com.android.providers.settings/README.md) |
| `com.android.providers.settings.overlay` | `10062` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.providers.settings.overlay](system_framework/com.android.providers.settings.overlay/README.md) |
| `com.android.providers.telephony` | `1001` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.providers.telephony](system_framework/com.android.providers.telephony/README.md) |
| `com.android.providers.userdictionary` | `10085` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.providers.userdictionary](system_framework/com.android.providers.userdictionary/README.md) |
| `com.android.provision` | `1000` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.provision](system_framework/com.android.provision/README.md) |
| `com.android.proxyhandler` | `10100` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.proxyhandler](system_framework/com.android.proxyhandler/README.md) |
| `com.android.se` | `1068` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.se](system_framework/com.android.se/README.md) |
| `com.android.server.telecom` | `1000` | `14` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.android.server.telecom](system_framework/com.android.server.telecom/README.md) |
| `com.android.settings` | `1000` | `14` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.android.settings](system_framework/com.android.settings/README.md) |
| `com.android.settings.intelligence` | `10150` | `14` | `31` | `MODERATE_DEPENDENCY` | [com.android.settings.intelligence](system_framework/com.android.settings.intelligence/README.md) |
| `com.android.sharedstoragebackup` | `10101` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.sharedstoragebackup](system_framework/com.android.sharedstoragebackup/README.md) |
| `com.android.shell` | `2000` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.shell](system_framework/com.android.shell/README.md) |
| `com.android.simappdialog` | `10119` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.simappdialog](system_framework/com.android.simappdialog/README.md) |
| `com.android.soundpicker` | `10092` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.soundpicker](system_framework/com.android.soundpicker/README.md) |
| `com.android.statementservice` | `10102` | `1.0` | `29` | `MODERATE_DEPENDENCY` | [com.android.statementservice](system_framework/com.android.statementservice/README.md) |
| `com.android.stk` | `1001` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.stk](system_framework/com.android.stk/README.md) |
| `com.android.storagemanager` | `10230` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.storagemanager](system_framework/com.android.storagemanager/README.md) |
| `com.android.systemui` | `1000` | `20230316.0` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.android.systemui](system_framework/com.android.systemui/README.md) |
| `com.android.systemui.accessibility.accessibilitymenu` | `10218` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.systemui.accessibility.accessibilitymenu](system_framework/com.android.systemui.accessibility.accessibilitymenu/README.md) |
| `com.android.systemui.gesture.line.overlay` | `10013` | `1.0` | `34` | `MODERATE_DEPENDENCY` | [com.android.systemui.gesture.line.overlay](system_framework/com.android.systemui.gesture.line.overlay/README.md) |
| `com.android.systemui.navigation.bar.overlay` | `10014` | `1.0` | `34` | `MODERATE_DEPENDENCY` | [com.android.systemui.navigation.bar.overlay](system_framework/com.android.systemui.navigation.bar.overlay/README.md) |
| `com.android.traceur` | `10120` | `1.0` | `33` | `MODERATE_DEPENDENCY` | [com.android.traceur](system_framework/com.android.traceur/README.md) |
| `com.android.updater` | `6102` | `8.9.5` | `35` | `MODERATE_DEPENDENCY` | [com.android.updater](system_framework/com.android.updater/README.md) |
| `com.android.vpndialogs` | `10224` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.vpndialogs](system_framework/com.android.vpndialogs/README.md) |
| `com.android.wallpaper.livepicker` | `10097` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.wallpaper.livepicker](system_framework/com.android.wallpaper.livepicker/README.md) |
| `com.android.wallpaperbackup` | `1000` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.wallpaperbackup](system_framework/com.android.wallpaperbackup/README.md) |
| `com.android.wallpapercropper` | `10228` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.wallpapercropper](system_framework/com.android.wallpapercropper/README.md) |
| `com.android.wallpaperpicker` | `10193` | `1.0` | `28` | `MODERATE_DEPENDENCY` | [com.android.wallpaperpicker](system_framework/com.android.wallpaperpicker/README.md) |
| `com.android.wifi.dialog` | `10225` | `14` | `33` | `MODERATE_DEPENDENCY` | [com.android.wifi.dialog](system_framework/com.android.wifi.dialog/README.md) |
| `com.android.wifi.mainline.resources.overlay` | `10082` | `1.0` | `31` | `MODERATE_DEPENDENCY` | [com.android.wifi.mainline.resources.overlay](system_framework/com.android.wifi.mainline.resources.overlay/README.md) |
| `com.android.wifi.resources.overlay` | `10080` | `1.0` | `31` | `MODERATE_DEPENDENCY` | [com.android.wifi.resources.overlay](system_framework/com.android.wifi.resources.overlay/README.md) |
| `com.android.wifi.system.mainline.resources.overlay` | `10067` | `1.0` | `34` | `MODERATE_DEPENDENCY` | [com.android.wifi.system.mainline.resources.overlay](system_framework/com.android.wifi.system.mainline.resources.overlay/README.md) |
| `com.android.wifi.system.resources.overlay` | `10068` | `1.0` | `34` | `MODERATE_DEPENDENCY` | [com.android.wifi.system.resources.overlay](system_framework/com.android.wifi.system.resources.overlay/README.md) |
| `com.bsp.catchlog` | `1000` | `1.4.8` | `35` | `MODERATE_DEPENDENCY` | [com.bsp.catchlog](system_framework/com.bsp.catchlog/README.md) |
| `com.debug.loggerui` | `10232` | `6.2.0` | `34` | `MODERATE_DEPENDENCY` | [com.debug.loggerui](system_framework/com.debug.loggerui/README.md) |
| `com.facebook.appmanager` | `10121` | `141.0.76` | `37` | `MODERATE_DEPENDENCY` | [com.facebook.appmanager](system_framework/com.facebook.appmanager/README.md) |
| `com.facebook.services` | `10105` | `98.0.18` | `33` | `MODERATE_DEPENDENCY` | [com.facebook.services](system_framework/com.facebook.services/README.md) |
| `com.facebook.system` | `10103` | `141.0.76` | `37` | `MODERATE_DEPENDENCY` | [com.facebook.system](system_framework/com.facebook.system/README.md) |
| `com.fido.asm` | `10171` | `1.0.240930.1` | `33` | `MODERATE_DEPENDENCY` | [com.fido.asm](system_framework/com.fido.asm/README.md) |
| `com.fingerprints.sensortesttool` | `10128` | `3.54` | `31` | `MODERATE_DEPENDENCY` | [com.fingerprints.sensortesttool](system_framework/com.fingerprints.sensortesttool/README.md) |
| `com.goodix.gftest` | `10172` | `1.1.01` | `30` | `MODERATE_DEPENDENCY` | [com.goodix.gftest](system_framework/com.goodix.gftest/README.md) |
| `com.mi.android.globalFileexplorer` | `10182` | `V1-240037` | `34` | `MODERATE_DEPENDENCY` | [com.mi.android.globalFileexplorer](system_framework/com.mi.android.globalFileexplorer/README.md) |
| `com.mi.globalbrowser` | `10161` | `14.39.0.3-gn` | `35` | `MODERATE_DEPENDENCY` | [com.mi.globalbrowser](system_framework/com.mi.globalbrowser/README.md) |
| `com.mi.globallayout` | `10181` | `3.1.0.60` | `35` | `MODERATE_DEPENDENCY` | [com.mi.globallayout](system_framework/com.mi.globallayout/README.md) |
| `com.milink.service` | `10192` | `16.1.7.0.2509111903-global` | `34` | `MODERATE_DEPENDENCY` | [com.milink.service](system_framework/com.milink.service/README.md) |
| `com.modemdebug` | `1000` | `3.0` | `34` | `MODERATE_DEPENDENCY` | [com.modemdebug](system_framework/com.modemdebug/README.md) |
| `com.trustonic.teeservice` | `1000` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.trustonic.teeservice](system_framework/com.trustonic.teeservice/README.md) |
| `com.wdstechnology.android.kryten` | `10219` | `1.0.0` | `33` | `MODERATE_DEPENDENCY` | [com.wdstechnology.android.kryten](system_framework/com.wdstechnology.android.kryten/README.md) |
| `org.ifaa.aidl.manager` | `10125` | `12` | `32` | `MODERATE_DEPENDENCY` | [org.ifaa.aidl.manager](system_framework/org.ifaa.aidl.manager/README.md) |
| `org.mipay.android.manager` | `10123` | `12` | `32` | `MODERATE_DEPENDENCY` | [org.mipay.android.manager](system_framework/org.mipay.android.manager/README.md) |

## 4. Multimedia & Camera Stack

| Package Name | UID | Version | Target SDK | Debloat Safety | Documentation |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `com.android.camera` | `10149` | `5.1.001370.1` | `34` | `MODERATE_DEPENDENCY` | [com.android.camera](multimedia/com.android.camera/README.md) |
| `com.android.cameraextensions` | `10108` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.android.cameraextensions](multimedia/com.android.cameraextensions/README.md) |
| `com.miui.audiomonitor` | `1000` | `14` | `34` | `MODERATE_DEPENDENCY` | [com.miui.audiomonitor](multimedia/com.miui.audiomonitor/README.md) |
| `com.miui.gallery` | `10145` | `4.2.3.7-global` | `34` | `MODERATE_DEPENDENCY` | [com.miui.gallery](multimedia/com.miui.gallery/README.md) |
| `com.miui.misound` | `10191` | `2.0` | `34` | `MODERATE_DEPENDENCY` | [com.miui.misound](multimedia/com.miui.misound/README.md) |
| `com.miui.videoplayer` | `10163` | `2025022508(MiVideo-GROM)` | `34` | `MODERATE_DEPENDENCY` | [com.miui.videoplayer](multimedia/com.miui.videoplayer/README.md) |
| `com.xiaomi.cameratools` | `10170` | `24.01.08.0` | `33` | `MODERATE_DEPENDENCY` | [com.xiaomi.cameratools](multimedia/com.xiaomi.cameratools/README.md) |

## 5. Stock HyperOS Applications

| Package Name | UID | Version | Target SDK | Debloat Safety | Documentation |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `com.android.deskclock` | `10179` | `16.55.0` | `35` | `SAFE_TO_DEBLOAT` | [com.android.deskclock](hyperos_apps/com.android.deskclock/README.md) |
| `com.android.providers.calendar` | `10087` | `13.0.1.2` | `34` | `SAFE_TO_DEBLOAT` | [com.android.providers.calendar](hyperos_apps/com.android.providers.calendar/README.md) |
| `com.android.role.notes.enabled` | `10061` | `1.0` | `34` | `SAFE_TO_DEBLOAT` | [com.android.role.notes.enabled](hyperos_apps/com.android.role.notes.enabled/README.md) |
| `com.android.theme.font.notoserifsource` | `10012` | `1.0` | `34` | `SAFE_TO_DEBLOAT` | [com.android.theme.font.notoserifsource](hyperos_apps/com.android.theme.font.notoserifsource/README.md) |
| `com.android.thememanager` | `6101` | `2.15.10.21-global` | `35` | `SAFE_TO_DEBLOAT` | [com.android.thememanager](hyperos_apps/com.android.thememanager/README.md) |
| `com.android.thememanager.customizethemeconfig.config.overlay` | `10053` | `1.0` | `34` | `SAFE_TO_DEBLOAT` | [com.android.thememanager.customizethemeconfig.config.overlay](hyperos_apps/com.android.thememanager.customizethemeconfig.config.overlay/README.md) |
| `com.google.android.syncadapters.calendar` | `10173` | `2024.14.0-622676295-release` | `34` | `SAFE_TO_DEBLOAT` | [com.google.android.syncadapters.calendar](hyperos_apps/com.google.android.syncadapters.calendar/README.md) |
| `com.mi.globalminusscreen` | `10158` | `13.75.0` | `36` | `SAFE_TO_DEBLOAT` | [com.mi.globalminusscreen](hyperos_apps/com.mi.globalminusscreen/README.md) |
| `com.xiaomi.calendar` | `10166` | `16.14.0` | `35` | `SAFE_TO_DEBLOAT` | [com.xiaomi.calendar](hyperos_apps/com.xiaomi.calendar/README.md) |

## 6. Google Mobile Services (GMS)

| Package Name | UID | Version | Target SDK | Debloat Safety | Documentation |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `com.android.chrome` | `10176` | `160.0.8195.35` | `37` | `SAFE_TO_DEBLOAT` | [com.android.chrome](google_services/com.android.chrome/README.md) |
| `com.android.hotwordenrollment.okgoogle` | `10135` | `14` | `33` | `SAFE_TO_DEBLOAT` | [com.android.hotwordenrollment.okgoogle](google_services/com.android.hotwordenrollment.okgoogle/README.md) |
| `com.android.hotwordenrollment.xgoogle` | `10136` | `14` | `33` | `SAFE_TO_DEBLOAT` | [com.android.hotwordenrollment.xgoogle](google_services/com.android.hotwordenrollment.xgoogle/README.md) |
| `com.android.vending` | `10156` | `54.9.12-34 [0] [PR] 1037628243` | `37` | `RISKY_ADVANCED_ONLY` | [com.android.vending](google_services/com.android.vending/README.md) |
| `com.google.ambient.streaming` | `10153` | `1.0.1393.1036324617` | `37` | `SAFE_TO_DEBLOAT` | [com.google.ambient.streaming](google_services/com.google.ambient.streaming/README.md) |
| `com.google.android.accessibility.switchaccess` | `10199` | `1.17.0.892789133` | `37` | `SAFE_TO_DEBLOAT` | [com.google.android.accessibility.switchaccess](google_services/com.google.android.accessibility.switchaccess/README.md) |
| `com.google.android.apps.healthdata` | `10154` | `2026.10.01.00.release` | `36` | `SAFE_TO_DEBLOAT` | [com.google.android.apps.healthdata](google_services/com.google.android.apps.healthdata/README.md) |
| `com.google.android.apps.maps` | `10197` | `26.44.06.1006895251` | `37` | `SAFE_TO_DEBLOAT` | [com.google.android.apps.maps](google_services/com.google.android.apps.maps/README.md) |
| `com.google.android.apps.messaging` | `10168` | `messages.android_20261203_04_RC03.phone.openbeta_dynamic` | `37` | `SAFE_TO_DEBLOAT` | [com.google.android.apps.messaging](google_services/com.google.android.apps.messaging/README.md) |
| `com.google.android.apps.photos` | `10209` | `8.4.0.1038368332` | `37` | `SAFE_TO_DEBLOAT` | [com.google.android.apps.photos](google_services/com.google.android.apps.photos/README.md) |
| `com.google.android.apps.restore` | `10137` | `1.0.695429499` | `35` | `SAFE_TO_DEBLOAT` | [com.google.android.apps.restore](google_services/com.google.android.apps.restore/README.md) |
| `com.google.android.apps.safetyhub` | `10148` | `2026.10.01.991548865.0-release_gms` | `36` | `SAFE_TO_DEBLOAT` | [com.google.android.apps.safetyhub](google_services/com.google.android.apps.safetyhub/README.md) |
| `com.google.android.apps.subscriptions.red` | `10212` | `1.338.1033710907` | `37` | `SAFE_TO_DEBLOAT` | [com.google.android.apps.subscriptions.red](google_services/com.google.android.apps.subscriptions.red/README.md) |
| `com.google.android.apps.turbo` | `10151` | `1.27.0.633116649.android` | `34` | `SAFE_TO_DEBLOAT` | [com.google.android.apps.turbo](google_services/com.google.android.apps.turbo/README.md) |
| `com.google.android.apps.wellbeing` | `10155` | `1.51.1038751742 (899817)` | `37` | `SAFE_TO_DEBLOAT` | [com.google.android.apps.wellbeing](google_services/com.google.android.apps.wellbeing/README.md) |
| `com.google.android.as` | `10152` | `U.42.playstore.oemminimal.718292094` | `34` | `SAFE_TO_DEBLOAT` | [com.google.android.as](google_services/com.google.android.as/README.md) |
| `com.google.android.as.oss` | `10165` | `1.0.release.717856639` | `35` | `SAFE_TO_DEBLOAT` | [com.google.android.as.oss](google_services/com.google.android.as.oss/README.md) |
| `com.google.android.captiveportallogin` | `10116` | `15` | `35` | `SAFE_TO_DEBLOAT` | [com.google.android.captiveportallogin](google_services/com.google.android.captiveportallogin/README.md) |
| `com.google.android.cellbroadcastreceiver.overlay.miui` | `10033` | `14` | `34` | `SAFE_TO_DEBLOAT` | [com.google.android.cellbroadcastreceiver.overlay.miui](google_services/com.google.android.cellbroadcastreceiver.overlay.miui/README.md) |
| `com.google.android.cellbroadcastservice.overlay.miui` | `10034` | `14` | `34` | `SAFE_TO_DEBLOAT` | [com.google.android.cellbroadcastservice.overlay.miui](google_services/com.google.android.cellbroadcastservice.overlay.miui/README.md) |
| `com.google.android.configupdater` | `10129` | `14-11896256` | `33` | `SAFE_TO_DEBLOAT` | [com.google.android.configupdater](google_services/com.google.android.configupdater/README.md) |
| `com.google.android.documentsui` | `10094` | `15` | `35` | `SAFE_TO_DEBLOAT` | [com.google.android.documentsui](google_services/com.google.android.documentsui/README.md) |
| `com.google.android.ext.shared` | `10113` | `1` | `34` | `SAFE_TO_DEBLOAT` | [com.google.android.ext.shared](google_services/com.google.android.ext.shared/README.md) |
| `com.google.android.feedback` | `10222` | `14-10347885` | `33` | `SAFE_TO_DEBLOAT` | [com.google.android.feedback](google_services/com.google.android.feedback/README.md) |
| `com.google.android.gm` | `10186` | `2026.11.30.1039695588.Release` | `37` | `SAFE_TO_DEBLOAT` | [com.google.android.gm](google_services/com.google.android.gm/README.md) |
| `com.google.android.gms` | `10144` | `26.49.65 (190400-1044527986)` | `37` | `RISKY_ADVANCED_ONLY` | [com.google.android.gms](google_services/com.google.android.gms/README.md) |
| `com.google.android.gms.location.history` | `10174` | `1.2` | `33` | `SAFE_TO_DEBLOAT` | [com.google.android.gms.location.history](google_services/com.google.android.gms.location.history/README.md) |
| `com.google.android.gms.supervision` | `10131` | `0.1.stub` | `34` | `SAFE_TO_DEBLOAT` | [com.google.android.gms.supervision](google_services/com.google.android.gms.supervision/README.md) |
| `com.google.android.googlequicksearchbox` | `10164` | `17.83.19.ve.arm64` | `37` | `SAFE_TO_DEBLOAT` | [com.google.android.googlequicksearchbox](google_services/com.google.android.googlequicksearchbox/README.md) |
| `com.google.android.gsf` | `10144` | `14-10347885` | `34` | `RISKY_ADVANCED_ONLY` | [com.google.android.gsf](google_services/com.google.android.gsf/README.md) |
| `com.google.android.inputmethod.latin` | `10177` | `18.5.4.993608717-release-arm64-v8a` | `37` | `SAFE_TO_DEBLOAT` | [com.google.android.inputmethod.latin](google_services/com.google.android.inputmethod.latin/README.md) |
| `com.google.android.marvin.talkback` | `10213` | `17.2.0.1032531236` | `37` | `SAFE_TO_DEBLOAT` | [com.google.android.marvin.talkback](google_services/com.google.android.marvin.talkback/README.md) |
| `com.google.android.modulemetadata` | `10204` | `2025-03-01S+` | `35` | `SAFE_TO_DEBLOAT` | [com.google.android.modulemetadata](google_services/com.google.android.modulemetadata/README.md) |
| `com.google.android.networkstack` | `1073` | `15` | `35` | `SAFE_TO_DEBLOAT` | [com.google.android.networkstack](google_services/com.google.android.networkstack/README.md) |
| `com.google.android.networkstack.tethering.overlay` | `10124` | `12` | `31` | `SAFE_TO_DEBLOAT` | [com.google.android.networkstack.tethering.overlay](google_services/com.google.android.networkstack.tethering.overlay/README.md) |
| `com.google.android.onetimeinitializer` | `10132` | `14-10347885` | `34` | `SAFE_TO_DEBLOAT` | [com.google.android.onetimeinitializer](google_services/com.google.android.onetimeinitializer/README.md) |
| `com.google.android.overlay.devicelockcontroller` | `10023` | `1.0` | `34` | `SAFE_TO_DEBLOAT` | [com.google.android.overlay.devicelockcontroller](google_services/com.google.android.overlay.devicelockcontroller/README.md) |
| `com.google.android.overlay.gmsconfig.asi` | `10069` | `1.0` | `40` | `SAFE_TO_DEBLOAT` | [com.google.android.overlay.gmsconfig.asi](google_services/com.google.android.overlay.gmsconfig.asi/README.md) |
| `com.google.android.overlay.gmsconfig.common` | `10015` | `1.0` | `34` | `SAFE_TO_DEBLOAT` | [com.google.android.overlay.gmsconfig.common](google_services/com.google.android.overlay.gmsconfig.common/README.md) |
| `com.google.android.overlay.gmsconfig.geotz` | `10019` | `1.0` | `34` | `SAFE_TO_DEBLOAT` | [com.google.android.overlay.gmsconfig.geotz](google_services/com.google.android.overlay.gmsconfig.geotz/README.md) |
| `com.google.android.overlay.gmsconfig.gsa` | `10017` | `1.0` | `34` | `SAFE_TO_DEBLOAT` | [com.google.android.overlay.gmsconfig.gsa](google_services/com.google.android.overlay.gmsconfig.gsa/README.md) |
| `com.google.android.overlay.gmsconfig.message` | `10074` | `1.0` | `40` | `SAFE_TO_DEBLOAT` | [com.google.android.overlay.gmsconfig.message](google_services/com.google.android.overlay.gmsconfig.message/README.md) |
| `com.google.android.overlay.gmsconfig.personalsafety` | `10018` | `1.0` | `34` | `SAFE_TO_DEBLOAT` | [com.google.android.overlay.gmsconfig.personalsafety](google_services/com.google.android.overlay.gmsconfig.personalsafety/README.md) |
| `com.google.android.overlay.healthconnect` | `10070` | `1.0` | `40` | `SAFE_TO_DEBLOAT` | [com.google.android.overlay.healthconnect](google_services/com.google.android.overlay.healthconnect/README.md) |
| `com.google.android.overlay.modules.captiveportallogin.forframework` | `10006` | `1.0` | `34` | `SAFE_TO_DEBLOAT` | [com.google.android.overlay.modules.captiveportallogin.forframework](google_services/com.google.android.overlay.modules.captiveportallogin.forframework/README.md) |
| `com.google.android.overlay.modules.documentsui` | `10025` | `1.0` | `34` | `SAFE_TO_DEBLOAT` | [com.google.android.overlay.modules.documentsui](google_services/com.google.android.overlay.modules.documentsui/README.md) |
| `com.google.android.overlay.modules.ext.services` | `10029` | `1.0` | `34` | `SAFE_TO_DEBLOAT` | [com.google.android.overlay.modules.ext.services](google_services/com.google.android.overlay.modules.ext.services/README.md) |
| `com.google.android.overlay.modules.modulemetadata.forframework` | `10054` | `1.0` | `34` | `SAFE_TO_DEBLOAT` | [com.google.android.overlay.modules.modulemetadata.forframework](google_services/com.google.android.overlay.modules.modulemetadata.forframework/README.md) |
| `com.google.android.overlay.modules.permissioncontroller` | `10030` | `1.0` | `34` | `SAFE_TO_DEBLOAT` | [com.google.android.overlay.modules.permissioncontroller](google_services/com.google.android.overlay.modules.permissioncontroller/README.md) |
| `com.google.android.overlay.modules.permissioncontroller.forframework` | `10027` | `1.0` | `34` | `SAFE_TO_DEBLOAT` | [com.google.android.overlay.modules.permissioncontroller.forframework](google_services/com.google.android.overlay.modules.permissioncontroller.forframework/README.md) |
| `com.google.android.packageinstaller` | `10093` | `14-12909335` | `34` | `SAFE_TO_DEBLOAT` | [com.google.android.packageinstaller](google_services/com.google.android.packageinstaller/README.md) |
| `com.google.android.partnersetup` | `10133` | `100.966231907` | `36` | `SAFE_TO_DEBLOAT` | [com.google.android.partnersetup](google_services/com.google.android.partnersetup/README.md) |
| `com.google.android.printservice.recommendation` | `10115` | `1.3.0` | `34` | `SAFE_TO_DEBLOAT` | [com.google.android.printservice.recommendation](google_services/com.google.android.printservice.recommendation/README.md) |
| `com.google.android.projection.gearhead` | `10130` | `18.1.664444-release` | `37` | `SAFE_TO_DEBLOAT` | [com.google.android.projection.gearhead](google_services/com.google.android.projection.gearhead/README.md) |
| `com.google.android.setupwizard` | `10227` | `235.696410383` | `35` | `SAFE_TO_DEBLOAT` | [com.google.android.setupwizard](google_services/com.google.android.setupwizard/README.md) |
| `com.google.android.trichromelibrary_677826033` | `10198` | `131.0.6778.260` | `34` | `SAFE_TO_DEBLOAT` | [com.google.android.trichromelibrary_677826033](google_services/com.google.android.trichromelibrary_677826033/README.md) |
| `com.google.android.tts` | `10196` | `googletts.google-speech-apk_20261109.02_p0.1017739697` | `36` | `SAFE_TO_DEBLOAT` | [com.google.android.tts](google_services/com.google.android.tts/README.md) |
| `com.google.android.webview` | `10203` | `159.0.8154.60` | `37` | `SAFE_TO_DEBLOAT` | [com.google.android.webview](google_services/com.google.android.webview/README.md) |
| `com.google.android.wifi.resources.xiaomi` | `10002` | `1.0` | `34` | `SAFE_TO_DEBLOAT` | [com.google.android.wifi.resources.xiaomi](google_services/com.google.android.wifi.resources.xiaomi/README.md) |
| `com.google.android.youtube` | `10211` | `21.35.448` | `37` | `SAFE_TO_DEBLOAT` | [com.google.android.youtube](google_services/com.google.android.youtube/README.md) |
| `com.google.mainline.adservices` | `10205` | `2025-03-01T+` | `35` | `SAFE_TO_DEBLOAT` | [com.google.mainline.adservices](google_services/com.google.mainline.adservices/README.md) |
| `com.google.mainline.telemetry` | `10206` | `2025-03-01S+` | `35` | `SAFE_TO_DEBLOAT` | [com.google.mainline.telemetry](google_services/com.google.mainline.telemetry/README.md) |

## 7. APEX Mainline Modules

| Package Name | UID | Version | Target SDK | Debloat Safety | Documentation |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `com.android.bluetooth` | `1002` | `14` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.android.bluetooth](apex_modules/com.android.bluetooth/README.md) |
| `com.android.compos.payload` | `10263` | `14` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.android.compos.payload](apex_modules/com.android.compos.payload/README.md) |
| `com.android.cts.ctsshim` | `10249` | `14-10093150` | `28` | `CRITICAL_DO_NOT_REMOVE` | [com.android.cts.ctsshim](apex_modules/com.android.cts.ctsshim/README.md) |
| `com.android.cts.priv.ctsshim` | `10248` | `14-10093150` | `28` | `CRITICAL_DO_NOT_REMOVE` | [com.android.cts.priv.ctsshim](apex_modules/com.android.cts.priv.ctsshim/README.md) |
| `com.android.hotspot2.osulogin` | `10257` | `14` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.android.hotspot2.osulogin](apex_modules/com.android.hotspot2.osulogin/README.md) |
| `com.android.microdroid.empty_payload` | `10259` | `14` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.android.microdroid.empty_payload](apex_modules/com.android.microdroid.empty_payload/README.md) |
| `com.android.rkpdapp` | `10255` | `14` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.android.rkpdapp](apex_modules/com.android.rkpdapp/README.md) |
| `com.android.uwb.resources` | `10246` | `T-initial` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.android.uwb.resources](apex_modules/com.android.uwb.resources/README.md) |
| `com.android.virtualmachine.res` | `10258` | `14` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.android.virtualmachine.res](apex_modules/com.android.virtualmachine.res/README.md) |
| `com.android.wifi.resources` | `10256` | `R-initial` | `34` | `CRITICAL_DO_NOT_REMOVE` | [com.android.wifi.resources](apex_modules/com.android.wifi.resources/README.md) |
| `com.google.android.adservices.api` | `10250` | `15` | `35` | `CRITICAL_DO_NOT_REMOVE` | [com.google.android.adservices.api](apex_modules/com.google.android.adservices.api/README.md) |
| `com.google.android.appsearch.apk` | `10252` | `15` | `35` | `CRITICAL_DO_NOT_REMOVE` | [com.google.android.appsearch.apk](apex_modules/com.google.android.appsearch.apk/README.md) |
| `com.google.android.cellbroadcastreceiver` | `10264` | `R-initial` | `35` | `CRITICAL_DO_NOT_REMOVE` | [com.google.android.cellbroadcastreceiver](apex_modules/com.google.android.cellbroadcastreceiver/README.md) |
| `com.google.android.cellbroadcastservice` | `1073` | `R-initial` | `35` | `CRITICAL_DO_NOT_REMOVE` | [com.google.android.cellbroadcastservice](apex_modules/com.google.android.cellbroadcastservice/README.md) |
| `com.google.android.connectivity.resources` | `10260` | `S-initial` | `35` | `CRITICAL_DO_NOT_REMOVE` | [com.google.android.connectivity.resources](apex_modules/com.google.android.connectivity.resources/README.md) |
| `com.google.android.devicelockcontroller` | `10245` | `16` | `35` | `CRITICAL_DO_NOT_REMOVE` | [com.google.android.devicelockcontroller](apex_modules/com.google.android.devicelockcontroller/README.md) |
| `com.google.android.ext.services` | `10242` | `aml_ext_351524040` | `35` | `CRITICAL_DO_NOT_REMOVE` | [com.google.android.ext.services](apex_modules/com.google.android.ext.services/README.md) |
| `com.google.android.federatedcompute` | `10266` | `15` | `35` | `CRITICAL_DO_NOT_REMOVE` | [com.google.android.federatedcompute](apex_modules/com.google.android.federatedcompute/README.md) |
| `com.google.android.health.connect.backuprestore` | `10254` | `15` | `35` | `CRITICAL_DO_NOT_REMOVE` | [com.google.android.health.connect.backuprestore](apex_modules/com.google.android.health.connect.backuprestore/README.md) |
| `com.google.android.healthconnect.controller` | `10253` | `15` | `35` | `CRITICAL_DO_NOT_REMOVE` | [com.google.android.healthconnect.controller](apex_modules/com.google.android.healthconnect.controller/README.md) |
| `com.google.android.networkstack.tethering` | `1073` | `15` | `35` | `CRITICAL_DO_NOT_REMOVE` | [com.google.android.networkstack.tethering](apex_modules/com.google.android.networkstack.tethering/README.md) |
| `com.google.android.ondevicepersonalization.services` | `10265` | `15` | `35` | `CRITICAL_DO_NOT_REMOVE` | [com.google.android.ondevicepersonalization.services](apex_modules/com.google.android.ondevicepersonalization.services/README.md) |
| `com.google.android.permissioncontroller` | `10262` | `aml_per_351512100` | `35` | `CRITICAL_DO_NOT_REMOVE` | [com.google.android.permissioncontroller](apex_modules/com.google.android.permissioncontroller/README.md) |
| `com.google.android.photopicker` | `10243` | `15` | `35` | `CRITICAL_DO_NOT_REMOVE` | [com.google.android.photopicker](apex_modules/com.google.android.photopicker/README.md) |
| `com.google.android.providers.media.module` | `10244` | `15` | `35` | `CRITICAL_DO_NOT_REMOVE` | [com.google.android.providers.media.module](apex_modules/com.google.android.providers.media.module/README.md) |
| `com.google.android.safetycenter.resources` | `10261` | `33 system image` | `35` | `CRITICAL_DO_NOT_REMOVE` | [com.google.android.safetycenter.resources](apex_modules/com.google.android.safetycenter.resources/README.md) |
| `com.google.android.sdksandbox` | `10251` | `T-initial` | `35` | `CRITICAL_DO_NOT_REMOVE` | [com.google.android.sdksandbox](apex_modules/com.google.android.sdksandbox/README.md) |
| `com.google.android.server.deviceconfig.resources` | `10247` | `V` | `35` | `CRITICAL_DO_NOT_REMOVE` | [com.google.android.server.deviceconfig.resources](apex_modules/com.google.android.server.deviceconfig.resources/README.md) |
