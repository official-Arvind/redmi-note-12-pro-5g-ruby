# MIUI Launcher (HyperOS System Launcher)

- **Package Name**: `com.miui.home`
- **Category**: `miui_core`
- **APK Location**: `/product/priv-app/MiuiHome/MiuiHome.apk`

---

## 1. Overview & Architectural Role
Default home screen, gesture navigation handler, app drawer, and recent apps overview provider.

---

## 2. Key Components & Activities

| Type | Component Name | Description |
| :--- | :--- | :--- |
| `Activity` | `com.miui.home.launcher.Launcher` | Main launcher activity handling widgets, apps, and desktop grid |
| `Service` | `com.miui.home.recents.NavStubView` | Full-screen gesture navigation overlay and animation handler |

---

## 3. IPC & System Interfaces
Communicates with `system_server` via `IActivityTaskManager` for task switcher and window animations.

---

## 4. Reverse Engineering & Modification Notes
Hooked to enable custom desktop grids (5x6, 6x7), unlock animation speeds, and enable third-party icon packs.

### Developer Recommendations:
- When building custom ROMs (AOSP / LineageOS), verify whether this package's backend services can be replaced with standard AOSP implementations or if proprietary vendor blobs are mandatory.
- For Magisk / Xposed module developers: Always avoid blocking transactions inside `system_server` on this package's lifecycle broadcasts to prevent VFS deadlocks.
