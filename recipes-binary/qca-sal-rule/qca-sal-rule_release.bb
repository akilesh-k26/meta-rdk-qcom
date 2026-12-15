# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-sal-rule version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "ipq52xx_64_rdk_broadband"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-sal-rule "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "glibc json-c libnl"
PACKAGES = "qca-sal-rule-dbg qca-sal-rule-staticdev qca-sal-rule-dev qca-sal-rule-doc qca-sal-rule-locale qca-sal-rule kernel-module-qca-sal-rule"
PACKAGES_DYNAMIC = "^qca-sal-rule-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/sal_rule.c.notice;md5=1d2126e480647b9bb838a529a60d13f4"
SRC_URI = "file://qca-sal-rule.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "3eafbfd0956cb9a6217c04398f7aadb0ecb5ba82e907079056d0bbac89a8d5a6"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "glibc (>= 2.35) json-c (>= 0.15) libnl (>= 3.5.0) libnl-genl (>= 3.5.0)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qca-sal-rule"
ALLOW_EMPTY:${PN} = "1"
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg json-c-dbg libnl-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qca-sal-rule-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qca-sal-rule (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "json-c-dev libnl-dev glibc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qca-sal-rule-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-sal-rule-dbg_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk0;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-sal-rule-dev_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk1;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-sal-rule_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk2;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
"
SRC_URI[ipk0.sha256sum] = "ae912f6f7b3b128a2f768a037493e6000dbb9ada7fdd90e78f896c179b069130"
SRC_URI[ipk1.sha256sum] = "167658dd80cf7663abdc85d969da0a371783801ce932ba45e009c52a12a1baf6"
SRC_URI[ipk2.sha256sum] = "6c8bc044bd86958206e4398a62acbfb287dd65ece1c7e0f2f93650bb6b69073b"
