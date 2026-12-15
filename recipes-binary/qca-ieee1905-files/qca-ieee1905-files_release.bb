# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-ieee1905-files version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-ieee1905-files "
inherit prebuilt
PACKAGES = "qca-ieee1905-files-src qca-ieee1905-files-dbg qca-ieee1905-files-staticdev qca-ieee1905-files-dev qca-ieee1905-files-doc qca-ieee1905-files-locale  qca-ieee1905-files"
PACKAGES_DYNAMIC = "^qca-ieee1905-files-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for qca-ieee1905-files; export this provider from the internal reference build first.")
}
