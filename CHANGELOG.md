# Changelog — meta-edgefirst

All notable changes to the `meta-edgefirst` Yocto layer are documented here.

Each entry lists package version changes with links to the upstream
CHANGELOG. For full per-package details, follow the links.

## Unreleased

### Layer Changes

- The repository is split into three layers: `foundation/` (`edgefirst-foundation`), `zenoh/` (`edgefirst-zenoh`) and `gstreamer/` (`edgefirst-gstreamer`). A build adds them by path; the old `meta-edgefirst` collection is gone. Foundation builds without GStreamer or Zenoh; the GStreamer layer needs the Zenoh layer.
- The capability groups carry silicon-neutral packages only. SoC packages come from the silicon layers, `meta-edgefirst-imx` and `meta-edgefirst-mediatek`.
- `edgefirst-modelzoo` installs generic TFLite models on any machine; a silicon layer selects a compiled variant through `MODELZOO_TFLITE_DIR`, `MODELZOO_TFLITE_EXT`, `MODELZOO_DET_SHA256` and `MODELZOO_SEG_SHA256`.
- `edgefirst-apt-config` takes the feed from `EDGEFIRST_FEED_URI` and the keyring from `EDGEFIRST_FEED_KEYRING`; the NXP feed values and keyring are in `meta-edgefirst-nxp`.
- The VideoStream GStreamer plugin, `videostream-gstreamer`, is built only with the GStreamer layer.
- `edgefirst-model` and `edgefirst-fusion` recommend `tensorflow-lite` instead of depending on it.
- `/etc/os-release` names the EdgeFirst release whenever `EDGEFIRST_VERSION` is set, not only on apt-updated images.
- New `systemd-conf` append: the DHCPv4 client identifier is the MAC on every DHCP `.network` unit.
- New `packagegroup-edgefirst-ara2`: NXP's Ara-2 runtime and `edgefirst-ara2`. With the GStreamer layer it also recommends the Ara-2 GStreamer plugin, `imx-nxp-ara2-gstreamer`.
- `scripts/make-edgefirst-ca.sh` creates the EdgeFirst signing CA, and refuses to run for a vendor that already has keys.
- The apt pin in `edgefirst-apt-config` names the feed's host without its port, so it applies to feeds served on a port.
- `videostream` depends on `glib-2.0`, which its pkg-config file requires.
- Git repositories on denx.de, U-Boot (`source.denx.de/u-boot/u-boot.git`) and mxsldr (`source.denx.de/denx/mxsldr.git`, `git.denx.de/mxsldr.git`), are fetched from their GitHub mirrors first, `github.com/u-boot/u-boot` and `github.com/Freescale/mxsldr`.
- `pseudo` 1.9.8 also replaces pseudo 1.9.0 on scarthgap. A pseudo version set by another layer is kept.
- `edgefirst-ara2` runs on NXP's Ara-2 runtime 3.0, from `meta-imx-ml` or `meta-edgefirst-imx/ara2`. The Kinara SDK runtime from `meta-kinara` is no longer supported.
- The `packagegroup-qt6-addons` append moved to `foundation/dynamic-layers/qt6-layer/` and applies only with `meta-qt6`.
- `packagegroup-edgefirst-gstreamer` also installs the VideoStream GStreamer plugin, `videostream-gstreamer`, and `packagegroup-edgefirst-codec`.
- `edgefirst-gstreamer` is not built: the GStreamer layer sets `SKIP_RECIPE[edgefirst-gstreamer]`, which `local.conf` can set to `""`. `packagegroup-edgefirst-gstreamer` installs it only when it is built.
- The `gstreamer/` and `zenoh/` layers depend on version 1 or newer of the EdgeFirst layers they need.

## 2026.10.0

This layer is not tagged. Release versions are owned by torizon-maivin, and the layer revision that belongs to a release is the one pinned in the torizon-maivin manifest at that release's tag. This entry is cumulative since v1.2.3, the last layer-tagged release, and includes changes first shipped in 2026.08.0.

### Package Updates

| Package | v1.2.3 | 2026.10.0 | Changelog |
|---------|--------|------------|-----------|
| edgefirst-hal | 0.24.2 | 0.28.3 | [CHANGELOG](https://github.com/EdgeFirstAI/hal/blob/v0.28.3/CHANGELOG.md) |
| edgefirst-schemas | 3.4.0 | 3.5.0 | [CHANGELOG](https://github.com/EdgeFirstAI/schemas/blob/v3.5.0/CHANGELOG.md) |
| videostream | 2.5.2 | 2.7.0 | [CHANGELOG](https://github.com/EdgeFirstAI/videostream/blob/v2.7.0/CHANGELOG.md) |
| edgefirst-tflite | 0.7.0 | 0.11.1 | [CHANGELOG](https://github.com/EdgeFirstAI/tflite-rs/blob/v0.11.1/CHANGELOG.md) |
| edgefirst-camera | 2.7.0 | 2.12.0 | [CHANGELOG](https://github.com/EdgeFirstAI/camera/blob/v2.12.0/CHANGELOG.md) |
| edgefirst-model | 2.9.0 | 2.11.1 | [CHANGELOG](https://github.com/EdgeFirstAI/model/blob/v2.11.1/CHANGELOG.md) |
| edgefirst-fusion | 1.7.2 | 1.10.0 | [CHANGELOG](https://github.com/EdgeFirstAI/fusion/blob/v1.10.0/CHANGELOG.md) |
| edgefirst-imu | 3.1.0 | 3.4.0 | [CHANGELOG](https://github.com/EdgeFirstAI/imu/blob/v3.4.0/CHANGELOG.md) |
| edgefirst-navsat | 1.6.0 | 1.9.0 | [CHANGELOG](https://github.com/EdgeFirstAI/navsat/blob/v1.9.0/CHANGELOG.md) |
| edgefirst-radarpub | 1.6.3 | 1.9.0 | [CHANGELOG](https://github.com/EdgeFirstAI/radarpub/blob/v1.9.0/CHANGELOG.md) |
| edgefirst-lidarpub | 2.2.1 | 2.5.0 | [CHANGELOG](https://github.com/EdgeFirstAI/lidarpub/blob/v2.5.0/CHANGELOG.md) |
| edgefirst-recorder | 1.8.0 | 1.11.0 | [CHANGELOG](https://github.com/EdgeFirstAI/recorder/blob/v1.11.0/CHANGELOG.md) |
| edgefirst-replay | 2.3.1 | 3.0.0 | [CHANGELOG](https://github.com/EdgeFirstAI/replay/blob/v3.0.0/CHANGELOG.md) |
| edgefirst-websrv | 4.0.1 | 4.4.1 | [CHANGELOG](https://github.com/EdgeFirstAI/websrv/blob/v4.4.1/CHANGELOG.md) |
| edgefirst-webui | 4.1.1 | 4.8.1 | [CHANGELOG](https://github.com/EdgeFirstAI/webui/blob/v4.8.1/CHANGELOG.md) |
| edgefirst-client | — | 2.20.0 (new) | [CHANGELOG](https://github.com/EdgeFirstAI/client/blob/v2.20.0/CHANGELOG.md) |
| edgefirst-profiler | — | 1.21.0 (new) | [CHANGELOG](https://github.com/EdgeFirstAI/profiler-cli/blob/v1.21.0/CHANGELOG.md) |
| edgefirst-modelzoo | — | 1.0.0 (new) | [Model Zoo](https://huggingface.co/EdgeFirst) |
| edgefirst-ara2 | 0.16.0 (meta-kinara) | 0.23.0 | [CHANGELOG](https://github.com/EdgeFirstAI/ara2-rs/blob/v0.23.0/CHANGELOG.md) |
| edgefirst-gstreamer | 0.4.0 + main | 0.4.0 + main (`b93cf60`, overlay expose-timing property + frame-timing signal) | [CHANGELOG](https://github.com/EdgeFirstAI/gstreamer/blob/main/CHANGELOG.md) |
| zenoh-c / zenohd / python3-zenoh | 1.9.0 | 1.10.1 | — |
| neutron | 3.1.1 = SDK 3.1.2 (meta-imx) | 3.2.3 | [Fork](https://github.com/EdgeFirstAI/neutron/tree/v3.2.3) |
| edgefirst-camera-libcamera | — | 3.0.0~dev (new) | [camera](https://github.com/EdgeFirstAI/camera) |

### Layer Changes

- The i.MX 95 images keep libEGL, libGLESv2 and libgbm on the Mali driver after `ldconfig` runs. Mesa and the Mali driver install the same sonames, and `ldconfig` points them at Mesa. `mali-imx.service` now runs a step before NXP's boot script that lists `/usr/lib/mali-imx` in `/etc/ld.so.conf.d/mali-imx.conf` while `arm-ddk` is selected and removes the entry when `mesa` is. It applies only where `meta-imx-bsp` provides the dual-driver `mali-imx` recipe.
- The layer follows NXP imx-6.18.37-2.1.0. The i.MX GStreamer plugin fork builds from `0a07fd0`, rebased onto NXP's MM_04.11.01, and from `59f9a44` on MM_04.11.00 and older. The recipe picks the revision from the baseline NXP's recipe tracks.
- The Neutron delegate fork (`tflite-neutron-delegate`) is rebased onto lf-6.18.37-2.1.0. NXP's tag already carries the `hal_dmabuf` API, so the fork keeps only the per-delegate DMA-BUF registry, which lets several interpreter contexts run zero-copy in one process. The recipe builds `0222a8d` from lf-6.18.37 and `dd81103` before.
- The Neutron mailbox handshake backport applies only to kernels older than 6.18.37, which carry it themselves.
- ONNX Runtime calls the Neutron `matmul()` through the typed header by rewriting the sources after patching instead of by a patch file. The build fails if an old-style call is left, and it works on the sources of both BSPs.
- New `edgefirst-camera-libcamera` (3.0.0~dev): the C ABI shim the EdgeFirst Camera SDK's libcamera backend loads with `dlopen`, built against the image's own libcamera. It is not in any packagegroup, and it is skipped where no libcamera 0.5 or newer is available.
- New `libcamera-edgefirst-config` for i.MX 95 puts the `nxp/neo` pipeline handler ahead of `imx8-isi`, so cameras deliver ISP output and not raw Bayer.
- `IMAGE_BOOT_FILES` for the i.MX 95 19x19 EVK includes `imx95-19x19-evk-os08a20-isp-adv7535.dtb`.
- Six capability packagegroups describe what an EdgeFirst image can carry, so the payload no longer has to be written into `local.conf`: `packagegroup-edgefirst-npu` (TFLite plus the machine's delegate — Neutron on i.MX 95, Vivante VX on i.MX 8M Plus), `-graphics` (the GPU userspace plus weston), `-codec` (the V4L2 video encode and decode userspace), `-camera` (libcamera with the machine's ISP IPA), `-studio` (`edgefirst-client` and `edgefirst-profiler`) and `-diagnostics` (`v4l-utils`, `devmem2`). A conf-level `IMAGE_INSTALL:append` is not reproducible for anyone syncing the manifest, which is the point of moving it.
- The GPU split is gated on the `imxviv` and `imxmali` overrides rather than on SoC names, so the same selection applies to any vendor's board carrying that GPU. The NPU and codec sets are gated on `mx95-nxp-bsp` and `mx8mp-nxp-bsp`, matching the `COMPATIBLE_MACHINE` of the recipes they pull; `imxvpu` would have been the natural override for the codec set but it also covers the i.MX 6 CODA VPU, which the Hantro recipes are not compatible with.
- These groups describe capabilities; they do not decide which ones a board ships. That composition belongs in the BSP vendor layer, so `-camera` is empty of consumers here. `-diagnostics` is separable because `devmem2` maps arbitrary physical memory from userspace, which a production image may not want.
- **Video codecs are separated from GStreamer.** `packagegroup-edgefirst-codec` carries the userspace needed to drive the SoC encoder and decoder through the V4L2 memory-to-memory API: the Hantro library, the VC8000E encoder and the daemon that arbitrates the single VPU on i.MX 8M Plus, and the WAVE5 firmware on i.MX 95, whose driver needs no userspace library. Nothing in it requires GStreamer, so an image that reaches the codecs through V4L2 directly — as EdgeFirst's components do — no longer has to install a GStreamer stack to get hardware video.
- **`packagegroup-edgefirst-gstreamer` is now the single switch for GStreamer** and pulls what a working stack needs rather than EdgeFirst's elements alone: NXP's plugin set on i.MX 8M Plus, where `MACHINE_GSTREAMER_1_0_PLUGIN` resolves to `imx-gst1.0-plugin` and this layer's DMA-BUF bbappend gives it zero-copy, plus `packagegroup-edgefirst-codec`, because those elements call the Hantro userspace. The `libcamera-gst` bridge element moves out of `-camera` for the same reason, leaving that group pure V4L2 and libcamera. No other packagegroup installs GStreamer.
- `neutron` moves to eIQ Neutron SDK 3.2.3, which YOLO11/26 need for accuracy on the Neutron NPU. NXP publishes the newest SDK releases only as a zip behind an nxp.com login and mirrors them to `nxp-imx/neutron.git` several releases later, where the newest branch still carries 3.2.1, so the target binaries are republished on the [EdgeFirst fork](https://github.com/EdgeFirstAI/neutron) and tagged for the SDK version (`v3.2.3`) rather than for the BSP a release happened to ship with. The fork's layout matches the one upstream publishes and was validated byte-for-byte against 3.2.1, which NXP releases both ways, so this is a new recipe that only redirects the fetch and packaging comes from the meta-freescale-ml recipe unchanged. `PV` comes from the recipe filename, so a version move cannot be a bbappend.
- `PREFERRED_VERSION_neutron` holds the selection at 3.2.3. BitBake otherwise picks the highest `PV`, so a newer `neutron` recipe appearing in meta-imx would silently move the fetch back to NXP's mirror and downgrade the firmware with no build error.
- 3.2.3 ships `LA_OPT_NXP_Software_License` v64.2 May 2026 in place of v63 May 2025, so `LIC_FILES_CHKSUM` carries a new md5. `NeutronDriverBmm.h` is now present for every SoC rather than i.MX 95 alone.
- `tensorflow-lite-neutron-delegate` needs no change for 3.2.3. The SDK dropped the `sizeInfo` parameter from `matmul()` and gave it a typed `NeutronMatmulHeader *`, but the delegate calls only `neutronInit`, `neutronModelPrepare`, `neutronModelUnprepare`, `neutronDataSetup`, `neutronRunBlocking`, `neutronCustomPrepare` and `neutronCustomExec`, all unchanged from 3.1.2.
- Driver, firmware and compiler have to come from one SDK version or the firmware reports `Microcode version mismatch!`. The compiler side is in EdgeFirst Studio, which selects a version to match the target. 3.2.x firmware also replies `0xA1` to a mailbox reset where kernels based on 6.18.20 expect `0x0`, so each vendor kernel needs the 6.18.37 mailbox handshake backported; for PHYTEC that lives in `meta-edgefirst-phytec`.
- `edgefirst-ara2` moved here from meta-kinara and updated to 0.23.0. Since 0.19.0 it probes the loaded `libaraclient` DVAPI generation and finds the proxy socket, so the bindings work with either `imx-nxp-ara2` packaging: NXP's `rt-sdk-ara2` (meta-imx-ml) or the Kinara SDK runtime (meta-kinara). Adds the missing runtime dependency on `python3-numpy`.
- The NNStreamer Ara-2 `tensor_filter` sub-plugin (`nnstreamer-ara2`) is built only when `imx-nxp-ara2` resolves to the Kinara SDK runtime it was written for (meta-kinara's `KINARA_ARA2_RUNTIME = "kinara"`): the walnascar (6.12) BSP, or wrynose with `PREFERRED_VERSION_imx-nxp-ara2 = "1.2.1"`. With NXP's `rt-sdk-ara2` runtime, the default on wrynose, the `ara2` PACKAGECONFIG that meta-imx-ml appends on mx8mp/mx95 is removed. nnstreamer now recommends `nnstreamer-ara2` whenever it is built, so the `packagegroup-imx-ml` append is removed and the plugin depends on `imx-nxp-ara2` instead of `ara2`.
- `pseudo` on walnascar moves to the pseudo-1.9 tip, 1.9.8. Walnascar's 1.9.0 has no `openat2()` wrapper, which host GNU `tar` 1.35 (Ubuntu 24.04) uses, so `do_package` failed on those hosts.
- `LAYERSERIES_COMPAT` extended with `whinlatter` (Yocto 5.3) and
  `wrynose` (Yocto 5.4) for the NXP imx-6.18.2-1.0.0 and
  imx-6.18.20-2.0.0 BSPs. Scarthgap and walnascar remain supported.
- Forked NXP components rebased onto the `lf-6.18.2_1.0.0` baselines
  (the prior pins are preserved on `edgefirst-1.2.3` branches in each
  fork):
  - `tim-vx` → `736c50d` (carries NXP's gcc-15 `permute_vector.h` fix,
    which our full `SRC_URI` override would otherwise drop)
  - `tensorflow-lite-vx-delegate` / `litert-vx-delegate` → `a4c9e26`
  - `tensorflow-lite-neutron-delegate` → `4a9f0af`
  - `imx-gst1.0-plugin` → `58f899e` (rebased onto
    `MM_04.10.03_2512_L6.18.2`; keep-ratio fill adapted to the new
    4-argument `fill()` device op)
  - `imx-nnstreamer-examples` → `2b60271` (rebased onto upstream main;
    includes overlay frame-timing wiring and p99-trimmed stage timings)
  - `nnstreamer` fork unchanged — upstream base and NXP patch set are
    identical between walnascar and whinlatter
- `edgefirst-gstreamer` and `imx-nnstreamer-examples` recipes adapted to
  whinlatter's `BB_GIT_DEFAULT_DESTSUFFIX` git checkout layout and
  cmake 4 (`CMAKE_POLICY_VERSION_MINIMUM`).
- **videostream 2.5.2 → 2.5.3**: Patch release. No public API or ABI changes
  — `SOVERSION` stays at `2`. Fixes a `vsl_frame_attach` dmabuf-fd leak,
  a client watchdog that could revoke a held frame lock, a fractional-timeout
  bug that silently disabled the watchdog, and a double-unlock on the
  camhost error path.
- **edgefirst-schemas 3.4.0 → 3.5.0**: SONAME stable at `.so.3`, additive
  `nav_msgs`/`sensor_msgs` types. Deliberately held below 4.0.0, which renames
  the whole C API symbol family (`ros_*` → `edgefirst_msgs_*` /
  `edgefirst_schemas_*`); `edgefirst-gstreamer` still calls 47 `ros_*` entry
  points directly, and 4.0.0 ships no `ros_*` aliases, so 4.0.0 has to wait
  for that migration. 4.0.0 is also wire-incompatible — `CameraFrame` keeps
  its schema name but is redefined over the new `Tensor` family — and bumps
  the SONAME to `.so.4`. The Rust services are unaffected — they pin their
  own schemas release, and the ones below are already on the 4.0 wire
  format.
- **edgefirst-tflite 0.7.0 → 0.10.1**: Python wheel only; cp38-abi3 ABI
  unchanged. 0.10.x loads models that store constant buffers outside the
  flatbuffer (the ai-edge/LiteRT offset-buffer format that standard
  Ultralytics int8 exports use), which the TFLite C API does not resolve on
  its own — such a model previously aborted with "Input tensor N lacks data"
  despite running under the C++ interpreter. Buffers are inlined in memory;
  a model that already stores everything inline is loaded unchanged.
- **zenoh-c / zenohd / python3-zenoh 1.9.0 → 1.10.1**: Eclipse Zenoh upstream release.
- **edgefirst-hal 0.24.2 → 0.28.3**: Standalone C-library package; in-tree
  consumers use the tensor/decoder C API unaffected by image/codec surface
  breaks. Confirmed by a clean `torizon-core-maivin` build against 0.28.3.
  Held below 0.29.0, which splits the single `libedgefirst_hal` into five
  libraries (`codec`, `decoder`, `image`, `tensor`, `tracker`), each with its
  own header and `.pc` file. There is no `edgefirst-hal.pc` or `hal.h` any
  more, so `edgefirst-gstreamer` — whose `hal` meson option is `auto` — would
  silently drop its HAL plugin rather than fail the build, and this recipe's
  `FILES`/`PACKAGES` split would need rewriting. Waits on the same
  `edgefirst-gstreamer` migration as schemas 4.0.0 above.
- **edgefirst-camera 2.7.0 → 2.10.1**: `CameraFrame` publishing moved onto
  edgefirst-schemas 4.0 (tensor dtype advertised as HAL U8), closing the
  wire-format gap with the model, fusion, imu, navsat, radarpub and lidarpub
  releases pinned here. Maivin-reported fixes: an unloadable calibration
  warns and falls back to built-in defaults instead of aborting the node
  (EDGEAI-1441); topic and frame-ID options are settable from the environment
  (EDGEAI-1438); a failed read counts a dropped frame instead of killing the
  process, `H264_TILES_FPS=0` no longer divides by zero, and the encoder is
  given the frame rate the camera is actually configured for rather than a
  hardcoded 30 — which removed the measured 0.78% frame loss at 1080p60
  (EDGEAI-1403); tile pacing is phase-locked, JPEG quality is configurable,
  and `STREAM_SIZE` larger than `CAMERA_SIZE` is rejected (EDGEAI-1230).
  A `RECORD=""` in the shipped `camera.default` no longer aborts argument
  parsing, which previously failed every fresh unit instantly and took
  `imx8-isp.service` past its start limit within a second. The device open
  now retries in-process while the vvcam driver reports `EAGAIN` (the ISP is
  running but not yet serving), bounded to 15s and 6 attempts; this only
  engages on Au-Zone's isp-vvcam fork, so startup on the stock BSP is
  unchanged.
  New `camera.default` entries: `JPEG_QUALITY`, the topic variables,
  `RECORD`/`REPLAY` documentation, and H.264 defaulted on — subject to the
  diverged-config caveat below.
- **edgefirst-imu 3.1.0 → 3.3.1**: Pulls in bno08x-rs 3.0.0, which ends the
  `InvalidChipId`/166ms-reset crash loop (EDGEAI-1100) by gating SPI writes on
  `H_INTN` instead of racing the hub while it sleeps, and moves publishing off
  the sampling thread onto a lock-free queue.
- **edgefirst-webui 4.1.1 → 4.4.0**: Fixes the radar page never drawing the
  point cloud — the grid renderer was initialised with point drawing disabled,
  so only the polar grid appeared even while `radar/targets` was publishing.
  Adds Source/Colour/Elevation controls matching the LiDAR page and a "Radar
  Unavailable" overlay for a stream that is not publishing. 4.4.0 fixes the
  configuration pages reporting a successful save when the service had failed
  to restart — WebSRV writes the file before restarting, so a failed restart
  arrives as `restart_error` on an HTTP 200 and the pages checked only
  `response.ok`. Five pages gave no feedback at all on success; per-key
  rejection reasons, 404s and 500s are now distinguished, and a save that
  never reaches the server times out after 30s instead of leaving the overlay
  up forever.
- **edgefirst-model 2.9.0 → 2.10.2, fusion 1.7.2 → 1.8.1, navsat 1.6.0 →
  1.8.1, radarpub 1.6.3 → 1.7.2, lidarpub 2.2.1 → 2.3.1, recorder 1.8.0 →
  1.10.1, websrv 4.0.1 → 4.2.0**: Upstream service releases; see each
  package's own CHANGELOG above.
- **Empty `/etc/default` values no longer stop a service starting**
  (EDGEAI-1094). `KEY=` in an `EnvironmentFile` is an empty string, not an
  unset variable, so any clap option that takes a value and has no default
  aborted argument parsing. camera 2.9.1 had fixed this by clearing a
  hand-written list of five variables, which left every other option
  (`JPEG_QUALITY=""`, `MIRROR=""`, ...) still failing; the patch releases in
  this batch — camera 2.10.1, model 2.10.2, fusion 1.8.1, imu 3.3.1, navsat
  1.8.1, radarpub 1.7.2, lidarpub 2.3.1, recorder 1.10.1 — derive the set from
  the argument definitions so it cannot drift, and scrub the environment
  before the tokio runtime starts any thread. Argument parsing only: no
  wire-format or configuration-key changes in any of them.
- **websrv 4.2.0 + webui 4.4.0 fix the configuration API end to end**
  (EDGEAI-1402). `POST /api/config/{service}` silently returned 200 OK having
  written nothing when a key was absent from the file or shipped commented
  out — which is most of `lidarpub.default`, where 19 of 26 keys ship
  commented. Numbers, booleans and space-separated arrays (`TF_VEC`,
  `AZIMUTH`) were written as empty values instead of round-tripping, and `;`
  comments are now parsed the way systemd's own `EnvironmentFile` parser
  treats them.
- **Shipped `/etc/default` files changed** for camera, model, fusion, navsat,
  radarpub, lidarpub, recorder, websrv and webui (imu is unchanged).
  Licence files are unchanged across every package. The upgrade note under
  edgefirst-camera applies to all of them: a unit whose `/etc/default/<svc>`
  has diverged from the shipped copy keeps its own version across an OSTree
  upgrade and will not pick up newly added entries.
- `edgefirst-model` now defaults `MODEL` to the model zoo YOLOv8n INT8
  detector and RDEPENDs on that subpackage. The released `model.default`
  ships `MODEL=""` for an option the service treats as required, so an image
  installing the recipe alone got a service that could not start and every
  consumer carried the same override; that decision belongs to the recipe,
  not the distro layers, which can still override it.
- Split `packagegroup-edgefirst` into standalone `-zenoh`/`-gstreamer`/`-python`
  recipes so wanting one flavor does not force BitBake to build the others.
- `edgefirst-camera` / `edgefirst-replay`: add runtime `RDEPENDS` on videostream.
- Add `edgefirst-modelzoo` recipe: YOLOv8n det/seg from Hugging Face as selectable subpackages under a stable `/usr/share/edgefirst/modelzoo/` path: INT8 smart TFLite (generic `.tflite` on mx8mp, Neutron `.imx95.tflite` on mx95) and INT16 `.dvm` for the Ara-2 NPU, the same on both.
- NXP fork bbappends select SRCREV/branch from `LAYERSERIES_CORENAMES`:
  whinlatter/wrynose keep the lf-6.18 tips; scarthgap/walnascar use the
  frozen `edgefirst-1.2.3` fork branches (so one `main` tip can serve both).
- **tensorflow-lite-neutron-delegate `4a9f0af` → `dd81103`** (whinlatter/wrynose SRCREV, EDGEAI-1188): per-delegate DMA-BUF registry — multiple interpreter contexts (worker pools for overlapped inference) can now run zero-copy concurrently in one process. Previously the delegate's process-global singleton meant a second context wiped the first's DMA-BUF state and `hal_dmabuf_get_instance()` could hand producers the wrong context's buffers.
- **tensorflow-lite-vx-delegate / litert-vx-delegate `a4c9e26` → `c8e52d7`** (whinlatter/wrynose SRCREV, EDGEAI-1435): `VxDelegateGetInstance()` / `hal_dmabuf_get_instance()` now resolve the delegate most recently created on the calling thread via a mutex-guarded live-instance registry, so concurrent per-worker delegate creation always pairs each worker with its own instance and a deleted instance is never returned. DMA-BUF state was already per-instance in this delegate; multi-context operation verified on imx8mp-frdm.
- **tflite-vx-delegate-imx rebased onto NXP's `lf-6.18.20_2.0.0` baseline** (`edgefirst` `c8e52d7` → `c3e44b8`): restores the EdgeFirst fork (DMA-BUF zero-copy + CameraAdaptor) on wrynose for both the classic `tensorflow-lite-vx-delegate` recipe and the new `litert-vx-delegate` recipe (`BUILD_FOR_LITERT=ON`, litert 2.1.0). Only conflict was `CMakeLists.txt`'s `TFLITE_GIT_TAG`/`LITERT_GIT_TAG` pins, which NXP now sets itself via `CACHE STRING` + `find_package()` — our old hardcoded override was dropped in favor of NXP's. The pre-rebase tip (still targeting litert 2.0 / whinlatter's `lf-6.18.2_1.0.0`) is preserved on the new `edgefirst-imx-6.18.2-1.0.0` anchor branch, which whinlatter now pins to instead of the rolling `edgefirst` tip.
- **Neutron DMA-BUF kernel patch gated by layer series** (EDGEAI-1186): NXP merged our `staging: neutron: export buffers as dma-buf` patch into the wrynose 6.18.20 kernel tree (`053be821725d`, with the follow-up `MODULE_IMPORT_NS("DMA_BUF")` fix `464fd6f2e2de`), so the `linux-imx_%.bbappend` now applies the patch only on scarthgap/walnascar/whinlatter where the driver still uses anon inodes.
- **imx-gst1.0-plugin DMA-BUF zero-copy restored on wrynose** (EDGEAI-1186 follow-up): rebased `edgefirst-dmabuf` onto NXP's current `MM_04.11.00_2605_L6.18.20` baseline (`58f899e` → `59f9a44`), the same SRCREV meta-imx-bsp now pins for `rel_imx_6.18.20_2.0.0`. The rebase applied with no conflicts — the previously-reported missing `gstimxcommon.h` and 16 undefined `HAS_*`/`IS_*` SoC-capability macros were against an earlier pre-release wrynose SRCREV; NXP's current tag has the `gstimxsocfeatures.h/.c` migration finished, and our one DMA-BUF patch never touched the affected code paths. Build-validated on imx95-pro. Pre-rebase tip preserved on `edgefirst-imx-6.18.2-1.0.0`.
- **PHYTEC-specific content moved out to [`meta-edgefirst-phytec`](https://github.com/EdgeFirstAI/meta-edgefirst-phytec).** The RAUC signing and publishing apparatus (`recipes-core/rauc/rauc-conf.bbappend`, `recipes-images/bundles/edgefirst-rauc-signing.inc`, the `phytec-headless-bundle` and `phytec-artifacts-bundle` bbappends, `scripts/make-edgefirst-ca.sh` and `scripts/publish-rauc-bundle.sh`) is used only by the PHYTEC line: Torizon updates over SOTA/OSTree, Ezurio has its own mechanism, and the bundles are published under `https://repo.edgefirst.ai/phytec/`. The keyring bbappend also relied on the `update` override that only PHYTEC's `ampliphy-*-rauc` distros add to `DISTROOVERRIDES`, so it could never have worked for another vendor. This layer stays vendor-neutral; `meta-edgefirst-phytec` depends on it.

## v1.2.3 — 2026-05-28

### Package Updates

| Package | v1.2.2 | v1.2.3 | Changelog |
|---------|--------|--------|-----------|
| edgefirst-hal | 0.18.0 | 0.24.2 | [CHANGELOG](https://github.com/EdgeFirstAI/hal/blob/v0.24.2/CHANGELOG.md) |
| edgefirst-schemas | 3.1.0 | 3.4.0 | [CHANGELOG](https://github.com/EdgeFirstAI/schemas/blob/v3.4.0/CHANGELOG.md) |
| videostream | 2.5.1 | 2.5.2 | [CHANGELOG](https://github.com/EdgeFirstAI/videostream/blob/v2.5.2/CHANGELOG.md) |
| edgefirst-tflite | 0.5.0 | 0.7.0 | [CHANGELOG](https://github.com/EdgeFirstAI/tflite-rs/blob/v0.7.0/CHANGELOG.md) |
| edgefirst-camera | 2.6.0 | 2.7.0 | [CHANGELOG](https://github.com/EdgeFirstAI/camera/blob/v2.7.0/CHANGELOG.md) |
| edgefirst-model | 2.8.0 | 2.9.0 | [CHANGELOG](https://github.com/EdgeFirstAI/model/blob/v2.9.0/CHANGELOG.md) |
| edgefirst-recorder | 1.7.1 | 1.8.0 | [CHANGELOG](https://github.com/EdgeFirstAI/recorder/blob/v1.8.0/CHANGELOG.md) |
| edgefirst-replay | 2.2.0 | 2.3.1 | [CHANGELOG](https://github.com/EdgeFirstAI/replay/blob/v2.3.1/CHANGELOG.md) |
| edgefirst-websrv | 3.8.5 | 4.0.1 | [CHANGELOG](https://github.com/EdgeFirstAI/websrv/blob/v4.0.1/CHANGELOG.md) |
| edgefirst-webui | 3.8.0 | 4.1.1 | [CHANGELOG](https://github.com/EdgeFirstAI/webui/blob/v4.1.1/CHANGELOG.md) |
| edgefirst-gstreamer | 0.2.0 | 0.4.0 + main | [CHANGELOG](https://github.com/EdgeFirstAI/gstreamer/blob/main/CHANGELOG.md) |
| zenoh-c / zenohd / python3-zenoh | 1.8.0 | 1.9.0 | — |

### Layer Changes

- **edgefirst-hal 0.18 → 0.24.2**: Six-minor jump. C ABI delta from
  0.18: 4 symbols removed (`hal_tensor_load_image{,_file,_jpeg,_png}` —
  replaced by the `edgefirst_codec` decode-into-tensor flow at
  `hal_tensor_decode_image{,_file}`), 10 added in the 0.19–0.23 series
  (`hal_decoder_input_dims`, `hal_decoder_params_set_input_dims`,
  `hal_decoder_params_set_max_det`, `hal_decoder_params_set_pre_nms_top_k`,
  `hal_proto_data_layout`, `hal_start_tracing` / `hal_stop_tracing` /
  `hal_is_tracing_active`, `hal_tensor_decode_image`,
  `hal_tensor_decode_image_file`), 1 added in 0.24
  (`hal_tensor_set_quantization` — lets consumers attach per-tensor
  affine quantization to integer tensors wrapped from upstream
  framework buffers; required by the schema-driven per-scale decoder,
  which reads quant live from each bound tensor and fails with
  `QuantMissing` if absent). 0.24.0 also splits the decoder C-API
  errno mapping: `QuantMissing` / `InvalidShape` / `DtypeMismatch` /
  `InvalidConfig` and related caller-side preconditions now map to
  `EINVAL` (was `EIO`); `EIO` is reserved for internal faults (mutex
  poisoning, unreachable kernel dispatch, hardware-feature mismatch).
  Neither `nnstreamer` nor `edgefirst-gstreamer` reference any of the
  removed symbols. **0.24.2 patch** resets `TEXTURE_SWIZZLE_R` after the
  `RGBA → PlanarRgb` conversion so the red channel is not silently
  zeroed on the next overlay draw — fixes the green-tint regression
  observed on segmentation overlays in 0.24.0/0.24.1. SONAME chain remains
  `libedgefirst_hal.so → .so.0 → .so.0.24 → .so.0.24.2`; recipe install
  logic unchanged. Behavioural changes documented upstream: binary
  `{0, 255}` masks from `MaskResolution::Proto`/`::Scaled` (0.19.0),
  default NMS resolves from model config (`Nms::Auto`, 0.22.0),
  `max_det` default 300 (0.20.0). `edgefirst-gstreamer` explicitly
  sets `HAL_NMS_CLASS_AGNOSTIC` so the Auto default is not exposed.
  **Known issue (workaround in edgefirst-gstreamer):**
  `hal_decoder_normalized_boxes()` returns the schema's static
  `normalized` annotation, not the runtime output state. The per-scale
  pipeline pre-normalises coords to `[0, 1]` whenever
  `hal_decoder_input_dims()` succeeds, but the function still reports
  `Some(false)`. `edgefirst-gstreamer` works around the disagreement at
  start-time; the proper fix is queued for the next HAL release and
  the workaround is a no-op against a corrected HAL.
- **videostream 2.5.1 → 2.5.2**: Patch release. V4L2 encoder now
  honors `crop_region` (BGRA/YUYV), VSL client returns accurate
  `errno` (`ESTALE`/`EBADMSG`/`ENOLCK`), frame lifespan bumped 90 ms →
  200 ms and camera buffer count 4/6 → 8 in `videostream stream` /
  `camhost` to handle slow consumers. Upstream confirms no public API
  or ABI changes — `SOVERSION` stays at 2, exported symbol set is
  identical.
- **ConnMan removed from imx-image-full rootfs.** ConnMan's recipe in
  Poky registers itself as the `update-alternatives` provider for
  `/etc/resolv.conf` (pointing at `/etc/resolv-conf.connman`) whenever
  `systemd` is in `DISTRO_FEATURES`, which fights `systemd-resolved`
  for DNS on target and produces stale/empty resolv.conf at runtime.
  This BSP runs `systemd-networkd` + `systemd-resolved` as the
  authoritative network stack, so ConnMan must not be installed.
  Implemented as two complementary changes in `meta-edgefirst`:
    1. `recipes-core/packagegroups/packagegroup-core-tools-testapps.bbappend`
       removes `connman-tools / connman-tests / connman-client` from
       the `tools-testapps` packagegroup's `RDEPENDS` (the only
       in-tree path that pulled ConnMan).
    2. `conf/layer.conf` adds
       `PACKAGE_EXCLUDE:append = " connman connman-conf connman-client connman-tools connman-tests connman-gnome python3-pyconnman"`
       as a defence-in-depth guard that fails the build loudly if any
       future path tries to pull ConnMan back. Verified that the
       `imx-image-full` rootfs manifest no longer contains any
       `connman*` package on imx8mp-frdm and imx95-frdm.
- **edgefirst-replay 2.2.0 → 2.3.1**: Rebuilt against this layer's
  refreshed deps — pulls in `edgefirst-schemas` 3.4.0, `videostream`
  2.5.2, and `edgefirst-hal` 0.23.x. **Breaking on the wire**:
  `rt/camera/dma` now publishes decoder-native NV12 (matches the live
  camera contract) instead of pre-converting to RGBA. Consumers that
  needed RGBA should subscribe to the new opt-in
  `--camera-image-topic` (env `CAMERA_IMAGE_TOPIC`) which publishes
  `sensor_msgs/Image` rgba8 via the HAL `ImageProcessor` (auto-selects
  G2D / OpenGL / CPU). Replay drops G2D/turbojpeg/dma-heap/tokio
  in-tree image plumbing and routes JPEG decode through the optimized
  `edgefirst-codec` path. h264 decoder switched to
  `Decoder::create_ex(.., CodecBackend::Auto)` so it picks the v4l2
  backend (`/dev/video1 vsi_v4l2dec` on imx8mp, tighter 1920-byte NV12
  stride vs the legacy 2880-byte Hantro path). `main` is now sync to
  avoid colliding with HAL's GL backend `blocking_recv` during
  converter init. **2.3.1 patch:** clean MCAP-restart — back-to-back
  replay against the same MCAP no longer wedges the consumer pipeline
  after EOS (the producer-side DMA-BUF FDs are re-allocated cleanly so
  `edgefirst-model`'s pidfd cache rebinds on the next frame). Note
  that 2.3.1's bundled Zenoh runtime rejects empty endpoint strings:
  the shipped `/etc/default/edgefirst-replay` carries `CONNECT=""` and
  `LISTEN=""` placeholders that must be commented out for the service
  to start (upstream report queued).
- **edgefirst-websrv 3.8.5 → 4.0.1** and **edgefirst-webui 3.8.0 →
  4.1.1**: Coordinated jump to the unified `rt/model/output` schema.
  The legacy `rt/model/boxes2d` / `rt/model/mask` topics are now
  opt-in (`DETECT_TOPIC` / `MASK_TOPIC` empty by default in
  `/etc/default/edgefirst-model`). The 4.0.x websrv/webui pair still
  expected the legacy detection topic shape and rendered no overlays
  against current `edgefirst-model` 2.9 output; 4.0.1 / 4.1.1 consume
  the unified message correctly. Landing-page service cards (Camera,
  LiDAR, …) are gated on `systemctl is-active` for the corresponding
  `edgefirst-<service>.service` unit — services launched outside
  systemd (e.g. `nohup` from a manual replay session) leave the
  landing page empty, but `/camera`, `/lidar`, `/imu`, `/gps` remain
  reachable by direct URL.
- **edgefirst-gstreamer 0.2.0 → 0.4.0 + main**: Picks up the
  schema-driven `edgefirstoverlay` path for YOLOv8 smart-model
  pipelines. Three coordinated overlay changes vs 0.4.0:
    1. CAPS event handler always parses tensor shapes — the
       schema-driven path builds the decoder at `overlay_start()` from
       JSON, but the tensors chain still needs `hal_shapes[]` populated
       to bind by shape. Without this fix the per-scale decoder fails
       with `InvalidShape` on every frame.
    2. Integer outputs are tagged with their per-tensor quantization
       at chain time via `hal_tensor_set_quantization()` (sourced from
       `GstNnsTensorQuantMeta`). The schema-driven per-scale decoder
       reads quant live from each bound tensor and fails with
       `QuantMissing` if it is absent.
    3. Model input dimensions are inferred from the parsed tensor
       shapes (finest per-scale × 8, or strictly-larger single-instance
       proto × 4) when no `model-width` / `model-height` override is
       set, so `overlay_effective_letterbox()` can compute an
       aspect-preserving un-letterbox on the rendered overlays.
  Adds the HAL `normalized_boxes()` / `input_dims()` workaround
  documented under `edgefirst-hal 0.24.0`. Recipe `SRCREV` bumped from
  the v0.4.0 release commit to the head of `main`.
- **imx-nnstreamer-examples**: `yolov8n` binary now extracts the
  embedded `edgefirst.json` schema from the TFLite associated-files
  ZIP trailer and sets it on `edgefirstoverlay`'s `model-config`
  property; when the model has no embedded schema the overlay falls
  back to its `decoder-version=yolov8` + tensor-shape inference path.
  Recipe gains a `zlib` build dependency for the inflate-on-target
  step. `SRCREV` bumped to the head of `edgefirst-yolov8` on the
  EdgeFirstAI fork.
- **edgefirst-schemas 3.1.0 → 3.4.0**: SONAME stable at `.so.3`. Zero
  C symbols removed, 635 added (geometry_msgs / mavros_msgs message
  types, full builder pattern surface). 3.2.0 introduced a PyO3 rewrite
  of the Python module — recipe now pulls the arch-specific
  `cp311-abi3-manylinux_2_17_aarch64` wheel from GitHub releases instead
  of the legacy `py3-none-any` wheel from PyPI. `python3-pip-native`
  dependency dropped (no longer needed for the unzip-based install).
  Recipe adds `PRIVATE_LIBS:${PN}-python = "libedgefirst_schemas.so.3"`
  to work around an upstream wheel-build bug: `schemas.abi3.so` is
  linked with SONAME `libedgefirst_schemas.so.3` inherited from the
  Rust cdylib metadata, which without `PRIVATE_LIBS` would cause
  `do_package` to fail with "Multiple shlib providers". Track-and-fix
  upstream so the Python extension's SONAME matches its filename.
- **edgefirst-tflite 0.5.0 → 0.7.0**: Python wheel only; cp38-abi3 ABI
  unchanged.
- **edgefirst-camera 2.6.0 → 2.7.0** and **edgefirst-recorder 1.7.1 →
  1.8.0**: Minor bumps; no recipe-level changes beyond checksum refresh.
- **edgefirst-model 2.8.0 → 2.9.0**: Rebuilt against this layer's
  refreshed deps — pulls in edgefirst-hal 0.23, edgefirst-tflite 0.7,
  edgefirst-tracker 0.23, and ara2 0.10. Adds Neutron NPU support for
  i.MX 95 (auto-selects `libneutron_delegate.so` vs `libvx_delegate.so`
  by scanning the loaded model for the Neutron custom op),
  aspect-preserving letterbox preprocessing with back-projection of
  detections/masks to original-frame coordinates, full DMA-BUF
  zero-copy input pipeline across all three runtimes, and support for
  the `edgefirst.json` embedded model config alongside
  `edgefirst.yaml`. Forces the G2D image backend (HAL 0.23's threaded
  GL backend uses `tokio::mpsc::blocking_send` which panics under the
  service's tokio runtime). No recipe-level changes beyond the
  checksum refresh.
- **zenoh-c / zenohd / python3-zenoh 1.8.0 → 1.9.0**: Eclipse Zenoh
  upstream release.
- **meta-kinara edgefirst-ara2 0.5.0 → 0.10.0**: Python bindings bumped
  through five intermediate releases. The wrapped HAL surface is pinned
  to HAL 0.23 in lockstep (matches this layer's bump). `dequantize()`
  qmode-9 formula correction (0.4.0), `Session.close()`/`Model.close()`
  context-manager fix (0.4.0), `OutputQuantization.scale` removed,
  `InputQuantization.mean/scale` moved to `InputPreprocess` (0.4.0
  migration items still apply to consumers of the older Python API).

## v1.2.2 — 2026-04-26

### Package Updates

| Package | v1.2.1 | v1.2.2 | Changelog |
|---------|--------|--------|-----------|
| edgefirst-hal | 0.16.4 | 0.18.0 | [CHANGELOG](https://github.com/EdgeFirstAI/hal/blob/v0.18.0/CHANGELOG.md) |
| edgefirst-gstreamer | 0.3.0 | 0.4.0 | [CHANGELOG](https://github.com/EdgeFirstAI/gstreamer/blob/v0.4.0/CHANGELOG.md) |
| edgefirst-schemas | 2.2.1 | 3.1.0 | [CHANGELOG](https://github.com/EdgeFirstAI/schemas/blob/v3.1.0/CHANGELOG.md) |
| videostream | 2.2.2 | 2.5.1 | [CHANGELOG](https://github.com/EdgeFirstAI/videostream/blob/v2.5.1/CHANGELOG.md) |
| edgefirst-tflite | 0.4.0 | 0.5.0 | [CHANGELOG](https://github.com/EdgeFirstAI/tflite-rs/blob/v0.5.0/CHANGELOG.md) |

### Layer Changes

- **Unified `yolov8n` binary**: Replaced 6 separate detection/segmentation
  binaries (`yolov8n_imx8mp`, `yolov8n_imx95`, `yolov8n_ara2`,
  `yolov8n_seg_ara2`, etc.) with a single `yolov8n` binary that
  auto-detects platform, NPU backend, and model type (detection vs.
  segmentation) from model metadata. Supports `-p`, `-m`, `-c`, `-v`,
  `-H`, `-I`, `-D`, `-n` flags. Reference baselines remain as separate
  `yolov8n_reference` and `yolov8n_ara2_reference` binaries.
- **edgefirst-gstreamer 0.4.0**: Fixed Vivante GC7000 proto mask regression
  (>2200 ms/frame → ~25 ms using CPU-materialized decoded masks path).
  Added model-metadata decoder path for automatic HAL configuration from
  edgefirst.json v2 schema. Removed Ara-2 dimension correction workarounds
  (fixed upstream in NNStreamer).
- **NNStreamer Ara-2 dimension fix**: Corrected Ara-2 tensor_filter output
  dimension ordering from native C-contiguous (outermost-first) to
  NNStreamer's innermost-first convention, enabling uniform handling of
  both TFLite and Ara-2 tensors without overlay workarounds.
- **edgefirst-schemas SONAME bump**: Major version change from `.so.2` to
  `.so.3`. Dependent packages must be rebuilt against schemas 3.1.0.
- **imx-nnstreamer-examples**: Updated for unified binary, VX DmaBuf
  uint8 dtype fix, color-mode flag, and save-frame support.

## v1.2.1 — 2026-04-20

### Package Updates

| Package | v1.2.0 | v1.2.1 | Changelog |
|---------|--------|--------|-----------|
| edgefirst-hal | 0.16.3 | 0.16.4 | [CHANGELOG](https://github.com/EdgeFirstAI/hal/blob/v0.16.4/CHANGELOG.md) |

### Layer Changes

- **imx-nnstreamer-examples do\_install fix**: Replaced `do_install:append`
  with a full `do_install` override that uses `${S}` and `${B}` throughout.
  The upstream recipe in `meta-nxp-demo-experience` hardcodes
  `${WORKDIR}/git` and `${WORKDIR}/build` which breaks with `devtool`
  (externalsrc) and Walnascar's `UNPACKDIR`.

## v1.2.0 — 2026-04-16

### Package Updates

| Package | v1.1 | v1.2.0 | Changelog |
|---------|------|--------|-----------|
| edgefirst-hal | 0.8.0 | 0.16.3 | [CHANGELOG](https://github.com/EdgeFirstAI/hal/blob/v0.16.3/CHANGELOG.md) |
| edgefirst-schemas | 1.5.5 | 2.2.1 | [CHANGELOG](https://github.com/EdgeFirstAI/schemas/blob/v2.2.1/CHANGELOG.md) |
| edgefirst-gstreamer | 0.1.1 | 0.3.0 | [CHANGELOG](https://github.com/EdgeFirstAI/gstreamer/blob/v0.3.0/CHANGELOG.md) |
| edgefirst-camera | 2.5.0 | 2.6.0 | [CHANGELOG](https://github.com/EdgeFirstAI/camera/blob/v2.6.0/CHANGELOG.md) |
| edgefirst-model | 2.7.0 | 2.8.0 | [CHANGELOG](https://github.com/EdgeFirstAI/model/blob/v2.8.0/CHANGELOG.md) |
| edgefirst-fusion | 1.6.0 | 1.7.2 | [CHANGELOG](https://github.com/EdgeFirstAI/fusion/blob/v1.7.2/CHANGELOG.md) |
| edgefirst-websrv | 3.8.4 | 4.0.0 | [CHANGELOG](https://github.com/EdgeFirstAI/websrv/blob/v4.0.0/CHANGELOG.md) |
| edgefirst-webui | 3.8.0 | 4.0.1 | [CHANGELOG](https://github.com/EdgeFirstAI/webui/blob/v4.0.1/CHANGELOG.md) |
| edgefirst-navsat | 1.5.1 | 1.6.0 | [CHANGELOG](https://github.com/EdgeFirstAI/navsat/blob/v1.6.0/CHANGELOG.md) |
| edgefirst-imu | 3.0.5 | 3.1.0 | [CHANGELOG](https://github.com/EdgeFirstAI/imu/blob/v3.1.0/CHANGELOG.md) |
| edgefirst-lidarpub | 2.1.0 | 2.2.1 | [CHANGELOG](https://github.com/EdgeFirstAI/lidarpub/blob/v2.2.1/CHANGELOG.md) |
| edgefirst-recorder | 1.7.0 | 1.7.1 | [CHANGELOG](https://github.com/EdgeFirstAI/recorder/blob/v1.7.1/CHANGELOG.md) |
| videostream | 2.2.1 | 2.2.2 | [CHANGELOG](https://github.com/EdgeFirstAI/videostream/blob/v2.2.2/CHANGELOG.md) |
| zenoh-c / zenohd / python3-zenoh | 1.7.2 | 1.8.0 | — |
| edgefirst-radarpub | 1.6.3 | 1.6.3 | *(unchanged)* |
| edgefirst-replay | 2.2.0 | 2.2.0 | *(unchanged)* |

### Layer Changes

- **Neutron NPU DMA-BUF zero-copy**: Added kernel patch
  (`staging-neutron-export-buffers-as-dma-buf.patch`), Neutron delegate
  bbappend, and VX delegate bbappend on `edgefirst` branches to enable
  zero-copy inference on i.MX 95 (EDGEAI-1185)
- **NNStreamer `edgefirst` branch**: Consolidated from separate
  `edgefirst-tflite`, `edgefirst-dmabuf`, `edgefirst-ara2` branches
  into a single `edgefirst` branch. Added proactive dlopen check in
  `tensor_filter` to prevent crash on missing delegate library.
- **edgefirst-hal SONAME fix**: HAL 0.16.2 and schemas 2.2.1 ship
  proper SONAME symlink chains. Recipes simplified from manual `ln -sf`
  to `cp -a` preserving upstream symlinks. `INSANE_SKIP file-rdeps`
  removed from `imx-nnstreamer-examples` — shlibdeps now auto-resolves.
- **edgefirst-hal 0.16.3**: Bumped to 0.16.3. Fixes Mali Valhall (i.MX 95)
  DMA-BUF pitch alignment for `draw_decoded_masks` / `draw_proto_masks`
  (GPU path was silently degrading to CPU ~10–20× slower). Also eliminates
  `glFinish`-per-instance in the segmentation draw loop (~10 ms → 9 ms
  for 39-detection crowd scene on i.MX 95).
- **edgefirstoverlay DMA-BUF double-buffer**: `edgefirstoverlay` updated for
  HAL 0.16.3 stride padding and a DMA-BUF race fix. Display image is now
  double-buffered (`display_images[2]`) so frame N's DMA-BUF fd remains valid
  while frame N+1 renders into the other buffer. HAL stride padding
  (`row_stride > w × 4` on Mali Valhall) is handled: DMA-BUF size and
  `GstVideoMeta` stride both use `hal_tensor_row_stride()`; memcpy fallback
  strips padding row-by-row. Weak symbol guards for HAL 0.15.0 removed.
- **YOLOv8n segmentation**: Added `yolov8n_seg` and `yolov8n_seg_ara2`
  binaries plus `yolov8n_seg.sh` shell script to examples recipe.
- **PipelineProbes**: Shared per-element pad probe infrastructure added
  to all YOLOv8n binaries for consistent pipeline timing instrumentation.
- **edgefirst-gstreamer 0.2.0**: `edgefirstoverlay` element redesigned
  with dual-sink for display + headless. NV12 two-fd plane import fixed
  for `edgefirstcameraadaptor`. Migrated to schemas 2.2.x API.
- **edgefirst-gstreamer 0.3.0**: `edgefirstoverlay` NV12 plane offset
  corruption fixed — now uses `GstVideoMeta` (authoritative) instead of
  `GstVideoInfo` (tight-packed assumption), eliminating the ~10-pixel
  magenta band at the top when decoding H.264 on i.MX 8M Plus. Added
  auto-letterbox computation from video/model dimensions; split-box
  detection works for both TFLite features-first and Ara-2 anchors-first
  shapes; box quantization scale adjustment is now conditional on the
  `normalized` property. Current Ara-2 DVM pipelines must set
  `normalized=false`; TFLite pipelines use the default. Known issue:
  TFLite NHWC proto tensors produce striped mask artifacts on i.MX 8M Plus
  pending a HAL-side layout fix.

## v1.1 — 2026-03-02

Initial tagged release. See
[edgefirst-imx-6.12.49-2.2.0.xml](https://github.com/EdgeFirstAI/yocto)
at tag `imx-6.12.49-2.2.0-20260301` for the pinned manifest.
