> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`5,555` classes, `45,476` methods, `8` native libs)

# `com.xiaomi.mircs`

> **Category**: `miui_core` | **Partition**: `product` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Mircs functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.xiaomi.mircs`
- **Application UID / AppID**: `10160`
- **Installation Path**: `/product/priv-app/MIUIMiRcsGlobal/MIUIMiRcsGlobal.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `15.0.0.2` (`15000002`)
- **SDK Compatibility**: Min SDK `29` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE PERSISTENT ALLOW_CLEAR_USER_DATA ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `9` | `Exported/Internal UI` |
| **Services** | `5` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `0` | `None` |
| **Content Providers** | `3` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- com.xiaomi.rcs.contacts.prof.RcsQRCodeCardEditorActivity
- com.xiaomi.rcs.group.ui.RcsGroupChatListActivity
- com.xiaomi.rcs.ui.RcsCreateGroupActivity
- com.xiaomi.rcs.ui.RcsGroupDetailsActivity
- com.xiaomi.rcs.ui.RcsGroupNotificationListActivity
- com.xiaomi.rcs.ui.RcsMessageReportActivity
- com.xiaomi.rcs.ui.RcsMultiPersonPickerActivity
- com.xiaomi.rcs.ui.RcsViewAttachmentActivity
- com.xiaomi.rcs.ui.RmsDeliveryStatusActivity
```

### Background & IPC Services
```
- com.cmcc.sso.service.SsoService
- com.juphoon.service.cap.RcsCapService
- com.juphoon.service.cprof.RcsCprofService
- com.juphoon.service.im.RcsImService
- com.juphoon.service.rcs.RcsService
```

### Content Providers
```
- com.xiaomi.rcs.provider.ChatbotProvider
- com.xiaomi.rcs.provider.NumbersProvider
- com.xiaomi.rcs.provider.RcsGroupProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `org.gsma.joyn.READ_RCS_STATE` | `normal` |
| `com.xiaomi.rcs.permission.SERVICE` | `signature|privileged` |
| `com.cmcc.ccs.READ_PROFILE` | `normal` |
| `com.cmcc.ccs.WRITE_PROFILE` | `normal` |
| `com.cmcc.ccs.READ_CCS_MESSAGE` | `normal` |
| `com.cmcc.ccs.WRITE_CCS_MESSAGE` | `normal` |
| `com.cmcc.ccs.READ_GROUP_CHAT` | `normal` |
| `com.cmcc.ccs.WRITE_GROUP_CHAT` | `normal` |

### Granted Runtime Permissions
```
- android.permission.READ_SMS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.POST_NOTIFICATIONS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_CALL_LOG: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_MEDIA_VISUAL_USER_SELECTED: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.RECEIVE_MMS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.RECEIVE_SMS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ REVOKE_WHEN_REQUESTED|USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_PHONE_STATE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.SEND_SMS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.CALL_PHONE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_MEDIA_IMAGES: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.WRITE_CONTACTS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.CAMERA: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_MEDIA_AUDIO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_MEDIA_VIDEO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
... and 5 more runtime permissions.
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `com.miui.system`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk`, `/system_ext/app/miuisystem/miuisystem.apk`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.xiaomi.mircs
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.xiaomi.mircs
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/priv-app/MIUIMiRcsGlobal/MIUIMiRcsGlobal.apk .` and decompile using `jadx -d out com.xiaomi.mircs.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.xiaomi.mircs` or shared UID `10160`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s mircs:V`
