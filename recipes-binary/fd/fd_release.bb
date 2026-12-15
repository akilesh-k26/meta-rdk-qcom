# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "Userspace application for device fault_detection"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "fd "
inherit prebuilt
PACKAGES = "fd-src fd-dbg fd-staticdev fd-dev fd-doc fd-locale  fd"
PACKAGES_DYNAMIC = "^fd-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for fd; export this provider from the internal reference build first.")
}
