inherit deploy
SUMMARY = "U-Boot for AX3000 EVB"
DESCRIPTION = "U-Boot bootloader for the Axiado AX3000 EVB, using an external source tree."

LICENSE = "GPL-2.0-or-later"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/GPL-2.0-or-later;md5=fed54355545ffd980b814dab4a3b312c"

#inherit uboot-ext-src

# Point to your external U-Boot/Linux source directory
#EXTERNALSRC = "/home/aziro/papan/u-boot"
EXTERNALSRC:pn-u-boot-axiado = "/home/aziro/papan/u-boot"
S = "${EXTERNALSRC}"

# This ensures the recipe is only used for the ax3000-evb machine
COMPATIBLE_MACHINE = "ax3000-evb"
#EXTERNALSRC_BUILD:pn-u-boot-axiado = "/home/aziro/papan/u-boot"
# Let Yocto know this recipe provides the u-boot binary
PROVIDES += "u-boot"
PROVIDES += "virtual/bootloader"
# 2. You need to tell Bitbake what to do during the deploy task
do_deploy() {
    install -d ${DEPLOYDIR}
    install -m 0644 ${B}/u-boot.bin ${DEPLOYDIR}/u-boot-${MACHINE}-${PV}-${PR}.bin
    
    cd ${DEPLOYDIR}
    ln -sf u-boot-${MACHINE}-${PV}-${PR}.bin u-boot.bin
}

# 3. Add the task to the build sequence
addtask deploy before do_build after do_compile
