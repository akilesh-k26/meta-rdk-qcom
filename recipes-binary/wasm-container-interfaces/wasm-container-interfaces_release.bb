# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "Framework to communicate between userspace wasm applications and AI orchestrator/Peripherals"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "ipq52xx_64_rdk_broadband"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "wasm-container-interfaces "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "glibc libcbor wasm-micro-runtime"
PACKAGES = "wasm-container-interfaces wasm-container-interfaces-dbg"
PACKAGES_DYNAMIC = "^wasm-container-interfaces-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/license_manager.h.notice;md5=1d2126e480647b9bb838a529a60d13f4"
SRC_URI = "file://wasm-container-interfaces.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "7b391569b5902b803f168aa3970c92c98844f78e163920b8fadcf0ed4c0def4b"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "glibc (>= 2.35) libcbor (>= 1.0) wasm-micro-runtime (>= 1.3.2)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "wasm-container-interfaces"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg libcbor-dbg wasm-micro-runtime-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "wasm-container-interfaces-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}wasm-container-interfaces-dbg_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk0;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
    ${QCOM_PREBUILT_IPK_BASE_URI}wasm-container-interfaces_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk1;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
"
SRC_URI[ipk0.sha256sum] = "1187f012271c7842dd8771e6369a6325cb714bb314bbc5ab021a907db55343a0"
SRC_URI[ipk1.sha256sum] = "7ef47f9d94a5b867fb123e94b67989c6104eae3d529d2740dfd5aa424bba26c0"
