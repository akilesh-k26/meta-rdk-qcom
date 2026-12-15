# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "gpio-debug version 1.0-r0"
LICENSE = "Qualcomm_Technology_Inc_Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "gpio-debug "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += ""
PACKAGES = "gpio-debug-dbg gpio-debug-staticdev gpio-debug-dev gpio-debug-doc gpio-debug-locale gpio-debug"
PACKAGES_DYNAMIC = "^gpio-debug-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/gpio-dump.sh;md5=d7d9b0fe5482e202f1711f7de49744ca"
SRC_URI = "file://gpio-debug.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "1d4f3b78be58740b6841f903d4ddefc44edf763748c09c67db2c87fad0a1eaca"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = ""
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "gpio-debug"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = ""
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "gpio-debug-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "gpio-debug (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = ""
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "gpio-debug-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}gpio-debug-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}gpio-debug-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}gpio-debug_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "cd291892d32505d14418844001711f57aa40675fbd35196f75ba4321844e5478"
SRC_URI[ipk1.sha256sum] = "8fa2067cf12c874c6928bcf14ddb3850efcc4390b63df6251b84ba0c15067bee"
SRC_URI[ipk2.sha256sum] = "ab9206fd13618f73124e8ffd6830a5796fd06bb1a4db8af2be94961156a4b844"
