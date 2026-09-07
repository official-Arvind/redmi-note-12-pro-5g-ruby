import os, json, re

raw_dump_dir = r"C:\Users\Arvind\.gemini\antigravity\scratch\redmi_note_12_pro_5g_ruby\raw_dump"
repo_dir = r"C:\Users\Arvind\.gemini\antigravity\scratch\redmi_note_12_pro_5g_ruby"

packages_file = os.path.join(raw_dump_dir, "packages_full.txt")

with open(packages_file, "r", encoding="utf-8", errors="ignore") as f:
    lines = f.readlines()

packages = []
for line in lines:
    line = line.strip()
    if not line.startswith("package:"):
        continue
    # format: package:/system/priv-app/Settings/Settings.apk=com.android.settings versionCode:34
    m = re.match(r'package:(.*?)=(.*?)(?:\s+versionCode:(\d+))?$', line)
    if m:
        apk_path = m.group(1)
        pkg_name = m.group(2)
        version_code = m.group(3) or "0"
        
        # Categorize
        partition = "unknown"
        if apk_path.startswith("/system/priv-app") or apk_path.startswith("/system/app"):
            partition = "system"
        elif apk_path.startswith("/system_ext"):
            partition = "system_ext"
        elif apk_path.startswith("/product"):
            partition = "product"
        elif apk_path.startswith("/vendor"):
            partition = "vendor"
        elif apk_path.startswith("/data/app"):
            partition = "data"
        elif apk_path.startswith("/apex"):
            partition = "apex"

        category = "other"
        if any(k in pkg_name for k in ["miui.securitycenter", "powerkeeper", "joyose", "miui.home", "cloudservice", "backup", "xmsf", "simactivate", "daemon", "msa", "lbe"]):
            category = "miui_core"
        elif any(k in pkg_name for k in ["systemui", "settings", "keychain", "providers.settings", "telecom", "framework"]):
            category = "system_framework"
        elif any(k in pkg_name for k in ["camera", "gallery", "mediaeditor", "soundrecorder", "screenrecorder", "misound", "video"]):
            category = "multimedia"
        elif any(k in pkg_name for k in ["mediatek", "mtk", "touchservice", "sensor"]):
            category = "hardware_vendor"
        elif any(k in pkg_name for k in ["weather", "calculator", "notes", "compass", "scanner", "theme", "minusscreen"]):
            category = "hyperos_apps"
        
        packages.append({
            "package": pkg_name,
            "apk_path": apk_path,
            "version_code": version_code,
            "partition": partition,
            "category": category
        })

print(f"Parsed {len(packages)} packages successfully!")

# Write json manifest
manifest_path = os.path.join(repo_dir, "package_manifest.json")
with open(manifest_path, "w", encoding="utf-8") as f:
    json.dump(packages, f, indent=2)

print(f"Saved manifest to {manifest_path}")

# Print summary
cats = {}
for p in packages:
    cats[p["category"]] = cats.get(p["category"], 0) + 1
for c, count in cats.items():
    print(f"  {c}: {count} packages")
