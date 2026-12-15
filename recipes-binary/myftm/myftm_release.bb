# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "myftm version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "ipq52xx_64_rdk_broadband"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "myftm "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "ath6kl-utils bash glib-2.0 glibc libnl zlib"
PACKAGES = "myftm-dbg myftm-staticdev myftm-dev myftm-doc myftm-locale myftm"
PACKAGES_DYNAMIC = "^myftm-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/myftm_dbg.h.notice;md5=a13e16d436604b1fcee99bc59a73818f"
SRC_URI = "file://myftm.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "16a16f390d3994fac90681a56cbe279a095e68ab50fca3315db4bb7652ad967d"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "ath6kl-utils glib-2.0 (>= 2.74.6) glibc (>= 2.35) libnl (>= 3.5.0) libnl-genl (>= 3.5.0) zlib (>= 1.2.11)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "myftm"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glib-2.0-dbg glibc-dbg libnl-dbg zlib-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "myftm-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "myftm (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "ath6kl-utils-dev glib-2.0-dev libnl-dev glibc-dev zlib-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "myftm-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}myftm-dbg_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk0;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
    ${QCOM_PREBUILT_IPK_BASE_URI}myftm-dev_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk1;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
    ${QCOM_PREBUILT_IPK_BASE_URI}myftm_1.0-r0_ipq52xx_64_rdk_broadband.ipk;name=ipk2;unpack=0;subdir=release/ipk/ipq52xx_64_rdk_broadband \
"
SRC_URI[ipk0.sha256sum] = "dde4ccd0b723bff22f43128071e742489768c3878b6ae7d644ad509175f1c383"
SRC_URI[ipk1.sha256sum] = "bd3388f56a364d8c730fcd8da09f8d5dbcb8640f41700013586f7a503ce0f1d6"
SRC_URI[ipk2.sha256sum] = "db31889aa5a5b4347783e511295816eef9ec621e9f8dd77bc5024ba60b5960d9"
