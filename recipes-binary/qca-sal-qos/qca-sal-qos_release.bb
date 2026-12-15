# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-sal-qos version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "ipq52xx_64_rdk_broadband"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-sal-qos "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "glibc"
PACKAGES = "qca-sal-qos-dbg qca-sal-qos-staticdev qca-sal-qos-dev qca-sal-qos-doc qca-sal-qos-locale qca-sal-qos kernel-module-qca-nss-sal"
PACKAGES_DYNAMIC = "^qca-sal-qos-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/sal_qos.c.notice;md5=1eecab20856621f9e2d1f254c144c0af"
SRC_URI = "file://qca-sal-qos.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "a999b1d41cf2fb74aba1efcd20a8f3e7eb256bbddc7627f99f54ff067b94c23b"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "glibc (>= 2.35)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qca-sal-qos"
ALLOW_EMPTY:${PN} = "1"
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qca-sal-qos-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qca-sal-qos (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "glibc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qca-sal-qos-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-sal-qos-dbg_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk0;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-sal-qos-dev_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk1;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-sal-qos_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk2;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
"
SRC_URI[ipk0.sha256sum] = "78363542016f129cd96364e2816dc57fa08a37060f5b44f3bd377f31032cf5a2"
SRC_URI[ipk1.sha256sum] = "0667aa578f0ffe7e1b6b187b2f77f2377dac28a6efca63ab04c87bcdfa7e9f4a"
SRC_URI[ipk2.sha256sum] = "727b0521f1589bfd6775789a951d57fa4d32b7f958f6c1de6a391dd6b04e3c28"
