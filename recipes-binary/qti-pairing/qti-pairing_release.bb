# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qti-pairing version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qti-pairing "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "glibc"
PACKAGES = "qti-pairing-dbg qti-pairing-staticdev qti-pairing-dev qti-pairing-doc qti-pairing-locale qti-pairing"
PACKAGES_DYNAMIC = "^qti-pairing-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/pairing.go;md5=c7cb9f62f3ec05330afb6acec9972b41"
SRC_URI = "file://qti-pairing.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "83364c0ed8c3bfa525bcc476687039c3bdc86d964dfd7eb87d0df28c64b6aec5"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "glibc (>= 2.35)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qti-pairing"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qti-pairing-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qti-pairing (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "qti-encrypt-dev glibc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qti-pairing-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qti-pairing-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qti-pairing-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qti-pairing_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "2f677569409da958307f4672bb2195a5290f60b8d0e1111972c58ac0607bf817"
SRC_URI[ipk1.sha256sum] = "61fd15920a96a1ed413405d0ea3bc8e97c7c34981b7785154d066b1f64420768"
SRC_URI[ipk2.sha256sum] = "d8d4ee7ff5605c8087cc869aefa88bc91842dab3f53dac90ace8651d76fe2feb"
