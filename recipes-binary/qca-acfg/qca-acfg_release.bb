# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-acfg version 1.0-r1"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r1"
PACKAGE_ARCH = "ipq52xx_64_rdk_broadband"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-acfg "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "glibc libnl"
PACKAGES = "qca-acfg-dbg qca-acfg-staticdev qca-acfg-dev qca-acfg-doc qca-acfg-locale qca-acfg"
PACKAGES_DYNAMIC = "^qca-acfg-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/NOTICE;md5=769e3524ef6305f551c33de93dc10534"
SRC_URI = "file://qca-acfg.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "61caee871dad6e8f509d1131689312b06060838e700d7faf237cdbe02d1451f8"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "glibc (>= 2.35) libnl (>= 3.5.0) libnl-genl (>= 3.5.0)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qca-acfg"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg libnl-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qca-acfg-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qca-acfg (= 1.0-r1)"
RRECOMMENDS:${PN}-dev = "libnl-dev open-mac80211-dev glibc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qca-acfg-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-acfg-dbg_1.0-r1_ipq52xx_64_rdk_broadband.ipk;name=ipk0;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-acfg-dev_1.0-r1_ipq52xx_64_rdk_broadband.ipk;name=ipk1;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-acfg_1.0-r1_ipq52xx_64_rdk_broadband.ipk;name=ipk2;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
"
SRC_URI[ipk0.sha256sum] = "6ce24fdf9980f1fc9c1baafc0325828e8921c1cc5b3adaa2d6300f6f0ffeeb43"
SRC_URI[ipk1.sha256sum] = "f2deffa511dd203cfd3601359770373d24612c3a7e9eaddd6e30a45a9b005540"
SRC_URI[ipk2.sha256sum] = "64986215eceb8336c44b0d3d728272ad1b193768f762845d9a6a14cf4322b3a5"
