# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "OptiCore OMCI"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "omci-pon "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "bash glibc"
PACKAGES = "omci-pon-dbg omci-pon-staticdev omci-pon-dev omci-pon-doc omci-pon-locale omci-pon"
PACKAGES_DYNAMIC = "^omci-pon-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/Qualcomm-Technologies-Inc.-Proprietary;md5=fa9ee1de2af5ca2fec5f0c7c0090a437"
SRC_URI = "file://omci-pon.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "1ea467f4a1ad1e109283d544b57453d9d1571e9ba9d12142b4b7d2f682a8dcc2"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "glibc (>= 2.35)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "omci-pon"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "omci-pon-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "omci-pon (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "ebtables-dev libbsd-dev nss-pon-drv-dev glibc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "omci-pon-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}omci-pon-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}omci-pon-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}omci-pon_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "d97a2c198c5e370539e8577df05db3cba40c64f76332862a03fac0d6a3f3969e"
SRC_URI[ipk1.sha256sum] = "29fcd73e9434b350297c2fd65c940b3d66f183c801b757f4d37c11f672c2352f"
SRC_URI[ipk2.sha256sum] = "482b1841e767c8c8d88352ed71510077e8e311327d1f43f55b5d2bf2b04958b0"
