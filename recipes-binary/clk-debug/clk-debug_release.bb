# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "clk-debug version 1.0-r0"
LICENSE = "Qualcomm_Technology_Inc_Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "clk-debug "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += ""
PACKAGES = "clk-debug-dbg clk-debug-staticdev clk-debug-dev clk-debug-doc clk-debug-locale clk-debug"
PACKAGES_DYNAMIC = "^clk-debug-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/clk-dump.sh;md5=0a2c971674a109018aa2d32c53098abe"
SRC_URI = "file://clk-debug.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "310c4aa2684e2fa5db5c80fad303ba106f05ae645f8f489851c92188e45d2c5e"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = ""
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "clk-debug"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = ""
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "clk-debug-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "clk-debug (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = ""
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "clk-debug-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}clk-debug-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}clk-debug-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}clk-debug_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "b0159cc298fa34928df86dfe7b66fccbf1a617a93c715fef53adf638c94a868c"
SRC_URI[ipk1.sha256sum] = "cf4441f1884b43f24d03d4346793408c6d9c17f3c5201573c5f5e3edff00c531"
SRC_URI[ipk2.sha256sum] = "581717829980235446ec06dfb0f6f695d1ebf52b5f447de607d8df08038652d0"
