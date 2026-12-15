# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "AIGW orchestrator"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "winai-sdk "
inherit prebuilt
PACKAGES = "winai-sdk-src winai-sdk-dbg winai-sdk-staticdev winai-sdk-dev winai-sdk-doc winai-sdk-locale  winai-sdk"
PACKAGES_DYNAMIC = "^winai-sdk-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for winai-sdk; export this provider from the internal reference build first.")
}
