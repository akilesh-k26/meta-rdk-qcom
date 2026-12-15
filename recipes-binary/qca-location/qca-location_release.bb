# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-location version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-location "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "gcc-runtime glibc libgcc"
PACKAGES = "qca-location-dbg qca-location-staticdev qca-location-dev qca-location-doc qca-location-locale qca-location"
PACKAGES_DYNAMIC = "^qca-location-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/location.cpp.notice;md5=c7cb9f62f3ec05330afb6acec9972b41"
SRC_URI = "file://qca-location.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "006cecaec7f3d04e4126adf4cfb202f54ceec4f941a802177b349c4d971a90d6"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "glibc (>= 2.35) libgcc (>= 11.3.0) libstdc++ (>= 11.3.0)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qca-location"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg libgcc-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qca-location-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qca-location (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "curl-dev glib-2.0-dev qti-encrypt-dev glibc-dev libgcc-dev libstdc++-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qca-location-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-location-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-location-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-location_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "34e3abe0902e3fab3a81b49a3dd759efc48e4816a4e9e9c6a2d3d56da2a36642"
SRC_URI[ipk1.sha256sum] = "f776b2a3c076dd1da085da806d1ea2a6e72fd114243e3ed244b86ff023fe66e5"
SRC_URI[ipk2.sha256sum] = "021218c8ae058f58107df9f6394c5467032806ce8f0517b89bf425d6510b6474"
