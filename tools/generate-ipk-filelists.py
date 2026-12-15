#!/usr/bin/env python3
# SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
# SPDX-License-Identifier: Apache-2.0
"""Generate package-to-file manifests from the release IPKs."""

import argparse
import json
import pathlib
import re
import subprocess
import tarfile
import tempfile


IPK_REFERENCE = re.compile(r"([A-Za-z0-9][A-Za-z0-9+_.-]*\.ipk);name=ipk\d+")


def read_control(ipk: pathlib.Path) -> str:
    with tempfile.TemporaryDirectory() as temp_dir:
        subprocess.run(["ar", "x", str(ipk.resolve())], cwd=temp_dir, check=True)
        control_archives = list(pathlib.Path(temp_dir).glob("control.tar.*"))
        if len(control_archives) != 1:
            raise ValueError(f"expected one control archive in {ipk}")
        with tarfile.open(control_archives[0], "r:*") as archive:
            control = archive.extractfile("./control") or archive.extractfile("control")
            if control is None:
                raise ValueError(f"missing control metadata in {ipk}")
            for line in control.read().decode(errors="replace").splitlines():
                if line.startswith("Package: "):
                    return line.split(": ", 1)[1]
    raise ValueError(f"missing Package field in {ipk}")


def read_payload_paths(ipk: pathlib.Path) -> tuple[list[str], list[str]]:
    with tempfile.TemporaryDirectory() as temp_dir:
        subprocess.run(["ar", "x", str(ipk.resolve())], cwd=temp_dir, check=True)
        data_archives = list(pathlib.Path(temp_dir).glob("data.tar.*"))
        if len(data_archives) != 1:
            raise ValueError(f"expected one data archive in {ipk}")
        with tarfile.open(data_archives[0], "r:*") as archive:
            paths = []
            directories = []
            for member in archive.getmembers():
                if not (member.isfile() or member.issym() or member.islnk() or member.isdir()):
                    continue
                path = pathlib.PurePosixPath(member.name)
                while path.parts and path.parts[0] in (".", ""):
                    path = pathlib.PurePosixPath(*path.parts[1:])
                if path.is_absolute() or ".." in path.parts:
                    raise ValueError(f"unsafe payload path {member.name!r} in {ipk}")
                normalized = "/" + path.as_posix()
                if member.isdir():
                    directories.append(normalized.rstrip("/"))
                else:
                    paths.append(normalized)
            paths = sorted(paths)
            empty_directories = sorted(
                directory for directory in directories
                if not any(path.startswith(directory.rstrip("/") + "/") for path in paths)
                and not any(other != directory and other.startswith(directory.rstrip("/") + "/") for other in directories)
            )
            return paths, empty_directories


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("ipk_dir", type=pathlib.Path, help="flat folder containing the release IPKs")
    parser.add_argument(
        "--layer-dir",
        type=pathlib.Path,
        default=pathlib.Path(__file__).resolve().parents[1],
        help="meta-cmf-qcom layer directory (default: this script's parent repository)",
    )
    args = parser.parse_args()
    recipe_dir = args.layer_dir / "recipes-binary"
    manifest_dir = recipe_dir / "package-files"
    manifest_dir.mkdir(parents=True, exist_ok=True)

    for recipe in sorted(recipe_dir.glob("*/*.bb")):
        references = IPK_REFERENCE.findall(recipe.read_text())
        if not references:
            continue
        package_files: dict[str, list[str]] = {}
        package_directories: dict[str, list[str]] = {}
        all_paths: dict[str, str] = {}
        for filename in references:
            ipk = args.ipk_dir / pathlib.Path(filename).name
            if not ipk.is_file():
                raise FileNotFoundError(f"{recipe}: missing input IPK {ipk}")
            package = read_control(ipk)
            if package in package_files:
                raise ValueError(f"{recipe}: duplicate package name {package}")
            paths, directories = read_payload_paths(ipk)
            for path in paths:
                previous = all_paths.get(path)
                if previous:
                    raise ValueError(f"{recipe}: {path} occurs in both {previous} and {package}")
                all_paths[path] = package
            package_files[package] = paths
            if directories:
                package_directories[package] = directories

        output = manifest_dir / f"{recipe.parent.name}.json"
        if package_directories:
            package_files["__directories__"] = package_directories
        output.write_text(json.dumps(package_files, indent=2, sort_keys=True) + "\n")
        print(f"{output}: {len(references)} packages, {len(all_paths)} payload paths, {sum(map(len, package_directories.values()))} empty directories")


if __name__ == "__main__":
    main()
