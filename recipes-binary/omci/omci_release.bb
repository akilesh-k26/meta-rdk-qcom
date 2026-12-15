# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "omci version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "omci "
inherit prebuilt
PACKAGES = "omci-src omci-dbg omci-staticdev omci-dev omci-doc omci-locale  omci"
PACKAGES_DYNAMIC = "^omci-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for omci; export this provider from the internal reference build first.")
}
