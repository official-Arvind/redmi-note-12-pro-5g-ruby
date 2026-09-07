# Xiaomi HyperOS 2.0 Framework Internals & Architecture (`ruby`)

## 1. System Framework Architecture

On the Redmi Note 12 Pro 5G running HyperOS 2.0 (`OS2.0.15.0.UMOIDXM` on Android 14), Xiaomi extends the standard AOSP framework by layering specialized framework libraries into the boot classpath:

```
+-------------------------------------------------------------------+
|               Xiaomi System Applications & Services               |
|   (SecurityCenter, PowerKeeper, Joyose, SystemUI, MiuiHome, etc.) |
+-------------------------------------------------------------------+
                                  |
                                  v
+-------------------------------------------------------------------+
|                     HyperOS Framework Layer                       |
|   +--------------------------+  +-------------------------------+ |
|   |    miui-framework.jar    |  |       miui-services.jar       | |
|   +--------------------------+  +-------------------------------+ |
|   | Custom Views, Blur,      |  | SecurityManagerService,       | |
|   | Theme Resources, Haptics |  | Joyose Manager, MiuiPower    | |
|   +--------------------------+  +-------------------------------+ |
+-------------------------------------------------------------------+
                                  |
                                  v
+-------------------------------------------------------------------+
|                       AOSP Framework Layer                        |
|        (framework.jar, services.jar, telephony-common.jar)        |
+-------------------------------------------------------------------+
```

---

## 2. Key Framework Components

### 2.1 `miui-services.jar`
Located at: `/system/framework/miui-services.jar` (injected via `/product/pangu/system/framework/`).
Contains Xiaomi's proprietary system services initialized during `SystemServer.startOtherServices()`:
- **`com.android.server.SecurityManagerService`**:
  - Registered as Binder service: `security`
  - Enforces MIUI app permission restrictions, hidden app spaces, app lock, and second space isolation.
- **`com.android.server.MiuiPowerKeeperService`**:
  - Registered as Binder service: `powerkeeper`
  - Aggressive background application freeze and wakelock suppression engine.
- **`com.android.server.JoyoseService`**:
  - Registered as Binder service: `joyose`
  - High-performance game optimization and thermal governance daemon.
- **`com.android.server.MiuiThemeService`**:
  - Dynamically patches runtime resources and overlays for system-wide icons, fonts, and themes.

### 2.2 `miui-framework.jar`
Located at: `/system/framework/miui-framework.jar`.
Contains client-side classes used by all MIUI/HyperOS apps:
- `miui.os.Build`: Device properties, feature flags (`IS_INTERNATIONAL_BUILD`, `IS_TABLET`, `HAS_OIS`).
- `miui.view.MiuiBlur`: Hardware-accelerated Gaussian real-time background blur rendering.
- `miui.util.HapticFeedbackUtil`: Xiaomi Haptic Engine 2.0 vibrator motor waveforms.

---

## 3. Core Xiaomi System Daemons & Services

### 3.1 Joyose (`com.xiaomi.joyose`)
- **APK Path**: `/product/priv-app/Joyose/Joyose.apk`
- **Role**: Intelligent gaming and thermal scheduler.
- **IPC Protocol**: Communicates with `vendor.mediatek.hardware.mtkpower` and kernel `/sys/kernel/debug/fpsgo` to adjust CPU/GPU frequency targets dynamically based on device skin temperature.
- **Cloud Configurations**: Pulls cloud game profiles (`cloud_game_profile.json`) defining FPS caps for titles like PUBG Mobile, Genshin Impact, and Call of Duty.

### 3.2 PowerKeeper (`com.miui.powerkeeper`)
- **APK Path**: `/product/priv-app/PowerKeeper/PowerKeeper.apk`
- **Role**: Intelligent battery management and extreme power saving.
- **Mechanisms**:
  - Kills or freezes non-whitelisted background apps after screen-off timeout.
  - Controls refresh rate scaling (forces 60Hz when battery drops below 20%).
  - Manages Fast Charging (67W Turbo Charge handshake).

### 3.3 SecurityCenter (`com.miui.securitycenter`)
- **APK Path**: `/product/priv-app/SecurityCenter/SecurityCenter.apk`
- **Role**: Central hub for system integrity, permissions, virus scanning, cleanup, and Game Turbo.
- **Components**:
  - `GameBox`: Floating in-game overlay bar for GPU monitoring, voice changer, and performance boost.
  - `AppManager`: App uninstallation, permissions, and autostart control.
  - `AutoTasks`: Automated conditional routines (e.g. turn on airplane mode at night).

### 3.4 MiConnect (`com.xiaomi.mi_connect_service`)
- **APK Path**: `/product/priv-app/MiConnectService/MiConnectService.apk`
- **Role**: Xiaomi Interconnectivity ecosystem (HyperOS Interconnectivity).
- **Features**:
  - Cross-device clipboard sync, notification sharing, and tablet/laptop mirroring.
  - BLE and Wi-Fi Direct fast pairing for Xiaomi Buds, wearables, and smart home IoT devices.

---

## 4. Reverse Engineering & Modification Points

### Hooking & Injection Targets (Vector / LSPosed)
1. **Theme / Resource Bypass**:
   - Class: `android.content.res.Resources` / `android.app.ApplicationPackageManager`
   - Target: Hook `getResourcesForApplication` to enable custom themes or third-party icon packs.
2. **Package Installer Verification**:
   - Class: `com.android.server.pm.PackageManagerService`
   - Target: Bypass signature verification, downgrade protection, and allow updating system apps.
3. **Thermal / Throttling Disable**:
   - Daemon: `com.xiaomi.joyose`
   - Method: Freeze or disable `Joyose` via `pm disable-user --user 0 com.xiaomi.joyose` to prevent thermal FPS drops during sustained gaming.
