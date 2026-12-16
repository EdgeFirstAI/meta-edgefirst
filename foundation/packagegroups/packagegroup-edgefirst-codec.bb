SUMMARY = "EdgeFirst Perception Platform - hardware video codecs"
DESCRIPTION = "Userspace needed to drive the SoC video encoder and decoder \
through the V4L2 memory-to-memory API. No GStreamer: EdgeFirst's own \
components open the V4L2 codec nodes directly, so this is separable from \
packagegroup-edgefirst-gstreamer and useful on its own. \
The silicon layer adds what its SoC needs."

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10"

PACKAGE_ARCH = "${MACHINE_ARCH}"

inherit packagegroup

RDEPENDS:${PN} = ""
