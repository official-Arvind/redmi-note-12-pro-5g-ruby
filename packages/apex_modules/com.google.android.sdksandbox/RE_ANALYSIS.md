# Deep Reverse Engineering Analysis: `com.google.android.sdksandbox`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `apex_modules` | **Partition**: `apex`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.sdksandbox` |
| **APK Path** | `/apex/com.android.adservices/app/SdkSandboxGoogle@351524100/SdkSandboxGoogle.apk` |
| **APK Size** | `92.6 KB` (`94,835` bytes) |
| **SHA-256** | `42d593f85024c5d881db3ea67a9d985a16a6dea6ce11c9b77269fe15cd800af2` |
| **Version** | `T-initial` (code `1`) |
| **SDK** | min `N/A` / target `35` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `33` | **Methods**: `260` | **Fields**: `51` | **Strings**: `423`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.sdksandbox` | `32` |
| `com.android.modules.utils` | `1` |

### AIDL / Binder IPC Stubs

- `com.android.sdksandbox.IComputeSdkStorageCallback$Stub`
- `com.android.sdksandbox.IComputeSdkStorageCallback$Stub$Proxy`
- `com.android.sdksandbox.ILoadSdkInSandboxCallback$Stub`
- `com.android.sdksandbox.ILoadSdkInSandboxCallback$Stub$Proxy`
- `com.android.sdksandbox.IRequestSurfacePackageFromSdkCallback$Stub`
- `com.android.sdksandbox.IRequestSurfacePackageFromSdkCallback$Stub$Proxy`
- `com.android.sdksandbox.ISdkSandboxManagerToSdkSandboxCallback$Stub`
- `com.android.sdksandbox.ISdkSandboxService$Stub`
- `com.android.sdksandbox.ISdkToServiceCallback$Stub`
- `com.android.sdksandbox.ISdkToServiceCallback$Stub$Proxy`
- `com.android.sdksandbox.IUnloadSdkInSandboxCallback$Stub`
- `com.android.sdksandbox.IUnloadSdkInSandboxCallback$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `1` | **Services**: `1` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `7` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Activities (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.sdksandbox.SandboxedActivity` | `true` | `android.app.sdksandbox.action.START_SANDBOXED_ACTIVITY`, `android.intent.category.DEFAULT` |

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.sdksandbox.SdkSandboxServiceImpl` | `true` | — |

### Custom Permissions Declared

- `com.android.app.sdksandbox.permission.STOP_SDK_SANDBOX`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`1` total, top 40 shown)

- `assets/NOTICE.html.gz` (`61.3 KB`)

### `res/xml/` Configuration Files (`1`)

- `res/xml/network_security_config.xml` (`652` B)

