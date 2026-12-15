# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-hyctl version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-hyctl "
inherit prebuilt
PACKAGES = "qca-hyctl-src qca-hyctl-dbg qca-hyctl-staticdev qca-hyctl-dev qca-hyctl-doc qca-hyctl-locale  qca-hyctl"
PACKAGES_DYNAMIC = "^qca-hyctl-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for qca-hyctl; export this provider from the internal reference build first.")
}
