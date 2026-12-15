# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-icm version 1.0-r1"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r1"
PACKAGE_ARCH = "ipq52xx_64_rdk_broadband"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-icm "
inherit prebuilt
PACKAGES = "qca-icm-src qca-icm-dbg qca-icm-staticdev qca-icm-dev qca-icm-doc qca-icm-locale  qca-icm"
PACKAGES_DYNAMIC = "^qca-icm-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for qca-icm; export this provider from the internal reference build first.")
}
