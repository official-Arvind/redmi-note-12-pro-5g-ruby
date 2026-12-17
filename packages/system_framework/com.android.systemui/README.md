> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`20,686` classes, `123,121` methods, `2` native libs)

# `com.android.systemui`

> **Category**: `system_framework` | **Partition**: `system_ext` | **Target SDK**: `34` | **Debloat Rating**: `CRITICAL_DO_NOT_REMOVE`

## 1. Overview

Android system user interface: notification shade, status bar icons, lock screen, navigation bar, and HyperOS control center.

- **Package Identifier**: `com.android.systemui`
- **Application UID / AppID**: `1000`
- **Shared User Setting**: `SharedUserSetting{983d5fb android.uid.system/1000}`
- **Installation Path**: `/system_ext/priv-app/MiuiSystemUI/MiuiSystemUI.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `20230316.0` (`202303160`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE PERSISTENT ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE DEFAULT_TO_DEVICE_PROTECTED_STORAGE DIRECT_BOOT_AWARE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED SYSTEM_EXT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `androidx.test.orchestrator, androidx.test.services, com.google.android.apps.common.testing.services`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `19` | `Exported/Internal UI` |
| **Services** | `2` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `11` | `System Event Listeners` |
| **Content Providers** | `11` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .DemoMode
- .DessertCase
- .ForegroundServicesDialog
- .Somnambulator
- .contrast.ContrastDialogActivity
- .fsgesture.AppQuickSwitchActivity
- .fsgesture.DemoIntroduceAct
- .fsgesture.DrawerDemoAct
- .fsgesture.FsGestureBackDemoActivity
- .fsgesture.HomeDemoAct
- .keyguard.WorkLockActivity
- .notetask.LaunchNotesRoleSettingsTrampolineActivity
- .notetask.shortcut.CreateNoteTaskShortcutActivity
- .notetask.shortcut.LaunchNoteTaskActivity
- .people.PeopleSpaceActivity
... and 4 more activities.
```

### Background & IPC Services
```
- .DessertCaseDream
- com.android.keyguard.crossendsunlock.SystemUIRemoteAuthService
```

### Broadcast Receivers
```
- .SecretCodeBroadcastReceiver
- .SysuiRestartReceiver
- .controls.management.ControlsRequestReceiver
- .media.dialog.MediaOutputDialogReceiver
- .people.widget.PeopleSpaceWidgetProvider
- .screenshot.ScreenshotServiceErrorReceiver
- .statusbar.KeyboardShortcutsReceiver
- .tuner.TunerService$ClearReceiver
- .volume.VolumePanelDialogReceiver
- androidx.profileinstaller.ProfileInstallReceiver
- com.miui.systemui.MiuiKeyboardShortcutsReceiver
```

### Content Providers
```
- .aiaction.AiActionsProvider
- .keyguard.CustomizationProvider
- .keyguard.KeyguardSliceProvider
- .people.PeopleProvider
- .statusbar.notification.NotificationProvider
- .statusbar.notification.NotificationProviderPublic
- androidx.core.content.FileProvider
- androidx.startup.InitializationProvider
- com.android.keyguard.NotificationProvider
- com.android.keyguard.WallpaperProvider
- com.android.keyguard.clock.ClockOptionsProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.android.systemui.permission.SELF` | `signature` |
| `com.android.systemui.permission.PLUGIN` | `signature` |
| `com.android.systemui.permission.FLAGS` | `signature` |
| `android.permission.CUSTOMIZE_SYSTEM_UI` | `signature|privileged` |
| `miui.permission.CROSS_ENDS_UNLOCK` | `signature|privileged` |
| `com.android.systemui.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `androidx.window.extensions`, `androidx.window.sidecar`, `com.miui.system`
- **Library File Dependencies**: `/system_ext/app/miuisystem/miuisystem.apk`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `CRITICAL_DO_NOT_REMOVE`
- **Impact Assessment**: Core Android OS component. Device will fail to boot or SystemUI will continually crash.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.android.systemui
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.android.systemui
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system_ext/priv-app/MiuiSystemUI/MiuiSystemUI.apk .` and decompile using `jadx -d out com.android.systemui.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.systemui` or shared UID `1000`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s systemui:V`
