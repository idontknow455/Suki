# Suki

Android editing app for the existing `com.tsuki.mai` package (version 1.7.2).

## Build the installable APK

The **Build APK from recovered source** GitHub Actions workflow rebuilds the original Suki APK and adds FrameFlow to the selected-layer **Tools** list. It does not build a separate app or an AAR-only deliverable.

One-time source archive setup:

1. Open the repository's [Releases](https://github.com/idontknow455/Suki/releases/new) page.
2. Create a release with tag `suki-original-base`.
3. Upload the exact original `Suki-apk(2).zip` from the supplied project as the asset `Suki-base.zip`.
4. Publish the release, then run **Actions → Build APK from recovered source → Run workflow**.

The workflow verifies the archive and extracted APK SHA-256 values before modifying anything. The source archive is kept as a release asset rather than checked into Git, avoiding a large binary in the source tree.

## FrameFlow

- Appears in the selected-layer **Tools** list only for the same eligible video layers as the existing Roto Brush tool.
- Uses Suki's already-bundled LiteRT/TensorFlow Lite classes and native runtime; the build does not package another runtime or GPU/NNAPI delegates.
- Adds only FrameFlow's six model files and its small DEX payload.
- Keeps the original package name, version, manifest, resources, and signing certificate.
