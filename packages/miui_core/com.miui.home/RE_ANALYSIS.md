# Deep Reverse Engineering Analysis: `com.miui.home`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.home` |
| **Label** | `System launcher` |
| **APK Path** | `/product/priv-app/MiuiHome/MiuiHome.apk` |
| **APK Size** | `20.60 MB` (`21,596,840` bytes) |
| **SHA-256** | `9b4043c3607bb24822eddbbc416ae526a1ec9dd92e5158bbb475e72f273c5cd6` |
| **Version** | `RELEASE-5.39.31.10408-01142159` (code `539320408`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `2`
- **Total Classes**: `13,351` | **Methods**: `101,840` | **Fields**: `72,204` | **Strings**: `119,862`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.miui.home.launcher` | `2938` |
| `com.miui.home.recents` | `962` |
| `com.google.firebase.crashlytics` | `338` |
| `com.miui.maml.elements` | `252` |
| `com.google.android.datatransport` | `251` |
| `com.android.systemui.shared` | `229` |
| `com.google.android.filament` | `221` |
| `com.miui.maml` | `184` |
| `androidx.datastore.preferences.protobuf` | `171` |
| `android.support.v4.media` | `167` |
| `androidx.appcompat.widget` | `167` |
| `com.mi.google.gson` | `160` |
| `androidx.recyclerview.widget` | `149` |
| `com.market.sdk` | `147` |
| `com.miui.miuiwidget.servicedelivery` | `147` |
| `com.google.gson.internal` | `146` |
| `androidx.fragment.app` | `124` |
| `kotlinx.coroutines` | `117` |
| `com.google.android.gms` | `116` |
| `com.google.firebase.sessions` | `108` |
| `com.miui.home.settings` | `105` |
| `com.miui.maml.data` | `101` |
| `miuix.appcompat.internal.app` | `99` |
| `com.miui.home.library` | `98` |
| `com.xiaomi.onetrack.util` | `88` |
| `com.miui.maml.util` | `85` |
| `androidx.preference` | `84` |
| `androidx.core.view` | `83` |
| `miuix.preference` | `79` |
| `com.android.systemui.fsgesture` | `77` |
| `miuix.appcompat.internal.view` | `76` |
| `okhttp3` | `71` |
| `com.miui.home.safemode` | `69` |
| `androidx.transition` | `68` |
| `com.xiaomi.dist.handoff` | `68` |

### AIDL / Binder IPC Stubs

- `android.app.IMiuiActivityObserver$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.media.MediaBrowserCompat$ConnectionCallback$StubApi21`
- `android.support.v4.media.MediaBrowserCompat$ItemCallback$StubApi23`
- `android.support.v4.media.MediaBrowserCompat$SubscriptionCallback$StubApi21`
- `android.support.v4.media.session.IMediaControllerCallback$Stub`
- `android.support.v4.media.session.IMediaControllerCallback$Stub$Proxy`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubApi21`
- `android.support.v4.media.session.MediaSessionCompat$Callback$StubApi21`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `android.view.IBarFollowAnimationRunner$Stub`
- `android.view.IBarFollowAnimationRunner$Stub$Proxy`
- `android.view.IDisplayFoldListener$Stub`
- `android.view.IDisplayFoldListener$Stub$Proxy`
- `android.window.IGestureStateUpdateCallback$Stub`
- `android.window.IGestureStateUpdateCallback$Stub$Proxy`
- `android.window.IHyperRemoteTransition$Stub`
- `android.window.IHyperRemoteTransitionFinishedCallback$Stub`
- `android.window.IHyperRemoteTransitionFinishedCallback$Stub$Proxy`
- `android.window.IRemoteTransition$Stub`
- `android.window.IWindowContainerTransactionCallback$Stub`
- `android.window.IWindowContainerTransactionCallback$Stub$Proxy`
- `com.android.systemui.fsgesture.IFsGestureCallback$Stub`
- `com.android.systemui.fsgesture.IFsGestureService$Stub`
- `com.android.systemui.fsgesture.IFsGestureService$Stub$Proxy`
- `com.android.systemui.shared.recents.IMiuiSystemUiProxy$Stub`
- `com.android.systemui.shared.recents.IMiuiSystemUiProxy$Stub$Proxy`
- `com.android.systemui.shared.recents.IOverviewProxy$Stub`
- `com.android.systemui.shared.recents.IOverviewProxy$Stub$Proxy`
- `com.android.systemui.shared.recents.IRecentsAnimationRunnerAtLeastS$Stub`
- `com.android.systemui.shared.recents.ISystemUiProxy$Stub`
- `com.android.systemui.shared.recents.ISystemUiProxy$Stub$Proxy`
- `com.android.wm.shell.multitasking.common.IMultiTaskingStateChangeListener$Stub`
- `com.android.wm.shell.multitasking.common.IMultiTaskingStateChangeListener$Stub$Proxy`
- `com.android.wm.shell.multitasking.common.IMultiTaskingStateManager$Stub`
- `com.android.wm.shell.multitasking.common.IMultiTaskingStateManager$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `25` | **Services**: `9` | **Receivers**: `16` | **Providers**: `11`
- **Uses Permissions**: `131` | **Custom Permissions**: `8` | **Shared Libraries**: `49`

### Activities (`25`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.home.launcher.Launcher` | `true` | `android.intent.action.MAIN`, `android.intent.action.SHOW_WORK_APPS`, `android.intent.category.HOME` |
| `com.miui.home.launcher.SecondaryDisplayLauncher` | `true` | `android.intent.action.MAIN`, `android.intent.category.SECONDARY_HOME`, `android.intent.category.DEFAULT` |
| `com.miui.home.launcher.AddItemActivity` | `true` | `android.content.pm.action.CONFIRM_PIN_SHORTCUT`, `android.content.pm.action.CONFIRM_PIN_APPWIDGET` |
| `com.miui.home.settings.MiuiHomeSettingActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.home.settings.AllAppsSettingsActivity` | `true` | `com.miui.home.action.ALL_APPS_SETTINGS`, `com.miui.home.action.LAUNCHER_SLIDEUP_SETTING`, `android.intent.category.DEFAULT` |
| `com.miui.home.settings.LauncherPersonalAssistantSettingActivity` | `true` | `com.miui.home.action.LAUNCHER_PERSONAL_ASSISTANT_SETTING`, `android.intent.category.DEFAULT` |
| `com.miui.newhome.business.ui.PhotoActivity` | `true` | `miui.home.action.PHOTO`, `android.intent.category.DEFAULT` |
| `com.miui.home.recents.settings.NavigationBarTypeActivity` | `true` | `com.miui.home.action.navigation_bar_type_settings`, `android.intent.category.DEFAULT` |
| `com.miui.home.recents.settings.TaskStackViewLayoutStyleActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.home.recents.settings.NavigationPositionActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.home.settings.IconCustomizeActivity` | `true` | `com.miui.home.action.ICON_CUSTOMIZE`, `android.intent.category.DEFAULT` |
| `com.miui.home.launcher.allapps.settings.CategorySettingActivity` | `true` | `com.miui.home.action.CATEGORY_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.miui.home.launcher.allapps.settings.DrawerBackgroundActivity` | `true` | `com.miui.home.action.DRAWER_COLOR_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.miui.home.launcher.allapps.category.AppCategoryAddActivity` | `implicit` | — |
| `com.miui.home.launcher.allapps.category.AppCategorySelectActivity` | `implicit` | — |
| `com.miui.home.recents.RecentsActivity` | `true` | — |
| `com.miui.home.settings.AllHideAppActivity` | `true` | `com.miui.home.settings.action.ALL_HIDE_APP_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.miui.home.settings.AllDeleteAppActivity` | `true` | `com.miui.home.settings.action.DELETED_SYSTEM_APPS_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.android.systemui.fsgesture.FsGestureBackDemoActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.android.systemui.fsgesture.DemoIntroduceAct` | `true` | `android.intent.category.DEFAULT` |
| `com.android.systemui.fsgesture.HomeDemoAct` | `true` | `android.intent.category.DEFAULT` |
| `com.android.systemui.fsgesture.DrawerDemoAct` | `true` | `android.intent.category.DEFAULT` |
| `com.android.systemui.fsgesture.DemoFinishAct` | `true` | — |
| `com.android.systemui.fsgesture.AppQuickSwitchActivity` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.home.safemode.SafeLauncher` | `false` | — |

### Services (`9`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.home.launcher.AnalyticalDataCollectorJobService` | `implicit` | — |
| `com.miui.home.launcher.snapshot.HomeSnapshotHelperService` | `true` | — |
| `com.miui.home.launcher.cloudbackup.BackupRestoreHomeService` | `true` | `com.miui.home.action.BACKUP_HOME`, `com.miui.home.action.RESTORE_HOME` |
| `com.miui.maml.elements.MusicListenerService` | `true` | — |
| `com.miui.home.recents.TouchInteractionService` | `true` | `android.intent.action.QUICKSTEP_SERVICE` |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `com.google.firebase.sessions.SessionLifecycleService` | `false` | — |
| `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery` | `false` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService` | `false` | — |

### Broadcast Receivers (`16`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.home.launcher.IconReorganizeMonitor` | `true` | `com.miui.home.action.CLEAR_BACKUP`, `com.miui.home.action.RESET_HOME`, `com.miui.home.action.AUTO_FILL_CURRENT` |
| `com.miui.home.launcher.InstallShortcutReceiver` | `true` | `com.android.launcher.action.INSTALL_SHORTCUT` |
| `com.miui.home.launcher.UninstallShortcutReceiver` | `true` | `com.miui.home.launcher.action.UNINSTALL_SHORTCUT` |
| `com.miui.home.launcher.offlinewidget.OfflineWidgetReceiver` | `true` | — |
| `com.miui.home.launcher.offlinewidget.OfflineMamlReceiver` | `true` | — |
| `com.miui.home.launcher.InstallWidgetReceiver` | `true` | `com.miui.home.launcher.action.INSTALL_WIDGET` |
| `com.miui.home.launcher.WallpaperEffectFinishReceiver` | `true` | — |
| `com.miui.home.launcher.UninstallWidgetReceiver` | `true` | `com.miui.home.launcher.action.UNINSTALL_WIDGET` |
| `com.miui.home.launcher.IronSource.IronSourcePreInstallReceiver` | `true` | `com.miui.sec.external.intent.action.PRE_INSTALL` |
| `com.miui.home.launcher.SecretCodeBroadcastReceiver` | `true` | `android.telephony.action.SECRET_CODE` |
| `com.miui.home.launcher.LanguageReceiver` | `true` | `android.intent.action.LOCALE_CHANGED` |
| `com.miui.home.launcher.PackageClearDataReceiver` | `true` | `android.intent.action.PACKAGE_DATA_CLEARED` |
| `com.miui.home.launcher.oldman.ElderlyManModeChangedReceiver` | `true` | `com.xiaomi.action.ELDERLY_MODE` |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |
| `com.xiaomi.dist.handoff.system.ServiceStartReceiver` | `false` | — |
| `com.xiaomi.dist.handoff.system.PackageReceiver` | `false` | — |

### Content Providers (`11`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.home.launcher.LauncherProvider` | `true` | — |
| `com.miui.home.launcher.SearchBarStyleDataProvider` | `true` | — |
| `com.miui.home.launcher.AppStatusProvider` | `false` | — |
| `com.miui.home.launcher.HideAppProvider` | `true` | — |
| `androidx.core.content.FileProvider` | `false` | — |
| `com.miui.home.settings.SettingsSearchProvider` | `true` | `miui.intent.action.SETTINGS_SEARCH_PROVIDER` |
| `com.miui.home.launcher.CategoryProvider` | `true` | — |
| `com.miui.home.launcher.bigicon.IconSizeProvider` | `true` | — |
| `com.miui.maml.MamlProvider` | `true` | — |
| `com.miui.bugreport.logprovider.DumpLogProvider` | `true` | `com.miui.bugreport.intent.ACTION_DUMP_CACHED_LOG` |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.launcher.permission.INSTALL_SHORTCUT`
- `com.android.launcher.permission.READ_SETTINGS`
- `com.android.launcher.permission.WRITE_SETTINGS`
- `com.miui.home.launcher.permission.INSTALL_WIDGET`
- `com.miui.home.launcher.permission.LOADING_STATUS`
- `com.miui.home.launcher.permission.REMOVE_WIDGET`
- `com.miui.home.launcher.permission.UNINSTALL_SHORTCUT`
- `com.miui.home.launcher.permission.UNINSTALL_WIDGET`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `appcompat`
- `bottomsheet`
- `cardview`
- `com.android.launcher3.launcher_dump_provider`
- `com.android.thememanager.PRIV_PATH_RES`
- `com.miui.bugreport.DEFAULT_LOG_DIR`
- `com.miui.core`
- `com.miui.maml.sdk`
- `com.miui.system`
- `com.xiaomi.mirror.relay_recents`
- `firebase_analytics_collection_enabled`
- `firebase_crashlytics_collection_enabled`
- `google_analytics_adid_collection_enabled`
- `google_analytics_ssaid_collection_enabled`
- `hide_gesture_for_security_space_guide`
- `ignore_rro_relaunch`
- `libffavc.hyperos.so`
- `libpag.hyperos.so`
- `miui.blurRelaunch`
- `miui.home.settings.simplified`
- `miui.home.status_bar_version`
- `miui.home.supportMiuiPin`
- `miui.screenOrientation`
- `miui.supportFlipFullScreen`
- `miui.supports_wallpaper_zoom_out`
- `miui.xiaoai.disable_swipe_up_gesture`
- `miuiHome_support_consistency_appvault_settings`
- `miui_private_label`
- `miuiwidget.global.compat.version`
- `miuixstretchablewidget`
- `not_support_wallpaper_backup`
- `notch.config`
- `pag-hyperos-release.jar`
- `pickerwidget`
- `popupwidget`
- `show_permission_instruction`
- `supportOperationIconV2`
- `supportPABlur`
- `supportPaidWidget`
- `supportRecents`
- `supportServiceDelivery`
- `supportSplitRatio1_9`
- `support_mixed_content_picker_version`
- `support_new_home_new_dynamic_effect`
- `synShortcut`
- `visualcheck`
- `xiaoai.supportGestureLineWakeUp`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.advanced_visual_release`
- `persist.sys.background_blur_supported`
- `persist.sys.cota.carrier`
- `persist.sys.enable_rtmode`
- `persist.sys.gesture_anim_magic_speed`
- `persist.sys.hyper_transition`
- `persist.sys.lpa.decode`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_feature_config`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.prestart.proc`
- `persist.sys.support_view_smoothcorner`
- `ro.miui.build.region`
- `ro.miui.cust_variant`
- `ro.miui.customized.region`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.notch`
- `ro.miui.region`
- `ro.miui.shell_anim_enable_fcb`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.brand`
- `ro.product.cpu.abilist`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.product.system.device`
- `ro.vendor.display.dynamic_refresh_rate`

### Referenced Sysfs / Vendor / Proc Paths

- `/product/etc/removable_apk_info.xml`
- `/vendor/etc/device_features`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.android.provision.provider/appdata`
- `content://com.android.provision.provider/dotinfo`
- `content://com.android.quicksearchbox.xiaomi/transfer`
- `content://com.android.settings.cloud.CloudSettings/cloud_all_data/notify`
- `content://com.android.thememanager.provider/lockscreen`
- `content://com.android.thememanager.theme_provider`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.mfashiongallery.emag.file/dkmgs/wallpaper`
- `content://com.mi.globalminusscreen.widget.external`
- `content://com.milink.service.circulate`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.analytics.OneTrackProvider/traceId`
- `content://com.miui.cloudbackup`
- `content://com.miui.home.app.hide`
- `content://com.miui.home.app.hide/update_miui_hide_app_list`
- `content://com.miui.home.launcher.category`
- `content://com.miui.home.launcher.category/category`
- `content://com.miui.home.launcher.category/favorites`
- `content://com.miui.home.launcher.category/repository`
- `content://com.miui.home.launcher.settings/favorites`
- `content://com.miui.home.launcher.status/table_app_state`
- `content://com.miui.maml.provider`
- `content://com.miui.miwallpaper.keyguard.wallpaper`
- `content://com.miui.personalassistant.servicedeliver.advert.track.provider`
- `content://com.miui.personalassistant.servicedeliver.system.provider`
- `content://com.miui.powerkeeper.configure`
- `content://com.miui.securitycenter.provider/update_privacyapps_icon`
- `content://com.vivo.vms.IdProvider/IdentifierId/OAID`
- `content://com.xiaomi.discover.preferences`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_MARKET_RECOMMEND_SHORTCUT_DELETED`
- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.ACTION_PREFERRED_ACTIVITY_CHANGED`
- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.AIRPLANE_MODE`
- `android.intent.action.APPLICATION_MESSAGE_QUERY`
- `android.intent.action.APPLICATION_MESSAGE_UPDATE`
- `android.intent.action.ASSIST`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CALL`
- `android.intent.action.CONFIGURATION_CHANGED`
- `android.intent.action.CREATE_SHORTCUT`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DREAMING_STARTED`
- `android.intent.action.DREAMING_STOPPED`
- `android.intent.action.EDIT`
- `android.intent.action.EXTERNAL_APPLICATIONS_AVAILABLE`
- `android.intent.action.EXTERNAL_APPLICATIONS_UNAVAILABLE`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.MANAGED_PROFILE_ADDED`
- `android.intent.action.MANAGED_PROFILE_AVAILABLE`
- `android.intent.action.MANAGED_PROFILE_REMOVED`
- `android.intent.action.MANAGED_PROFILE_UNAVAILABLE`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`4`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libfilament-jni.so` | `966.2 KB` |
| `lib/arm64-v8a/libfilament-utils-jni.so` | `194.2 KB` |
| `lib/arm64-v8a/libgltfio-jni.so` | `2.18 MB` |
| `lib/arm64-v8a/libjniLibs.so` | `5.6 KB` |

### Bundled Assets (`30` total, top 40 shown)

- `assets/app_cate/cat_1.json` (`23.1 KB`)
- `assets/app_cate/cat_10.json` (`9.7 KB`)
- `assets/app_cate/cat_11.json` (`44.1 KB`)
- `assets/app_cate/cat_2.json` (`56.9 KB`)
- `assets/app_cate/cat_3.json` (`29.8 KB`)
- `assets/app_cate/cat_4.json` (`85.6 KB`)
- `assets/app_cate/cat_5.json` (`19.7 KB`)
- `assets/app_cate/cat_6.json` (`10.4 KB`)
- `assets/app_cate/cat_7.json` (`205.6 KB`)
- `assets/app_cate/cat_8.json` (`46.6 KB`)
- `assets/app_cate/cat_9.json` (`20.5 KB`)
- `assets/clock17-Regular.ttf` (`5.2 KB`)
- `assets/dexopt/baseline.prof` (`1.1 KB`)
- `assets/dexopt/baseline.profm` (`0.1 KB`)
- `assets/download_maml/manifest.xml` (`1.8 KB`)
- `assets/download_maml/materials/icon.filamat` (`30.8 KB`)
- `assets/drawer_mode_animation.json` (`37.2 KB`)
- `assets/drawer_mode_animation_fold_land.json` (`53.1 KB`)
- `assets/drawer_mode_animation_fold_large.json` (`53.0 KB`)
- `assets/drawer_mode_support_jeejen_animation.json` (`37.2 KB`)
- `assets/dump` (`0.7 KB`)
- `assets/fonts/mihome_icons.ttf` (`3.0 KB`)
- `assets/international_pull_down_to_search_dark.json` (`102.7 KB`)
- `assets/international_pull_down_to_search_light.json` (`97.4 KB`)
- `assets/international_slide_up_to_content_dark.json` (`28.3 KB`)
- `assets/international_slide_up_to_content_light.json` (`28.3 KB`)
- `assets/jeejen_mode_animation.json` (`52.2 KB`)
- `assets/mitype-clock.ttf` (`14.2 KB`)
- `assets/pull_down_to_search_dark.json` (`104.7 KB`)
- `assets/pull_down_to_search_light.json` (`100.3 KB`)

