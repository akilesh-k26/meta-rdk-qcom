# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "minidump version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "minidump "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "bash glibc"
PACKAGES = "minidump-dbg minidump-staticdev minidump-dev minidump-doc minidump-locale minidump"
PACKAGES_DYNAMIC = "^minidump-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/dump2emmc;md5=adbfce252970afc22bc47a53210c0a7b"
SRC_URI = "file://minidump.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "1a1984a71b468a1c366872ef86f7f2250bf4017cbb0b2b785ae65b551b3b46fc"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "glibc (>= 2.35)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "minidump"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "minidump-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "minidump (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "glibc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "minidump-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}minidump-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}minidump-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}minidump_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "42dfb6d241e6d9a6360776828406a93f45363d1aeb79833a121f28c8e3a74abe"
SRC_URI[ipk1.sha256sum] = "7cd6f054c18f50e0d4cc8261e1af78a37c3bfa76aff79a4edaa5df7423c31e04"
SRC_URI[ipk2.sha256sum] = "6cc09edf21dac43ed53841ce8363851756856fb95fcade6765f66b2f04992d44"
