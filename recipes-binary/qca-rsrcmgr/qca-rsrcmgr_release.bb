# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-rsrcmgr version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "ipq52xx_64_rdk_broadband"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-rsrcmgr "
inherit prebuilt
PACKAGES = "qca-rsrcmgr-src qca-rsrcmgr-dbg qca-rsrcmgr-staticdev qca-rsrcmgr-dev qca-rsrcmgr-doc qca-rsrcmgr-locale  qca-rsrcmgr"
PACKAGES_DYNAMIC = "^qca-rsrcmgr-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for qca-rsrcmgr; export this provider from the internal reference build first.")
}
