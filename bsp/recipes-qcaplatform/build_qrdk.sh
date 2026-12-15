#!/bin/bash

#Copyright (c) Qualcomm Technologies, Inc. and/or its subsidiaries.
#All rights reserved.
#Confidential and Proprietary - Qualcomm Technologies, Inc.

# Function to display usage
usage() {
    echo "Usage: $0 -t <target> -a <qrdk_release_tag> -c <chipcode_release_tag> -d <distros> -u <customer>"
    exit 1
}

# Parse command-line arguments
while getopts "t:a:c:d:u:" opt; do
    case $opt in
        t) target="$OPTARG";;
        a) qrdk_release_tag="$OPTARG";;
        c) chipcode_release_tag="$OPTARG";;
        d) distros="$OPTARG";;
        u) customer="$OPTARG";;
        *) usage;;
    esac
done

# Check if all arguments are provided
if [ -z "$target" ] || [ -z "$qrdk_release_tag" ] || [ -z "$chipcode_release_tag" ] || [ -z "$distros" ] || [ -z "$customer" ]; then
    usage
fi

# Get the current working directory name
DIR_NAME=$(basename "$PWD")
export DIR_NAME
OEM_DIR="${DIR_NAME}"
export OEM_DIR

# Determine the base URL and sub-distro suffix based on the directory name
BASE_URL="https://qpm-git.qualcomm.com/home2/git/${customer}/${DIR_NAME}"
echo "Base URL: $BASE_URL"
if [[ $DIR_NAME == *"internal"* ]]; then
    SUB_DISTRO_SUFFIX="-"
else
    SUB_DISTRO_SUFFIX="_"
fi

export BASE_URL
export SUB_DISTRO_SUFFIX

# Remove Unwanted directories based on target
case $target in
    "IPQ54xx")
        rm -rf IPQ9574.RDK.* IPQ5322.RDK.* WLAN.HK.* RPM.BF.2.4.1 TMEL.WNS.2.0 TMEL.WNS.2.1 TZ.WIN.1.0 BOOT.XF.0.3.1.2
        ;;
    "IPQ95xx")
        rm -rf IPQ5322.RDK.* IPQ5424.RDK.* TMEL.WNS.2.1 TMEL.WNS.2.2 TZ.WIN_WC.1.0 BOOT.MXF.2.3.1
        ;;
    "IPQ53xx")
        rm -rf IPQ9574.RDK.* IPQ5424.RDK.* WLAN.HK.* RPM.BF.2.4.1 TMEL.WNS.2.0 TMEL.WNS.2.2 TZ.WIN_WC.1.0 BOOT.MXF.2.3.1
        ;;
esac

# Copy all files from subdirectories to the current directory
cp -rf */* .

# Initialize repo and sync RDK code
repo init --depth=1 -u https://git.codelinaro.org/clo/qrdk/releases/manifest/qrdk -b release -m "$qrdk_release_tag"

# Check if the repo init command was successful
if [ $? -ne 0 ]; then
    echo "Initial repo init failed. Using alternate repo init."
    rm -rf .repo
    repo init --depth=1 -u https://git.codelinaro.org/clo/qrdk/releases/manifest/qrdk -b release -m "$qrdk_release_tag" --repo-url=https://git.codelinaro.org/clo/la/tools/repo.git --repo-branch=qc-stable --no-clone-bundle
fi

cd ..
WS=`pwd`

# Create and navigate to the new directory
mkdir $WS/2025q1-kirkstone
cd $WS/2025q1-kirkstone
repo init --depth=1 -u https://code.rdkcentral.com/r/rdkcmf/manifests -m rdkb-extsrc.xml -b rdkb-2025q1-kirkstone

# Check if the repo init command was successful
if [ $? -ne 0 ]; then
    echo "Initial repo init failed. Using alternate repo init."
    rm -rf .repo
    repo init --depth=1 -u https://code.rdkcentral.com/r/rdkcmf/manifests -m rdkb-extsrc.xml -b rdkb-2025q1-kirkstone --repo-url=https://git.codelinaro.org/clo/la/tools/repo.git --repo-branch=qc-stable --no-clone-bundle
fi

# Copy necessary files and make modifications
cp $WS/$OEM_DIR/.repo/manifests/"$qrdk_release_tag" .repo/manifests/oe-ipq.xml
cd .repo/manifests
sed -i '/<default/d' oe-ipq.xml
sed -i "/<project/ s/^\(.*\)\( revision\)/\1 remote=\"clo\"\2/" oe-ipq.xml
sed -i 's/path="qrdk\//path="/g' oe-ipq.xml
sed -i '/name="oe-layers.xml"/a \   \ <include name="oe-ipq.xml"/>' rdkb-extsrc.xml
sed -i "s/ revision=\"main\"//g" rdkb-extsrc.xml
cd $WS/2025q1-kirkstone
repo sync -j `nproc` --no-clone-bundle --no-tags

# Sync the repo and copy proprietary files
cd $WS/$OEM_DIR
cp -rf apss_proc/out/proprietary/SRC-QRDK-Base/qrdk/meta-cmf-ipq $WS/2025q1-kirkstone/
cp -rf apss_proc/out/proprietary/SRC-QRDK-Base/qrdk/meta-ipq $WS/2025q1-kirkstone/
cp -rf apss_proc/out/proprietary/SRC-QRDK-Base/qrdk/wifi $WS/2025q1-kirkstone/
cp -rf apss_proc/out/proprietary/SRC-QRDK-Base/qrdk/common $WS/2025q1-kirkstone/
cp -rf apss_proc/out/proprietary/SRC-QRDK-Base/qrdk/rdkb/devices/ipq $WS/2025q1-kirkstone/rdkb/devices/

# Navigate to the new directory and create downloads folder
cd $WS/2025q1-kirkstone
mkdir downloads
# For IPQ95xx
if [[ "$target" == "IPQ95xx" ]]; then
    cd downloads
    cp -rf $WS/$OEM_DIR/apss_proc/out/proprietary/SRC-QRDK-Base/BIN-EIP197/qca-nss-fw-eip-al/BIN-EIP*.AL.* .
    touch BIN-EIP197.AL.3.3.tar.bz2.done
    cd $WS/2025q1-kirkstone
fi

# Modify image files
sed -i '$a IMAGE_INSTALL += "${AFC_PKGS}"' meta-cmf-ipq/recipes-core/images/rdk-generic-broadband-image.bbappend
sed 's/${FWA_PKGS}//g' -i meta-ipq/recipes-core/images/ipq-pkgs.inc
sed -i 's/i2c-rw-utils //g' meta-ipq/recipes-core/images/ipq-pkgs.inc
sed -i 's/security-assurance-test//g' meta-ipq/recipes-core/images/ipq-pkgs.inc
sed -i 's/md5=b152c8868a7440ab48e4400507f62528/md5=766cb347939931586c69ba5f13f6c545/'  ./meta-ipq/recipes-qcawifi/qca-athdiag/qca-athdiag.bb

# Handle AFC changes for 64-bit
mkdir -p prebuiltipk/64
case $target in
    "IPQ54xx")
        cp -rf $WS/$OEM_DIR/NHSS.RDK.13.1/apss_proc/out/proprietary/RBIN-AFCAgent/qca-afc-bin/ipq54xx_64/prebuilt/* $WS/2025q1-kirkstone/prebuiltipk/64/
        ;;
    "IPQ95xx")
        cp -rf $WS/$OEM_DIR/NHSS.RDK.13.1/apss_proc/out/proprietary/RBIN-AFCAgent/qca-afc-bin/ipq95xx_64/prebuilt/* $WS/2025q1-kirkstone/prebuiltipk/64/
        ;;
    "IPQ53xx")
        cp -rf $WS/$OEM_DIR/NHSS.RDK.13.1/apss_proc/out/proprietary/RBIN-AFCAgent/qca-afc-bin/ipq53xx_64/prebuilt/* $WS/2025q1-kirkstone/prebuiltipk/64/
        ;;
esac

sed -i '6i inherit prebuilt ' ./meta-ipq/recipes-qcawifi/qca-afc/qca-afc-files.bb
sed -i 's/inherit /inherit prebuilt /g' ./meta-ipq/recipes-qcawifi/qca-afc/qca-afc.bb
sed -i 's/inherit /inherit prebuilt /g' ./meta-ipq/recipes-qcawifi/qca-afc/qca-location.bb
sed -i 's/inherit /inherit prebuilt /g' ./meta-ipq/recipes-qcawifi/qca-afc/qti-encrypt.bb
sed -i 's/inherit /inherit prebuilt /g' ./meta-ipq/recipes-qcawifi/qca-afc/qti-pairing.bb
sed -i 's/inherit /inherit prebuilt /g' ./meta-ipq/recipes-qcawifi/qca-afc/qti-provisioning.bb
sed -i 's/inherit /inherit prebuilt /g' ./meta-ipq/recipes-qcawifi/qca-afc/qti-mfg-provision.bb
sed -i 's/inherit /inherit prebuilt /g' ./meta-ipq/recipes-qcawifi/qca-afc/qti-wifi-location.bb

# Check if only one of PON-SRC or PON-BIN is provided
if [[ "$distros" =~ "PON-SRC" ]] && [[ ! "$distros" =~ "PON-BIN" ]]; then
    echo "Error: Both PON-SRC and PON-BIN must be provided."
    exit 1
elif [[ ! "$distros" =~ "PON-SRC" ]] && [[ "$distros" =~ "PON-BIN" ]]; then
    echo "Error: Both PON-SRC and PON-BIN must be provided."
    exit 1
fi

# Non PON customers
if [[ ! "$distros" =~ "PON-SRC" ]] && [[ ! "$distros" =~ "PON-BIN" ]]; then
    sed '/FONTANA_PKG/d' -i meta-ipq/recipes-core/images/ipq-pkgs.inc
    sed '/FONTANA_PKG/d' -i meta-cmf-ipq/recipes-core/images/rdk-generic-broadband-image.bbappend
fi

# Handle non-AFC-DAEMON customers
if [[ ! "$distros" =~ "AFC-DAEMON" ]]; then
    sed -i '/^AFC_PKGS/s/qca-afc-daemon //g' meta-ipq/recipes-core/images/ipq-pkgs.inc
fi

cd $WS

# Process each distro
IFS=',' read -ra ADDR <<< "$distros"
for distro in "${ADDR[@]}"; do
    case $distro in
        "OEM")
            echo "OEM distro provided. Disabling PON and AFC-DAEMON distros."
            ;;
    esac
done
for distro in "${ADDR[@]}"; do
    case $distro in
        "AFC-DAEMON")
            git clone ${BASE_URL}${SUB_DISTRO_SUFFIX}afc-daemon.git
            AFC_DAEMON_DIR="${DIR_NAME}${SUB_DISTRO_SUFFIX}afc-daemon"
            cd $WS/$AFC_DAEMON_DIR || { echo "Failed to change directory"; exit 1; }
            git checkout "$chipcode_release_tag"
            cd $WS || { echo "Failed to change directory"; exit 1; }
            sed -i 's/inherit /inherit prebuilt /g' ./2025q1-kirkstone/meta-ipq/recipes-qcawifi/qca-afc-daemon/qca-afc-daemon.bb
            mkdir -p 2025q1-kirkstone/prebuiltipk/64
            case $target in
                "IPQ54xx")
                    cp -rf $WS/$AFC_DAEMON_DIR/NHSS.RDK.13.1/apss_proc/out/proprietary/RBIN-AFC-Daemon/qca-afc-daemon-bin/ipq54xx_64/prebuilt/* $WS/2025q1-kirkstone/prebuiltipk/64/
                    ;;
                "IPQ95xx")
                    cp -rf $WS/$AFC_DAEMON_DIR/NHSS.RDK.13.1/apss_proc/out/proprietary/RBIN-AFC-Daemon/qca-afc-daemon-bin/ipq95xx_64/prebuilt/* $WS/2025q1-kirkstone/prebuiltipk/64/
                    ;;
                "IPQ53xx")
                    cp -rf $WS/$AFC_DAEMON_DIR/NHSS.RDK.13.1/apss_proc/out/proprietary/RBIN-AFC-Daemon/qca-afc-daemon-bin/ipq53xx_64/prebuilt/* $WS/2025q1-kirkstone/prebuiltipk/64/
                    ;;
            esac
            ;;
    esac
done
for distro in "${ADDR[@]}"; do
    case $distro in
        "PON-SRC")
            git clone ${BASE_URL}${SUB_DISTRO_SUFFIX}pon-src.git
            PON_SRC_DIR="${DIR_NAME}${SUB_DISTRO_SUFFIX}pon-src"
            cd $WS/$PON_SRC_DIR || { echo "Failed to change directory"; exit 1; }
            git checkout "$chipcode_release_tag"
            cd $WS || { echo "Failed to change directory"; exit 1; }
            cp -rf $WS/$PON_SRC_DIR/NHSS.RDK.13.1/apss_proc/out/proprietary/RSRC-PON/qrdk/common/* $WS/2025q1-kirkstone/common/
            ;;
    esac
done
for distro in "${ADDR[@]}"; do
    case $distro in
        "PON-BIN")
            git clone ${BASE_URL}${SUB_DISTRO_SUFFIX}pon-bin.git
            PON_BIN_DIR="${DIR_NAME}${SUB_DISTRO_SUFFIX}pon-bin"
            cd $WS/$PON_BIN_DIR || { echo "Failed to change directory"; exit 1; }
            git checkout "$chipcode_release_tag"
            cd $WS || { echo "Failed to change directory"; exit 1; }
            sed -i '4i inherit prebuilt '  2025q1-kirkstone/meta-ipq/recipes-fontana/omci/omci.bb
            mkdir -p 2025q1-kirkstone/prebuiltipk/64
            case $target in
                "IPQ54xx")
                    cp -rf $WS/$PON_BIN_DIR/NHSS.RDK.13.1/apss_proc/out/proprietary/RBIN-PON/ipq54xx_64/prebuilt/* $WS/2025q1-kirkstone/prebuiltipk/64/
                    ;;
                "IPQ95xx")
                    cp -rf $WS/$PON_BIN_DIR/NHSS.RDK.13.1/apss_proc/out/proprietary/RBIN-PON/ipq95xx_64/prebuilt/* $WS/2025q1-kirkstone/prebuiltipk/64/
                    ;;
                "IPQ53xx")
                    cp -rf $WS/$PON_BIN_DIR/NHSS.RDK.13.1/apss_proc/out/proprietary/RBIN-PON/ipq53xx_64/prebuilt/* $WS/2025q1-kirkstone/prebuiltipk/64/
                    ;;
            esac
            ;;
    esac
done

# For PON customers
if [[ "$distros" =~ "PON-SRC" ]] && [[ "$distros" =~ "PON-BIN" ]]; then
    sed -i '/${FONTANA_PKG}/d' 2025q1-kirkstone/meta-cmf-ipq/recipes-core/images/rdk-generic-broadband-image.bbappend
    sed -i '/${UTILS}/a ${FONTANA_PKG} \\' 2025q1-kirkstone/meta-cmf-ipq/recipes-core/images/rdk-generic-broadband-image.bbappend
fi

echo "Please move to the 2025q1-kirkstone directory and setup-environment to Compile the QRDK Gateway or QRDK Extender Codebase for the required target (ipq95xx or ipq54xx or ipq53xx)."

# Exit the script
exit
