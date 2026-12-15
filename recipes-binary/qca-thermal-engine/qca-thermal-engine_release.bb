# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-thermal-engine version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-thermal-engine "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "bash glibc libnl"
PACKAGES = "qca-thermal-engine-dbg qca-thermal-engine-staticdev qca-thermal-engine-dev qca-thermal-engine-doc qca-thermal-engine-locale qca-thermal-engine"
PACKAGES_DYNAMIC = "^qca-thermal-engine-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/readme.txt;md5=efdb89c916061cc4e6bf269507c9c46b"
SRC_URI = "file://qca-thermal-engine.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "13ebdd690a0d9d12e16c5bda1f2bd7e8445f5d0e9b8a2145883dbe2ff7218a7e"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "glibc (>= 2.35) libnl (>= 3.5.0) libnl-genl (>= 3.5.0)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qca-thermal-engine"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg libnl-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qca-thermal-engine-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qca-thermal-engine (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "libnl-dev libpthread-stubs-dev glibc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qca-thermal-engine-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-thermal-engine-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-thermal-engine-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-thermal-engine_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "b4a884cdaeece804be8ac6d3353df7b6ad871acbba2b2a6243c2afb25d52baf6"
SRC_URI[ipk1.sha256sum] = "53e446f3aa25d7e6d3ade6ed363beeb5935ac5fbca553c76dd33dc567bb373e4"
SRC_URI[ipk2.sha256sum] = "4e045492fa7dab061d795692174abce5dd853277cd1fd23417aa54ca75352c32"
