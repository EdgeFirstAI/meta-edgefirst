DEPENDS += "gstreamer1.0 gstreamer1.0-plugins-base"

PACKAGES =+ "${PN}-gstreamer"

do_install:append () {
    install -d ${D}${libdir}/gstreamer-1.0
    install -m 0755 ${S}/lib/gstreamer-1.0/libgstvideostream.so ${D}${libdir}/gstreamer-1.0
}

FILES:${PN}-gstreamer = "${libdir}/gstreamer-1.0"
INSANE_SKIP:${PN}-gstreamer += "ldflags"
