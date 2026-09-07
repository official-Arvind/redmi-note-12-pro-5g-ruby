# Xiaomi Gallery (HyperOS Gallery)

- **Package Name**: `com.miui.gallery`
- **Category**: `multimedia`
- **APK Location**: `/product/priv-app/Gallery/Gallery.apk`

---

## 1. Overview & Architectural Role
Media management, AI cloud backup, photo/video editor, object eraser, and sky replacement tool.

---

## 2. Key Components & Activities

| Type | Component Name | Description |
| :--- | :--- | :--- |
| `Activity` | `com.miui.gallery.activity.HomePageActivity` | Main photo grid view |
| `Service` | `com.miui.gallery.cloud.CloudService` | Background photo sync to Xiaomi Cloud / Google Photos integration |

---

## 3. IPC & System Interfaces
Integrates with MediaStore and Xiaomi AI vision SDK (`libscanner_engine.so`) for on-device facial recognition and OCR text extraction.

---

## 4. Reverse Engineering & Modification Notes
Patched to enable unlimited Google Photos backup spoofing and unlock premium AI editing filters.

### Developer Recommendations:
- When building custom ROMs (AOSP / LineageOS), verify whether this package's backend services can be replaced with standard AOSP implementations or if proprietary vendor blobs are mandatory.
- For Magisk / Xposed module developers: Always avoid blocking transactions inside `system_server` on this package's lifecycle broadcasts to prevent VFS deadlocks.
