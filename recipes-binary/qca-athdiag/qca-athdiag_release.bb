# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "QCA ATHDIAG diagnostic tool"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-athdiag "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "glibc"
PACKAGES = "qca-athdiag-dbg qca-athdiag-staticdev qca-athdiag-dev qca-athdiag-doc qca-athdiag-locale qca-athdiag"
PACKAGES_DYNAMIC = "^qca-athdiag-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/recipeinfo;beginline=1;endline=1;md5=074c813e65af3885a2ce59faf7725a0c"
SRC_URI = "file://qca-athdiag.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "75425f9b268d9539ffb8510a9f85e7e669f4dd578cfeb7bae6de3b411be2c3c8"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "glibc (>= 2.35)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qca-athdiag"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qca-athdiag-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qca-athdiag (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "glibc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qca-athdiag-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-athdiag-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-athdiag-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-athdiag_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "ce5fb2a1468731bb6147f3fb8deaa9e1a7052c1ac04fd2a497ecac009a96efd7"
SRC_URI[ipk1.sha256sum] = "b1339593efe94cc2c46d78487df061d6e3618b19c3ebc7f7ad284eb3a7ecc4dc"
SRC_URI[ipk2.sha256sum] = "9045a12e78311bea80669a26bf55fc6e359b95c6603fa565a76ecd1c8df5841c"
