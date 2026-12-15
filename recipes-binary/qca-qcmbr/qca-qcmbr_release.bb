# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "QCA QCMBR Package for WLAN Calibration"
LICENSE = "Qualcomm_Technology_Inc_Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "ipq52xx_64_rdk_broadband"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-qcmbr "
inherit prebuilt
PACKAGES = "qca-qcmbr-src qca-qcmbr-dbg qca-qcmbr-staticdev qca-qcmbr-dev qca-qcmbr-doc qca-qcmbr-locale  qca-qcmbr"
PACKAGES_DYNAMIC = "^qca-qcmbr-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for qca-qcmbr; export this provider from the internal reference build first.")
}
