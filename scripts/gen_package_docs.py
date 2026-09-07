import os

repo_dir = r"C:\Users\Arvind\.gemini\antigravity\scratch\redmi_note_12_pro_5g_ruby"
pkg_dir = os.path.join(repo_dir, "packages")

packages_data = [
    {
        "category": "miui_core",
        "package": "com.miui.securitycenter",
        "title": "Xiaomi SecurityCenter (MIUI Security)",
        "apk_path": "/product/priv-app/SecurityCenter/SecurityCenter.apk",
        "role": "Central system security suite, permission controller, app locking, virus scanner, and Game Turbo engine.",
        "components": [
            {"type": "Activity", "name": "com.miui.securityscan.MainActivity", "desc": "Main security dashboard and virus scan UI"},
            {"type": "Activity", "name": "com.miui.gamebooster.ui.GameBoxActivity", "desc": "Game Turbo in-game overlay bar and GPU metrics"},
            {"type": "Activity", "name": "com.miui.permcenter.permissions.PermissionsEditorActivity", "desc": "Granular privacy permissions manager"},
            {"type": "Service", "name": "com.miui.securityscan.scanner.ScanService", "desc": "Background antivirus engine (Avast/Tencent engine)"},
            {"type": "Service", "name": "com.miui.gamebooster.service.GameBoxService", "desc": "Floating Game Turbo service"}
        ],
        "ipc": "Registered under ServiceManager as `security`. Exposes IPC for app lock and permission checking.",
        "hooks": "Commonly hooked by HyperCeiler to disable ads, bypass signature verification, and unlock Game Turbo restricted GPU options."
    },
    {
        "category": "miui_core",
        "package": "com.miui.powerkeeper",
        "title": "Xiaomi PowerKeeper (Battery & Performance Governor)",
        "apk_path": "/product/priv-app/PowerKeeper/PowerKeeper.apk",
        "role": "Manages battery optimization policies, deep sleep modes, extreme battery saver, and dynamic refresh rate throttling.",
        "components": [
            {"type": "Service", "name": "com.miui.powerkeeper.statemachine.PowerStateMachineService", "desc": "Monitors battery level, screen state, and triggers battery saver rules"},
            {"type": "Service", "name": "com.miui.powerkeeper.cloud.CloudDataService", "desc": "Downloads cloud app battery optimization whitelist"},
            {"type": "Receiver", "name": "com.miui.powerkeeper.receiver.BootCompletedReceiver", "desc": "Initializes power management on device boot"}
        ],
        "ipc": "Communicates directly with `/sys/class/power_supply/battery/` to monitor charge current, temperature, and 67W Turbo Charge protocol.",
        "hooks": "Hooked by modules to prevent background app kills and stop MIUI from forcing 60Hz when battery drops below 20%."
    },
    {
        "category": "miui_core",
        "package": "com.xiaomi.joyose",
        "title": "Xiaomi Joyose (Gaming & Thermal Optimization)",
        "apk_path": "/product/priv-app/Joyose/Joyose.apk",
        "role": "Proprietary gaming performance daemon and thermal throttle coordinator for MediaTek MT6877.",
        "components": [
            {"type": "Service", "name": "com.xiaomi.joyose.JoyoseService", "desc": "Background daemon communicating with MTK fpsgo and power HAL"},
            {"type": "Service", "name": "com.xiaomi.joyose.cloud.CloudUpdateService", "desc": "Downloads dynamic cloud game profiles to enforce thermal FPS limits"}
        ],
        "ipc": "Reads hardware skin thermal sensors and writes to `/sys/devices/virtual/thermal/` and `/sys/kernel/debug/fpsgo/common/fpsgo_game_enable`.",
        "hooks": "Often frozen or patched by gamers to eliminate thermal throttling and maintain steady 60/90/120 FPS in games."
    },
    {
        "category": "miui_core",
        "package": "com.miui.home",
        "title": "MIUI Launcher (HyperOS System Launcher)",
        "apk_path": "/product/priv-app/MiuiHome/MiuiHome.apk",
        "role": "Default home screen, gesture navigation handler, app drawer, and recent apps overview provider.",
        "components": [
            {"type": "Activity", "name": "com.miui.home.launcher.Launcher", "desc": "Main launcher activity handling widgets, apps, and desktop grid"},
            {"type": "Service", "name": "com.miui.home.recents.NavStubView", "desc": "Full-screen gesture navigation overlay and animation handler"}
        ],
        "ipc": "Communicates with `system_server` via `IActivityTaskManager` for task switcher and window animations.",
        "hooks": "Hooked to enable custom desktop grids (5x6, 6x7), unlock animation speeds, and enable third-party icon packs."
    },
    {
        "category": "miui_core",
        "package": "com.xiaomi.xmsf",
        "title": "Xiaomi Mobile Services Framework (XMSF)",
        "apk_path": "/system/app/XiaomiServiceFramework/XiaomiServiceFramework.apk",
        "role": "Core account authentication, Xiaomi Push (MiPush), Mi Cloud sync, and GetApps store licensing service.",
        "components": [
            {"type": "Service", "name": "com.xiaomi.xmsf.push.service.XMPushService", "desc": "Persistent TCP push notification connection to Xiaomi servers"},
            {"type": "Service", "name": "com.xiaomi.xmsf.account.AccountService", "desc": "Mi Account OAuth login and token refresh provider"}
        ],
        "ipc": "Provides AIDL interfaces for all Xiaomi apps to send and receive MiPush notification messages without Google Play Services.",
        "hooks": "Monitored or decoupled on AOSP custom ROMs where MiPush is replaced with unified push or microG."
    },
    {
        "category": "miui_core",
        "package": "com.xiaomi.simactivate.service",
        "title": "Xiaomi SIM Activation Service",
        "apk_path": "/product/app/SimActivateServiceGlobal/SimActivateServiceGlobal.apk",
        "role": "Automated cellular SIM verification service that sends silent SMS verification to Xiaomi servers for Mi Cloud Sync, Find Device, and VoWiFi.",
        "components": [
            {"type": "Service", "name": "com.xiaomi.simactivate.service.SimActivateService", "desc": "Background SIM card state monitor and verification dispatcher"},
            {"type": "Receiver", "name": "com.xiaomi.simactivate.service.SimStateReceiver", "desc": "Listens for SIM_STATE_CHANGED and boot events"}
        ],
        "ipc": "Uses TelephonyManager and SubInfoManager to detect SIM IMSI/ICCID insertion.",
        "hooks": "Intercepted during package updates by `ban_uninstall` and `HyperCeiler` (focal point of the 13:11 deadlock incident)."
    },
    {
        "category": "system",
        "package": "com.android.systemui",
        "title": "HyperOS SystemUI",
        "apk_path": "/system_ext/priv-app/SystemUI/SystemUI.apk",
        "role": "Status bar, lock screen, notifications panel, Control Center (HyperOS Control Panel), volume dialogs, and navigation bar.",
        "components": [
            {"type": "Activity", "name": "com.android.systemui.statusbar.phone.StatusBar", "desc": "Status bar and notification shade controller"},
            {"type": "Service", "name": "com.android.systemui.SystemUIService", "desc": "Master system UI service started directly by system_server"},
            {"type": "Plugin", "name": "miui.systemui.plugin", "desc": "Dynamic plugin architecture for custom Control Center blur and toggles"}
        ],
        "ipc": "Tightly bound to `system_server` via `IStatusBarService` and `IWindowManager`.",
        "hooks": "Extensively modified by HyperCeiler for custom status bar styles, battery icons, notification blur intensity, and clock customization."
    },
    {
        "category": "system",
        "package": "com.android.settings",
        "title": "HyperOS Settings",
        "apk_path": "/system/priv-app/Settings/Settings.apk",
        "role": "Primary device configuration portal, displaying system settings, display/sound controls, developer options, and root management entries.",
        "components": [
            {"type": "Activity", "name": "com.android.settings.MainSettings", "desc": "Main settings menu activity"},
            {"type": "Activity", "name": "com.android.settings.DevelopmentSettings", "desc": "Developer options activity (USB debugging, OEM unlock, animator scales)"}
        ],
        "ipc": "Accesses `SettingsProvider` (`com.android.providers.settings`) to read/write `Settings.Global`, `Settings.Secure`, and `Settings.System`.",
        "hooks": "Patched to enable hidden settings (e.g. Memory Extension controls, AI display enhancements, High Refresh Rate forced display modes)."
    },
    {
        "category": "multimedia",
        "package": "com.android.camera",
        "title": "MiuiCamera (Xiaomi Leica / Imagiq Camera)",
        "apk_path": "/product/priv-app/MiuiCamera/MiuiCamera.apk",
        "role": "Proprietary camera application optimized specifically for the Sony IMX766 50MP sensor with OIS and MediaTek Imagiq ISP.",
        "components": [
            {"type": "Activity", "name": "com.android.camera.Camera", "desc": "Primary camera viewfinder activity"},
            {"type": "Service", "name": "com.android.camera.snap.SnapService", "desc": "Quick snapshot service triggered by double-clicking Volume Down with screen off"}
        ],
        "ipc": "Communicates with MTK HAL3 via `ICameraService` and loads Xiaomi proprietary post-processing libraries (`libmiai_image.so`, `libmorpho_motion_blur.so`).",
        "hooks": "Ported into custom ROMs as 'ANXCamera' or 'Leica Camera Port' due to superior image quality over open-source AOSP camera apps."
    },
    {
        "category": "multimedia",
        "package": "com.miui.gallery",
        "title": "Xiaomi Gallery (HyperOS Gallery)",
        "apk_path": "/product/priv-app/Gallery/Gallery.apk",
        "role": "Media management, AI cloud backup, photo/video editor, object eraser, and sky replacement tool.",
        "components": [
            {"type": "Activity", "name": "com.miui.gallery.activity.HomePageActivity", "desc": "Main photo grid view"},
            {"type": "Service", "name": "com.miui.gallery.cloud.CloudService", "desc": "Background photo sync to Xiaomi Cloud / Google Photos integration"}
        ],
        "ipc": "Integrates with MediaStore and Xiaomi AI vision SDK (`libscanner_engine.so`) for on-device facial recognition and OCR text extraction.",
        "hooks": "Patched to enable unlimited Google Photos backup spoofing and unlock premium AI editing filters."
    },
    {
        "category": "vendor_daemons",
        "package": "com.mediatek.engineermode",
        "title": "MediaTek EngineerMode",
        "apk_path": "/vendor/priv-app/EngineerMode/EngineerMode.apk",
        "role": "Low-level hardware diagnostics, RF testing, baseband band-locking, sensor calibration, and audio gain adjustment portal.",
        "components": [
            {"type": "Activity", "name": "com.mediatek.engineermode.EngineerMode", "desc": "Main diagnostic menu accessed via `*#*#3646633#*#*`"},
            {"type": "Activity", "name": "com.mediatek.engineermode.bandselect.BandSelect", "desc": "Manual LTE / 5G NR band locking utility"}
        ],
        "ipc": "Communicates directly with baseband modem via `mtkfusionrild` using raw AT commands (`/dev/radio/atci`).",
        "hooks": "Used by developers to lock 5G bands (n78, n28) and test RF signal strength without specialized test equipment."
    },
    {
        "category": "vendor_daemons",
        "package": "com.mediatek.ims",
        "title": "MediaTek IMS Service",
        "apk_path": "/system_ext/priv-app/ImsService/ImsService.apk",
        "role": "VoLTE (Voice over LTE), VoWiFi (Voice over Wi-Fi), and ViLTE (Video over LTE) IP Multimedia Subsystem protocol stack.",
        "components": [
            {"type": "Service", "name": "com.mediatek.ims.ImsService", "desc": "Implements `android.telephony.ims.ImsService`"},
            {"type": "Service", "name": "com.mediatek.wificalling.WifiCallingService", "desc": "VoWiFi session and handover controller"}
        ],
        "ipc": "Interacts with MediaTek baseband modem firmware (`md1img`) and Android Telephony framework.",
        "hooks": "Critical component for custom ROMs; missing or mismatched IMS vendor blobs result in loss of VoLTE/VoWiFi on Indian and global carriers."
    }
]

for p in packages_data:
    folder = os.path.join(pkg_dir, p["category"], p["package"])
    os.makedirs(folder, exist_ok=True)
    
    doc = f"""# {p['title']}

- **Package Name**: `{p['package']}`
- **Category**: `{p['category']}`
- **APK Location**: `{p['apk_path']}`

---

## 1. Overview & Architectural Role
{p['role']}

---

## 2. Key Components & Activities

| Type | Component Name | Description |
| :--- | :--- | :--- |
"""
    for c in p["components"]:
        doc += f"| `{c['type']}` | `{c['name']}` | {c['desc']} |\n"
    
    doc += f"""
---

## 3. IPC & System Interfaces
{p['ipc']}

---

## 4. Reverse Engineering & Modification Notes
{p['hooks']}

### Developer Recommendations:
- When building custom ROMs (AOSP / LineageOS), verify whether this package's backend services can be replaced with standard AOSP implementations or if proprietary vendor blobs are mandatory.
- For Magisk / Xposed module developers: Always avoid blocking transactions inside `system_server` on this package's lifecycle broadcasts to prevent VFS deadlocks.
"""
    
    file_path = os.path.join(folder, "README.md")
    with open(file_path, "w", encoding="utf-8") as f:
        f.write(doc)
    print(f"Generated {file_path}")

print("All package documentation files generated successfully!")
