# `com.miui.home`

> **Category**: `miui_core` | **Partition**: `data` | **Target SDK**: `34` | **Debloat Rating**: `RISKY_ADVANCED_ONLY`

## 1. Overview

Stock HyperOS system launcher, desktop grid manager, gesture navigation controller, and recents task switch provider.

- **Package Identifier**: `com.miui.home`
- **Application UID / AppID**: `10147`
- **Installation Path**: `/data/app/~~qEq5_XQpSdwuNEC4HZPJrg==/com.miui.home-zxatsHACcscKBgwwpAt6TA==`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `RELEASE-5.39.40.11580-08071937` (`539411580`)
- **SDK Compatibility**: Min SDK `33` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP KILL_AFTER_RESTORE LARGE_HEAP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE DIRECT_BOOT_AWARE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `20` | `Exported/Internal UI` |
| **Services** | `4` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `13` | `System Event Listeners` |
| **Content Providers** | `12` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .launcher.AddItemActivity
- .launcher.Launcher
- .launcher.SecondaryDisplayLauncher
- .launcher.allapps.settings.CategorySettingActivity
- .launcher.allapps.settings.DrawerBackgroundActivity
- .recents.settings.NavigationBarTypeActivity
- .recents.settings.NavigationPositionActivity
- .recents.settings.TaskStackViewLayoutStyleActivity
- .settings.AllAppsSettingsActivity
- .settings.AllDeleteAppActivity
- .settings.AllHideAppActivity
- .settings.IconCustomizeActivity
- .settings.LauncherPersonalAssistantSettingActivity
- .settings.MiuiHomeSettingActivity
- com.android.systemui.fsgesture.AppQuickSwitchActivity
... and 5 more activities.
```

### Background & IPC Services
```
- .launcher.cloudbackup.BackupRestoreHomeService
- .launcher.snapshot.HomeSnapshotHelperService
- .recents.TouchInteractionService
- com.miui.maml.elements.MusicListenerService
```

### Broadcast Receivers
```
- .launcher.IconReorganizeMonitor
- .launcher.InstallShortcutReceiver
- .launcher.InstallWidgetReceiver
- .launcher.IronSource.IronSourcePreInstallReceiver
- .launcher.LanguageReceiver
- .launcher.PackageClearDataReceiver
- .launcher.SecretCodeBroadcastReceiver
- .launcher.UninstallShortcutReceiver
- .launcher.UninstallWidgetReceiver
- .launcher.WallpaperEffectFinishReceiver
- .launcher.offlinewidget.OfflineMamlReceiver
- .launcher.offlinewidget.OfflineWidgetReceiver
- .launcher.oldman.ElderlyManModeChangedReceiver
```

### Content Providers
```
- .launcher.AppStatusProvider
- .launcher.CategoryProvider
- .launcher.HideAppProvider
- .launcher.Launcher
- .launcher.LauncherProvider
- .launcher.SearchBarStyleDataProvider
- .launcher.bigicon.IconSizeProvider
- .settings.SettingsSearchProvider
- androidx.core.content.FileProvider
- androidx.startup.InitializationProvider
- com.miui.bugreport.logprovider.DumpLogProvider
- com.miui.maml.MamlProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.android.launcher.permission.INSTALL_SHORTCUT` | `normal` |
| `com.miui.home.launcher.permission.UNINSTALL_SHORTCUT` | `normal` |
| `com.miui.home.launcher.permission.INSTALL_WIDGET` | `normal` |
| `com.miui.home.launcher.permission.UNINSTALL_WIDGET` | `normal` |
| `com.android.launcher.permission.READ_SETTINGS` | `signature|privileged` |
| `com.android.launcher.permission.WRITE_SETTINGS` | `signature|privileged` |
| `com.miui.home.launcher.permission.LOADING_STATUS` | `normal` |
| `com.miui.home.launcher.permission.REMOVE_WIDGET` | `signature` |
| `com.miui.miwallpaper.permission.BROADCAST` | `signature` |

### Granted Runtime Permissions
```
- android.permission.READ_CALENDAR: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ USER_SET|GRANTED_BY_DEFAULT]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_PHONE_STATE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.CALL_PHONE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.CAMERA: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.WRITE_CALENDAR: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.WRITE_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_CONTACTS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.miui.system`, `com.miui.core`, `libpag.hyperos.so`, `libffavc.hyperos.so`, `pag-hyperos-release.jar`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system_ext/app/miuisystem/miuisystem.apk`, `libpag.hyperos.so`, `libffavc.hyperos.so`, `/system_ext/framework/pag-hyperos-release.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `RISKY_ADVANCED_ONLY`
- **Impact Assessment**: HyperOS core process. Disabling may cause UI freezes, performance throttling bugs, or security permission dialog failures.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.miui.home
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.miui.home
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /data/app/~~qEq5_XQpSdwuNEC4HZPJrg==/com.miui.home-zxatsHACcscKBgwwpAt6TA== .` and decompile using `jadx -d out com.miui.home.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.home` or shared UID `10147`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s home:V`
