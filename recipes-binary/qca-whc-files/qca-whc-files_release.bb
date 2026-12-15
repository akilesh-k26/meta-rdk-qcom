# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-whc-files version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-whc-files "
inherit prebuilt
PACKAGES = "qca-whc-files-src qca-whc-files-dbg qca-whc-files-staticdev qca-whc-files-dev qca-whc-files-doc qca-whc-files-locale  qca-whc-files"
PACKAGES_DYNAMIC = "^qca-whc-files-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for qca-whc-files; export this provider from the internal reference build first.")
}
