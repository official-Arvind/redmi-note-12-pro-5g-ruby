# Deep Reverse Engineering Analysis: `com.android.systemui`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.systemui` |
| **Label** | `System UI` |
| **APK Path** | `/system_ext/priv-app/MiuiSystemUI/MiuiSystemUI.apk` |
| **APK Size** | `55.05 MB` (`57,723,915` bytes) |
| **SHA-256** | `f4a25b21444538b93729ba4030b9f577b748194527ea50bf9b7c30ad017e66e9` |
| **Version** | `20230316.0` (code `202303160`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `4`
- **Total Classes**: `20,686` | **Methods**: `123,121` | **Fields**: `224,377` | **Strings**: `226,582`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.systemui.statusbar` | `3309` |
| `com.android.wm.shell` | `2209` |
| `com.android.systemui.qs` | `798` |
| `com.android.systemui.keyguard` | `774` |
| `com.google.android.material` | `490` |
| `com.android.keyguard` | `485` |
| `com.android.systemui.media` | `406` |
| `com.android.systemui.biometrics` | `352` |
| `com.android.systemui.controls` | `307` |
| `com.android.systemui.shade` | `236` |
| `com.android.systemui.screenshot` | `214` |
| `com.android.systemui.shared` | `199` |
| `com.android.systemui.util` | `198` |
| `com.miui.maml.elements` | `197` |
| `com.android.systemui.user` | `178` |
| `com.miui.maml` | `177` |
| `androidx.appcompat.widget` | `165` |
| `com.android.systemui.plugins` | `158` |
| `com.android.systemui` | `157` |
| `com.android.systemui.navigationbar` | `149` |
| `com.android.keyguard.clock` | `140` |
| `com.android.systemui.accessibility` | `140` |
| `com.android.systemui.dagger` | `138` |
| `com.miui.keyguard.biometrics` | `134` |
| `com.android.systemui.dreams` | `133` |
| `androidx.recyclerview.widget` | `121` |
| `com.miui.systemui.events` | `121` |
| `com.android.systemui.controlcenter` | `119` |
| `com.android.systemui.unfold` | `113` |
| `androidx.leanback.widget` | `109` |
| `com.android.systemui.tv` | `109` |
| `kotlinx.coroutines` | `108` |
| `com.android.systemui.animation` | `107` |
| `com.android.systemui.doze` | `106` |
| `com.android.systemui.log` | `104` |

### AIDL / Binder IPC Stubs

- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub$Proxy`
- `com.android.bluetooth.ble.app.IEasyTetherCoreCallback$Stub$$ExternalSyntheticLambda0`
- `com.android.bluetooth.ble.app.IMiuiNearbyApiService$Stub`
- `com.android.bluetooth.ble.app.IMiuiNearbyApiService$Stub$Proxy`
- `com.android.bluetooth.ble.app.IMiuiNearbyApiService$Stub$Proxy$$ExternalSyntheticLambda0`
- `com.android.keyguard.crossendsunlock.ISystemUIRemoteAuth$Stub`
- `com.android.keyguard.crossendsunlock.ISystemUIRemoteAuthCheckCallback$Stub$Proxy`
- `com.android.keyguard.negative.IKeyguardOverlay$Stub`
- `com.android.keyguard.negative.IKeyguardOverlay$Stub$Proxy`
- `com.android.systemui.fsgesture.GestureStubView$StubViewDisplayListener`
- `com.android.systemui.screenshot.ICrossProfileService$Stub$Proxy`
- `com.android.systemui.screenshot.IOnDoneCallback$Stub$Proxy`
- `com.android.systemui.screenshot.IScreenshotProxy$Stub$Proxy`
- `com.android.systemui.screenshot.appclips.IAppClipsScreenshotHelperService$Stub$Proxy`
- `com.android.systemui.shared.recents.IMiuiSystemUiProxy$Stub`
- `com.android.systemui.shared.recents.IOverviewProxy$Stub`
- `com.android.systemui.shared.recents.IOverviewProxy$Stub$Proxy`
- `com.android.systemui.shared.recents.ISystemUiProxy$Stub`
- `com.android.systemui.shared.system.smartspace.ILauncherUnlockAnimationController$Stub$Proxy`
- `com.android.systemui.shared.system.smartspace.ISysuiUnlockAnimationController$Stub`
- `com.android.systemui.unfold.progress.IUnfoldAnimation$Stub`
- `com.android.systemui.unfold.progress.IUnfoldTransitionListener$Stub$Proxy`
- `com.android.systemui.wallet.controller.IWalletCardsUpdatedListener$Stub$Proxy`
- `com.android.wm.shell.bubbles.IBubblesListener$Stub$Proxy`
- `com.android.wm.shell.desktopmode.IDesktopMode$Stub`
- `com.android.wm.shell.miuidesktopmode.IMiuiDesktopMode$Stub`
- `com.android.wm.shell.miuidesktopmode.IMiuiDesktopMode$Stub$Proxy`
- `com.android.wm.shell.miuimultiwinswitch.IMultiwinSwitch$Stub`
- `com.android.wm.shell.miuimultiwinswitch.IMultiwinSwitch$Stub$Proxy`
- `com.android.wm.shell.miuimultiwinswitch.IMultiwinSwitchListener$Stub`
- `com.android.wm.shell.miuimultiwinswitch.IMultiwinSwitchListener$Stub$Proxy`
- `com.android.wm.shell.onehanded.IOneHanded$Stub`
- `com.android.wm.shell.onehanded.IOneHanded$Stub$Proxy`
- `com.android.wm.shell.pip.IPip$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `61` | **Services**: `22` | **Receivers**: `17` | **Providers**: `11`
- **Uses Permissions**: `209` | **Custom Permissions**: `6` | **Shared Libraries**: `10`

### Activities (`61`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.systemui.screenshot.LongScreenshotActivity` | `false` | — |
| `com.android.systemui.screenshot.appclips.AppClipsTrampolineActivity` | `true` | `android.intent.action.LAUNCH_CAPTURE_CONTENT_ACTIVITY_FOR_NOTE`, `android.intent.category.DEFAULT` |
| `com.android.systemui.screenshot.appclips.AppClipsActivity` | `false` | — |
| `com.android.systemui.tuner.TunerActivity` | `true` | `com.android.settings.action.EXTRA_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.android.systemui.DemoMode` | `true` | `com.android.settings.action.DEMO_MODE`, `android.intent.category.DEFAULT` |
| `com.android.wm.shell.legacysplitscreen.ForcedResizableInfoActivity` | `false` | — |
| `com.android.systemui.usb.UsbConfirmActivity` | `true` | — |
| `com.android.systemui.usb.UsbPermissionActivity` | `true` | — |
| `com.android.systemui.usb.tv.TvUsbConfirmActivity` | `true` | — |
| `com.android.systemui.usb.tv.TvUsbPermissionActivity` | `true` | — |
| `com.android.systemui.usb.UsbResolverActivity` | `true` | — |
| `com.android.systemui.hdmi.HdmiCecSetMenuLanguageActivity` | `true` | — |
| `com.android.systemui.sensorprivacy.SensorUseStartedActivity` | `true` | — |
| `com.android.systemui.sensorprivacy.television.TvUnblockSensorActivity` | `true` | — |
| `com.android.systemui.sensorprivacy.television.TvSensorPrivacyChangedActivity` | `true` | — |
| `com.android.systemui.usb.UsbAccessoryUriActivity` | `true` | — |
| `com.android.systemui.usb.UsbContaminantActivity` | `true` | — |
| `com.android.systemui.usb.UsbDebuggingActivity` | `implicit` | — |
| `com.android.systemui.usb.UsbDebuggingSecondaryUserActivity` | `implicit` | — |
| `com.android.systemui.wifi.WifiDebuggingActivity` | `implicit` | — |
| `com.android.systemui.WifiDebuggingActivityAlias` | `true` | — |
| `com.android.systemui.wifi.WifiDebuggingSecondaryUserActivity` | `implicit` | — |
| `com.android.systemui.net.NetworkOverLimitActivity` | `true` | — |
| `com.android.systemui.media.MediaProjectionPermissionActivity` | `true` | — |
| `com.android.systemui.media.MediaProjectionAppSelectorActivity` | `false` | — |
| `com.android.systemui.statusbar.tv.notifications.TvNotificationPanelActivity` | `implicit` | — |
| `com.android.systemui.SlicePermissionActivity` | `true` | — |
| `com.android.systemui.telephony.ui.activity.SwitchToManagedProfileForCallActivity` | `true` | `android.telecom.action.SHOW_SWITCH_TO_WORK_PROFILE_FOR_CALL_DIALOG`, `android.intent.category.DEFAULT` |
| `com.android.systemui.DessertCase` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT` |
| `com.android.systemui.people.PeopleSpaceActivity` | `true` | `android.appwidget.action.APPWIDGET_CONFIGURE` |
| `com.android.systemui.people.widget.LaunchConversationActivity` | `implicit` | — |
| `com.android.systemui.keyguard.WorkLockActivity` | `false` | `android.app.action.CONFIRM_DEVICE_CREDENTIAL_WITH_USER`, `android.intent.category.DEFAULT` |
| `com.android.systemui.user.CreateUserActivity` | `false` | — |
| `com.android.systemui.Somnambulator` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.DESK_DOCK` |
| `com.android.systemui.settings.brightness.BrightnessDialog` | `true` | `com.android.intent.action.SHOW_BRIGHTNESS_DIALOG`, `android.intent.category.DEFAULT` |
| `com.android.systemui.contrast.ContrastDialogActivity` | `true` | `com.android.intent.action.SHOW_CONTRAST_DIALOG`, `android.intent.category.DEFAULT` |
| `com.android.systemui.ForegroundServicesDialog` | `true` | `android.intent.category.DEFAULT` |
| `com.android.systemui.clipboardoverlay.EditTextActivity` | `false` | — |
| `com.android.systemui.controls.management.ControlsProviderSelectorActivity` | `true` | — |
| `com.android.systemui.controls.management.ControlsEditingActivity` | `implicit` | — |
| `com.android.systemui.controls.management.ControlsFavoritingActivity` | `implicit` | — |
| `com.android.systemui.controls.ui.ControlsActivity` | `implicit` | — |
| `com.android.systemui.wallet.ui.WalletActivity` | `implicit` | — |
| `com.android.systemui.notetask.shortcut.CreateNoteTaskShortcutActivity` | `true` | `android.intent.action.CREATE_SHORTCUT`, `android.intent.category.DEFAULT` |
| `com.android.systemui.notetask.shortcut.LaunchNoteTaskActivity` | `true` | `com.android.systemui.action.LAUNCH_NOTE_TASK`, `android.intent.category.DEFAULT` |

*...and 16 additional activities omitted for brevity.*

### Services (`22`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.systemui.SystemUIService` | `true` | — |
| `com.android.systemui.wallet.controller.WalletContextualLocationsService` | `true` | — |
| `com.android.systemui.dump.SystemUIAuxiliaryDumpService` | `false` | — |
| `com.android.systemui.SystemUISecondaryUserService` | `false` | — |
| `com.android.systemui.screenshot.TakeScreenshotService` | `false` | — |
| `com.android.systemui.screenshot.ScreenshotProxyService` | `false` | — |
| `com.android.systemui.screenshot.ScreenshotCrossProfileService` | `false` | — |
| `com.android.systemui.screenshot.appclips.AppClipsScreenshotHelperService` | `false` | — |
| `com.android.systemui.screenshot.appclips.AppClipsService` | `true` | — |
| `com.android.systemui.screenrecord.RecordingService` | `implicit` | — |
| `com.android.systemui.wallpapers.ImageWallpaper` | `true` | — |
| `com.android.systemui.people.PeopleBackupFollowUpJob` | `implicit` | — |
| `com.android.systemui.DessertCaseDream` | `true` | `android.intent.category.DEFAULT` |
| `com.android.systemui.keyguard.KeyguardService` | `true` | — |
| `com.android.systemui.dreams.DreamOverlayService` | `true` | — |
| `com.android.systemui.controls.controller.AuxiliaryPersistenceWrapper$DeletionJobService` | `implicit` | — |
| `com.android.systemui.notetask.NoteTaskControllerUpdateService` | `implicit` | — |
| `com.android.systemui.doze.DozeService` | `true` | — |
| `com.miui.systemui.analytics.SettingsJobSchedulerService` | `implicit` | — |
| `com.miui.systemui.analytics.NotificationJobSchedulerService` | `implicit` | — |
| `com.android.keyguard.crossendsunlock.SystemUIRemoteAuthService` | `true` | `miui.intent.action.CROSS_ENDS_UNLOCK` |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |

### Broadcast Receivers (`17`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.systemui.screenshot.ScreenshotServiceErrorReceiver` | `false` | — |
| `com.android.systemui.SysuiRestartReceiver` | `false` | `com.android.systemui.action.RESTART` |
| `com.android.systemui.screenshot.ActionProxyReceiver` | `false` | — |
| `com.android.systemui.screenshot.DeleteScreenshotReceiver` | `false` | — |
| `com.android.systemui.screenshot.SmartActionsReceiver` | `false` | — |
| `com.android.systemui.people.widget.PeopleSpaceWidgetProvider` | `true` | `android.appwidget.action.APPWIDGET_UPDATE` |
| `com.android.systemui.people.widget.PeopleSpaceWidgetPinnedReceiver` | `implicit` | — |
| `com.android.systemui.controls.management.ControlsRequestReceiver` | `true` | `android.service.controls.action.ADD_CONTROL` |
| `com.android.systemui.tuner.TunerService$ClearReceiver` | `false` | `com.android.systemui.action.CLEAR_TUNER` |
| `com.android.systemui.statusbar.KeyboardShortcutsReceiver` | `true` | `com.android.intent.action.DISMISS_KEYBOARD_SHORTCUTS`, `com.android.intent.action.SHOW_KEYBOARD_SHORTCUTS` |
| `com.android.systemui.media.dialog.MediaOutputDialogReceiver` | `true` | `com.android.systemui.action.LAUNCH_MEDIA_OUTPUT_DIALOG`, `com.android.systemui.action.LAUNCH_MEDIA_OUTPUT_BROADCAST_DIALOG`, `com.android.systemui.action.DISMISS_MEDIA_OUTPUT_DIALOG` |
| `com.android.systemui.volume.VolumePanelDialogReceiver` | `true` | `android.settings.panel.action.VOLUME`, `com.android.systemui.action.LAUNCH_VOLUME_PANEL_DIALOG`, `com.android.systemui.action.DISMISS_VOLUME_PANEL_DIALOG` |
| `com.miui.systemui.MiuiKeyboardShortcutsReceiver` | `true` | `com.miui.systemui.action.KEYBOARD_SHORTCUTS` |
| `com.android.systemui.SecretCodeBroadcastReceiver` | `true` | `android.telephony.action.SECRET_CODE` |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |
| `androidx.remotecallback.ProviderRelayReceiver` | `implicit` | — |
| `com.android.systemui.safemode.SafemodeReceiver` | `false` | — |

### Content Providers (`11`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.systemui.people.PeopleProvider` | `true` | — |
| `androidx.core.content.FileProvider` | `false` | — |
| `com.android.systemui.keyguard.KeyguardSliceProvider` | `true` | — |
| `com.android.keyguard.clock.ClockOptionsProvider` | `false` | — |
| `com.android.systemui.keyguard.CustomizationProvider` | `true` | — |
| `androidx.startup.InitializationProvider` | `false` | — |
| `com.android.keyguard.WallpaperProvider` | `true` | — |
| `com.android.keyguard.NotificationProvider` | `false` | — |
| `com.android.systemui.aiaction.AiActionsProvider` | `true` | `hyperos.action.AIACTION_PROVIDER`, `android.intent.category.DEFAULT` |
| `com.android.systemui.statusbar.notification.NotificationProviderPublic` | `true` | — |
| `com.android.systemui.statusbar.notification.NotificationProvider` | `true` | — |

### Custom Permissions Declared

- `android.permission.CUSTOMIZE_SYSTEM_UI`
- `com.android.systemui.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.android.systemui.permission.FLAGS`
- `com.android.systemui.permission.PLUGIN`
- `com.android.systemui.permission.SELF`
- `miui.permission.CROSS_ENDS_UNLOCK`

### Shared & Native Library Dependencies

- `android.view.PROPERTY_MIUI_SMOOTH_CORNER_ENABLED`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `com.android.systemui.monet_enabled`
- `com.miui.system`
- `miui.supportShutDownPassword`
- `miui.systemui.notification_version`
- `miui.systemui.status_bar_version`
- `miui.systemui.wallpaper_zoom_supported`
- `miui.systemui_base_version`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.advanced_visual_release`
- `persist.sys.background_blur_keyguard_disabled`
- `persist.sys.background_blur_supported`
- `persist.sys.background_blur_version`
- `persist.sys.bluetooth_restricte_state`
- `persist.sys.carrier.name`
- `persist.sys.cota.carrier`
- `persist.sys.frontcamera_type`
- `persist.sys.lpa.decode`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_default_resolution`
- `persist.sys.miui_optimization`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.notification_rank`
- `persist.sys.notification_ver`
- `persist.sys.support_view_smoothcorner`
- `persist.sys.systemui.mitileopt_enable`
- `persist.vendor.accelerate.charge`
- `persist.vendor.bluetooth.hostloglevel`
- `persist.vendor.bluetooth.leaudio_mode`
- `persist.vendor.extreme.mode`
- `persist.vendor.sys.fp.expolevel`
- `persist.vendor.sys.fp.fod.location.X_Y`
- `persist.vendor.sys.fp.fod.size.width_height`
- `persist.vendor.wlan.disable.eht`
- `ro.miui.backdrop_sampling_enabled`
- `ro.miui.build.region`
- `ro.miui.cts`
- `ro.miui.cust_variant`
- `ro.miui.customized.region`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.notch`
- `ro.miui.product.home`
- `ro.miui.region`
- `ro.miui.singlesim`

### Referenced Sysfs / Vendor / Proc Paths

- `/sys/class/leds/flashlight/brightness`
- `/sys/class/leds/spotlight/brightness`
- `/sys/class/power_supply/wireless/signal_strength`

### ContentProvider URIs

- `content://aod.notification/notifications`
- `content://call_log/calls`
- `content://cn.nubia.identity/identity`
- `content://com.android.camera.splashProvider`
- `content://com.android.settings.cloud.CloudSettings/cloud_all_data/notify`
- `content://com.android.settings.provider.MiuiSettingsDataProvider/dual_zone_info`
- `content://com.android.settings.provider.MiuiSettingsDataProvider/zone_info`
- `content://com.android.systemui.keyguard/action`
- `content://com.android.systemui.keyguard/alarm`
- `content://com.android.systemui.keyguard/date`
- `content://com.android.systemui.keyguard/dnd`
- `content://com.android.systemui.keyguard/header`
- `content://com.android.systemui.keyguard/main`
- `content://com.android.systemui.keyguard/media`
- `content://com.android.thememanager.theme_provider`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.mi.health.provider.main/`
- `content://com.mi.health.provider.main/activity/steps/brief`
- `content://com.mi.health.provider.main/sleep/report`
- `content://com.mi.health.provider.main/widget/stand/simple`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.euicc.provider`
- `content://com.miui.maml.provider`
- `content://com.miui.networkassistant.provider/bill_traffic_inquire`
- `content://com.miui.networkassistant.provider/datausage_noti_status`
- `content://com.miui.notification.notificationUsage`
- `content://com.miui.notification.notificationUsage/notification_usage`
- `content://com.miui.powercenter.powersaver`
- `content://com.miui.powercenter.provider`
- `content://com.miui.virtualsim.provider.virtualsimInfo`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED`
- `android.intent.action.ACTION_DEFAULT_VOICE_SUBSCRIPTION_CHANGED`
- `android.intent.action.ACTION_IMS_REGISTED`
- `android.intent.action.ACTION_IMS_REGISTED0`
- `android.intent.action.ACTION_IMS_REGISTED1`
- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.ACTION_PREFERRED_ACTIVITY_CHANGED`
- `android.intent.action.ACTION_SHUTDOWN`
- `android.intent.action.ACTION_SPEECH_CODEC_IS_HD`
- `android.intent.action.AIRPLANE_MODE`
- `android.intent.action.ANY_DATA_STATE`
- `android.intent.action.APPLICATION_MESSAGE_QUERY`
- `android.intent.action.APPLICATION_MESSAGE_UPDATE`
- `android.intent.action.ASSIST`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BLUETOOTH_HANDSFREE_BATTERY_CHANGED`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.CALL`
- `android.intent.action.CAPTURE_SCREENSHOT`
- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.CONFIGURATION_CHANGED`
- `android.intent.action.CREATE_NOTE`
- `android.intent.action.DATE_CHANGED`
- `android.intent.action.DEVICE_LOCKED_CHANGED`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DOCK_EVENT`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`2`)

| Library | Size |
| :--- | :--- |
| `lib/arm64/libffavc.hyperos.so (external)` | `970.4 KB` |
| `lib/arm64/libpag.hyperos.so (external)` | `2.94 MB` |

### Bundled Assets (`22` total, top 40 shown)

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
- `assets/fonts/Flynnsans-charge.otf` (`5.9 KB`)
- `assets/fonts/MiClock-Light.otf` (`21.1 KB`)
- `assets/fonts/MiClock-Thin.otf` (`13.2 KB`)
- `assets/fonts/Mitype2018-35.otf` (`4.3 KB`)
- `assets/fonts/Mitype2018-50.otf` (`4.3 KB`)
- `assets/fonts/Mitype2018-60.otf` (`4.3 KB`)
- `assets/fonts/Mitype2018-clock.ttf` (`4.9 KB`)
- `assets/fonts/MitypeMonoRoundedNormalCondensed.otf` (`4.8 KB`)
- `assets/fonts/MitypeRoundedNormal.otf` (`4.6 KB`)

### `res/xml/` Configuration Files (`17`)

- `res/xml/combined_qs_header_scene.xml` (`3808` B)
- `res/xml/fileprovider.xml` (`672` B)
- `res/xml/large_screen_shade_header.xml` (`2800` B)
- `res/xml/lockscreen_settings.xml` (`1144` B)
- `res/xml/media_recommendation_collapsed.xml` (`2368` B)
- `res/xml/media_recommendation_expanded.xml` (`3020` B)
- `res/xml/media_recommendations_view_collapsed.xml` (`1612` B)
- `res/xml/media_recommendations_view_expanded.xml` (`1860` B)
- `res/xml/media_session_collapsed.xml` (`7040` B)
- `res/xml/media_session_expanded.xml` (`7052` B)
- `res/xml/miui_systemui_ai_actions.xml` (`2104` B)
- `res/xml/nav_bar_tuner.xml` (`1732` B)
- `res/xml/other_settings.xml` (`652` B)
- `res/xml/people_space_widget_info.xml` (`824` B)
- `res/xml/qqs_header.xml` (`3000` B)
- `res/xml/qs_header.xml` (`2804` B)
- `res/xml/tuner_prefs.xml` (`4064` B)

