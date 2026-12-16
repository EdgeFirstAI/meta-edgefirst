SUMMARY = "EdgeFirst Perception Platform - NPU runtime"
DESCRIPTION = "TensorFlow Lite plus the NPU runtime and delegate for the \
machine's accelerator, which the silicon layer adds."

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10"

PACKAGE_ARCH = "${MACHINE_ARCH}"

inherit packagegroup

RDEPENDS:${PN} = " \
    tensorflow-lite \
"
