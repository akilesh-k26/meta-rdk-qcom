# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "qca-pkcs11 version 1.0-r0"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "qca-pkcs11 "
inherit prebuilt
PACKAGES = "qca-pkcs11-src qca-pkcs11-dbg qca-pkcs11-staticdev qca-pkcs11-dev qca-pkcs11-doc qca-pkcs11-locale  qca-pkcs11"
PACKAGES_DYNAMIC = "^qca-pkcs11-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for qca-pkcs11; export this provider from the internal reference build first.")
}
