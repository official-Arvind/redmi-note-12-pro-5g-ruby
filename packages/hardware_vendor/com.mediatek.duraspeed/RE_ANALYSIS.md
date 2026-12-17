# Deep Reverse Engineering Analysis: `com.mediatek.duraspeed`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `hardware_vendor` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.mediatek.duraspeed` |
| **Label** | `DuraSpeed` |
| **APK Path** | `/system_ext/priv-app/DuraSpeed/DuraSpeed.apk` |
| **APK Size** | `141.2 KB` (`144,555` bytes) |
| **SHA-256** | `e9dc560d6b0e545662dbb4c8eac16ba50b260cdb77f69c7ce83e4c1c5b02be0c` |
| **Version** | `3.0` (code `2`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `25` | **Methods**: `290` | **Fields**: `63` | **Strings**: `460`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.mediatek.duraspeed` | `22` |
| `com.mediatek.duraspeed.manager` | `3` |

### AIDL / Binder IPC Stubs

- `com.mediatek.duraspeed.manager.IDuraSpeedService$Stub`
- `com.mediatek.duraspeed.manager.IDuraSpeedService$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `2` | **Services**: `0` | **Receivers**: `1` | **Providers**: `0`
- **Uses Permissions**: `9` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Activities (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.DuraSpeedMainActivity` | `false` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT`, `android.intent.category.INFO` |
| `.RestrictHistoryActivity` | `false` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.DuraSpeedAppReceiver` | `true` | `mediatek.intent.action.ACTION_START_DURASPEED_APP`, `mediatek.intent.action.ACTION_SEND_RESTRICT_NOTIFICATION`, `android.intent.action.BOOT_COMPLETED` |

### Custom Permissions Declared

- `com.mediatek.duraspeed.START_DURASPEED_APP`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.vendor.duraspeed.app.on`

### Framework / Broadcast Actions

- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.MAIN`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.VIEW`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`1`)

- `res/xml/duraspeed_fragment.xml` (`276` B)

