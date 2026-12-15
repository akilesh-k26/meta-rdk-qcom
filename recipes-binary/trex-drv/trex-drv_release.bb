# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "trex-drv version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "ipq52xx_64_rdk_broadband"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "trex-drv "
inherit prebuilt
PACKAGES = "trex-drv-src trex-drv-dbg trex-drv-staticdev trex-drv-dev trex-drv-doc trex-drv-locale  trex-drv"
PACKAGES_DYNAMIC = "^trex-drv-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for trex-drv; export this provider from the internal reference build first.")
}
