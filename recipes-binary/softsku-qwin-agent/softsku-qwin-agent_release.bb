# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "SoftSKU QWIN Agent"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "ipq52xx_64_rdk_broadband"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "softsku-qwin-agent "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "bash curl gcc-runtime glibc json-c libcbor libgcc qti-softsku-license-loader-libs softsku-sdk"
PACKAGES = "softsku-qwin-agent-dbg softsku-qwin-agent-staticdev softsku-qwin-agent-dev softsku-qwin-agent-doc softsku-qwin-agent-locale softsku-qwin-agent"
PACKAGES_DYNAMIC = "^softsku-qwin-agent-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/softsku_qwin_agent.h.notice;md5=814471611e9358416d4234b5281c8714"
SRC_URI = "file://softsku-qwin-agent.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "a8d4a3121878b3ffad0c09afd73ea45cefb27b76f3753d7437f15370be5d4b34"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "qti-softsku-license-loader-libs softsku-sdk (>= 1.0) glibc (>= 2.35) json-c (>= 0.15) libcbor (>= 1.0) libcurl (>= 7.82.0) libgcc (>= 11.3.0) libstdc++ (>= 11.3.0)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "softsku-qwin-agent"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg json-c-dbg libcbor-dbg libgcc-dbg softsku-sdk-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "softsku-qwin-agent-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "softsku-qwin-agent (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "curl-dev json-c-dev libcbor-dev qti-softsku-license-loader-libs-dev softsku-sdk-dev glibc-dev libgcc-dev libstdc++-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "softsku-qwin-agent-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}softsku-qwin-agent-dbg_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk0;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
    ${QCOM_PREBUILT_IPK_BASE_URI}softsku-qwin-agent-dev_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk1;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
    ${QCOM_PREBUILT_IPK_BASE_URI}softsku-qwin-agent_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk2;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
"
SRC_URI[ipk0.sha256sum] = "502844af97292ea0eecde6b015c79322c5041c3cccb0aa1f5193a7bddcdf0433"
SRC_URI[ipk1.sha256sum] = "3a33bb6444dff124837d31567e9fc0745754e3793ab0963f21d372879371b6ea"
SRC_URI[ipk2.sha256sum] = "ef38ab56b7d933526c892f2e7f70bd9f918e5b65518eaffdeb0dc4e49f78276a"
