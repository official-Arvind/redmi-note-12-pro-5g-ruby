import os, re

props_file = r"C:\Users\Arvind\.gemini\antigravity\scratch\redmi_note_12_pro_5g_ruby\raw_dump\build_props.txt"
with open(props_file, "r", encoding="utf-8", errors="ignore") as f:
    text = f.read()

keys = [
    "ro.product.model", "ro.product.device", "ro.product.name",
    "ro.build.version.incremental", "ro.build.version.release", "ro.build.version.sdk",
    "ro.board.platform", "ro.soc.model", "ro.hardware", "ro.build.fingerprint",
    "ro.miui.ui.version.name", "ro.mi.os.version.name", "ro.vendor.mediatek.platform"
]

for k in keys:
    m = re.search(rf'\[{re.escape(k)}\]:\s*\[(.*?)\]', text)
    if m:
        print(f"{k} = {m.group(1)}")
