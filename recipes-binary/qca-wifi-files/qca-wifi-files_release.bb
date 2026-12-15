# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-wifi-files version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-wifi-files "
inherit prebuilt
PACKAGES = "qca-wifi-files-src qca-wifi-files-dbg qca-wifi-files-staticdev qca-wifi-files-dev qca-wifi-files-doc qca-wifi-files-locale  qca-wifi-files"
PACKAGES_DYNAMIC = "^qca-wifi-files-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for qca-wifi-files; export this provider from the internal reference build first.")
}
