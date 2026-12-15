# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qti-encrypt version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qti-encrypt "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "glibc"
PACKAGES = "qti-encrypt-dbg qti-encrypt-staticdev qti-encrypt-dev qti-encrypt-doc qti-encrypt-locale qti-encrypt"
PACKAGES_DYNAMIC = "^qti-encrypt-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/encrypt.go;md5=c7cb9f62f3ec05330afb6acec9972b41"
SRC_URI = "file://qti-encrypt.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "6b846bef77e1179e596d52b8b5def7fefd7800783790d87197cbfd15fc6501d7"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "glibc (>= 2.35)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qti-encrypt"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qti-encrypt-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qti-encrypt (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "glib-2.0-dev openssl-dev glibc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qti-encrypt-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qti-encrypt-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qti-encrypt-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qti-encrypt_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "713517685de4f16ed282cde6cd324dd6e9c7a91853845bc9277fefc81c9b45d8"
SRC_URI[ipk1.sha256sum] = "e32f9f07f382fb5f61ae682302f89549d1e18f6b0367391f9550a82edc82920b"
SRC_URI[ipk2.sha256sum] = "a97e66ef35fc98b3f59d83d01881f0308697c0f8b9bbc17ca757026e7cc96abf"
