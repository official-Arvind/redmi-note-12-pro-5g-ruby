# Deep Reverse Engineering Analysis: `com.android.updater`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `data_updated_system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.updater` |
| **Label** | `Updater` |
| **APK Path** | `/data/app/~~UHZhq8Q7OEPFEGK_1qo9FQ==/com.android.updater-T8ob7-bFbqDG-XhkiYRQmw==/base.apk` |
| **APK Size** | `13.89 MB` (`14,562,877` bytes) |
| **SHA-256** | `46a42cfb785652f6f26e09ee2911963a7a04f63c5093d7bc169d761f11acdcfb` |
| **Version** | `8.9.5` (code `895`) |
| **SDK** | min `N/A` / target `35` |
| **Shared User ID** | `android.uid.updater` |
| **Signing Certs** | `META-INF/PLATFORM.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `5,711` | **Methods**: `41,019` | **Fields**: `21,718` | **Strings**: `25,480`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.exoplayer2` | `223` |
| `com.android.updater` | `208` |
| `androidx.appcompat.widget` | `181` |
| `androidx.core.view` | `131` |
| `androidx.fragment.app` | `118` |
| `androidx.recyclerview.widget` | `111` |
| `androidx.lifecycle` | `93` |
| `miuix.appcompat.app` | `93` |
| `miuix.appcompat.internal.app` | `90` |
| `miuix.preference` | `83` |
| `androidx.preference` | `82` |
| `T1` | `81` |
| `p0` | `81` |
| `P` | `76` |
| `com.ot.pubsub.util` | `74` |
| `androidx.appcompat.app` | `66` |
| `s0` | `62` |
| `l0` | `61` |
| `androidx.emoji2.text` | `58` |
| `miuix.appcompat.internal.view` | `57` |
| `miuix.animation.controller` | `54` |
| `com.android.updater.changelog` | `49` |
| `miuix.animation.internal` | `48` |
| `androidx.databinding` | `47` |
| `miuix.animation` | `46` |
| `H0` | `45` |
| `android.support.v4.media` | `45` |
| `miuix.appcompat.widget` | `44` |
| `com.xiaomi.accountsdk.account` | `41` |
| `androidx.core.app` | `40` |
| `D1` | `39` |
| `Q0` | `39` |
| `z` | `38` |
| `e1` | `38` |
| `androidx.activity` | `38` |

### AIDL / Binder IPC Stubs

- `com.xiaomi.mimotion.IMimotionModeCallback$Stub`
- `com.xiaomi.mimotion.IMimotionModeCallback$Stub$Proxy`
- `com.xiaomi.mimotion.IMimotionModeService$Stub`
- `com.xiaomi.mimotion.IMimotionModeService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `15` | **Services**: `3` | **Receivers**: `8` | **Providers**: `3`
- **Uses Permissions**: `65` | **Custom Permissions**: `5` | **Shared Libraries**: `10`

### Activities (`15`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.updater.MainActivity` | `true` | `android.intent.action.MAIN`, `android.intent.action.VIEW`, `miui.intent.action.CHECK_UPDATE` |
| `com.android.updater.MainActivity2` | `true` | — |
| `com.android.updater.UpdateActivity` | `true` | — |
| `com.android.updater.CurrentLogActivity` | `false` | `miui.intent.action.CURRENT_LOG`, `android.intent.category.DEFAULT` |
| `com.miui.permcenter.root.RootAcquiredActivity` | `implicit` | — |
| `com.android.updater.other.HugeChangeActivity` | `implicit` | — |
| `com.android.updater.tip.TipActivity` | `implicit` | — |
| `com.android.updater.UpdateSettingActivity` | `false` | `miui.intent.action.SET_AUTO_MODE`, `android.intent.category.DEFAULT` |
| `com.android.updater.changelog.BigImageActivity` | `implicit` | — |
| `com.android.updater.other.MenuMoreActivity` | `implicit` | — |
| `com.android.updater.SwitchVersionActivity` | `implicit` | — |
| `com.android.updater.apex.InstallApkSessionApi` | `implicit` | — |
| `com.android.updater.DemoRebootActivity` | `implicit` | — |
| `com.android.updater.SwitchSystemVersionActivity` | `false` | — |
| `com.android.updater.NewVersionDialogActivity` | `false` | — |

### Services (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.updater.UpdateService` | `true` | — |
| `com.android.updater.DailyCheckJobService` | `implicit` | — |
| `com.android.updater.server.UploadInfoJobService` | `implicit` | — |

### Broadcast Receivers (`8`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.updater.receiver.AccountChangedReceiver` | `false` | `android.intent.category.DEFAULT` |
| `com.android.updater.receiver.BootCompletedReceiver` | `true` | `android.intent.action.BOOT_COMPLETED`, `android.provision.action.PROVISION_COMPLETE` |
| `com.android.updater.receiver.DailyCheckReceiver` | `false` | — |
| `com.android.updater.receiver.SimChangeReceiver` | `false` | `android.intent.action.SIM_STATE_CHANGED` |
| `com.android.updater.receiver.LauncherDialogReceiver` | `false` | `com.android.updater.intent.ACTION_SHOW_DIALOG` |
| `com.android.updater.receiver.LanguageReceiver` | `true` | `android.intent.action.LOCALE_CHANGED` |
| `com.android.updater.receiver.UrlChangeReceiver` | `true` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.updater.provider.UpdateProvider` | `true` | — |
| `com.miui.bugreport.logprovider.DumpLogProvider` | `true` | `com.miui.bugreport.intent.ACTION_DUMP_CACHED_LOG` |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.updater.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.android.updater.permission.ACCESS_UPDATESERVICE`
- `com.android.updater.permission.RECEIVE_BROADCAST`
- `com.android.updater.permission.UPDATE_PROVIDER`
- `com.android.updater.receiver.UrlChangeReceiver`

### Shared & Native Library Dependencies

- `android.view.PROPERTY_MIUI_LARGE_FONT_ENABLED`
- `android.view.PROPERTY_MIUI_SMOOTH_CORNER_ENABLED`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `core`
- `graphics`
- `gson.jar`
- `haptic`
- `micloud-sdk`
- `org.apache.http.legacy`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.background_blur_supported`
- `persist.sys.carrier.name`
- `persist.sys.cota.carrier`
- `persist.sys.cota.package`
- `persist.sys.cota.partition`
- `persist.sys.lockzone.channel`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.opcust_spn`
- `persist.sys.support_view_smoothcorner`
- `ro.miui.build.region`
- `ro.miui.cust_variant`
- `ro.miui.customized.region`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.gota`
- `ro.miui.notch`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.miui.xms.version`
- `ro.product.brand`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.vendor.display.dynamic_refresh_rate`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.micloud`
- `content://com.miui.securitycenter.provider`
- `content://com.vivo.vms.IdProvider/IdentifierId/OAID`
- `content://com.xiaomi.market.dbcache`
- `content://downloads/my_downloads`
- `content://downloads/public_downloads`

### Framework / Broadcast Actions

- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.PICK`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SIM_STATE_CHANGED`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.VIEW`
- `miui.intent.action.BUGREPORT`
- `miui.intent.action.GARBAGE_CLEANUP`
- `miui.intent.action.POWER_SAVE_MODE_CHANGED`
- `miui.intent.action.PRIVACY_AUTHORIZATION_DIALOG`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`2` total, top 40 shown)

- `assets/dexopt/baseline.prof` (`2.0 KB`)
- `assets/dexopt/baseline.profm` (`0.2 KB`)

