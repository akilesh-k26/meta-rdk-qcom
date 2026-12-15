# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "QTI NSS EIP Firmware Package"
LICENSE = "CLOSED"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "ipq52xx_64_rdk_broadband"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-nss-fw-eip-hk "
inherit prebuilt
PACKAGES = "qca-nss-fw-eip-hk-src qca-nss-fw-eip-hk-dbg qca-nss-fw-eip-hk-staticdev qca-nss-fw-eip-hk-dev qca-nss-fw-eip-hk-doc qca-nss-fw-eip-hk-locale  qca-nss-fw-eip-hk"
PACKAGES_DYNAMIC = "^qca-nss-fw-eip-hk-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for qca-nss-fw-eip-hk; export this provider from the internal reference build first.")
}
