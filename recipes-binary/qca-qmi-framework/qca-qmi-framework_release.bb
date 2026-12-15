# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-qmi-framework version 1.0-r0"
LICENSE = "Qualcomm_Technology_Inc_Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-qmi-framework "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "glibc"
PACKAGES = "qca-qmi-framework-qrtr qca-qmi-framework-dbg qca-qmi-framework-staticdev qca-qmi-framework-dev qca-qmi-framework-doc qca-qmi-framework-locale qca-qmi-framework"
PACKAGES_DYNAMIC = "^qca-qmi-framework-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/configure.ac;md5=8a30fe13c53e0eb3cd40572ff9b39f60"
SRC_URI = "file://qca-qmi-framework.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "43b447814ec47aac9b138cb8be1a2f77810a1426db52398ccda8974370590946"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "glibc (>= 2.35)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qca-qmi-framework"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qca-qmi-framework-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qca-qmi-framework (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "glibc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qca-qmi-framework-dev"
ALLOW_EMPTY:${PN}-dev = "1"
RDEPENDS:${PN}-qrtr = "glibc (>= 2.35)"
RRECOMMENDS:${PN}-qrtr = ""
RPROVIDES:${PN}-qrtr = ""
RREPLACES:${PN}-qrtr = ""
RCONFLICTS:${PN}-qrtr = ""
PKG:${PN}-qrtr = "qca-qmi-framework-qrtr"
ALLOW_EMPTY:${PN}-qrtr = ""

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-qmi-framework-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-qmi-framework-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-qmi-framework-qrtr_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-qmi-framework_1.0-r0_aarch64.ipk;name=ipk3;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "91c496ebbfa0f8045df7a7b8583212ab9596b73640dae74394ae96a1b82c80ea"
SRC_URI[ipk1.sha256sum] = "2ab71fe89dbfcd28ab9cc577dc1cb93367b780547eb4f1ba935348281540a991"
SRC_URI[ipk2.sha256sum] = "51955e4b7c1d5871fa835ade190833960f7e7bad601da82bb32bfdb5c81497e9"
SRC_URI[ipk3.sha256sum] = "16f5a30ff2f8d29aad899499ac32ff86200f14795173d7707e9fb03825e91b44"
