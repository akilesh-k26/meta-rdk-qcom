# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "util-ubus version 1.0-r0"
LICENSE = "CLOSED"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "util-ubus "
inherit prebuilt
PACKAGES = "util-ubus-src util-ubus-dbg util-ubus-staticdev util-ubus-dev util-ubus-doc util-ubus-locale  util-ubus"
PACKAGES_DYNAMIC = "^util-ubus-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for util-ubus; export this provider from the internal reference build first.")
}
