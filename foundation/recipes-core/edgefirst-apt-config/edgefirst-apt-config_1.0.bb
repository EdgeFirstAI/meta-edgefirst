SUMMARY = "apt feed for EdgeFirst Yocto"
DESCRIPTION = "Points apt at the signed EdgeFirst package feed for this BSP, \
installs the key the feed is signed with, and pins the feed so that apt \
makes the board match it even where a version string compares lower."
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "file://edgefirst-release-upgrade file://edgefirst-systemctl ${@'file://' + d.getVar('EDGEFIRST_FEED_KEYRING') if d.getVar('EDGEFIRST_FEED_KEYRING') else ''}"

PR = "r4"

# Follows the release so that moving to a new quarterly release installs the
# configuration of its feed.
PV = "${@d.getVar('EDGEFIRST_VERSION') or '1.0'}"
PACKAGE_ARCH = "${MACHINE_ARCH}"

S = "${@d.getVar('UNPACKDIR') or d.getVar('WORKDIR')}"

# Feed layout: <EDGEFIRST_FEED_URI>/<YYYY.MM>/<EDGEFIRST_FEED_BSP>/<machine>/<package arch>/.
# Every machine has a feed of its own. Machines of one SoC family share package
# architecture names (armv8-2a-mx95, for one) but not always the contents of a
# package of that name, so a directory is never shared between machines.
# A feed is a rolling channel: PATCH updates of a quarterly release replace its
# contents. A board follows its release's feed until edgefirst-release-upgrade
# moves it to the next one. EDGEFIRST_FEED_BSP has no default so that a build
# which does not publish a feed cannot ship a source that points at one.
EDGEFIRST_FEED_MACHINE ?= "${MACHINE}"

# Every architecture directory the machine installs from is listed whether or
# not it holds packages, and the publisher creates an index for each of them.
EDGEFIRST_FEED_ARCHS ?= "${PACKAGE_ARCHS}"

python () {
    if d.getVar("EDGEFIRST_APT_FEED") != "1":
        raise bb.parse.SkipRecipe("EDGEFIRST_APT_FEED is not 1")
}

KEYRING = "${datadir}/keyrings/${EDGEFIRST_FEED_KEYRING}"

do_install() {
    if [ -z "${EDGEFIRST_FEED_BSP}" ] || [ -z "${EDGEFIRST_RELEASE}" ]; then
        bbfatal "EDGEFIRST_FEED_BSP and EDGEFIRST_VERSION must be set"
    fi
    if [ -z "${EDGEFIRST_FEED_URI}" ] || [ -z "${EDGEFIRST_FEED_KEYRING}" ]; then
        bbfatal "EDGEFIRST_FEED_URI and EDGEFIRST_FEED_KEYRING must be set"
    fi

    install -d ${D}${datadir}/keyrings
    install -m 0644 ${S}/${EDGEFIRST_FEED_KEYRING} ${D}${KEYRING}

    install -d ${D}${sysconfdir}/apt/sources.list.d
    for arch in ${EDGEFIRST_FEED_ARCHS}; do
        echo "deb [signed-by=${KEYRING}] ${EDGEFIRST_FEED_URI}/${EDGEFIRST_RELEASE}/${EDGEFIRST_FEED_BSP}/${EDGEFIRST_FEED_MACHINE}/$arch ./" \
            >> ${D}${sysconfdir}/apt/sources.list.d/edgefirst.list
    done

    install -d ${D}${sysconfdir}/edgefirst
    cat > ${D}${sysconfdir}/edgefirst/feed.conf <<CONF
EDGEFIRST_FEED_URI=${EDGEFIRST_FEED_URI}
EDGEFIRST_FEED_MACHINE=${EDGEFIRST_FEED_MACHINE}
EDGEFIRST_FEED_MACHINE_ARCH=${MACHINE_ARCH}
EDGEFIRST_KEYRING=${KEYRING}
CONF

    install -d ${D}${sbindir}
    install -m 0755 ${S}/edgefirst-release-upgrade ${D}${sbindir}/edgefirst-release-upgrade

    # Kernel module packages are named by kernel version and installed beside
    # each other until the old kernel is removed, but a module's autoload
    # configuration has the same path in every one of them. dpkg keeps the file
    # when either package is removed.
    install -d ${D}${sysconfdir}/apt/apt.conf.d
    cat > ${D}${sysconfdir}/apt/apt.conf.d/50edgefirst <<APTCONF
Dpkg::Options { "--force-overwrite"; };
DPkg::Path "${libdir}/edgefirst/dpkg-path:/usr/sbin:/usr/bin:/sbin:/bin";
APTCONF

    install -d ${D}${libdir}/edgefirst/dpkg-path
    install -m 0755 ${S}/edgefirst-systemctl ${D}${libdir}/edgefirst/dpkg-path/systemctl

    install -d ${D}${sysconfdir}/apt/preferences.d
    cat > ${D}${sysconfdir}/apt/preferences.d/edgefirst <<PREF
Package: *
Pin: origin ${@(d.getVar('EDGEFIRST_FEED_URI') or '//').split('/')[2].split(':')[0]}
Pin-Priority: 1001
PREF
}

# The feed list and its pin follow the address in feed.conf.
pkg_postinst:${PN}() {
    if [ -z "$D" ]; then
        uri="$(. ${sysconfdir}/edgefirst/feed.conf; echo "$EDGEFIRST_FEED_URI")"
        if [ -n "$uri" ]; then
            uri_sed="$(printf '%s' "$uri" | sed 's/[\\#&]/\\&/g')"
            host_sed="$(printf '%s' "$uri" | cut -d/ -f3 | cut -d: -f1 | sed 's/[\\#&]/\\&/g')"
            sed -i "s#] [^ ]*/${EDGEFIRST_RELEASE}/#] $uri_sed/${EDGEFIRST_RELEASE}/#" ${sysconfdir}/apt/sources.list.d/edgefirst.list
            sed -i "s#^Pin: origin .*#Pin: origin $host_sed#" ${sysconfdir}/apt/preferences.d/edgefirst
        fi
    fi
}

CONFFILES:${PN} = "${sysconfdir}/edgefirst/feed.conf"

FILES:${PN} = "${datadir}/keyrings ${sysconfdir}/apt ${sysconfdir}/edgefirst ${sbindir}/edgefirst-release-upgrade ${libdir}/edgefirst"

RDEPENDS:${PN} = "apt gnupg ca-certificates"
