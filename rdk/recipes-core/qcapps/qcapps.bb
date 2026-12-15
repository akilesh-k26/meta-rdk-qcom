DESCRIPTION = "Recipe file for QCA apps dependency"
LICENSE          = "Qualcomm-Technologies-Inc.-Proprietary"
LIC_FILES_CHKSUM = "file://${TOPDIR}/../meta-cmf-qcom/bsp/recipes-hyfi/copyright;md5=e0ec1156124249bcaf84f532cc3e1fd0"

FILESPATH =+ "${TOPDIR}/../common/qcapps:"

inherit systemd breakpad-wrapper

DEPENDS = "glib-2.0 glibc libnl libpcap json-c rbus openssl breakpad breakpad-wrapper cmake-native ccsp-one-wifi ccsp-one-wifi-libwebconfig rdk-wifi-halif unified-wifi-mesh-header mariadb ca-certificates-native go-native clang-native"
DEPENDS += "${@bb.utils.contains('DISTRO_FEATURES', 'Easymesh_MQTT', 'jansson libubox mosquitto', '', d)}"
DEPENDS += "${@bb.utils.contains('DISTRO_FEATURES', 'EasyMesh_Test', 'gtest gcc-sanitizers', '', d)}"

S = "${WORKDIR}/qcapps"

FILES_SOLIBSDEV = ""
INSANE_SKIP_${PN} = "dev-so"
INSANE_SKIP_${PN} += "ldflags  installed-vs-shipped"

do_compile[noexec] = "1"

do_copy_data_model_headers() {
    install -d ${RECIPE_SYSROOT}${includedir}
    for h in ${TMPDIR}/work/${MULTIMACH_TARGET_SYS}/ccsp-one-wifi/*/git/source/platform/common/data_model/*.h; do
        if [ -f "$h" ]; then
            install -m 0644 "$h" ${RECIPE_SYSROOT}${includedir}/
        fi
    done
}
addtask do_copy_data_model_headers after do_prepare_recipe_sysroot before do_compile

do_install() {
    install -d ${D}${includedir}
    for h in ${TMPDIR}/work/${MULTIMACH_TARGET_SYS}/ccsp-one-wifi/*/git/source/platform/common/data_model/*.h; do
        if [ -f "$h" ]; then
            install -m 0644 "$h" ${D}${includedir}/
        fi
    done
}

FILES_${PN} += "${includedir}"
