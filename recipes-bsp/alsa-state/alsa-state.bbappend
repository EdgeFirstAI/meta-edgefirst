# Restore the saved mixer state without the initialisation fallback.
pkg_postinst:${PN}() {
	if test -z "$D"
	then
		if test -x ${sbindir}/alsactl
		then
			${sbindir}/alsactl -g -I -f ${localstatedir}/lib/alsa/asound.state restore
		fi
	fi
}
