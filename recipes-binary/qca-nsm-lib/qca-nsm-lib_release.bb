# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-nsm-lib version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "ipq52xx_64_rdk_broadband"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-nsm-lib "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "glibc libnl"
PACKAGES = "qca-nsm-lib-dbg qca-nsm-lib-staticdev qca-nsm-lib-dev qca-nsm-lib-doc qca-nsm-lib-locale qca-nsm-lib kernel-module-qca-nsm-lib"
PACKAGES_DYNAMIC = "^qca-nsm-lib-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/sal_nsm.c.notice;md5=7353f305f7f3b825dbd4ecb925aed8cc"
SRC_URI = "file://qca-nsm-lib.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "29d0c64e551ce5b290c54fdbee2e07191ad44abd55743f09f719476ca5b7b90c"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "glibc (>= 2.35) libnl (>= 3.5.0) libnl-genl (>= 3.5.0)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qca-nsm-lib"
ALLOW_EMPTY:${PN} = "1"
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg libnl-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qca-nsm-lib-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qca-nsm-lib (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "libnl-dev qca-nss-nsm-dev glibc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qca-nsm-lib-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-nsm-lib-dbg_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk0;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-nsm-lib-dev_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk1;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-nsm-lib_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk2;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
"
SRC_URI[ipk0.sha256sum] = "9b9ecf51c53bbc40b6d240c464b9425cbcbe7f137e4f1aa55e9a2cce3d0debda"
SRC_URI[ipk1.sha256sum] = "e192c4ba58d8e8e072a028d3d9149a7d3cd8395ff98e31d2ad39f8cfaff1375a"
SRC_URI[ipk2.sha256sum] = "038bf8195f6ebcd27d54a0efedc7b4c9bc4b6ac4d4629bc49578c4da3771e2a2"
