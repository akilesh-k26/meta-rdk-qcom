DESCRIPTION = "security-assurance-test"
LICENSE = "Qualcomm_Technology_Inc_Proprietary"
LIC_FILES_CHKSUM = "file://../stack_protection/stack_protection.c;md5=65122216a6bc96ff859c78c1c73716a5"

FILESPATH =+ "${TOPDIR}/../common/tools:"
FILESEXTRAPATHS:prepend := "${THISDIR}/:"

inherit module

CLEANBROKEN = "1"

SRC_URI = "file://security-tests \
	   file://001-fix_warnings.patch \
	   file://002-fix_warnings_in_asm_code.patch \
	   file://003-add_openWRT_makefile.patch \
	   file://004-remove_unused_linux_headers.patch \
	   file://005-add_stackoverflow_support.patch \
	   file://006-add_deptest_data_support.patch \
	"

S = "${WORKDIR}/security-tests/assurancetest"


CFLAGS+= " -D_OPENWRT_  -fstack-protector-strong -Os -pipe -fno-caller-saves "
LDFLAGS+= " -pie -Wl,-z,now -Wl,-z,relro -fPIC "

do_compile() {
        make -C ${S} CROSS_COMPILE=${TARGET_PREFIX} ARCH='${KARCH}'
	make -C "${STAGING_KERNEL_BUILDDIR}" CROSS_COMPILE='${TARGET_PREFIX}' ARCH='${KARCH}' M="${S}/sat_module" modules
}

do_install() {
	install -d  ${D}/bin
	install -m 755 ${S}/dep_test ${D}/bin/dep_test
	install -d ${D}${base_libdir}/modules/${KERNEL_VERSION}/kernel
	install -m 0644 ${S}/sat_module/sat_module${KERNEL_OBJECT_SUFFIX} ${D}${base_libdir}/modules/${KERNEL_VERSION}/kernel
}

FILES:${PN} += " /bin/dep_test "

INSANE_SKIP:${PN} += " ldflags"
INHIBIT_PACKAGE_STRIP = "1"
INHIBIT_SYSROOT_STRIP = "1"
SOLIBS = ".so"
FILES_SOLIBSDEV = ""
