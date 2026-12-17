# Deep Reverse Engineering Analysis: `com.xiaomi.barrage`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.xiaomi.barrage` |
| **Label** | `Bullet screen notification` |
| **APK Path** | `/product/priv-app/MIUIBarrage/MIUIBarrage.apk` |
| **APK Size** | `1.78 MB` (`1,868,125` bytes) |
| **SHA-256** | `34e902ef4836b67459702ac822d6508940519852a9054afcb25a35fff9f74382` |
| **Version** | `1.1.9` (code `131`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `1,689` | **Methods**: `18,360` | **Fields**: `11,934` | **Strings**: `19,635`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `androidx.appcompat.widget` | `199` |
| `com.google.gson.internal` | `128` |
| `androidx.core.app` | `102` |
| `androidx.appcompat.app` | `86` |
| `androidx.core.view` | `86` |
| `com.xiaomi.barrage.danmu` | `80` |
| `androidx.fragment.app` | `76` |
| `androidx.annotation` | `59` |
| `androidx.lifecycle` | `54` |
| `com.xiaomi.barrage.controller` | `47` |
| `androidx.appcompat.view.menu` | `45` |
| `com.google.gson` | `40` |
| `androidx.core.provider` | `28` |
| `androidx.core.view.accessibility` | `28` |
| `androidx.core.widget` | `27` |
| `androidx.vectordrawable.graphics.drawable` | `25` |
| `androidx.core.graphics` | `24` |
| `androidx.viewpager.widget` | `24` |
| `androidx.activity` | `23` |
| `androidx.core.os` | `22` |
| `androidx.core.content.res` | `20` |
| `androidx.core.text` | `19` |
| `com.xiaomi.barrage` | `18` |
| `com.xiaomi.barrage.utils` | `18` |
| `androidx.appcompat.graphics.drawable` | `17` |
| `androidx.collection` | `17` |
| `androidx.loader.content` | `16` |
| `androidx.versionedparcelable` | `16` |
| `androidx.core.content` | `15` |
| `androidx.core.util` | `15` |
| `androidx.appcompat` | `14` |
| `androidx.appcompat.view` | `14` |
| `com.xiaomi.barrage.ui` | `14` |
| `androidx.core.graphics.drawable` | `13` |
| `androidx.customview.widget` | `12` |

### AIDL / Binder IPC Stubs

- `androidx.core.app.INotificationSideChannel$Stub`
- `androidx.core.app.INotificationSideChannel$Stub$Proxy`
- `androidx.core.os.IResultReceiver$Stub`
- `androidx.core.os.IResultReceiver$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `1` | **Receivers**: `0` | **Providers**: `1`
- **Uses Permissions**: `8` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.barrage.service.NotificationMonitorService` | `true` | — |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.barrage.provider.BarrageSettingsSearchProvider` | `true` | `miui.intent.action.SETTINGS_SEARCH_PROVIDER` |

## 4. System Integration & Hook Surface (Extracted from DEX)

### ContentProvider URIs

- `content://com.miui.securitycenter.remoteprovider`

### Framework / Broadcast Actions

- `android.intent.action.MAIN`
- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SEARCH`
- `android.intent.action.SEND`
- `android.intent.action.SEND_MULTIPLE`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`1` total, top 40 shown)

- `assets/barrage_gamedock_plugin_config.json` (`0.2 KB`)

