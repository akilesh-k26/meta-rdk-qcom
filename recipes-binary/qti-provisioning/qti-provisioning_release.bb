# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qti-provisioning version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qti-provisioning "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "glibc"
PACKAGES = "qti-provisioning-dbg qti-provisioning-staticdev qti-provisioning-dev qti-provisioning-doc qti-provisioning-locale qti-provisioning"
PACKAGES_DYNAMIC = "^qti-provisioning-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/provisioning.go;md5=c7cb9f62f3ec05330afb6acec9972b41"
SRC_URI = "file://qti-provisioning.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "150b495435e151b88029cded0357d4ddbbb5e8948e9b5ebc7657087dd8473c2c"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "glibc (>= 2.35)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qti-provisioning"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qti-provisioning-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qti-provisioning (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "qti-encrypt-dev glibc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qti-provisioning-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qti-provisioning-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qti-provisioning-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qti-provisioning_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "8d3650b455d44db06c85018a7461a1323f5ceb59c0de79b32eced12d829ea49d"
SRC_URI[ipk1.sha256sum] = "20b10be4978f89ab6c25d6faa093c6227515c8adf576fc4a4e2c0590e624682d"
SRC_URI[ipk2.sha256sum] = "707cbb6126a120390f5944774815a72fd1e5cb76a5054d9cafa33feeae5036e3"
