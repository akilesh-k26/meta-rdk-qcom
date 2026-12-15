# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-wsplcd version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-wsplcd "
inherit prebuilt
PACKAGES = "qca-wsplcd-src qca-wsplcd-dbg qca-wsplcd-staticdev qca-wsplcd-dev qca-wsplcd-doc qca-wsplcd-locale  qca-wsplcd"
PACKAGES_DYNAMIC = "^qca-wsplcd-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for qca-wsplcd; export this provider from the internal reference build first.")
}
