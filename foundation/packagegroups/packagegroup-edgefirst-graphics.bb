SUMMARY = "EdgeFirst Perception Platform - GPU and compositor"
DESCRIPTION = "The Wayland compositor, plus the machine's GPU userspace \
from the silicon layer. weston-examples carries weston-simple-egl for a direct GLES \
smoke test."

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10"

PACKAGE_ARCH = "${MACHINE_ARCH}"

inherit packagegroup

RDEPENDS:${PN} = " \
    weston \
    weston-init \
    weston-examples \
"
