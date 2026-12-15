# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "diag-router version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "diag-router "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "bash common-headers glibc qca-qmi-framework"
PACKAGES = "diag-router-dbg diag-router-staticdev diag-router-dev diag-router-doc diag-router-locale diag-router"
PACKAGES_DYNAMIC = "^diag-router-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/diag-router.init;md5=0d464c536d1708941202656638761c3f"
SRC_URI = "file://diag-router.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "7a838c43255cbea55b2160c518329e5cafea6a05169e4d64950d2d8e2090401f"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "bash glibc (>= 2.35) qca-qmi-framework-qrtr (>= 1.0)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "diag-router"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "diag-router-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "diag-router (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "common-headers-dev qca-qmi-framework-dev bash-dev glibc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "diag-router-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}diag-router-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}diag-router-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}diag-router_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "05d55cecf7bdd1147c70401fc86ea312a77b6c74786ab14afa005baf04389555"
SRC_URI[ipk1.sha256sum] = "fdc0e030f8071772a5628bebc5397d60ed33bcade9b2efdc8b4c3333df03cdde"
SRC_URI[ipk2.sha256sum] = "12c0ce4b61cf9ae9eb1422c9c8c85f7c9ae4b41ec087d3a3c32e6237895262cb"
