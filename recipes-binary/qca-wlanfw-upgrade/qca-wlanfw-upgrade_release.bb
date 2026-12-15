# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-wlanfw-upgrade version 1.0-r0"
LICENSE = "Qualcomm_Technology_Inc_Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-wlanfw-upgrade "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "bash"
PACKAGES = "qca-wlanfw-upgrade-dbg qca-wlanfw-upgrade-staticdev qca-wlanfw-upgrade-dev qca-wlanfw-upgrade-doc qca-wlanfw-upgrade-locale qca-wlanfw-upgrade"
PACKAGES_DYNAMIC = "^qca-wlanfw-upgrade-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/wlanfw-upgrade.sh;md5=b6059b6a111acab5fa6b2c6cc0f3ecb7"
SRC_URI = "file://qca-wlanfw-upgrade.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "a94ec090fab800ae74faf11bbd42eafded373649141ef870f880b01f77d3c3df"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "bash"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qca-wlanfw-upgrade"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = ""
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qca-wlanfw-upgrade-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qca-wlanfw-upgrade (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "squashfs4-dev bash-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qca-wlanfw-upgrade-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-wlanfw-upgrade-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-wlanfw-upgrade-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-wlanfw-upgrade_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "aebf55034cf7678d91bfb19875565eca95073a6b50c1066805ce5fcf31818480"
SRC_URI[ipk1.sha256sum] = "84d4e19cded8464b66ba509455cdfca410766d1577ab6ea9033b77244d11764f"
SRC_URI[ipk2.sha256sum] = "9a9cd794a7429840cbe22d7b9f40f0f290daf1dc9818e88c2d3a433eac48c0c6"
