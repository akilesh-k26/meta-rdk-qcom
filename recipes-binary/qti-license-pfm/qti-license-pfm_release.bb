# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "QTI Linux PFM license Init and Upgrade script"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qti-license-pfm "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "bash"
PACKAGES = "qti-license-pfm-dbg qti-license-pfm-staticdev qti-license-pfm-dev qti-license-pfm-doc qti-license-pfm-locale qti-license-pfm"
PACKAGES_DYNAMIC = "^qti-license-pfm-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/license-pfm.upgrade;md5=704502fe9acb456d50f2d58d6351d4cd"
SRC_URI = "file://qti-license-pfm.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "25b286edc3c34405c276b5bb46885c683d358e5aa840d62e5ef88ad1fa638b53"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = ""
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qti-license-pfm"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = ""
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qti-license-pfm-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qti-license-pfm (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = ""
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qti-license-pfm-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qti-license-pfm-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qti-license-pfm-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qti-license-pfm_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "e4b23453a6f1369c6144baca72d13a97d52fbb9b960d06c1572655f96efb8200"
SRC_URI[ipk1.sha256sum] = "4e58260e9f397615d5ce8ec8a50da0d22714651a409a5ebbc5bb4f243826eecb"
SRC_URI[ipk2.sha256sum] = "1c60a5fb9dc9aec244f4228d1f9e235ed48c9ccbd3aa5f6555c1fc5b0389ede4"
