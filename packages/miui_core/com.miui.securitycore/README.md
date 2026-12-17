> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`4,599` classes, `29,859` methods, `2` native libs)

# `com.miui.securitycore`

> **Category**: `miui_core` | **Partition**: `product` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Securitycore functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.miui.securitycore`
- **Application UID / AppID**: `1000`
- **Shared User Setting**: `SharedUserSetting{983d5fb android.uid.system/1000}`
- **Installation Path**: `/product/app/SecurityCoreAdd/SecurityCoreAdd.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `2.2.9-2-250408` (`40000229`)
- **SDK Compatibility**: Min SDK `30` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP KILL_AFTER_RESTORE LARGE_HEAP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE PARTIALLY_DIRECT_BOOT_AWARE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `38` | `Exported/Internal UI` |
| **Services** | `8` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `11` | `System Event Listeners` |
| **Content Providers** | `4` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.miui.aon.ContactlessGestureTutorialActivity
- com.miui.enterprise.settings.AppRuuningBlockHandleActivity
- com.miui.enterprise.settings.EntActivationSettingsActivity
- com.miui.freeform.guide.MiuiDesktopModeActivity
- com.miui.freeform.settings.FreeformGuideSettingsActivity
- com.miui.freeform.settings.bubble.BubbleSettingsActivity
- com.miui.maintenancemode.ui.MaintenanceModeActivity
- com.miui.miinput.disablebutton.AutoDisableScreenButtonsAppListSettingsActivity
- com.miui.miinput.edge.EdgeSuppressionActivity
- com.miui.miinput.gesture.GestureDownloadTipDialogActivity
- com.miui.miinput.gesture.GestureShortcutActivity
- com.miui.miinput.gesture.GestureShortcutSettingsSelectActivity
- com.miui.miinput.gesture.GlobalPowerGuideActivity
- com.miui.miinput.gesture.GoogleAssistantSettingsSwitchGuideActivity
- com.miui.miinput.gesture.KDDIGlobalPowerGuideActivity
... and 23 more activities.
```

### Background & IPC Services
```
- com.miui.aiautobrt.service.IndividualModelService
- com.miui.aon.service.ContactlessGestureService
- com.miui.freeform.tips.MiuiFreeFormGuideTipController
- com.miui.freeform.tips.MiuiFreeFormGuideTipService
- com.miui.securityspace.service.KidModeSpaceService
- com.miui.securityspace.service.SwitchUserService
- com.miui.tof.service.TofService
- com.miui.xspace.service.XSpaceDualService
```

### Broadcast Receivers
```
- com.miui.common.analytics.AnalyticsReceiver
- com.miui.enterprise.receiver.EntActivationReceiver
- com.miui.maintenancemode.receiver.MmBootReceiver
- com.miui.miinput.keyboard.keyboardbluetooth.MiuiBluetoothDeviceReceiver
- com.miui.miinput.keyboardlayout.InputDeviceReceiver
- com.miui.miinput.receiver.MiShowResetDataReceiver
- com.miui.miinput.stylus.MiuiStylusReceiver
- com.miui.securityspace.receiver.AccountChangeReceiver
- com.miui.xspace.receiver.InstallShortcutReceiver
- com.miui.xspace.receiver.MediaScannerReceiver
- com.miui.xspace.receiver.ResolveActivitySelectedReceiver
```

### Content Providers
```
- androidx.startup.InitializationProvider
- com.miui.bugreport.logprovider.DumpLogProvider
- com.miui.maintenancemode.model.MaintenanceModeProvider
- com.miui.securityspace.provider.search.SecSettingsSearchProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.miui.securitycore.permission.SET_SSPACE_RECOVERY` | `signature|privileged` |
| `com.miui.securitycore.permission.DELETE_SECONDSPACE` | `signature|privileged` |
| `com.miui.securitycore.permission.XSPACE_DUAL` | `signature|privileged` |
| `com.miui.securitycore.permission.KID_SPACE` | `signature|privileged` |
| `com.miui.securitycore.permission.TOF_SERVICE` | `signature|privileged` |
| `com.miui.maintenancemode.model.MaintenanceModeProvider.write` | `signature|privileged` |
| `com.miui.maintenancemode.model.MaintenanceModeProvider.read` | `signature|privileged` |
| `com.miui.xspace.ui.activity.XSpaceResolveActivity.permission` | `signature|privileged` |
| `miui.permission.MIUI_FREEFORM_WINDOW` | `signature|privileged` |

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.miui.system`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system_ext/app/miuisystem/miuisystem.apk`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.miui.securitycore
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.miui.securitycore
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/app/SecurityCoreAdd/SecurityCoreAdd.apk .` and decompile using `jadx -d out com.miui.securitycore.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.securitycore` or shared UID `1000`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s securitycore:V`
