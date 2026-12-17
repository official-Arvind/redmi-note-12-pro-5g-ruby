# Deep Reverse Engineering Analysis: `com.google.android.gms.supervision`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `google_services` | **Partition**: `product`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.google.android.gms.supervision` |
| **Label** | `System parental controls` |
| **APK Path** | `/product/priv-app/FamilyLinkParentalControls/FamilyLinkParentalControls.apk` |
| **APK Size** | `36.5 KB` (`37,333` bytes) |
| **SHA-256** | `e0839e9d6d92ad034a4ac26c64fbf72a005fa91588c6a03cfbafcc6c1f9af144` |
| **Version** | `0.1.stub` (code `1`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Code Layout**: Resource-only / RRO overlay APK (zero embedded DEX bytecode).

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `0` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `47` | **Custom Permissions**: `2` | **Shared Libraries**: `0`

### Custom Permissions Declared

- `com.google.android.gms.supervision.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`
- `com.google.android.gms.supervision.permission.C2D_MESSAGE`

