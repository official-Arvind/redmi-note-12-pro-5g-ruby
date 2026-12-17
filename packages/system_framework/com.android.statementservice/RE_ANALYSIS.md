# Deep Reverse Engineering Analysis: `com.android.statementservice`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.statementservice` |
| **Label** | `Intent Filter Verification Service` |
| **APK Path** | `/system/priv-app/StatementService/StatementService.apk` |
| **APK Size** | `1.80 MB` (`1,889,415` bytes) |
| **SHA-256** | `4c41cbb36257280739b42ff22701ea1e50bd1e82af55e997bff1066a04ac8b3a` |
| **Version** | `1.0` (code `1`) |
| **SDK** | min `N/A` / target `29` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `1,497` | **Methods**: `10,043` | **Fields**: `3,449` | **Strings**: `11,616`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `androidx.appcompat.widget` | `126` |
| `kotlinx.coroutines` | `112` |
| `androidx.room` | `66` |
| `androidx.work` | `66` |
| `androidx.work.impl.model` | `58` |
| `androidx.emoji2.text` | `56` |
| `androidx.work.impl` | `56` |
| `androidx.core.view` | `55` |
| `androidx.lifecycle` | `50` |
| `androidx.work.impl.utils` | `49` |
| `com.android.statementservice.domain` | `43` |
| `androidx.appcompat.view.menu` | `41` |
| `kotlinx.coroutines.internal` | `39` |
| `androidx.work.impl.constraints` | `33` |
| `kotlin.collections` | `33` |
| `androidx.profileinstaller` | `30` |
| `androidx.work.impl.background` | `30` |
| `kotlin.jvm.internal` | `24` |
| `androidx.core.provider` | `23` |
| `androidx.core.widget` | `23` |
| `kotlin.jvm.functions` | `23` |
| `kotlin` | `21` |
| `kotlin.text` | `21` |
| `androidx.core.content.res` | `19` |
| `kotlin.coroutines` | `19` |
| `androidx.sqlite.db` | `18` |
| `androidx.sqlite.db.framework` | `18` |
| `kotlinx.coroutines.scheduling` | `18` |
| `androidx.emoji2.viewsintegration` | `17` |
| `androidx.core.view.accessibility` | `16` |
| `com.android.statementservice.network` | `13` |
| `com.android.statementservice.retriever` | `13` |
| `kotlinx.atomicfu` | `13` |
| `androidx.concurrent.futures` | `12` |
| `kotlin.coroutines.jvm.internal` | `12` |

### AIDL / Binder IPC Stubs

- `androidx.room.IMultiInstanceInvalidationCallback$Stub`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationService$Stub`
- `androidx.room.IMultiInstanceInvalidationService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `4` | **Receivers**: `12` | **Providers**: `1`
- **Uses Permissions**: `12` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Services (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.work.impl.background.systemalarm.SystemAlarmService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |

### Broadcast Receivers (`12`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.statementservice.domain.BootCompletedReceiver` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `com.android.statementservice.domain.DomainVerificationReceiverV1` | `true` | `android.intent.action.INTENT_FILTER_NEEDS_VERIFICATION` |
| `com.android.statementservice.domain.DomainVerificationReceiverV2` | `true` | `android.intent.action.DOMAINS_NEED_VERIFICATION` |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` | `false` | `android.intent.action.ACTION_POWER_CONNECTED`, `android.intent.action.ACTION_POWER_DISCONNECTED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` | `false` | `android.intent.action.BATTERY_OKAY`, `android.intent.action.BATTERY_LOW` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` | `false` | `android.intent.action.DEVICE_STORAGE_LOW`, `android.intent.action.DEVICE_STORAGE_OK` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` | `false` | — |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.statementservice.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DOMAINS_NEED_VERIFICATION`
- `android.intent.action.INTENT_FILTER_NEEDS_VERIFICATION`
- `android.intent.action.PROCESS_TEXT`

