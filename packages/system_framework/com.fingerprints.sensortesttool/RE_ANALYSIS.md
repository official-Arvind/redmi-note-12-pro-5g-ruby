# Deep Reverse Engineering Analysis: `com.fingerprints.sensortesttool`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `vendor`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.fingerprints.sensortesttool` |
| **Label** | `Sensor Test Tool` |
| **APK Path** | `/vendor/app/SensorTestTool/SensorTestTool.apk` |
| **APK Size** | `655.5 KB` (`671,223` bytes) |
| **SHA-256** | `29689d4d50efe342cd71c5a61d6eecd540a44c302d24da345251d0b2f16753c9` |
| **Version** | `3.54` (code `354`) |
| **SDK** | min `N/A` / target `31` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `581` | **Methods**: `5,270` | **Fields**: `1,820` | **Strings**: `5,795`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.google.gson.internal` | `110` |
| `android.support.v7.widget` | `74` |
| `android.support.v4.media` | `64` |
| `com.google.gson` | `38` |
| `com.fingerprints.sensortesttool.activities` | `32` |
| `android.support.v4.view` | `25` |
| `android.support.v4.graphics` | `22` |
| `android.support.graphics.drawable` | `20` |
| `android.support.v4.app` | `16` |
| `android.support.v4.provider` | `15` |
| `android.support.v4.util` | `15` |
| `android.support.v4.widget` | `15` |
| `tools.interpolation` | `12` |
| `android.arch.lifecycle` | `11` |
| `android.support.v4.content` | `11` |
| `com.fingerprints.fmi` | `11` |
| `android.support.v7.appcompat` | `9` |
| `android.support.v4.os` | `8` |
| `android.support.v7.view` | `8` |
| `com.fingerprints.sensortesttool.tools` | `8` |
| `com.fingerprints.sensortesttool` | `6` |
| `com.fingerprints.sensortesttool.testcases` | `6` |
| `android.support.v7.app` | `5` |
| `androidx.versionedparcelable` | `5` |
| `com.google.gson.annotations` | `5` |
| `com.google.gson.stream` | `5` |
| `tools.xml` | `5` |
| `android.support.v4.text` | `4` |
| `android.support.v7.content` | `4` |
| `com.fingerprints.sensortesttool.logging` | `4` |
| `android.support.design.widget` | `2` |
| `android.support.annotation` | `1` |
| `android.support.compat` | `1` |
| `android.support.v4.internal` | `1` |
| `android.support.v7.graphics` | `1` |

### AIDL / Binder IPC Stubs

- `android.support.v4.media.IMediaSession2$Stub`
- `android.support.v4.media.IMediaSession2$Stub$Proxy`
- `android.support.v4.media.session.IMediaControllerCallback$Stub`
- `android.support.v4.media.session.IMediaSession$Stub`
- `android.support.v4.media.session.IMediaSession$Stub$Proxy`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubApi21`
- `android.support.v4.media.session.MediaControllerCompat$Callback$StubCompat`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `2` | **Services**: `0` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `4` | **Custom Permissions**: `0` | **Shared Libraries**: `1`

### Activities (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.fingerprints.sensortesttool.activities.MainActivity` | `true` | `android.intent.action.MAIN`, `android.intent.category.DEFAULT` |
| `com.fingerprints.sensortesttool.activities.LogActivity` | `implicit` | — |

### Shared & Native Library Dependencies

- `com.fingerprints.extension`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.vendor.fpc.debug.level`

### Framework / Broadcast Actions

- `android.intent.action.PROCESS_TEXT`

