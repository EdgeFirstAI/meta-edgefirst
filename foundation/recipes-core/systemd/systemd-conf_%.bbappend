FILESEXTRAPATHS:prepend := "${THISDIR}/${BPN}:"

SRC_URI += "file://edgefirst-dhcp-client-id.conf"

EDGEFIRST_DHCP_DROPIN = "${@d.getVar('UNPACKDIR') or d.getVar('WORKDIR')}/edgefirst-dhcp-client-id.conf"

# Sets the DHCPv4 client identifier to the MAC on every .network unit that
# enables DHCP. Runs after the whole of do_install, including other layers'
# appends that install those units.
edgefirst_pin_dhcp_client_id() {
    for unit in ${D}${systemd_unitdir}/network/*.network; do
        [ -e "$unit" ] || continue
        grep -qE '^[[:space:]]*DHCP=' "$unit" || continue
        install -d "$unit.d"
        install -m 0644 ${EDGEFIRST_DHCP_DROPIN} "$unit.d/"
    done
}
do_install[postfuncs] += "edgefirst_pin_dhcp_client_id"
