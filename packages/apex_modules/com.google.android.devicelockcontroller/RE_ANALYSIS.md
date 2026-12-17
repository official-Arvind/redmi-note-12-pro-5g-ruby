# Deep Reverse Engineering Analysis: `com.google.android.devicelockcontroller`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `apex_modules` | **Partition**: `apex`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.devicelockcontroller` |
| **Label** | `DeviceLockController` |
| **APK Path** | `/apex/com.android.devicelock/priv-app/DeviceLockControllerGoogle@343201000/DeviceLockControllerGoogle.apk` |
| **APK Size** | `7.20 MB` (`7,547,214` bytes) |
| **SHA-256** | `2619ebd79d8404bd243d32022a06b8c3d9c7b549495a786d2a2a810df59c72b0` |
| **Version** | `16` (code `35`) |
| **SDK** | min `N/A` / target `35` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `6,662` | **Methods**: `43,278` | **Fields**: `18,345` | **Strings**: `40,927`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.gms` | `1419` |
| `com.google.android.material` | `397` |
| `io.grpc.internal` | `376` |
| `androidx.appcompat.widget` | `167` |
| `io.grpc` | `152` |
| `com.android.devicelockcontroller.policy` | `141` |
| `androidx.recyclerview.widget` | `132` |
| `androidx.fragment.app` | `130` |
| `com.google.protobuf` | `128` |
| `kotlinx.coroutines` | `127` |
| `androidx.room` | `123` |
| `androidx.core.view` | `114` |
| `com.android.devicelockcontroller.proto` | `105` |
| `com.google.common.util` | `102` |
| `com.google.android.datatransport` | `99` |
| `androidx.work` | `92` |
| `androidx.work.impl` | `85` |
| `androidx.preference` | `81` |
| `androidx.lifecycle` | `78` |
| `com.android.devicelockcontroller` | `76` |
| `com.android.devicelockcontroller.activities` | `72` |
| `androidx.transition` | `71` |
| `com.google.firebase.messaging` | `71` |
| `androidx.appcompat.app` | `64` |
| `androidx.work.impl.model` | `64` |
| `com.android.devicelockcontroller.provision` | `58` |
| `androidx.activity` | `54` |
| `androidx.core.app` | `52` |
| `androidx.work.impl.constraints` | `51` |
| `androidx.work.impl.utils` | `51` |
| `io.grpc.okhttp.internal` | `49` |
| `kotlin.collections` | `48` |
| `kotlinx.coroutines.internal` | `48` |
| `kotlinx.coroutines.flow` | `47` |
| `io.grpc.okhttp` | `47` |

### AIDL / Binder IPC Stubs

- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub`
- `androidx.room.IMultiInstanceInvalidationCallback$Stub$Proxy`
- `androidx.room.IMultiInstanceInvalidationService$Stub`
- `androidx.room.IMultiInstanceInvalidationService$Stub$Proxy`
- `com.android.devicelockcontroller.IDeviceLockControllerService$Stub`
- `com.android.devicelockcontroller.storage.IGlobalParametersService$Stub`
- `com.android.devicelockcontroller.storage.IGlobalParametersService$Stub$Proxy`
- `com.android.devicelockcontroller.storage.ISetupParametersService$Stub`
- `com.android.devicelockcontroller.storage.ISetupParametersService$Stub$Proxy`
- `com.google.android.finsky.installapi.IPlayInstallService$Stub`
- `com.google.android.finsky.installapi.IPlayInstallService$Stub$Proxy`
- `io.grpc.stub.AbstractStub$StubFactory`
- `io.grpc.stub.ClientCalls$StubType`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `10` | **Services**: `16` | **Receivers**: `22` | **Providers**: `1`
- **Uses Permissions**: `27` | **Custom Permissions**: `5` | **Shared Libraries**: `4`

### Activities (`10`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.devicelockcontroller.activities.HelpActivity` | `false` | — |
| `com.android.devicelockcontroller.activities.LandingActivity` | `false` | `com.android.devicelockcontroller.action.START_DEVICE_FINANCING_PROVISIONING`, `android.intent.category.DEFAULT` |
| `com.android.devicelockcontroller.activities.DeviceSubsidyDeferredProvisioningLandingActivity` | `false` | `com.android.devicelockcontroller.action.START_DEVICE_SUBSIDY_DEFERRED_PROVISIONING`, `android.intent.category.DEFAULT` |
| `com.android.devicelockcontroller.activities.DeviceSubsidyProvisioningLandingActivity` | `false` | `com.android.devicelockcontroller.action.START_DEVICE_SUBSIDY_PROVISIONING`, `android.intent.category.DEFAULT` |
| `com.android.devicelockcontroller.activities.DeviceFinancingDeferredProvisioningLandingActivity` | `false` | `com.android.devicelockcontroller.action.START_DEVICE_FINANCING_DEFERRED_PROVISIONING`, `android.intent.category.DEFAULT` |
| `com.android.devicelockcontroller.activities.DeviceFinancingSecondaryUserLandingActivity` | `false` | `com.android.devicelockcontroller.action.START_DEVICE_FINANCING_SECONDARY_USER_PROVISIONING`, `android.intent.category.DEFAULT` |
| `com.android.devicelockcontroller.activities.LockedHomeActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.HOME`, `android.intent.category.DEFAULT` |
| `com.android.devicelockcontroller.activities.ProvisioningActivity` | `false` | — |
| `com.android.devicelockcontroller.activities.DeviceLockSettingsActivity` | `true` | `com.android.devicelockcontroller.action.DEVICE_INFO_SETTINGS`, `android.intent.category.DEFAULT` |
| `com.google.android.gms.common.api.GoogleApiActivity` | `false` | — |

### Services (`16`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.devicelockcontroller.services.DeviceLockFirebaseMessagingService` | `false` | — |
| `com.google.firebase.components.ComponentDiscoveryService` | `false` | — |
| `com.android.devicelockcontroller.DeviceLockControllerService` | `false` | `android.app.action.DEVICE_LOCK_CONTROLLER_SERVICE` |
| `com.android.devicelockcontroller.storage.SetupParametersService` | `false` | — |
| `com.android.devicelockcontroller.storage.GlobalParametersService` | `false` | — |
| `com.android.devicelockcontroller.services.DeviceLockKeepAliveService` | `false` | `com.android.devicelock.action.KEEPALIVE` |
| `com.android.devicelockcontroller.services.SetupWizardCompletionTimeoutJobService` | `implicit` | — |
| `androidx.work.impl.background.systemalarm.SystemAlarmService` | `false` | — |
| `androidx.work.impl.background.systemjob.SystemJobService` | `true` | — |
| `androidx.work.impl.foreground.SystemForegroundService` | `false` | — |
| `androidx.room.MultiInstanceInvalidationService` | `false` | — |
| `com.google.firebase.messaging.FirebaseMessagingService` | `false` | — |
| `com.google.android.datatransport.runtime.backends.TransportBackendDiscovery` | `false` | — |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementService` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementJobService` | `false` | — |

### Broadcast Receivers (`22`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.devicelockcontroller.receivers.FirebaseInstanceIdReceiver` | `true` | `com.google.android.c2dm.intent.RECEIVE` |
| `com.android.devicelockcontroller.receivers.CheckInBootCompletedReceiver` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `com.android.devicelockcontroller.receivers.FinalizationBootCompletedReceiver` | `false` | `android.intent.action.BOOT_COMPLETED` |
| `com.android.devicelockcontroller.receivers.LockedBootCompletedReceiver` | `false` | `android.intent.action.LOCKED_BOOT_COMPLETED` |
| `com.android.devicelockcontroller.receivers.RecordBootTimestampReceiver` | `false` | `android.intent.action.LOCKED_BOOT_COMPLETED` |
| `com.android.devicelockcontroller.receivers.TimeChangedBroadcastReceiver` | `false` | `android.intent.action.TIME_SET` |
| `com.android.devicelockcontroller.receivers.ProvisionReadyReceiver` | `false` | — |
| `com.android.devicelockcontroller.receivers.ResumeProvisionReceiver` | `false` | — |
| `com.android.devicelockcontroller.receivers.NextProvisionFailedStepReceiver` | `false` | — |
| `com.android.devicelockcontroller.receivers.ResetDeviceReceiver` | `false` | — |
| `com.android.devicelockcontroller.WorkManagerExceptionHandler$WorkFailureAlarmReceiver` | `false` | — |
| `androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver` | `false` | — |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy` | `false` | `android.intent.action.ACTION_POWER_CONNECTED`, `android.intent.action.ACTION_POWER_DISCONNECTED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy` | `false` | `android.intent.action.BATTERY_OKAY`, `android.intent.action.BATTERY_LOW` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy` | `false` | `android.intent.action.DEVICE_STORAGE_LOW`, `android.intent.action.DEVICE_STORAGE_OK` |
| `androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy` | `false` | — |
| `androidx.work.impl.background.systemalarm.RescheduleReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.TIME_SET`, `android.intent.action.TIMEZONE_CHANGED` |
| `androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver` | `false` | — |
| `androidx.work.impl.diagnostics.DiagnosticsReceiver` | `true` | — |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |
| `com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver` | `false` | — |
| `com.google.android.gms.measurement.AppMeasurementReceiver` | `false` | — |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.google.firebase.provider.FirebaseInitProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.devicelock.permission.RECEIVE_CLEAR_BROADCAST`
- `com.android.devicelock.permission.START_KIOSK_SETUP_ACTIVITY`
- `com.android.devicelockcontroller.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.android.devicelockcontroller.permission.MANAGE_DEVICE_LOCK_SERVICE_FROM_CONTROLLER`
- `com.google.android.devicelockcontroller.permission.C2D_MESSAGE`

### Shared & Native Library Dependencies

- `android.content.pm.LOGGING_PARENT`
- `androidx.window.extensions`
- `androidx.window.sidecar`
- `org.apache.http.legacy`

## 4. System Integration & Hook Surface (Extracted from DEX)

### ContentProvider URIs

- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`

### Framework / Broadcast Actions

- `android.intent.action.ACTION_POWER_CONNECTED`
- `android.intent.action.ACTION_POWER_DISCONNECTED`
- `android.intent.action.BATTERY_CHANGED`
- `android.intent.action.BATTERY_LOW`
- `android.intent.action.BATTERY_OKAY`
- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.DEVICE_STORAGE_LOW`
- `android.intent.action.DEVICE_STORAGE_OK`
- `android.intent.action.DIAL`
- `android.intent.action.LOCKED_BOOT_COMPLETED`
- `android.intent.action.MAIN`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_UNLOCKED`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`2` total, top 40 shown)

- `assets/NOTICE.html.gz` (`79.1 KB`)
- `assets/_kotlin` (`0.0 KB`)

### `res/xml/` Configuration Files (`4`)

- `res/xml/device_info_settings.xml` (`3404` B)
- `res/xml/m3_button_group_child_size_change.xml` (`572` B)
- `res/xml/m3_split_button_inner_corner_size_state_list.xml` (`740` B)
- `res/xml/m3expressive_button_shape_state_list.xml` (`700` B)

