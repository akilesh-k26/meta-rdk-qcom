# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-cnss-daemon version 1.0-r2"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r2"
PACKAGE_ARCH = "ipq52xx_64_rdk_broadband"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-cnss-daemon "
inherit prebuilt
PACKAGES = "qca-cnss-daemon-src qca-cnss-daemon-dbg qca-cnss-daemon-staticdev qca-cnss-daemon-dev qca-cnss-daemon-doc qca-cnss-daemon-locale  qca-cnss-daemon"
PACKAGES_DYNAMIC = "^qca-cnss-daemon-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for qca-cnss-daemon; export this provider from the internal reference build first.")
}
