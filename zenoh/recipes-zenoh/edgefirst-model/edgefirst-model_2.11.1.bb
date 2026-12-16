DESCRIPTION = "EdgeFirst Model Service"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${BPN}-LICENSE;md5=3929fde384c07d35ed0d6f0c925f2a12"

FILESEXTRAPATHS:prepend := "${THISDIR}/files:"
SRC_URI = "\
    https://github.com/EdgeFirstAI/model/releases/download/v${PV}/edgefirst-model-linux-${TARGET_ARCH};downloadfilename=edgefirst-model;name=binary \
    https://github.com/EdgeFirstAI/model/releases/download/v${PV}/model.default;downloadfilename=edgefirst-model.default;name=default \
    https://raw.githubusercontent.com/EdgeFirstAI/model/v${PV}/LICENSE;downloadfilename=${BPN}-LICENSE;name=license \
    file://edgefirst-model.service \
"
SRC_URI[license.sha256sum] = "acbbda305958ff27afe43eeef4a77d48ef9d99364e772ba319d1d38ae759ae43"
SRC_URI[default.sha256sum] = "4d8d9ca2733d52b0afd9bad43fa9928b9dffda9e8c6d37147e08d2d68afaeb26"

BINARY_SHA256SUM[aarch64] = "05b7ace863e9f306403fa5e073c11654740d242557d9184f2e64cbc1e4be128a"
BINARY_SHA256SUM[x86_64] = "92505224ea02b944ad8a21661d1ac411a88d43b65fbedae9d026ff0f964aff76"

python () {
    arch = d.getVar('TARGET_ARCH')
    sha256 = d.getVarFlag('BINARY_SHA256SUM', arch)
    if sha256:
        d.setVarFlag('SRC_URI', 'binary.sha256sum', sha256)
}

# The default MODEL below names a file from edgefirst-modelzoo, so the
# service cannot start without it installed.
RDEPENDS:${PN} = "edgefirst-modelzoo-yolov8n-det"
RRECOMMENDS:${PN} = "tensorflow-lite"

S = "${@d.getVar('UNPACKDIR') or d.getVar('WORKDIR')}"

inherit features_check systemd

do_install:append () {
    install -d ${D}${systemd_system_unitdir}
    install -d ${D}${sysconfdir}/default
    install -d ${D}${bindir}

    install -m 0644 ${S}/edgefirst-model.service ${D}${systemd_system_unitdir}
    install -m 0644 ${S}/edgefirst-model.default ${D}${sysconfdir}/default/edgefirst-model
    install -m 0755 ${S}/edgefirst-model ${D}${bindir}/edgefirst-model

    # The released model.default ships MODEL="" for an option the service
    # treats as required, so an image installing this recipe alone gets a
    # service that cannot start. Point it at the YOLOv8n detection model
    # from edgefirst-modelzoo (RDEPENDS above), which every EdgeFirst image
    # already carries. Distro layers may still override MODEL for their own
    # hardware; this only supplies a working default.
    sed -i 's|^MODEL=.*|MODEL="${datadir}/edgefirst/modelzoo/yolov8n-det-int8-smart.tflite"|' \
        ${D}${sysconfdir}/default/edgefirst-model
}

REQUIRED_DISTRO_FEATURES = "systemd"
SYSTEMD_SERVICE:${PN} = "edgefirst-model.service"
SYSTEMD_AUTO_ENABLE = "disable"

INSANE_SKIP:${PN} += "already-stripped"

FILES:${PN} += "${systemd_system_unitdir}"
FILES:${PN} += "${sysconfdir}"
FILES:${PN} += "${bindir}"
