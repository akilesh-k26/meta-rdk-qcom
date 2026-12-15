# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-rfs-tftp version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-rfs-tftp "
inherit prebuilt
PACKAGES = "qca-rfs-tftp-src qca-rfs-tftp-dbg qca-rfs-tftp-staticdev qca-rfs-tftp-dev qca-rfs-tftp-doc qca-rfs-tftp-locale  qca-rfs-tftp"
PACKAGES_DYNAMIC = "^qca-rfs-tftp-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for qca-rfs-tftp; export this provider from the internal reference build first.")
}
