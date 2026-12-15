# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-afc-daemon version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-afc-daemon "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "bash curl gcc-runtime glibc json-c libgcc libnl qca-cfg80211 qca-location"
PACKAGES = "qca-afc-daemon-dbg qca-afc-daemon-staticdev qca-afc-daemon-dev qca-afc-daemon-doc qca-afc-daemon-locale qca-afc-daemon"
PACKAGES_DYNAMIC = "^qca-afc-daemon-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/afc_daemon_socket.h.notice;md5=cc9a8beb5457f26e72e2063480bdfd48"
SRC_URI = "file://qca-afc-daemon.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "63a2abac9067dfbb2f1182f9c3a5351954a1b8c6c162310c3071c5659e6d5aa2"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "qca-cfg80211 glibc (>= 2.35) json-c (>= 0.15) libcurl (>= 7.82.0) libgcc (>= 11.3.0) libnl (>= 3.5.0) libnl-genl (>= 3.5.0) libstdc++ (>= 11.3.0) qca-location (>= 1.0)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qca-afc-daemon"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg json-c-dbg libgcc-dbg libnl-dbg qca-location-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qca-afc-daemon-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qca-afc-daemon (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "curl-dev json-c-dev libnl-dev qca-afc-dev qca-cfg80211-dev qca-location-dev glibc-dev libgcc-dev libstdc++-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qca-afc-daemon-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-afc-daemon-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-afc-daemon-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-afc-daemon_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "c515dcd702bc4fe0f63e0f209ce0d7390b85bdb84f34d05b4b8c5e9475c3977f"
SRC_URI[ipk1.sha256sum] = "18537c9adb0ef712e78e2db43b8b19b6dfbf29bc0e9961529e5d2cb653aedb24"
SRC_URI[ipk2.sha256sum] = "3a5efd9507f4f04c89424d44d09bed0605ff5083f0bb61864f27eeab9cedf204"
