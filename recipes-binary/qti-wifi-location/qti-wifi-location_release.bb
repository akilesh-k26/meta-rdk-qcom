# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qti-wifi-location version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qti-wifi-location "
inherit prebuilt
PACKAGES = "qti-wifi-location-src qti-wifi-location-dbg qti-wifi-location-staticdev qti-wifi-location-dev qti-wifi-location-doc qti-wifi-location-locale  qti-wifi-location"
PACKAGES_DYNAMIC = "^qti-wifi-location-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for qti-wifi-location; export this provider from the internal reference build first.")
}
