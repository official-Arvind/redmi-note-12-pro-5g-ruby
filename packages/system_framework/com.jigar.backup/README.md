# `com.jigar.backup`

> **Category**: `system_framework` | **Partition**: `system` | **Target SDK**: `N/A` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

Android 14 / HyperOS core framework package providing Backup support services.

- **Package Identifier**: `com.jigar.backup`
- **Application UID / AppID**: `10416`
- **Installation Path**: `null`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `N/A` (`3501000`)
- **SDK Compatibility**: Min SDK `N/A` / Target SDK `N/A` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ]
PrivateFlags: [ PRIVILEGED ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `0` | `None` |
| **Content Providers** | `0` | `None` |

## 4. Permissions Architecture

### Granted Runtime Permissions
```
- android.permission.READ_SMS: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT]
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.READ_CALL_LOG: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT]
- android.permission.WRITE_CONTACTS: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- android.permission.WRITE_CALL_LOG: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED|RESTRICTION_INSTALLER_EXEMPT]
- android.permission.READ_CONTACTS: granted=true, flags=[ USER_SET|USER_SENSITIVE_WHEN_GRANTED|USER_SENSITIVE_WHEN_DENIED]
- disabledComponents:
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- enabledComponents:
- androidx.work.impl.background.systemjob.SystemJobService
```

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.jigar.backup
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.jigar.backup
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull null .` and decompile using `jadx -d out com.jigar.backup.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.jigar.backup` or shared UID `10416`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s backup:V`
