# FrameFlow integration

FrameFlow is integrated into the existing Suki application (`com.tsuki.mai`), not shipped as a separate launcher app.

- The layer Tools registry adds FrameFlow beside the existing video-layer tools.
- Its visibility uses the same eligibility flag as Roto Brush, so it is shown only for supported video layers.
- `FrameFlowActivity` is declared in the original APK manifest and its implementation is compiled into the additional DEX by the APK workflow.
- The six models are stored in `frameflow-android/src/main/assets/frameflow/`.
- The implementation reuses the TensorFlow Lite/LiteRT classes and native runtime already present in the original Suki APK. The module declares that API as `compileOnly` to avoid packaging another copy.

The original APK archive is supplied once as the `Suki-base.zip` release asset (tag `suki-original-base`). The **Build APK from recovered source** workflow verifies the source hash, decodes the original app, applies the minimal smali/manifest patch, builds and signs the installable APK.
