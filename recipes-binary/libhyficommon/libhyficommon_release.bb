# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "libhyficommon version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "libhyficommon "
inherit prebuilt
PACKAGES = "libhyficommon-src libhyficommon-dbg libhyficommon-staticdev libhyficommon-dev libhyficommon-doc libhyficommon-locale  libhyficommon"
PACKAGES_DYNAMIC = "^libhyficommon-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for libhyficommon; export this provider from the internal reference build first.")
}
