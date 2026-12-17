# Deep Reverse Engineering Analysis: `com.android.cellbroadcastreceiver`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.cellbroadcastreceiver` |
| **APK Path** | `/system/priv-app/CellBroadcastLegacyApp/CellBroadcastLegacyApp.apk` |
| **APK Size** | `1011.6 KB` (`1,035,888` bytes) |
| **SHA-256** | `ab2b068f6fd96dacb9a117b3eed1b1ec9dc51f76c4b802bdfa44975cfcde48b8` |
| **Version** | `R-initial` (code `300000000`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `446` | **Methods**: `4,500` | **Fields**: `1,603` | **Strings**: `4,833`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `androidx.appcompat.widget` | `126` |
| `androidx.core.view` | `55` |
| `androidx.appcompat.view.menu` | `41` |
| `androidx.core.provider` | `23` |
| `androidx.core.widget` | `23` |
| `androidx.core.content.res` | `19` |
| `androidx.core.view.accessibility` | `16` |
| `kotlin.collections` | `16` |
| `androidx.emoji2.viewsintegration` | `15` |
| `androidx.lifecycle` | `11` |
| `androidx.emoji2.text` | `9` |
| `androidx.appcompat` | `8` |
| `androidx.core.graphics` | `7` |
| `androidx.core.graphics.drawable` | `7` |
| `androidx.collection` | `6` |
| `androidx.versionedparcelable` | `6` |
| `androidx.activity` | `5` |
| `androidx.appcompat.view` | `5` |
| `androidx.core.app` | `4` |
| `androidx.core.util` | `4` |
| `androidx.collection.internal` | `3` |
| `androidx.core` | `3` |
| `androidx.core.internal.view` | `3` |
| `androidx.customview.view` | `3` |
| `androidx.appcompat.app` | `2` |
| `androidx.appcompat.resources` | `2` |
| `androidx.core.content` | `2` |
| `androidx.core.os` | `2` |
| `androidx.fragment.app` | `2` |
| `androidx.savedstate` | `2` |
| `androidx.vectordrawable.graphics.drawable` | `2` |
| `com.android.cellbroadcastreceiver` | `2` |
| `kotlin.jvm.internal` | `2` |
| `androidx.activity.result` | `1` |
| `androidx.annotation` | `1` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `0` | **Receivers**: `0` | **Providers**: `1`
- **Uses Permissions**: `1` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.cellbroadcastreceiver.LegacyCellBroadcastContentProvider` | `true` | — |

### Custom Permissions Declared

- `com.android.cellbroadcastreceiver.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.PROCESS_TEXT`

