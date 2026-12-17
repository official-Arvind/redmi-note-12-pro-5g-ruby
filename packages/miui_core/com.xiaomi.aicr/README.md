> 🔬 **Deep Binary & DEX Reverse Engineering**: [RE_ANALYSIS.md](RE_ANALYSIS.md) (`49,157` classes, `386,273` methods, `27` native libs)

# `com.xiaomi.aicr`

> **Category**: `miui_core` | **Partition**: `product` | **Target SDK**: `34` | **Debloat Rating**: `MODERATE_DEPENDENCY`

## 1. Overview

HyperOS internal subsystem component responsible for Aicr functionality and Xiaomi cloud/system integration.

- **Package Identifier**: `com.xiaomi.aicr`
- **Application UID / AppID**: `10141`
- **Installation Path**: `/product/priv-app/MIUIAICR/MIUIAICR.apk`
- **Primary CPU Architecture**: `arm64-v8a`
- **Version String**: `2.3.2-2025041415` (`2025041415`)
- **SDK Compatibility**: Min SDK `30` / Target SDK `34` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM HAS_CODE ALLOW_CLEAR_USER_DATA ALLOW_BACKUP KILL_AFTER_RESTORE LARGE_HEAP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_UNRESIZEABLE ALLOW_AUDIO_PLAYBACK_CAPTURE PRIVATE_FLAG_REQUEST_LEGACY_EXTERNAL_STORAGE PARTIALLY_DIRECT_BOOT_AWARE PRIVILEGED PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `Yes (System Priv-App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `Yes (Runs before User 0 decrypts credential-encrypted storage)`
- **Declared Queries (Android 11+ Package Visibility)**: `com.miui.player, com.miui.notes, com.miui.gallery, com.milink.service, com.miui.mediaeditor, com.android.contacts, com.android.mms, com.android.camera...`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `7` | `Exported/Internal UI` |
| **Services** | `11` | `Background AIDL/Binder Services` |
| **Broadcast Receivers** | `16` | `System Event Listeners` |
| **Content Providers** | `27` | `IPC Data/Authority Endpoints` |

### Key Activities
```
- .aisearch.AiSearchSettingActivity
- .aisearch.progress.AISearchProgressActivity
- .dist.AiDistActivity
- .dist.client.activity.DistComputeClientActivity
- .dist.server.activity.DistComputeServerActivity
- com.xiaomi.aireco.intention.access.assistant.IntentionRouterActivity
- com.xiaomi.passport.ui.internal.ConfirmCredentialActivity
```

### Background & IPC Services
```
- .access.AiCrCognitionService
- .access.AiCrCoreService
- .common.download.DownloadService
- .dist.client.DistComputeService
- .dist.server.StaticConfigService
- .llm.LLMService
- .searchpro.service.AiCrSearchDataBaseService
- .voicecontrol.service.VoiceControlAccessibilityService
- com.xiaomi.account.service.AppAccountExchangeService
- com.xiaomi.aireco.focus.notify.action.AirecoOperationService
- com.xiaomi.passport.accountmanager.OwnAppXiaomiAccountAuthenticatorService
```

### Broadcast Receivers
```
- .actionprovider.packageChangeReceiver
- .aisearch.receiver.AISearchStaticReceiver
- .cognition.MIotProject.push.PushReceiver
- .receiver.AICRReceiver
- androidx.profileinstaller.ProfileInstallReceiver
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy
- androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy
- androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver
- androidx.work.impl.background.systemalarm.RescheduleReceiver
- androidx.work.impl.diagnostics.DiagnosticsReceiver
- com.xiaomi.aireco.NotificationActionReceiver
- com.xiaomi.aireco.focus.notify.AirecoOperationActionResultReceiver
- com.xiaomi.hmind2.broadcast.AccountChangeReceiver
... and 1 more receivers.
```

### Content Providers
```
- .actionprovider.ActionFileProvider
- .actionprovider.ActionProvider
- .actionprovider.MicrosoftProvider
- .actionprovider.carActionsProvider.carActionsProvide
- .actionprovider.thirdparty.AccessibilityServiceProvider
- .actionprovider.thirdparty.ActionProvider
- .aireco.intergrator.AirecoCoreContentProvider
- .aireco.intergrator.AirecoMainContentProvider
- .aireco.intergrator.AssistantContentProvider
- .aireco.intergrator.IntentionContentProvider
- .aisearch.provider.NLSCapabilityProvider
- .aisearch.provider.SearchDataBaseProvider
- .aisearch.provider.SemanticSearchProvider
- .calendarMiner.provider.CalendarCapabilityProvider
- .common.download.ModelUpdateProvider
- .dist.provider.DistComputeProvider
- .instruction.action.provider.InstructionActionProvider
- .iotprovider.MiAiProvider
- .provider.MlKitProvider
- .provider.OpenCapabilityProvider
- .sed.provider.SedCapabilityProvider
- androidx.startup.InitializationProvider
- com.google.mlkit.common.internal.MlKitInitProvider
- com.liulishuo.okdownload.OkDownloadProvider
- com.miui.bugreport.logprovider.DumpLogProvider
- com.xiaomi.continuity.InitializationProvider
- com.xiaomi.passport.ui.settings.provider.PassportFileProvider
```

## 4. Permissions Architecture

### Declared Permissions

| Permission Identifier | Protection Level |
| :--- | :--- |
| `miui.mlkit.permission.MLKIT` | `signature|privileged` |
| `com.xiaomi.aicr.permission.OPEN_CAPABILITY_INTERFACE` | `signature|privileged` |
| `hyperos.permission.READ_AIACTION` | `signature|privileged` |
| `hyperos.permission.CALL_INSTRUCTION_ACTION` | `signature|privileged` |
| `com.microsoft.AIExtensibility.provider.MANAGE_RESOURCES` | `normal` |
| `com.xiaomi.aicr.permission.MIPUSH_RECEIVE` | `signature` |
| `com.xiaomi.aireco.permission.ACCESS_ASSIST_CONTENT_PROVIDER` | `signature|privileged` |
| `com.xiaomi.aicr.permission.aireco` | `signature|privileged` |
| `com.xiaomi.aicr.permission.NLS_CAPABILITY_PROVIDER` | `signature|privileged|preinstalled` |
| `xiaomi.permission.device.OVERLOAD_SCENE` | `signature|privileged` |
| `com.xiaomi.aicr.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION` | `signature` |

### Granted Runtime Permissions
```
- android.permission.READ_SMS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.READ_CALENDAR: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.POST_NOTIFICATIONS: granted=true, flags=[ GRANTED_BY_DEFAULT]
- android.permission.READ_CALL_LOG: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.ACCESS_FINE_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_MEDIA_VISUAL_USER_SELECTED: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.BLUETOOTH_CONNECT: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_EXTERNAL_STORAGE: granted=false, flags=[ REVOKE_WHEN_REQUESTED|USER_SENSITIVE_WHEN_GRANTED|RESTRICTION_UPGRADE_EXEMPT]
- android.permission.ACCESS_COARSE_LOCATION: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_PHONE_STATE: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_MEDIA_IMAGES: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.WRITE_CALENDAR: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_MEDIA_AUDIO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.READ_MEDIA_VIDEO: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
- android.permission.GET_ACCOUNTS: granted=false, flags=[ USER_SENSITIVE_WHEN_GRANTED]
... and 7 more runtime permissions.
```

## 5. Shared Libraries & Native Linkage

- **Optional Shared Libraries**: `libapuwareutils_v2.mtk.so`, `libneuronusdk_adapter.mtk.so`, `androidx.window.extensions`, `androidx.window.sidecar`
- **Library File Dependencies**: `/system_ext/priv-app/RtMiCloudSDK/RtMiCloudSDK.apk`, `/system/framework/org.apache.http.legacy.jar`, `libapuwareutils_v2.mtk.so`, `libneuronusdk_adapter.mtk.so`, `libOpenCL.so`, `libtflite_mtk.mtk.so`

## 6. Debloat & Modding Assessment

- **Safety Rating**: `MODERATE_DEPENDENCY`
- **Impact Assessment**: System service with potential dependencies. Test by disabling via `pm disable-user` before removal.
- **Safe Disable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm disable-user --user 0 com.xiaomi.aicr
```
- **Re-enable Command**:
```bash
adb -s <DEVICE_SERIAL> shell pm enable com.xiaomi.aicr
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s <DEVICE_SERIAL> pull /product/priv-app/MIUIAICR/MIUIAICR.apk .` and decompile using `jadx -d out com.xiaomi.aicr.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.xiaomi.aicr` or shared UID `10141`.
- **Logcat Tag Filter**: `adb -s <DEVICE_SERIAL> logcat -s aicr:V`
