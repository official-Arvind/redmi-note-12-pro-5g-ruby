# `com.google.mainline.telemetry`

> **Category**: `google_services` | **Partition**: `data` | **Target SDK**: `37` | **Debloat Rating**: `SAFE_TO_DEBLOAT`

## 1. Overview

Google Mobile Services client/service supporting Telemetry integration on Android 14.

- **Package Identifier**: `com.google.mainline.telemetry`
- **Application UID / AppID**: `10207`
- **Installation Path**: `/data/app/~~FAtIzQ2LJ7VSszWmxs96vw==/com.google.mainline.telemetry-KlkM2K-Qa3avz8eBg3fwtg==`
- **Primary CPU Architecture**: `null`
- **Version String**: `2026-06-01S+` (`371009000`)
- **SDK Compatibility**: Min SDK `31` / Target SDK `37` (Android 14 / Upside Down Cake)

## 2. Package Flags & System Integration

```ini
Flags: [ SYSTEM ALLOW_CLEAR_USER_DATA UPDATED_SYSTEM_APP ALLOW_BACKUP ]
PrivateFlags: [ PRIVATE_FLAG_ACTIVITIES_RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION ALLOW_AUDIO_PLAYBACK_CAPTURE PRODUCT PRIVATE_FLAG_ALLOW_NATIVE_HEAP_POINTER_TAGGING ]
```

- **Privileged Status**: `No (Standard System App)`
- **System Flag**: `Yes`
- **Direct Boot Aware**: `No`

## 3. Declared Components Breakdown

| Component Type | Count | Status |
| :--- | :--- | :--- |
| **Activities** | `0` | `Headless Daemon` |
| **Services** | `0` | `None` |
| **Broadcast Receivers** | `0` | `None` |
| **Content Providers** | `0` | `None` |

## 4. Permissions Architecture

## 5. Shared Libraries & Native Linkage

No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.

## 6. Debloat & Modding Assessment

- **Safety Rating**: `SAFE_TO_DEBLOAT`
- **Impact Assessment**: Google ancillary app/service. Can be removed if not needed.
- **Safe Disable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 com.google.mainline.telemetry
```
- **Re-enable Command**:
```bash
adb -s jv5ldujvww7tpfqo shell pm enable com.google.mainline.telemetry
```

## 7. Reverse Engineering Notes

- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull /data/app/~~FAtIzQ2LJ7VSszWmxs96vw==/com.google.mainline.telemetry-KlkM2K-Qa3avz8eBg3fwtg== .` and decompile using `jadx -d out com.google.mainline.telemetry.apk`.
- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `com.google.mainline.telemetry` or shared UID `10207`.
- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s telemetry:V`
