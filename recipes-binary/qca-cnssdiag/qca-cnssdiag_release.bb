# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-cnssdiag version 1.0-r0"
LICENSE = "QCA|Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-cnssdiag "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "common-headers glibc libnl qca-diag"
PACKAGES = "qca-cnssdiag-dbg qca-cnssdiag-staticdev qca-cnssdiag-dev qca-cnssdiag-doc qca-cnssdiag-locale qca-cnssdiag"
PACKAGES_DYNAMIC = "^qca-cnssdiag-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/NOTICE;md5=cc3f3dd32d358f70b778ca17923d7643 file://licenses/generic_Proprietary;md5=0557f9d92cf58f2ccdd50f62f8ac0b28"
SRC_URI = "file://qca-cnssdiag.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "9de029485354350a1828365b2e937b9e291c12ac16e40b7a9e24281277977037"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "qca-diag (>= 1.0) glibc (>= 2.35) libnl (>= 3.5.0) libnl-genl (>= 3.5.0)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qca-cnssdiag"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg libnl-dbg qca-diag-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qca-cnssdiag-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qca-cnssdiag (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "common-headers-dev libnl-dev pkgconfig-dev qca-diag-dev glibc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qca-cnssdiag-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-cnssdiag-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-cnssdiag-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-cnssdiag_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "f0a67672727e6bfb0d764e1b459bb022a287aa47c3ba4a5ce00698adb03d271e"
SRC_URI[ipk1.sha256sum] = "b0ad1ed3ba34beec90826e37ae10a3149eca7a8ea53b6736193001b78cc00f30"
SRC_URI[ipk2.sha256sum] = "0a1a8bc3ebdd27cd404046159017c8bd0a243609c0fe099ea90f3d82121c6dde"
