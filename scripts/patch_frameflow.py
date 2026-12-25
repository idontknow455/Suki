#!/usr/bin/env python3
"""Apply the minimal FrameFlow registration to an original Apktool-decoded Suki APK."""
from __future__ import annotations

import argparse
from pathlib import Path
import shutil
import sys


def replace_once(path: Path, old: str, new: str, label: str) -> None:
    source = path.read_text(encoding="utf-8")
    count = source.count(old)
    if count == 0 and new in source:
        return
    if count != 1:
        raise RuntimeError(f"{label}: expected one original patch point in {path}, found {count}")
    path.write_text(source.replace(old, new, 1), encoding="utf-8")


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--decoded", required=True, type=Path)
    parser.add_argument("--patch-dir", required=True, type=Path)
    args = parser.parse_args()
    root = args.decoded.resolve()
    patch_dir = args.patch_dir.resolve()

    required = [
        root / "AndroidManifest.xml",
        root / "apktool.yml",
        root / "smali" / "lw0.smali",
        root / "smali" / "a21.smali",
        root / "smali_classes2",
        root / "smali_classes3" / "com" / "tsuki" / "mai" / "scripts" / "KfScriptUi.smali",
    ]
    missing = [str(path) for path in required if not path.exists()]
    if missing:
        raise RuntimeError("not a complete original Suki Apktool project: " + ", ".join(missing))

    # FrameFlow maps models with AssetManager.openFd(), so keep all six
    # model entries uncompressed in the rebuilt APK.
    apktool_yml = root / "apktool.yml"
    yml = apktool_yml.read_text(encoding="utf-8")
    model_entries = [
        "assets/frameflow/block0.tflite",
        "assets/frameflow/block1.tflite",
        "assets/frameflow/block2.tflite",
        "assets/frameflow/block3.tflite",
        "assets/frameflow/block4.tflite",
        "assets/frameflow/encode.tflite",
    ]
    anchor = "- assets/roto/magic_touch.tflite\\n"
    if not all(f"- {entry}\\n" in yml for entry in model_entries):
        if yml.count(anchor) != 1:
            raise RuntimeError("cannot safely update Apktool doNotCompress entries")
        additions = "".join(f"- {entry}\\n" for entry in model_entries)
        yml = yml.replace(anchor, anchor + additions, 1)
        apktool_yml.write_text(yml, encoding="utf-8")

    manifest = root / "AndroidManifest.xml"
    xml = manifest.read_text(encoding="utf-8")
    if 'package="com.tsuki.mai"' not in xml:
        raise RuntimeError("refusing to patch a different Android package")
    if "com.tsuki.mai.tools.frameflow.FrameFlowActivity" not in xml:
        activity = (
            '        <activity android:name="com.tsuki.mai.tools.frameflow.FrameFlowActivity" '
            'android:configChanges="orientation|screenSize|keyboardHidden" android:exported="false" />\n'
        )
        if "</application>" not in xml:
            raise RuntimeError("AndroidManifest.xml has no application closing tag")
        manifest.write_text(xml.replace("</application>", activity + "    </application>", 1), encoding="utf-8")

    # Use the same video-layer eligibility flag as Suki's existing Roto Brush tool.
    replace_once(
        root / "smali" / "lw0.smali",
        "    :cond_4e\n    new-instance v0, Le4yVz14B;\n",
        "    :cond_4e\n"
        "    if-eqz v13, :cond_4f_frameflow\n\n"
        "    sget-object v0, LFrameFlowTool;->f6rOkeW:LFrameFlowTool;\n\n"
        "    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z\n\n"
        "    :cond_4f_frameflow\n"
        "    new-instance v0, Le4yVz14B;\n",
        "selected-layer Tools registration",
    )
    replace_once(
        root / "smali" / "a21.smali",
        "    :cond_f\n    invoke-static {}, LhLre3N;->ADIKda()V\n",
        "    :cond_f\n"
        "    sget-object v0, LFrameFlowTool;->f6rOkeW:LFrameFlowTool;\n\n"
        "    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z\n\n"
        "    move-result v0\n\n"
        "    if-eqz v0, :cond_10_frameflow\n\n"
        "    const-string p0, \"FrameFlow\"\n\n"
        "    return-object p0\n\n"
        "    :cond_10_frameflow\n"
        "    invoke-static {}, LhLre3N;->ADIKda()V\n",
        "selected-layer Tools label",
    )

    tool_smali = patch_dir / "FrameFlowTool.smali"
    if not tool_smali.is_file():
        raise RuntimeError(f"missing tool class patch: {tool_smali}")
    destination = root / "smali_classes2" / "FrameFlowTool.smali"
    source_smali = tool_smali.read_text(encoding="utf-8")
    if destination.exists() and destination.read_text(encoding="utf-8") != source_smali:
        raise RuntimeError(f"refusing to overwrite a different class: {destination}")
    shutil.copy2(tool_smali, destination)

    # The entry belongs in the layer Tools list, not the Scripts/Plugins manager.
    scripts_ui = required[-1].read_text(encoding="utf-8")
    if "FrameFlow" in scripts_ui:
        raise RuntimeError("unexpected FrameFlow entry in Scripts/Plugins UI; use the original clean APK")

    if (root / "classes4.dex").exists():
        raise RuntimeError("classes4.dex already exists; expected the unmodified original APK")
    print("FrameFlow added to the selected-layer Tools list for eligible video layers.")
    return 0


if __name__ == "__main__":
    try:
        raise SystemExit(main())
    except Exception as exc:
        print(f"ERROR: {exc}", file=sys.stderr)
        raise SystemExit(1)
