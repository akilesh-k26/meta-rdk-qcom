# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "sw-hook version 1.0-r0"
LICENSE = "CLOSED"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "ipq52xx_64_rdk_broadband"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "sw-hook "
inherit prebuilt
PACKAGES = "sw-hook-src sw-hook-dbg sw-hook-staticdev sw-hook-dev sw-hook-doc sw-hook-locale  sw-hook"
PACKAGES_DYNAMIC = "^sw-hook-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for sw-hook; export this provider from the internal reference build first.")
}
