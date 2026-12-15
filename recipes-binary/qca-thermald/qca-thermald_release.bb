# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-thermald version 1.0-r0"
LICENSE = "Qualcomm_Technology_Inc_Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-thermald "
inherit prebuilt
PACKAGES = "qca-thermald-src qca-thermald-dbg qca-thermald-staticdev qca-thermald-dev qca-thermald-doc qca-thermald-locale  qca-thermald"
PACKAGES_DYNAMIC = "^qca-thermald-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for qca-thermald; export this provider from the internal reference build first.")
}
