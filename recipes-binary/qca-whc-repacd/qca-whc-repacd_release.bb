# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-whc-repacd version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-whc-repacd "
inherit prebuilt
PACKAGES = "qca-whc-repacd-src qca-whc-repacd-dbg qca-whc-repacd-staticdev qca-whc-repacd-dev qca-whc-repacd-doc qca-whc-repacd-locale  qca-whc-repacd"
PACKAGES_DYNAMIC = "^qca-whc-repacd-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for qca-whc-repacd; export this provider from the internal reference build first.")
}
