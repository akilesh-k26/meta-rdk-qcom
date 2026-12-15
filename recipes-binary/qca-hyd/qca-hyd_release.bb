# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-hyd version 1.0-r0"
LICENSE = "QCA|Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-hyd "
inherit prebuilt
PACKAGES = "qca-hyd-src qca-hyd-dbg qca-hyd-staticdev qca-hyd-dev qca-hyd-doc qca-hyd-locale  qca-hyd"
PACKAGES_DYNAMIC = "^qca-hyd-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for qca-hyd; export this provider from the internal reference build first.")
}
