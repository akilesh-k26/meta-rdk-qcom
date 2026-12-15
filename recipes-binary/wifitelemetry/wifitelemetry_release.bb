# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "Qualcomm Wi-Fi telemetry userspace tool"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "wifitelemetry "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "glibc libbsd libnl"
PACKAGES = "wifitelemetry-dbg wifitelemetry-staticdev wifitelemetry-dev wifitelemetry-doc wifitelemetry-locale wifitelemetry"
PACKAGES_DYNAMIC = "^wifitelemetry-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/recipeinfo;beginline=1;endline=1;md5=074c813e65af3885a2ce59faf7725a0c"
SRC_URI = "file://wifitelemetry.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "8fd55abb0871fd5ad301f98a3e285d06b47f87c5de0abf8ae8dd0fef67973a9a"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "libnl (>= 3.5.0) glibc (>= 2.35) libbsd (>= 0.8.2) libnl-genl (>= 3.5.0)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "wifitelemetry"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg libbsd-dbg libnl-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "wifitelemetry-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "wifitelemetry (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "libbsd-dev libnl-dev glibc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "wifitelemetry-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}wifitelemetry-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}wifitelemetry-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}wifitelemetry_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "0d36d1028895c84421bf1fbb394da92f5eb45e909f60c6194e2400f017bba0da"
SRC_URI[ipk1.sha256sum] = "1bfa84da6c7f507e9114f0978d966d7e31d6932de4c3d9e3d6be88fcc3899b40"
SRC_URI[ipk2.sha256sum] = "bba0eaa87a05434ae4c4aae589601c3f2ada9b6cce4453e80135968233224395"
