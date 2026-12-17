# Redmi Note 12 Pro 5G (`ruby`) — Complete Documentation Index

## 📖 Architectural Guides
- [Hardware Specifications & SoC Architecture](docs/architecture/hardware_specs.md)
- [Boot Flow, AVB 2.0 & Initialization Stages](docs/architecture/boot_flow.md)
- [Storage Architecture & Partition Map](docs/partitions/partition_map.md)
- [Hardware Abstraction Layer (HAL) Overview](docs/hal/hal_overview.md)
- [HyperOS Framework Internals & miui-services](docs/framework/hyperos_internals.md)
- [Root Architecture, Xposed Hooks & F2FS Deadlock Case Study](docs/security/root_and_hooks.md)

---

## 📦 Package Deep Dives (341 Documented Subsystems)
> See the complete interactive index in **[`packages/README.md`](packages/README.md)** covering all 341 preinstalled packages.

### 1. Core MIUI / HyperOS Subsystem (`packages/miui_core/` — 94 packages)
- [`com.miui.securitycenter` — MIUI Security Center & Game Turbo](packages/miui_core/com.miui.securitycenter/README.md)
- [`com.miui.powerkeeper` — PowerKeeper Battery & Refresh Rate Governor](packages/miui_core/com.miui.powerkeeper/README.md)
- [`com.xiaomi.joyose` — Joyose Game Performance & Thermal Engine](packages/miui_core/com.xiaomi.joyose/README.md)
- [`com.miui.home` — HyperOS System Launcher & Gestures](packages/miui_core/com.miui.home/README.md)
- [`com.xiaomi.xmsf` — Xiaomi Mobile Services Framework & MiPush](packages/miui_core/com.xiaomi.xmsf/README.md)
- [`com.xiaomi.simactivate.service` — SIM Activation & Telephony Service](packages/miui_core/com.xiaomi.simactivate.service/README.md)
- [`com.miui.cloudservice` — Xiaomi Cloud Sync Engine](packages/miui_core/com.miui.cloudservice/README.md)
- [`com.miui.msa.global` — MIUI System Ads & Recommendation Daemon](packages/miui_core/com.miui.msa.global/README.md)

### 2. MediaTek Hardware & Vendor Services (`packages/hardware_vendor/` — 26 packages)
- [`com.mediatek.engineermode` — MediaTek RF Diagnostics & Band Lock](packages/hardware_vendor/com.mediatek.engineermode/README.md)
- [`com.mediatek.ims` — MediaTek VoLTE / VoWiFi IP Multimedia Subsystem](packages/hardware_vendor/com.mediatek.ims/README.md)
- [`com.mediatek.sensorhub.ui` — MT6877 Sensor Hub Calibration Interface](packages/hardware_vendor/com.mediatek.sensorhub.ui/README.md)

### 3. Android & HyperOS System Framework (`packages/system_framework/` — 117 packages)
- [`com.android.systemui` — HyperOS SystemUI, Status Bar & Control Center](packages/system_framework/com.android.systemui/README.md)
- [`com.android.settings` — System Settings & Developer Options](packages/system_framework/com.android.settings/README.md)
- [`com.android.providers.telephony` — Telephony & APN Database Provider](packages/system_framework/com.android.providers.telephony/README.md)
- [`com.android.server.telecom` — Android Telecom Framework Service](packages/system_framework/com.android.server.telecom/README.md)

### 4. Multimedia & Imaging Stack (`packages/multimedia/` — 7 packages)
- [`com.android.camera` — MiuiCamera (Sony IMX766 50MP OIS Pipeline)](packages/multimedia/com.android.camera/README.md)
- [`com.miui.gallery` — HyperOS Gallery & AI Vision APU Processing](packages/multimedia/com.miui.gallery/README.md)
- [`com.miui.mediaeditor` — HyperOS Image & Video Editing Subsystem](packages/multimedia/com.miui.mediaeditor/README.md)
- [`com.miui.screenrecorder` — Low-overhead Display Recorder](packages/multimedia/com.miui.screenrecorder/README.md)

### 5. Stock HyperOS Applications (`packages/hyperos_apps/` — 9 packages)
- [`com.miui.notes` — HyperOS Rich Notes & Cloud Backup](packages/hyperos_apps/com.miui.notes/README.md)
- [`com.miui.weather2` — HyperOS Dynamic Weather Engine](packages/hyperos_apps/com.miui.weather2/README.md)
- [`com.miui.calculator` — Stock Financial & Unit Calculator](packages/hyperos_apps/com.miui.calculator/README.md)
- [`com.miui.cleanmaster` — Storage Cleaner & Cache Trimmer](packages/hyperos_apps/com.miui.cleanmaster/README.md)

### 6. Google Mobile Services (`packages/google_services/` — 60 packages)
- [`com.google.android.gms` — Google Play Services Core Runtime](packages/google_services/com.google.android.gms/README.md)
- [`com.android.vending` — Google Play Store Client](packages/google_services/com.android.vending/README.md)
- [`com.google.android.gsf` — Google Services Framework](packages/google_services/com.google.android.gsf/README.md)

### 7. Updatable APEX Mainline Modules (`packages/apex_modules/` — 28 packages)
- [`com.android.art` — Android Runtime & Core JVM Libraries](packages/apex_modules/com.android.art/README.md)
- [`com.android.media` — Media Codec Framework APEX](packages/apex_modules/com.android.media/README.md)
- [`com.android.conscrypt` — TLS / SSL Cryptographic Engine APEX](packages/apex_modules/com.android.conscrypt/README.md)

---

## 🛠 Device Tree Source Files (LineageOS 21.0 / AOSP Android 14)
- [`device_tree/BoardConfig.mk`](device_tree/BoardConfig.mk) — Kernel, GKI, AVB & Dynamic Partition configuration
- [`device_tree/device.mk`](device_tree/device.mk) — Core product makefile, telephony & HAL packages
- [`device_tree/proprietary-files.txt`](device_tree/proprietary-files.txt) — 90 KB manifest of proprietary vendor blobs
- [`device_tree/manifest.xml`](device_tree/manifest.xml) — VINTF AIDL & HIDL hardware interface manifest
- [`device_tree/rootdir/`](device_tree/rootdir) — Boot init scripts: `init.mt6877.rc`, `fstab.mt6877`, `ueventd.mt6877.rc`
- [`device_tree/configs/`](device_tree/configs) — Audio policies, camera provider XMLs, media codecs, sensors
- [`device_tree/sepolicy/`](device_tree/sepolicy) — SELinux vendor domain definitions and permissions
- [`device_tree/overlay/`](device_tree/overlay) — Framework and status bar display cut-out resource overlays

---

## 📊 Extracted Manifests & Raw Dumps
- [`package_manifest.json`](package_manifest.json) — Complete structured catalog of all 365 preinstalled/system packages (511 total on device)
- [`raw_dump/build_props.txt`](raw_dump/build_props.txt) — Full build properties (`getprop`)
- [`raw_dump/partitions.txt`](raw_dump/partitions.txt) — Complete partition table and active mount points
- [`raw_dump/services.txt`](raw_dump/services.txt) — Active ServiceManager Binder services list
- [`raw_dump/hal_services.txt`](raw_dump/hal_services.txt) — Full hardware abstraction layer (`lshal`) services list
- [`raw_dump/permissions_manifest.txt`](raw_dump/permissions_manifest.txt) — Android system permissions manifest
