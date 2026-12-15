# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "omciibc version 1.0-r0"
LICENSE = "CLOSED"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "ipq52xx_64_rdk_broadband"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "omciibc "
inherit prebuilt
PACKAGES = "omciibc-src omciibc-dbg omciibc-staticdev omciibc-dev omciibc-doc omciibc-locale  omciibc"
PACKAGES_DYNAMIC = "^omciibc-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for omciibc; export this provider from the internal reference build first.")
}
