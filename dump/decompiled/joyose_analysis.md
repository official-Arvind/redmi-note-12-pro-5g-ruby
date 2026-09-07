# Xiaomi Joyose (`com.xiaomi.joyose`) Reverse-Engineering Analysis

## Overview
Joyose is Xiaomi's core proprietary performance daemon and thermal governor. On the Redmi Note 12 Pro 5G (`ruby`, MT6877), Joyose is responsible for:
1. Enforcing thermal frequency throttling on CPU (Cortex-A78/A55) and GPU (Mali-G68 MC4).
2. Dynamic frame-rate capping (e.g. dropping games from 120 FPS / 90 FPS down to 60 FPS or 45 FPS when skin temperature exceeds threshold).
3. Coordinating with MediaTek `fpsgo` (Kernel Frame Predictor & Dynamic Frequency Scaling).
4. Providing the IPC interface for MIUI Game Turbo (`IGamingPlus.java`, `ISmartGaming.java`).

---

## 🔍 Key Reverse-Engineered Interfaces

### 1. Game Turbo IPC (`vendor.xring.hardware.gamingplus`)
Joyose exposes AIDL/HIDL bindings that communicate with Xiaomi's Game Turbo floating overlay and the kernel:
- **`IGamingPlus.java`**:
  - `registerCallback(IGamingStatusChangeCallback cb)`
  - `setFpsLimit(int targetFps)`
  - `setPerformanceMode(int mode)`
- **`ISmartGaming.java`**:
  - Predicts rendering frame time jitter and requests thermal headroom from MediaTek's `mtkpower` HAL.

### 2. Cloud Thermal Profile (`default_cloud_22101316G.json`)
Joyose downloads device-specific thermal limit profiles based on the device model (`22101316G`). The profile contains JSON tables mapping:
- `battery_temp` / `pa_temp` / `cpu_temp` -> Allowed CPU max frequencies (`scaling_max_freq`).
- When skin temperature crosses 42.5°C, Joyose writes throttling parameters to `/sys/devices/system/cpu/cpufreq/` and signals `fpsgo` to clamp rendering frame rate.

---

## 🛠 Developer Tuning & Debloating
Developers and custom ROM creators have two options when handling Joyose on `ruby`:
1. **Remove Joyose (`adb shell pm uninstall -k --user 0 com.xiaomi.joyose`)**:
   - Disables all Xiaomi artificial FPS caps in demanding games like Genshin Impact and BGMI.
   - The device will rely purely on MediaTek's hardware thermal daemon (`thermal-normal.conf`), which allows higher sustainable clock speeds.
2. **Modifying Thermal Configs**:
   - Replace `/vendor/etc/thermal-normal.conf` or mount a custom Magisk overlay to increase thermal trip points by 2-3°C for competitive gaming.
