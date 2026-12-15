# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-athssd version 1.0-r1"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r1"
PACKAGE_ARCH = "ipq52xx_64_rdk_broadband"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-athssd "
inherit prebuilt
PACKAGES = "qca-athssd-src qca-athssd-dbg qca-athssd-staticdev qca-athssd-dev qca-athssd-doc qca-athssd-locale  qca-athssd"
PACKAGES_DYNAMIC = "^qca-athssd-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for qca-athssd; export this provider from the internal reference build first.")
}
