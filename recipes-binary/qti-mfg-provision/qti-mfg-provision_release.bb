# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qti-mfg-provision version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qti-mfg-provision "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "glibc json-c"
PACKAGES = "qti-mfg-provision-dbg qti-mfg-provision-staticdev qti-mfg-provision-dev qti-mfg-provision-doc qti-mfg-provision-locale qti-mfg-provision"
PACKAGES_DYNAMIC = "^qti-mfg-provision-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/provision.h.notice;md5=7341175dbedf3075d6c726cec44b7fcf"
SRC_URI = "file://qti-mfg-provision.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "a9b439a224d85dfa5f9117a15aaa25c416572c76ed6e854ddb6f0decfbc2340d"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "glibc (>= 2.35) json-c (>= 0.15)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qti-mfg-provision"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg json-c-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qti-mfg-provision-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qti-mfg-provision (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "json-c-dev qti-encrypt-dev glibc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qti-mfg-provision-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qti-mfg-provision-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qti-mfg-provision-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qti-mfg-provision_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "ceb700153961f8f37284c99d1805443b1a1eda07e919b0c0cc0406a01ff0d167"
SRC_URI[ipk1.sha256sum] = "8b14f0453242e9be385020be7a809534587907508adf50f9f74f93c361332507"
SRC_URI[ipk2.sha256sum] = "dec69b1ec36eeea7db3b979f041ff46f88eb38544ec587ef6c2142164d86d986"
