# Deep Reverse Engineering Analysis: `com.android.hotwordenrollment.xgoogle`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.hotwordenrollment.xgoogle` |
| **Label** | `Google Assistant` |
| **APK Path** | `/product/priv-app/HotwordEnrollmentXGoogleRISCV/HotwordEnrollmentXGoogleRISCV.apk` |
| **APK Size** | `703.2 KB` (`720,037` bytes) |
| **SHA-256** | `7570f33e05a6614c84cfb2a99ef3ff468a779343026a1afeace009e4c69b964a` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `33` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `64` | **Methods**: `515` | **Fields**: `144` | **Strings**: `793`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `androidx.core.app` | `25` |
| `androidx.core.graphics.drawable` | `6` |
| `androidx.versionedparcelable` | `6` |
| `androidx.lifecycle` | `5` |
| `com.android.hotwordenrollment.common` | `5` |
| `kotlin.collections` | `5` |
| `com.android.hotwordenrollment.xgoogle` | `3` |
| `androidx.core.util` | `2` |
| `kotlin.jvm.internal` | `2` |
| `androidx.annotation` | `1` |
| `androidx.collection` | `1` |
| `androidx.collection.internal` | `1` |
| `android.support.v4.app` | `1` |
| `android.support.v4.graphics` | `1` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `1` | **Receivers**: `2` | **Providers**: `0`
- **Uses Permissions**: `6` | **Custom Permissions**: `1` | **Shared Libraries**: `1`

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.hotwordenrollment.xgoogle.EnrollmentForegroundIntentService` | `true` | `com.android.intent.action.MANAGE_VOICE_KEYPHRASES`, `android.intent.category.DEFAULT` |

### Broadcast Receivers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.hotwordenrollment.xgoogle.StartupReceiver` | `false` | `android.intent.action.BOOT_COMPLETED`, `android.intent.action.MY_PACKAGE_REPLACED` |
| `com.android.hotwordenrollment.xgoogle.EnrollmentDelegateReceiver` | `true` | `com.android.intent.action.MANAGE_VOICE_KEYPHRASES`, `android.intent.category.DEFAULT` |

### Custom Permissions Declared

- `com.android.hotwordenrollment.xgoogle.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

### Shared & Native Library Dependencies

- `com.android.hotwordenrollment.common.util`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.MY_PACKAGE_REPLACED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`2`)

- `res/xml/config.xml` (`4084` B)
- `res/xml/enrollment_application.xml` (`800` B)

