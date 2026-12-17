# Deep Reverse Engineering Analysis: `com.android.egg`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.egg` |
| **Label** | `Android Easter Egg` |
| **APK Path** | `/system/app/EasterEgg/EasterEgg.apk` |
| **APK Size** | `1.93 MB` (`2,019,354` bytes) |
| **SHA-256** | `101217060924b631f54e7718aa9e326e14b6e77b3c89887b30b944e8ec254402` |
| **Version** | `1.0` (code `12`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `2,459` | **Methods**: `14,003` | **Fields**: `6,024` | **Strings**: `14,839`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `androidx.compose.ui.text` | `205` |
| `androidx.compose.ui.platform` | `163` |
| `androidx.compose.runtime` | `155` |
| `androidx.compose.ui.node` | `111` |
| `androidx.compose.animation.core` | `98` |
| `kotlinx.coroutines` | `97` |
| `androidx.compose.ui.graphics` | `80` |
| `androidx.recyclerview.widget` | `79` |
| `androidx.lifecycle` | `71` |
| `com.android.egg.landroid` | `69` |
| `kotlinx.coroutines.flow` | `54` |
| `androidx.compose.runtime.external` | `51` |
| `androidx.compose.foundation.layout` | `49` |
| `androidx.compose.runtime.snapshots` | `47` |
| `androidx.compose.animation` | `44` |
| `androidx.compose.ui.input` | `43` |
| `androidx.core.view` | `41` |
| `kotlinx.coroutines.channels` | `41` |
| `androidx.emoji2.text` | `40` |
| `androidx.compose.ui.semantics` | `38` |
| `kotlinx.coroutines.internal` | `36` |
| `androidx.compose.ui.layout` | `32` |
| `com.android.egg.neko` | `31` |
| `kotlin.collections` | `31` |
| `kotlinx.coroutines.flow.internal` | `31` |
| `androidx.compose.ui.focus` | `30` |
| `androidx.compose.foundation.gestures` | `28` |
| `kotlin.jvm.internal` | `28` |
| `androidx.compose.ui.unit` | `25` |
| `androidx.window.layout.adapter` | `24` |
| `kotlin.text` | `23` |
| `androidx.compose.foundation.text` | `22` |
| `androidx.compose.ui` | `22` |
| `androidx.window.layout` | `22` |
| `androidx.activity` | `21` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `7` | **Services**: `3` | **Receivers**: `2` | **Providers**: `2`
- **Uses Permissions**: `6` | **Custom Permissions**: `1` | **Shared Libraries**: `2`

### Activities (`7`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.egg.landroid.MainActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT` |
| `com.android.egg.quares.QuaresActivity` | `true` | `android.intent.action.MAIN` |
| `com.android.egg.paint.PaintActivity` | `true` | `android.intent.action.MAIN` |
| `com.android.egg.neko.NekoLand` | `true` | `android.service.quicksettings.action.QS_TILE_PREFERENCES`, `android.intent.action.MAIN`, `android.intent.category.DEFAULT` |
| `com.android.egg.neko.NekoLockedActivity` | `true` | — |
| `com.android.egg.ComponentActivationActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT` |
| `com.android.egg.widget.PaintChipsActivity` | `true` | `android.intent.action.MAIN` |

### Services (`3`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.egg.neko.NekoService` | `true` | — |
| `com.android.egg.neko.NekoTile` | `true` | `android.service.quicksettings.action.QS_TILE` |
| `com.android.egg.neko.NekoControlsService` | `true` | — |

### Broadcast Receivers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.egg.widget.PaintChipsWidget` | `true` | `android.appwidget.action.APPWIDGET_UPDATE` |
| `androidx.profileinstaller.ProfileInstallReceiver` | `true` | `androidx.profileinstaller.action.INSTALL_PROFILE`, `androidx.profileinstaller.action.SKIP_FILE`, `androidx.profileinstaller.action.SAVE_PROFILE` |

### Content Providers (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `androidx.core.content.FileProvider` | `false` | — |
| `androidx.startup.InitializationProvider` | `false` | — |

### Custom Permissions Declared

- `com.android.egg.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

### Shared & Native Library Dependencies

- `androidx.window.extensions`
- `androidx.window.sidecar`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Framework / Broadcast Actions

- `android.intent.action.MAIN`
- `android.intent.action.SEND`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### `res/xml/` Configuration Files (`2`)

- `res/xml/filepaths.xml` (`292` B)
- `res/xml/paint_chips_widget_info.xml` (`544` B)

