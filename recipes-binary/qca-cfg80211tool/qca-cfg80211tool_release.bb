# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-cfg80211tool version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-cfg80211tool "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "glibc libnl libxml2"
PACKAGES = "qca-cfg80211tool-dbg qca-cfg80211tool-staticdev qca-cfg80211tool-dev qca-cfg80211tool-doc qca-cfg80211tool-locale qca-cfg80211tool"
PACKAGES_DYNAMIC = "^qca-cfg80211tool-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/NOTICE;md5=00b9990aa1cf76413e0e7d987f001ffc"
SRC_URI = "file://qca-cfg80211tool.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "7f76a2fe64173a6981b1bfe1cd54f2b03bf51e1686bb1614c283162d04645b8a"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "glibc (>= 2.35) libnl (>= 3.5.0) libnl-genl (>= 3.5.0) libxml2 (>= 2.9.14)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qca-cfg80211tool"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg libnl-dbg libxml2-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qca-cfg80211tool-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qca-cfg80211tool (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "iw-dev libnl-dev libxml2-dev open-mac80211-dev pkgconfig-dev glibc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qca-cfg80211tool-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-cfg80211tool-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-cfg80211tool-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-cfg80211tool_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "47d601727ce56e09761c0938225b68b805557795dc9db8a63ccc61d024984503"
SRC_URI[ipk1.sha256sum] = "7e55e74b943dfefad83b72948fe4c7f9811b49cb03512b9c61dcd54513f4821c"
SRC_URI[ipk2.sha256sum] = "7bea2d0083aedd8fff8040a0175ee0a3a9e2ea22b34bc903b5a82803b90bd3c2"
