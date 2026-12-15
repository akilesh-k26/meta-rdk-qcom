# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-ezmesh version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-ezmesh "
inherit prebuilt
PACKAGES = "qca-ezmesh-src qca-ezmesh-dbg qca-ezmesh-staticdev qca-ezmesh-dev qca-ezmesh-doc qca-ezmesh-locale  qca-ezmesh"
PACKAGES_DYNAMIC = "^qca-ezmesh-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for qca-ezmesh; export this provider from the internal reference build first.")
}
