# Deep Reverse Engineering Analysis: `com.xiaomi.trustservice`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.xiaomi.trustservice` |
| **Label** | `MiTrustService` |
| **APK Path** | `/product/app/MiTrustService/MiTrustService.apk` |
| **APK Size** | `10.74 MB` (`11,259,941` bytes) |
| **SHA-256** | `57151b36d874aeacda5cd989591e96fb0f95953ed35b0641476ce63f6e80d98f` |
| **Version** | `1.2.241203` (code `12241203`) |
| **SDK** | min `N/A` / target `34` |
| **Native ABIs** | `arm64-v8a` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `6,761` | **Methods**: `61,215` | **Fields**: `33,114` | **Strings**: `60,039`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.material` | `1019` |
| `kotlinx.coroutines.flow` | `290` |
| `com.xiaomi.continuity.netbus` | `262` |
| `androidx.appcompat.widget` | `246` |
| `androidx.core.view` | `197` |
| `kotlinx.coroutines` | `179` |
| `androidx.recyclerview.widget` | `175` |
| `androidx.core.app` | `150` |
| `androidx.transition` | `145` |
| `androidx.fragment.app` | `142` |
| `kotlinx.coroutines.channels` | `136` |
| `kotlin.collections` | `134` |
| `kotlin` | `113` |
| `androidx.appcompat.app` | `106` |
| `androidx.lifecycle` | `96` |
| `androidx.constraintlayout.motion.widget` | `95` |
| `kotlin.jvm.internal` | `91` |
| `kotlin.sequences` | `84` |
| `kotlinx.coroutines.internal` | `79` |
| `androidx.core.content` | `74` |
| `androidx.annotation` | `69` |
| `kotlin.text` | `69` |
| `com.xiaomi.trustservice.lockscreenui` | `65` |
| `androidx.core.widget` | `62` |
| `kotlinx.coroutines.flow.internal` | `62` |
| `androidx.emoji2.text` | `60` |
| `androidx.core.graphics` | `58` |
| `androidx.core.os` | `55` |
| `androidx.core.util` | `55` |
| `androidx.core.location` | `52` |
| `com.xiaomi.continuity.networking` | `52` |
| `kotlin.reflect` | `51` |
| `androidx.emoji2.text.flatbuffer` | `50` |
| `com.xiaomi.trustservice` | `50` |
| `com.xiaomi.continuity.channel` | `49` |

### AIDL / Binder IPC Stubs

- `android.hidl.base.V1_0.IBase$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback$Stub$Proxy`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub`
- `androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService$Stub$Proxy`
- `com.android.keyguard.crossendsunlock.ISystemUIRemoteAuth$Stub`
- `com.android.keyguard.crossendsunlock.ISystemUIRemoteAuth$Stub$Proxy`
- `com.android.keyguard.crossendsunlock.ISystemUIRemoteAuthCheckCallback$Stub`
- `com.android.keyguard.crossendsunlock.ISystemUIRemoteAuthCheckCallback$Stub$Proxy`
- `com.ifaa.seccam.IFAASecCamCallback$Stub`
- `com.ifaa.seccam.IFAASecCamCallback$Stub$Proxy`
- `com.ifaa.seccam.IFAASecCamInterface$Stub`
- `com.ifaa.seccam.IFAASecCamInterface$Stub$Proxy`
- `com.xiaomi.continuity.IContinuityConnectionManager$Stub`
- `com.xiaomi.continuity.IContinuityConnectionManager$Stub$Proxy`
- `com.xiaomi.continuity.IContinuityServiceManager$Stub`
- `com.xiaomi.continuity.IContinuityServiceManager$Stub$Proxy`
- `com.xiaomi.continuity.IStaticConfigService$Stub`
- `com.xiaomi.continuity.IStaticConfigService$Stub$Proxy`
- `com.xiaomi.continuity.IUniversalFeatureManager$Stub`
- `com.xiaomi.continuity.IUniversalFeatureManager$Stub$Proxy`
- `com.xiaomi.continuity.channel.IChannelInnerListener$Stub`
- `com.xiaomi.continuity.channel.IChannelInnerListener$Stub$Proxy`
- `com.xiaomi.continuity.channel.ISendResultCallback$Stub`
- `com.xiaomi.continuity.channel.ISendResultCallback$Stub$Proxy`
- `com.xiaomi.continuity.messagecenter.IMessageCenter$Stub`
- `com.xiaomi.continuity.messagecenter.IMessageCenter$Stub$Proxy`
- `com.xiaomi.continuity.messagecenter.ISubscriberListener$Stub`
- `com.xiaomi.continuity.messagecenter.ISubscriberListener$Stub$Proxy`
- `com.xiaomi.continuity.messagecenter.PublishResult$Stub`
- `com.xiaomi.continuity.messagecenter.PublishResult$Stub$Proxy`
- `com.xiaomi.continuity.netbus.IClientConnectionListener$Stub`
- `com.xiaomi.continuity.netbus.IClientConnectionListener$Stub$Proxy`
- `com.xiaomi.continuity.netbus.ICommandService$Stub`
- `com.xiaomi.continuity.netbus.ICommandService$Stub$Proxy`
- `com.xiaomi.continuity.netbus.IDeviceService$Stub`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `2` | **Services**: `8` | **Receivers**: `1` | **Providers**: `2`
- **Uses Permissions**: `14` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Activities (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.trustservice.remoteservice.locksettings.LockScreenUIActivity` | `false` | — |
| `com.xiaomi.xms.base.TemporaryInvisibleActivity` | `false` | — |

### Services (`8`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.trustservice.MiTrustService` | `true` | — |
| `com.xiaomi.trustservice.remoteservice.remoteService` | `true` | — |
| `com.xiaomi.trustservice.common.CommService` | `false` | — |
| `com.xiaomi.trustservice.common.ContinuityService` | `true` | `com.xiaomi.continuity.action.STATIC_CONFIG_ACTION` |
| `com.xiaomi.trustservice.rootpub.PubCertRevise` | `true` | — |
| `com.xiaomi.trustservice.ota.SocidProvision` | `true` | — |
| `com.ifaa.seccam.IFAASecCamService` | `true` | — |
| `com.xiaomi.trustservice.secmedia.MiSecCamService` | `true` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.trustservice.common.CommSwitch` | `true` | `android.provision.action.PROVISION_COMPLETE` |

### Content Providers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.continuity.InitializationProvider` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.xiaomi.trustservice.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.AUTO_REVOKE_PERMISSIONS`
- `android.intent.action.CREATE_DOCUMENT`
- `android.intent.action.CREATE_REMINDER`
- `android.intent.action.GET_CONTENT`
- `android.intent.action.MAIN`
- `android.intent.action.OPEN_DOCUMENT`
- `android.intent.action.OPEN_DOCUMENT_TREE`
- `android.intent.action.PICK`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SEARCH`
- `android.intent.action.SEND`
- `android.intent.action.SEND_MULTIPLE`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`
- `android.intent.action.VIEW`
- `com.xiaomi.continuity.action.DEVICE_CHANGED`
- `com.xiaomi.continuity.action.REQUEST_CONNECTION`
- `com.xiaomi.continuity.action.SERVICE_CHANGED`
- `com.xiaomi.continuity.action.SERVICE_OFFLINE`
- `com.xiaomi.continuity.action.SERVICE_ONLINE`
- `com.xiaomi.continuity.action.STATIC_CONFIG_ACTION`
- `com.xiaomi.continuity.action.TOPIC_ONSUBSCRIBE`
- `miui.intent.action.CROSS_ENDS_UNLOCK`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`2`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libmicontinuity_sdk.so` | `1.04 MB` |
| `lib/arm64-v8a/libmievent.so` | `4.3 KB` |

### Bundled Assets (`2` total, top 40 shown)

- `assets/dexopt/baseline.prof` (`1.7 KB`)
- `assets/dexopt/baseline.profm` (`0.2 KB`)

