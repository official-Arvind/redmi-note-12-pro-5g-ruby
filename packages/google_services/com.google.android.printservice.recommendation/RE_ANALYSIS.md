# Deep Reverse Engineering Analysis: `com.google.android.printservice.recommendation`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.printservice.recommendation` |
| **Label** | `Print Service Recommendation Service` |
| **APK Path** | `/system/app/GooglePrintRecommendationService/GooglePrintRecommendationService.apk` |
| **APK Size** | `217.6 KB` (`222,827` bytes) |
| **SHA-256** | `2b159d2db847ae74a0bc8aa03b6188c776123becc2cdd11f479a77505a364799` |
| **Version** | `1.3.0` (code `4`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `85` | **Methods**: `592` | **Fields**: `160` | **Strings**: `866`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.printservice.recommendation` | `52` |
| `androidx.core.graphics.drawable` | `6` |
| `androidx.versionedparcelable` | `6` |
| `androidx.lifecycle` | `5` |
| `kotlin.collections` | `5` |
| `androidx.core.app` | `4` |
| `kotlin.jvm.internal` | `2` |
| `androidx.annotation` | `1` |
| `androidx.collection` | `1` |
| `androidx.collection.internal` | `1` |
| `android.support.v4.app` | `1` |
| `android.support.v4.graphics` | `1` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `1` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `3` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.printservice.recommendation.RecommendationServiceImpl` | `true` | — |

### Custom Permissions Declared

- `com.android.printservice.recommendation.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`1`)

- `res/xml/vendorconfigs.xml` (`3260` B)

