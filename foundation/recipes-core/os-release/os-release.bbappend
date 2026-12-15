# Names the EdgeFirst release in /etc/os-release, next to the vendor's own
# version, when EDGEFIRST_VERSION is set. Images that update with apt also get
# a package revision that follows the EdgeFirst version.

python () {
    version = d.getVar("EDGEFIRST_VERSION")
    if not version:
        return
    d.appendVar("OS_RELEASE_FIELDS", " EDGEFIRST_RELEASE EDGEFIRST_VERSION EDGEFIRST_BSP")
    d.setVar("EDGEFIRST_BSP", d.getVar("EDGEFIRST_FEED_BSP"))
    d.setVar("PRETTY_NAME", "EdgeFirst Yocto %s for %s BSP %s" % (
        version, d.getVar("EDGEFIRST_VENDOR"), d.getVar("EDGEFIRST_BSP_VERSION")))
    if d.getVar("EDGEFIRST_APT_FEED") == "1":
        d.setVar("PR", "r0." + version)
}
