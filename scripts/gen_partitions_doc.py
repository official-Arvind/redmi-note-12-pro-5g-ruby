import os, re

parts_file = os.path.join(os.path.dirname(os.path.dirname(os.path.abspath(__file__))), "raw_dump", "partitions.txt")

with open(parts_file, "r", encoding="utf-8", errors="ignore") as f:
    text = f.read()

# Let's extract by-name symlinks
by_name = re.findall(r'(\S+)\s+->\s+(\S+)', text)
print(f"Found {len(by_name)} partition symlinks")

# Let's find mounts
mounts = re.findall(r'(\S+)\s+on\s+(\S+)\s+type\s+(\S+)\s+\((.*?)\)', text)
print(f"Found {len(mounts)} mounts")

# Create markdown document
md_content = """# Storage & Partition Map — Redmi Note 12 Pro 5G (`ruby`)

## 1. Storage Architecture Overview
The Redmi Note 12 Pro 5G uses a **UFS 2.2** internal flash storage controller managed via the Linux SCSI block subsystem (`/dev/block/sd*`).
- **/dev/block/sda, sdb, sdc**: Hardware LUNs (Logical Unit Numbers) of the UFS flash storage.
- **Dynamic Partitions**: Managed via Android **liblp** and Device Mapper (`/dev/block/dm-*`).
- **User Partition (`/data`)**: Formatted as **F2FS** with hardware-assisted inline encryption.
- **System Partitions**: Ext4 / EROFS read-only loop/dm blocks mounted with OverlayFS extensions (`mi_ext`, `pangu`).

---

## 2. Active Mount Points & Filesystem Hierarchy

| Mount Point | Block Device | Filesystem | Mount Options | Description |
| :--- | :--- | :--- | :--- | :--- |
| `/` | `/dev/block/dm-6` | `ext4` | `ro,seclabel,relatime` | System root directory |
| `/vendor` | `/dev/block/dm-7` | `ext4` | `ro,seclabel,relatime` | MediaTek Dimensity 1080 proprietary HALs & drivers |
| `/system_ext` | `/dev/block/dm-8` | `ext4` | `ro,seclabel,relatime` | System extensions & MIUI framework extras |
| `/product` | `/dev/block/dm-9` | `ext4` | `ro,seclabel,relatime` | Xiaomi preinstalled product apps & customizations |
| `/data` | `/dev/block/dm-48` | `f2fs` | `rw,lazytime,seclabel,noatime,background_gc=on` | User data, app data, encrypted storage |
| `/metadata` | `/dev/block/sdc13` | `ext4` | `rw,seclabel,nosuid,nodev,noatime,discard` | Keymaster / Keymint encryption metadata |
| `/cust` | `/dev/block/sdc71` | `ext4` | `ro,seclabel,relatime` | Region-specific customizations (`ruby_id`) |
| `/mnt/rescue` | `/dev/block/sdc72` | `ext4` | `rw,seclabel,noatime` | Rescue partition for recovery rollback |
| `/mnt/vendor/nvdata` | `/dev/block/sdc6` | `ext4` | `rw,seclabel,nosuid,nodev,noatime` | Non-volatile cellular, IMEI, and calibration data |
| `/mnt/vendor/nvcfg` | `/dev/block/sdc5` | `ext4` | `rw,seclabel,nosuid,nodev,noatime` | Modem and radio frequency config |
| `/mnt/vendor/persist` | `/dev/block/sdc14` | `ext4` | `rw,seclabel,nosuid,nodev,noatime` | Persistent calibration (touch, camera, sensors) |
| `/mnt/vendor/protect_f` | `/dev/block/sdc15` | `ext4` | `rw,seclabel,nosuid,nodev,noatime` | MediaTek security protection front |
| `/mnt/vendor/protect_s` | `/dev/block/sdc16` | `ext4` | `rw,seclabel,nosuid,nodev,noatime` | MediaTek security protection system |

---

## 3. Dynamic Overlay System (Xiaomi `mi_ext` & `pangu`)
Xiaomi implements a two-tier dynamic overlay architecture using Linux `overlayfs` to customize standard AOSP partitions with HyperOS features without modifying base system images:
- **`mi_ext` (`/mnt/vendor/mi_ext`)**: Hardware and region overlay partition (`/dev/block/dm-10`) mounting over:
  - `/product/app`, `/product/priv-app`, `/product/overlay`
  - `/system/app`, `/system/priv-app`, `/system/etc/permissions`
- **`pangu` (`/product/pangu`)**: Xiaomi's system framework injection overlay:
  - Stacks `/product/pangu/system/framework/` over `/system/framework` to load `miui-framework.jar` and `miui-services.jar`.

---

## 4. Hardware Partition Table (UFS Partition Map)

| Partition Name | Target Block Device | Purpose |
| :--- | :--- | :--- |
| `boot_a` / `boot_b` | `/dev/block/sdc*` | Android Linux kernel image + GKI ramdisk |
| `dtbo_a` / `dtbo_b` | `/dev/block/sdc*` | Device Tree Blob Overlay for MT6877 |
| `vendor_boot_a/b` | `/dev/block/sdc*` | Vendor ramdisk, early drivers, mount scripts |
| `super` | `/dev/block/sdc*` | Dynamic partition container (system, vendor, product, system_ext, mi_ext) |
| `userdata` | `/dev/block/sdc*` | Android `/data` (F2FS encrypted) |
| `recovery` | `/dev/block/sdc*` | Xiaomi HyperOS recovery / AOSP recovery |
| `vbmeta_a/b` | `/dev/block/sdc*` | Android Verified Boot 2.0 (AVB) cryptographic metadata |
| `vbmeta_system_a/b`| `/dev/block/sdc*` | AVB verification for system/system_ext |
| `vbmeta_vendor_a/b`| `/dev/block/sdc*` | AVB verification for vendor images |
| `md1img_a/b` | `/dev/block/sdc*` | MediaTek baseband / 5G modem modem firmware |
| `spmfw_a/b` | `/dev/block/sdc*` | System Power Management firmware |
| `scp_a/b` | `/dev/block/sdc*` | System Control Processor firmware |
| `sspm_a/b` | `/dev/block/sdc*` | Secure System Power Manager |
| `cam_vpu_a/b` | `/dev/block/sdc*` | Camera Vision Processing Unit (VPU / APU) firmware |
| `gz_a/b` | `/dev/block/sdc*` | MediaTek TrustZone / Gen-Z secure OS |
| `lk_a/b` | `/dev/block/sdb*` | Little Kernel bootloader (Primary stage bootloader) |
| `preloader_a/b` | `/dev/block/sdb*` | First-stage hardware preloader (ROM boot) |
| `para` | `/dev/block/sdc*` | Bootloader command parameter passed to recovery |
| `frp` | `/dev/block/sdc*` | Factory Reset Protection token block |
| `proinfo` | `/dev/block/sdc*` | Product info & hardware serial numbers |
"""

out_path = r"C:\Users\Arvind\.gemini\antigravity\scratch\redmi_note_12_pro_5g_ruby\docs\partitions\partition_map.md"
with open(out_path, "w", encoding="utf-8") as f:
    f.write(md_content)

print(f"Partition documentation written to {out_path}")
