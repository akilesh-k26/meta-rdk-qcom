# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
# Prepare IPK payloads and package splits for OE-Core's bin_package class.


S = "${WORKDIR}/binary-package"

INHIBIT_PACKAGE_STRIP = "1"
# The input ELF files were linked before this BitBake build and cannot carry
# the current build's linker flags or be stripped again.
INSANE_SKIP:${PN} += "already-stripped ldflags"

python __anonymous() {
    import json
    import pathlib
    import bb

    manifest = pathlib.Path(d.getVar('QCOM_PREBUILT_LAYERDIR')) / 'recipes-binary' / 'package-files' / (d.getVar('BPN') + '.json')
    if not manifest.is_file():
        bb.fatal('Missing IPK package file-list manifest: %s' % manifest)
    manifest_data = json.loads(manifest.read_text())
    package_files = {name: paths for name, paths in manifest_data.items() if name != '__directories__'}
    package_directories = manifest_data.get('__directories__', {})
    mapped = set()
    for package in (d.getVar('PACKAGES') or '').split():
        package_name = d.getVar('PKG:' + package) or package
        paths = package_files.get(package_name)
        if paths is None:
            d.setVar('FILES:' + package, '')
            continue
        mapped.add(package_name)
        d.setVar('FILES:' + package, ' '.join(paths + package_directories.get(package_name, [])))
        d.setVar('ALLOW_EMPTY:' + package, '1')
    if mapped != set(package_files):
        bb.fatal('IPK package file-list manifest does not match PACKAGES/PKG for %s: %s' %
                 (d.getVar('PN'), ', '.join(sorted(set(package_files) - mapped))))
}

python do_prepare_binary_package() {
    import hashlib
    import json
    import pathlib
    import shutil
    import subprocess
    import tarfile
    import tempfile
    import bb.fetch2

    workdir = pathlib.Path(d.getVar('WORKDIR'))
    source = pathlib.Path(d.getVar('S'))
    if source.exists():
        shutil.rmtree(source)
    source.mkdir(parents=True, exist_ok=True)
    manifest_path = pathlib.Path(d.getVar('QCOM_PREBUILT_LAYERDIR')) / 'recipes-binary' / 'package-files' / (d.getVar('BPN') + '.json')
    manifest_data = json.loads(manifest_path.read_text())
    package_files = {name: paths for name, paths in manifest_data.items() if name != '__directories__'}
    expected_directories = manifest_data.get('__directories__', {})

    # Keep original license evidence available to LIC_FILES_CHKSUM, but out of
    # the installed tree. do_install removes this directory from ${D} below.
    license_source = workdir / 'release' / 'licenses'
    if not license_source.is_dir():
        bb.fatal('Missing release license evidence: %s' % license_source)
    shutil.copytree(license_source, source / 'licenses', dirs_exist_ok=True)

    ipk_source = workdir / 'release' / 'ipk'
    expected = set()
    for uri in (d.getVar('SRC_URI') or '').split():
        scheme, host, path, user, password, params = bb.fetch2.decodeurl(uri)
        if not path.endswith('.ipk'):
            continue
        name = params['name']
        relative = pathlib.Path(params['subdir']).relative_to('release/ipk') / pathlib.Path(path).name
        expected.add(relative)
        ipk = ipk_source / relative
        if not ipk.is_file():
            bb.fatal('Missing prebuilt IPK: %s' % ipk)
        expected_sha256 = d.getVarFlag('SRC_URI', name + '.sha256sum')
        if not expected_sha256:
            bb.fatal('Missing SHA-256 for prebuilt IPK: %s' % ipk.name)
        digest = hashlib.sha256(ipk.read_bytes()).hexdigest()
        if digest != expected_sha256:
            bb.fatal('Prebuilt IPK checksum mismatch: %s' % ipk)

    actual = {p.relative_to(ipk_source) for p in ipk_source.glob('*/*.ipk')}
    if not expected or actual != expected:
        bb.fatal('Prebuilt package list differs from recipe for %s' % d.getVar('PN'))

    actual_package_files = {}
    actual_package_directories = {}
    for ipk in sorted(ipk_source.glob('*/*.ipk')):
        with tempfile.TemporaryDirectory(dir=str(workdir)) as tmp:
            subprocess.run(['ar', 'x', str(ipk)], cwd=tmp, check=True)
            control_members = list(pathlib.Path(tmp).glob('control.tar.*'))
            if len(control_members) != 1:
                bb.fatal('Invalid IPK control member: %s' % ipk)
            with tarfile.open(control_members[0], 'r:*') as control_archive:
                control_file = control_archive.extractfile('./control') or control_archive.extractfile('control')
                if control_file is None:
                    bb.fatal('Missing IPK control data: %s' % ipk)
                package_name = next((line.split(': ', 1)[1] for line in control_file.read().decode(errors='replace').splitlines() if line.startswith('Package: ')), None)
            if not package_name or package_name in actual_package_files:
                bb.fatal('Missing or duplicate package name in IPK: %s' % ipk)
            data_members = list(pathlib.Path(tmp).glob('data.tar.*'))
            if len(data_members) != 1:
                bb.fatal('Invalid IPK data member: %s' % ipk)
            with tarfile.open(data_members[0], 'r:*') as payload:
                members = payload.getmembers()
                paths = sorted('/' + member.name.lstrip('./') for member in members if member.isfile() or member.issym() or member.islnk())
                directories = sorted('/' + member.name.lstrip('./').rstrip('/') for member in members if member.isdir())
                actual_package_files[package_name] = paths
                empty_directories = [directory for directory in directories
                                     if not any(path.startswith(directory.rstrip('/') + '/') for path in paths)
                                     and not any(other != directory and other.startswith(directory.rstrip('/') + '/') for other in directories)]
                if empty_directories:
                    actual_package_directories[package_name] = empty_directories
                payload.extractall(source)

    if actual_package_files != package_files or actual_package_directories != expected_directories:
        bb.fatal('IPK payload file/directory lists do not match the checked-in manifest for %s' % d.getVar('PN'))
}

addtask prepare_binary_package after do_unpack before do_populate_lic do_install
do_prepare_binary_package[file-checksums] += "${QCOM_PREBUILT_LAYERDIR}/recipes-binary/package-files/${BPN}.json:True"

do_install:append() {
    rm -rf "${D}${base_prefix}/licenses"
}
