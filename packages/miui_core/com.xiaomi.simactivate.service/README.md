> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`4,698` classes, `37,437` methods, `0` native libs)

# `com.xiaomi.simactivate.service`

> **Category**: `miui_core` | **Partition**: `data` | **Target SDK**: `36` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Xiaomi SIM activation, carrier provisioning, and cloud messaging activation service.

- **Package Identifier**: `com.xiaomi.simactivate.service`
- **Application UID / AppID**: `10195`
- **Installation Path**: `/data/app/~~jP3XTCyCcV5yEM0IKXm7Ig==/com.xiaomi.simactivate.service-wwpl9nKqA9slttnXXlQlVw==/base.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `26.08.04-R` (`1260804`)
- **SDK Compatibility**: Min SDK `24` / Target SDK `36` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE UPDATED_SYSTEM_APP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_UNRESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`
- **Declared Queries (Android 11+ Package Visibility)**: `de.robv.android.xposed.installer, com.saurik.substrate, com.xiaomi.account, com.xiaomi.controlscreen.account, com.miui.greenguard`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `2` | `Exported/Internal UI` |
| **Services** | `4` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `2` | `System Event Listeners` |
| **Content Providers** | `3` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.xiaomi.activate.ui.ActivatePopupActivity
- com.xiaomi.passport.ui.internal.ConfirmCredentialActivity
```

### Background & IPC Services
```
- com.xiaomi.account.service.AppAccountExchangeService
- com.xiaomi.activate.ActivateService
- com.xiaomi.activate.service.SimActivateService
- com.xiaomi.passport.accountmanager.OwnAppXiaomiAccountAuthenticatorService
```

### Broadcast Receivers
```
- com.xiaomi.activate.ActivationSmsReceiver
- com.xiaomi.activate.SimStateReceiver
```

### Content Providers
```
- com.miui.bugreport.logprovider.DumpLogProvider
- com.xiaomi.activate.other.sdks.DumpFileProvider
- com.xiaomi.passport.ui.settings.provider.PassportFileProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `com.xiaomi.simactivate.service.PERMISSION_PHONE` | `normal` |
| `com.xiaomi.simactivate.service.SYSTEM_PHONE_SERVICE` | `signature` |
| `com.xiaomi.simactivate.service.ACTIVATE_SIM` | `signature` |

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ GRANTED_BY_DEFAULT]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ REVOKE_WHEN_REQUESTED|USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_PHONE_STATE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.SEND_SMS: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.GET_ACCOUNTS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.WRITE_EXTERNAL_STORAGE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_INSTALLER_EXEMPT|RESTRICTION_UPGRADE_EXEMPT]
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `micloud-sdk`, `org.apache.http.legacy`
- **Library File Dependencies**: `/system_ext/framework/gson.jar`, `/system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk`, `/system/framework/org.apache.http.legacy.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.xiaomi.simactivate.service
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.xiaomi.simactivate.service
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /data/app/~~jP3XTCyCcV5yEM0IKXm7Ig==/com.xiaomi.simactivate.service-wwpl9nKqA9slttnXXlQlVw==/base.apk .` and decompile using `jadx -d out com.xiaomi.simactivate.service.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.xiaomi.simactivate.service` or shared UID `10195`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s service:V`
