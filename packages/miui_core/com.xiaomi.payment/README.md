> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`8,438` classes, `60,970` methods, `3` native libs)

# `com.xiaomi.payment`

> **Category**: `miui_core` | **Partition**: `product` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Payment functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.xiaomi.payment`
- **Application UID / AppID**: `10214`
- **Installation Path**: `/product/app/PaymentService_Global/PaymentService_Global.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `1.13.0-global` (`1048047`)
- **SDK Compatibility**: Min SDK `24` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_UNRESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE HAS_DOMAIN_URLS PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`
- **Declared Queries (Android 11+ Package Visibility)**: `de.robv.android.xposed.installer, com.saurik.substrate, com.xiaomi.account, com.xiaomi.controlscreen.account, com.tencent.mm, com.tencent.mobileqq, com.facebook.katana, com.sina.weibo...`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `4` | `Exported/Internal UI` |
| **Services** | `3` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `0` | `None` |
| **Content Providers** | `2` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .CommonEntryActivity
- .MiliCenterEntryActivity
- .QrEntryActivity
- com.xiaomi.passport.ui.internal.ConfirmCredentialActivity
```

### Background & IPC Services
```
- .PaymentService
- com.xiaomi.account.service.AppAccountExchangeService
- com.xiaomi.passport.accountmanager.OwnAppXiaomiAccountAuthenticatorService
```

### Content Providers
```
- .provider.AppEnableSettingProvider
- com.xiaomi.passport.ui.settings.provider.PassportFileProvider
```

## 4. Permissions Architecture

### Granted Runtime Permissions
```
- android.permission.CAMERA: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.miui.core`, `com.miui.system`, `org.apache.http.legacy`
- **Library File Dependencies**: `/system_ext/app/miuisystem/miuisystem.apk`, `/system/framework/org.apache.http.legacy.jar`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.xiaomi.payment
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.xiaomi.payment
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/app/PaymentService_Global/PaymentService_Global.apk .` and decompile using `jadx -d out com.xiaomi.payment.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.xiaomi.payment` or shared UID `10214`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s payment:V`
