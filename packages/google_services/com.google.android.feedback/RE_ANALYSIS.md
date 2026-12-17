# Deep Reverse Engineering Analysis: `com.google.android.feedback`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.feedback` |
| **Label** | `Market Feedback Agent` |
| **APK Path** | `/system_ext/priv-app/GoogleFeedback/GoogleFeedback.apk` |
| **APK Size** | `411.2 KB` (`421,049` bytes) |
| **SHA-256** | `fedaeeb63df0ff0ded032c7c0be11e3ed98eda4eb7ea216cf9d834c97531857c` |
| **Version** | `14-10347885` (code `34`) |
| **SDK** | min `N/A` / target `33` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `54` | **Methods**: `743` | **Fields**: `242` | **Strings**: `1,214`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.android.feedback` | `34` |
| `com.google.android.common` | `13` |
| `com.google.android.gsf` | `5` |
| `com.google.common.io` | `2` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `5` | **Services**: `2` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `7` | **Custom Permissions**: `0` | **Shared Libraries**: `1`

### Activities (`5`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.FeedbackActivity` | `true` | `android.intent.action.APP_ERROR`, `android.intent.category.DEFAULT` |
| `.PreviewActivity` | `implicit` | — |
| `.ShowTextActivity` | `implicit` | — |
| `.ShowStringListActivity` | `implicit` | — |
| `.ShowTosActivity` | `implicit` | — |

### Services (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.SendService` | `implicit` | — |
| `.BugReportService` | `true` | `android.intent.action.BUG_REPORT`, `android.intent.category.DEFAULT` |

### Shared & Native Library Dependencies

- `org.apache.http.legacy`

## 4. System Integration & Hook Surface (Extracted from DEX)

### ContentProvider URIs

- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`

