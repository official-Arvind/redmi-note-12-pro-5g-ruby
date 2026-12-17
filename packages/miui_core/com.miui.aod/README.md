> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`18,611` classes, `116,227` methods, `5` native libs)

# `com.miui.aod`

> **Category**: `miui_core` | **Partition**: `product` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Aod functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.miui.aod`
- **Application UID / AppID**: `1000`
- **Shared User Setting**: `SharedUserSetting{983d5fb android.uid.system/1000}`
- **Installation Path**: `/product/priv-app/MIUIAod/MIUIAod.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `RELEASE-2232.1.0.0-04282009` (`22232100`)
- **SDK Compatibility**: Min SDK `33` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP KILL_AFTER_RESTORE ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_UNRESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE DEFAULT_TO_DEVICE_PROTECTED_STORAGE DIRECT_BOOT_AWARE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.miui.aod, com.xiaomi.aicr`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `6` | `Exported/Internal UI` |
| **Services** | `3` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `2` | `System Event Listeners` |
| **Content Providers** | `9` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .settings.AodShowModeSettingActivity
- .settings.AodStyleCategoriesActivity
- .settings.AodStyleCategoriesActivityForPad
- .settings.RouterActivity
- com.miui.keyguard.editor.EditorActivity
- com.miui.keyguard.editor.EditorActivityForSettings
```

### Background & IPC Services
```
- .doze.DozeServicePluginImpl
- com.miui.keyguard.editor.KeyguardEditorService
- com.miui.keyguard.shortcuts.ShortcutPluginImpl
```

### Broadcast Receivers
```
- .theme.ThemeReceiver
- androidx.profileinstaller.ProfileInstallReceiver
```

### Content Providers
```
- .SettingsSearchProvider
- .db.StyleDataProvider
- .part.PartProvider
- .settings.SettingsProvider
- .superwallpaper.SuperWallpaperProvider
- androidx.core.content.FileProvider
- androidx.startup.InitializationProvider
- com.miui.bugreport.logprovider.DumpLogProvider
- com.miui.keyguard.editor.data.template.TemplateFileProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.miui.aod.EDIT_AOD_SETTING` | `signature` |
| `miui.keyguard.editor.WRITE_EDITOR_FILE` | `signature` |
| `com.miui.aod.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.miui.system`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk`, `/system_ext/app/miuisystem/miuisystem.apk`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.miui.aod
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.miui.aod
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/priv-app/MIUIAod/MIUIAod.apk .` and decompile using `jadx -d out com.miui.aod.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.miui.aod` or shared UID `1000`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s aod:V`
