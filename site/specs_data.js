window.RUBY_SPECS = {
  "device": {
    "name": "Redmi Note 12 Pro 5G",
    "codename": "ruby",
    "regionCodename": "ruby_id (Indonesia / Global)",
    "model": "22101316G",
    "boardPlatform": "mt6877",
    "soc": "MediaTek Dimensity 1080 (MT6877V/TTZA)",
    "osVersion": "HyperOS 2.0 (OS2.0.15.0.UMOIDXM)",
    "androidVersion": "14 (UpsideDownCake, API 34)",
    "securityPatch": "2026-08-01",
    "kernel": "Linux 5.10.209-android12-9-00002-g41c2c31046bb (GKI LTS)",
    "fingerprint": "Redmi/ruby_id/ruby:14/UP1A.231005.007/OS2.0.15.0.UMOIDXM:user/release-keys",
    "abi": "arm64-v8a, armeabi-v7a, armeabi",
    "serialTarget": "jv5ldujvww7tpfqo"
  },
  "soc": {
    "name": "MediaTek Dimensity 1080",
    "partNumber": "MT6877V/TTZA",
    "process": "TSMC 6nm N6 FinFET",
    "cores": [
      {
        "name": "2x Cortex-A78 (Big Cores)",
        "frequency": "2.60 GHz",
        "cache": "512KB L2 per core, 4MB shared L3"
      },
      {
        "name": "6x Cortex-A55 (LITTLE Cores)",
        "frequency": "2.00 GHz",
        "cache": "128KB L2 per core"
      }
    ],
    "governor": "Energy Aware Scheduling (EAS) with MediaTek CoreControl & TurboSched",
    "gpu": "ARM Mali-G68 MC4 (4 Execution Cores @ 950 MHz)",
    "gpuApis": "Vulkan 1.3, OpenGL ES 3.2, OpenCL 2.0, Android NNAPI 1.3",
    "npu": "MediaTek APU 550 (NeuroPilot Multi-Core AI Accelerator, INT8/INT16/FP16)",
    "isp": "MediaTek Imagiq 760 ISP (Tri-core 14-bit HDR, up to 200MP, Zero Shutter Lag)",
    "modem": "MediaTek M70 5G (Sub-6GHz SA/NSA, 2CC CA, up to 2.77 Gbps DL, Dual 5G VoNR)"
  },
  "hardwareTeardown": [
    {
      "id": "soc",
      "name": "MediaTek Dimensity 1080 SoC",
      "chip": "MT6877V/TTZA • TSMC 6nm N6 FinFET",
      "image": "site/assets/ruby_part_soc.jpg",
      "tag": "DIMENSITY 1080 OCTA-CORE SILICON DIE",
      "desc": "TSMC 6nm FinFET silicon packing 2x Cortex-A78 @ 2.60 GHz, 6x Cortex-A55 @ 2.00 GHz, and Mali-G68 MC4 GPU with MediaTek HyperEngine 3.0 and APU 550 NeuroPilot AI engine."
    },
    {
      "id": "camera",
      "name": "Sony IMX766 50MP OIS Camera Island",
      "chip": "Sony Exmor RS IMX766 (Sunny Optical) + OIS",
      "image": "site/assets/ruby_part_camera.jpg",
      "tag": "SONY IMX766 50MP OIS 6P LENS MODULE",
      "desc": "1/1.56\" large format sensor (1.0µm native / 2.0µm 4-in-1 Super Pixel) with hardware Optical Image Stabilization voice coils and 6P glass lens stack. Flanked by 8MP S5K4H7 ultrawide and 2MP OV02B10 macro."
    },
    {
      "id": "cooling",
      "name": "Ultra-Thin Copper Vapor Chamber",
      "chip": "Bionic Liquid Cooling System (0.35mm VC)",
      "image": "site/assets/ruby_part_battery.jpg",
      "tag": "COPPER VAPOR CHAMBER COOLING SYSTEM",
      "desc": "Expansive multi-layer copper vapor chamber with internal capillary micro-wick structure and graphite heat dissipation sheets covering 100% of the SoC and battery thermal footprint."
    },
    {
      "id": "power",
      "name": "5000 mAh Dual-Cell + 67W Turbo IC",
      "chip": "Dual-Charge Pump Architecture (cp_master / cp_slave)",
      "image": "site/assets/ruby_part_battery.jpg",
      "tag": "5000mAh BATTERY & 67W TURBO CHARGE PUMP",
      "desc": "Dual-cell MMT architecture supporting 67W fast charging (100% in 46 minutes) regulated by dual charge pump PMICs and 10-point temperature sensors for Battery Health 3.0."
    },
    {
      "id": "memory",
      "name": "6GB LPDDR4X + 4GB ZRAM",
      "chip": "Micron / Samsung LPDDR4X (Dual-Channel)",
      "image": "site/assets/ruby_part_soc.jpg",
      "tag": "DUAL-CHANNEL LPDDR4X 2133MHz DRAM",
      "desc": "Dual-channel 2133 MHz memory delivering 17.0 GB/s peak bandwidth. Backed by 4GB ZRAM utilizing high-throughput zstd compression."
    },
    {
      "id": "storage",
      "name": "128GB UFS 2.2 Storage & F2FS",
      "chip": "Kioxia / Samsung UFS 2.2 Dual-LUN",
      "image": "site/assets/ruby_part_soc.jpg",
      "tag": "128GB UFS 2.2 HIGH-SPEED NAND & F2FS",
      "desc": "Dual-channel UFS 2.2 flash with WriteBooster acceleration. /data is formatted as F2FS with inline encryption, optimized with swappiness=60 and min_free_kbytes=32MB."
    },
    {
      "id": "audio",
      "name": "Stereo Dual Speakers & Hi-Res DAC",
      "chip": "Goodix TFA9874 Smart PA + Dirac Sound HD",
      "image": "site/assets/ruby_clean_teardown.jpg",
      "tag": "STEREO LOUDSPEAKER CHAMBER & HI-RES DAC",
      "desc": "Symmetric dual acoustic speakers tuned by Dolby Atmos and Dirac Sound HD, supporting 24-bit/192kHz Hi-Res Audio and 3.5mm analog headphone jack."
    },
    {
      "id": "haptics",
      "name": "X-Axis Linear Vibration Motor",
      "chip": "RichTap AAC Resonant Actuator",
      "image": "site/assets/ruby_clean_teardown.jpg",
      "tag": "X-AXIS LINEAR RESONANT HAPTIC MOTOR",
      "desc": "High-transient resonant linear actuator delivering distinct tactile feedback profiles across HyperOS system interactions (sys.haptic.ignoreWhenCamera: true)."
    }
  ],
  "bootFlow": [
    {
      "step": 1,
      "stage": "BootROM",
      "cpu": "Cortex-A78 Core 0",
      "desc": "Hardcoded on-chip silicon BootROM validates Preloader cryptographic signature using fused OEM public key in eFuse."
    },
    {
      "step": 2,
      "stage": "Preloader",
      "cpu": "EL3 Secure World",
      "desc": "Loads from UFS LUN 0 (boot0). Initializes MT6877 DRAM controller, clocks, PMIC, and loads ATF BL31 and Little Kernel."
    },
    {
      "step": 3,
      "stage": "ARM Trusted Firmware (BL31)",
      "cpu": "EL3 Secure Monitor",
      "desc": "Sets up PSCI (Power State Coordination Interface), Trustonic TEE (Kinibi OS), and drops execution to EL2/EL1 Little Kernel."
    },
    {
      "step": 4,
      "stage": "Little Kernel (LK) Bootloader",
      "cpu": "EL2 Bootloader",
      "desc": "Initializes display panel driver, battery fuel gauge, reads fastboot keys, and initiates Android Verified Boot (AVB 2.0)."
    },
    {
      "step": 5,
      "stage": "AVB 2.0 & VBMeta Authentication",
      "cpu": "TEE / LK",
      "desc": "Verifies SHA-256 hash trees of boot, dtbo, and super images against vbmeta_a cryptographic root of trust."
    },
    {
      "step": 6,
      "stage": "Linux Kernel Initialization (GKI 5.10)",
      "cpu": "ARM64 EL1",
      "desc": "Kernel unpacks ramdisk, starts init process (PID 1), mounts sysfs/proc, and executes first-stage init."
    },
    {
      "step": 7,
      "stage": "Dynamic Super Assembly (dm-linear)",
      "cpu": "liblp / Device Mapper",
      "desc": "Parses metadata in /dev/block/by-name/super and instantiates dm-6 (system), dm-7 (vendor), dm-8 (system_ext), dm-9 (product)."
    },
    {
      "step": 8,
      "stage": "HyperOS OverlayFS Injection",
      "cpu": "vendor.mi_ext",
      "desc": "Mounts /mnt/vendor/mi_ext (dm-10) and /mnt/vendor/pangu over /product/app and /system/framework via kernel overlayfs."
    },
    {
      "step": 9,
      "stage": "Root & Hook Injection",
      "cpu": "Zygisk / Magisk",
      "desc": "Executes /data/adb/service.d/ scripts, applies hardware sysctl finetuning, and prepares Zygisk Next standalone injection."
    },
    {
      "step": 10,
      "stage": "Zygote64 & SystemServer",
      "cpu": "Java Framework",
      "desc": "Preloads classes/resources, launches system_server, injects miui-services.jar, and spawns SystemUI & MiuiHome."
    }
  ],
  "deadlockCaseStudy": {
    "title": "The F2FS Kernel Deadlock & Thread 9006 Root Cause",
    "description": "A deep forensic investigation into the screen freeze that occurred during background APK staging under high RAM pressure.",
    "victimThread": "Thread 9006 in system_server holding WindowManagerGlobalLock and Choreographer locks.",
    "kernelState": "Kernel 'D' state (uninterruptible sleep) blocking inside f2fs_fill_dentries and walk_component.",
    "culpritProcess": "installd invoking rmPackageDir on temporary staging directories for com.xiaomi.simactivate.service.",
    "aggravatingFactor": "Excessive swappiness=100 causing kswapd0 thrashing at 17% CPU under 98% memory saturation.",
    "permanentResolution": [
      "Adjusted vm.swappiness to 60 (eliminating page thrashing).",
      "Raised vm.min_free_kbytes to 32768 (preventing direct reclaim stalls).",
      "Lowered vm.vfs_cache_pressure to 70 (protecting VFS dentries and inodes).",
      "Tuned vm.dirty_background_ratio=5 and vm.dirty_ratio=15 for responsive writeback.",
      "Permanently disabled silent background auto-updaters: com.xiaomi.discover and com.xiaomi.mipicks.",
      "Enforced persistent boot application via Magisk service /data/adb/service.d/99-hardware-finetune.sh."
    ]
  }
};
