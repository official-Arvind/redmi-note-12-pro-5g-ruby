# Deep Reverse Engineering Analysis: `com.google.android.cellbroadcastservice`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `apex_modules` | **Partition**: `apex`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.cellbroadcastservice` |
| **Label** | `Cell Broadcast Service` |
| **APK Path** | `/apex/com.android.cellbroadcast/priv-app/GoogleCellBroadcastServiceModule@351511000/GoogleCellBroadcastServiceModule.apk` |
| **APK Size** | `265.0 KB` (`271,389` bytes) |
| **SHA-256** | `962010fc1768bab3531992e07eaf3fd704fdeec84b4e28b3541efac3d865c2d5` |
| **Version** | `R-initial` (code `300000000`) |
| **SDK** | min `N/A` / target `35` |
| **Shared User ID** | `android.uid.networkstack` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `79` | **Methods**: `839` | **Fields**: `238` | **Strings**: `1,472`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.cellbroadcastservice` | `78` |
| `com.android.cellbroadcastservice.build` | `1` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `1` | **Receivers**: `0` | **Providers**: `1`
- **Uses Permissions**: `8` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.cellbroadcastservice.DefaultCellBroadcastService` | `true` | — |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.cellbroadcastservice.CellBroadcastProvider` | `true` | — |

### Custom Permissions Declared

- `com.android.cellbroadcastservice.FULL_ACCESS_CELL_BROADCAST_HISTORY`

## 4. System Integration & Hook Surface (Extracted from DEX)

### ContentProvider URIs

- `content://cellbroadcasts`

### Framework / Broadcast Actions

- `android.intent.action.AIRPLANE_MODE`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`1` total, top 40 shown)

- `assets/NOTICE.html.gz` (`61.3 KB`)

