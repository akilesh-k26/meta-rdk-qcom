# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "ad_lib agreement before continuing with the installation."
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r1"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "ad-lib "
inherit prebuilt
PACKAGES = "ad-lib-src ad-lib-dbg ad-lib-staticdev ad-lib-dev ad-lib-doc ad-lib-locale  ad-lib"
PACKAGES_DYNAMIC = "^ad-lib-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for ad-lib; export this provider from the internal reference build first.")
}
