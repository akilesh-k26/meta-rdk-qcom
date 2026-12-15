# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-nsm-app version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "ipq52xx_64_rdk_broadband"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-nsm-app "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "glibc qca-nsm-lib"
PACKAGES = "qca-nsm-app-dbg qca-nsm-app-staticdev qca-nsm-app-dev qca-nsm-app-doc qca-nsm-app-locale qca-nsm-app kernel-module-qca-nsm-app"
PACKAGES_DYNAMIC = "^qca-nsm-app-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/nsm-app.c.notice;md5=35ba5cac67a382f62345d2023f08c59b"
SRC_URI = "file://qca-nsm-app.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "2f8d64ecc359942291fece450090c3b6b8163b35404aea4688056b32ffa44b7c"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "glibc (>= 2.35) qca-nsm-lib (>= 1.0)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qca-nsm-app"
ALLOW_EMPTY:${PN} = "1"
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg qca-nsm-lib-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qca-nsm-app-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qca-nsm-app (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "qca-nsm-lib-dev glibc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qca-nsm-app-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-nsm-app-dbg_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk0;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-nsm-app-dev_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk1;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-nsm-app_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk2;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
"
SRC_URI[ipk0.sha256sum] = "68c7368abc0c270c1a44677904e00367816f833897356eadb241cb3d078e412c"
SRC_URI[ipk1.sha256sum] = "65535bb192ded10bd2971e0a4ccc4c4fe0283cbd65cf7be0829a0ac7fb861e9e"
SRC_URI[ipk2.sha256sum] = "3405b5c92ca14a6bd1c419ffad83645ac202db5cf6bccfd7c9bb3886e2b92c3b"
