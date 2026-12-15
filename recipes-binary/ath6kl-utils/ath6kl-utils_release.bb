# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "ath6kl-utils version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "ipq52xx_64_rdk_broadband"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "ath6kl-utils "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "glibc libnl"
PACKAGES = "ath6kl-utils-dbg ath6kl-utils-staticdev ath6kl-utils-dev ath6kl-utils-doc ath6kl-utils-locale ath6kl-utils"
PACKAGES_DYNAMIC = "^ath6kl-utils-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/service.cpp.notice;md5=9f797a37f463ae8da520296a620f4802"
SRC_URI = "file://ath6kl-utils.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "b164981f0805cea0829be99e333753e6d3611d9edf8b7c89f8a9fa11547dfb48"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "glibc (>= 2.35) libnl (>= 3.5.0) libnl-genl (>= 3.5.0)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "ath6kl-utils"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg libnl-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "ath6kl-utils-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "ath6kl-utils (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "libnl-dev glibc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "ath6kl-utils-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}ath6kl-utils-dbg_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk0;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
    ${QCOM_PREBUILT_IPK_BASE_URI}ath6kl-utils-dev_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk1;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
    ${QCOM_PREBUILT_IPK_BASE_URI}ath6kl-utils_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk2;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
"
SRC_URI[ipk0.sha256sum] = "ce74938420b38af4782559c2dcef007565d97ffe91982485a5b5e01284c2d1f9"
SRC_URI[ipk1.sha256sum] = "49ba3109ef356d7421f8154c2d805e1d17674b6fbf4d77acfcad44a4b9bbd61a"
SRC_URI[ipk2.sha256sum] = "64d6da78546bd225797d2c39ff4c0d236bb0a17c9cba2327d410c7d559e25a43"
