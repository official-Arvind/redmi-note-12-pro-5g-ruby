# MiuiCamera (Xiaomi Leica / Imagiq Camera)

- **Package Name**: `com.android.camera`
- **Category**: `multimedia`
- **APK Location**: `/product/priv-app/MiuiCamera/MiuiCamera.apk`

---

## 1. Overview & Architectural Role
Proprietary camera application optimized specifically for the Sony IMX766 50MP sensor with OIS and MediaTek Imagiq ISP.

---

## 2. Key Components & Activities

| Type | Component Name | Description |
| :--- | :--- | :--- |
| `Activity` | `com.android.camera.Camera` | Primary camera viewfinder activity |
| `Service` | `com.android.camera.snap.SnapService` | Quick snapshot service triggered by double-clicking Volume Down with screen off |

---

## 3. IPC & System Interfaces
Communicates with MTK HAL3 via `ICameraService` and loads Xiaomi proprietary post-processing libraries (`libmiai_image.so`, `libmorpho_motion_blur.so`).

---

## 4. Reverse Engineering & Modification Notes
Ported into custom ROMs as 'ANXCamera' or 'Leica Camera Port' due to superior image quality over open-source AOSP camera apps.

### Developer Recommendations:
- When building custom ROMs (AOSP / LineageOS), verify whether this package's backend services can be replaced with standard AOSP implementations or if proprietary vendor blobs are mandatory.
- For Magisk / Xposed module developers: Always avoid blocking transactions inside `system_server` on this package's lifecycle broadcasts to prevent VFS deadlocks.
