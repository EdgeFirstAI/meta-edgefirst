# Moves pseudo 1.9.0 on scarthgap and walnascar to 1.9.8, which wraps openat2().
# Drops 0001-configure-Prune-PIE-flags.patch, which 1.9.8 includes, and uses an
# older-glibc-symbols.patch refreshed for 1.9.8. A pseudo version set by another
# layer is left as it is.

EDGEFIRST_PSEUDO_198_FILES := "${THISDIR}/pseudo-1.9.8"

python () {
    series = set((d.getVar("LAYERSERIES_CORENAMES") or "").split())
    if not series & {"scarthgap", "walnascar"}:
        return
    if not (d.getVar("PV") or "").startswith("1.9.0"):
        return
    d.setVar("SRCREV", "823895ba708c63f6ae4dcbfc266210f26c02c698")
    d.setVar("PV", "1.9.8+git")
    d.setVar("SRC_URI", " ".join(u for u in d.getVar("SRC_URI").split()
                                 if u != "file://0001-configure-Prune-PIE-flags.patch"))
    d.prependVar("FILESEXTRAPATHS", d.getVar("EDGEFIRST_PSEUDO_198_FILES") + ":")
}
