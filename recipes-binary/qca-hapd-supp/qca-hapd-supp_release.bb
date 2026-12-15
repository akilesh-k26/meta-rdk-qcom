# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-hapd-supp version 1.0-r0"
LICENSE = "QCA|Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "ipq52xx_64_rdk_broadband"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-hapd-supp "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "glibc libmnl libnl openssl"
PACKAGES = "qca-hapd-supp-dbg qca-hapd-supp-staticdev qca-hapd-supp-dev qca-hapd-supp-doc qca-hapd-supp-locale qca-hapd-supp"
PACKAGES_DYNAMIC = "^qca-hapd-supp-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/CONTRIBUTIONS;md5=6600855fe28a54d79f6e8d4a12a947ba file://licenses/generic_Proprietary;md5=0557f9d92cf58f2ccdd50f62f8ac0b28"
SRC_URI = "file://qca-hapd-supp.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "6ce2855afa1ca759481f2ca97eef7aede2f823195a3d3b4e5ce24113e2f6a1fd"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "glibc (>= 2.35) libcrypto (>= 3.0.5) libmnl (>= 1.0.4) libnl (>= 3.5.0) libnl-genl (>= 3.5.0) libssl (>= 3.0.5)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qca-hapd-supp"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg libmnl-dbg libnl-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qca-hapd-supp-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qca-hapd-supp (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "libmnl-dev libnftnl-dev libnl-dev openssl-dev pkgconfig-dev zlib-dev glibc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qca-hapd-supp-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-hapd-supp-dbg_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk0;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-hapd-supp-dev_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk1;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-hapd-supp_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk2;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
"
SRC_URI[ipk0.sha256sum] = "66b20c008023066089dce4533c8251b63d600bb02b7250a30ec37fd5557b52b8"
SRC_URI[ipk1.sha256sum] = "58ff5aa9134ab0cacfd345a8548a368d71f1f6a1eac679def22a742a119bf22c"
SRC_URI[ipk2.sha256sum] = "ee2859ec27c2fa5e442d7599800297c0be6d542bd8428291360bd9399946fb8c"
