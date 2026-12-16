# recipes-gstreamer

Yocto recipes for [EdgeFirst Perception for GStreamer](https://github.com/EdgeFirstAI/.github/blob/main/profile/gstreamer.md) — spatial perception capabilities for the GStreamer multimedia framework, including ML preprocessing, Zenoh bridging, and NNStreamer integration.

See the [EdgeFirst organization](https://github.com/EdgeFirstAI) for the full project overview.

## Recipes

| Recipe | Repo | Description |
|--------|------|-------------|
| edgefirst-gstreamer | [gstreamer](https://github.com/EdgeFirstAI/gstreamer) | EdgeFirst GStreamer elements: `edgefirstcameraadaptor` (HAL-managed ML preprocessing), `edgefirstoverlay` (detection/mask rendering), `edgefirstzenohsub`/`edgefirstzenohpub` (Zenoh bridge), sensor fusion elements. Not built while `SKIP_RECIPE[edgefirst-gstreamer]` is set, as `conf/layer.conf` does |
| videostream (append) | [videostream](https://github.com/EdgeFirstAI/videostream) | Builds and packages the VideoStream GStreamer plugin as `videostream-gstreamer` |

The i.MX appends for the EdgeFirst NNStreamer fork and NXP's `imx-nnstreamer-examples` are in [meta-edgefirst-imx](https://github.com/EdgeFirstAI/meta-edgefirst-imx).
