# Deep Reverse Engineering Analysis: `com.android.carrierconfig`

> **Device**: Xiaomi Redmi Note 12 Pro 5G (`ruby` / MT6877) | **OS**: HyperOS 2.0 (`OS2.0.18.0.UMOIDXM`, Security Patch `2026-10-01`)  
> **Category**: `system_framework` | **Partition**: `system_ext`

## 1. Binary & Package Identity

| Field | Value |
| :--- | :--- |
| **Package** | `com.android.carrierconfig` |
| **APK Path** | `/system_ext/priv-app/CarrierConfig/CarrierConfig.apk` |
| **APK Size** | `369.9 KB` (`378,806` bytes) |
| **SHA-256** | `4415f7ea099765d4e5d02b076697cb473fd67f568ed7da536e2902766f185b4c` |
| **Version** | `1.0.0` (code `1`) |
| **SDK** | min `N/A` / target `34` |
| **Signing Certs** | `META-INF/CERT.RSA` |

## 2. DEX Bytecode & Codebase Architecture

- **Embedded DEX Files**: `1`
- **Total Classes**: `4` | **Methods**: `108` | **Fields**: `9` | **Strings**: `259`

### Top Java/Kotlin Package Namespaces

| Namespace | Class Count |
| :--- | :--- |
| `com.android.carrierconfig` | `4` |

## 3. AndroidManifest Components & IPC Surface

- **Activities**: `0` | **Services**: `1` | **Receivers**: `0` | **Providers**: `0`
- **Uses Permissions**: `1` | **Custom Permissions**: `0` | **Shared Libraries**: `0`

### Services (`1`)

| Component | Exported | Key Intent Actions |
| :--- | :--- | :--- |
| `com.android.carrierconfig.DefaultCarrierConfigService` | `true` | — |

## 4. System Integration & Hook Surface (Extracted from DEX)

### Referenced System Properties

- `persist.sys.cota.carrier`
- `ro.miui.build.region`
- `ro.miui.carrier.apex`
- `ro.miui.customized.region`

## 5. Native Libraries (`.so`), Assets & Config XMLs

### Bundled Assets (`399` total, top 40 shown)

- `assets/carrier_config_carrierid_10000_Tracfone-ATT.xml` (`1.5 KB`)
- `assets/carrier_config_carrierid_10001_Tracfone-TMO.xml` (`0.5 KB`)
- `assets/carrier_config_carrierid_10004_sprintprepaid-us.xml` (`0.2 KB`)
- `assets/carrier_config_carrierid_10008_Tracfone-VZW.xml` (`0.6 KB`)
- `assets/carrier_config_carrierid_10012_Red-Pocket-ATT.xml` (`0.8 KB`)
- `assets/carrier_config_carrierid_10030_TANGO-US.xml` (`1.8 KB`)
- `assets/carrier_config_carrierid_10031_TANGO-UK.xml` (`1.5 KB`)
- `assets/carrier_config_carrierid_1008_Société-Réunionnaise-du-Radiotéléphone.xml` (`0.2 KB`)
- `assets/carrier_config_carrierid_1010_Telekom-Romania.xml` (`0.9 KB`)
- `assets/carrier_config_carrierid_1011_Orange.xml` (`0.4 KB`)
- `assets/carrier_config_carrierid_1012_Telenor-doo.xml` (`0.3 KB`)
- `assets/carrier_config_carrierid_1013_Telekom-Srbija-ad.xml` (`0.3 KB`)
- `assets/carrier_config_carrierid_1014_Vip-mobile-doo.xml` (`0.3 KB`)
- `assets/carrier_config_carrierid_1096_CAT-CDMA.xml` (`0.2 KB`)
- `assets/carrier_config_carrierid_1097_AIS-GSM.xml` (`0.2 KB`)
- `assets/carrier_config_carrierid_1098_AIS.xml` (`0.2 KB`)
- `assets/carrier_config_carrierid_10_T-Mobile-ME.xml` (`0.4 KB`)
- `assets/carrier_config_carrierid_1185_Cellular-Network-Partnership-dba-Pioneer-Cellular.xml` (`0.6 KB`)
- `assets/carrier_config_carrierid_1187_AT&T.xml` (`3.4 KB`)
- `assets/carrier_config_carrierid_1190_Cincinnati-Bell-Wireless-LLC.xml` (`0.2 KB`)
- `assets/carrier_config_carrierid_1193_North-East-Cellular-Inc.xml` (`0.2 KB`)
- `assets/carrier_config_carrierid_11_Slovak-Telekom.xml` (`0.8 KB`)
- `assets/carrier_config_carrierid_1243_Easterbrooke-Cellular-Corporation.xml` (`0.6 KB`)
- `assets/carrier_config_carrierid_1246_Alltel-Communications-Inc.xml` (`0.1 KB`)
- `assets/carrier_config_carrierid_1263_Illinois-Valley-Cellular.xml` (`0.6 KB`)
- `assets/carrier_config_carrierid_1329_Vodafone-Albania.xml` (`0.7 KB`)
- `assets/carrier_config_carrierid_1338_Claro-AR.xml` (`0.3 KB`)
- `assets/carrier_config_carrierid_1341_Personal-AR.xml` (`0.3 KB`)
- `assets/carrier_config_carrierid_1344_Drei.xml` (`0.3 KB`)
- `assets/carrier_config_carrierid_1345_Telstra.xml` (`0.9 KB`)
- `assets/carrier_config_carrierid_1358_MOBI'S-(Mobilina-Srpske).xml` (`0.2 KB`)
- `assets/carrier_config_carrierid_1366_Orange.xml` (`0.6 KB`)
- `assets/carrier_config_carrierid_1368_Orange.xml` (`0.4 KB`)
- `assets/carrier_config_carrierid_1383_Nextel.xml` (`0.2 KB`)
- `assets/carrier_config_carrierid_1385_TIM.xml` (`0.3 KB`)
- `assets/carrier_config_carrierid_1389_Oi.xml` (`0.2 KB`)
- `assets/carrier_config_carrierid_13_Mkedonski-Telecom-AD-Skopje.xml` (`1.1 KB`)
- `assets/carrier_config_carrierid_1403_Rogers.xml` (`1.4 KB`)
- `assets/carrier_config_carrierid_1404_TELUS-Mobility.xml` (`0.8 KB`)
- `assets/carrier_config_carrierid_1410_Orange.xml` (`0.4 KB`)

### `res/xml/` Configuration Files (`4`)

- `res/xml/vendor.xml` (`182224` B)
- `res/xml/vendor_device.xml` (`132` B)
- `res/xml/vendor_miui.xml` (`388036` B)
- `res/xml/vendor_no_sim.xml` (`1416` B)

