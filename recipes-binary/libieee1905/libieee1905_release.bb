# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "libieee1905 version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "libieee1905 "
inherit prebuilt
PACKAGES = "libieee1905-src libieee1905-dbg libieee1905-staticdev libieee1905-dev libieee1905-doc libieee1905-locale  libieee1905"
PACKAGES_DYNAMIC = "^libieee1905-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for libieee1905; export this provider from the internal reference build first.")
}
