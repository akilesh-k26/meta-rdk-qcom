# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-libhyfi-bridge version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-libhyfi-bridge "
inherit prebuilt
PACKAGES = "qca-libhyfi-bridge-src qca-libhyfi-bridge-dbg qca-libhyfi-bridge-staticdev qca-libhyfi-bridge-dev qca-libhyfi-bridge-doc qca-libhyfi-bridge-locale  qca-libhyfi-bridge"
PACKAGES_DYNAMIC = "^qca-libhyfi-bridge-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for qca-libhyfi-bridge; export this provider from the internal reference build first.")
}
