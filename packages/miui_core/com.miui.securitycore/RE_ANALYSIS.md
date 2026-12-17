# Deep Reverse Engineering Analysis: `com.miui.securitycore`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.securitycore` |
| **Label** | `System features plug-in` |
| **APK Path** | `/product/app/SecurityCoreAdd/SecurityCoreAdd.apk` |
| **APK Size** | `35.83 MB` (`37,572,168` bytes) |
| **SHA-256** | `60996942c80296eed62fad8ee25fcfff91298344f2982a38b247b729a4623536` |
| **Version** | `2.2.9-2-250408` (code `40000229`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `4,599` | **Methods**: `29,859` | **Fields**: `15,265` | **Strings**: `21,367`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.material` | `178` |
| `androidx.appcompat.widget` | `176` |
| `androidx.recyclerview.widget` | `116` |
| `androidx.fragment.app` | `93` |
| `miuix.appcompat.internal.app` | `89` |
| `androidx.lifecycle` | `80` |
| `h0` | `79` |
| `miuix.appcompat.app` | `77` |
| `androidx.preference` | `63` |
| `miuix.animation.controller` | `54` |
| `o1` | `54` |
| `h1` | `52` |
| `p6` | `51` |
| `u5` | `51` |
| `miuix.appcompat.internal.view` | `48` |
| `miuix.preference` | `48` |
| `miuix.animation.internal` | `47` |
| `com.miui.securityspace.ui` | `44` |
| `miuix.animation` | `44` |
| `q1` | `43` |
| `com.miui.miinput.stylus` | `42` |
| `d` | `42` |
| `androidx.emoji2.text` | `39` |
| `com.miui.miinput.keyboard` | `39` |
| `miuix.animation.property` | `37` |
| `y0` | `37` |
| `miuix.animation.utils` | `34` |
| `miuix.pickerwidget.widget` | `34` |
| `com.miui.securityspace.service` | `33` |
| `androidx.appcompat.view.menu` | `32` |
| `com.miui.miinput.gesture` | `32` |
| `miuix.animation.physics` | `32` |
| `miuix.animation.easing` | `31` |
| `a2` | `29` |
| `qb` | `29` |

### AIDL / Binder IPC Stubs

- `com.xiaomi.mimotion.IMimotionModeCallback$Stub`
- `com.xiaomi.mimotion.IMimotionModeCallback$Stub$Proxy`
- `com.xiaomi.mimotion.IMimotionModeService$Stub`
- `com.xiaomi.mimotion.IMimotionModeService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `67` | **Services**: `26` | **Receivers**: `11` | **Providers**: `4`
- **Uses Permissions**: `54` | **Custom Permissions**: `9` | **Shared Libraries**: `10`

### Activities (`67`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.securityspace.ui.activity.PrivateSpaceMainActivity` | `true` | `miui.intent.action.PRIVATE_SPACE_SETTING`, `android.intent.category.DEFAULT` |
| `com.miui.securityspace.settings.SecondSpaceSettingActivity` | `true` | — |
| `com.miui.securityspace.ui.activity.SwitchDataActivity` | `true` | — |
| `com.miui.securityspace.SwitchDataActivity` | `true` | — |
| `com.miui.securityspace.ui.activity.SwitchUserActivity` | `true` | — |
| `com.miui.securityspace.SwitchUserActivity` | `true` | — |
| `com.miui.xspace.ui.activity.XSpaceSettingActivity` | `true` | `miui.intent.action.XSPACE_SETTING`, `android.intent.category.DEFAULT` |
| `com.miui.xspace.ui.activity.XSpaceAccountActivity` | `false` | — |
| `com.miui.xspace.ui.activity.XSpaceUninstallActivity` | `false` | — |
| `com.miui.xspace.ui.activity.XSpaceResolveActivity` | `true` | `miui.intent.action.ACTION_XSPACE_RESOLVER_ACTIVITY_FROM_CORE`, `android.intent.category.DEFAULT`, `android.intent.category.VOICE` |
| `com.miui.xspace.ui.activity.XSpaceDualActivity` | `true` | `miui.intent.action.XSPACE_DUAL` |
| `com.miui.xspace.ui.activity.XSpaceDefaultAppActivity` | `false` | — |
| `com.miui.securityspace.ui.activity.SwitchAppsActivity` | `false` | — |
| `com.miui.securityspace.ui.activity.PasswordSettingGuideActivity` | `false` | — |
| `com.miui.securityspace.ui.activity.DataTransferActivity` | `false` | — |
| `com.miui.securityspace.ui.activity.SwitchUserConfirmActivity` | `false` | — |
| `com.miui.securityspace.ui.activity.PrivacyContactSettingActivity` | `false` | — |
| `com.miui.securityspace.ui.activity.GuideStartActivity` | `false` | — |
| `com.miui.securityspace.ui.activity.SwitchModeActivity` | `false` | — |
| `com.miui.securityspace.ui.activity.GuidePwdActivity` | `false` | — |
| `com.miui.securityspace.ui.activity.GuideOtherActivity` | `false` | — |
| `com.miui.securityspace.ui.activity.GuideSuccessActivity` | `false` | `android.intent.action.VIEW`, `android.intent.category.BROWSABLE`, `android.intent.category.DEFAULT` |
| `com.miui.securityspace.ui.activity.SetFingerPrintActivity` | `false` | — |
| `com.miui.securityspace.ui.activity.RemoveUserActivity` | `true` | `miui.intent.action.PRIVATE_SPACE_REMOVE`, `android.intent.category.DEFAULT` |
| `com.miui.tof.TofTutorialActivity` | `true` | `miui.intent.action.TofTutorialActivity`, `android.intent.category.DEFAULT` |
| `com.miui.aon.ContactlessGestureTutorialActivity` | `true` | `miui.intent.action.TofTutorialActivity`, `android.intent.category.DEFAULT` |
| `com.miui.securityspace.ui.activity.GreenGuardActivity` | `true` | `miui.intent.action.green_guard_activity`, `android.intent.category.DEFAULT`, `miui.intent.action.green_guard_activity_new` |
| `com.miui.securityspace.ui.activity.SecondSpaceDesktopDialogActivity` | `false` | — |
| `com.miui.miinput.gesture.GestureShortcutActivity` | `true` | `com.miui.miinput.action.GESTURE_SHORTCUT`, `android.intent.category.DEFAULT` |
| `com.miui.miinput.gesture.GestureShortcutSettingsSelectActivity` | `true` | `com.miui.miinput.action.GESTURE_SHORTCUT_SETTINGS_SELECT`, `android.intent.category.DEFAULT` |
| `com.miui.miinput.gesture.knock.KnockGestureVSelectActivity` | `true` | `com.miui.miinput.action.KNOCK_GESTURE_V_SELECT`, `android.intent.category.DEFAULT` |
| `com.miui.miinput.gesture.backtap.BackTapSettingsActivity` | `true` | `com.miui.miinput.action.BACK_TAP_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.miui.miinput.edge.EdgeSuppressionActivity` | `true` | `com.miui.miinput.action.EDGE_SUPPRESSION`, `android.intent.category.DEFAULT` |
| `com.miui.miinput.keyshortcut.KeyShortcutActivity` | `true` | `com.miui.miinput.action.KEY_SHORTCUT`, `android.intent.category.DEFAULT` |
| `com.miui.miinput.stylus.KeyBoardAndStylusSettingsActivity` | `true` | `com.miui.miinput.action.KEYBOARD_AND_STYLUS_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.miui.miinput.keyboard.keyboardbluetooth.BluetoothEnablePairingConnectedActivity` | `true` | — |
| `com.miui.miinput.keyboard.MiuiKeyboardShortcutActivity` | `true` | `com.miui.miinput.action.MIUI_KEYBOARD_SHORTCUT`, `android.intent.category.DEFAULT` |
| `com.miui.miinput.stylus.StylusOtaActivity` | `true` | `com.miui.miinput.action.STYLUS_OTA`, `android.intent.category.DEFAULT` |
| `com.miui.miinput.stylus.MiuiHandWritingGuideActivity` | `true` | — |
| `com.miui.miinput.stylus.MiuiHandwritingSettingsActivity` | `true` | `com.miui.miinput.action.MIUI_HANDWRITING_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.miui.miinput.stylus.VirtualLaserGuideActivity` | `true` | — |
| `com.miui.miinput.disablebutton.AutoDisableScreenButtonsAppListSettingsActivity` | `true` | `com.miui.miinput.action.AUTO_DISABLE_SCREEN_BUTTONS`, `android.intent.category.DEFAULT` |
| `com.miui.miinput.keyboard.KeyboardShortcutAppListActivity` | `true` | `com.miui.miinput.action.KEYBOARD_SHORTCUT_APP_LIST`, `android.intent.category.DEFAULT` |
| `com.miui.miinput.gesture.GlobalPowerGuideActivity` | `true` | `com.miui.miinput.action.GLOBAL_POWER_GUIDE`, `android.intent.category.DEFAULT` |
| `com.miui.miinput.gesture.RotationFollowsSensorGlobalPowerGuideActivity` | `true` | `com.miui.miinput.action.ROTATION_FOLLOWS_SENSOR_GLOBAL_POWER_GUIDE`, `android.intent.category.DEFAULT` |

*...and 22 additional activities omitted for brevity.*

### Services (`26`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.tof.service.TofService` | `true` | `miui.intent.action.TOF_SERVICE` |
| `com.miui.aon.service.ContactlessGestureService` | `true` | `miui.intent.action.GESTURE_SERVICE` |
| `com.miui.android.settings.services.AutoDisableScreenButtonsCloudConfigService` | `implicit` | — |
| `com.miui.miinput.service.MiuiInputSettingsService` | `true` | — |
| `com.miui.xspace.service.XSpaceService` | `true` | — |
| `com.miui.xspace.service.XSpaceUninstallService` | `false` | — |
| `com.miui.securityspace.service.SecondSpaceService` | `false` | — |
| `com.miui.securityspace.service.KidModeSpaceService` | `true` | `com.miui.securityspace.action.KID_MODE_SERVICE` |
| `com.miui.kidspace.service.KidSpaceInitService` | `false` | — |
| `com.miui.securityspace.service.SwitchUserService` | `true` | — |
| `com.miui.securityspace.service.SecondSpaceFingerService` | `false` | — |
| `com.miui.securityspace.service.RecoveryService` | `true` | — |
| `com.miui.securityspace.service.AccountChangeService` | `false` | — |
| `com.miui.securityspace.service.UserManagerJobService` | `false` | — |
| `com.miui.securityspace.service.notificaiton.SecondSpaceNotificationService` | `false` | — |
| `com.miui.securityspace.service.SwitchDataService` | `false` | — |
| `com.miui.enterprise.service.AppDataBackupService` | `false` | — |
| `com.miui.enterprise.service.EntInstallService` | `false` | — |
| `com.miui.xspace.service.XSpaceDualService` | `true` | `miui.intent.action.XSPACE_DUAL_Service` |
| `com.miui.maintenancemode.service.MmService` | `false` | — |
| `com.miui.maintenancemode.notification.MmNotificationService` | `false` | — |
| `com.miui.aiautobrt.service.IndividualModelService` | `true` | `android.intent.category.DEFAULT` |
| `com.miui.aiautobrt.service.TrainJobService` | `implicit` | — |
| `com.miui.freeform.tips.MiuiFreeFormGuideTipService` | `true` | — |
| `com.miui.freeform.tips.MiuiFreeFormGuideTipController` | `true` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |

### Broadcast Receivers (`11`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.miinput.stylus.MiuiStylusReceiver` | `true` | — |
| `com.miui.miinput.keyboardlayout.InputDeviceReceiver` | `true` | `android.hardware.input.action.QUERY_KEYBOARD_LAYOUTS` |
| `com.miui.miinput.keyboard.keyboardbluetooth.MiuiBluetoothDeviceReceiver` | `true` | `com.xiaomi.bluetooth.action.keyboard.USER_CONFIRMATION_REQUEST`, `com.xiaomi.bluetooth.action.keyboard.CONNECTION_STATE_CHANGED`, `com.xiaomi.input.action.keyboard.KEYBOARD_STATUS_CHANGED` |
| `com.miui.xspace.receiver.MediaScannerReceiver` | `true` | `android.intent.action.MEDIA_SCANNER_SCAN_FILE`, `miui.intent.action.MEDIA_SCANNER_SCAN_FOLDER` |
| `com.miui.xspace.receiver.ResolveActivitySelectedReceiver` | `true` | `miui.intent.action.SELECTED_PACKAGE` |
| `com.miui.xspace.receiver.InstallShortcutReceiver` | `true` | `com.android.launcher.action.INSTALL_SHORTCUT` |
| `com.miui.common.analytics.AnalyticsReceiver` | `true` | `com.miui.securitycenter.action.TRACK_EVERY_WEEK` |
| `com.miui.securityspace.receiver.AccountChangeReceiver` | `true` | — |
| `com.miui.enterprise.receiver.EntActivationReceiver` | `true` | — |
| `com.miui.maintenancemode.receiver.MmBootReceiver` | `true` | `android.intent.action.LOCKED_BOOT_COMPLETED` |
| `com.miui.miinput.receiver.MiShowResetDataReceiver` | `true` | — |

### Content Providers (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.securityspace.provider.search.SecSettingsSearchProvider` | `true` | `miui.intent.action.SETTINGS_SEARCH_PROVIDER` |
| `com.miui.maintenancemode.model.MaintenanceModeProvider` | `true` | — |
| `com.miui.bugreport.logprovider.DumpLogProvider` | `true` | `com.miui.bugreport.intent.ACTION_DUMP_CACHED_LOG` |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.miui.maintenancemode.model.MaintenanceModeProvider.read`
- `com.miui.maintenancemode.model.MaintenanceModeProvider.write`
- `com.miui.securitycore.permission.DELETE_SECONDSPACE`
- `com.miui.securitycore.permission.KID_SPACE`
- `com.miui.securitycore.permission.SET_SSPACE_RECOVERY`
- `com.miui.securitycore.permission.TOF_SERVICE`
- `com.miui.securitycore.permission.XSPACE_DUAL`
- `com.miui.xspace.ui.activity.XSpaceResolveActivity.permission`
- `miui.permission.MIUI_FREEFORM_WINDOW`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`
- `animation`
- `com.miui.system`
- `core`
- `flexible`
- `graphics`
- `haptic`
- `spring`
- `viewpager`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `debug.miui.display.dbg`
- `persist.sys.aries.power_profile`
- `persist.sys.background_blur_supported`
- `persist.sys.ent_activated`
- `persist.sys.ent_privacy`
- `persist.sys.handswap`
- `persist.sys.handwriting.enable.default`
- `persist.sys.mi_shadow_supported`
- `persist.sys.miui_default_resolution`
- `persist.sys.miui_optimization`
- `persist.sys.miui_resolution`
- `persist.sys.muiltdisplay_type`
- `persist.sys.multi_display_type`
- `persist.sys.partial.screenshot.support`
- `persist.sys.quick.note.enable.default`
- `persist.sys.sc_allow_conn`
- `persist.sys.support_view_smoothcorner`
- `persist.vendor.camera.IsVariableApertureSupported`
- `ro.miui.build.region`
- `ro.miui.cts`
- `ro.miui.cust_variant`
- `ro.miui.customized.region`
- `ro.miui.density.primaryppi`
- `ro.miui.density.primaryscale`
- `ro.miui.density.secondaryppi`
- `ro.miui.density.secondaryscale`
- `ro.miui.google.csp`
- `ro.miui.product.home`
- `ro.miui.region`
- `ro.miui.ui.font.animation`
- `ro.miui.ui.version.code`
- `ro.miui.ui.version.name`
- `ro.product.device`
- `ro.product.locale.region`
- `ro.product.marketname`
- `ro.product.mod_device`
- `ro.vendor.display.dynamic_refresh_rate`
- `ro.vendor.touchfeature.type`
- `sys.miui.user_authenticated_sec`

### ContentProvider URIs

- `content://cn.nubia.identity/identity`
- `content://com.android.contacts/`
- `content://com.meizu.flyme.openidsdk/`
- `content://com.milink.service.circulate`
- `content://com.miui.analytics.OneTrackProvider/insId`
- `content://com.miui.gallery.cloud.provider`
- `content://com.miui.maintenancemode.model.MaintenanceModeProvider`
- `content://com.miui.maintenancemode.model.MaintenanceModeProvider/camera`
- `content://com.miui.securitycenter.remoteprovider`
- `content://com.vivo.vms.IdProvider/IdentifierId/OAID`

### Framework / Broadcast Actions

- `android.intent.action.CLOSE_SYSTEM_DIALOGS`
- `android.intent.action.CONFIGURATION_CHANGED`
- `android.intent.action.DOWNLOAD_COMPLETE`
- `android.intent.action.FACTORY_RESET`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.MAIN`
- `android.intent.action.MANAGED_PROFILE_ADDED`
- `android.intent.action.MASTER_CLEAR`
- `android.intent.action.MEDIA_SCANNER_SCAN_FILE`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_FULLY_REMOVED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PACKAGE_REPLACED`
- `android.intent.action.PHONE_STATE`
- `android.intent.action.PICK`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.REBOOT`
- `android.intent.action.RINGTONE_PICKER`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.SEARCH`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_BACKGROUND`
- `android.intent.action.USER_PRESENT`
- `android.intent.action.USER_REMOVED`
- `android.intent.action.USER_SWITCHED`
- `android.intent.action.USER_UNLOCKED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`2`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libtensorflowlite_flex_jni.so` | `10.11 MB` |
| `lib/arm64-v8a/libtensorflowlite_jni.so` | `1.57 MB` |

### Bundled Assets (`3` total, top 40 shown)

- `assets/aiautobrt.tflite` (`193.2 KB`)
- `assets/dexopt/baseline.prof` (`0.9 KB`)
- `assets/dexopt/baseline.profm` (`0.2 KB`)

