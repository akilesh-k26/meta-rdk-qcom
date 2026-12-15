# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "Sample App for WINAI SDK"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "winai-sample-app "
inherit prebuilt
PACKAGES = "winai-sample-app-src winai-sample-app-dbg winai-sample-app-staticdev winai-sample-app-dev winai-sample-app-doc winai-sample-app-locale  winai-sample-app"
PACKAGES_DYNAMIC = "^winai-sample-app-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for winai-sample-app; export this provider from the internal reference build first.")
}
