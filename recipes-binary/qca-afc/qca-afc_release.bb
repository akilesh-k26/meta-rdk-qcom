# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-afc version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-afc "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "bash curl gcc-runtime glibc json-c libgcc qca-location"
PACKAGES = "qca-afc-dbg qca-afc-staticdev qca-afc-dev qca-afc-doc qca-afc-locale qca-afc"
PACKAGES_DYNAMIC = "^qca-afc-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/afc.h.notice;md5=c7cb9f62f3ec05330afb6acec9972b41"
SRC_URI = "file://qca-afc.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "f7b7fb79902a2a847484e8cc91fa8c092176c8c975f36ca1e9aceff877da616a"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "qca-cfg80211 glibc (>= 2.35) json-c (>= 0.15) libcurl (>= 7.82.0) libgcc (>= 11.3.0) libstdc++ (>= 11.3.0) qca-location (>= 1.0)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qca-afc"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg json-c-dbg libgcc-dbg qca-location-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qca-afc-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qca-afc (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "curl-dev json-c-dev libnl-dev qca-cfg80211-dev qca-location-dev glibc-dev libgcc-dev libstdc++-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qca-afc-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-afc-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-afc-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-afc_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "bf580439b5914b7f1a5eeda6cf16f7636f6391107320510eb40bc20be863f238"
SRC_URI[ipk1.sha256sum] = "defd093ccbea39f612d0b8f14858d5980af4ca551cd30c00695ad4ab7509b71c"
SRC_URI[ipk2.sha256sum] = "1b650ecf6d15a26e40484236a65de25bb0a1918c3d700470ea121da1e7627710"
