# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-cfr-tools version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-cfr-tools "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "glibc"
PACKAGES = "qca-cfr-tools-dbg qca-cfr-tools-staticdev qca-cfr-tools-dev qca-cfr-tools-doc qca-cfr-tools-locale qca-cfr-tools"
PACKAGES_DYNAMIC = "^qca-cfr-tools-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/cfr_test_app.c.notice;md5=47fb0c5166e256e150083f546cf52a85"
SRC_URI = "file://qca-cfr-tools.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "4392869af6a37755a3eab8febb87c3908d72593e5b828ded439b166512c343cd"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "glibc (>= 2.35)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qca-cfr-tools"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qca-cfr-tools-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qca-cfr-tools (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "open-mac80211-dev glibc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qca-cfr-tools-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-cfr-tools-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-cfr-tools-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-cfr-tools_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "f8100a574ad83fd4c3e096fc28bcd1490a1a13981f85663b8ae2b72243b12c4b"
SRC_URI[ipk1.sha256sum] = "5599dae915f00bb8406d32ca2911c8205f6f343671033fb8bb194b31dc04e705"
SRC_URI[ipk2.sha256sum] = "a776440728227bca30817240178d68476d82481b59d7b1d2cd72d9149ec0094d"
