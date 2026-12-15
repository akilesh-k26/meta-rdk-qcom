# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "QTI SoftSKU License Loader Library for Qwin agent"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qti-softsku-license-loader-libs "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "bash glibc libcbor"
PACKAGES = "qti-softsku-license-loader-libs-dbg qti-softsku-license-loader-libs-staticdev qti-softsku-license-loader-libs-dev qti-softsku-license-loader-libs-doc qti-softsku-license-loader-libs-locale qti-softsku-license-loader-libs"
PACKAGES_DYNAMIC = "^qti-softsku-license-loader-libs-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/cbor_helper.c.notice;md5=1d2126e480647b9bb838a529a60d13f4"
SRC_URI = "file://qti-softsku-license-loader-libs.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "e2eaed38f6d28851017bcaa6463758b7e9fdaf7a52ffafa5e952547bc8c4a930"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "glibc (>= 2.35) libcbor (>= 1.0)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qti-softsku-license-loader-libs"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg libcbor-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qti-softsku-license-loader-libs-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qti-softsku-license-loader-libs (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "libcbor-dev glibc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qti-softsku-license-loader-libs-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qti-softsku-license-loader-libs-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qti-softsku-license-loader-libs-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qti-softsku-license-loader-libs_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "922b20120973dbce7158a2e23456fba050ea29dfd7e56bf69f7fc1c7a8990e39"
SRC_URI[ipk1.sha256sum] = "21a446df33ac71aced73270b7cf7833af3f632bb843f9f2c02aacb308391b2f1"
SRC_URI[ipk2.sha256sum] = "23b010f0274c33252fc4e459d4230ebb26e7df6ff25e149794681e76affdf0a5"
