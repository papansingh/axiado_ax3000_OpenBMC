SUMMARY = "Linux kernel for Axiado Platforms"
SECTION = "kernel"
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://COPYING;md5=6bc538ed5bd9a7fc9398086aedcd7e46"

inherit kernel
inherit kernel-yocto

# Bitbake needs to see at least the defconfig here
SRC_URI = "file://defconfig"

LINUX_VERSION = "6.19-rc7"
# Updated to a version that actually exists in 2026
PV = "${LINUX_VERSION}+git${SRCPV}"

COMPATIBLE_MACHINE = "ax3000-evb"

KMACHINE:ax3000-evb = "ax3000-evb"
KBRANCH = "linux-6.19.y"
KMETA = "kernel-meta"
# S must point to where externalsrc will put the code
S = "${WORKDIR}/git"
