# Deep Reverse Engineering Analysis: `com.google.android.networkstack`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.networkstack` |
| **Label** | `Network manager` |
| **APK Path** | `/system/priv-app/NetworkStackGoogle/NetworkStackGoogle.apk` |
| **APK Size** | `1.12 MB` (`1,169,838` bytes) |
| **SHA-256** | `4388bc11dabb2559584b7b62b9d3ac55819577135e01fe6352596f84ab6b6364` |
| **Version** | `15` (code `351510020`) |
| **SDK** | min `N/A` / target `35` |
| **Shared User ID** | `android.uid.networkstack` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `880` | **Methods**: `6,900` | **Fields**: `3,008` | **Strings**: `9,186`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.networkstack.android` | `408` |
| `com.android.networkstack.com` | `321` |
| `com.android.networkstack.metrics` | `61` |
| `com.android.networkstack.ipmemorystore` | `22` |
| `com.android.networkstack.apishim` | `20` |
| `com.android.networkstack` | `17` |
| `com.android.server` | `14` |
| `com.android.networkstack.netlink` | `9` |
| `com.android.networkstack.util` | `5` |
| `com.android.networkstack.packets` | `2` |
| `com.android.networkstack.androidx` | `1` |

### AIDL / Binder IPC Stubs

- `com.android.networkstack.android.net.IIpMemoryStore$Stub`
- `com.android.networkstack.android.net.IIpMemoryStoreCallbacks$Stub`
- `com.android.networkstack.android.net.IIpMemoryStoreCallbacks$Stub$Proxy`
- `com.android.networkstack.android.net.INetd$Stub`
- `com.android.networkstack.android.net.INetd$Stub$Proxy`
- `com.android.networkstack.android.net.INetworkMonitor$Stub`
- `com.android.networkstack.android.net.INetworkMonitorCallbacks$Stub`
- `com.android.networkstack.android.net.INetworkMonitorCallbacks$Stub$Proxy`
- `com.android.networkstack.android.net.INetworkStackConnector$Stub`
- `com.android.networkstack.android.net.INetworkStackStatusCallback$Stub`
- `com.android.networkstack.android.net.INetworkStackStatusCallback$Stub$Proxy`
- `com.android.networkstack.android.net.dhcp.IDhcpEventCallbacks$Stub`
- `com.android.networkstack.android.net.dhcp.IDhcpEventCallbacks$Stub$Proxy`
- `com.android.networkstack.android.net.dhcp.IDhcpServer$Stub`
- `com.android.networkstack.android.net.dhcp.IDhcpServerCallbacks$Stub`
- `com.android.networkstack.android.net.dhcp.IDhcpServerCallbacks$Stub$Proxy`
- `com.android.networkstack.android.net.ip.IIpClient$Stub`
- `com.android.networkstack.android.net.ip.IIpClientCallbacks$Stub`
- `com.android.networkstack.android.net.ip.IIpClientCallbacks$Stub$Proxy`
- `com.android.networkstack.android.net.ipmemorystore.IOnBlobRetrievedListener$Stub`
- `com.android.networkstack.android.net.ipmemorystore.IOnBlobRetrievedListener$Stub$Proxy`
- `com.android.networkstack.android.net.ipmemorystore.IOnL2KeyResponseListener$Stub`
- `com.android.networkstack.android.net.ipmemorystore.IOnL2KeyResponseListener$Stub$Proxy`
- `com.android.networkstack.android.net.ipmemorystore.IOnNetworkAttributesRetrievedListener$Stub`
- `com.android.networkstack.android.net.ipmemorystore.IOnNetworkAttributesRetrievedListener$Stub$Proxy`
- `com.android.networkstack.android.net.ipmemorystore.IOnNetworkEventCountRetrievedListener$Stub`
- `com.android.networkstack.android.net.ipmemorystore.IOnNetworkEventCountRetrievedListener$Stub$Proxy`
- `com.android.networkstack.android.net.ipmemorystore.IOnSameL3NetworkResponseListener$Stub`
- `com.android.networkstack.android.net.ipmemorystore.IOnSameL3NetworkResponseListener$Stub$Proxy`
- `com.android.networkstack.android.net.ipmemorystore.IOnStatusAndCountListener$Stub`
- `com.android.networkstack.android.net.ipmemorystore.IOnStatusAndCountListener$Stub$Proxy`
- `com.android.networkstack.android.net.ipmemorystore.IOnStatusListener$Stub`
- `com.android.networkstack.android.net.ipmemorystore.IOnStatusListener$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `3` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `12` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Services (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.server.NetworkStackService` | `true` | — |
| `com.android.networkstack.TestNetworkStackService` | `true` | — |
| `com.android.networkstack.ipmemorystore.RegularMaintenanceJobService` | `implicit` | — |

### Custom Permissions Declared

- `android.permission.MAINLINE_NETWORK_STACK`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `ro.product.model`
- `ro.product.name`
- `ro.vendor.`

### Framework / Broadcast Actions

- `android.intent.action.CONFIGURATION_CHANGED`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`1` total, top 40 shown)

- `assets/NOTICE.html.gz` (`82.7 KB`)

### `res/xml/` Configuration Files (`1`)

- `res/xml/splits0.xml` (`8404` B)

