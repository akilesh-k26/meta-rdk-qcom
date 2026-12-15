# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "Userspace application for device package_manager_agent"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r1"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "package-manager-agent "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "curl gcc-runtime glibc json-c libgcc"
PACKAGES = "package-manager-agent-dbg package-manager-agent-staticdev package-manager-agent-dev package-manager-agent-doc package-manager-agent-locale package-manager-agent"
PACKAGES_DYNAMIC = "^package-manager-agent-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/package_manager.h.notice;md5=b5f624379f81e1249e3f3361a3b53f36"
SRC_URI = "file://package-manager-agent.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "60649bdd61d98f2e8c1441794ad7e383e8380c1d484fe031b45002997bd27bdd"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "json-c (>= 0.15) libcurl (>= 7.82.0) libstdc++ (>= 11.3.0) glibc (>= 2.35) libgcc (>= 11.3.0)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "package-manager-agent"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg json-c-dbg libgcc-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "package-manager-agent-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "package-manager-agent (= 1.0-r1)"
RRECOMMENDS:${PN}-dev = "curl-dev json-c-dev glibc-dev libgcc-dev libstdc++-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "package-manager-agent-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}package-manager-agent-dbg_1.0-r1_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}package-manager-agent-dev_1.0-r1_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}package-manager-agent_1.0-r1_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "924e395b634e712821fa14129bdb31f0817794c38a560befb9b08a34cc4ce813"
SRC_URI[ipk1.sha256sum] = "73bcb1d3bc408f4ba812fdb5836bc13d8598457cefafd0986beed69bc1b1cc23"
SRC_URI[ipk2.sha256sum] = "0367e189d0568bed154fcf327639f9a0371cfba835b7681d0c392658cb24c58d"
