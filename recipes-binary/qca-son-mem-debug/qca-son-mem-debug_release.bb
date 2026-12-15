# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-son-mem-debug version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-son-mem-debug "
inherit prebuilt
PACKAGES = "qca-son-mem-debug-src qca-son-mem-debug-dbg qca-son-mem-debug-staticdev qca-son-mem-debug-dev qca-son-mem-debug-doc qca-son-mem-debug-locale  qca-son-mem-debug"
PACKAGES_DYNAMIC = "^qca-son-mem-debug-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for qca-son-mem-debug; export this provider from the internal reference build first.")
}
