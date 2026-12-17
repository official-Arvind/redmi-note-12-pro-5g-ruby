# Deep Reverse Engineering Analysis: `com.miui.aod`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.aod` |
| **Label** | `Always-on display and Lock screen editor` |
| **APK Path** | `/product/priv-app/MIUIAod/MIUIAod.apk` |
| **APK Size** | `52.76 MB` (`55,324,809` bytes) |
| **SHA-256** | `ce1e7db53660015706ce01ce9627c3f98239930865ab990e43e25f02ad587451` |
| **Version** | `RELEASE-2232.1.0.0-04282009` (code `22232100`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `2`
- **Total Classes**: `18,611` | **Methods**: `116,227` | **Fields**: `69,182` | **Strings**: `130,193`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `io.reactivex.rxjava3.internal` | `1560` |
| `com.miui.keyguard.editor` | `1469` |
| `com.google.android.material` | `1217` |
| `com.bumptech.glide.load` | `418` |
| `kotlinx.coroutines.flow` | `296` |
| `androidx.appcompat.widget` | `245` |
| `androidx.recyclerview.widget` | `214` |
| `com.miui.maml.elements` | `213` |
| `androidx.core.app` | `212` |
| `com.miui.keyguard.shortcuts` | `212` |
| `com.miui.aod.components` | `202` |
| `androidx.core.view` | `196` |
| `androidx.room` | `185` |
| `com.miui.maml` | `184` |
| `kotlinx.coroutines` | `180` |
| `androidx.fragment.app` | `172` |
| `com.miui.aod.widget` | `168` |
| `com.google.gson.internal` | `149` |
| `androidx.lifecycle` | `148` |
| `androidx.transition` | `148` |
| `com.miui.aod.doze` | `136` |
| `kotlin.collections` | `134` |
| `kotlinx.coroutines.channels` | `125` |
| `miuix.appcompat.internal.app` | `120` |
| `miuix.preference` | `117` |
| `androidx.preference` | `115` |
| `kotlin` | `112` |
| `com.miui.aod` | `110` |
| `miuix.appcompat.app` | `110` |
| `androidx.appcompat.app` | `105` |
| `com.miui.miwallpaper.opengl` | `105` |
| `com.miui.maml.data` | `101` |
| `kotlin.jvm.internal` | `92` |
| `com.miui.clock.tiny` | `89` |
| `miuix.appcompat.internal.view` | `89` |

### AIDL / Binder IPC Stubs

- `android.app.IWallpaperManager$Stub`
- `android.app.IWallpaperManager$Stub$Proxy`
- `android.service.attention.IAttentionCallback$Stub`
- `android.service.attention.IAttentionCallback$Stub$Proxy`
- `android.service.attention.IAttentionService$Stub`
- `android.service.attention.IAttentionService$Stub$Proxy`
- `android.service.attention.IProximityUpdateCallback$Stub`
- `android.service.attention.IProximityUpdateCallback$Stub$Proxy`
- `android.service.wallpaper.IWallpaperConnection$Stub`
- `android.service.wallpaper.IWallpaperConnection$Stub$Proxy`
- `android.service.wallpaper.IWallpaperEngine$Stub`
- `android.service.wallpaper.IWallpaperEngine$Stub$Proxy`
- `android.service.wallpaper.IWallpaperService$Stub`
- `android.service.wallpaper.IWallpaperService$Stub$Proxy`
- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `android.support.v4.os.IResultReceiver2$Stub`
- `android.support.v4.os.IResultReceiver2$Stub$Proxy`
- `android.view.IDisplayFoldListener$Stub`
- `android.view.IDisplayFoldListener$Stub$Proxy`
- `android.view.IWindowManager$Stub`
- `android.view.IWindowManager$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationService$Stub`
- `androidx.room.IMultiInstanceInvalidationService$Stub$Proxy`
- `com.miui.analytics.ITrack$Stub`
- `com.miui.analytics.ITrack$Stub$Proxy`
- `com.miui.aod.aidl.IAttentionCallback$Stub`
- `com.miui.aod.aidl.IAttentionCallback$Stub$Proxy`
- `com.miui.keyguardeditor.IMiuiKeyguardEditorCallback$Stub`
- `com.miui.keyguardeditor.IMiuiKeyguardEditorCallback$Stub$Proxy`
- `com.miui.keyguardeditor.IMiuiKeyguardEditorService$Stub`
- `com.miui.keyguardeditor.IMiuiKeyguardEditorService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `12` | **Services**: `6` | **Receivers**: `2` | **Providers**: `10`
- **Uses Permissions**: `30` | **Custom Permissions**: `4` | **Shared Libraries**: `34`

### Activities (`12`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.aod.settings.AodShowModeSettingActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.aod.settings.AODStyleActivity` | `implicit` | — |
| `com.miui.aod.settings.AODStyleCategoryActivity` | `implicit` | — |
| `com.miui.aod.settings.AodStyleCategoriesActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.aod.settings.AodStyleCategoriesActivityForPad` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.aod.settings.HistoryListActivity` | `implicit` | — |
| `com.miui.aod.settings.AodStyleSelectActivity` | `implicit` | — |
| `com.miui.aod.settings.NotificationAnimationSelectActivity` | `true` | — |
| `com.miui.aod.settings.RouterActivity` | `true` | `miui.aod.action.router`, `android.intent.category.DEFAULT`, `android.intent.action.VIEW` |
| `com.miui.keyguard.editor.EditorActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.keyguard.editor.EditorActivityForSettings` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.keyguard.shortcuts.list.LockScreenShortcutsSettingsActivity` | `true` | — |

### Services (`6`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.aod.doze.DozeServicePluginImpl` | `true` | `com.android.systemui.action.PLUGIN_DOZE` |
| `com.miui.aod.analy.AnalyticalDataCollectorJobService` | `implicit` | — |
| `com.miui.aod.theme.ThemeResourceClearJobService` | `implicit` | — |
| `com.miui.keyguard.editor.KeyguardEditorService` | `true` | `com.android.systemui.action.KEYGUARD_EDITOR` |
| `com.miui.keyguard.shortcuts.ShortcutPluginImpl` | `true` | `com.android.systemui.action.PLUGIN_MIUI_SHORTCUT` |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |

### Broadcast Receivers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.aod.theme.ThemeReceiver` | `true` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`10`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `` | `implicit` | — |
| `com.miui.aod.settings.SettingsProvider` | `true` | — |
| `com.miui.aod.superwallpaper.SuperWallpaperProvider` | `true` | — |
| `androidx.core.content.FileProvider` | `false` | — |
| `com.miui.aod.db.StyleDataProvider` | `false` | — |
| `com.miui.aod.part.PartProvider` | `false` | — |
| `com.miui.aod.SettingsSearchProvider` | `true` | `miui.intent.action.SETTINGS_SEARCH_PROVIDER` |
| `com.miui.keyguard.editor.data.template.TemplateFileProvider` | `true` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.miui.bugreport.logprovider.DumpLogProvider` | `true` | `com.miui.bugreport.intent.ACTION_DUMP_CACHED_LOG` |

### Custom Permissions Declared

- `com.miui.aod.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.miui.aod.EDIT_AOD_SETTING`
- `miui.keyguard.editor.WRITE_EDITOR_FILE`
- `miui.miwallpaper.action.ACTION_AOD_OFFSET`

### Shared & Native Library Dependencies

- `android.view.PROPERTY_MIUI_SMOOTH_CORNER_ENABLED`
- `android.window.PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED`
- `androidbasewidget`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `aodPackageChanged`
- `appcompat`
- `bottomsheet`
- `cardview`
- `com.miui.maml.sdk`
- `com.miui.system`
- `core`
- `flexible`
- `graphics`
- `haptic`
- `ignore_rro_relaunch`
- `libSEGModel.so`
- `log`
- `micloud-sdk`
- `miui.supportAppContinuity`
- `miuixbasewidget`
- `miuixstretchablewidget`
- `nest`
- `nestedheader`
- `notch.config`
- `pickerwidget`
- `popupwidget`
- `slidingwidget`
- `smooth`
- `spring`
- `springback`
- `transition`
- `viewpager`
- `visualcheck`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.advanced_visual_release`
- `persist.sys.background_blur_keyguard_disabled`
- `persist.sys.background_blur_supported`
- `persist.sys.background_blur_version`
- `persist.sys.fp.fod.location.X_Y`
- `persist.sys.fp.fod.size.width_height`
- `persist.sys.lpa.decode`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_default_resolution`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.support_view_smoothcorner`
- `persist.vendor.sys.fp.fod.location.X_Y`
- `persist.vendor.sys.fp.fod.size.width_height`
- `ro.miui.build.region`
- `ro.miui.cust_variant`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.font.mi_font_path`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.brand`
- `ro.product.device`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.vendor.display.dynamic_refresh_rate`
- `ro.vendor.fod.dimlayer.enable`
- `ro.vendor.touchfeature.type`

### ContentProvider URIs

- `content://aod.notification/notifications`
- `content://aod.part/part`
- `content://cn.nubia.identity/identity`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/synceddata`
- `content://com.android.bluetooth.ble.app.headsetdata.provider/unsynceddata`
- `content://com.android.settings.cloud.CloudSettings/cloud_all_data/notify`
- `content://com.android.settings.provider.MiuiSettingsDataProvider/dual_zone_info`
- `content://com.android.settings.provider.MiuiSettingsDataProvider/zone_info`
- `content://com.android.thememanager.settings_onlinewallpaper_provider`
- `content://com.android.thememanager.theme_provider`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.mi.health.provider.main`
- `content://com.mi.health.provider.main/`
- `content://com.mi.health.provider.main/widget/steps/goal`
- `content://com.mi.health.provider.main/widget/steps/simple`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.analytics.OneTrackProvider/monitorConfig`
- `content://com.miui.analytics.OneTrackProvider/traceId`
- `content://com.miui.android.fashiongallery.lockscreen_magazine_provider`
- `content://com.miui.aod.StyleDataProvider/history`
- `content://com.miui.aod.StyleDataProvider/theme`
- `content://com.miui.browser.global`
- `content://com.miui.cloudservice.StatProvider/open_sync_phone_state`
- `content://com.miui.cloudservice.StatProvider/open_sync_result`
- `content://com.miui.cloudservice.StatProvider/open_sync_time_consume`
- `content://com.miui.cloudservice.sync.SyncLogProvider`
- `content://com.miui.maml.provider`
- `content://com.miui.micloud/sync_result`
- `content://com.miui.miwallpaper.resource.wallpaper`
- `content://com.miui.systemui.keyguard.wallpaper`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.AIRPLANE_MODE`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BIND_XIAOMI_ACCOUNT_SERVICE`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CONFIGURATION_CHANGED`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.DATE_CHANGED`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DREAMING_STARTED`
- `android.intent.action.DREAMING_STOPPED`
- `android.intent.action.EXTERNAL_APPLICATIONS_AVAILABLE`
- `android.intent.action.EXTERNAL_APPLICATIONS_UNAVAILABLE`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.MY_PACKAGE_REPLACED`
- `android.intent.action.NEW_OUTGOING_CALL`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.OPEN_DOCUMENT_TREE`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_DATA_CLEARED`
- `android.intent.action.PACKAGE_FIRST_LAUNCH`
- `android.intent.action.PACKAGE_FULLY_REMOVED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`5`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libMiMainColor.so` | `354.2 KB` |
| `lib/arm64-v8a/libfastplayer.so` | `599.1 KB` |
| `lib/arm64-v8a/libmglnative.so` | `1011.9 KB` |
| `lib/arm64-v8a/libmiffmpeg_fastplayer.so` | `3.36 MB` |
| `lib/arm64-v8a/libmmkv.so` | `570.7 KB` |

### Bundled Assets (`92` total, top 40 shown)

- `assets/Beihaibei-Regular_colon.otf` (`17.0 KB`)
- `assets/C800.ttf` (`9.8 KB`)
- `assets/ChronicleDisplayCompressed-Semibold.otf` (`4.7 KB`)
- `assets/Cursive-Regular.otf` (`7.5 KB`)
- `assets/DelaGothicOne-HZ.otf` (`3.0 KB`)
- `assets/InterMono-SemiBold.otf` (`3.9 KB`)
- `assets/MiSansRounded-Medium_colon.otf` (`22.3 KB`)
- `assets/MiSerifDisplaySC_colon-Medium.otf` (`40.1 KB`)
- `assets/MiSerifSCVF.ttf` (`218.3 KB`)
- `assets/MiSerifTCVF.ttf` (`242.1 KB`)
- `assets/MochiyPopOne-Regularmono.otf` (`3.6 KB`)
- `assets/ShadowsIntoLightchinese-CHN.otf` (`11.5 KB`)
- `assets/Torokamono-medium.otf` (`3.4 KB`)
- `assets/bug_3_github.xml` (`0.9 KB`)
- `assets/common.xml` (`0.2 KB`)
- `assets/config/kg_classic_plus_style2.json` (`0.5 KB`)
- `assets/config/kg_classic_plus_style2_global.json` (`0.5 KB`)
- `assets/config/kg_classic_plus_style3.json` (`0.5 KB`)
- `assets/config/kg_classic_plus_style3_global.json` (`0.5 KB`)
- `assets/config/kg_classic_plus_style4.json` (`0.8 KB`)
- `assets/config/kg_classic_plus_style4_global.json` (`0.8 KB`)
- `assets/config/kg_classic_style1.json` (`0.5 KB`)
- `assets/config/kg_classic_style10.json` (`0.8 KB`)
- `assets/config/kg_classic_style4.json` (`0.5 KB`)
- `assets/config/kg_classic_style5.json` (`0.5 KB`)
- `assets/config/kg_classic_style5_global.json` (`0.5 KB`)
- `assets/config/kg_classic_style6.json` (`0.5 KB`)
- `assets/config/kg_classic_style7.json` (`0.5 KB`)
- `assets/config/kg_classic_style8.json` (`0.8 KB`)
- `assets/config/kg_classic_style9.json` (`0.8 KB`)
- `assets/config/kg_classic_style9_global.json` (`0.8 KB`)
- `assets/config/kg_doodle_style1.json` (`0.6 KB`)
- `assets/config/kg_doodle_style1_redmi.json` (`0.6 KB`)
- `assets/config/kg_doodle_style2.json` (`0.6 KB`)
- `assets/config/kg_eastern_a_style1.json` (`0.4 KB`)
- `assets/config/kg_eastern_a_style2.json` (`0.4 KB`)
- `assets/config/kg_eastern_a_style3.json` (`0.5 KB`)
- `assets/config/kg_eastern_a_style4.json` (`0.5 KB`)
- `assets/config/kg_eastern_b_style1.json` (`0.5 KB`)
- `assets/config/kg_eastern_b_style2.json` (`0.5 KB`)

