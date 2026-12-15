DESCRIPTION = "I2C RW Test Utilities"
LICENSE = "ISC"
LIC_FILES_CHKSUM = "file://i2c_test_rd.c;md5=afedc038b1f9de145343c731bc63df81"

SRC_URI = "file://src \
	"


S = "${WORKDIR}/src"

do_compile() {
	oe_runmake -C ${S}  O=${B} i2c_rw
}

do_install() {
	install -d  ${D}/usr/bin
	install -m 755 ${S}/i2c_test_rd ${D}/usr/bin/
	install -m 755 ${S}/i2c_test_wr ${D}/usr/bin/
	install -m 755 ${S}/i2c_test_wr_same_page ${D}/usr/bin/
}

INSANE_SKIP:${PN} += "ldflags"
