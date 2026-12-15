# Imported HY modules require the kernel ABI from this release.
# Advertise it during graph construction before generated headers exist.
QCOM_PREBUILT_KERNEL_ABI = "6.6.147+yocto"
RPROVIDES:${KERNEL_PACKAGE_NAME}-base += "kernel-${QCOM_PREBUILT_KERNEL_ABI}"

python qcom_check_prebuilt_kernel_abi () {
    actual = d.getVar('KERNEL_VERSION')
    expected = d.getVar('QCOM_PREBUILT_KERNEL_ABI')
    if actual != expected:
        bb.fatal('HY prebuilt modules require kernel ABI %s; built kernel reports %s. Regenerate the IPKs for this kernel.' % (expected, actual))
}
do_compile[postfuncs] += "qcom_check_prebuilt_kernel_abi"
