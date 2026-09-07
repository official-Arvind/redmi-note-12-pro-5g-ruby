# Xiaomi Joyose (Gaming & Thermal Optimization)

- **Package Name**: `com.xiaomi.joyose`
- **Category**: `miui_core`
- **APK Location**: `/product/priv-app/Joyose/Joyose.apk`

---

## 1. Overview & Architectural Role
Proprietary gaming performance daemon and thermal throttle coordinator for MediaTek MT6877.

---

## 2. Key Components & Activities

| Type | Component Name | Description |
| :--- | :--- | :--- |
| `Service` | `com.xiaomi.joyose.JoyoseService` | Background daemon communicating with MTK fpsgo and power HAL |
| `Service` | `com.xiaomi.joyose.cloud.CloudUpdateService` | Downloads dynamic cloud game profiles to enforce thermal FPS limits |

---

## 3. IPC & System Interfaces
Reads hardware skin thermal sensors and writes to `/sys/devices/virtual/thermal/` and `/sys/kernel/debug/fpsgo/common/fpsgo_game_enable`.

---

## 4. Reverse Engineering & Modification Notes
Often frozen or patched by gamers to eliminate thermal throttling and maintain steady 60/90/120 FPS in games.

### Developer Recommendations:
- When building custom ROMs (AOSP / LineageOS), verify whether this package's backend services can be replaced with standard AOSP implementations or if proprietary vendor blobs are mandatory.
- For Magisk / Xposed module developers: Always avoid blocking transactions inside `system_server` on this package's lifecycle broadcasts to prevent VFS deadlocks.
