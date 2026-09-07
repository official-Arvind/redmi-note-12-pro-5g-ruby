#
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

PRODUCT_BUILD_PROP_OVERRIDES += \
    PRODUCT_NAME=ruby_id \
    TARGET_DEVICE=ruby \
    BUILD_FINGERPRINT="Redmi/ruby_id/ruby:14/UP1A.231005.007/OS2.0.15.0.UMOIDXM:user/release-keys"
