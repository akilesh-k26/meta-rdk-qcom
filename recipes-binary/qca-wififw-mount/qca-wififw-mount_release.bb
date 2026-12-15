# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-wififw-mount version 1.0-r0"
LICENSE = "CLOSED"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-wififw-mount "
inherit prebuilt
PACKAGES = "qca-wififw-mount-src qca-wififw-mount-dbg qca-wififw-mount-staticdev qca-wififw-mount-dev qca-wififw-mount-doc qca-wififw-mount-locale  qca-wififw-mount"
PACKAGES_DYNAMIC = "^qca-wififw-mount-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for qca-wififw-mount; export this provider from the internal reference build first.")
}
