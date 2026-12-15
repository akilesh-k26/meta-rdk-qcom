# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "common-headers version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "common-headers "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += ""
PACKAGES = "common-headers-dbg common-headers-staticdev common-headers-dev common-headers-doc common-headers-locale common-headers"
PACKAGES_DYNAMIC = "^common-headers-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/target.h.notice;md5=a9fc785c81a36346265be334194f5637"
SRC_URI = "file://common-headers.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "6e04231b3d076c52bb7a422829aaa258a6a4f4d5e035a420fa26ade959007b94"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = ""
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "common-headers-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "common-headers (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = ""
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "common-headers-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}common-headers-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}common-headers-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "c9747e7d7f7a76925d08a7a96534541a29a86ab0a741a39b83672f07880b16b3"
SRC_URI[ipk1.sha256sum] = "813566a3f9c32e0a47c2daf8d05367cceae29fb26da4ababff8f26358c25d579"
