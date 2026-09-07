# Xiaomi Redmi Note 12 Pro 5G (`ruby`) — Complete Reverse Engineering & Architecture Repository

[![Device](https://img.shields.io/badge/Device-Redmi%20Note%2012%20Pro%205G-red.svg)](https://www.mi.com)
[![Codename](https://img.shields.io/badge/Codename-ruby%20%7C%20ruby__id-blue.svg)]()
[![SoC](https://img.shields.io/badge/SoC-MediaTek%20Dimensity%201080%20(MT6877)-orange.svg)](https://www.mediatek.com)
[![OS](https://img.shields.io/badge/OS-HyperOS%202.0%20(Android%2014)-green.svg)]()
[![Architecture](https://img.shields.io/badge/Architecture-ARM64--v8a%20(EAS)-purple.svg)]()

A comprehensive, production-grade reverse engineering knowledge base, subsystem documentation, and device tree repository for the **Xiaomi Redmi Note 12 Pro 5G** (model `22101316G`, board platform `mt6877`).

All data, partition maps, package manifests, and HAL registries were extracted **non-destructively** directly from an active device running official Xiaomi HyperOS (`OS2.0.15.0.UMOIDXM`).

---

## 📑 Table of Contents
1. [Repository Structure](#-repository-structure)
2. [Hardware & Platform Architecture](#-hardware--platform-architecture)
3. [Storage & Partition Layout](#-storage--partition-layout)
4. [Boot Flow & AVB 2.0](#-boot-flow--avb-20)
5. [HyperOS Framework Internals](#-hyperos-framework-internals)
6. [Hardware Abstraction Layer (HAL)](#-hardware-abstraction-layer-hal)
7. [Preinstalled Packages & Subsystems](#-preinstalled-packages--subsystems)
8. [Root & Xposed Hook Architecture](#-root--xposed-hook-architecture)
9. [AOSP / LineageOS Device Tree](#-aosp--lineageos-device-tree)
10. [Forensic Case Study: The F2FS Deadlock Incident](#-forensic-case-study-the-f2fs-deadlock-incident)

---

## 📁 Repository Structure

```text
redmi_note_12_pro_5g_ruby/
├── README.md                           # Master documentation & technical overview
├── package_manifest.json               # Full catalog of 501 preinstalled packages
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
├── packages/                           # 341 Dedicated per-package reverse-engineered folders
│   ├── README.md                       # Master 341-package catalog & debloat analysis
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

## ⚖ Disclaimer
This repository is created exclusively for educational, development, and architectural research purposes. All reverse engineering procedures were conducted non-destructively on authorized test hardware.
