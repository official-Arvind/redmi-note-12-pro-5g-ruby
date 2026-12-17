# Deep Reverse Engineering Analysis: `com.miui.rom`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `miui_core` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.miui.rom` |
| **APK Path** | `/system_ext/framework/framework-ext-res/framework-ext-res.apk` |
| **APK Size** | `6.51 MB` (`6,827,741` bytes) |
| **SHA-256** | `b11de080e89a3f609bfe1adfd0f55d12244ec10d7bf883de2b77767261c677ab` |
| **Version** | `1.11.0.0` (code `1110000`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Code Layout**: Resource-only / RRO overlay APK (zero embedded DEX bytecode).

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `2` | **Services**: `0` | **Receivers**: `0` | **Providers**: `1`
- **Uses Permissions**: `48` | **Custom Permissions**: `37` | **Shared Libraries**: `0`

### Activities (`2`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `miui.accounts.MiuiChooseAccountTypeActivity` | `implicit` | — |
| `com.miui.mishare.app.activity.MiPrintControlActivity` | `true` | `com.miui.mishare.action.PRINT_CONTROL`, `android.intent.category.DEFAULT` |

### Content Providers (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `miui.stepcounter.StepProvider` | `true` | — |

### Custom Permissions Declared

- `android.permission.LOCATION_POLICY_INTERNAL`
- `android.permission.MANAGE_LOCATION_POLICY`
- `android.permission.USE_BIOMETRIC`
- `android.permission.USE_FINGERPRINT`
- `com.android.SystemUI.permission.TIGGER_TOGGLE`
- `com.android.systemui.permission.NOTIFICATION`
- `com.miui.action.UPDATE_RESTRICT_DATA`
- `com.miui.aiinput.permission.AI_INPUT_INFORMATION`
- `com.miui.enterprise.ACTION_CERT_UPDATE`
- `com.miui.enterprise.permission.ACCESS_ENTERPRISE_API`
- `com.miui.enterprise.permission.ACTIVE_ENTERPRISE_MODE`
- `com.miui.permission.ACCESS_VIDEO_INFO`
- `com.miui.permission.CONTROL_PC_LAUNCHER`
- `com.miui.permission.CONTROL_PC_MODE`
- `com.miui.permission.FINGERPRINT_FOD_HEARTRATE`
- `com.miui.permission.FIREWALL`
- `com.miui.permission.HANG_UP_CHANGED`
- `com.miui.permission.MANAGE_BOOT_TIME`
- `com.miui.permission.MANAGE_SMS_INTERCEPT`
- `com.miui.permission.REFRESH_RATE`
- `com.miui.permission.UPDATE_RESTRICT_DATA`
- `com.miui.permission.VIDEO_INFORMATION`
- `com.miui.powerkeeper.TEMP_MODE_CHANGE`
- `com.miui.securitycenter.POWER_CENTER_COMMON_PERMISSION`
- `com.xiaomi.mirror.permission.REGISTER_MIRROR_DELEGATE`
- `com.xiaomi.permission.ACCESS_WIFI`
- `com.xiaomi.permission.SEND_PUSH`
- `miui.car.MiuiCarManager.MI_CARLINK_ROTATION_CHANGED`
- `miui.car.MiuiCarManager.MI_CARLINK_STATUS_CHANGED`
- `miui.car.MiuiCarManager.MI_CARLINK_THIRD_APP_PROCESS_DIED`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`5` total, top 40 shown)

- `assets/OWNERS` (`0.2 KB`)
- `assets/attributes_config.xml` (`1.8 KB`)
- `assets/freeform_resolutions.json` (`3.3 KB`)
- `assets/power_consumption_cloud_config.xml` (`5.0 KB`)
- `assets/ui_service_cloud_config.xml` (`6.5 KB`)

### `res/xml/` Configuration Files (`6`)

- `res/xml/choose_account_type_preference.xml` (`416` B)
- `res/xml/edge_suppression_config.xml` (`1968` B)
- `res/xml/miui_manifest.xml` (`120` B)
- `res/xml/miuishortcutkeymap.xml` (`3956` B)
- `res/xml/miuishortcutkeymap_extra.xml` (`124` B)
- `res/xml/miuishortcuts.xml` (`2696` B)

