# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-diag version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-diag "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "bash common-headers glibc"
PACKAGES = "qca-diag-dbg qca-diag-staticdev qca-diag-dev qca-diag-doc qca-diag-locale qca-diag"
PACKAGES_DYNAMIC = "^qca-diag-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/qdss_setup.sh;md5=21c93c5dc9fe997ee96b4b5acc1d4ac6"
SRC_URI = "file://qca-diag.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "24526441a76d0b61abb142b1ab5a118e80cf6c615f474840e0ffde190deb3ff6"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "bash glibc (>= 2.35)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qca-diag"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qca-diag-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qca-diag (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "common-headers-dev qca-qmi-framework-dev bash-dev glibc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qca-diag-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-diag-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-diag-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-diag_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "107eb051451563540cb1c0a858760ff62b0019005d3574349058bcf98f3a28da"
SRC_URI[ipk1.sha256sum] = "0b08430ba7bf0be419a0186a8fe71e89f808946d32b37e2ee47a902c0502d350"
SRC_URI[ipk2.sha256sum] = "cd8a1b1522e087987a3a0d71cbd9f6aed70d04b13013da1c0fc82a5bb99527e2"
