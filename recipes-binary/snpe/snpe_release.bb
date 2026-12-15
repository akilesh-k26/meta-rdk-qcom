# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "QTI SNPE SDK"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "2.26.2.240925160242_88123"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "snpe "
inherit prebuilt
PACKAGES = "snpe-src snpe-dbg snpe-staticdev snpe-dev snpe-doc snpe-locale  snpe"
PACKAGES_DYNAMIC = "^snpe-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for snpe; export this provider from the internal reference build first.")
}
