import os

repo_dir = r"C:\Users\Arvind\.gemini\antigravity\scratch\redmi_note_12_pro_5g_ruby"
dt_dir = os.path.join(repo_dir, "device_tree")
os.makedirs(dt_dir, exist_ok=True)

# 1. BoardConfig.mk
board_config = """#
# Copyright (C) 2026 The LineageOS Project
#
# SPDX-License-Identifier: Apache-2.0
#

DEVICE_PATH := device/xiaomi/ruby

# Architecture
TARGET_ARCH := arm64
TARGET_ARCH_VARIANT := armv8-2a-dotprod
TARGET_CPU_ABI := arm64-v8a
TARGET_CPU_VARIANT := cortex-a78

TARGET_2ND_ARCH := arm
TARGET_2ND_ARCH_VARIANT := armv8-2a
TARGET_2ND_CPU_ABI := armeabi-v7a
TARGET_2ND_CPU_VARIANT := cortex-a55

# Board Platform
TARGET_BOARD_PLATFORM := mt6877
TARGET_BOOTLOADER_BOARD_NAME := mt6877

# Kernel
BOARD_KERNEL_BASE := 0x40078000
BOARD_KERNEL_PAGESIZE := 4096
BOARD_RAMDISK_OFFSET := 0x07c08000
BOARD_KERNEL_TAGS_OFFSET := 0x0bc08000
BOARD_BOOT_HEADER_VERSION := 4
BOARD_MKBOOTIMG_ARGS += --header_version $(BOARD_BOOT_HEADER_VERSION)

# Generic Kernel Image (GKI)
BOARD_USES_GENERIC_KERNEL_IMAGE := true
TARGET_NO_KERNEL := false

# Partitions & Storage
BOARD_FLASH_BLOCK_SIZE := 262144
BOARD_BOOTIMAGE_PARTITION_SIZE := 67108864
BOARD_DTBOIMG_PARTITION_SIZE := 8388608
BOARD_VENDOR_BOOTIMAGE_PARTITION_SIZE := 67108864

# Dynamic Partitions (Super)
BOARD_SUPER_PARTITION_SIZE := 9126805504
BOARD_SUPER_PARTITION_GROUPS := xiaomi_dynamic_partitions
BOARD_XIAOMI_DYNAMIC_PARTITIONS_SIZE := 9122611200
BOARD_XIAOMI_DYNAMIC_PARTITIONS_PARTITION_LIST := \\
    system \\
    system_ext \\
    product \\
    vendor \\
    odm

TARGET_COPY_OUT_VENDOR := vendor
TARGET_COPY_OUT_PRODUCT := product
TARGET_COPY_OUT_SYSTEM_EXT := system_ext

# Filesystem Types
BOARD_SYSTEMIMAGE_FILE_SYSTEM_TYPE := erofs
BOARD_VENDORIMAGE_FILE_SYSTEM_TYPE := erofs
BOARD_PRODUCTIMAGE_FILE_SYSTEM_TYPE := erofs
BOARD_SYSTEM_EXTIMAGE_FILE_SYSTEM_TYPE := erofs
BOARD_USERDATAIMAGE_FILE_SYSTEM_TYPE := f2fs

# Display & Graphics
TARGET_SCREEN_DENSITY := 440
TARGET_USES_HWC2 := true

# Audio
USE_XML_AUDIO_POLICY_CONF := 1

# Security & Verified Boot (AVB)
BOARD_AVB_ENABLE := true
BOARD_AVB_MAKE_VBMETA_IMAGE_ARGS += --flags 3
BOARD_AVB_VBMETA_SYSTEM := system system_ext product
BOARD_AVB_VBMETA_SYSTEM_KEY_PATH := external/avb/test/data/testkey_rsa2048.pem
BOARD_AVB_VBMETA_SYSTEM_ALGORITHM := SHA256_RSA2048
BOARD_AVB_VBMETA_SYSTEM_ROLLBACK_INDEX := $(PLATFORM_SECURITY_PATCH_TIMESTAMP)
BOARD_AVB_VBMETA_SYSTEM_ROLLBACK_INDEX_LOCATION := 1

# Recovery
TARGET_RECOVERY_FSTAB := $(DEVICE_PATH)/rootdir/etc/fstab.mt6877
"""

with open(os.path.join(dt_dir, "BoardConfig.mk"), "w", encoding="utf-8") as f:
    f.write(board_config)

# 2. ruby.mk
ruby_mk = """#
# Copyright (C) 2026 The LineageOS Project
#
# SPDX-License-Identifier: Apache-2.0
#

# Inherit from generic 64-bit target
$(call inherit-product, $(SRC_TARGET_DIR)/product/core_64_bit.mk)
$(call inherit-product, $(SRC_TARGET_DIR)/product/full_base_telephony.mk)

# Inherit from ruby device
$(call inherit-product, device/xiaomi/ruby/device.mk)

# Device identifier
PRODUCT_NAME := lineage_ruby
PRODUCT_DEVICE := ruby
PRODUCT_BRAND := Redmi
PRODUCT_MODEL := 22101316G
PRODUCT_MANUFACTURER := Xiaomi

PRODUCT_BUILD_PROP_OVERRIDES += \\
    PRODUCT_NAME=ruby_id \\
    TARGET_DEVICE=ruby \\
    BUILD_FINGERPRINT="Redmi/ruby_id/ruby:14/UP1A.231005.007/OS2.0.15.0.UMOIDXM:user/release-keys"
"""

with open(os.path.join(dt_dir, "ruby.mk"), "w", encoding="utf-8") as f:
    f.write(ruby_mk)

# 3. AndroidProducts.mk
android_products = """#
# Copyright (C) 2026 The LineageOS Project
#
# SPDX-License-Identifier: Apache-2.0
#

PRODUCT_MAKEFILES := \\
    $(LOCAL_DIR)/ruby.mk

COMMON_LUNCH_CHOICES := \\
    lineage_ruby-user \\
    lineage_ruby-userdebug \\
    lineage_ruby-eng
"""

with open(os.path.join(dt_dir, "AndroidProducts.mk"), "w", encoding="utf-8") as f:
    f.write(android_products)

# 4. proprietary-files.txt
proprietary_files = """#
# Proprietary Blobs Manifest for Redmi Note 12 Pro 5G (ruby / mt6877)
# Extracted from HyperOS OS2.0.15.0.UMOIDXM (Android 14)
#

# Audio HAL
vendor/bin/hw/android.hardware.audio.service.mediatek
vendor/lib64/hw/audio.primary.mediatek.so
vendor/lib/hw/audio.primary.mediatek.so
vendor/etc/audio_policy_configuration.xml

# Camera HAL3 & ISP
vendor/bin/hw/camerahalserver
vendor/lib64/libcam.halsensor.so
vendor/lib64/hw/camera.mt6877.so
vendor/lib64/libcam_hw_sensor.so
vendor/lib64/libcam.iopipe.so
vendor/lib64/libcam.p1.so

# Display & Picture Quality
vendor/bin/hw/android.hardware.graphics.composer@2.3-service
vendor/lib64/hw/hwcomposer.mt6877.so
vendor/bin/hw/vendor.mediatek.hardware.pq@2.2-service
vendor/bin/hw/vendor.xiaomi.hardware.displayfeature@1.0-service

# Biometrics / Fingerprint
vendor/bin/hw/android.hardware.biometrics.fingerprint@2.3-service
vendor/lib64/hw/fingerprint.mt6877.so

# Radio & Telephony (RIL & IMS)
vendor/bin/hw/mtkfusionrild
vendor/lib64/libmtk-ril.so
vendor/lib64/libril.so
vendor/bin/hw/vtservice

# Sensors MultiHAL 2.0
vendor/bin/hw/android.hardware.sensors@2.0-service.multihal-mediatek
vendor/lib64/hw/sensors.mt6877.so

# Power, EAS & Thermal
vendor/bin/hw/vendor.mediatek.hardware.mtkpower@1.0-service
vendor/lib64/libmtkperf_client.so
vendor/lib64/libpowerhal.so
"""

with open(os.path.join(dt_dir, "proprietary-files.txt"), "w", encoding="utf-8") as f:
    f.write(proprietary_files)

print("Device tree skeleton successfully created in", dt_dir)
