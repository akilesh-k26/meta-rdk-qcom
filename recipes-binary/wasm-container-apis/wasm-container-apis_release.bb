# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
SUMMARY = "Framework to communicate between userspace wasm applications and AI orchestrator/Peripherals"
LICENSE = "Qualcomm-Technologies-Inc.-Proprietary"
PV = "1.0"
PR = "r0"
PACKAGE_ARCH = "aarch64"
COMPATIBLE_MACHINE = "^ipq52xx_64-rdk-broadband$"
PROVIDES += "wasm-container-apis "
inherit prebuilt
PACKAGES = "wasm-container-apis wasm-container-apis-dbg wasm-container-apis-dev wasm-container-apis-staticdev"
PACKAGES_DYNAMIC = "^wasm-container-apis-locale-.*"
SRC_URI = ""
python do_fetch () {
    bb.fatal("No matching release artifacts for wasm-container-apis; export this provider from the internal reference build first.")
}
