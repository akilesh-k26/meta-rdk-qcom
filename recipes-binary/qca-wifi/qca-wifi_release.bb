# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-wifi version 1.0-r8"
LICENSE = "QCA | Proprietary"
PV = "1.0"
PR = "r8"
PACKAGE_ARCH = "ipq52xx_64_rdk_broadband"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-wifi "
inherit prebuilt
PACKAGES = "qca-wifi-src qca-wifi-dbg qca-wifi-staticdev qca-wifi-dev qca-wifi-doc qca-wifi-locale  qca-wifi kernel-module-wifi qca-wifi-tools"
PACKAGES_DYNAMIC = "^qca-wifi-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for qca-wifi; export this provider from the internal reference build first.")
}
RPROVIDES:qca-wifi = " kernel-module-asf-6.6.147+yocto kernel-module-ath-pktlog-6.6.147+yocto kernel-module-mem-manager-6.6.147+yocto kernel-module-qca-ol-6.6.147+yocto kernel-module-qca-spectral-6.6.147+yocto kernel-module-qdf-6.6.147+yocto kernel-module-rawmode-sim-6.6.147+yocto kernel-module-smart-antenna-6.6.147+yocto kernel-module-umac-6.6.147+yocto kernel-module-wifi-3-0-6.6.147+yocto kernel-module-monitor-6.6.147+yocto"
