# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-son-cli version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-son-cli "
inherit prebuilt
PACKAGES = "qca-son-cli-src qca-son-cli-dbg qca-son-cli-staticdev qca-son-cli-dev qca-son-cli-doc qca-son-cli-locale  qca-son-cli"
PACKAGES_DYNAMIC = "^qca-son-cli-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for qca-son-cli; export this provider from the internal reference build first.")
}
