# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "SoftSKU SDK Library"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "softsku-sdk "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "glibc"
PACKAGES = "softsku-sdk-dbg softsku-sdk-staticdev softsku-sdk-dev softsku-sdk-doc softsku-sdk-locale softsku-sdk"
PACKAGES_DYNAMIC = "^softsku-sdk-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/softsku_sdk.h.notice;md5=b5f624379f81e1249e3f3361a3b53f36"
SRC_URI = "file://softsku-sdk.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "3ab0150e038d4b52bf009f5d64f828b765dc4d9eaa8ac160c11967726728e1d4"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "glibc (>= 2.35)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "softsku-sdk"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "softsku-sdk-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "softsku-sdk (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "curl-dev glibc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "softsku-sdk-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}softsku-sdk-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}softsku-sdk-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}softsku-sdk_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "7004b660a7ec04509600c4afca62b1cd9b69b52ed85e284a95d7943e6f3aca5f"
SRC_URI[ipk1.sha256sum] = "c332949a3125937d12c371fa2ae68dc2b74a8d9db99e770a5d28a829a292d04c"
SRC_URI[ipk2.sha256sum] = "ecdd6ffdc3b540e9521a9ab597ad0290dfaa27c626443e289f1b5b049432f88a"
