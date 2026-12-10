# EdgeFirst DMA-BUF support for Neutron Delegate (EDGEAI-1188)
#
# Adds hal_dmabuf_* symbol exports and /proc/self/fd scanning for
# DMA-BUF buffer discovery, enabling zero-copy GPU->NPU sharing.
# Requires the neutron kernel dma_buf_export support (EDGEAI-1186):
# the layer's patch on kernels that lack it, in-tree (053be821725d) on wrynose.
#
# dd81103 adds the per-delegate DMA-BUF registry so multiple interpreter
# contexts (worker pools for overlapped inference) can run zero-copy
# concurrently in one process.

NEUTRON_DELEGATE_SRC = "git://github.com/EdgeFirstAI/tflite-neutron-delegate.git;protocol=https"

# The revision on the fork's edgefirst branch is selected by the NXP release
# that SRCBRANCH_neutron names.
python () {
    import re
    revision = "dd81103c1305b0ee7e49cde51624cda18f7dd51c"
    match = re.match(r"lf-(\d+\.\d+\.\d+)_", d.getVar("SRCBRANCH_neutron") or "")
    release = match.group(1) if match else "0"
    if bb.utils.vercmp_string(release, "6.18.54") >= 0:
        revision = "95f7810d6a32d7d1a2c68696ccf9ab52e0407161"
    elif bb.utils.vercmp_string(release, "6.18.37") >= 0:
        revision = "0222a8db3aa109871b7eec3d3af151563bf70d94"
    d.setVar("SRCBRANCH_neutron", "edgefirst")
    d.setVar("SRCREV_neutron", revision)
}

DEPENDS:append = " edgefirst-hal"
