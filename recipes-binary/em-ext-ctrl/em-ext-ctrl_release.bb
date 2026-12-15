# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "em-ext-ctrl version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "em-ext-ctrl "
inherit prebuilt
PACKAGES = "em-ext-ctrl-src em-ext-ctrl-dbg em-ext-ctrl-staticdev em-ext-ctrl-dev em-ext-ctrl-doc em-ext-ctrl-locale  em-ext-ctrl"
PACKAGES_DYNAMIC = "^em-ext-ctrl-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for em-ext-ctrl; export this provider from the internal reference build first.")
}
