# Deep Reverse Engineering Analysis: `com.xiaomi.aiasst.vision`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.xiaomi.aiasst.vision` |
| **Label** | `AI subtitles` |
| **APK Path** | `/product/app/AiAsstVision/AiAsstVision.apk` |
| **APK Size** | `33.4 KB` (`34,191` bytes) |
| **SHA-256** | `8275bfb2a5e430627d17be42240add81fef3875ccfcc9981b31b2e6e1185fab0` |
| **Version** | `0.0.0` (code `1000000`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `32` | **Methods**: `24` | **Fields**: `22` | **Strings**: `120`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `org.intellij.lang.annotations` | `25` |
| `org.jetbrains.annotations` | `7` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `0` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `8` | **Custom Permissions**: `2` | **Shared Libraries**: `9`

### Custom Permissions Declared

- `xiaomi.permission.aivision.MI_AI_TRANSLATE`
- `xiaomi.permission.aivision.SWITCH_SERVER`

### Shared & Native Library Dependencies

- `aiSubtitlesIsSupportJapanKoreaTranslation`
- `android.max_aspect`
- `com.miui.system`
- `isSupportAiCapability`
- `isSupportAiSubtitles`
- `isSupportOfflineAiSubtitles`
- `isSupportVoiceTrans`
- `libcdsprpc.so`
- `libneuronusdk_adapter.mtk.so`

