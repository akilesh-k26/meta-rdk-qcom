# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "libwpa2 version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "libwpa2 "
inherit prebuilt
PACKAGES = "libwpa2-src libwpa2-dbg libwpa2-staticdev libwpa2-dev libwpa2-doc libwpa2-locale  libwpa2"
PACKAGES_DYNAMIC = "^libwpa2-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for libwpa2; export this provider from the internal reference build first.")
}
