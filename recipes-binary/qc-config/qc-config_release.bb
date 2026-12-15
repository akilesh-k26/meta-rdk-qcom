# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qc-config version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
INCOMPATIBLE_LICENSE = "LGPL-3.0-or-later LGPL-3.0-only GPL-3.0-or-later GPL-3.0-only"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qc-config "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "glibc"
PACKAGES = "qc-config-dbg qc-config-staticdev qc-config-dev qc-config-doc qc-config-locale qc-config"
PACKAGES_DYNAMIC = "^qc-config-locale-.*"
RDEPENDS:${PN} = "glibc (>= 2.35)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qc-config"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qc-config-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qc-config (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "glibc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qc-config-dev"
ALLOW_EMPTY:${PN}-dev = "1"
LIC_FILES_CHKSUM = "file://licenses/copyright;md5=0a674a878fe6f6c9e1261ae3767efebd"
SRC_URI = "file://qc-config.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "05d97b52be06fbd5ee5049718f39cac7a6f1756e6ec332b57bb4b13a806ddb01"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qc-config-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qc-config-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qc-config_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "a05a643060286cb3d6c4083c0dd5864a0c71e484b6077abdcaa5d2c2596515e3"
SRC_URI[ipk1.sha256sum] = "984e276730273330451f5418a1d0cb214d8b42de0606a97aa132572f8289771b"
SRC_URI[ipk2.sha256sum] = "43303fc27f901c9ff80847e1b5e33e05332413cf6b87c21db444f427ef231116"
