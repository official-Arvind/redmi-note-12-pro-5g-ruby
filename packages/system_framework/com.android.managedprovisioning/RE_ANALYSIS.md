# Deep Reverse Engineering Analysis: `com.android.managedprovisioning`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.managedprovisioning` |
| **Label** | `Work Setup` |
| **APK Path** | `/system/priv-app/ManagedProvisioning/ManagedProvisioning.apk` |
| **APK Size** | `5.27 MB` (`5,528,976` bytes) |
| **SHA-256** | `b5737a989d1e6b0f1641b3b8eee6551cdea3f4e3dfa9239206013dc3fcdfa0bf` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `3,117` | **Methods**: `25,247` | **Fields**: `12,426` | **Strings**: `27,756`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.material` | `396` |
| `androidx.appcompat.widget` | `169` |
| `com.google.protobuf` | `157` |
| `androidx.fragment.app` | `119` |
| `com.android.managedprovisioning.common` | `114` |
| `androidx.recyclerview.widget` | `110` |
| `com.google.android.setupdesign` | `101` |
| `androidx.core.view` | `89` |
| `com.android.managedprovisioning.provisioning` | `89` |
| `com.google.android.setupcompat` | `81` |
| `androidx.transition` | `75` |
| `androidx.lifecycle` | `70` |
| `androidx.appcompat.app` | `67` |
| `com.airbnb.lottie.model` | `66` |
| `com.android.managedprovisioning.preprovisioning` | `63` |
| `com.airbnb.lottie` | `60` |
| `com.airbnb.lottie.animation` | `51` |
| `com.airbnb.lottie.parser` | `49` |
| `android.support.v4.media` | `47` |
| `androidx.appcompat.view.menu` | `44` |
| `androidx.window.embedding` | `44` |
| `kotlin.collections` | `43` |
| `androidx.constraintlayout.core.widgets` | `41` |
| `com.android.managedprovisioning.task` | `38` |
| `androidx.activity` | `35` |
| `org.chromium.support_lib_boundary` | `34` |
| `androidx.core.widget` | `32` |
| `androidx.constraintlayout.widget` | `28` |
| `androidx.core.view.accessibility` | `28` |
| `com.android.managedprovisioning.model` | `26` |
| `androidx.webkit.internal` | `25` |
| `okio` | `25` |
| `androidx.core.provider` | `23` |
| `androidx.profileinstaller` | `23` |
| `kotlin.jvm.functions` | `23` |

### AIDL / Binder IPC Stubs

- `android.support.v4.media.session.IMediaControllerCallback$Stub`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `com.google.android.setupcompat.ISetupCompatService$Stub`
- `com.google.android.setupcompat.ISetupCompatService$Stub$Proxy`
- `com.google.android.setupwizard.util.INetworkInterceptService$Stub`
- `com.google.android.setupwizard.util.INetworkInterceptService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `20` | **Services**: `5` | **Receivers**: `6` | **Providers**: `0`
- **Uses Permissions**: `46` | **Custom Permissions**: `2` | **Shared Libraries**: `2`

### Activities (`20`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.managedprovisioning.provisioning.ProvisioningActivity` | `implicit` | — |
| `com.android.managedprovisioning.provisioning.AdminIntegratedFlowPrepareActivity` | `implicit` | — |
| `com.android.managedprovisioning.preprovisioning.PreProvisioningActivity` | `true` | `android.app.action.PROVISION_MANAGED_PROFILE`, `android.app.action.PROVISION_MANAGED_DEVICE`, `android.intent.category.DEFAULT` |
| `com.android.managedprovisioning.PreProvisioningActivityAfterEncryption` | `false` | `com.android.managedprovisioning.action.RESUME_PROVISIONING`, `android.intent.category.DEFAULT` |
| `com.android.managedprovisioning.PreProvisioningActivityViaTrustedApp` | `true` | `android.app.action.PROVISION_MANAGED_DEVICE_FROM_TRUSTED_SOURCE`, `android.app.action.PROVISION_FINANCED_DEVICE`, `android.intent.category.DEFAULT` |
| `com.android.managedprovisioning.provisioning.ResetAndReturnDeviceActivity` | `implicit` | — |
| `com.android.managedprovisioning.provisioning.ResetDeviceActivity` | `implicit` | — |
| `com.android.managedprovisioning.preprovisioning.PreProvisioningActivityViaNfc` | `true` | `android.nfc.action.NDEF_DISCOVERED`, `android.intent.category.DEFAULT` |
| `com.android.managedprovisioning.preprovisioning.terms.TermsActivity` | `implicit` | — |
| `com.android.managedprovisioning.preprovisioning.EncryptDeviceActivity` | `implicit` | — |
| `com.android.managedprovisioning.preprovisioning.WebActivity` | `implicit` | — |
| `com.android.managedprovisioning.TrampolineActivity` | `implicit` | — |
| `com.android.managedprovisioning.preprovisioning.PostEncryptionActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.HOME`, `android.intent.category.DEFAULT` |
| `com.android.managedprovisioning.finalization.FinalizationForwarderActivity` | `true` | `android.app.action.PROVISION_FINALIZATION_INSIDE_SUW`, `android.app.action.PROVISION_FINALIZATION`, `android.intent.category.DEFAULT` |
| `com.android.managedprovisioning.finalization.FinalizationInsideSuwActivity` | `implicit` | — |
| `com.android.managedprovisioning.provisioning.LandingActivity` | `implicit` | — |
| `com.android.managedprovisioning.provisioning.FinancedDeviceLandingActivity` | `implicit` | — |
| `com.android.managedprovisioning.preprovisioning.DownloadRoleHolderActivity` | `implicit` | — |
| `com.android.managedprovisioning.common.RetryLaunchActivity` | `implicit` | — |
| `com.android.managedprovisioning.networkconnection.EstablishNetworkConnectionActivity` | `true` | `android.app.action.ESTABLISH_NETWORK_CONNECTION`, `android.intent.category.DEFAULT` |

### Services (`5`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.managedprovisioning.provisioning.SilentDeviceOwnerProvisioningService` | `implicit` | — |
| `com.android.managedprovisioning.provisioning.ProvisioningService` | `implicit` | — |
| `com.android.managedprovisioning.finalization.SendDpcBroadcastService` | `implicit` | — |
| `com.android.managedprovisioning.ota.OtaService` | `implicit` | — |
| `com.android.managedprovisioning.analytics.ProcessMetricsJobService` | `implicit` | — |

### Broadcast Receivers (`6`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.managedprovisioning.provisioning.SilentDeviceOwnerProvisioningReceiver` | `true` | `android.app.action.PROVISION_MANAGED_DEVICE_SILENTLY` |
| `com.android.managedprovisioning.BootReminder` | `true` | `android.intent.action.BOOT_COMPLETED` |
| `com.android.managedprovisioning.ota.PreBootListener` | `true` | `android.intent.action.PRE_BOOT_COMPLETED` |
| `com.android.managedprovisioning.provisioninglisteners.ProvisioningCompletedListener` | `true` | `android.app.action.PROVISIONING_COMPLETED` |
| `com.android.managedprovisioning.provisioninglisteners.ManagedUserRemovalListener` | `true` | `android.intent.action.USER_REMOVED` |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Custom Permissions Declared

- `android.permission.PROVISION_MANAGED_DEVICE_SILENTLY`
- `com.android.managedprovisioning.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.no_req_encrypt`

### Framework / Broadcast Actions

- `android.intent.action.DOWNLOAD_COMPLETE`
- `android.intent.action.MAIN`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PRE_BOOT_COMPLETED`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.USER_REMOVED`
- `android.intent.action.USER_UNLOCKED`

