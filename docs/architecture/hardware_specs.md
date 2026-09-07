# Hardware Architecture & Specifications — Redmi Note 12 Pro 5G (`ruby`)

## 1. Device Identification
- **Marketing Name**: Xiaomi Redmi Note 12 Pro 5G
- **Hardware Codename**: `ruby` / `ruby_id` / `rubypro`
- **Model Number**: `22101316G` (Global / Regional variants: `22101316C`, `22101316I`)
- **Board Platform**: `mt6877`
- **SoC Model**: `MT6877V/TTZA` (MediaTek Dimensity 1080)
- **Stock OS Version**: Xiaomi HyperOS 2.0 (`OS2.0.15.0.UMOIDXM`) on Android 14 (API 34, `UP1A.231005.007`)

---

## 2. Processor & CPU Subsystem
- **CPU Architecture**: ARMv8.2-A (64-bit)
- **Core Configuration**: Octa-Core (2 + 6 Big.LITTLE topology)
  - **Performance Cluster (Big)**: 2x ARM Cortex-A78 @ 2.60 GHz
    - L1 Data Cache: 64 KB per core
    - L1 Instruction Cache: 64 KB per core
    - L2 Cache: 512 KB per core
  - **Efficiency Cluster (LITTLE)**: 6x ARM Cortex-A55 @ 2.00 GHz
    - L1 Data Cache: 32 KB per core
    - L1 Instruction Cache: 32 KB per core
    - L2 Cache: 128 KB per core
  - **Shared L3 Cache**: 2 MB System Level Cache
- **Manufacturing Process**: TSMC 6nm FinFET (N6)
- **CPU Governors**: `schedutil` (kernel 5.10+ Energy-Aware Scheduler / EAS)
- **CPU Frequency Scaling**:
  - Big Cores (`cpu6`, `cpu7`): 850 MHz ~ 2600 MHz
  - Little Cores (`cpu0` - `cpu5`): 500 MHz ~ 2000 MHz

---

## 3. Graphics & Display Pipeline (GPU & DSI)
- **GPU**: ARM Mali-G68 MC4 (Valhall 2nd Generation Architecture)
  - Shader Cores: 4 Execution Engines
  - Peak Frequency: ~950 MHz
  - Graphics APIs: OpenGL ES 3.2, Vulkan 1.3, OpenCL 2.0 Full Profile
  - Memory Bandwidth: Up to 25.6 GB/s
- **Display Controller**: MediaTek MiraVision Engine (`vendor.mediatek.hardware.pq@2.2`)
  - **Panel**: 6.67-inch Flow AMOLED (OLED display with high-frequency PWM dimming)
  - **Resolution**: 1080 x 2400 pixels (FHD+, 20:9 aspect ratio, ~395 ppi)
  - **Refresh Rates**: Dynamic 30Hz / 60Hz / 90Hz / 120Hz (MIUI Touch & Display Booster)
  - **Color Depth**: 10-bit (1.07 billion colors), Dolby Vision, HDR10+, DCI-P3 wide color gamut
  - **Touch Sampling Rate**: Up to 240 Hz
  - **Hardware Composer (HWC)**: `android.hardware.graphics.composer@2.3-service`

---

## 4. Memory & Storage Subsystem
- **RAM**: 6 GB / 8 GB LPDDR4X (Dual-Channel, 2133 MHz / 4266 MT/s)
- **Storage**: 128 GB / 256 GB UFS 2.2
  - Write Booster & Host Performance Booster (HPB) support
  - Read Speeds: Up to 1000 MB/s sequential read
  - Write Speeds: Up to 500 MB/s sequential write
- **Filesystem Configuration**:
  - `/data` partition: **F2FS** (Flash-Friendly File System with inline encryption, checkpoint merge, adaptive discard)
  - Dynamic System Partitions: **ext4 / EROFS** read-only images inside a dynamic `super` partition
- **Swap / Virtual Memory**:
  - Android ZRAM: 4096 MB block device (`/dev/block/zram0`) using `lz4` compression algorithm
  - Xiaomi Memory Extension (`extm`): Kernel-level zram expansion up to 5 GB

---

## 5. Camera & Imaging Subsystem
- **ISP**: MediaTek Imagiq (Triple ISP with HDR-ISP architecture, up to 200MP sensor support)
- **Rear Camera Setup**:
  1. **Primary**: 50 MP Sony IMX766, 1/1.56" sensor size, 1.0 µm pixel size (2.0 µm 4-in-1 binning), f/1.88 aperture, Optical Image Stabilization (OIS), 6P lens.
  2. **Ultra-Wide**: 8 MP OmniVision OV08D10, 1/4" sensor, 1.12 µm, f/2.2 aperture, 119° Field of View.
  3. **Macro**: 2 MP GalaxyCore GC02M1, f/2.4 aperture.
- **Front Camera**: 16 MP OmniVision OV16A1Q, 1/3.06", f/2.45 aperture.
- **Camera HAL Architecture**:
  - MTK HAL3 architecture (`android.hardware.camera.provider@2.4-impl-mediatek`)
  - Proprietary algorithm libraries: Xiaomi AIS (Night mode, Super EIS, OIS control, MiuiCamera post-processing)

---

## 6. Connectivity, Sensors & Radio
- **Cellular / Modem**: MediaTek 5G UltraSave Sub-6GHz Dual SIM Dual Standby (DSDS)
  - Bands: SA / NSA 5G (n1, n3, n5, n8, n28a, n38, n40, n41, n77, n78)
  - 4G LTE: Bands 1, 3, 5, 8, 19, 34, 38, 39, 40, 41
  - Dual VoLTE, Dual VoNR, Carrier Aggregation (CA)
- **Wi-Fi & Bluetooth**:
  - Wi-Fi 6 (802.11ax), Wi-Fi 5 (802.11ac), 802.11a/b/g/n, 2.4GHz & 5GHz dual band, 2x2 MIMO
  - Bluetooth 5.2 (Supports SBC, AAC, LDAC, LHDC, aptX, aptX HD, aptX Adaptive)
- **GNSS / Location**: GPS (L1), GLONASS (G1), BDS (B1I+B1c), Galileo (E1), QZSS (L1)
- **Sensors**:
  - Side-mounted Capacitive Fingerprint Sensor (Goodix / FPC)
  - Optical In-display Proximity Sensor (Elliptic Labs virtual proximity sensor)
  - Ambient Light Sensor, Accelerometer, Gyroscope, Electronic Compass
  - Infrared (IR) Blaster

---

## 7. Power & Thermal Management
- **Battery**: 5,000 mAh (typ) Lithium-ion polymer
- **Charging IC**: MediaTek Pump Express 4.0 / USB Power Delivery 3.0 compatible (67W Turbo Charge)
- **Thermal Architecture**:
  - 12-layer graphite sheets + Vapor Chamber (VC) liquid cooling system (~2000 mm²)
  - MediaTek CorePilot & Xiaomi `com.xiaomi.joyose` intelligent thermal throttling daemon
