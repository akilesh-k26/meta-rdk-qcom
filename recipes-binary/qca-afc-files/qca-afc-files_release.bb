# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-afc-files version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-afc-files "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "bash"
PACKAGES = "qca-afc-files-dbg qca-afc-files-staticdev qca-afc-files-dev qca-afc-files-doc qca-afc-files-locale qca-afc-files"
PACKAGES_DYNAMIC = "^qca-afc-files-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/pairing.init;md5=8a2a026f859dbd0a2108b1a681593179"
SRC_URI = "file://qca-afc-files.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "1fffb01a704dfa45c4b5110f20ecb5e3fdbbabca00f7f939840fd0941c988848"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = ""
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qca-afc-files"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = ""
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qca-afc-files-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qca-afc-files (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = ""
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qca-afc-files-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-afc-files-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-afc-files-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-afc-files_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "b07583845c652d9b5b4d52cf04126e0a416b5b0e814341357adb74cb1272f755"
SRC_URI[ipk1.sha256sum] = "0d31c633db6a657d6b7dae6740b25d97f7ccbd52d99184569aed4c2bd592d828"
SRC_URI[ipk2.sha256sum] = "9bbf80549ae408cbae2d122d394fe8ec4cc1480294a1ede54bff016f3d648d53"
