import os, re

repo_dir = r"C:\Users\Arvind\.gemini\antigravity\scratch\redmi_note_12_pro_5g_ruby"
hal_file = os.path.join(repo_dir, "raw_dump", "hal_services.txt")

with open(hal_file, "r", encoding="utf-8", errors="ignore") as f:
    text = f.read()

# Extract declared HAL interfaces
hwbinder_hals = re.findall(r'(\S+::I\S+)\s*/\s*(\S+)', text)
passthrough_hals = re.findall(r'(\S+::I\S+)\s*passthrough', text)

print(f"Found {len(hwbinder_hals)} binderized HALs, {len(passthrough_hals)} passthrough HALs")

doc = """# Hardware Abstraction Layer (HAL) Architecture — Redmi Note 12 Pro 5G (`ruby`)

## 1. Overview
The Redmi Note 12 Pro 5G (`ruby`) on Xiaomi HyperOS 2 / Android 14 utilizes a hybrid **HIDL (Hardware Interface Definition Language)** and **AIDL (Android Interface Definition Language)** HAL architecture.
- **Hardware Platform**: MediaTek Dimensity 1080 (`MT6877`)
- **Binder IPC**: Separate `/dev/hwbinder` for HIDL and standard `/dev/binder` with `vndbinder` for AIDL vendor services.

---

## 2. Core HAL Subsystems

### 2.1 Audio Subsystem
- **HAL Interface**: `android.hardware.audio@7.1::IDevicesFactory` / `android.hardware.audio.service.mediatek`
- **Daemon Binary**: `/vendor/bin/hw/android.hardware.audio.service.mediatek`
- **Audio DSP**: MediaTek HiFi DSP with Hi-Res Audio (24-bit / 192kHz) support
- **Sound Enhancements**:
  - Dolby Atmos (`com.dolby.daxservice`)
  - Xiaomi Sound Enhancement (`com.miui.misound`)
- **Key Config Files**:
  - `/vendor/etc/audio_policy_configuration.xml`
  - `/vendor/etc/audio_param_m16/` (Acoustic tuning profiles for receiver, stereo speakers, headsets)

### 2.2 Camera Subsystem (ISP & MTK HAL3)
- **HAL Interface**: `android.hardware.camera.provider@2.6::ICameraProvider` (MediaTek implementation)
- **Daemon Binary**: `/vendor/bin/hw/camerahalserver`
- **Supported Sensors**:
  - Primary (Back Main): Sony IMX766 50MP (`/vendor/lib64/libcam.halsensor.so`)
  - Ultra-Wide (Back Sub): OmniVision OV08D10 8MP
  - Macro (Back Macro): GalaxyCore GC02M1 2MP
  - Front: OmniVision OV16A1Q 16MP
- **ISP Features**: Imagiq Triple ISP with Hardware HDR, OIS stabilization control (`libfeature.ois.so`), and Face Detection hardware acceleration.

### 2.3 Display & Graphics Composer (HWC)
- **HAL Interface**: `android.hardware.graphics.composer@2.3::IComposer`
- **Daemon Binary**: `/vendor/bin/hw/android.hardware.graphics.composer@2.3-service`
- **Display Pipeline**:
  - MediaTek Picture Quality Engine (`vendor.mediatek.hardware.pq@2.2::IPictureQuality`)
  - Xiaomi Display Feature (`vendor.xiaomi.hardware.displayfeature@1.0-service`): Controls Sunlight Mode, Reading Mode, DC Dimming / High-Frequency PWM, and TrueColor calibration.
  - Refresh Rate Manager: Dynamic switching between 30Hz, 60Hz, 90Hz, and 120Hz.

### 2.4 Biometrics & Security
- **Fingerprint HAL**:
  - Interface: `android.hardware.biometrics.fingerprint@2.3::IBiometricsFingerprint`
  - Hardware: Side-mounted capacitive sensor (Goodix `gf_spi` / FPC `fpc1020`)
  - Daemon: `/vendor/bin/hw/android.hardware.biometrics.fingerprint@2.3-service`
- **Face Unlock**:
  - Interface: `vendor.xiaomi.hardware.mtdservice@1.0`
  - Integration: Xiaomi MiFace camera biometric authentication daemon (`com.miui.face`)

### 2.5 Sensors Subsystem
- **HAL Interface**: `android.hardware.sensors@2.0::ISensors` (MultiHAL 2.0)
- **Daemon Binary**: `/vendor/bin/hw/android.hardware.sensors@2.0-service.multihal-mediatek`
- **Sub-HALs Loaded**:
  - Accelerometer / Gyroscope (Bosch BMI260 / STMicroelectronics LSM6DSO)
  - Magnetometer / Compass (AKM AK09918)
  - Ambient Light Sensor
  - Elliptic Labs Virtual Proximity Sensor (Ultrasonic audio-based proximity detection via earpiece speaker)

### 2.6 Power, Performance & Thermals
- **MTK Power HAL**: `vendor.mediatek.hardware.mtkpower@1.0::IMtkPower`
- **Daemon Binary**: `/vendor/bin/hw/vendor.mediatek.hardware.mtkpower@1.0-service`
- **Sched & EAS**: MediaTek CorePilot integrated with Energy-Aware Scheduling (`schedutil`)
- **Game Optimization**:
  - `fpsgo` (Kernel frame pacing engine: `/sys/kernel/debug/fpsgo`)
  - MediaTek NeuroPilot AI acceleration (`android.hardware.neuralnetworks@1.3-service-mtk-neuron`)
  - Xiaomi Joyose performance profile daemon (`com.xiaomi.joyose`)

### 2.7 Radio & Telephony (RIL & IMS)
- **RIL Daemon**: `/vendor/bin/hw/mtkfusionrild`
- **IMS Daemon**: `/vendor/bin/hw/vtservice`
- **Smart RAT Switching**: `com.mediatek.smartratswitch` (Dynamic switching between 5G SA/NSA and LTE to maximize power savings)
"""

doc_path = os.path.join(repo_dir, "docs", "hal", "hal_overview.md")
with open(doc_path, "w", encoding="utf-8") as f:
    f.write(doc)

print(f"HAL documentation written to {doc_path}")
