# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-cfg80211 version 1.0-r0"
LICENSE = "QCA|Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-cfg80211 "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "glibc"
PACKAGES = "qca-cfg80211-dbg qca-cfg80211-staticdev qca-cfg80211-dev qca-cfg80211-doc qca-cfg80211-locale qca-cfg80211"
PACKAGES_DYNAMIC = "^qca-cfg80211-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/NOTICE;md5=cc3f3dd32d358f70b778ca17923d7643 file://licenses/generic_Proprietary;md5=0557f9d92cf58f2ccdd50f62f8ac0b28"
SRC_URI = "file://qca-cfg80211.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "8a7e6db276233f398f35cfa207dcf24e6e463f27ba2727db4a0f80a06f99af78"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "glibc (>= 2.35)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qca-cfg80211"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qca-cfg80211-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qca-cfg80211 (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "iw-dev libnl-dev pkgconfig-dev glibc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qca-cfg80211-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-cfg80211-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-cfg80211-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-cfg80211_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "9c1d1cf4f939258560cfa25a40e5ceac968d1d8cbc946c65d5d9c4d7a5f558c6"
SRC_URI[ipk1.sha256sum] = "dd5b2fddcc02d43a7ce53b6dd2a2074980d13753fa3bc905f762298c30a596d7"
SRC_URI[ipk2.sha256sum] = "38bad9c7bace7b618fd874f6b025f8886062197cd5d4a58def0076adccabb43d"
