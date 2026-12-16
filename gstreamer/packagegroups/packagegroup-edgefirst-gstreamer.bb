SUMMARY = "EdgeFirst Perception Platform - GStreamer/NNStreamer ML pipelines"
DESCRIPTION = "The GStreamer stack of an EdgeFirst image: the VideoStream \
GStreamer plugin, the codec group, EdgeFirst's GStreamer elements when \
edgefirst-gstreamer is built, and the platform plugin set the silicon layer \
adds."

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10"

PACKAGE_ARCH = "${MACHINE_ARCH}"

inherit packagegroup

RDEPENDS:${PN} = " \
    packagegroup-edgefirst \
    packagegroup-edgefirst-codec \
    videostream-gstreamer \
    ${@'' if d.getVarFlag('SKIP_RECIPE', 'edgefirst-gstreamer') else 'edgefirst-gstreamer'} \
"

