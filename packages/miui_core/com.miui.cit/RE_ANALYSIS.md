# Deep Reverse Engineering Analysis: `com.miui.cit`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.cit` |
| **Label** | `CIT` |
| **APK Path** | `/product/app/MiuiCit/MiuiCit.apk` |
| **APK Size** | `4.50 MB` (`4,715,796` bytes) |
| **SHA-256** | `04eedfd0ec74408160e4e5060b1a220b7d77030ed22859d4349534904dba8d9c` |
| **Version** | `1.8.0` (code `180`) |
| **SDK** | min `N/A` / target `36` |
| **Native ABIs** | `arm64-v8a` |
| **Shared User ID** | `android.uid.phone` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `1,829` | **Methods**: `16,884` | **Fields**: `10,361` | **Strings**: `20,115`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `androidx.appcompat.widget` | `165` |
| `com.miui.cit.auxiliary` | `120` |
| `androidx.recyclerview.widget` | `73` |
| `com.miui.cit.autotest` | `65` |
| `z` | `63` |
| `com.miui.cit.hardware` | `62` |
| `androidx.lifecycle` | `54` |
| `com.miui.cit.sensor` | `49` |
| `androidx.appcompat.app` | `42` |
| `com.miui.cit.interactive` | `41` |
| `androidx.appcompat.view.menu` | `35` |
| `com.facebook.soloader` | `34` |
| `androidx.fragment.app` | `32` |
| `com.miui.cit.audio` | `32` |
| `androidx.activity` | `30` |
| `androidx.core.app` | `30` |
| `androidx.emoji2.text` | `28` |
| `com.miui.cit.camera` | `28` |
| `n1` | `23` |
| `V0` | `20` |
| `androidx.core.widget` | `20` |
| `androidx.viewpager.widget` | `18` |
| `R1` | `17` |
| `W0` | `17` |
| `w1` | `17` |
| `e0` | `16` |
| `N` | `15` |
| `com.miui.cit.connect` | `15` |
| `A` | `14` |
| `androidx.constraintlayout.widget` | `14` |
| `com.miui.cit.battery` | `14` |
| `r` | `14` |
| `n` | `13` |
| `com.miui.cit.view` | `12` |
| `h` | `12` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `188` | **Services**: `0` | **Receivers**: `2` | **Providers**: `1`
- **Uses Permissions**: `50` | **Custom Permissions**: `2` | **Shared Libraries**: `0`

### Activities (`188`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.cit.interactive.CitScreenOnOffTestActivity` | `false` | — |
| `com.miui.cit.AutoTest` | `false` | — |
| `com.miui.cit.home.HomeActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.cit.hardware.CitVersionCheckActivity` | `implicit` | — |
| `com.miui.cit.hardware.CitTFCard` | `implicit` | — |
| `com.miui.cit.hardware.sim.CitSimCardCheckActivity` | `implicit` | — |
| `com.miui.cit.hardware.sim.CitEsimCardCheckActivity` | `implicit` | — |
| `com.miui.cit.interactive.CitLedsCheckActivity` | `implicit` | — |
| `com.miui.cit.interactive.CitFlashCheckActvity` | `implicit` | — |
| `com.miui.cit.interactive.CitLcdlightCheckActivity` | `implicit` | — |
| `com.miui.cit.interactive.CitSoftLightCheckActivity` | `implicit` | — |
| `com.miui.cit.interactive.CitTouchpanelCheckActivity` | `implicit` | — |
| `com.miui.cit.interactive.CitViceTouchpanelCheckActivity` | `implicit` | — |
| `com.miui.cit.interactive.CitFoldScreenTouchPanelCheckActivity` | `implicit` | — |
| `com.miui.cit.interactive.CitSubScreenTouchPanelCheckActivity` | `implicit` | — |
| `com.miui.cit.interactive.CitDisplayCheckActivity` | `implicit` | — |
| `com.miui.cit.interactive.CitViceDisplayCheckActivity` | `implicit` | — |
| `com.miui.cit.interactive.CitFoldDisplayCheckActivity` | `implicit` | — |
| `com.miui.cit.interactive.CitSubDisplayCheckActivity` | `implicit` | — |
| `com.miui.cit.audio.CitHeadsetActivity` | `implicit` | — |
| `com.miui.cit.audio.CitEarpieceCheckActivity` | `implicit` | — |
| `com.miui.cit.audio.CitConfigEarpieceCheckActivity` | `implicit` | — |
| `com.miui.cit.audio.CitConfingedSpeakerTestActivity` | `implicit` | — |
| `com.miui.cit.audio.CitHornMotorTestActivity` | `implicit` | — |
| `com.miui.cit.audio.CitConfigedMicActivity` | `implicit` | — |
| `com.miui.cit.audio.CitAudioHardwareCheckActivity` | `implicit` | — |
| `com.miui.cit.battery.CitChargingInCarCheckActivity` | `implicit` | — |
| `com.miui.cit.battery.CitBatteryCheckActivity` | `true` | — |
| `com.miui.cit.battery.CitOTGPlugCheckActivity` | `implicit` | — |
| `com.miui.cit.battery.CitChargerInOutCheckActivity` | `implicit` | — |
| `com.miui.cit.battery.CitChargerCheckActivity` | `implicit` | — |
| `com.miui.cit.battery.CitChargerWirelessCheckActivity` | `implicit` | — |
| `com.miui.cit.battery.CitReverseWirelessChargeActivity` | `implicit` | — |
| `com.miui.cit.battery.CitUSB3CheckActivity` | `implicit` | — |
| `com.miui.cit.battery.CitDPCheckActivity` | `implicit` | — |
| `com.miui.cit.battery.CitChargerHallCheckActivity` | `implicit` | — |
| `com.miui.cit.connect.CitFMCheckActivity` | `implicit` | — |
| `com.miui.cit.connect.CitWifiScanCheckActivity` | `implicit` | — |
| `com.miui.cit.connect.CitWifiAddressCheckActivity` | `implicit` | — |
| `com.miui.cit.connect.CitBluetoothScanCheckActivity` | `implicit` | — |
| `com.miui.cit.connect.CitBluetoothAddressCheckActivity` | `implicit` | — |
| `com.miui.cit.sensor.CitAccelermeterSensorCheckActivity` | `implicit` | — |
| `com.miui.cit.sensor.CitGyroscopeSensorCheckActivity` | `implicit` | — |
| `com.miui.cit.sensor.CitAccelermeterSecondCheckActivity` | `implicit` | — |
| `com.miui.cit.sensor.CitGyroscopeSecondCheckActivity` | `implicit` | — |

*...and 143 additional activities omitted for brevity.*

### Broadcast Receivers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.cit.receiver.CitBroadcastReceiver` | `true` | `com.miui.cit.action.LAUNCH_AUTO_TEST` |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.miui.cit.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.miui.cit.permission.LAUNCH_AUTO_TEST`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.cota.carrier`
- `persist.sys.miui_default_resolution`
- `persist.sys.miui_resolution`
- `persist.vendor.camera.mi.dualcal.state`
- `persist.vendor.camera.mi.module.info`
- `persist.vendor.camera.mi.module.infoext`
- `persist.vendor.camera.mi.module.infoext2`
- `persist.vendor.camera.sensor.mipierr.`
- `persist.vendor.camera.sensor.oiserr.`
- `persist.vendor.camera.sensor.senerr.`
- `persist.vendor.camera.sensor.vcmerr.`
- `persist.vendor.qti.uwb.dumpenhlogs`
- `persist.vendor.qti.uwb.snooplog`
- `persist.vendor.radio.cdma_slot`
- `persist.vendor.radio.dynamic_sar`
- `persist.vendor.radio.simswitch`
- `persist.vendor.radio.tchip_deviceID`
- `persist.vendor.sys.fp.fod.location.X_Y`
- `persist.vendor.sys.fp.fod.size.width_height`
- `persist.vendor.sys.fp.vendor`
- `persist.vendor.sys.provision.status`
- `ro.miui.build.region`
- `ro.miui.business.version`
- `ro.miui.customized.region`
- `ro.miui.singlesim`
- `ro.miui.ui.version.name`
- `ro.product.device`
- `ro.product.mod_device`
- `ro.product.model`
- `ro.product.name`
- `ro.vendor.display.dualDPU.support`
- `ro.vendor.display.iris_x7.support`
- `ro.vendor.miui.esim_mode`
- `ro.vendor.miui.support_esim`
- `ro.vendor.miui.use_google_lpa`
- `ro.vendor.mtk_ril_mode`
- `ro.vendor.radio.mi_permission`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/class/backlight/panel0-backlight/max_brightness`
- `/sys/class/drm/card0-DSI-1/disp_param`
- `/sys/class/drm/card0-DSI-1/panel_info`
- `/sys/class/graphics/fb0/msm_fb_panel_info`
- `/sys/class/hphlr_impedance/hphl`
- `/sys/class/hphlr_impedance/hphr`
- `/sys/class/huada_gnss/hdsms_rd_boot`
- `/sys/class/huada_gnss/hdsms_rd_prrstx`
- `/sys/class/huada_gnss/hdsms_tcxo`
- `/sys/class/huada_gnss/hdsms_vdd_ldo`
- `/sys/class/huada_gnss/hdsms_vdet`
- `/sys/class/leds/aw21024_led/effect`
- `/sys/class/leds/aw21024_led/hwen`
- `/sys/class/leds/aw22xxx_led/hwen`
- `/sys/class/leds/blue-right/brightness`
- `/sys/class/leds/blue/brightness`
- `/sys/class/leds/green-right/brightness`
- `/sys/class/leds/green/brightness`
- `/sys/class/leds/red-right/brightness`
- `/sys/class/leds/red/brightness`
- `/sys/class/mi_display/disp-DSI-0/disp_param`
- `/sys/class/mi_display/disp-DSI-0/panel_info`
- `/sys/class/power_supply/ac/online`
- `/sys/class/power_supply/battery/current_now`
- `/sys/class/power_supply/battery/input_suspend`
- `/sys/class/power_supply/bq2597x-slave/ti_battery_present`
- `/sys/class/power_supply/max170xx_battery/temp`
- `/sys/class/power_supply/usb/has_dp`
- `/sys/class/power_supply/usb/online`
- `/sys/class/power_supply/usb/type`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.HEADSET_PLUG`
- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_BAD_REMOVAL`
- `android.intent.action.MEDIA_MOUNTED`
- `android.intent.action.MEDIA_REMOVED`
- `android.intent.action.MEDIA_SHARED`
- `android.intent.action.MEDIA_UNMOUNTED`
- `android.intent.action.SEARCH`
- `android.intent.action.SIM_STATE_CHANGED`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `com.miui.cit.action.LAUNCH_AUTO_TEST`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`2`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libimagepipeline.so` | `8.6 KB` |
| `lib/arm64-v8a/libstatic-webp.so` | `490.1 KB` |

### Bundled Assets (`3` total, top 40 shown)

- `assets/cit_config/cit_param_config.json` (`32.6 KB`)
- `assets/dexopt/baseline.prof` (`1.3 KB`)
- `assets/dexopt/baseline.profm` (`0.2 KB`)

