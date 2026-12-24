import json, os, re, shutil, subprocess, sys, zipfile
from pathlib import Path

repo = Path(sys.argv[1]).resolve()
apk_arg = sys.argv[2] if len(sys.argv) > 2 else ""
apk = Path(apk_arg).resolve() if apk_arg and Path(apk_arg).exists() else None

out = repo / "deobf"
mapping = repo / "mapping"
docs = repo / "docs"
for d in [
    out / "mapping", out / "jadx", out / "apktool", out / "libs",
    out / "reports", out / "rosal", mapping, docs, repo / "archive"
]:
    d.mkdir(parents=True, exist_ok=True)

log = []
def note(msg):
    print(msg)
    log.append(msg)

def run(cmd, cwd=None):
    note("$ " + " ".join(str(c) for c in cmd))
    try:
        r = subprocess.run(cmd, cwd=cwd, text=True, capture_output=True)
        if r.stdout.strip():
            print(r.stdout.strip())
        if r.stderr.strip():
            print(r.stderr.strip())
        if r.returncode != 0:
            note(f"exit {r.returncode}: {cmd[0]}")
        return r.returncode
    except FileNotFoundError:
        note(f"missing tool: {cmd[0]}")
        return 127

if apk:
    if shutil.which("jadx"):
        run(["jadx", "-d", str(out / "jadx"), "--deobf",
             "--use-source-name-as-class-name-alias", str(apk)])
    else:
        note("jadx not on PATH; skipping APK decompile")

    if shutil.which("apktool"):
        run(["apktool", "d", "-f", str(apk), "-o", str(out / "apktool")])
    else:
        note("apktool not on PATH; skipping apktool decode")

    try:
        with zipfile.ZipFile(apk) as z:
            for n in z.namelist():
                if n.startswith("lib/") and n.endswith(".so"):
                    dst = out / "libs" / n
                    dst.parent.mkdir(parents=True, exist_ok=True)
                    with z.open(n) as src, open(dst, "wb") as f:
                        shutil.copyfileobj(src, f)
        note(f"extracted native libs -> {out / 'libs'}")
    except Exception as e:
        note(f"apk lib extract failed: {e}")

    if shutil.which("rosal"):
        run(["rosal", "--apk", str(apk), "--work-dir", str(out / "rosal")])
    else:
        note("rosal not on PATH; attempting pip install --user rosal")
        run([sys.executable, "-m", "pip", "install", "--user", "rosal"])
        if shutil.which("rosal"):
            run(["rosal", "--apk", str(apk), "--work-dir", str(out / "rosal")])
        else:
            note("rosal unavailable; p000 ROSAL map will be empty")
else:
    note("no APK found; mining existing source tree only")

roots = [
    repo / "src",
    repo / "recovered",
    out / "jadx" / "sources",
    out / "apktool",
]

candidates = {
    "kotlin_debug": [],
    "kotlin_metadata": [],
    "smali_source": [],
    "synthetic": [],
    "jni": [],
    "manifest": [],
    "resources": [],
    "imports": [],
    "package_decls": [],
    "synthetic_mapping": [],
}

for root in roots:
    if not root.exists():
        continue
    for p in root.rglob("*"):
        if not p.is_file():
            continue
        suf = p.suffix.lower()
        if suf not in (".java", ".kt", ".smali", ".xml", ".txt"):
            continue
        try:
            txt = p.read_text(errors="ignore")
        except Exception:
            continue
        try:
            rel = str(p.relative_to(repo))
        except Exception:
            rel = str(p)

        if suf in (".java", ".kt"):
            for m in re.finditer(r'^\s*(?:package|import)\s+([\w.]+)', txt, re.M):
                key = "package_decls" if "package" in m.group(0) else "imports"
                candidates[key].append({"file": rel, "value": m.group(1)})

        for m in re.finditer(r'@DebugMetadata\s*\([^)]*?c\s*=\s*"([^"]+)"', txt, re.S):
            candidates["kotlin_debug"].append({
                "file": rel,
                "fqn": m.group(1).split("$")[0]
            })

        for m in re.finditer(r'@(?:kotlin\.)?Metadata\s*\([^)]*?d2\s*=\s*\{([^}]*)\}', txt, re.S):
            for fqn in re.findall(r'L([A-Za-z0-9_/$]+);', m.group(1)):
                candidates["kotlin_metadata"].append({
                    "file": rel,
                    "fqn": fqn.replace("/", ".")
                })

        for m in re.finditer(r'^\.source\s+"([^"]+)"', txt, re.M):
            candidates["smali_source"].append({
                "file": rel,
                "source": m.group(1)
            })

        for m in re.finditer(
            r'([A-Za-z0-9_$]+)\$\$(?:ExternalSyntheticLambda|Nest\$|r8\$lambda|Lambda)[A-Za-z0-9_$]*',
            txt
        ):
            candidates["synthetic"].append({
                "file": rel,
                "token": m.group(0),
                "base": m.group(1)
            })

        if suf == ".xml":
            for m in re.finditer(r'android:name="([^"]+)"', txt):
                candidates["manifest"].append({"file": rel, "name": m.group(1)})
            for m in re.finditer(r'name="([^"]+)"', txt):
                if "values" in rel or "xml" in rel:
                    candidates["resources"].append({"file": rel, "name": m.group(1)})

libs_dir = out / "libs"
if libs_dir.exists():
    for so in libs_dir.rglob("*.so"):
        try:
            b = so.read_bytes()
        except Exception:
            continue
        for m in re.finditer(rb'Java_[A-Za-z0-9_]+', b):
            try:
                rel = str(so.relative_to(repo))
            except Exception:
                rel = str(so)
            candidates["jni"].append({
                "file": rel,
                "symbol": m.group(0).decode("ascii", "ignore")
            })

synth = repo / "deobf-mapping.txt"
if synth.exists():
    txt = synth.read_text(errors="ignore")
    for line in txt.splitlines():
        line = line.strip()
        if not line or line.startswith("#"):
            continue
        parts = re.split(r'\s*(?:->|=|:)\s*', line)
        if len(parts) >= 2:
            candidates["synthetic_mapping"].append({
                "old": parts[0],
                "new": parts[1],
                "source": "deobf-mapping.txt"
            })
    dst = mapping / "synthetic-rename-map.txt"
    dst.write_text(
        "# SYNTHETIC RENAME MAP — NOT ORIGINAL PROGUARD/R8 mapping.txt\n"
        "# Copied from deobf-mapping.txt by deobf_pipeline.py\n" + txt,
        encoding="utf-8"
    )
    try:
        synth.unlink()
        note(f"archived deobf-mapping.txt -> {dst.relative_to(repo)}")
    except Exception as e:
        note(f"could not remove deobf-mapping.txt: {e}")

rosal_matches = []
rosal_dir = out / "rosal"
if rosal_dir.exists():
    def walk(x, src):
        if isinstance(x, dict):
            old = x.get("obfuscated") or x.get("old") or x.get("obf") or x.get("original")
            new = x.get("real") or x.get("new") or x.get("mapped") or x.get("name")
            if isinstance(old, str) and isinstance(new, str) and old and new:
                rosal_matches.append({"old": old, "new": new, "source": src})
            for v in x.values():
                walk(v, src)
        elif isinstance(x, list):
            for v in x:
                walk(v, src)

    for jf in rosal_dir.rglob("*.json"):
        try:
            data = json.loads(jf.read_text(errors="ignore"))
        except Exception:
            continue
        try:
            src = str(jf.relative_to(repo))
        except Exception:
            src = str(jf)
        walk(data, src)

for k, items in candidates.items():
    seen = set()
    uniq = []
    for it in items:
        s = json.dumps(it, sort_keys=True)
        if s not in seen:
            seen.add(s)
            uniq.append(it)
    candidates[k] = uniq

(mapping / "candidates.json").write_text(
    json.dumps(candidates, indent=2), encoding="utf-8"
)

tsv_lines = ["# kind\tfile_or_old\tvalue_or_new\tsource"]
for k, items in candidates.items():
    for it in items:
        if k == "synthetic_mapping":
            tsv_lines.append(f"{k}\t{it['old']}\t{it['new']}\t{it['source']}")
        elif k == "kotlin_debug":
            tsv_lines.append(f"{k}\t{it['file']}\t{it['fqn']}\t{it['file']}")
        elif k == "kotlin_metadata":
            tsv_lines.append(f"{k}\t{it['file']}\t{it['fqn']}\t{it['file']}")
        else:
            val = (
                it.get("value") or it.get("name") or it.get("fqn") or
                it.get("symbol") or it.get("token") or it.get("source") or ""
            )
            tsv_lines.append(f"{k}\t{it.get('file', '')}\t{val}\t")
(mapping / "candidates.tsv").write_text("\n".join(tsv_lines), encoding="utf-8")

final_lines = ["# old_fqn\tnew_fqn\t# curate before applying"]
for it in candidates["synthetic_mapping"]:
    final_lines.append(f"{it['old']}\t{it['new']}")
for it in rosal_matches:
    final_lines.append(f"{it['old']}\t{it['new']}")
for it in candidates["kotlin_debug"]:
    rel = it["file"].replace("\\", "/")
    m = re.search(r'src/(?:main/)?(?:java|kotlin)/(.+)\.(?:java|kt|smali)$', rel)
    if m:
        old = m.group(1).replace("/", ".")
        final_lines.append(f"{old}\t{it['fqn']}")
final_lines = list(dict.fromkeys(final_lines))
final_path = mapping / "final.tsv"
if not final_path.exists():
    final_path.write_text("\n".join(final_lines), encoding="utf-8")
    note(f"wrote mapping/final.tsv ({len(final_lines)} lines)")
else:
    note("mapping/final.tsv already exists; not overwriting")

p000 = repo / "src" / "p000"
archive = repo / "archive" / "p000"
if p000.exists():
    if archive.exists():
        shutil.rmtree(archive)
    shutil.move(str(p000), str(archive))
    (archive / "README.md").write_text(
        "# Archived p000 dependency classes\n\n"
        "Obfuscated dependency dump archived out of the app source tree. "
        "For the Blood port, use real androidx/kotlin dependencies. "
        "See mapping/candidates.json and mapping/final.tsv for recovered candidates.\n",
        encoding="utf-8"
    )
    note(f"moved src/p000 -> {archive.relative_to(repo)}")

report = f"""# Suki name recovery report

Repo: {repo}
APK: {apk if apk else 'not found'}

## Counts
- kotlin_debug: {len(candidates['kotlin_debug'])}
- kotlin_metadata: {len(candidates['kotlin_metadata'])}
- smali_source: {len(candidates['smali_source'])}
- synthetic: {len(candidates['synthetic'])}
- jni: {len(candidates['jni'])}
- manifest: {len(candidates['manifest'])}
- resources: {len(candidates['resources'])}
- package_decls: {len(candidates['package_decls'])}
- imports: {len(candidates['imports'])}
- rosal_matches: {len(rosal_matches)}
- synthetic_mapping: {len(candidates['synthetic_mapping'])}

## Truth
Exact original names are unrecoverable without the build's mapping.txt. This report mines runtime-preserved leaks only. Treat every name as a candidate; curate mapping/final.tsv before applying renames.

## Outputs
- mapping/candidates.json
- mapping/candidates.tsv
- mapping/final.tsv
- mapping/synthetic-rename-map.txt (synthetic, not original)
- archive/p000/
- deobf/ (jadx/apktool/libs/rosal)
"""
(docs / "name-recovery-report.md").write_text(report, encoding="utf-8")

gi = repo / ".gitignore"
txt = gi.read_text(errors="ignore") if gi.exists() else ""
for line in ["deobf/", "*.apk", "rosal-out/"]:
    if line not in txt.splitlines():
        txt += ("" if not txt or txt.endswith("\n") else "\n") + line + "\n"
gi.write_text(txt, encoding="utf-8")

note("pipeline complete")
