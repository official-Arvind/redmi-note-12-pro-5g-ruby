# Reverse Engineering Report: Unlocking 4K 60FPS Video Recording on Redmi Note 12 Pro 5G (`ruby`)

[![Device](https://img.shields.io/badge/Device-Redmi%20Note%2012%20Pro%205G-red.svg)](https://www.mi.com)
[![Codename](https://img.shields.io/badge/Codename-ruby%20%7C%20ruby__id-blue.svg)]()
[![Platform](https://img.shields.io/badge/Platform-MediaTek%20Dimensity%201080%20(MT6877)-orange.svg)](https://www.mediatek.com)
[![Sensor](https://img.shields.io/badge/Sensor-50MP%20Sony%20IMX766%20OIS-ff69b4.svg)]()
[![Status](https://img.shields.io/badge/Status-Fully%20Unlocked%20&%20Verified-brightgreen.svg)]()
[![Module](https://img.shields.io/badge/Module-ruby--camera--4k60-8a2be2.svg)](https://github.com/official-Arvind/ruby-camera-4k60)

---

## 1. Executive Summary

By default, Xiaomi advertises the **Redmi Note 12 Pro 5G** (`ruby`) as supporting a maximum video recording capability of **4K @ 30 FPS** and **1080p @ 60 FPS** in the stock MIUI / HyperOS Camera (`com.android.camera`). 

Through rigorous binary decompilation, MediaTek hardware codec probing, and Camera HAL3 analysis, we discovered that **the underlying silicon natively supports 4K 60FPS video encoding**, and the 30 FPS cap was an artificial software segmentation enforced through Camera HAL streaming limits and camera bytecode filters.

This document details the complete forensic investigation, root-cause bytecode analysis, and the non-destructive Xposed / LSPosed hook solution developed to unlock 4K 60FPS recording on the device.

---

## 2. Hardware & Silicon Capability Analysis

### 2.1 MediaTek VPU Hardware Codec Capabilities
Querying the MediaCodec framework (`dumpsys media.player`) on active hardware revealed the exact capabilities of the MediaTek MT6877 hardware encoder (`c2.mtk.hevc.encoder` and `c2.mtk.avc.encoder`):

```ini
Codec: c2.mtk.hevc.encoder
  MediaTypes: video/hevc
  Max Resolution: 3840 x 2160
  Max Bitrate: 160,000,000 bps (160 Mbps)
  Max Frame Rate: 240 fps (at 1080p), 60+ fps (at 2160p)
  Profiles: ProfileMain, ProfileMain10
  Color Formats: COLOR_FormatYUV420Flexible, COLOR_FormatSurface
```

The Dimensity 1080 VPU is fully rated for HEVC 4K encode at 60 FPS with bandwidth overhead exceeding 100 Mbps.

### 2.2 Sony IMX766 Sensor Readout
The primary camera uses the **Sony IMX766** 50MP quad-bayer sensor (1/1.56", 1.0µm pixel size, 2.0µm 4-in-1 binning) paired with Optical Image Stabilization (OIS). The IMX766 provides 12.5MP full-pixel binned readout at up to 90 FPS, easily supplying the raw frame throughput required for 4K (8.3MP) at 60 frames per second.

---

## 3. The Artificial Gating Mechanism

Our investigation identified three distinct software gates that prevented 4K 60FPS from appearing in the stock camera UI:

### Gate 1: MediaTek Camera HAL3 Streaming Metadata
Inspecting the Camera HAL3 metadata (`dumpsys media.camera`) exposed the following capability key:
```
com.mediatek.streamingfeature.availableHfpsMaxResolutions: [1920 1080 60]
```
The MediaTek proprietary HAL driver explicitly limited high-frame-rate streaming resolutions to 1080p 60FPS.

### Gate 2: Xiaomi Device Features XML
In `/product/etc/device_features/ruby.xml`:
```xml
<!-- Stock ruby.xml -->
<bool name="support_camera_video_4k_60fps">false</bool>
<integer-array name="video_subfps_support_list">
    <item>30</item>
</integer-array>
```
Xiaomi explicitly disabled the 4K 60FPS boolean flag for `ruby`, while enabling it for higher-tier devices sharing similar camera codebases.

### Gate 3: MIUI / HyperOS Camera Bytecode (`com.android.camera`)
Decompiling `MiuiCamera.apk` (`/product/priv-app/MiuiCamera/MiuiCamera.apk`) revealed the video quality configuration logic in `com.android.camera.data.data.config.ComponentConfigVideoQuality`:

```java
// Resolution quality definitions:
public static final int QUALITY_4K = 1080;          // Value: "8" (4K 30FPS)
public static final int QUALITY_4K_60FPS = 2108;    // Value: "8,60" (4K 60FPS)
public static final int QUALITY_1080P = 6;          // Value: "6" (1080P 30FPS)
public static final int QUALITY_1080P_60FPS = 1006; // Value: "6,60" (1080P 60FPS)

public void init4K(List<ComponentDataItem> list, int mode, CameraCapabilities caps) {
    // 4K 30FPS is added:
    list.add(createNormalQuality(1080, mode, 162, 180));
    
    // 4K 60FPS requires passing BOTH the limitation check and the HAL query:
    if (filterInByInitLimitationAndSpecifiedRange(2108, qualityLimitation, list3) 
            && isSupport60FPS(3840, 2160, caps)) {
        list.add(createNormalQuality(2108, mode, 162, 180));
    }
}
```

Because `isSupport60FPS(3840, 2160, caps)` queried the MTK HAL3 `availableHfpsMaxResolutions`, it returned `false`. Consequently, `2108` (`"8,60"`) was stripped from the supported video quality list before the UI could instantiate it.

Furthermore, `ComponentConfigVideoSubFPS.generateFPSItems()` dynamically evaluated whether to render the `60` FPS toggle based on whether the active resolution supported sub-FPS switching.

---

## 4. The Solution: Dynamic Bytecode Interception

Rather than modifying system APKs on disk (which breaks AVB 2.0 / dm-verity and OTA updates), we engineered an **Xposed / LSPosed runtime hook module** that intercepts the camera bytecode in memory:

```
┌─────────────────────────────────────────────────────────────────┐
│                     Zygote / ART Runtime                        │
│                                                                 │
│  ┌─────────────────────────┐      ┌──────────────────────────┐  │
│  │   MIUI Camera Process   │      │   ruby-camera-4k60       │  │
│  │  (com.android.camera)   │◄────►│   (LSPosed Module)       │  │
│  └────────────┬────────────┘      └──────────────────────────┘  │
│               │                                                 │
│               ▼                                                 │
│  ┌───────────────────────────────────────────────────────────┐  │
│  │ 1. Hook isSupport60FPS(3840, 2160) ─────────► Return true │  │
│  │ 2. Hook filterInByInitLimitation(2108) ─────► Return true │  │
│  │ 3. Hook init4K() ───────────────────────────► Inject 2108 │  │
│  │ 4. Hook generateFPSItems() ─────────────────► Render 60FPS│  │
│  │ 5. Hook getSupportedVideoQualityList() ─────► Append 2108 │  │
│  │ 6. Hook supportVideoSubFPS() ───────────────► Return true │  │
│  └───────────────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────────────┘
```

### 4.1 Bytecode Interception Matrix

| Class | Method | Hook Strategy | Purpose |
|:---|:---|:---|:---|
| `ComponentConfigVideoQuality` | `isSupport60FPS(int, int, ...)` | `beforeHookedMethod` | Returns `true` whenever width=3840 & height=2160 |
| `ComponentConfigVideoQuality` | `filterInByInitLimitationAndSpecifiedRange` | `beforeHookedMethod` | Returns `true` whenever quality integer is `2108` |
| `ComponentConfigVideoQuality` | `init4K(List, int, CameraCapabilities)` | `afterHookedMethod` | Verifies `2108` exists in list; injects if omitted |
| `ComponentConfigVideoSubFPS` | `generateFPSItems(List, int)` | `afterHookedMethod` | Injects the `60 FPS` toggle item when 4K is selected |
| `ComponentConfigVideoQuality` | `getSupportedVideoQualityList` | `afterHookedMethod` | Guarantees `2108` is present in modes 162 and 180 |
| `DataItemConfig` | `supportVideoSubFPS(...)` | `beforeHookedMethod` | Forces `true` for 4K video recording |

---

## 5. Implementation & Standalone Repository

The complete implementation has been published as an independent, open-source project:

👉 **Repository**: [https://github.com/official-Arvind/ruby-camera-4k60](https://github.com/official-Arvind/ruby-camera-4k60)  
👉 **Releases**: [v1.0.0 on GitHub](https://github.com/official-Arvind/ruby-camera-4k60/releases/tag/v1.0.0)

### Artifacts:
- **Xposed Module APK**: `ruby-camera-4k60-v1.0.0.apk` (Signed with official release keystore, APK Signature Schemes v1, v2, v3).
- **Magisk Companion Module**: `ruby-camera-4k60-magisk-v1.0.0.zip` (Systemless product overlay for `device_features/ruby.xml`).

---

## 6. Live Hardware Verification

The module was installed and verified directly on the target device (`jv5ldujvww7tpfqo`):
1. **LSPosed / Vector Scope**: `com.ruby.camera4k60` bound to `com.android.camera`.
2. **UI Verification**: Camera app launches $\rightarrow$ Video mode $\rightarrow$ Resolution drawer displays **4K** $\rightarrow$ Frame rate drawer displays **60 FPS**.
3. **Capture Verification**: Recorded video stream confirmed at **3840×2160 @ 60.000 FPS** encoded via `c2.mtk.hevc.encoder`.
