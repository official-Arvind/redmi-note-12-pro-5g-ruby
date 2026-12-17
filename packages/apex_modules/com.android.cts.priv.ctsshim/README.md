> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`0` classes, `0` methods, `2` native libs)

# `com.android.cts.priv.ctsshim`

> **Category**: `apex_modules` | **Partition**: `apex` | **Target SDK**: `28` | **Debloat Rating**: `CRITICAL_DO_NOT_REMOVE`

## 1. Overview

Updatable Android APEX mainline module providing modular Ctsshim runtime components.

- **Package Identifier**: `com.android.cts.priv.ctsshim`
- **Application UID / AppID**: `10248`
- **Installation Path**: `/apex/com.android.apex.cts.shim/priv-app/CtsShimPriv@MASTER/CtsShimPriv.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `14-10093150` (`34`)
- **SDK Compatibility**: Min SDK `24` / Target SDK `28` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM ALLOW_CLEAR_USER_DATA ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE PRIVILEGED PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `12` | `Exported/Internal UI` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `0` | `None` |
| **Content Providers** | `0` | `None` |

### Key Activities
```
- .InstallPriority
- .UpgradeActionSubset
- .UpgradeAuthoritySubset
- .UpgradeCategorySubset
- .UpgradeLowerPriority
- .UpgradeMatch
- .UpgradeMatchMultiple
- .UpgradeNewAction
- .UpgradeNewAuthority
- .UpgradeNewCategory
- .UpgradeNewScheme
- .UpgradeSchemeSubset
```

## 4. Permissions Architecture

### Granted Runtime Permissions
```
- android.permission.POST_NOTIFICATIONS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
```

## 5. Shared Libraries & Native Linkage

- **Library File Dependencies**: `/system/framework/android.test.base.jar`, `/system/framework/android.hidl.manager-V1.0-java.jar`, `/system/framework/android.hidl.base-V1.0-java.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `CRITICAL_DO_NOT_REMOVE`
- **Impact Assessment**: Core APEX runtime module. Removal causes immediate bootloop.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.android.cts.priv.ctsshim
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.android.cts.priv.ctsshim
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /apex/com.android.apex.cts.shim/priv-app/CtsShimPriv@MASTER/CtsShimPriv.apk .` and decompile using `jadx -d out com.android.cts.priv.ctsshim.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.android.cts.priv.ctsshim` or shared UID `10248`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s ctsshim:V`
