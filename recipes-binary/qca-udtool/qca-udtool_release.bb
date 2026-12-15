# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "QTI udtool application"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-udtool "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "glibc libnl"
PACKAGES = "qca-udtool-dbg qca-udtool-staticdev qca-udtool-dev qca-udtool-doc qca-udtool-locale qca-udtool"
PACKAGES_DYNAMIC = "^qca-udtool-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/recipeinfo;beginline=1;endline=1;md5=074c813e65af3885a2ce59faf7725a0c"
SRC_URI = "file://qca-udtool.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "24e0d85442ca2aa65c242a7a55400e07715667ce76ba46a872c4fafcdc5fce25"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "libgcc libnl (>= 3.5.0) glibc (>= 2.35) libnl-genl (>= 3.5.0)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qca-udtool"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg libnl-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qca-udtool-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qca-udtool (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "libnl-dev glibc-dev libgcc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qca-udtool-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-udtool-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-udtool-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-udtool_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "d277c3edcbccb06309b21c33eb49081fa51624915584f4eb9fb62a4754be86ff"
SRC_URI[ipk1.sha256sum] = "b5298b163506e3e41f24221042976639794f02ff91e02056b04e60e7d25df969"
SRC_URI[ipk2.sha256sum] = "44bac084d9d17e9f2f0e5e34c96ff9e7f5e3b8724c4646aee74b1245eee7e254"
