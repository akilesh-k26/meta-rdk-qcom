# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "swacl-if version 1.0-r0"
LICENSE = "CLOSED"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "ipq52xx_64_rdk_broadband"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "swacl-if "
inherit prebuilt
PACKAGES = "swacl-if-src swacl-if-dbg swacl-if-staticdev swacl-if-dev swacl-if-doc swacl-if-locale  swacl-if"
PACKAGES_DYNAMIC = "^swacl-if-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for swacl-if; export this provider from the internal reference build first.")
}
