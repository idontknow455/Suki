# FrameFlow integration status

FrameFlow is kept as an Android library in the existing application namespace:
`com.tsuki.mai.tools.frameflow`.

- It is not configured as a separate launcher app.
- The FrameFlow TensorFlow Lite model assets are stored in
  `frameflow-android/src/main/assets/frameflow/`.
- The library build is checked by the **FrameFlow Android Library** workflow.

The current repository still lacks the original Suki Android host project
(manifest, resources, and the original build/dependency setup). Therefore this
library can be built independently, but its Activity cannot yet be added to the
original editor's navigation or shipped as part of the original Suki APK from
this checkout alone. That host wiring must be done against the complete recovered
app project; it should not be replaced with a second standalone application ID.
