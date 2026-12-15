# rdm-cpc submodule not present - skip librdmopenssl.la and rdm_rsa_signature_verify.h
do_install_prepend() {
    touch ${B}/librdmopenssl.la
    mkdir -p ${S}/src/rdm-cpc/rdm
    touch ${S}/src/rdm-cpc/rdm/rdm_rsa_signature_verify.h
}

do_install_append() {
    rm -rf ${D}${libdir}/librdmopenssl.la ${D}${includedir}/rdm
    rmdir --ignore-fail-on-non-empty ${D}${libdir} 2>/dev/null || true
}