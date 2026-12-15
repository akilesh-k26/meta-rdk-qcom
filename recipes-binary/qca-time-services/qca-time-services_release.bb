# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-time-services version 1.0-r0"
LICENSE = "Qualcomm_Technology_Inc_Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-time-services "
inherit prebuilt
PACKAGES = "qca-time-services-src qca-time-services-dbg qca-time-services-staticdev qca-time-services-dev qca-time-services-doc qca-time-services-locale  qca-time-services"
PACKAGES_DYNAMIC = "^qca-time-services-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for qca-time-services; export this provider from the internal reference build first.")
}
RPROVIDES:qca-time-services = "  libqmi_common_so.so libqmi_qrtr_cci.so "
