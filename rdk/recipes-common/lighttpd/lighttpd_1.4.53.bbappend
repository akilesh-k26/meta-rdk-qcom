FILESEXTRAPATHS:prepend := "${THISDIR}/lighttpd-1.4.53:"
CFLAGS_append += " -D_COSA_QCA_ARM_"


SRC_URI += "file://001-limit-jst-cgi-processes-before-fork.patch"
