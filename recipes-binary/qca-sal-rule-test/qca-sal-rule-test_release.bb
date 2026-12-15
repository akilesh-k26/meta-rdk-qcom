# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-sal-rule-test version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "ipq52xx_64_rdk_broadband"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-sal-rule-test "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += ""
PACKAGES = "qca-sal-rule-test-dbg qca-sal-rule-test-staticdev qca-sal-rule-test-dev qca-sal-rule-test-doc qca-sal-rule-test-locale qca-sal-rule-test kernel-module-qca-sal-rule-test"
PACKAGES_DYNAMIC = "^qca-sal-rule-test-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/sal_rule_test.c.notice;md5=1d2126e480647b9bb838a529a60d13f4"
SRC_URI = "file://qca-sal-rule-test.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "71bdaa273b5342791a1562842bc9c8e5638e885e39acebe2eaf8439b280d4662"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "libnl qca-sal-rule"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qca-sal-rule-test"
ALLOW_EMPTY:${PN} = "1"
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = ""
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qca-sal-rule-test-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qca-sal-rule-test (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "json-c-dev libnl-dev qca-sal-rule-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qca-sal-rule-test-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-sal-rule-test-dbg_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk0;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-sal-rule-test-dev_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk1;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-sal-rule-test_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk2;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
"
SRC_URI[ipk0.sha256sum] = "b5aa86ddd7de98492c6664a2e9c142d6d8db0b41dfbdd1aabaf267c2fe5238c3"
SRC_URI[ipk1.sha256sum] = "619084636a84cb8fe964b4374b7a3e04bc7d0570f023a98e45dfa735d189f3ec"
SRC_URI[ipk2.sha256sum] = "63618729929c039d5cdcaf8b1e7c2a495731ecbf85bd3aaff409ff46366d2b2a"
