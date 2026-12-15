# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-mcs-app version 1.0-r0"
LICENSE = "QCA|Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-mcs-app "
inherit prebuilt
PACKAGES = "qca-mcs-app-src qca-mcs-app-dbg qca-mcs-app-staticdev qca-mcs-app-dev qca-mcs-app-doc qca-mcs-app-locale  qca-mcs-app"
PACKAGES_DYNAMIC = "^qca-mcs-app-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for qca-mcs-app; export this provider from the internal reference build first.")
}
