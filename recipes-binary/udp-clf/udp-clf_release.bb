# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "udp-clf version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "ipq52xx_64_rdk_broadband"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "udp-clf "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "bash glibc qca-sal-rule"
PACKAGES = "udp-clf-dbg udp-clf-staticdev udp-clf-dev udp-clf-doc udp-clf-locale udp-clf"
PACKAGES_DYNAMIC = "^udp-clf-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/udp_clf.c.notice;md5=1d2126e480647b9bb838a529a60d13f4"
SRC_URI = "file://udp-clf.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "3317221ea11585c125fae4f45bc7a8036b23c0a44c03c158f29b7b7ed4bfc86a"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "glibc (>= 2.35) qca-sal-rule (>= 1.0)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "udp-clf"
ALLOW_EMPTY:${PN} = "1"
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg qca-sal-rule-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "udp-clf-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "udp-clf (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "qca-sal-rule-dev glibc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "udp-clf-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}udp-clf-dbg_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk0;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
    ${QCOM_PREBUILT_IPK_BASE_URI}udp-clf-dev_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk1;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
    ${QCOM_PREBUILT_IPK_BASE_URI}udp-clf_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk2;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
"
SRC_URI[ipk0.sha256sum] = "929b5245b3add200c78f98d22aabb816de2c4ce0b0ea77a3481008e98ad44bbd"
SRC_URI[ipk1.sha256sum] = "f268ee20f3dd0b2b7af3c5d1083a5bb4f0e61268cb7a54e775930b1952416856"
SRC_URI[ipk2.sha256sum] = "0c1223f16bb83ba2e7611324f7f8b67b4f658d17dd9b9158dcf79d78ac9a3ff1"
