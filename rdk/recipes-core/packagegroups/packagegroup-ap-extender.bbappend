#components used in EasyMesh AP extender
RDEPENDS_packagegroup-ap-extender = "\
    ccsp-common-library \
    ccsp-common-startup \
    sysint-broadband \
    ccsp-one-wifi \
    rbus \
    ccsp-gwprovapp \
    ccsp-cr \
    ccsp-cr-ccsp \
    ccsp-psm \
    ccsp-psm-ccsp \
    unified-wifi-mesh \
    e2fsprogs-mke2fs \
"
DEPENDS += " ccsp-common-library"
