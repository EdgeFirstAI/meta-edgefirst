# meta-edgefirst

Yocto layers for the **EdgeFirst Perception Platform**: the EdgeFirst software itself, independent of the SoC and of the board vendor.

The repository holds three layers. Foundation is the base and builds on its own; Zenoh and GStreamer are added on top of it.

| Layer | Collection | Depends on | Content |
|-------|------------|------------|---------|
| `foundation/` | `edgefirst-foundation` | `core`, `openembedded-layer` | Libraries, model zoo, command line tools, release identity and apt feed, the capability groups |
| `zenoh/` | `edgefirst-zenoh` | `edgefirst-foundation` | Zenoh router and bindings, EdgeFirst schemas, the Zenoh sensor services |
| `gstreamer/` | `edgefirst-gstreamer` | `edgefirst-foundation`, `edgefirst-zenoh` | EdgeFirst Perception for GStreamer and the VideoStream GStreamer plugin |

All three support scarthgap, walnascar, whinlatter and wrynose.

SoC support lives in separate repositories, one per silicon family, and board support in one repository per vendor:

| Repository | Layers |
|------------|--------|
| [meta-edgefirst-imx](https://github.com/EdgeFirstAI/meta-edgefirst-imx) | NXP i.MX: `imx/`, plus `freescale/` for builds without `meta-imx` and `ara2/` for BSPs without NXP's Ara-2 runtime 3.0 |
| [meta-edgefirst-mediatek](https://github.com/EdgeFirstAI/meta-edgefirst-mediatek) | MediaTek Genio: `mediatek/` |
| `meta-edgefirst-nxp`, `-phytec`, `-toradex`, `-ezurio` | One layer per silicon family each vendor supports |

## foundation/

| Recipe | Repository | Description |
|--------|------------|-------------|
| `edgefirst-hal` | [EdgeFirstAI/hal](https://github.com/EdgeFirstAI/hal) | Hardware abstraction layer (C library and Python bindings) |
| `edgefirst-tflite` | [EdgeFirstAI/tflite-rs](https://github.com/EdgeFirstAI/tflite-rs) | TensorFlow Lite bindings with NPU delegate support (Python module) |
| `edgefirst-modelzoo` | [EdgeFirst Model Zoo](https://huggingface.co/EdgeFirst) | YOLOv8n detection and segmentation models: generic TFLite unless a silicon layer selects a compiled variant, plus the Ara-2 `.dvm` models |
| `videostream` | [EdgeFirstAI/videostream](https://github.com/EdgeFirstAI/videostream) | Zero-copy video frame sharing: library, CLI, `vsl-camhost`, Python bindings and samples |
| `edgefirst-camera-libcamera` | [EdgeFirstAI/camera](https://github.com/EdgeFirstAI/camera) | The libcamera shim the EdgeFirst Camera SDK loads at run time, built against the image's libcamera (0.5 or newer) |
| `edgefirst-ara2` | [EdgeFirstAI/ara2-rs](https://github.com/EdgeFirstAI/ara2-rs) | Ara-2 NPU Python bindings; need NXP's Ara-2 runtime, `imx-nxp-ara2` |
| `edgefirst-client` | [EdgeFirstAI/client](https://github.com/EdgeFirstAI/client) | EdgeFirst Studio command line client |
| `edgefirst-profiler` | [EdgeFirstAI/profiler-cli](https://github.com/EdgeFirstAI/profiler-cli) | On-target profiling agent for AI vision pipelines (proprietary EULA) |
| `python3-polars` | [pola-rs/polars](https://github.com/pola-rs/polars) | DataFrame library for Python |
| `edgefirst-release` | — | Ties together the packages that move as a set when an apt-updated board takes a release |
| `edgefirst-apt-config` | — | Points apt at the signed EdgeFirst feed set by `EDGEFIRST_FEED_URI` and `EDGEFIRST_FEED_KEYRING` |

It also carries:

- `os-release`: names the EdgeFirst release in `/etc/os-release` whenever `EDGEFIRST_VERSION` is set.
- `systemd-conf`: pins the DHCPv4 client identifier to the MAC on every DHCP `.network` unit.
- `alsa-state`: restores the saved mixer state without the initialisation fallback.
- `pseudo`: 1.9.8 in place of pseudo 1.9.0 on scarthgap and walnascar, so builds work on hosts whose `tar` uses `openat2()`. A pseudo version set by another layer is kept.
- The classes `edgefirst-apt-image` and `edgefirst-module-version`.
- The ConnMan exclusion: ConnMan is in `PACKAGE_EXCLUDE`, and the `packagegroup-core-tools-testapps` and `packagegroup-qt6-addons` appends keep it out of images and SDKs.

`scripts/make-edgefirst-ca.sh` creates the EdgeFirst signing CA (root, per-vendor intermediate, per-vendor signing leaf) that every vendor's update signing uses. It refuses to run for a vendor that already has keys.

## zenoh/

| Recipe | Repository | Description |
|--------|------------|-------------|
| `zenohd`, `zenoh-c`, `python3-zenoh` | [eclipse-zenoh](https://github.com/eclipse-zenoh) | Zenoh router, C API and Python bindings |
| `edgefirst-schemas` | [EdgeFirstAI/schemas](https://github.com/EdgeFirstAI/schemas) | EdgeFirst message schemas (C and Python) |
| `edgefirst-camera`, `-model`, `-fusion`, `-imu`, `-navsat`, `-radarpub`, `-lidarpub`, `-recorder`, `-replay`, `-websrv`, `-webui` | [EdgeFirstAI](https://github.com/EdgeFirstAI) | The Zenoh sensor services, each a systemd unit |

`edgefirst-model` and `edgefirst-fusion` load TensorFlow Lite at run time, so they recommend `tensorflow-lite` rather than depend on it.

## gstreamer/

| Recipe | Repository | Description |
|--------|------------|-------------|
| `edgefirst-gstreamer` | [EdgeFirstAI/gstreamer](https://github.com/EdgeFirstAI/gstreamer) | EdgeFirst Perception for GStreamer: Zenoh bridge elements, fusion processing, HAL camera adaptor. Not built: the layer sets `SKIP_RECIPE[edgefirst-gstreamer]`, which `local.conf` can set to `""` |
| `videostream` (append) | [EdgeFirstAI/videostream](https://github.com/EdgeFirstAI/videostream) | Builds and packages the VideoStream GStreamer plugin as `videostream-gstreamer` |
| `packagegroup-edgefirst-ara2` (append) | — | Recommends the Ara-2 GStreamer plugin, `imx-nxp-ara2-gstreamer` |

Without this layer nothing in an EdgeFirst image depends on GStreamer.

## Packagegroups

The software groups choose which EdgeFirst runtime an image carries:

| Package | Layer | Content |
|---------|-------|---------|
| `packagegroup-edgefirst` | foundation | `edgefirst-hal`, `videostream`, `videostream-cli` |
| `packagegroup-edgefirst-python` | foundation | Python bindings; the Zenoh layer adds `python3-zenoh` and `edgefirst-schemas-python` |
| `packagegroup-edgefirst-sdk` | foundation | `-dev` and `-staticdev` packages for the SDK sysroot; the Zenoh layer adds its own |
| `packagegroup-edgefirst-ara2` | foundation | `imx-nxp-ara2` and `edgefirst-ara2`, for Ara-2 accelerators on M.2 PCIe or USB |
| `packagegroup-edgefirst-zenoh` | zenoh | `zenohd`, `zenoh-c`, `edgefirst-schemas` and the sensor services |
| `packagegroup-edgefirst-gstreamer` | gstreamer | `videostream-gstreamer`, `packagegroup-edgefirst-codec`, `edgefirst-gstreamer` when it is built, and the platform GStreamer set the silicon layer adds |

The capability groups describe what a board's hardware can do. Foundation defines them with silicon-neutral content only; each silicon layer appends its packages, keyed on its own overrides:

| Package | Foundation content |
|---------|--------------------|
| `packagegroup-edgefirst-npu` | `tensorflow-lite` |
| `packagegroup-edgefirst-graphics` | `weston`, `weston-init`, `weston-examples` |
| `packagegroup-edgefirst-codec` | empty |
| `packagegroup-edgefirst-camera` | `libcamera` |
| `packagegroup-edgefirst-studio` | `edgefirst-client`, `edgefirst-profiler` |
| `packagegroup-edgefirst-diagnostics` | `v4l-utils`, `devmem2` |

`tensorflow-lite` is a runtime name. On i.MX it is NXP's `tensorflow-lite`; a silicon layer whose BSP ships TensorFlow Lite under another recipe makes that recipe provide `tensorflow-lite` and sets `PREFERRED_RPROVIDER_tensorflow-lite`.

A vendor layer decides which capabilities its boards ship and installs them from an image recipe or packagegroup, not from `local.conf`, so a build is reproducible from a manifest sync alone. A vendor layer may also name silicon packages directly.

## Release identity and apt updates

A build's `site.conf` sets `EDGEFIRST_VERSION` (`YYYY.MM.PATCH`, with `~dev` or `~rcN` ahead of a release), `EDGEFIRST_FEED_BSP` (`<family>-<BSP version>`) and `EDGEFIRST_VENDOR`. With `EDGEFIRST_VERSION` set, `/etc/os-release` names the release.

Apt updates are opt-in: a vendor layer or build sets `EDGEFIRST_APT_FEED = "1"` together with `EDGEFIRST_FEED_URI` and `EDGEFIRST_FEED_KEYRING`, and provides the keyring file to `edgefirst-apt-config`.

## Setup

Add the layers a build needs, foundation first:

```bash
bitbake-layers add-layer sources/meta-edgefirst/foundation
bitbake-layers add-layer sources/meta-edgefirst/zenoh
bitbake-layers add-layer sources/meta-edgefirst/gstreamer
```

Then add the silicon layer for the SoC and the vendor layer for the board. Install the groups you want from a bbappend on your image recipe:

```
IMAGE_INSTALL:append = " packagegroup-edgefirst-zenoh packagegroup-edgefirst-npu"
```

## License

This layer is licensed under the [Apache License 2.0](LICENSE).

Individual recipe packages may have their own licenses — see each recipe's `LICENSE` variable for details.
