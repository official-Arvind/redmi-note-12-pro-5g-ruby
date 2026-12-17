> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`510` classes, `5,092` methods, `0` native libs)

# `com.android.providers.contacts`

> **Category**: `system_framework` | **Partition**: `system` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Contacts support services.

- **Package Identifier**: `com.android.providers.contacts`
- **Application UID / AppID**: `10085`
- **Shared User Setting**: `SharedUserSetting{8c6d37b android.uid.shared/10085}`
- **Installation Path**: `/system/priv-app/ContactsProvider/ContactsProvider.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `14` (`34`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `1` | `Exported/Internal UI` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `3` | `System Event Listeners` |
| **Content Providers** | `8` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .debug.ContactsDumpActivity
```

### Broadcast Receivers
```
- .ContactsUpgradeReceiver
- .LocaleChangeReceiver
- com.miui.providers.contacts.sim.SimContactInitReceiver
```

### Content Providers
```
- .CallComposerLocationProvider
- .CallLogProvider
- .ContactsProvider2
- .ShadowCallLogProvider
- .VoicemailContentProvider
- .debug.DumpFileProvider
- com.miui.providers.contacts.T9Provider
- com.miui.providers.contacts.volte.ExtraCallsProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `android.permission.SEND_CALL_LOG_CHANGE` | `signature|privileged` |
| `android.contacts.permission.MANAGE_SIM_ACCOUNTS` | `signature` |

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.miui.system`
- **Library File Dependencies**: `/system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk`, `/system/framework/javax.obex.jar`, `/system/framework/org.apache.http.legacy.jar`, `/system_ext/app/miuisystem/miuisystem.apk`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.android.providers.contacts
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.android.providers.contacts
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /system/priv-app/ContactsProvider/ContactsProvider.apk .` and decompile using `jadx -d out com.android.providers.contacts.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.providers.contacts` or shared UID `10085`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s contacts:V`
