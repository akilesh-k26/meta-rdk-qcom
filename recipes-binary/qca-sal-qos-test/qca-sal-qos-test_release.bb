# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-sal-qos-test version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "ipq52xx_64_rdk_broadband"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-sal-qos-test "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += ""
PACKAGES = "qca-sal-qos-test-dbg qca-sal-qos-test-staticdev qca-sal-qos-test-dev qca-sal-qos-test-doc qca-sal-qos-test-locale qca-sal-qos-test kernel-module-qca-sal-qos-test"
PACKAGES_DYNAMIC = "^qca-sal-qos-test-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/sal_qos_test.c.notice;md5=b80a2fdb2825dc15ba84f5118802010f"
SRC_URI = "file://qca-sal-qos-test.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "eae8108c8cf946ccd3edfc559f188f00f31d7bb565dc4689fc88baec897784e6"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "qca-sal-qos"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qca-sal-qos-test"
ALLOW_EMPTY:${PN} = "1"
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = ""
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qca-sal-qos-test-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qca-sal-qos-test (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "json-c-dev qca-sal-qos-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qca-sal-qos-test-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-sal-qos-test-dbg_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk0;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-sal-qos-test-dev_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk1;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-sal-qos-test_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk2;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
"
SRC_URI[ipk0.sha256sum] = "73b1aa5d69be3e13ad1efeee4a58d2f56ec7646e890f8147fad88baf4941ce8f"
SRC_URI[ipk1.sha256sum] = "db6ff7668fe15f63e1a7bcb86756262cf73920ec34c0b73616b69a8859a11683"
SRC_URI[ipk2.sha256sum] = "c80065efaa4871acfedcd4b0f7366196ef3563da88338374596074a75c203443"
