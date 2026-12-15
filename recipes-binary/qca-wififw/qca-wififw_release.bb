# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "QCA Wi-Fi Firmware Packages"
LICENSE = "CLOSED"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "ipq52xx_64_rdk_broadband"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-wififw "
inherit prebuilt
PACKAGES = "qca-wififw-src qca-wififw-dbg qca-wififw-staticdev qca-wififw-dev qca-wififw-doc qca-wififw-locale  qca-wififw"
PACKAGES_DYNAMIC = "^qca-wififw-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for qca-wififw; export this provider from the internal reference build first.")
}
