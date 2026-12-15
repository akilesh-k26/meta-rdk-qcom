# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-hapd-supp-macsec version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "ipq52xx_64_rdk_broadband"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-hapd-supp-macsec "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "bash glibc libmnl libnl openssl qca-macsec"
PACKAGES = "qca-hapd-supp-macsec-dbg qca-hapd-supp-macsec-staticdev qca-hapd-supp-macsec-dev qca-hapd-supp-macsec-doc qca-hapd-supp-macsec-locale qca-hapd-supp-macsec"
PACKAGES_DYNAMIC = "^qca-hapd-supp-macsec-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/CONTRIBUTIONS;md5=6600855fe28a54d79f6e8d4a12a947ba"
SRC_URI = "file://qca-hapd-supp-macsec.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "59f246d2597aa881bc94073b2ade4d2692952d5ece7eb4cf23fe2cede9b1b96e"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "qca-hapd-supp qca-macsec glibc (>= 2.35) libcrypto (>= 3.0.5) libmnl (>= 1.0.4) libnl (>= 3.5.0) libnl-genl (>= 3.5.0) libnl-route (>= 3.5.0) libssl (>= 3.0.5)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qca-hapd-supp-macsec"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg libmnl-dbg libnl-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qca-hapd-supp-macsec-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qca-hapd-supp-macsec (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "libmnl-dev libnl-dev openssl-dev qca-macsec-dev glibc-dev qca-hapd-supp-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qca-hapd-supp-macsec-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-hapd-supp-macsec-dbg_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk0;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-hapd-supp-macsec-dev_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk1;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-hapd-supp-macsec_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk2;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
"
SRC_URI[ipk0.sha256sum] = "2ff9e89d3d97ea57e749dc73ac34a831ad1a7640f46448747c33d01c05474aae"
SRC_URI[ipk1.sha256sum] = "62f61bebe545f58a06bdca5076fed8a7e581e8ccce47dcdc4ae203b53c44a26a"
SRC_URI[ipk2.sha256sum] = "2d3dee7fb0705ac75df0332ea198ec94aabe128f126aff628f1c9de1cfa905ce"
