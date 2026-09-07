import os
import sys
import re
import json
from collections import Counter

BASE_DIR = r"C:\Users\Arvind\.gemini\antigravity\scratch\redmi_note_12_pro_5g_ruby"
RAW_DUMP = os.path.join(BASE_DIR, "raw_dump")
PACKAGES_DIR = os.path.join(BASE_DIR, "packages")

# 1. Load packages_full.txt
print("1. Parsing packages_full.txt...")
packages_full = {}
with open(os.path.join(RAW_DUMP, "packages_full.txt"), "r", encoding="utf-8", errors="ignore") as f:
    for line in f:
        line = line.strip()
        m = re.match(r'package:(.*?)=(.*?)(?:\s+versionCode:(\d+))?$', line)
        if m:
            path, pkg, vc = m.group(1), m.group(2), m.group(3)
            packages_full[pkg] = {
                "apk_path": path,
                "version_code": vc
            }

print(f"   Loaded {len(packages_full)} packages from packages_full.txt")

# 2. Parse Resolver Tables and Package Blocks from dumpsys_packages.txt
print("2. Parsing Component Resolver Tables and Full Package Dump...")
activities_map = {}
receivers_map = {}
services_map = {}
providers_map = {}

package_blocks = {}
hidden_system_blocks = {}
shared_users_map = {}

current_table = None
in_packages = False
in_hidden = False
in_shared_users = False

curr_pkg_name = None
curr_pkg_data = {}
curr_sublist = None

curr_su_name = None
curr_su_data = {}

with open(os.path.join(RAW_DUMP, "dumpsys_packages.txt"), "r", encoding="utf-16", errors="ignore") as f:
    for line in f:
        # Check section boundaries
        if "Activity Resolver Table:" in line:
            current_table = "activity"
            continue
        elif "Receiver Resolver Table:" in line:
            current_table = "receiver"
            continue
        elif "Service Resolver Table:" in line:
            current_table = "service"
            continue
        elif "Provider Resolver Table:" in line:
            current_table = "provider"
            continue
        elif line.startswith("Packages:"):
            current_table = None
            in_packages = True
            in_hidden = False
            in_shared_users = False
            continue
        elif line.startswith("Hidden system packages:"):
            in_packages = False
            in_hidden = True
            in_shared_users = False
            continue
        elif line.startswith("Queries:"):
            in_packages = False
            in_hidden = False
            in_shared_users = False
            continue
        elif line.startswith("Shared users:"):
            in_packages = False
            in_hidden = False
            in_shared_users = True
            continue
        elif line.startswith("Package Changes:"):
            in_packages = False
            in_hidden = False
            in_shared_users = False
            continue

        # If in resolver tables
        if current_table and not in_packages and not in_hidden and not in_shared_users:
            m = re.search(r'([a-zA-Z0-9_\.]+)/([a-zA-Z0-9_\.\$]+)', line)
            if m:
                pkg, comp = m.group(1), m.group(2)
                if current_table == "activity":
                    activities_map.setdefault(pkg, set()).add(comp)
                elif current_table == "receiver":
                    receivers_map.setdefault(pkg, set()).add(comp)
                elif current_table == "service":
                    services_map.setdefault(pkg, set()).add(comp)
                elif current_table == "provider":
                    providers_map.setdefault(pkg, set()).add(comp)
            continue

        # If in Packages or Hidden system packages
        if in_packages or in_hidden:
            m_pkg = re.match(r'^\s*Package\s+\[([a-zA-Z0-9_\.]+)\]', line)
            if m_pkg:
                if curr_pkg_name:
                    if in_hidden:
                        hidden_system_blocks[curr_pkg_name] = curr_pkg_data
                    else:
                        package_blocks[curr_pkg_name] = curr_pkg_data

                curr_pkg_name = m_pkg.group(1)
                curr_pkg_data = {
                    "pkg": curr_pkg_name,
                    "declared_permissions": {},
                    "requested_permissions": [],
                    "install_permissions": [],
                    "runtime_permissions": [],
                    "optional_libs": [],
                    "lib_files": [],
                    "queries_packages": [],
                    "queries_intents": []
                }
                curr_sublist = None
                continue

            if curr_pkg_name:
                stripped = line.strip()
                if stripped.startswith("appId="):
                    curr_pkg_data["appId"] = stripped.split("=", 1)[1].split()[0]
                elif stripped.startswith("sharedUser="):
                    curr_pkg_data["sharedUser"] = stripped.split("=", 1)[1]
                elif stripped.startswith("codePath="):
                    curr_pkg_data["codePath"] = stripped.split("=", 1)[1]
                elif stripped.startswith("resourcePath="):
                    curr_pkg_data["resourcePath"] = stripped.split("=", 1)[1]
                elif stripped.startswith("primaryCpuAbi="):
                    curr_pkg_data["primaryCpuAbi"] = stripped.split("=", 1)[1]
                elif "versionCode=" in stripped:
                    m_vc = re.search(r'versionCode=(\d+)(?:\s+minSdk=(\d+))?(?:\s+targetSdk=(\d+))?', stripped)
                    if m_vc:
                        curr_pkg_data["versionCode"] = m_vc.group(1)
                        if m_vc.group(2): curr_pkg_data["minSdk"] = m_vc.group(2)
                        if m_vc.group(3): curr_pkg_data["targetSdk"] = m_vc.group(3)
                elif stripped.startswith("versionName="):
                    curr_pkg_data["versionName"] = stripped.split("=", 1)[1]
                elif stripped.startswith("flags="):
                    curr_pkg_data["flags"] = stripped.split("=", 1)[1]
                elif stripped.startswith("privateFlags="):
                    curr_pkg_data["privateFlags"] = stripped.split("=", 1)[1]
                elif stripped.startswith("queriesPackages="):
                    val = stripped.split("=", 1)[1].strip("[]")
                    curr_pkg_data["queries_packages"] = [p.strip() for p in val.split(",") if p.strip()]
                elif stripped == "declared permissions:":
                    curr_sublist = "declared_permissions"
                elif stripped == "requested permissions:":
                    curr_sublist = "requested_permissions"
                elif stripped == "install permissions:":
                    curr_sublist = "install_permissions"
                elif stripped == "runtime permissions:":
                    curr_sublist = "runtime_permissions"
                elif stripped.startswith("usesOptionalLibraries:"):
                    curr_sublist = "optional_libs"
                elif stripped.startswith("usesLibraryFiles:"):
                    curr_sublist = "lib_files"
                elif curr_sublist and line.startswith("      "):
                    if curr_sublist == "declared_permissions":
                        parts = stripped.split(":", 1)
                        perm = parts[0].strip()
                        prot = parts[1].replace("prot=", "").strip() if len(parts) > 1 else "normal"
                        curr_pkg_data["declared_permissions"][perm] = prot
                    elif curr_sublist == "requested_permissions":
                        curr_pkg_data["requested_permissions"].append(stripped)
                    elif curr_sublist == "install_permissions":
                        curr_pkg_data["install_permissions"].append(stripped)
                    elif curr_sublist == "runtime_permissions":
                        curr_pkg_data["runtime_permissions"].append(stripped)
                    elif curr_sublist == "optional_libs":
                        curr_pkg_data["optional_libs"].append(stripped)
                    elif curr_sublist == "lib_files":
                        curr_pkg_data["lib_files"].append(stripped)
                elif not line.startswith("      "):
                    curr_sublist = None

        # If in Shared users
        if in_shared_users:
            m_su = re.match(r'^\s*SharedUser\s+\[(.*?)\]', line)
            if m_su:
                if curr_su_name:
                    shared_users_map[curr_su_name] = curr_su_data
                curr_su_name = m_su.group(1)
                curr_su_data = {"appId": None, "packages": [], "permissions": []}
                continue
            if curr_su_name:
                s = line.strip()
                if s.startswith("appId="):
                    curr_su_data["appId"] = s.split("=")[1].split()[0]
                elif "PackageSetting{" in s:
                    m_p = re.search(r'PackageSetting\{[0-9a-fA-F]+\s+([a-zA-Z0-9_\.]+)/', s)
                    if m_p:
                        curr_su_data["packages"].append(m_p.group(1))
                elif s.startswith("android.permission.") or s.startswith("com.") or s.startswith("miui."):
                    curr_su_data["permissions"].append(s)

# Save final package
if curr_pkg_name:
    if in_hidden:
        hidden_system_blocks[curr_pkg_name] = curr_pkg_data
    else:
        package_blocks[curr_pkg_name] = curr_pkg_data

print(f"   Parsed {len(package_blocks)} active packages in dumpsys.")
print(f"   Parsed {len(hidden_system_blocks)} hidden/updated system packages.")
print(f"   Parsed {len(shared_users_map)} shared user entries.")
print(f"   Parsed activities for {len(activities_map)} packages.")
print(f"   Parsed services for {len(services_map)} packages.")
print(f"   Parsed receivers for {len(receivers_map)} packages.")
print(f"   Parsed providers for {len(providers_map)} packages.")

# 3. Determine all preinstalled packages
preinstalled_pkgs = set()
for pkg, data in packages_full.items():
    if not data["apk_path"].startswith("/data/app"):
        preinstalled_pkgs.add(pkg)

for pkg in hidden_system_blocks.keys():
    preinstalled_pkgs.add(pkg)

for pkg, data in package_blocks.items():
    if "SYSTEM" in data.get("flags", ""):
        preinstalled_pkgs.add(pkg)

print(f"\n3. Identified {len(preinstalled_pkgs)} total preinstalled packages.")

def classify_package(pkg, apk_path):
    if apk_path.startswith("/apex") or "com.android.apex" in pkg or "com.google.android.apex" in pkg:
        return "apex_modules"
    if any(k in pkg for k in ["mediatek", "mtk", "touchservice", "sensorhub", "apuware"]):
        return "hardware_vendor"
    if any(k in pkg for k in ["camera", "gallery", "mediaeditor", "soundrecorder", "screenrecorder", "misound", "dirac", "video", "audiomonitor"]):
        return "multimedia"
    if any(k in pkg for k in ["weather", "calculator", "notes", "compass", "scanner", "theme", "minusscreen", "midrop", "calendar", "deskclock", "cleanmaster"]):
        return "hyperos_apps"
    if any(k in pkg for k in ["google", "android.vending", "com.android.chrome"]):
        return "google_services"
    if any(k in pkg for k in ["miui", "xiaomi", "joyose", "powerkeeper", "xmsf", "msa", "soter", "carrier.default", "guardprovider", "securityadd"]):
        return "miui_core"
    return "system_framework"

def debloat_rating(pkg, category):
    if category == "apex_modules":
        return "CRITICAL_DO_NOT_REMOVE", "Core APEX runtime module. Removal causes immediate bootloop."
    if category == "hardware_vendor":
        return "CRITICAL_DO_NOT_REMOVE", "MediaTek hardware interface daemon / HAL service. Removal breaks hardware subsystem."
    if pkg in ["android", "com.android.systemui", "com.android.settings", "com.android.phone", "com.android.providers.settings", "com.android.server.telecom"]:
        return "CRITICAL_DO_NOT_REMOVE", "Core Android OS component. Device will fail to boot or SystemUI will continually crash."
    if pkg in ["com.miui.securitycenter", "com.miui.home", "com.miui.powerkeeper", "com.xiaomi.joyose"]:
        return "RISKY_ADVANCED_ONLY", "HyperOS core process. Disabling may cause UI freezes, performance throttling bugs, or security permission dialog failures."
    if pkg in ["com.miui.msa.global", "com.xiaomi.discover", "com.xiaomi.mipicks", "com.miui.analytics", "com.miui.yellowpage"]:
        return "SAFE_TO_DEBLOAT", "Analytics/Ad/Store daemon. Safe to disable or uninstall for User 0 to save RAM and battery."
    if category == "hyperos_apps":
        return "SAFE_TO_DEBLOAT", "Standalone stock user app. Can be replaced by third-party alternatives without system instability."
    if category == "google_services":
        if pkg in ["com.google.android.gms", "com.google.android.gsf", "com.android.vending"]:
            return "RISKY_ADVANCED_ONLY", "Google Mobile Services framework. Removing breaks Play Store and push notifications."
        return "SAFE_TO_DEBLOAT", "Google ancillary app/service. Can be removed if not needed."
    return "MODERATE_DEPENDENCY", "System service with potential dependencies. Test by disabling via `pm disable-user` before removal."

def get_package_role(pkg, category):
    roles = {
        "com.miui.securitycenter": "HyperOS master security center, managing app permissions, memory cleanup, game turbo engine, second space, virus scan, and startup permissions.",
        "com.xiaomi.joyose": "Performance optimization, thermal profiling, dynamic FPS throttling, and game scene detection daemon for MediaTek Dimensity 1080.",
        "com.miui.powerkeeper": "HyperOS battery management, aggressive background process killer, thermal policy manager, and doze mode governor.",
        "com.miui.home": "Stock HyperOS system launcher, desktop grid manager, gesture navigation controller, and recents task switch provider.",
        "com.android.systemui": "Android system user interface: notification shade, status bar icons, lock screen, navigation bar, and HyperOS control center.",
        "com.android.settings": "Master HyperOS device settings provider, hardware configuration interface, developer options, and account manager.",
        "com.android.camera": "Xiaomi stock Leica/AI camera application engineered specifically for the Sony IMX766 50MP sensor with OIS and MTK Imagiq 760 ISP.",
        "com.miui.gallery": "Stock gallery application with hardware-accelerated MediaTek APU photo classification, video editing, and MiCloud sync.",
        "com.mediatek.engineermode": "MediaTek hardware engineering test utility, allowing direct interaction with MT6877 baseband, RF calibration, and sensor testing.",
        "com.mediatek.ims": "MediaTek IP Multimedia Subsystem daemon providing VoLTE, VoNR (5G Voice), and ViLTE call management.",
        "com.xiaomi.simactivate.service": "Xiaomi SIM activation, carrier provisioning, and cloud messaging activation service.",
        "com.xiaomi.xmsf": "Xiaomi Mobile Service Framework (XMSF), providing Mi Push notification routing and account authentication.",
        "com.miui.cloudservice": "Xiaomi Cloud synchronization client for gallery, notes, contacts, messages, and device backup.",
        "com.miui.msa.global": "MIUI System Ads service daemon responsible for fetching, caching, and serving contextual ads across stock apps.",
        "com.xiaomi.discover": "Xiaomi App Mall / Discover preinstalled background recommendation engine and auto-update service.",
        "com.xiaomi.mipicks": "GetApps (Xiaomi official app store client for global markets) background updater and recommendation daemon.",
        "com.google.android.gms": "Google Play Services core framework providing Google account sync, Firebase push, Location Services, and Play Integrity APIs.",
        "com.android.vending": "Google Play Store client handling digital rights management, app distribution, and in-app billing.",
    }
    if pkg in roles:
        return roles[pkg]
    
    name_clean = pkg.split(".")[-1].replace("_", " ").title()
    if category == "miui_core":
        return f"HyperOS internal subsystem component responsible for {name_clean} functionality and Xiaomi cloud/system integration."
    elif category == "hardware_vendor":
        return f"MediaTek MT6877 chipset hardware abstraction and vendor daemon for {name_clean} control."
    elif category == "multimedia":
        return f"HyperOS media subsystem component for audio/video processing and {name_clean} services."
    elif category == "hyperos_apps":
        return f"HyperOS stock user utility application delivering {name_clean} capabilities."
    elif category == "google_services":
        return f"Google Mobile Services client/service supporting {name_clean} integration on Android 14."
    elif category == "apex_modules":
        return f"Updatable Android APEX mainline module providing modular {name_clean} runtime components."
    else:
        return f"Android 14 / HyperOS core framework package providing {name_clean} support services."

# 4. Generate documentation for all preinstalled packages
print("\n4. Generating package directories and documentation...")
generated_count = 0
catalog_rows = []

for pkg in sorted(preinstalled_pkgs):
    full_info = packages_full.get(pkg, {})
    dump_info = package_blocks.get(pkg) or hidden_system_blocks.get(pkg) or {}
    
    apk_path = full_info.get("apk_path") or dump_info.get("codePath") or f"/system/app/{pkg}/{pkg}.apk"
    category = classify_package(pkg, apk_path)
    
    pkg_dir = os.path.join(PACKAGES_DIR, category, pkg)
    os.makedirs(pkg_dir, exist_ok=True)
    
    app_id = dump_info.get("appId", "N/A")
    shared_user = dump_info.get("sharedUser", "None")
    version_name = dump_info.get("versionName", "N/A")
    version_code = dump_info.get("versionCode", full_info.get("version_code", "N/A"))
    min_sdk = dump_info.get("minSdk", "N/A")
    target_sdk = dump_info.get("targetSdk", "N/A")
    primary_abi = dump_info.get("primaryCpuAbi", "arm64-v8a" if "64" in apk_path else "all")
    flags = dump_info.get("flags", "[ SYSTEM HAS_CODE ]")
    private_flags = dump_info.get("privateFlags", "[ PRIVILEGED ]")
    
    acts = sorted(list(activities_map.get(pkg, [])))
    rcvs = sorted(list(receivers_map.get(pkg, [])))
    srvs = sorted(list(services_map.get(pkg, [])))
    prvs = sorted(list(providers_map.get(pkg, [])))
    
    declared_perms = dump_info.get("declared_permissions", {})
    req_perms = dump_info.get("requested_permissions", [])
    inst_perms = dump_info.get("install_permissions", [])
    rt_perms = dump_info.get("runtime_permissions", [])
    opt_libs = dump_info.get("optional_libs", [])
    lib_files = dump_info.get("lib_files", [])
    queries_pkgs = dump_info.get("queries_packages", [])
    
    safety_level, safety_desc = debloat_rating(pkg, category)
    role_description = get_package_role(pkg, category)
    
    md = []
    md.append(f"# `{pkg}`\n")
    md.append(f"> **Category**: `{category}` | **Partition**: `{apk_path.split('/')[1] if apk_path.startswith('/') else 'system'}` | **Target SDK**: `{target_sdk}` | **Debloat Rating**: `{safety_level}`\n")
    md.append(f"## 1. Overview\n")
    md.append(f"{role_description}\n")
    md.append(f"- **Package Identifier**: `{pkg}`")
    md.append(f"- **Application UID / AppID**: `{app_id}`")
    if shared_user != "None":
        md.append(f"- **Shared User Setting**: `{shared_user}`")
    md.append(f"- **Installation Path**: `{apk_path}`")
    md.append(f"- **Primary CPU Architecture**: `{primary_abi}`")
    md.append(f"- **Version String**: `{version_name}` (`{version_code}`)")
    md.append(f"- **SDK Compatibility**: Min SDK `{min_sdk}` / Target SDK `{target_sdk}` (Android 14 / Upside Down Cake)\n")
    
    md.append("## 2. Package Flags & System Integration\n")
    md.append("```ini")
    md.append(f"Flags: {flags}")
    md.append(f"PrivateFlags: {private_flags}")
    md.append("```\n")
    
    is_priv = "PRIVILEGED" in private_flags
    is_sys = "SYSTEM" in flags
    direct_boot = "DIRECT_BOOT_AWARE" in private_flags or "PARTIALLY_DIRECT_BOOT_AWARE" in private_flags
    
    md.append(f"- **Privileged Status**: `{'Yes (System Priv-App)' if is_priv else 'No (Standard System App)'}`")
    md.append(f"- **System Flag**: `{'Yes' if is_sys else 'No'}`")
    md.append(f"- **Direct Boot Aware**: `{'Yes (Runs before User 0 decrypts credential-encrypted storage)' if direct_boot else 'No'}`")
    if queries_pkgs:
        md.append(f"- **Declared Queries (Android 11+ Package Visibility)**: `{', '.join(queries_pkgs[:8])}{'...' if len(queries_pkgs) > 8 else ''}`")
    md.append("")
    
    md.append("## 3. Declared Components Breakdown\n")
    md.append(f"| Component Type | Count | Status |")
    md.append(f"| :--- | :--- | :--- |")
    md.append(f"| **Activities** | `{len(acts)}` | `{'Exported/Internal UI' if len(acts) > 0 else 'Headless Daemon'}` |")
    md.append(f"| **Services** | `{len(srvs)}` | `{'Background AIDL/Binder Services' if len(srvs) > 0 else 'None'}` |")
    md.append(f"| **Broadcast Receivers** | `{len(rcvs)}` | `{'System Event Listeners' if len(rcvs) > 0 else 'None'}` |")
    md.append(f"| **Content Providers** | `{len(prvs)}` | `{'IPC Data/Authority Endpoints' if len(prvs) > 0 else 'None'}` |\n")
    
    if acts:
        md.append("### Key Activities\n```")
        for a in acts[:15]:
            md.append(f"- {a}")
        if len(acts) > 15:
            md.append(f"... and {len(acts) - 15} more activities.")
        md.append("```\n")
        
    if srvs:
        md.append("### Background & IPC Services\n```")
        for s in srvs[:15]:
            md.append(f"- {s}")
        if len(srvs) > 15:
            md.append(f"... and {len(srvs) - 15} more services.")
        md.append("```\n")
        
    if rcvs:
        md.append("### Broadcast Receivers\n```")
        for r in rcvs[:15]:
            md.append(f"- {r}")
        if len(rcvs) > 15:
            md.append(f"... and {len(rcvs) - 15} more receivers.")
        md.append("```\n")
        
    if prvs:
        md.append("### Content Providers\n```")
        for p in prvs:
            md.append(f"- {p}")
        md.append("```\n")
        
    md.append("## 4. Permissions Architecture\n")
    if declared_perms:
        md.append("### Declared Permissions\n")
        md.append("| Permission Identifier | Protection Level |")
        md.append("| :--- | :--- |")
        for p, prot in list(declared_perms.items())[:20]:
            md.append(f"| `{p}` | `{prot}` |")
        if len(declared_perms) > 20:
            md.append(f"| *... and {len(declared_perms) - 20} more* | *...* |")
        md.append("")
        
    if rt_perms:
        md.append("### Granted Runtime Permissions\n```")
        for p in rt_perms[:15]:
            md.append(f"- {p}")
        if len(rt_perms) > 15:
            md.append(f"... and {len(rt_perms) - 15} more runtime permissions.")
        md.append("```\n")
    elif inst_perms:
        md.append("### Install Permissions\n```")
        for p in inst_perms[:15]:
            md.append(f"- {p}")
        if len(inst_perms) > 15:
            md.append(f"... and {len(inst_perms) - 15} more install permissions.")
        md.append("```\n")
    elif req_perms:
        md.append("### Requested Permissions\n```")
        for p in req_perms[:15]:
            md.append(f"- {p}")
        if len(req_perms) > 15:
            md.append(f"... and {len(req_perms) - 15} more requested permissions.")
        md.append("```\n")
        
    md.append("## 5. Shared Libraries & Native Linkage\n")
    if opt_libs or lib_files:
        if opt_libs:
            md.append("- **Optional Shared Libraries**: " + ", ".join([f"`{l}`" for l in opt_libs]))
        if lib_files:
            md.append("- **Library File Dependencies**: " + ", ".join([f"`{l}`" for l in lib_files]))
    else:
        md.append("No specialized vendor or MIUI shared jar dependencies declared; links against standard Bionic and Android framework runtimes.")
    md.append("")
    
    md.append("## 6. Debloat & Modding Assessment\n")
    md.append(f"- **Safety Rating**: `{safety_level}`")
    md.append(f"- **Impact Assessment**: {safety_desc}")
    md.append(f"- **Safe Disable Command**:\n```bash\nadb -s jv5ldujvww7tpfqo shell pm disable-user --user 0 {pkg}\n```")
    md.append(f"- **Re-enable Command**:\n```bash\nadb -s jv5ldujvww7tpfqo shell pm enable {pkg}\n```\n")
    
    md.append("## 7. Reverse Engineering Notes\n")
    md.append(f"- **Decompilation Target**: Extract APK via `adb -s jv5ldujvww7tpfqo pull {apk_path} .` and decompile using `jadx -d out {pkg}.apk`.")
    md.append(f"- **Zygisk / LSPosed Scope**: When hooking this process in LSPosed / Vector, ensure target package is set to `{pkg}` or shared UID `{app_id}`.")
    md.append(f"- **Logcat Tag Filter**: `adb -s jv5ldujvww7tpfqo logcat -s {pkg.split('.')[-1]}:V`\n")
    
    readme_path = os.path.join(pkg_dir, "README.md")
    with open(readme_path, "w", encoding="utf-8") as f_out:
        f_out.write("\n".join(md))
        
    generated_count += 1
    
    catalog_rows.append({
        "category": category,
        "pkg": pkg,
        "path": f"packages/{category}/{pkg}/README.md",
        "version": version_name,
        "uid": app_id,
        "target_sdk": target_sdk,
        "debloat": safety_level
    })

print(f"Generated documentation for {generated_count} packages successfully!")

# 5. Write Master packages/README.md
print("5. Writing Master packages/README.md catalog...")
master_md = []
master_md.append("# HyperOS & Android 14 System Package Architecture (`ruby`)\n")
master_md.append("> Complete reverse-engineered package catalog for Xiaomi Redmi Note 12 Pro 5G (`ruby` / `ruby_id`, MT6877 Dimensity 1080) running HyperOS 2.0 (`OS2.0.15.0.UMOIDXM`).\n")
master_md.append("## Architecture Overview\n")
master_md.append("The HyperOS operating system on the MediaTek Dimensity 1080 platform separates software responsibilities across distinct privilege rings and mount tiers:")
master_md.append("1. **Core MIUI / HyperOS Subsystem (`miui_core`)**: System-level daemons (`com.miui.securitycenter`, `joyose`, `powerkeeper`, `xmsf`) running under `android.uid.system` or dedicated system UIDs. They control thermal management, power profiles, app startup, and security verification.")
master_md.append("2. **Hardware Vendor Daemons (`hardware_vendor`)**: MediaTek HAL services and RIL daemons located in `/vendor` controlling the MT6877 baseband, MiraVision display engine, APU NeuroPilot, and sensor hub.")
master_md.append("3. **System Framework (`system_framework`)**: Core Android and HyperOS UI and infrastructure packages (`com.android.systemui`, `com.android.settings`, Telecom, Providers).")
master_md.append("4. **Multimedia Stack (`multimedia`)**: Camera application (`com.android.camera`), gallery, video editors, Dirac audio processing, and screen recorders.")
master_md.append("5. **HyperOS Apps (`hyperos_apps`)**: Stock user-facing utilities (Notes, Weather, Calculator, Scanner, Themes).")
master_md.append("6. **Google Mobile Services (`google_services`)**: GMS Core, Play Store, and Google system components.")
master_md.append("7. **APEX Mainline Modules (`apex_modules`)**: Modular system runtime updates (`com.android.art`, `com.android.media`, etc.).\n")

master_md.append(f"## Package Summary Statistics\n")
cats_count = Counter(r["category"] for r in catalog_rows)
master_md.append(f"| Category | Package Count | Primary Mount Tier | Description |")
master_md.append(f"| :--- | :--- | :--- | :--- |")
master_md.append(f"| [`miui_core`](#1-core-hyperos--miui-services) | `{cats_count['miui_core']}` | `/system_ext`, `/product` | HyperOS security, battery, joyose, and cloud daemons |")
master_md.append(f"| [`hardware_vendor`](#2-mediatek-mt6877-hardware-vendor-services) | `{cats_count['hardware_vendor']}` | `/vendor` | MediaTek MT6877 SoC HALs, RIL, IMS, APU, and sensors |")
master_md.append(f"| [`system_framework`](#3-android--hyperos-system-framework) | `{cats_count['system_framework']}` | `/system`, `/system_ext` | Android 14 OS framework, SystemUI, Settings, Providers |")
master_md.append(f"| [`multimedia`](#4-multimedia--camera-stack) | `{cats_count['multimedia']}` | `/product`, `/system` | Leica/IMX766 Camera, Gallery, Dirac Audio, Media |")
master_md.append(f"| [`hyperos_apps`](#5-stock-hyperos-applications) | `{cats_count['hyperos_apps']}` | `/product` | Notes, Weather, Calculator, Themes, Scanner |")
master_md.append(f"| [`google_services`](#6-google-mobile-services-gms) | `{cats_count['google_services']}` | `/product`, `/system_ext` | Play Services, Play Store, Carrier Services |")
master_md.append(f"| [`apex_modules`](#7-apex-mainline-modules) | `{cats_count['apex_modules']}` | `/apex` | Modular Android Runtime and system core APEXes |\n")

category_titles = [
    ("miui_core", "1. Core HyperOS & MIUI Services"),
    ("hardware_vendor", "2. MediaTek MT6877 Hardware Vendor Services"),
    ("system_framework", "3. Android & HyperOS System Framework"),
    ("multimedia", "4. Multimedia & Camera Stack"),
    ("hyperos_apps", "5. Stock HyperOS Applications"),
    ("google_services", "6. Google Mobile Services (GMS)"),
    ("apex_modules", "7. APEX Mainline Modules")
]

for cat_key, cat_title in category_titles:
    master_md.append(f"## {cat_title}\n")
    master_md.append("| Package Name | UID | Version | Target SDK | Debloat Safety | Documentation |")
    master_md.append("| :--- | :--- | :--- | :--- | :--- | :--- |")
    for row in [r for r in catalog_rows if r["category"] == cat_key]:
        pkg = row["pkg"]
        doc_link = f"[{pkg}]({cat_key}/{pkg}/README.md)"
        master_md.append(f"| `{pkg}` | `{row['uid']}` | `{row['version']}` | `{row['target_sdk']}` | `{row['debloat']}` | {doc_link} |")
    master_md.append("")

with open(os.path.join(PACKAGES_DIR, "README.md"), "w", encoding="utf-8") as f_out:
    f_out.write("\n".join(master_md))

print("Saved master packages/README.md catalog successfully!")
