# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-wifi-scripts version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-wifi-scripts "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "bash"
PACKAGES = "qca-wifi-scripts-dbg qca-wifi-scripts-staticdev qca-wifi-scripts-dev qca-wifi-scripts-doc qca-wifi-scripts-locale qca-wifi-scripts"
PACKAGES_DYNAMIC = "^qca-wifi-scripts-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/functions.sh;md5=99cd46f5f834d25cb058ffa3ba8569ca"
SRC_URI = "file://qca-wifi-scripts.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "f1dd41e67679d0fdf5497f6eef64d3f22a5721118eebe3acc724dfa0dba328a3"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = ""
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qca-wifi-scripts"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = ""
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qca-wifi-scripts-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qca-wifi-scripts (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = ""
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qca-wifi-scripts-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-wifi-scripts-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-wifi-scripts-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-wifi-scripts_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "72e82019464532ac52681ec98ee8038d0fbf0ed6080958cde9751ba6775ce786"
SRC_URI[ipk1.sha256sum] = "467a24d6c700bac1df150aaf5070cf51aa051621432bf85729efa1d345ca41ae"
SRC_URI[ipk2.sha256sum] = "d35dfeac1f958c69fab984af424e512d201beb0872639e1661509a1bd85d3651"
