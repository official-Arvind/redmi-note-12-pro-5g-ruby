# HyperOS SystemUI

- **Package Name**: `com.android.systemui`
- **Category**: `system`
- **APK Location**: `/system_ext/priv-app/SystemUI/SystemUI.apk`

---

## 1. Overview & Architectural Role
Status bar, lock screen, notifications panel, Control Center (HyperOS Control Panel), volume dialogs, and navigation bar.

---

## 2. Key Components & Activities

| Type | Component Name | Description |
| :--- | :--- | :--- |
| `Activity` | `com.android.systemui.statusbar.phone.StatusBar` | Status bar and notification shade controller |
| `Service` | `com.android.systemui.SystemUIService` | Master system UI service started directly by system_server |
| `Plugin` | `miui.systemui.plugin` | Dynamic plugin architecture for custom Control Center blur and toggles |

---

## 3. IPC & System Interfaces
Tightly bound to `system_server` via `IStatusBarService` and `IWindowManager`.

---

## 4. Reverse Engineering & Modification Notes
Extensively modified by HyperCeiler for custom status bar styles, battery icons, notification blur intensity, and clock customization.

### Developer Recommendations:
- When building custom ROMs (AOSP / LineageOS), verify whether this package's backend services can be replaced with standard AOSP implementations or if proprietary vendor blobs are mandatory.
- For Magisk / Xposed module developers: Always avoid blocking transactions inside `system_server` on this package's lifecycle broadcasts to prevent VFS deadlocks.
