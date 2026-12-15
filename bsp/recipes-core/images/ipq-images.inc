# This include forces the generation of a ubinize UBI image
# file with having total three UBI volumes as kernel, ubi_rootfs
# and rootfs_data.

IMAGE_TYPEDEP_ubi        = "squashfs squashfs-xz"
ITB_IMAGE_NAME_ipq40xx   = "fit-qcom-ipq40xx-ap.dkxx.itb"
ITB_IMAGE_NAME_ipq807x   = "fit-qcom-ipq807x-ap.hkxx.itb"
ITB_IMAGE_NAME_ipq807x_64   = "fit-qcom-ipq807x-ap.hkxx.itb"
ITB_IMAGE_NAME_ipq95xx   = "fit-ipq95xx-ap.alxx.itb"
ITB_IMAGE_NAME_ipq95xx_64   = "fit-ipq95xx-ap.alxx.itb"
ITB_IMAGE_NAME_ipq53xx   = "fit-ipq53xx-ap.mixx.itb"
ITB_IMAGE_NAME_ipq53xx_64   = "fit-ipq53xx-ap.mixx.itb"
ITB_IMAGE_NAME_ipq54xx   = "fit-ipq54xx-ap.maxx.itb"
ITB_IMAGE_NAME_ipq54xx_64   = "fit-ipq54xx-ap.maxx.itb"
ITB_IMAGE_NAME_ipq52xx   = "fit-ipq52xx-ap.hmxx.itb"
ITB_IMAGE_NAME_ipq52xx_64   = "fit-ipq52xx-ap.hmxx.itb"
ITB_IMAGE_NAME_ipq96xx   = "fit-ipq96xx-ap.jhxx.itb"
ITB_IMAGE_NAME_ipq96xx_64   = "fit-ipq96xx-ap.jhxx.itb"

DEPENDS += " padjffs2-native "
IMAGE_POSTPROCESS_COMMAND += "add_deadcode_rootfs ;"

add_deadcode_rootfs() {
   ${STAGING_BINDIR_NATIVE}/padjffs2 ${IMGDEPLOYDIR}/${IMAGE_NAME}${IMAGE_NAME_SUFFIX}.squashfs-xz 4 8 16 64 128 256
}

UBINIZE_CFG              = "${DEPLOY_DIR_IMAGE}/ubinize-${MACHINE}.cfg"

IMAGE_PREPROCESS_COMMAND += "create_ipq_ubi_img;"
SOC_TYPE="${@d.getVar('SOC_FAMILY', True).split(':')[1]}"
IMAGE_NAME_SUFFIX ??= ".rootfs"

create_ipq_ubi_img() {
   create_ubinize_config
}

create_ubinize_config() {
   echo \[kernel\] > "${UBINIZE_CFG}"
   echo mode=ubi >> "${UBINIZE_CFG}"
   echo "$SOC_TYPE" >> "${UBINIZE_CFG}"
   echo image="${DEPLOY_DIR_IMAGE}/${ITB_IMAGE_NAME_${SOC_TYPE}}" >> "${UBINIZE_CFG}"
   echo vol_id=0 >> "${UBINIZE_CFG}"
   echo vol_type=dynamic >> "${UBINIZE_CFG}"
   echo vol_name=kernel >> "${UBINIZE_CFG}"

   echo \[rootfs\] >> "${UBINIZE_CFG}"
   echo mode=ubi >> "${UBINIZE_CFG}"
   echo image="${IMGDEPLOYDIR}/${IMAGE_NAME}${IMAGE_NAME_SUFFIX}.squashfs-xz" >> "${UBINIZE_CFG}"
   echo vol_id=1 >> "${UBINIZE_CFG}"
   echo vol_type=dynamic >> "${UBINIZE_CFG}"
   echo vol_name=ubi_rootfs >> "${UBINIZE_CFG}"

   echo \[rootfs_data\] >> "${UBINIZE_CFG}"
   echo mode=ubi >> "${UBINIZE_CFG}"
   echo vol_id=2 >> "${UBINIZE_CFG}"
   echo vol_type=dynamic >> "${UBINIZE_CFG}"
   echo vol_name=rootfs_data >> "${UBINIZE_CFG}"
   echo vol_size=1KiB >> "${UBINIZE_CFG}"
   echo vol_flags=autoresize >> "${UBINIZE_CFG}"
}

IMAGE_CMD_ubi() {

   ubinize ${UBINIZE_ARGS} -o ${IMGDEPLOYDIR}/${IMAGE_NAME}${IMAGE_NAME_SUFFIX}.ubi ${UBINIZE_CFG}
   mkdir -p ${IMGDEPLOYDIR}/debug/modules
   if [ -d "${IMAGE_ROOTFS}/lib/modules" ]; then
       find "${IMAGE_ROOTFS}/lib/modules" -type f -name '*.ko*' -exec cp -afn {} "${IMGDEPLOYDIR}/debug/modules/" \;
   fi
}

