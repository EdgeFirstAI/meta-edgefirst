# recipes-foundation

Yocto recipes for [EdgeFirst Perception Foundation](https://github.com/EdgeFirstAI/.github/blob/main/profile/foundation.md) — the low-level building blocks that every other layer depends on: hardware abstraction, optimized video I/O, and accelerated neural network inference on embedded SoCs.

See the [EdgeFirst organization](https://github.com/EdgeFirstAI) for the full project overview.

## EdgeFirst Libraries

| Recipe | Repo | Description |
|--------|------|-------------|
| edgefirst-hal | [hal](https://github.com/EdgeFirstAI/hal) | Hardware abstraction layer — preprocessing, post-processing (quantized NMS), model metadata, DMA-BUF tensor management. C library + Python bindings. |
| edgefirst-camera-libcamera | [camera](https://github.com/EdgeFirstAI/camera) | C ABI shim over libcamera's C++ API, which the Camera SDK's libcamera backend loads with `dlopen` as `libedgefirst_camera_libcamera.so.1`. Built from source against the image's libcamera (0.5 or newer), so it matches that libcamera's minor version. Nothing links it, so a recipe or packagegroup that ships the SDK has to install it. |
| edgefirst-ara2 | [ara2-rs](https://github.com/EdgeFirstAI/ara2-rs) | Ara-2 NPU Python bindings. Need NXP's Ara-2 runtime, `imx-nxp-ara2`, from the BSP or meta-edgefirst-imx. |
| edgefirst-tflite | [tflite-rs](https://github.com/EdgeFirstAI/tflite-rs) | TensorFlow Lite bindings with NPU acceleration support. Python module. |
| edgefirst-modelzoo | [Hugging Face Model Zoo](https://huggingface.co/EdgeFirst) | Pre-installed YOLOv8n det/seg models. INT8 smart TFLite in subpackages `edgefirst-modelzoo-yolov8n-det` and `-yolov8n-seg`: generic `.tflite` unless a silicon layer selects a compiled variant through `MODELZOO_TFLITE_DIR`, `MODELZOO_TFLITE_EXT` and the checksums; INT16 Ara-2 `.dvm` in `-yolov8n-det-ara2` and `-yolov8n-seg-ara2`. `edgefirst-modelzoo` installs all four under `/usr/share/edgefirst/modelzoo/`. |
| videostream | [videostream](https://github.com/EdgeFirstAI/videostream) | Zero-copy video frame sharing: library, CLI tools and Python bindings. The GStreamer layer adds the GStreamer plugin. |

