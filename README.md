<!-- SPDX-FileCopyrightText: 2026 Qualcomm Technologies, Inc.
     SPDX-License-Identifier: Apache-2.0 -->

# meta-cmf-qcom: selected source builds and proprietary prebuilts

Release: NHSS.RDK.14.1.r1
Machine: ipq52xx_64-rdk-broadband
Yocto/RDK series: Kirkstone
Kernel ABI: 6.6.147+yocto

This single layer combines meta-ipq and meta-cmf-ipq. Nine providers that
previously supplied 50 OSS-declared IPKs now use source recipes:
open-mac80211, qca-ssdk-shell, hal-dhcpv4c-generic, hal-ethsw-generic,
hal-platform-generic, hal-vlan-generic, hal-wifi-generic, rdk-wifi-hal,
and rdk-wifi-libhostap. Their binary recipes and metadata bundles are retired.

The common prebuilt folder contains 162 IPKs from 50 remaining providers.
All 162 have proprietary declarations in the inventory; no OSS-declared
IPKs remain in this input. The 50 small `qcom-release-metadata/*.tar.gz`
bundles contain provider metadata and original license evidence, with no
embedded IPKs. They are kept outside this layer because they include
proprietary notices; obtain them from the private release inputs. The 50
binary recipes inherit OE-Core's `bin_package` class. Their shared include
prepares payload trees from the supplied IPKs, and package-file manifests
preserve the original subpackage file assignments and are checked against
each IPK during the build. The generated feed IPKs are rebuilt from those
payloads, so their archive bytes are not identical to the supplied IPKs.
Other OSS providers, including the kernel and U-Boot, compile from source.

## Customer source inputs

Use customer-oss-pinned-14.1r1.xml to obtain the permitted OSS/RDK checkout.
Extract qcom-selected-source-components-14.1r1-20261211.tar.gz at workspace
root, above qrdk. It supplies the five HAL source components under
qrdk/rdkb/devices/ipq/hal and qrdk/qca/src/qcn-app-extns/qacs. These files
come from six HY-tagged source projects, now supplied specifically for the
seven providers the user authorized building from source. Their original
notices remain intact. The other HY source projects remain excluded.

The Qualcomm platform implementation platform_ud.c and the public
cfg80211_nlwrapper_api.h header are included in this recipe layer. The
header is explicitly fetched for hal-wifi-generic because it is absent
from the prebuilt development packages. Retained OSS projects provide
hostapd, wlan-app-extns, mac80211, qca-wifi-oss headers, and other dependencies.
The separate Excel retains declared package licenses and source project paths.
Recipe declarations and build validation do not constitute license clearance.

## Build

Check out this repository at `qrdk/meta-cmf-qcom`. Register only
`meta-cmf-qcom` in `BBLAYERS`, replacing the separate `meta-cmf-ipq` and
`meta-ipq` layers. From `qrdk`, initialize the build with
`source meta-cmf-qcom/setup-environment`.
Keep the supplied common IPK folder and private `qcom-release-metadata`
folder alongside meta-cmf-qcom, or configure the paths separately:

```bitbake
QCOM_PREBUILT_IPK_DIR = "/path/to/qcom-prebuilt-ipks"
QCOM_PREBUILT_RELEASE_METADATA_DIR = "/path/to/qcom-release-metadata"
```

The default is qrdk/qcom-prebuilt-ipks. To fetch from a common Artifactory
folder, configure its trailing-slash URL:

```bitbake
QCOM_PREBUILT_IPK_BASE_URI = "https://ARTIFACTORY_HOST/artifactory/REPOSITORY/RELEASE/ipks/"
```

From qrdk, initialize the default `build-customer` directory with the combined
layer's setup script and template. Pass an optional directory name to use a
different build directory:

```sh
umask 022
source meta-cmf-qcom/setup-environment
bitbake rdk-generic-broadband-image
```

Recipe downloads and access to the OSS source repositories are required
separately. The layer and selected-source archives are not a complete
OSS/RDK source checkout or download/sstate cache.

## Earlier source-replacement validation on December 11, 2026

All seven restored provider builds passed: 1,556 tasks succeeded, with
1,490 reused and 56 warnings. The final full image build passed:
7,579 tasks succeeded, 7,253 reused, and 105 warnings.
The rootfs retains the same 1,080 package names. All 50 expected source
replacement IPKs exist and are absent from the prebuilt inputs; their
payload file paths match the originals. All 162 remaining original IPK
hashes match. All 1,358 wireless reference exports and CRCs match.
The selected source projects match clean reference checkouts and pinned
revisions. Source downloads and sstate were reused. Board boot and driver
runtime testing, and the actual Artifactory endpoint, were not tested.

The qca-nss-ppe-ds startup files use stable fetch/install paths. Proprietary
IPK recipes inherit OE-Core's `bin_package`; the shared include verifies the
input IPKs and the generated package file/directory manifests. Original source
and recipe notices, including the retained OSS-feed
parse_ath12k_minidump.sh notice, remain available for review.

## Binary-input image validation on December 15, 2026

Using OE-Core's `bin_package`, `rdk-generic-broadband-image` completed for
`ipq52xx_64-rdk-broadband`: all 7,628 tasks succeeded, with 7,017 reused and
328 warnings. The image produced ext4, squashfs, squashfs-xz, UBI, and tar
artifacts under `tmp/deploy/images/ipq52xx_64-rdk-broadband`. The rootfs
package database includes the prebuilt `nss-pon-drv`, `qca-athdiag`,
`qca-cfg80211`, and `qca-cfg80211tool` packages; `/bin/ash` resolves to the
BusyBox applet supplied by the declared runtime dependency.

Warnings include `license-file-missing` for the custom
`Qualcomm-Technologies-Inc.-Proprietary` identifier. The provider-specific
checked notice files are collected, but the image license QA also expects a
generic license text for that identifier. Do not treat the successful build
as legal approval; provide a legal-approved generic license mapping/text if a
warning-free license manifest is required. Kernel and U-Boot are compiled
from their OSS recipes in this build; the supplied common IPK folder contains
no kernel-image or U-Boot IPKs. Board boot and driver runtime testing were not
performed.
