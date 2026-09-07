# Xiaomi SecurityCenter (MIUI Security)

- **Package Name**: `com.miui.securitycenter`
- **Category**: `miui_core`
- **APK Location**: `/product/priv-app/SecurityCenter/SecurityCenter.apk`

---

## 1. Overview & Architectural Role
Central system security suite, permission controller, app locking, virus scanner, and Game Turbo engine.

---

## 2. Key Components & Activities

| Type | Component Name | Description |
| :--- | :--- | :--- |
| `Activity` | `com.miui.securityscan.MainActivity` | Main security dashboard and virus scan UI |
| `Activity` | `com.miui.gamebooster.ui.GameBoxActivity` | Game Turbo in-game overlay bar and GPU metrics |
| `Activity` | `com.miui.permcenter.permissions.PermissionsEditorActivity` | Granular privacy permissions manager |
| `Service` | `com.miui.securityscan.scanner.ScanService` | Background antivirus engine (Avast/Tencent engine) |
| `Service` | `com.miui.gamebooster.service.GameBoxService` | Floating Game Turbo service |

---

## 3. IPC & System Interfaces
Registered under ServiceManager as `security`. Exposes IPC for app lock and permission checking.

---

## 4. Reverse Engineering & Modification Notes
Commonly hooked by HyperCeiler to disable ads, bypass signature verification, and unlock Game Turbo restricted GPU options.

### Developer Recommendations:
- When building custom ROMs (AOSP / LineageOS), verify whether this package's backend services can be replaced with standard AOSP implementations or if proprietary vendor blobs are mandatory.
- For Magisk / Xposed module developers: Always avoid blocking transactions inside `system_server` on this package's lifecycle broadcasts to prevent VFS deadlocks.
