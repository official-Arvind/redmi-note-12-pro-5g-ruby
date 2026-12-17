# Deep Reverse Engineering Analysis: `com.google.android.networkstack.tethering`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `apex_modules` | **Partition**: `apex`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.networkstack.tethering` |
| **Label** | `Tethering` |
| **APK Path** | `/apex/com.android.tethering/priv-app/TetheringGoogle@351510080/TetheringGoogle.apk` |
| **APK Size** | `1.17 MB` (`1,228,677` bytes) |
| **SHA-256** | `f34da4e3fb8420e5922369e3ade83e7967bf4f9e5f412072a68f21b5a0c4fcf4` |
| **Version** | `15` (code `35`) |
| **SDK** | min `N/A` / target `35` |
| **Native ABIs** | `arm64-v8a` |
| **Shared User ID** | `android.uid.networkstack` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `599` | **Methods**: `4,807` | **Fields**: `1,794` | **Strings**: `6,121`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.networkstack.tethering` | `472` |
| `android.net.ip` | `29` |
| `android.net` | `20` |
| `android.hardware.tetheroffload.control` | `19` |
| `com.android.networkstack.apishim` | `16` |
| `android.net.dhcp` | `13` |
| `android.stats.connectivity` | `12` |
| `android.hardware.tetheroffload` | `11` |
| `android.hardware.tetheroffload.config` | `3` |
| `android.net.util` | `1` |
| `androidx.annotation` | `1` |
| `com.android.modules.utils` | `1` |
| `com.android.server` | `1` |

### AIDL / Binder IPC Stubs

- `android.hardware.tetheroffload.IOffload$Stub`
- `android.hardware.tetheroffload.IOffload$Stub$Proxy`
- `android.hardware.tetheroffload.ITetheringOffloadCallback$Stub`
- `android.hardware.tetheroffload.control.V1_1.ITetheringOffloadCallback$Stub`
- `android.net.INetd$Stub`
- `android.net.INetd$Stub$Proxy`
- `android.net.INetdUnsolicitedEventListener$Stub`
- `android.net.INetworkStackConnector$Stub`
- `android.net.INetworkStackConnector$Stub$Proxy`
- `android.net.INetworkStackStatusCallback$Stub`
- `android.net.dhcp.IDhcpEventCallbacks$Stub`
- `android.net.dhcp.IDhcpServer$Stub`
- `android.net.dhcp.IDhcpServer$Stub$Proxy`
- `android.net.dhcp.IDhcpServerCallbacks$Stub`
- `com.android.networkstack.tethering.util.IIpv4PrefixRequest$Stub`
- `com.android.networkstack.tethering.util.IIpv4PrefixRequest$Stub$Proxy`
- `com.android.networkstack.tethering.util.IRoutingCoordinator$Stub`
- `com.android.networkstack.tethering.util.IRoutingCoordinator$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `1` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `19` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.networkstack.tethering.TetheringService` | `true` | — |

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.CONFIGURATION_CHANGED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`2`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libcom_android_networkstack_tethering_util_jni.so` | `233.8 KB` |
| `lib/arm64-v8a/libnativehelper_compat_libc++.so` | `34.7 KB` |

### Bundled Assets (`1` total, top 40 shown)

- `assets/NOTICE.html.gz` (`77.7 KB`)

