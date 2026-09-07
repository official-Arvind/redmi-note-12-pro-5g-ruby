# Redmi Note 12 Pro 5G (`ruby`) — Complete Documentation Index

## 📖 Architectural Guides
- [Hardware Specifications & SoC Architecture](docs/architecture/hardware_specs.md)
- [Boot Flow, AVB 2.0 & Initialization Stages](docs/architecture/boot_flow.md)
- [Storage Architecture & Partition Map](docs/partitions/partition_map.md)
- [Hardware Abstraction Layer (HAL) Overview](docs/hal/hal_overview.md)
- [HyperOS Framework Internals & miui-services](docs/framework/hyperos_internals.md)
- [Root Architecture, Xposed Hooks & F2FS Deadlock Case Study](docs/security/root_and_hooks.md)

---

## 📦 Package Deep Dives

### MIUI / HyperOS Core Packages
- [`com.miui.securitycenter` — MIUI Security Center & Game Turbo](packages/miui_core/com.miui.securitycenter/README.md)
- [`com.miui.powerkeeper` — PowerKeeper Battery & Refresh Rate Governor](packages/miui_core/com.miui.powerkeeper/README.md)
- [`com.xiaomi.joyose` — Joyose Game Performance & Thermal Engine](packages/miui_core/com.xiaomi.joyose/README.md)
- [`com.miui.home` — HyperOS System Launcher & Gestures](packages/miui_core/com.miui.home/README.md)
- [`com.xiaomi.xmsf` — Xiaomi Mobile Services Framework & MiPush](packages/miui_core/com.xiaomi.xmsf/README.md)
- [`com.xiaomi.simactivate.service` — SIM Activation & Telephony Service](packages/miui_core/com.xiaomi.simactivate.service/README.md)

### System Framework Packages
- [`com.android.systemui` — HyperOS SystemUI, Status Bar & Control Center](packages/system/com.android.systemui/README.md)
- [`com.android.settings` — System Settings & Developer Options](packages/system/com.android.settings/README.md)

### Multimedia & Imaging Packages
- [`com.android.camera` — MiuiCamera (Sony IMX766 50MP OIS Pipeline)](packages/multimedia/com.android.camera/README.md)
- [`com.miui.gallery` — HyperOS Gallery & AI Vision](packages/multimedia/com.miui.gallery/README.md)

### Vendor & MediaTek Hardware Packages
- [`com.mediatek.engineermode` — MediaTek RF Diagnostics & Band Lock](packages/vendor_daemons/com.mediatek.engineermode/README.md)
- [`com.mediatek.ims` — MediaTek VoLTE / VoWiFi IP Multimedia Subsystem](packages/vendor_daemons/com.mediatek.ims/README.md)

---

## 🛠 Device Tree Source Files (AOSP / LineageOS)
- [`device_tree/BoardConfig.mk`](device_tree/BoardConfig.mk) — Kernel, GKI, AVB & Dynamic Partition configuration
- [`device_tree/ruby.mk`](device_tree/ruby.mk) — Product packages & stock fingerprint definitions
- [`device_tree/AndroidProducts.mk`](device_tree/AndroidProducts.mk) — Lunch target declarations
- [`device_tree/proprietary-files.txt`](device_tree/proprietary-files.txt) — Proprietary vendor blobs manifest

---

## 📊 Extracted Manifests & Raw Dumps
- [`package_manifest.json`](package_manifest.json) — Complete structured catalog of all 501 preinstalled packages
- [`raw_dump/build_props.txt`](raw_dump/build_props.txt) — Full build properties (`getprop`)
- [`raw_dump/partitions.txt`](raw_dump/partitions.txt) — Complete partition table and active mount points
- [`raw_dump/services.txt`](raw_dump/services.txt) — Active ServiceManager Binder services list
- [`raw_dump/hal_services.txt`](raw_dump/hal_services.txt) — Full hardware abstraction layer (`lshal`) services list
- [`raw_dump/permissions_manifest.txt`](raw_dump/permissions_manifest.txt) — Android system permissions manifest
