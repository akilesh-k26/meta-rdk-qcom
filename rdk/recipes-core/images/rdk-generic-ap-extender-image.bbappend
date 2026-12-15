include recipes-core/images/ipq-pkgs.inc


IMAGE_FEATURES_remove_ipq = "read-only-rootfs"

WIFI_PKGS_remove = "qca-cfg80211"

IMAGE_INSTALL += " \
        kernel-modules \
        ${IPQ_BASE_PKGS} \
        ${NETWORK_PKGS} \
        ${UTILS} \
        board-default \
        qc-config \
        "

IMAGE_INSTALL_append_ipq40xx += "${SSDK_HNAT_PKGS} \
                                 ${RFS_PKGS} \
                                 ${QCA_ECM} \
                                 ${QCA_EDMA} \
                                 ${MCS_PKGS} \
                                 ${WIFI_PKGS} \
                                "

NSS_ipq95xx_64 = "${QCA_PHY_PKGS} \
                  ${SSDK_NOHNAT_PKGS} \
                  ${NSS_PKGS} \
                  ${IPQ95XX_NSS_PKGS} \
                 "

NSS_ipq95xx = "${QCA_PHY_PKGS} \
               ${SSDK_NOHNAT_PKGS} \
               ${NSS_PKGS} \
               ${IPQ95XX_NSS_PKGS} \
              "

NSS_ipq807x_64 = "${SSDK_NOHNAT_PKGS} \
                  ${NSS_PKGS} \
                  ${IPQ807X_NSS_PKGS} \
                 "

NSS_ipq807x = "${SSDK_NOHNAT_PKGS} \
               ${NSS_PKGS} \
               ${IPQ807X_NSS_PKGS} \
              "
NSS_ipq52xx_64 = "${QCA_PHY_PKGS} \
                  ${SSDK_NOHNAT_PKGS} \
                  ${NSS_PKGS} \
                 "
NSS_ipq53xx_64 = "${SSDK_NOHNAT_PKGS} \
                  ${NSS_PKGS} \
                 "

NSS_ipq53xx = "${SSDK_NOHNAT_PKGS} \
               ${NSS_PKGS} \
                "

NSS_ipq54xx_64 = "${QCA_PHY_PKGS} \
                  ${SSDK_NOHNAT_PKGS} \
                  ${NSS_PKGS} \
                 "

NSS_ipq54xx = "${QCA_PHY_PKGS} \
               ${SSDK_NOHNAT_PKGS} \
               ${NSS_PKGS} \
              "

NSS_ipq96xx_64 = "${QCA_PHY_PKGS} \
               ${SSDK_NOHNAT_PKGS} \
               ${NSS_PKGS} \
              "

IMAGE_INSTALL += " \
                ${NSS} \
                ${MCS_PKGS} \
                "

WIFI_ipq95xx_64 = "${WIFI_PKGS}"

WIFI_ipq95xx = "${WIFI_PKGS}"

WIFI_ipq807x_64 = "${WIFI_PKGS}"

WIFI_ipq807x = "${WIFI_PKGS}"

WIFI_ipq52xx_64 = "${WIFI_PKGS}"

WIFI_ipq53xx_64 = "${WIFI_PKGS}"

WIFI_ipq53xx = "${WIFI_PKGS}"

WIFI_ipq54xx_64 = "${WIFI_PKGS}"

WIFI_ipq54xx = "${WIFI_PKGS}"

WIFI_ipq96xx_64 = "${WIFI_PKGS}"

IMAGE_INSTALL += "${WIFI}"

IMAGE_INSTALL += "rdk-fwupgrade-manager"
IMAGE_INSTALL += "ccsp-logagent"
IMAGE_INSTALL += "telemetry"

EXTRA_IMAGEDEPENDS += " \
                       ${TEST_PKGS} \
                       memtester \
                       dosfstools \
                       "

IMAGE_INSTALL_remove = " \
                       ${EXTRA_IMAGEDEPENDS} \
                       "

IMAGE_FEATURES_remove = "read-only-rootfs"
IMAGE_ROOTFS_SIZE = "8192"

IMAGE_INSTALL_append = " \
    bridge-utils \
    curl \
    dnsmasq \
    dropbear \
    glib-2.0 \
    gnutls \
    igmpproxy \
    iptables \
    libnl \
    log4c \
    openssl \
    popt \
    zlib \
    libsyswrapper \
    ${@bb.utils.contains("DISTRO_FEATURES", "safec", "safec", "" , d)} \
    utopia \
    ccsp-dmcli \
    ccsp-psm \
    ccsp-tr069-pa \
    sysint-broadband \
    hal-platform \
    hal-vlan \
    hal-wifi \
    breakpad-wrapper \
    rdk-logger \
    rdk-extender \
    ccsp-misc \
"

do_rootfs[nostamp] = "1"

add_device_properties_file() {
    touch ${IMAGE_ROOTFS}/etc/device.properties
}
ROOTFS_POSTPROCESS_COMMAND_append = "add_device_properties_file; "
