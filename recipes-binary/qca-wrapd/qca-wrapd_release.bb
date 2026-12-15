# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-wrapd version 1.0-r0"
LICENSE = "QCA|Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-wrapd "
inherit prebuilt
PACKAGES = "qca-wrapd-src qca-wrapd-dbg qca-wrapd-staticdev qca-wrapd-dev qca-wrapd-doc qca-wrapd-locale  qca-wrapd"
PACKAGES_DYNAMIC = "^qca-wrapd-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for qca-wrapd; export this provider from the internal reference build first.")
}
