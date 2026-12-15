# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "libwifisoncfg version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "libwifisoncfg "
inherit prebuilt
PACKAGES = "libwifisoncfg-src libwifisoncfg-dbg libwifisoncfg-staticdev libwifisoncfg-dev libwifisoncfg-doc libwifisoncfg-locale  libwifisoncfg"
PACKAGES_DYNAMIC = "^libwifisoncfg-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for libwifisoncfg; export this provider from the internal reference build first.")
}
