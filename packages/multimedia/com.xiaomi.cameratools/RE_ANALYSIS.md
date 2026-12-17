# Deep Reverse Engineering Analysis: `com.xiaomi.cameratools`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `multimedia` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.xiaomi.cameratools` |
| **Label** | `CameraTools` |
| **APK Path** | `/product/app/CameraTools_beta/CameraTools_beta.apk` |
| **APK Size** | `23.09 MB` (`24,208,168` bytes) |
| **SHA-256** | `59e343e7e3d1e0dc13a52550f2200be175f45f605e61be1ea4915001029e3e4d` |
| **Version** | `24.01.08.0` (code `2401080`) |
| **SDK** | min `N/A` / target `33` |
| **Native ABIs** | `arm64-v8a` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `3,708` | **Methods**: `17,065` | **Fields**: `7,965` | **Strings**: `12,315`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `io.reactivex.internal.operators` | `1260` |
| `androidx.appcompat.widget` | `187` |
| `androidx.recyclerview.widget` | `175` |
| `com.google.gson.internal` | `128` |
| `org.apache.commons.codec` | `106` |
| `androidx.core.app` | `94` |
| `androidx.appcompat.app` | `81` |
| `androidx.fragment.app` | `75` |
| `androidx.core.view` | `72` |
| `androidx.annotation` | `59` |
| `androidx.lifecycle` | `51` |
| `io.reactivex` | `49` |
| `io.reactivex.internal.schedulers` | `49` |
| `androidx.appcompat.view.menu` | `48` |
| `io.reactivex.internal.functions` | `42` |
| `com.google.gson` | `40` |
| `com.alibaba.fastjson.serializer` | `31` |
| `com.xiaomi.cameratools.calibration` | `30` |
| `io.reactivex.internal.util` | `30` |
| `androidx.core.provider` | `28` |
| `androidx.core.view.accessibility` | `27` |
| `androidx.core.widget` | `27` |
| `io.reactivex.internal.observers` | `27` |
| `androidx.vectordrawable.graphics.drawable` | `25` |
| `com.alibaba.fastjson.parser` | `25` |
| `androidx.viewpager.widget` | `24` |
| `com.xiaomi.cameratools.camera` | `24` |
| `io.reactivex.subjects` | `24` |
| `io.reactivex.observers` | `23` |
| `vendor.xiaomi.hardware.misys` | `23` |
| `io.reactivex.internal.subscribers` | `22` |
| `io.reactivex.processors` | `20` |
| `androidx.core.text` | `19` |
| `androidx.core.graphics` | `18` |
| `androidx.core.os` | `18` |

### AIDL / Binder IPC Stubs

- `android.hidl.base.V1_0.IBase$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub`
- `android.support.v4.app.INotificationSideChannel$Stub$Proxy`
- `android.support.v4.os.IResultReceiver$Stub`
- `android.support.v4.os.IResultReceiver$Stub$Proxy`
- `vendor.xiaomi.hardware.misys.V1_0.IMiSys$Stub`
- `vendor.xiaomi.hardware.misys.V2_0.IMiSys$Stub`
- `vendor.xiaomi.hardware.misys.common.IMiSysImpl$Stub`
- `vendor.xiaomi.hardware.misys.common.IMiSysImpl$Stub$Proxy`
- `vendor.xiaomi.hardware.misys.common.IVCameraCallback$Stub`
- `vendor.xiaomi.hardware.misys.common.IVCameraCallback$Stub$Proxy`

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `2` | **Services**: `0` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `6` | **Custom Permissions**: `0` | **Shared Libraries**: `4`

### Activities (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.xiaomi.cameratools.calibration.CalibrationCheckActivity` | `true` | `android.intent.category.DEFAULT`, `android.intent.action.MAIN`, `android.intent.category.LAUNCHER` |
| `com.xiaomi.cameratools.otp.OtpWriter` | `true` | `android.intent.category.DEFAULT` |

### Shared & Native Library Dependencies

- `libOpenCL.so`
- `libSNPE.so`
- `libcdsprpc.so`
- `libmialgo_ai_vision.so`

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.vendor.camera.mi.module.info`
- `persist.vendor.camera.mi.module.infoext2`

### Framework / Broadcast Actions

- `android.intent.action.PROCESS_TEXT`
- `android.intent.action.SEARCH`
- `android.intent.action.TIMEZONE_CHANGED`
- `android.intent.action.TIME_SET`
- `android.intent.action.TIME_TICK`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Native Shared Libraries (`18`)

| Library | Size |
| :--- | :--- |
| `lib/arm64-v8a/libarcsoft_single_chart_calibration.so` | `292.6 KB` |
| `lib/arm64-v8a/libarcsoft_single_chart_calibration_new.so` | `346.1 KB` |
| `lib/arm64-v8a/libc++.so` | `822.1 KB` |
| `lib/arm64-v8a/libc++_shared.so` | `890.3 KB` |
| `lib/arm64-v8a/libcalibration_jni.so` | `13.9 KB` |
| `lib/arm64-v8a/libcalibration_jni_new.so` | `13.9 KB` |
| `lib/arm64-v8a/libdc_cal_jni.so` | `9.7 KB` |
| `lib/arm64-v8a/libdmabufheap.so` | `85.4 KB` |
| `lib/arm64-v8a/libion.so` | `14.8 KB` |
| `lib/arm64-v8a/libmiStereoCalibLib.so` | `3.58 MB` |
| `lib/arm64-v8a/libmiStereoCalibLib_qual.so` | `3.68 MB` |
| `lib/arm64-v8a/libmialgo_jni_calibration.so` | `18.0 KB` |
| `lib/arm64-v8a/libmialgo_jni_calibration_qual.so` | `17.8 KB` |
| `lib/arm64-v8a/libmialgo_utils.so` | `130.2 KB` |
| `lib/arm64-v8a/libmpbase.so` | `5.2 KB` |
| `lib/arm64-v8a/libotp_server_info.so` | `5.7 KB` |
| `lib/arm64-v8a/libwa_calibrationtool.so` | `10.01 MB` |
| `lib/arm64-v8a/libwestalgo_jni_calibration.so` | `21.8 KB` |

### Bundled Assets (`150` total, top 40 shown)

- `assets/goldenResult/L16Uxagapro_goldResult.bin` (`2.0 KB`)
- `assets/goldenResult/L16Uxagapro_goldResult_pro.bin` (`2.0 KB`)
- `assets/goldenResult/L16xaga_goldResult.bin` (`2.0 KB`)
- `assets/goldenResult/L16xaga_goldResult_2.bin` (`2.0 KB`)
- `assets/goldenResult/XIG02_goldResult.bin` (`2.0 KB`)
- `assets/goldenResult/alioth_goldResult.bin` (`2.0 KB`)
- `assets/goldenResult/alioth_goldResult_2.bin` (`2.0 KB`)
- `assets/goldenResult/apollo_goldResult.bin` (`2.0 KB`)
- `assets/goldenResult/apollo_goldResult_pro.bin` (`2.0 KB`)
- `assets/goldenResult/ares_goldResult.bin` (`2.0 KB`)
- `assets/goldenResult/aresin_goldResult.bin` (`2.0 KB`)
- `assets/goldenResult/atom_goldResult.bin` (`2.0 KB`)
- `assets/goldenResult/begonia_goldResult.bin` (`2.0 KB`)
- `assets/goldenResult/begonia_goldResult_2.bin` (`2.0 KB`)
- `assets/goldenResult/bhima_goldResult.bin` (`2.0 KB`)
- `assets/goldenResult/bomb_goldResult.bin` (`2.0 KB`)
- `assets/goldenResult/camellia_goldResult.bin` (`2.0 KB`)
- `assets/goldenResult/camellia_goldResult_2.bin` (`2.0 KB`)
- `assets/goldenResult/camellian_goldResult.bin` (`2.0 KB`)
- `assets/goldenResult/camellian_goldResult_2.bin` (`2.0 KB`)
- `assets/goldenResult/cetus_goldResult.bin` (`2.0 KB`)
- `assets/goldenResult/cezanne_goldResult.bin` (`2.0 KB`)
- `assets/goldenResult/chopin_goldResult.bin` (`2.0 KB`)
- `assets/goldenResult/courbet_goldResult.bin` (`2.0 KB`)
- `assets/goldenResult/cupid_goldResult.bin` (`2.0 KB`)
- `assets/goldenResult/dagu_goldResult.bin` (`2.0 KB`)
- `assets/goldenResult/daumier_goldResult.bin` (`2.0 KB`)
- `assets/goldenResult/davinci_goldResult.bin` (`2.0 KB`)
- `assets/goldenResult/diting_goldResult.bin` (`2.0 KB`)
- `assets/goldenResult/diting_goldResult_pro.bin` (`2.0 KB`)
- `assets/goldenResult/elish_goldResult.bin` (`2.0 KB`)
- `assets/goldenResult/enuma_goldResult.bin` (`2.0 KB`)
- `assets/goldenResult/garnet_goldResult.bin` (`2.0 KB`)
- `assets/goldenResult/garnet_goldResult_pro.bin` (`2.0 KB`)
- `assets/goldenResult/ginkgo_goldResult.bin` (`2.0 KB`)
- `assets/goldenResult/grus_goldResult.bin` (`2.0 KB`)
- `assets/goldenResult/haydn_goldResult.bin` (`2.0 KB`)
- `assets/goldenResult/haydn_goldResult_pro.bin` (`2.0 KB`)
- `assets/goldenResult/haydnin_goldResult.bin` (`2.0 KB`)
- `assets/goldenResult/haydnin_goldResult_pro.bin` (`2.0 KB`)

