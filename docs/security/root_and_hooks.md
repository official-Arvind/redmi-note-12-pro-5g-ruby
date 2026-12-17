# Root Internals, Xposed Hook Architecture & Deadlock Case Study

> **Live-Verified Target**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / `ruby_id`, MT6877 Dimensity 1080) running **HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`)**, Security Patch `2026-10-01`, Kernel `4.19.191-g52c8d4a17c63`.

---

## 1. Root Implementation on Redmi Note 12 Pro 5G (`ruby`)

### 1.1 Architecture
The device runs kernel-level root via **APatch (`11307:APatch`)**:
- **Root Context**: `uid=0`, SELinux context `u:r:magisk:s0`
- **Module Storage**: `/data/adb/modules/`
- **Boot & Service Hooks**:
  - `/data/adb/post-fs-data.d/`: Early boot hooks before Android framework init.
  - `/data/adb/service.d/`: Late-stage boot hooks.
  - `/data/adb/modules/ruby_ultra_tune/`: Zero-daemon kernel/scheduler/VM/F2FS tuning engine (`v3.2.0`) with native APatch/KernelSU WebUI (`/data/adb/tune/webui.conf`).

---

## 2. Zygisk & Xposed Hook Framework (Vector)

### 2.1 Zygisk Next (`zygisksu`)
- **Version**: `1.5.3` (`880-22a1bf5-release`, standalone Zygisk with APatch `11307` & `zygote`/`zygote_secondary` injection)
- **Mechanism**: Injects into `/system/bin/app_process64` (Zygote) to provide native module loading without Magisk core.

### 2.2 Vector Framework (`zygisk_vector`)
- **Version**: `2.2` (`3120-7afa2b83-JingMatrix-Vector`, API `102`)
- **Role**: High-performance Xposed-compatible hooking runtime (Android 8.1 – 17).
- **CLI Tooling**: `/data/adb/lspd/cli` (`status`, `modules`, `scope`, `config`, `db`, `log`, `--json`).

---

## 3. Verified Core System & Xposed Module Stack (`OS2.0.18.0.UMOIDXM`)

| Module ID / Package | Type | Name | Version | Role |
| :--- | :--- | :--- | :--- | :--- |
| `zygisksu` | APatch / Zygisk | Zygisk Next | `1.5.3` | Standalone Zygisk injection engine |
| `zygisk_vector` | APatch / Zygisk | Vector | `2.2` (API 102) | Xposed-compatible hooking runtime |
| `ruby_ultra_tune` | APatch Module | Ruby Ultra Tune | `v3.2.0` | Universal Zero-Floor Guard, FPSGO debounce, 6GB VM & Deep Doze engine |
| `magic_mount` | APatch Module | Magisk Mount | `v2` | Built-in overlay mount provider |
| `playintegrityfix` | APatch / Zygisk | Play Integrity Fork | `v19` | Device fingerprint & Play Integrity attestation helper |
| `tricky_store` | APatch / Zygisk | Tricky Store | `v1.4.1` | Keystore attestation customization |
| `hma_oss_zygisk` | APatch / Zygisk | HMA-OSS Zygisk | `oss-179` | App list & root environment isolation |
| `zygisk-detach` | APatch / Zygisk | zygisk-detach | `v1.24.0` | Detaches selected apps from Play Store auto-updates |
| `com.sevtinge.hyperceiler` | Xposed (Vector) | HyperCeiler | Active | HyperOS system UI & framework customization |
| `io.github.official_arvind.cameratools` | Xposed (Vector) | CameraTools | Active | Xiaomi Camera hidden feature & 4K 60FPS unlocker |
| `eu.hxreborn.biometricapplock` | Xposed (Vector) | Biometric App Lock | Active | Biometric authentication guard for selected apps |
| `cn.tinyhai.ban_uninstall` | Xposed (Vector) | Ban Uninstall | Active | Biometric guard against accidental uninstall/replace |

---

## 4. Verified Xiaomi Camera (`com.android.camera`) 4K 60FPS Hook Map (`OS2.0.18.0.UMOIDXM`)

All 9 hook targets in `tools/camera_4k60_unlock/src/com/ruby/camera4k60/HookMain.java` were live-verified against the 6 DEX files inside `/product/priv-app/MiuiCamera/MiuiCamera.apk` (`SHA-256: 140aff4e7d1f182d...`):

| # | Class | Method Signature | Verified on `OS2.0.18.0` |
| :--- | :--- | :--- | :--- |
| 1 | `com.android.camera.data.data.config.ComponentConfigVideoQuality` | `isSupport60FPS(I, I, CameraCapabilities) -> Z` | Verified |
| 2 | `com.android.camera.data.data.config.ComponentConfigVideoQuality` | `filterInByInitLimitationAndSpecifiedRange(I, QualityLimitation, List) -> Z` | Verified |
| 3 | `com.android.camera.data.data.config.ComponentConfigVideoQuality$QualityLimitation` | `inRegion(I) -> Z` | Verified |
| 4 | `com.android.camera.data.data.config.ComponentConfigVideoQuality$QualityLimitation` | `inRegion(I, I) -> Z` | Verified (Added) |
| 5 | `com.android.camera.data.data.config.ComponentConfigVideoQuality` | `init4K(List, List, QualityLimitation, List, I, CameraCapabilities) -> V` | Verified |
| 6 | `com.android.camera.data.data.config.ComponentConfigVideoSubFPS` | `generateFPSItems(SparseBooleanArray, QualityLimitation, I) -> V` | Verified |
| 7 | `com.android.camera.data.data.config.ComponentConfigVideoQuality` | `checkValueValid(I, String) -> Z` | Verified |
| 8 | `com.android.camera.data.data.config.ComponentConfigVideoQuality` | `isSupportSpecifiedVideoQuality(I, I, String) -> Z` | Verified |
| 9 | `o000Oo0.OooO00o` (`DataItemFeature`) | `oo0oO0() -> Z` | Verified |

---

## 5. Forensic Case Study: The F2FS Kernel Deadlock & Screen Freeze

### 5.1 Root Cause Sequence
During troubleshooting on `2026-09-07`, an F2FS directory inode deadlock occurred when `installd` (`rmPackageDir`) raced with `system_server` (`ApkAssets.nativeLoad`) while holding `WindowManagerGlobalLock`, causing `SystemUI` and `InputDispatcher` to freeze until MediaTek's `hang_detect` watchdog triggered a reboot.

### 5.2 Permanent Resolution (`ruby_ultra_tune v3.2.0`)
- Removed `com.xiaomi.simactivate.service` from aggressive Xposed scopes.
- Disabled background auto-updaters (`com.xiaomi.mipicks`, `com.xiaomi.discover`).
- Applied 6GB-calibrated VM watermarks (`vm.min_free_kbytes`, `vm.vfs_cache_pressure`, `vm.swappiness`) and F2FS GC tunings persistently via `ruby_ultra_tune v3.2.0`.
