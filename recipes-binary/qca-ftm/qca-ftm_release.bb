# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-ftm version 1.0-r1"
LICENSE = "QCA|Proprietary"
PV = "1.0"
PR = "r1"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-ftm "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "ath6kl-utils glibc libnl qca-diag"
PACKAGES = "qca-ftm-dbg qca-ftm-staticdev qca-ftm-dev qca-ftm-doc qca-ftm-locale qca-ftm"
PACKAGES_DYNAMIC = "^qca-ftm-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/NOTICE;md5=a594c7c3bc874393227e79130e0a1eae file://licenses/generic_Proprietary;md5=0557f9d92cf58f2ccdd50f62f8ac0b28"
SRC_URI = "file://qca-ftm.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "8ab99d2ad627853711cb07331d06cce32f9c46e098ebb435fefe1ced1d82f0b2"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "ath6kl-utils qca-diag (>= 1.0) glibc (>= 2.35) libnl (>= 3.5.0) libnl-genl (>= 3.5.0)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qca-ftm"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg libnl-dbg qca-diag-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qca-ftm-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qca-ftm (= 1.0-r1)"
RRECOMMENDS:${PN}-dev = "ath6kl-utils-dev libnl-dev qca-diag-dev glibc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qca-ftm-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-ftm-dbg_1.0-r1_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-ftm-dev_1.0-r1_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-ftm_1.0-r1_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "12014a10f689da73e306acbba91df1d5ba17ba69979faae1f37b51f3aecadd38"
SRC_URI[ipk1.sha256sum] = "112dfa1a77aae234db97631f6a6a9bb8b419eacf3d379f91cc54638da9459149"
SRC_URI[ipk2.sha256sum] = "9b8110681edf8cd8695a9a777f8429420003460b2c0ee9ec9c20b521d9e839cb"
