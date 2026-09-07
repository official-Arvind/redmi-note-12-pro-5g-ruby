# Boot Flow & Initialization Architecture — Redmi Note 12 Pro 5G (`ruby`)

## 1. Boot Stages Overview

```
+-------------------------------------------------------------+
| 1. BootROM (Primary ROM Boot inside MediaTek MT6877 SoC)     |
+-------------------------------------------------------------+
                              |
                              v
+-------------------------------------------------------------+
| 2. Preloader (Hardware init: DRAM LPDDR4X, UFS controller)  |
+-------------------------------------------------------------+
                              |
                              v
+-------------------------------------------------------------+
| 3. Little Kernel (LK / BL33) + ATF (BL31) + TEE (TrustZone)  |
+-------------------------------------------------------------+
                              |
                              v
+-------------------------------------------------------------+
| 4. Android Verified Boot 2.0 (AVB) & vbmeta signature check |
+-------------------------------------------------------------+
                              |
                              v
+-------------------------------------------------------------+
| 5. Linux Kernel (5.10.x GKI) + Device Tree Blob (DTBO)      |
+-------------------------------------------------------------+
                              |
                              v
+-------------------------------------------------------------+
| 6. First-Stage Init (Mounts /dev, /sys, loads dm-verity)    |
+-------------------------------------------------------------+
                              |
                              v
+-------------------------------------------------------------+
| 7. Second-Stage Init (Parses init.rc, mounts dynamic super) |
+-------------------------------------------------------------+
                              |
                              v
+-------------------------------------------------------------+
| 8. OverlayFS Mount Pipeline (Xiaomi mi_ext & pangu mounts)  |
+-------------------------------------------------------------+
                              |
                              v
+-------------------------------------------------------------+
| 9. Magisk / Root Init (post-fs-data, Magisk daemon, Zygisk) |
+-------------------------------------------------------------+
                              |
                              v
+-------------------------------------------------------------+
| 10. Zygote (app_process64) -> SystemServer -> HyperOS UI   |
+-------------------------------------------------------------+
```

---

## 2. Detailed Stage Breakdown

### Stage 1: BootROM
- Executed directly from hard-wired silicon ROM inside the MediaTek MT6877 processor on power-on.
- Verifies the hardware integrity and cryptographic signature of the `preloader` stored in UFS Boot LUN 0 (`/dev/block/sdb`).
- In case of boot failure or test-point shorting, drops into the MediaTek BROM (Download Mode) over USB for SP Flash Tool / MTK Client recovery.

### Stage 2: Preloader
- Partition: `preloader_a` / `preloader_b`
- Initializes the CPU clock pll, system power management IC (PMIC), and LPDDR4X memory controller.
- Initializes the UFS 2.2 storage controller and loads the second-stage bootloader into RAM.

### Stage 3: Little Kernel (LK / BL33), ATF (BL31), and TEE
- Partition: `lk_a` / `lk_b` and `gz_a` / `gz_b`
- **ARM Trusted Firmware (BL31)**: Switches processor from secure world to non-secure world (EL3 -> EL2/EL1).
- **MediaTek Gen-Z / Microtrust TEE**: Initializes hardware cryptographic engines, Keymaster, gatekeeper, and RPMB (Replay Protected Memory Block) storage.
- **Fastboot Mode**: If keys `Volume Down + Power` are pressed, LK holds execution in `fastbootd` mode.

### Stage 4: Android Verified Boot (AVB 2.0)
- Reads `vbmeta_a`, `vbmeta_system_a`, and `vbmeta_vendor_a`.
- Verifies hash descriptors and sha256 digests of `boot`, `dtbo`, and `super` partitions.
- Passes boot arguments (`androidboot.verifiedbootstate`, `androidboot.slot_suffix`) to the Linux kernel cmdline.

### Stage 5: Linux Kernel Initialization
- Partition: `boot_a` / `boot_b` (Generic Kernel Image / GKI Linux 5.10.x LTS)
- Applies Device Tree Blob Overlay (`dtbo_a`) to configure board-specific peripherals (display panel DSI, touch I2C, camera CSI, audio codecs).
- Initializes core subsystems: CPU EAS scheduler (`schedutil`), Memory management (ZRAM, slab, F2FS), MediaTek SoC power domains (`mtk_power`), and hardware watchdog drivers (`[hang_detect]`).

### Stage 6: First-Stage Init & Vendor Init
- Kernel executes `/system/bin/init` from the ramdisk.
- Mounts essential virtual filesystems: `tmpfs` on `/dev`, `sysfs` on `/sys`, `procfs` on `/proc`.
- Evaluates Device Mapper (`dm-verity`) tables and prepares access to the physical storage partitions.

### Stage 7: Second-Stage Init & Dynamic Partitions
- Executes Android `init` proper and loads `/system/etc/init/hw/init.rc` and vendor init scripts (`/vendor/etc/init/hw/init.mt6877.rc`).
- **liblp** maps the physical dynamic partition container `/dev/block/by-name/super` into virtual block devices:
  - `system_a` -> `/dev/block/dm-6`
  - `vendor_a` -> `/dev/block/dm-7`
  - `system_ext_a` -> `/dev/block/dm-8`
  - `product_a` -> `/dev/block/dm-9`
  - `mi_ext_a` -> `/dev/block/dm-10`

### Stage 8: Xiaomi HyperOS OverlayFS Injection
- HyperOS mounts `/mnt/vendor/mi_ext` (`dm-10`).
- Executes kernel overlay mounts stacking Xiaomi customizations over standard partitions:
  - `overlay on /product/app (lowerdir=/mnt/vendor/mi_ext/product/app/:/product/app)`
  - `overlay on /system/framework (lowerdir=/product/pangu/system/framework/:/system/framework)`
- Stacks `miui-framework.jar` and `miui-services.jar` into the system classpath.

### Stage 9: Magisk / KernelSU / APatch Hook Integration
- If rooted, the init process executes root scripts:
  - `post-fs-data.d`: Mounts Magisk modules, Zygisk Next standalone daemon (`zygisksu`), and Vector daemon (`vectord`).
  - `service.d`: Background services (including `99-hardware-finetune.sh` for sysctl memory tuning).

### Stage 10: Zygote & SystemServer Startup
- Init starts `zygote64` (`/system/bin/app_process64`).
- Zygote preloads Android framework classes and native libraries.
- If Zygisk / Vector is active, the zygote process is hooked to allow module injection.
- Zygote forks `system_server` (PID ~1800-2100).
- `system_server` initializes `PackageManagerService`, `ActivityManagerService`, `WindowManagerService`, and `SurfaceFlinger`.
- `SystemUI` (`com.android.systemui`) and `MiuiHome` (`com.miui.home`) start rendering the lockscreen and launcher.
