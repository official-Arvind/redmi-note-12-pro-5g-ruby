# Deep Reverse Engineering Analysis: `com.mediatek.voicecommand`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `hardware_vendor` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.mediatek.voicecommand` |
| **Label** | `VoiceCommand` |
| **APK Path** | `/system_ext/priv-app/VoiceCommand/VoiceCommand.apk` |
| **APK Size** | `552.9 KB` (`566,219` bytes) |
| **SHA-256** | `12eca45f65df16160f5354804715fd9b80add81a0e7a91d9c38a7c44c492f533` |
| **Version** | `1.0` (code `1`) |
| **SDK** | min `N/A` / target `34` |
| **Shared User ID** | `android.uid.system` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `109` | **Methods**: `1,673` | **Fields**: `540` | **Strings**: `3,973`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.mediatek.voicecommand.business` | `32` |
| `com.mediatek.voicecommand.ui` | `20` |
| `com.mediatek.voicecommand.mgr` | `17` |
| `com.mediatek.voicecommand.service` | `12` |
| `com.mediatek.voicecommand.cfg` | `8` |
| `com.mediatek.voicecommand` | `7` |
| `com.mediatek.voicecommand.adapter` | `6` |
| `com.mediatek.voicecommand.util` | `4` |
| `com.mediatek.voicecommand.data` | `2` |
| `vendor.xiaomi.hardware.misys` | `1` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `5` | **Services**: `2` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `11` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Activities (`5`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.ui.settings.VoiceUiSettingsActivity` | `false` | `android.intent.category.DEFAULT` |
| `.ui.settings.VoiceWakeupInteractionActivity` | `false` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT` |
| `.ui.settings.VoiceUiAvailableLanguageActivity` | `false` | `android.intent.category.DEFAULT` |
| `.ui.settings.VoiceUiCommandPlayActivity` | `false` | `android.intent.category.DEFAULT` |
| `.ui.unlock.PswPreviewActivity` | `true` | `android.intent.category.DEFAULT` |

### Services (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `.service.VoiceCommandManagerService` | `true` | `android.intent.category.DEFAULT` |
| `.service.TriggerService` | `false` | — |

### Custom Permissions Declared

- `com.mediatek.permission.USE_VOICE_COMMAND_SERVICE`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.BOOT_COMPLETED`
- `android.intent.action.HEADSET_PLUG`
- `android.intent.action.LOCALE_CHANGED`
- `android.intent.action.PACKAGE_ADDED`
- `android.intent.action.PACKAGE_CHANGED`
- `android.intent.action.PACKAGE_DATA_CLEARED`
- `android.intent.action.PACKAGE_REMOVED`
- `android.intent.action.PACKAGE_REPLACED`
- `android.intent.action.SCREEN_OFF`
- `android.intent.action.SCREEN_ON`
- `android.intent.action.USER_BACKGROUND`
- `android.intent.action.USER_FOREGROUND`
- `android.intent.action.USER_PRESENT`
- `android.intent.action.USER_SWITCHED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`2`)

| Library | Size |
| :--- | :--- |
| `lib/arm/libvoicerecognition_jni.so (external)` | `26.6 KB` |
| `lib/arm64/libvoicerecognition_jni.so (external)` | `45.5 KB` |

### Bundled Assets (`6` total, top 40 shown)

- `assets/keyword/1.xml` (`0.2 KB`)
- `assets/keyword/2.xml` (`0.2 KB`)
- `assets/keyword/3.xml` (`0.2 KB`)
- `assets/wakeup/anyone.xml` (`4.4 KB`)
- `assets/wakeup/command.xml` (`0.5 KB`)
- `assets/wakeup/trigger.xml` (`0.2 KB`)

### `res/xml/` Configuration Files (`7`)

- `res/xml/voice_ui_available_langs.xml` (`276` B)
- `res/xml/voice_ui_available_preference.xml` (`548` B)
- `res/xml/voice_ui_settings.xml` (`832` B)
- `res/xml/voicecommandpath.xml` (`840` B)
- `res/xml/voicecustomization.xml` (`312` B)
- `res/xml/voicelanguage.xml` (`856` B)
- `res/xml/voiceprocessinfo.xml` (`2128` B)

