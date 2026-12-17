# Deep Reverse Engineering Analysis: `com.wdstechnology.android.kryten`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.wdstechnology.android.kryten` |
| **Label** | `OTA access point configuration` |
| **APK Path** | `/system_ext/priv-app/ConfigurationClient/ConfigurationClient.apk` |
| **APK Size** | `499.3 KB` (`511,297` bytes) |
| **SHA-256** | `84db0c2645686e82060b13250cd9ba5a5bc0493b9452a9c22339478e4c9fc436` |
| **Version** | `1.0.0` (code `1`) |
| **SDK** | min `N/A` / target `33` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `145` | **Methods**: `1,145` | **Fields**: `292` | **Strings**: `1,928`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `android.support.v4.media` | `64` |
| `com.wdstechnology.android.kryten` | `43` |
| `android.arch.lifecycle` | `11` |
| `android.support.v4.util` | `11` |
| `android.support.v4.app` | `7` |
| `android.support.v4.os` | `7` |
| `android.support.annotation` | `1` |
| `android.support.v4.content` | `1` |

### AIDL / Binder IPC Stubs

- `android.support.v4.media.IMediaSession2$Stub`
- `android.support.v4.media.IMediaSession2$Stub$Proxy`
- `android.support.v4.media.session.IMediaControllerCallback$Stub`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubApi21`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `5` | **Services**: `1` | **Receivers**: `1` | **Providers**: `1`
- **Uses Permissions**: `10` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Activities (`5`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.wdstechnology.android.kryten.StoreProvisioning` | `true` | — |
| `com.wdstechnology.android.kryten.ProvisioningValidation` | `true` | — |
| `com.wdstechnology.android.kryten.DisplayActivity` | `true` | — |
| `com.wdstechnology.android.kryten.ProvisioningFailed` | `true` | — |
| `com.wdstechnology.android.kryten.ConfigurationMessageActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT` |

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.wdstechnology.android.kryten.ClientProvisioningService` | `true` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.wdstechnology.android.kryten.ProvisioningPushReceiver` | `true` | — |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.wdstechnology.android.kryten.ConfigurationDatabaseProvider` | `true` | — |

### Custom Permissions Declared

- `org.codeaurora.omacp.permission.SHOW_CONFIGURATION_MESSAGE`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `ro.miui.customized.region`

### ContentProvider URIs

- `content://com.wdstechnology.android.kryten.CPDatabaseProvider/CP`
- `content://telephony/carriers`
- `content://telephony/carriers/preferapn`
- `content://telephony/carriers/preferapn/subId/`

### Framework / Broadcast Actions

- `miui.intent.action.OMACP_VOWIFI_ENABLED`

