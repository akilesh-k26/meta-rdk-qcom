# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "gpon-server version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "gpon-server "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "glibc json-c json-hal-lib"
PACKAGES = "gpon-server-dbg gpon-server-staticdev gpon-server-dev gpon-server-doc gpon-server-locale gpon-server"
PACKAGES_DYNAMIC = "^gpon-server-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/Qualcomm-Technologies-Inc.-Proprietary;md5=fa9ee1de2af5ca2fec5f0c7c0090a437"
SRC_URI = "file://gpon-server.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "e41bc4ed3cf2eecb218c9a1c786516e19eccb15ae9ca1d132c28dfa6f6bd159b"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "glibc (>= 2.35) json-c (>= 0.15) json-hal-lib (>= 2.0.0)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = "   libjson_hal_server_llgpon.so "
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "gpon-server"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg json-c-dbg json-hal-lib-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "gpon-server-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "gpon-server (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "ccsp-common-library-dev json-c-dev json-hal-lib-dev json-schema-validator-dev glibc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "gpon-server-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}gpon-server-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}gpon-server-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}gpon-server_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "6dd0ead0cf57013d67e660479205c9983143e6c74f185706da890bbdfd69b9ba"
SRC_URI[ipk1.sha256sum] = "c87195c7d5a57ee660ed083295fabfca57b6b6e09ab1f43a563065f34248f192"
SRC_URI[ipk2.sha256sum] = "90e9a90531d7bb1c10d98b1c2c8a077f7a5137179f7d92794f5eb9b476b6abdc"
