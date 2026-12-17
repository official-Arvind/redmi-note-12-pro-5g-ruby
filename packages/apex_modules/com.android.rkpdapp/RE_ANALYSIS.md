# Deep Reverse Engineering Analysis: `com.android.rkpdapp`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `apex_modules` | **Partition**: `apex`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.rkpdapp` |
| **Label** | `RemoteProvisioner` |
| **APK Path** | `/apex/com.android.rkpd/priv-app/rkpdapp@UP1A.231005.007/rkpdapp.apk` |
| **APK Size** | `932.3 KB` (`954,692` bytes) |
| **SHA-256** | `606d75ba9293eccc793d658695b39354bec36d9132befa60d40b39f71a624dc3` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `983` | **Methods**: `5,225` | **Fields**: `1,772` | **Strings**: `7,247`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `kotlinx.coroutines` | `82` |
| `androidx.room` | `66` |
| `androidx.work` | `63` |
| `co.nstant.in.cbor` | `59` |
| `androidx.work.impl.model` | `58` |
| `androidx.work.impl` | `56` |
| `androidx.work.impl.utils` | `48` |
| `kotlinx.coroutines.internal` | `38` |
| `androidx.work.impl.constraints` | `33` |
| `kotlin.collections` | `33` |
| `androidx.work.impl.background` | `30` |
| `androidx.lifecycle` | `26` |
| `kotlin.jvm.functions` | `23` |
| `com.android.rkpdapp` | `22` |
| `kotlin.jvm.internal` | `21` |
| `kotlin.text` | `21` |
| `kotlin` | `19` |
| `androidx.sqlite.db` | `18` |
| `androidx.sqlite.db.framework` | `18` |
| `com.android.rkpdapp.service` | `18` |
| `kotlinx.coroutines.scheduling` | `18` |
| `com.android.rkpdapp.database` | `13` |
| `kotlinx.atomicfu` | `13` |
| `android.hardware.security.keymint` | `11` |
| `kotlin.coroutines` | `11` |
| `kotlin.sequences` | `11` |
| `androidx.room.util` | `9` |
| `androidx.work.impl.foreground` | `9` |
| `kotlin.coroutines.jvm.internal` | `9` |
| `androidx.arch.core.internal` | `8` |
| `com.android.rkpdapp.interfaces` | `8` |
| `kotlin.ranges` | `8` |
| `androidx.arch.core.executor` | `7` |
| `androidx.work.impl.workers` | `7` |
| `com.android.rkpdapp.metrics` | `7` |

### AIDL / Binder IPC Stubs

- `android.hardware.security.keymint.IRemotelyProvisionedComponent$Stub`
- `android.hardware.security.keymint.IRemotelyProvisionedComponent$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationService$Stub`
- `androidx.room.IMultiInstanceInvalidationService$Stub$Proxy`
- `com.android.rkpdapp.IGetKeyCallback$Stub`
- `com.android.rkpdapp.IGetKeyCallback$Stub$Proxy`
- `com.android.rkpdapp.IGetRegistrationCallback$Stub`
- `com.android.rkpdapp.IGetRegistrationCallback$Stub$Proxy`
- `com.android.rkpdapp.IRegistration$Stub`
- `com.android.rkpdapp.IRegistration$Stub$Proxy`
- `com.android.rkpdapp.IRemoteProvisioning$Stub`
- `com.android.rkpdapp.IRemoteProvisioning$Stub$Proxy`
- `com.android.rkpdapp.IStoreUpgradedKeyCallback$Stub`
- `com.android.rkpdapp.IStoreUpgradedKeyCallback$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `6` | **Receivers**: `9` | **Providers**: `1`
- **Uses Permissions**: `7` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Services (`6`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.rkpdapp.provisioner.PeriodicProvisioner` | `false` | — |
| `com.android.rkpdapp.service.RemoteProvisioningService` | `true` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `androidx.work.impl.background.systemalarm.SystemAlarmService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |

### Broadcast Receivers (`9`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.rkpdapp.BootReceiver` | `false` | `android.provision.action.PROVISION_COMPLETED` |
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

- `com.android.rkpdapp.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`

