# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
# HY11/HY22 release import. Preserve original licenses, packages and sysroots.
# Release imports: populate public sysroots and publish original packages unchanged.

INHIBIT_DEFAULT_DEPS = "1"
DEPENDS = ""
PACKAGE_DEPENDS = ""
PACKAGE_WRITE_DEPS = ""
INHIBIT_SYSROOT_STRIP = "1"
INHIBIT_PACKAGE_STRIP = "1"
INHIBIT_PACKAGE_DEBUG_SPLIT = "1"
S = "${WORKDIR}/release"
QCOM_RELEASE_DIR = "${WORKDIR}/release"

python () {
    for task in ('do_configure', 'do_compile', 'do_package', 'do_package_qa'):
        d.setVarFlag(task, 'noexec', '1')
    for task in ('do_package', 'do_package_write_ipk'):
        d.setVarFlag(task, 'depends', '')
    d.setVarFlag('do_package', 'deptask', '')
    d.setVarFlag('do_package_write_ipk', 'fakeroot', '1')
}

# Local file fetches also need explicit validation of the supplied package bytes.
python qcom_verify_prebuilt_ipks () {
    import hashlib, pathlib
    import bb.fetch2
    source = pathlib.Path(d.getVar('QCOM_RELEASE_DIR')) / 'ipk'
    expected = set()
    for uri in (d.getVar('SRC_URI') or '').split():
        scheme, host, path, user, password, params = bb.fetch2.decodeurl(uri)
        if not path.endswith('.ipk'):
            continue
        name = params['name']
        relative = pathlib.Path(params['subdir']).relative_to('release/ipk') / pathlib.Path(path).name
        expected.add(relative)
        package = source / relative
        checksum = d.getVarFlag('SRC_URI', name + '.sha256sum')
        if not package.is_file():
            bb.fatal('Missing prebuilt IPK: %s' % package)
        digest = hashlib.sha256(package.read_bytes()).hexdigest()
        if not checksum or digest != checksum:
            bb.fatal('Prebuilt IPK checksum mismatch: %s' % package)
    actual = {p.relative_to(source) for p in source.glob('*/*.ipk')}
    if actual != expected:
        bb.fatal('Prebuilt package list differs from recipe for %s' % d.getVar('PN'))
}
do_install[prefuncs] += "qcom_verify_prebuilt_ipks"
do_package_write_ipk[prefuncs] += "qcom_verify_prebuilt_ipks"

python do_install () {
    import pathlib, subprocess, tarfile, tempfile
    source = pathlib.Path(d.getVar('QCOM_RELEASE_DIR')) / 'ipk'
    dest = d.getVar('D')
    packages = sorted(source.glob('*/*.ipk'))
    if not packages and (pathlib.Path(d.getVar('QCOM_RELEASE_DIR')) / 'deploy').is_dir():
        return
    if not packages:
        bb.fatal('No reference IPKs supplied for %s' % d.getVar('PN'))
    for ipk in packages:
        with tempfile.TemporaryDirectory(dir=d.getVar('WORKDIR')) as tmp:
            subprocess.run(['ar', 'x', str(ipk)], cwd=tmp, check=True)
            data = list(pathlib.Path(tmp).glob('data.tar.*'))
            if len(data) != 1:
                bb.fatal('Invalid IPK data member: %s' % ipk)
            with tarfile.open(data[0], 'r:*') as payload:
                payload.extractall(dest)
}

# These tasks consume unpacked release inputs even when do_package or
# do_packagedata is restored from sstate. Keep explicit unpack dependencies.
addtask packagedata after do_unpack
addtask package_write_ipk after do_unpack

python do_packagedata () {
    import shutil
    shutil.copytree(d.getVar('QCOM_RELEASE_DIR') + '/pkgdata',
                    d.getVar('WORKDIR') + '/pkgdata-pdata-input',
                    symlinks=True, dirs_exist_ok=True)
}

python do_package_write_ipk () {
    import os, shutil
    source = d.getVar('QCOM_RELEASE_DIR') + '/ipk'
    if os.path.isdir(source):
        shutil.copytree(source, d.getVar('PKGWRITEDIRIPK'), symlinks=True, dirs_exist_ok=True)
}

python do_deploy () {
    import os, shutil
    source = d.getVar('QCOM_RELEASE_DIR') + '/deploy'
    if os.path.isdir(source):
        shutil.copytree(source, d.getVar('DEPLOYDIR'), symlinks=True, dirs_exist_ok=True)
}

# Stage the same license evidence shipped by the reference build.
python qcom_import_license_evidence () {
    import shutil
    shutil.copytree(d.getVar('QCOM_RELEASE_DIR') + '/licenses',
                    d.getVar('LICSSTATEDIR'), symlinks=True, dirs_exist_ok=True)
}
do_populate_lic[postfuncs] += "qcom_import_license_evidence"
