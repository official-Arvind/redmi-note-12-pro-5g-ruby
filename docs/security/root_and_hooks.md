# Root Internals, Xposed Hook Architecture & Deadlock Case Study

## 1. Root Implementation on Redmi Note 12 Pro 5G (`ruby`)

### 1.1 Architecture
The device utilizes modern root execution via **Magisk / APatch / KernelSU**:
- **Root Context**: `u:r:magisk:s0`
- **Module Storage**: `/data/adb/modules/`
- **Service Hooks**:
  - `/data/adb/post-fs-data.d/`: Runs before the Android framework boots.
  - `/data/adb/service.d/`: Late-stage root boot scripts (e.g. `99-hardware-finetune.sh`).

---

## 2. Zygisk & Xposed Hook Framework (Vector)

### 2.1 Zygisk Next (`zygisksu`)
- **Version**: 1.5.0 (Standalone Zygisk implementation)
- **Mechanism**: Injects into `/system/bin/app_process64` (Zygote) via `ptrace` or native dynamic linker hooks, creating a bridge between root modules and user/system processes.

### 2.2 Vector Framework (`zygisk_vector`)
- **Version**: 2.2 (API 102) by JingMatrix
- **Role**: Modern, high-performance Xposed-compatible hooking engine (Android 8.1 - 15+).
- **Core Daemons**:
  - `vectord`: Vector daemon process managing module scope and IPC sockets (`/data/adb/modules/zygisk_vector/daemon`).
  - `cli`: Fast scriptable CLI for managing modules and granular scopes (`/data/adb/modules/zygisk_vector/cli`).
  - `VectorLegacyBridge`: Compatibility layer allowing standard Xposed / LSPosed modules (e.g., HyperCeiler, Ban Uninstall) to hook applications without full LSPosed daemon overhead.

---

## 3. Active Module Inventory

| Module ID | Type | Name | Version | Role |
| :--- | :--- | :--- | :--- | :--- |
| `zygisksu` | Magisk Root | Zygisk Next | 1.5.0 | Standalone Zygisk injection engine |
| `zygisk_vector` | Magisk Root | Vector | 2.2 | Xposed-compatible hooking runtime |
| `zygisk-sui` | Magisk Root | Zygisk - Sui | 13.5.4 | Superuser interface for non-root apps |
| `playintegrityfix` | Magisk Root | Play Integrity Fix | v4.7-1 | Spoofs build fingerprints for Google Play Integrity |
| `tricky_store` | Magisk Root | Tricky Store | 1.4.1 | Custom keystore keybox injection |
| `com.sevtinge.hyperceiler` | Xposed Module | HyperCeiler | Latest | HyperOS customization & enhancement engine |
| `cn.tinyhai.ban_uninstall` | Xposed Module | Ban Uninstall | 1.5.1 | Biometric authentication guard for app uninstall/replace |
| `me.eternal.purrfect` | Xposed Module | Purrfect | Latest | Snapchat enhancement framework |

---

## 4. Forensic Case Study: The F2FS Kernel Deadlock & Screen Freeze

### 4.1 Root Cause Sequence
During troubleshooting on `2026-09-07 13:11:46 - 13:14:34`, an active deadlock caused the entire display to freeze:

```
[13:11:32] Xiaomi GetApps checks for updates in background
                       |
                       v
[13:11:46] GetApps writes update for com.xiaomi.simactivate.service to /data/app/
                       |
                       v
[13:11:53] Package replace event triggers installd (rmPackageDir) to clean staging files
                       |
                       v
[13:11:53] Simultaneously, system_server thread (tid:9006) handles startActivity()
           Thread 9006 ACQUIRES WindowManagerGlobalLock (0x059566a6)
                       |
                       v
[13:11:54] Thread 9006 calls ApkAssets.nativeLoad() -> libc open() on /data/app/
                       |
                       v
[KERNEL DEADLOCK] installd holds F2FS directory inode lock. 
                  Thread 9006 blocks in D-state (walk_component / f2fs_fill_dentries).
                  Thread 9006 NEVER RELEASES WindowManagerGlobalLock!
                       |
                       v
[SCREEN FREEZE] SystemUI & InputDispatcher block waiting for WindowManagerGlobalLock.
                Screen freezes completely.
                       |
                       v
[13:21:49] MediaTek hardware watchdog [hang_detect] detects dead SystemUI -> HARD REBOOT.
```

### 4.2 Permanent Hardware Finetune Fix
Applied via `/data/adb/service.d/99-hardware-finetune.sh`:
1. **Removed `com.xiaomi.simactivate.service` from HyperCeiler Scope**: Prevents Vector from intercepting SIM service update events.
2. **Disabled Xiaomi Auto-Updaters**: `com.xiaomi.mipicks` and `com.xiaomi.discover` disabled to eliminate unsolicited background APK staging.
3. **`vm.min_free_kbytes = 32768`**: Increases emergency kernel page pool to prevent synchronous memory compaction deadlocks.
4. **`vm.vfs_cache_pressure = 70`**: Preserves dentry and inode cache in RAM to eliminate VFS `walk_component` directory stalls.
5. **`vm.swappiness = 60`**: Eliminates `kswapd0` 17%+ CPU thrashing on ZRAM.
