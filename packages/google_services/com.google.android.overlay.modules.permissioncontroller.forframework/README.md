> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`0` classes, `0` methods, `0` native libs)

# `com.google.android.overlay.modules.permissioncontroller.forframework`

> **Category**: `google_services` | **Partition**: `product` | **Target SDK**: `34` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Forframework integration on Android 14.

- **Package Identifier**: `com.google.android.overlay.modules.permissioncontroller.forframework`
- **Application UID / AppID**: `10027`
- **Installation Path**: `/product/overlay/GooglePermissionControllerFrameworkOverlay.apk`
- **Primary CPU Architecture**: `null`
- **Version String**: `1.0` (`1`)
- **SDK Compatibility**: Min SDK `34` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM ALLOW_CLEAR_USER_DATA ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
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

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.google.android.overlay.modules.permissioncontroller.forframework
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.google.android.overlay.modules.permissioncontroller.forframework
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/overlay/GooglePermissionControllerFrameworkOverlay.apk .` and decompile using `jadx -d out com.google.android.overlay.modules.permissioncontroller.forframework.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.android.overlay.modules.permissioncontroller.forframework` or shared UID `10027`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s forframework:V`
