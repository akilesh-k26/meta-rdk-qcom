# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-whc-lbd version 1.0-r0"
LICENSE = "QCA | Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-whc-lbd "
inherit prebuilt
PACKAGES = "qca-whc-lbd-src qca-whc-lbd-dbg qca-whc-lbd-staticdev qca-whc-lbd-dev qca-whc-lbd-doc qca-whc-lbd-locale  qca-whc-lbd"
PACKAGES_DYNAMIC = "^qca-whc-lbd-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for qca-whc-lbd; export this provider from the internal reference build first.")
}
