# Camera 4K 60FPS Unlock Research & Source (`ruby`)

This directory contains the initial reverse engineering source code, smali decompilations, and standalone Xposed hooks developed to unlock **4K 60FPS video recording** in the MIUI / HyperOS Camera on Xiaomi Redmi Note 12 Pro 5G (`ruby`).

---

## ⚡ Standalone Repository

The production-ready, gradle-managed, and signed Xposed module with companion Magisk overlay has been officially spun off into its own repository:

👉 **[official-Arvind/ruby-camera-4k60](https://github.com/official-Arvind/ruby-camera-4k60)**

- **Latest Release**: [v1.0.0](https://github.com/official-Arvind/ruby-camera-4k60/releases/latest)
- **Signed APK**: `ruby-camera-4k60-v1.0.0.apk` (Signed with Arvind's official release keys)
- **Magisk Module**: `ruby-camera-4k60-magisk-v1.0.0.zip`

---

## 🔬 Directory Contents
- `src/com/ruby/camera4k60/HookMain.java`: The core 8-point Xposed bytecode hook implementation.
- `src/de/robv/android/xposed/`: Local Xposed stub definitions used for offline DEX compilation.
- `res/`: Android resources defining module name and description.
- `build_mod.ps1`: Automated PowerShell compilation pipeline leveraging `aapt2`, `d8`, and `apksigner`.

For detailed architecture analysis and root cause documentation, see:
- 📖 [`docs/hal/camera_4k60_reverse_engineering.md`](../../docs/hal/camera_4k60_reverse_engineering.md)
- 📖 [`packages/multimedia/com.android.camera/README.md`](../../packages/multimedia/com.android.camera/README.md)
