SUMMARY = "EdgeFirst Perception Platform - Ara-2 NPU"
DESCRIPTION = "The Ara-2 runtime and the EdgeFirst Ara-2 Python bindings, \
for Ara-2 accelerators on M.2 PCIe or USB. The runtime is NXP's \
imx-nxp-ara2, which the BSP or meta-edgefirst-imx provides."

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10"

PACKAGE_ARCH = "${MACHINE_ARCH}"

inherit packagegroup

RDEPENDS:${PN} = " \
    imx-nxp-ara2 \
    edgefirst-ara2 \
"
