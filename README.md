# Xiaomi Redmi Note 12 Pro 5G (`ruby`) — Complete Reverse Engineering & Architecture Repository

[![Device](https://img.shields.io/badge/Device-Redmi%20Note%2012%20Pro%205G-red.svg)](https://www.mi.com)
[![Codename](https://img.shields.io/badge/Codename-ruby%20%7C%20ruby__id-blue.svg)]()
[![SoC](https://img.shields.io/badge/SoC-MediaTek%20Dimensity%201080%20(MT6877)-orange.svg)](https://www.mediatek.com)
[![OS](https://img.shields.io/badge/OS-HyperOS%202.0%20(Android%2014)-green.svg)]()
[![Architecture](https://img.shields.io/badge/Architecture-ARM64--v8a%20(EAS)-purple.svg)]()

A comprehensive, production-grade reverse engineering knowledge base, subsystem documentation, and device tree repository for the **Xiaomi Redmi Note 12 Pro 5G** (model `22101316G`, board platform `mt6877`).

All data, partition maps, package manifests, and HAL registries were extracted **non-destructively** directly from an active device running official Xiaomi HyperOS (`OS2.0.18.0.UMOIDXM`).

> 🌐 **Interactive Cyberpunk Showcase Website**: [https://official-arvind.github.io/redmi-note-12-pro-5g-ruby/](https://official-arvind.github.io/redmi-note-12-pro-5g-ruby/)  
> Features interactive 3D hardware teardown, live 365-package search, terminal emulator, bootflow timeline, and forensic deadlock autopsy.

---

## 📑 Table of Contents
1. [Interactive Showcase Website](#-interactive-showcase-website)
2. [Repository Structure](#-repository-structure)
3. [Hardware & Platform Architecture](#-hardware--platform-architecture)
4. [Storage & Partition Layout](#-storage--partition-layout)
5. [Boot Flow & AVB 2.0](#-boot-flow--avb-20)
6. [HyperOS Framework Internals](#-hyperos-framework-internals)
7. [Hardware Abstraction Layer (HAL)](#-hardware-abstraction-layer-hal)
8. [Preinstalled Packages & Subsystems](#-preinstalled-packages--subsystems)
9. [Root & Xposed Hook Architecture](#-root--xposed-hook-architecture)
10. [AOSP / LineageOS Device Tree](#-aosp--lineageos-device-tree)
11. [Forensic Case Study: The F2FS Deadlock Incident](#-forensic-case-study-the-f2fs-deadlock-incident)
12. [Reverse Engineering Breakthrough: 4K 60FPS Unlock](#-reverse-engineering-breakthrough-4k-60fps-unlock)

---

## 📁 Repository Structure

```text
redmi_note_12_pro_5g_ruby/
├── README.md                           # Master documentation & technical overview
├── package_manifest.json               # Full catalog of 365 preinstalled/system packages (511 total on device)
├── docs/
│   ├── architecture/
│   │   ├── hardware_specs.md           # Full Dimensity 1080 MT6877 & display/camera specs
│   │   └── boot_flow.md                # Complete boot chain from BootROM to SystemServer
│   ├── partitions/
│   │   └── partition_map.md            # UFS block layout, mount table, and dynamic super map
│   ├── hal/
│   │   └── hal_overview.md             # Audio, Camera MTK HAL3, HWC, Sensors, and RIL
│   ├── framework/
│   │   └── hyperos_internals.md        # miui-services, miui-framework, and custom IPC
│   └── security/
│       └── root_and_hooks.md           # Zygisk Next, Vector, and deadlock case study
├── packages/                           # 365 Dedicated per-package reverse-engineered folders
│   ├── README.md                       # Master 365-package catalog & debloat analysis
│   ├── miui_core/                      # 94 packages: SecurityCenter, Joyose, PowerKeeper, etc.
│   ├── hardware_vendor/                # 26 packages: MediaTek MT6877 EngineerMode, IMS, etc.
│   ├── system_framework/               # 117 packages: SystemUI, Settings, Providers, Telecom
│   ├── multimedia/                     # 7 packages: Leica IMX766 Camera, Gallery, Dirac Audio
│   ├── hyperos_apps/                   # 9 packages: Notes, Weather, Themes, Calculator
│   ├── google_services/                # 60 packages: Google Play Services, Play Store, GSF
│   └── apex_modules/                   # 28 packages: Android Runtime (ART), Media, Conscrypt
├── device_tree/                        # Complete LineageOS 21.0 / AOSP device tree
│   ├── BoardConfig.mk                  # Kernel, GKI, AVB & Dynamic Partition configuration
│   ├── device.mk                       # Device product makefile & HAL configs
│   ├── proprietary-files.txt           # 90KB vendor blobs manifest for ruby / rubyx
│   ├── manifest.xml                    # VINTF HAL AIDL / HIDL compatibility manifest
│   ├── rootdir/                        # Init scripts: init.mt6877.rc, fstab.mt6877, ueventd
│   ├── configs/                        # Audio policy, camera configs, media profiles
│   ├── sepolicy/                       # SELinux security policy declarations
│   └── overlay/                        # AOSP resource overlays & status bar geometry
├── dump/                               # 1,650 Real extracted firmware artifacts & dumps
│   ├── build_props/                    # 5 Partition build.prop files (system, vendor, product, system_ext, odm)
│   ├── fstab/                          # Mount points & encryption flags (fstab.mt6877, fstab.emmc)
│   ├── init_scripts/                   # 100+ MediaTek MT6877 platform & Xiaomi vendor service rc scripts
│   ├── sepolicy/                       # SELinux CIL policies (plat_sepolicy.cil, vendor_sepolicy.cil) & contexts
│   ├── media/                          # Hardware media codecs (media_codecs_c2.xml, media_profiles_V1_0.xml)
│   ├── wifi/                           # WPA supplicant configurations and Wi-Fi passpoint profiles
│   ├── hardware/                       # Camera models (54MB), thermal profiles, audio policies, VINTF
│   ├── permissions/                    # 114 System & vendor permission XMLs (privapp-permissions)
│   ├── sysconfig/                      # 32 System configuration XMLs
│   ├── core_apks/                      # Joyose & PowerKeeper APKs with extracted ruby profiles
│   └── decompiled/                     # Reverse-engineered Joyose Java sources (1,440 classes)
├── site/                               # Web showcase client assets (CSS, JS, 341-pkg JSON database)
├── *.html                              # Interactive portal pages (index, packages, dump, deadlock, etc.)
├── raw_dump/                           # Sanitized raw dumps (getprop, lshal, dumpsys 15MB, etc.)
└── scripts/                            # Extraction and parsing automation scripts
```

---

## ⚙ Hardware & Platform Architecture
- **SoC**: MediaTek Dimensity 1080 (`MT6877V/TTZA`), TSMC 6nm FinFET.
- **CPU**: 2x ARM Cortex-A78 @ 2.60 GHz + 6x ARM Cortex-A55 @ 2.00 GHz.
- **GPU**: ARM Mali-G68 MC4 (Vulkan 1.3, OpenGL ES 3.2).
- **RAM**: 6 GB / 8 GB LPDDR4X (Dual-channel, 2133 MHz).
- **Storage**: 128 GB / 256 GB UFS 2.2 (`/data` formatted as F2FS with inline encryption).
- **Display**: 6.67" 120Hz Flow AMOLED (1080x2400, 10-bit Dolby Vision / HDR10+).
- **Primary Camera**: 50 MP Sony IMX766 with Optical Image Stabilization (OIS).

*Read full specifications in [`docs/architecture/hardware_specs.md`](docs/architecture/hardware_specs.md).*

---

## 🗄 Storage & Partition Layout
- **Physical UFS LUNs**: `/dev/block/sda`, `/dev/block/sdb` (Boot LUNs), `/dev/block/sdc` (User LUN).
- **Dynamic Super Container**: 9.12 GB `/dev/block/by-name/super` mapped via Device Mapper:
  - `system_a` (`dm-6`), `vendor_a` (`dm-7`), `system_ext_a` (`dm-8`), `product_a` (`dm-9`).
- **Dynamic Overlays**: Xiaomi mounts `/mnt/vendor/mi_ext` (`dm-10`) via kernel `overlayfs` over `/product/app` and `/system/framework` to inject HyperOS customizations cleanly over base AOSP partitions.

*Read full storage documentation in [`docs/partitions/partition_map.md`](docs/partitions/partition_map.md).*

---

## 🚀 Boot Flow & Initialization
Traces the execution sequence from cold silicon power-on to user interface rendering:
1. **BootROM** (MediaTek on-chip silicon)
2. **Preloader** (`preloader_a/b` on UFS LUN 0) -> DRAM & UFS init
3. **Little Kernel (LK) & ATF BL31** -> EL3 to EL1 switch, TEE Gen-Z init
4. **AVB 2.0 Verification** (`vbmeta_a/b`) -> SHA256 image authentication
5. **Generic Kernel Image (GKI 5.10 LTS)** + MT6877 DTBO
6. **Init & Dynamic Super Partition Assembly** (`liblp` -> `dm-linear`)
7. **HyperOS OverlayFS Injection** (`mi_ext` & `pangu`)
8. **Root Execution** (`post-fs-data.d`, Zygisk Next standalone injection)
9. **Zygote64** -> `system_server` -> `SystemUI` & `MiuiHome`

*Read full boot flow documentation in [`docs/architecture/boot_flow.md`](docs/architecture/boot_flow.md).*

---

## 🧩 HyperOS Framework & Subsystems
- **`miui-services.jar`**: Injects `SecurityManagerService`, `MiuiPowerKeeperService`, and `JoyoseService` into `system_server`.
- **`Joyose` (`com.xiaomi.joyose`)**: Manages thermal governance and dynamic FPS throttling in coordination with MediaTek `fpsgo`.
- **`PowerKeeper` (`com.miui.powerkeeper`)**: Regulates refresh rate scaling and extreme background sleep modes.
- **`SecurityCenter` (`com.miui.securitycenter`)**: Controls app permissions, autostart, and Game Turbo floating overlay.

*Read full framework documentation in [`docs/framework/hyperos_internals.md`](docs/framework/hyperos_internals.md).*

---

## 🛡 Root, Xposed & Deadlock Forensic Case Study
This repository includes a documented real-world case study of an **F2FS kernel VFS deadlock** that caused a complete system display freeze on the active device:
- **Cause**: Concurrent execution of `installd.rmPackageDir` during a background system app update while an Xposed hook in `system_server` held `WindowManagerGlobalLock`.
- **Resolution**: Adjusting Linux VM parameters (`vm.swappiness=60`, `vm.min_free_kbytes=32768`, `vm.vfs_cache_pressure=70`) and disabling silent background updaters via an automated Magisk boot service (`/data/adb/service.d/99-hardware-finetune.sh`).

*Read the full case study and hook architecture in [`docs/security/root_and_hooks.md`](docs/security/root_and_hooks.md).*

---

## 🛠 AOSP & LineageOS 21.0 Device Tree
Complete production device tree for building AOSP / LineageOS 21 (Android 14) targeting the MediaTek Dimensity 1080:
- [`device_tree/BoardConfig.mk`](device_tree/BoardConfig.mk): Board architecture, GKI kernel parameters, AVB flags, and dynamic partition geometry.
- [`device_tree/device.mk`](device_tree/device.mk): Core device definitions, product packages, and telephony overlays.
- [`device_tree/proprietary-files.txt`](device_tree/proprietary-files.txt): 90 KB manifest of proprietary vendor blobs required from stock firmware.
- [`device_tree/manifest.xml`](device_tree/manifest.xml): VINTF AIDL & HIDL hardware interfaces manifest.
- [`device_tree/rootdir/`](device_tree/rootdir): Init configuration scripts (`init.mt6877.rc`, `fstab.mt6877`, `ueventd.mt6877.rc`).
- [`device_tree/configs/`](device_tree/configs): Audio policy configuration, media codecs, camera provider XMLs, GPS, and sensors.
- [`device_tree/sepolicy/`](device_tree/sepolicy): SELinux vendor type definitions and domain transitions.
- [`device_tree/overlay/`](device_tree/overlay): Framework and status bar display cut-out resource overlays.

---

## 📦 Firmware Dumps & Proprietary Blobs Vault
This repository provides developers with authentic, unmodified firmware configuration dumps extracted directly from active hardware:
- **Build Properties (`dump/build_props/`)**: [`system_build.prop`](dump/build_props/system_build.prop), [`vendor_build.prop`](dump/build_props/vendor_build.prop), [`product_build.prop`](dump/build_props/product_build.prop), [`system_ext_build.prop`](dump/build_props/system_ext_build.prop), [`odm_build.prop`](dump/build_props/odm_build.prop).
- **Storage Fstab (`dump/fstab/`)**: [`fstab.mt6877`](dump/fstab/fstab.mt6877), [`fstab.emmc`](dump/fstab/fstab.emmc), [`fstab.enableswap`](dump/fstab/fstab.enableswap).
- **SELinux Policies (`dump/sepolicy/`)**: Compiled CIL rules ([`plat_sepolicy.cil`](dump/sepolicy/system/plat_sepolicy.cil), [`vendor_sepolicy.cil`](dump/sepolicy/vendor/vendor_sepolicy.cil)), file contexts, and property contexts.
- **Hardware Init Scripts (`dump/init_scripts/`)**: MediaTek MT6877 platform init ([`init.mt6877.rc`](dump/init_scripts/hw/init.mt6877.rc)), thermal init ([`init.mi_thermald.rc`](dump/init_scripts/hw/init.mi_thermald.rc)), battery secret, and 50+ vendor service init scripts.
- **Media & Hardware Codecs (`dump/media/`)**: [`media_codecs_c2.xml`](dump/media/media_codecs_c2.xml), [`media_profiles_V1_0.xml`](dump/media/media_profiles_V1_0.xml), Dolby Audio profiles.
- **Camera Neural Models (`dump/hardware/camera/`)**: 54 MB neural depth models, Sony IMX766 bokeh params, and scene detection XMLs.
- **Thermal Profiles (`dump/hardware/thermal/`)**: Xiaomi thermal policies ([`thermal-normal.conf`](dump/hardware/thermal/thermal-normal.conf), [`thermal-gl-mgame.conf`](dump/hardware/thermal/thermal-gl-mgame.conf)) and Joyose ruby cloud profiles.
- **Decompiled Java Sources (`dump/decompiled/joyose/`)**: 1,440 reverse-engineered Java sources from Xiaomi's core thermal governor and gaming IPC (`IGamingPlus.java`, `ISmartGaming.java`).

*Explore all 1,650 dumped files interactively on the [Firmware Dump Explorer](https://official-arvind.github.io/redmi-note-12-pro-5g-ruby/dump.html).*

## ⚡ Reverse Engineering Breakthrough: 4K 60FPS Unlock

Stock MIUI / HyperOS firmware artificially caps `ruby` video recording to **4K @ 30 FPS** and **1080p @ 60 FPS**, despite the Dimensity 1080 VPU (`c2.mtk.hevc.encoder`) and Sony IMX766 sensor having native support for 4K 60FPS encoding up to 160 Mbps.

Through binary reverse engineering of `com.android.camera` (`ComponentConfigVideoQuality` & `ComponentConfigVideoSubFPS`) and MTK Camera HAL3 capabilities, we developed an Xposed runtime hook module and Magisk system overlay that completely unlocks 4K 60FPS in the stock camera application.

- 📖 **Full Research Report**: [`docs/hal/camera_4k60_reverse_engineering.md`](docs/hal/camera_4k60_reverse_engineering.md)
- 🚀 **Dedicated Module Repository**: [**official-Arvind/ruby-camera-4k60**](https://github.com/official-Arvind/ruby-camera-4k60)
- 📦 **Releases & Signed APKs**: [ruby-camera-4k60 v1.0.0](https://github.com/official-Arvind/ruby-camera-4k60/releases/tag/v1.0.0)

---

## ⚖ Disclaimer
This repository is created exclusively for educational, development, and architectural research purposes. All reverse engineering procedures were conducted non-destructively on authorized test hardware.


