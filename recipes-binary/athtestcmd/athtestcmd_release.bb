# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "athtestcmd version 1.0-r1"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r1"
PACKAGE_ARCH = "ipq52xx_64_rdk_broadband"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "athtestcmd "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "ath6kl-utils glib-2.0 glibc libnl"
PACKAGES = "athtestcmd-dbg athtestcmd-staticdev athtestcmd-dev athtestcmd-doc athtestcmd-locale athtestcmd"
PACKAGES_DYNAMIC = "^athtestcmd-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/processRsp.h.notice;md5=446a81773d7ecb56bb98dd754ef00697"
SRC_URI = "file://athtestcmd.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "f88fa823e0634d3787a00afc2ffd95d6874349c9cfaf212be19bf99ccee2efa4"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "ath6kl-utils glib-2.0 (>= 2.74.6) glibc (>= 2.35) libnl (>= 3.5.0) libnl-genl (>= 3.5.0)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "athtestcmd"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glib-2.0-dbg glibc-dbg libnl-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "athtestcmd-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "athtestcmd (= 1.0-r1)"
RRECOMMENDS:${PN}-dev = "ath6kl-utils-dev glib-2.0-dev glibc-dev libnl-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "athtestcmd-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}athtestcmd-dbg_1.0-r1_ipq52xx_64_rdk_broadband.ipk;name=ipk0;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
    ${QCOM_PREBUILT_IPK_BASE_URI}athtestcmd-dev_1.0-r1_ipq52xx_64_rdk_broadband.ipk;name=ipk1;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
    ${QCOM_PREBUILT_IPK_BASE_URI}athtestcmd_1.0-r1_ipq52xx_64_rdk_broadband.ipk;name=ipk2;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
"
SRC_URI[ipk0.sha256sum] = "bca3fb5eeac17e9927dfabffaaff27c615d2bf5e26e83d268e716fae9cf16053"
SRC_URI[ipk1.sha256sum] = "ce723aab19ca50cf95b712a56347946b4c78e80bb1d1656a81e142aa55d0e806"
SRC_URI[ipk2.sha256sum] = "6bdc9e35829b304b03571dc51a8d94ca1a635f501edf5f277d5a55cc9d9acb96"
