# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "QCA ath11k fwtest utility"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-ath11k-fwtest "
inherit bin_package
require qcom-ipk-bin-package.inc
DEPENDS += "glibc libnl"
PACKAGES = "qca-ath11k-fwtest-dbg qca-ath11k-fwtest-staticdev qca-ath11k-fwtest-dev qca-ath11k-fwtest-doc qca-ath11k-fwtest-locale qca-ath11k-fwtest"
PACKAGES_DYNAMIC = "^qca-ath11k-fwtest-locale-.*"
LIC_FILES_CHKSUM = "file://licenses/fwtest.c.notice;md5=a31c4d6b136c1c84eb72008082e65a47"
SRC_URI = "file://qca-ath11k-fwtest.tar.gz;name=metadata"
SRC_URI[metadata.sha256sum] = "855ebb09d7bb06d82f3bc6c0a55b31626b105ef2adbef8da363e2f0525b15bef"
FILESEXTRAPATHS:prepend := "${QCOM_PREBUILT_IPK_DIR}:${QCOM_PREBUILT_RELEASE_METADATA_DIR}:"
RDEPENDS:${PN} = "libnl (>= 3.5.0) glibc (>= 2.35) libnl-genl (>= 3.5.0)"
RRECOMMENDS:${PN} = ""
RPROVIDES:${PN} = ""
RREPLACES:${PN} = ""
RCONFLICTS:${PN} = ""
PKG:${PN} = "qca-ath11k-fwtest"
ALLOW_EMPTY:${PN} = ""
RDEPENDS:${PN}-dbg = ""
RRECOMMENDS:${PN}-dbg = "glibc-dbg libnl-dbg"
RPROVIDES:${PN}-dbg = ""
RREPLACES:${PN}-dbg = ""
RCONFLICTS:${PN}-dbg = ""
PKG:${PN}-dbg = "qca-ath11k-fwtest-dbg"
ALLOW_EMPTY:${PN}-dbg = "1"
RDEPENDS:${PN}-dev = "qca-ath11k-fwtest (= 1.0-r0)"
RRECOMMENDS:${PN}-dev = "libnl-dev open-mac80211-dev glibc-dev"
RPROVIDES:${PN}-dev = ""
RREPLACES:${PN}-dev = ""
RCONFLICTS:${PN}-dev = ""
PKG:${PN}-dev = "qca-ath11k-fwtest-dev"
ALLOW_EMPTY:${PN}-dev = "1"

# Exact original packages from the shared flat IPK directory or HTTP(S) base URI.
SRC_URI += " \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-ath11k-fwtest-dbg_1.0-r0_aarch64.ipk;name=ipk0;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-ath11k-fwtest-dev_1.0-r0_aarch64.ipk;name=ipk1;unpack=0;subdir=release/ipk/aarch64 \
    ${QCOM_PREBUILT_IPK_BASE_URI}qca-ath11k-fwtest_1.0-r0_aarch64.ipk;name=ipk2;unpack=0;subdir=release/ipk/aarch64 \
"
SRC_URI[ipk0.sha256sum] = "5a9ce350b347b023935f770dafa15ef5f0a556cc421ffbf21cfc5f883bfe9ff9"
SRC_URI[ipk1.sha256sum] = "79d2173b34d63eecb3e8d73e91c93ef5053c0c39f79d3e2c0519ef06e9cdd21f"
SRC_URI[ipk2.sha256sum] = "d2e58d50d324400110c4ec544487a192831677ae168373fa059c4d19b7bcec19"
