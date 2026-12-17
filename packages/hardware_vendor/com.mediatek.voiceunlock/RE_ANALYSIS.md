# Deep Reverse Engineering Analysis: `com.mediatek.voiceunlock`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `hardware_vendor` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.mediatek.voiceunlock` |
| **APK Path** | `/system_ext/priv-app/VoiceUnlock/VoiceUnlock.apk` |
| **APK Size** | `29.67 MB` (`31,114,657` bytes) |
| **SHA-256** | `2863200e51a69e753559932ad3b4e396be469706efa5bf6236d416a32fa6e6b4` |
| **Version** | `14` (code `34`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `667` | **Methods**: `6,200` | **Fields**: `2,181` | **Strings**: `7,059`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `androidx.appcompat.widget` | `126` |
| `androidx.emoji2.text` | `56` |
| `androidx.core.view` | `55` |
| `androidx.lifecycle` | `43` |
| `androidx.appcompat.view.menu` | `41` |
| `com.mediatek.voicewakeup` | `33` |
| `androidx.profileinstaller` | `30` |
| `androidx.core.provider` | `23` |
| `androidx.core.widget` | `23` |
| `androidx.core.content.res` | `19` |
| `com.mediatek.soundrecord` | `18` |
| `androidx.emoji2.viewsintegration` | `17` |
| `androidx.core.view.accessibility` | `16` |
| `kotlin.collections` | `16` |
| `androidx.concurrent.futures` | `12` |
| `androidx.core.graphics` | `11` |
| `androidx.collection` | `10` |
| `androidx.appcompat` | `8` |
| `androidx.arch.core.internal` | `8` |
| `androidx.arch.core.executor` | `7` |
| `androidx.core.app` | `7` |
| `androidx.core.graphics.drawable` | `7` |
| `androidx.activity` | `6` |
| `androidx.versionedparcelable` | `6` |
| `com.mediatek.voiceunlock` | `6` |
| `androidx.appcompat.view` | `5` |
| `androidx.emoji2.text.flatbuffer` | `5` |
| `androidx.startup` | `5` |
| `androidx.core.os` | `4` |
| `androidx.core.util` | `4` |
| `androidx.collection.internal` | `3` |
| `androidx.core` | `3` |
| `androidx.core.internal.view` | `3` |
| `androidx.customview.view` | `3` |
| `androidx.fragment.app` | `3` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `8` | **Services**: `0` | **Receivers**: `1` | **Providers**: `1`
- **Uses Permissions**: `10` | **Custom Permissions**: `1` | **Shared Libraries**: `0`

### Activities (`8`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.mediatek.voiceunlock.VoiceUnlockSetupEnd` | `false` | — |
| `com.mediatek.voicewakeup.VowNoSpeaker` | `false` | `android.intent.category.DEFAULT` |
| `com.mediatek.soundrecord.SoundRecordSettings` | `false` | `android.intent.category.DEFAULT` |
| `com.mediatek.voicewakeup.VowWithSpeaker` | `false` | `android.intent.category.DEFAULT` |
| `com.mediatek.voicewakeup.VowCommandActions` | `false` | — |
| `com.mediatek.voicewakeup.VowCommandRecord` | `false` | `android.intent.category.DEFAULT` |
| `com.mediatek.soundrecord.SoundRecord` | `false` | — |
| `com.mediatek.soundrecord.PlaySoundRecording` | `implicit` | — |

### Broadcast Receivers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `androidx.appcompat.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.PROCESS_TEXT`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`3` total, top 40 shown)

- `assets/keyword01/keyword01.zip` (`14.15 MB`)
- `assets/keyword04/keyword04.zip` (`13.95 MB`)
- `assets/model_cfg.xml` (`0.3 KB`)

### `res/xml/` Configuration Files (`3`)

- `res/xml/sound_recorder_settings.xml` (`940` B)
- `res/xml/voice_command_actions.xml` (`648` B)
- `res/xml/voice_wakeup.xml` (`240` B)

