# Xiaomi PowerKeeper (Battery & Performance Governor)

- **Package Name**: `com.miui.powerkeeper`
- **Category**: `miui_core`
- **APK Location**: `/product/priv-app/PowerKeeper/PowerKeeper.apk`

---

## 1. Overview & Architectural Role
Manages battery optimization policies, deep sleep modes, extreme battery saver, and dynamic refresh rate throttling.

---

## 2. Key Components & Activities

| Type | Component Name | Description |
| :--- | :--- | :--- |
| `Service` | `com.miui.powerkeeper.statemachine.PowerStateMachineService` | Monitors battery level, screen state, and triggers battery saver rules |
| `Service` | `com.miui.powerkeeper.cloud.CloudDataService` | Downloads cloud app battery optimization whitelist |
| `Receiver` | `com.miui.powerkeeper.receiver.BootCompletedReceiver` | Initializes power management on device boot |

---

## 3. IPC & System Interfaces
Communicates directly with `/sys/class/power_supply/battery/` to monitor charge current, temperature, and 67W Turbo Charge protocol.

---

## 4. Reverse Engineering & Modification Notes
Hooked by modules to prevent background app kills and stop MIUI from forcing 60Hz when battery drops below 20%.

### Developer Recommendations:
- When building custom ROMs (AOSP / LineageOS), verify whether this package's backend services can be replaced with standard AOSP implementations or if proprietary vendor blobs are mandatory.
- For Magisk / Xposed module developers: Always avoid blocking transactions inside `system_server` on this package's lifecycle broadcasts to prevent VFS deadlocks.
