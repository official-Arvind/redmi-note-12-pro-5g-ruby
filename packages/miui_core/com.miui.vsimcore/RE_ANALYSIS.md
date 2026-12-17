# Deep Reverse Engineering Analysis: `com.miui.vsimcore`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.vsimcore` |
| **Label** | `MConnService` |
| **APK Path** | `/system_ext/app/VsimCore/VsimCore.apk` |
| **APK Size** | `1.44 MB` (`1,508,810` bytes) |
| **SHA-256** | `d7e9858367a94e5b8f34eeec37667ffa003e51073507c4df107836a342e0d74e` |
| **Version** | `1.1.0` (code `110`) |
| **SDK** | min `N/A` / target `35` |
| **Shared User ID** | `android.uid.phone` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `1,321` | **Methods**: `12,593` | **Fields**: `6,704` | **Strings**: `13,693`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `android.support.v4.media` | `167` |
| `androidx.media` | `89` |
| `androidx.core.app` | `85` |
| `androidx.fragment.app` | `75` |
| `androidx.core.view` | `64` |
| `androidx.annotation` | `54` |
| `androidx.lifecycle` | `51` |
| `androidx.core.provider` | `28` |
| `com.miui.vsimcore.service` | `27` |
| `androidx.core.widget` | `26` |
| `com.qualcomm.uimremoteclient` | `25` |
| `androidx.viewpager.widget` | `24` |
| `com.miui.vsimcore.utils` | `24` |
| `androidx.core.os` | `19` |
| `androidx.core.text` | `19` |
| `androidx.core.graphics` | `18` |
| `androidx.swiperefreshlayout.widget` | `18` |
| `com.miui.vsimcore` | `18` |
| `androidx.collection` | `17` |
| `androidx.core.content.res` | `17` |
| `androidx.core.view.accessibility` | `17` |
| `com.xiaomi.security.devicecredential` | `17` |
| `androidx.loader.content` | `16` |
| `androidx.versionedparcelable` | `16` |
| `androidx.core.graphics.drawable` | `15` |
| `androidx.coordinatorlayout.widget` | `14` |
| `androidx.core.content` | `13` |
| `androidx.core.util` | `13` |
| `androidx.customview.widget` | `12` |
| `androidx.asynclayoutinflater` | `11` |
| `androidx.coordinatorlayout` | `11` |
| `androidx.core` | `11` |
| `androidx.customview` | `11` |
| `androidx.drawerlayout` | `11` |
| `androidx.drawerlayout.widget` | `11` |

### AIDL / Binder IPC Stubs

- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.media.MediaBrowserCompat$ConnectionCallback$StubApi21`
- `android.support.v4.media.MediaBrowserCompat$ItemCallback$StubApi23`
- `android.support.v4.media.MediaBrowserCompat$SubscriptionCallback$StubApi21`
- `android.support.v4.media.MediaBrowserCompat$SubscriptionCallback$StubApi26`
- `android.support.v4.media.session.IMediaControllerCallback$Stub`
- `android.support.v4.media.session.IMediaControllerCallback$Stub$Proxy`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubApi21`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat`
- `android.support.v4.media.session.MediaSessionCompat$Callback$StubApi21`
- `android.support.v4.media.session.MediaSessionCompat$Callback$StubApi23`
- `android.support.v4.media.session.MediaSessionCompat$Callback$StubApi24`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `com.miui.vsimcore.service.IVMTKService$Stub`
- `com.miui.vsimcore.service.IVMTKService$Stub$Proxy`
- `com.miui.vsimcore.service.IVMTKServiceCallback$Stub`
- `com.miui.vsimcore.service.IVMTKServiceCallback$Stub$Proxy`
- `com.miui.vsimcore.service.IVsimOnchipService$Stub`
- `com.miui.vsimcore.service.IVsimOnchipService$Stub$Proxy`
- `com.miui.vsimcore.service.IVsimOnchipServiceCallback$Stub`
- `com.miui.vsimcore.service.IVsimOnchipServiceCallback$Stub$Proxy`
- `com.qualcomm.uimremoteclient.IUimRemoteClientService$Stub`
- `com.qualcomm.uimremoteclient.IUimRemoteClientService$Stub$Proxy`
- `com.qualcomm.uimremoteclient.IUimRemoteClientServiceCallback$Stub`
- `com.qualcomm.uimremoteclient.IUimRemoteClientServiceCallback$Stub$Proxy`
- `com.xiaomi.security.devicecredential.ISecurityDeviceCredentialManager$Stub`
- `com.xiaomi.security.devicecredential.ISecurityDeviceCredentialManager$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `6` | **Receivers**: `2` | **Providers**: `4`
- **Uses Permissions**: `6` | **Custom Permissions**: `3` | **Shared Libraries**: `1`

### Services (`6`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.vsimcore.ForegroundAgentService` | `implicit` | — |
| `com.miui.vsimcore.service.VsimOnchipService` | `true` | — |
| `com.miui.vsimcore.service.VsimMTKService` | `true` | — |
| `com.miui.vsimcore.service.VsimMonitorModemService` | `false` | — |
| `com.miui.vsimcore.service.AuthQcUIMService` | `true` | — |
| `com.qualcomm.uimremoteclient.UimRemoteClientService` | `true` | — |

### Broadcast Receivers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.vsimcore.AppInstallReceiver` | `true` | `android.intent.action.PACKAGE_FULLY_REMOVED`, `android.intent.action.PACKAGE_DATA_CLEARED`, `android.intent.action.PACKAGE_CHANGED` |
| `com.miui.vsimcore.ProvisionCompleteReceiver` | `true` | `android.provision.action.PROVISION_COMPLETE` |

### Content Providers (`4`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.miui.vsimcore.provider.SettingProvider` | `true` | — |
| `com.miui.vsimcore.provider.VsimModemProvider` | `true` | — |
| `com.miui.vsimcore.provider.ApnProvider` | `true` | — |
| `androidx.core.content.FileProvider` | `false` | — |

### Custom Permissions Declared

- `com.miui.vsimcore.permission.ONCHIP_DIAG`
- `com.miui.vsimcore.permission.UIM_REMOTE_CLIENT`
- `com.miui.vsimcore.permission.VSIM_MTK_DIAG`

### Shared & Native Library Dependencies

- `com.qualcomm.qcrilhook`

## 4. System Integration & Hook Surface (Extracted from DEX)

### ContentProvider URIs

- `content://com.xiaomi.mimobile.cloudsim.provider`
- `content://vsimcore.modem`

### Framework / Broadcast Actions

- `android.intent.action.MAIN`
- `android.intent.action.MEDIA_BUTTON`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_DATA_CLEARED`
- `android.intent.action.PACKAGE_FULLY_REMOVED`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SEND`
- `android.intent.action.SEND_MULTIPLE`
- `com.miui.intent.action.MODEM_RESET`
- `com.miui.virtualsim.action.LAUNCH_RECEIVER`
- `com.xiaomi.account.action.BIND_SECURITY_DEVICE_CREDENTIAL`
- `com.xiaomi.finddevice.action.BIND_SECURITY_DEVICE_CREDENTIAL`
- `miui.intent.action.NETWORKASSISTANT_ENTRANCE`

