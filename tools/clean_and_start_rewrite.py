import json, re, shutil, subprocess, sys
from pathlib import Path

repo = Path(sys.argv[1]).resolve()
src = repo / "src"
app_root = src / "com" / "tsuki" / "mai"
archive = repo / "archive"
support_root = archive / "support"
deps_dest = archive / "deps"
mapping_dir = repo / "mapping" / "original"
docs = repo / "docs"
rewrite = repo / "rewrite"
rewrite.mkdir(exist_ok=True)
mapping_dir.mkdir(parents=True, exist_ok=True)
docs.mkdir(exist_ok=True)
deps_dest.mkdir(parents=True, exist_ok=True)

def git_show_renames():
    r = subprocess.run(
        ["git", "show", "--name-status", "--format=", "HEAD"],
        cwd=repo, capture_output=True, text=True
    )
    out = []
    for line in r.stdout.splitlines():
        parts = line.split("\t")
        if len(parts) >= 3 and parts[0].startswith("R"):
            out.append((parts[0], parts[1], parts[2]))
    return out

def is_clean_old_name(stem: str) -> bool:
    if stem in ("R", "BuildConfig"):
        return True
    if not re.match(r"^[A-Z][A-Za-z0-9_]*$", stem):
        return False
    if re.search(r"\d", stem):
        return False
    if len(stem) < 3:
        return False
    if not any(c in "aeiouAEIOU" for c in stem):
        return False
    return True

# 1) Restore readable classes that were wrongly hashed in last commit
restored = []
for status, old, new in git_show_renames():
    new_path = repo / new
    old_path = repo / old
    new_stem = Path(new).stem
    old_stem = Path(old).stem
    if not re.match(r"^Suki_[0-9a-f]{6}$", new_stem):
        continue
    if not is_clean_old_name(old_stem):
        continue
    if new_path.exists():
        old_path.parent.mkdir(parents=True, exist_ok=True)
        shutil.move(str(new_path), str(old_path))
        restored.append((new_stem, old_stem, new, old))

if restored:
    for f in list(src.rglob("*.java")) + list(archive.rglob("*.java")):
        try:
            txt = f.read_text(errors="ignore")
        except Exception:
            continue
        orig = txt
        for new_stem, old_stem, _, _ in restored:
            txt = re.sub(
                r"(?<![A-Za-z0-9_$])" + re.escape(new_stem) + r"(?![A-Za-z0-9_$])",
                old_stem, txt
            )
        if txt != orig:
            f.write_text(txt, encoding="utf-8")

# 2) Clean garbage support names: SupportWhatever_<hash> -> Support_<hash>
support_renamed = 0
if support_root.exists():
    for f in list(support_root.rglob("*.java")):
        m = re.match(r"^Support[A-Za-z0-9]{1,20}_([0-9a-f]{6})$", f.stem)
        if m:
            new_stem = f"Support_{m.group(1)}"
            f.rename(f.with_name(new_stem + ".java"))
            support_renamed += 1

    for f in list(src.rglob("*.java")) + list(archive.rglob("*.java")):
        try:
            txt = f.read_text(errors="ignore")
        except Exception:
            continue
        orig = txt
        txt = re.sub(r"Support[A-Za-z0-9]{1,20}_([0-9a-f]{6})", r"Support_\1", txt)
        if txt != orig:
            f.write_text(txt, encoding="utf-8")

# 3) Move everything under src except com/tsuki/mai to archive/deps
moved_deps = 0
if src.exists():
    for f in list(src.rglob("*")):
        if not f.is_file():
            continue
        rel = str(f.relative_to(src)).replace("\\", "/")
        if rel.startswith("com/tsuki/mai/"):
            continue
        dest = deps_dest / rel
        dest.parent.mkdir(parents=True, exist_ok=True)
        shutil.move(str(f), str(dest))
        moved_deps += 1

    # remove empty dirs in src except app_root path
    for d in sorted([p for p in src.rglob("*") if p.is_dir()], key=lambda p: -len(str(p))):
        try:
            if not any(d.iterdir()):
                if app_root not in d.parents and d != app_root:
                    d.rmdir()
        except Exception:
            pass

# 4) Rebuild Blood rewrite stubs only for src/com/tsuki/mai
blood_dir = rewrite / "blood"
if blood_dir.exists():
    shutil.rmtree(blood_dir)
blood_dir.mkdir(parents=True, exist_ok=True)

app_java = sorted(app_root.rglob("*.java")) if app_root.exists() else []

module_rows = [
    "| Class | Package | Java Source | Imports | Android imports | Blood Stub |",
    "|---|---|---|---:|---:|---|",
]
port_rows = []
status = []

for f in app_java:
    cls = f.stem
    if cls in ("R", "BuildConfig") or cls.startswith("R$") or cls.startswith("BuildConfig$"):
        continue

    txt = f.read_text(errors="ignore")
    pkg_m = re.search(r"^\s*package\s+([\w.]+)", txt, re.M)
    pkg = pkg_m.group(1) if pkg_m else "com.tsuki.mai"
    imports = re.findall(r"^\s*import\s+([\w.*]+)", txt, re.M)
    android_imports = [i for i in imports if i.startswith("android.") or i.startswith("androidx.")]
    methods = re.findall(
        r"(?:public|protected)\s+(?:static\s+)?(?:final\s+)?[\w<>\[\], ?.]+\s+([A-Za-z_]\w*)\s*\(([^)]*)\)",
        txt
    )
    fields = re.findall(
        r"(?:public|private|protected)\s+(?:static\s+)?(?:final\s+)?[\w<>\[\], ?.]+\s+([A-Za-z_]\w*)\s*(?:=|;)",
        txt
    )

    safe_cls = re.sub(r"[^A-Za-z0-9_]", "_", cls)
    snake = re.sub(r"(?<!^)(?=[A-Z])", "_", safe_cls).lower()
    ns = f"app.{snake}"

    seen_methods = set()
    method_comments = []
    method_fns = []
    for name, args in methods:
        if name == cls:
            continue
        if name in seen_methods:
            continue
        seen_methods.add(name)
        method_comments.append(f"//   {name}({args.strip()})")
        fname = re.sub(r"[^A-Za-z0-9_]", "_", name).lower()
        if not fname or fname[0].isdigit():
            fname = "fn_" + fname
        method_fns.append(f"pub fn m_{fname}() -> u64 {{ 0 }} // TODO: port {name}")

    field_comments = [f"//   {x}" for x in fields[:40]]

    body = []
    body.append(f"// Port target: {pkg}.{cls}")
    body.append(f"// Java source: {f.relative_to(repo)}")
    body.append(f"// Imports: {len(imports)} total, {len(android_imports)} android/platform")
    body.append("// Key imports:")
    for imp in imports[:25]:
        body.append(f"//   {imp}")
    body.append("// Fields:")
    body.extend(field_comments if field_comments else ["//   (none detected)"])
    body.append("// Public methods:")
    body.extend(method_comments if method_comments else ["//   (none detected)"])
    body.append("")
    body.append(f"namespace {ns}")
    body.append("")
    body.append(f"// TODO: port {cls} from Java to Blood.")
    body.append(f"pub fn {snake}_entry() -> u64 {{ 0 }}")
    for fn in method_fns:
        body.append(fn)
    body.append("")

    stub = blood_dir / f"{safe_cls}.blood"
    stub.write_text("\n".join(body), encoding="utf-8")

    module_rows.append(
        f"| {cls} | {pkg} | {f.relative_to(repo)} | {len(imports)} | {len(android_imports)} | rewrite/blood/{safe_cls}.blood |"
    )
    port_rows.append((len(android_imports), len(methods), cls, pkg, str(f.relative_to(repo)), safe_cls))
    status.append({
        "class": cls,
        "package": pkg,
        "source": str(f.relative_to(repo)),
        "blood_stub": f"rewrite/blood/{safe_cls}.blood",
        "imports": len(imports),
        "android_imports": len(android_imports),
        "methods": len(methods),
        "ported": False
    })

(blood_dir / "main.blood").write_text(
    'namespace app\n\npub fn main() {\n    println("Suki rewrite entry")\n}\n',
    encoding="utf-8"
)

(rewrite / "MODULE_MAP.md").write_text("\n".join(module_rows), encoding="utf-8")

port_rows.sort(key=lambda x: (x[0], x[1]))
port_lines = [
    "# Suki Blood port order",
    "",
    "Sorted by platform import count, then method count. Pure logic first, then UI, then native/Android bridges.",
    "",
    "| Order | Class | Package | Android imports | Methods | Source |",
    "|---:|---|---|---:|---:|---|",
]
for i, (and_i, meth_i, cls, pkg, srcp, safe) in enumerate(port_rows, 1):
    port_lines.append(f"| {i} | {cls} | {pkg} | {and_i} | {meth_i} | {srcp} |")
(rewrite / "PORT_ORDER.md").write_text("\n".join(port_lines), encoding="utf-8")
(rewrite / "status.json").write_text(json.dumps(status, indent=2), encoding="utf-8")

# Write mapping cleanup summary
reversal_lines = ["# new_stem\trestored_stem\tnew_path\told_path"]
for a, b, c, d in restored:
    reversal_lines.append(f"{a}\t{b}\t{c}\t{d}")
(mapping_dir / "restored-names.tsv").write_text("\n".join(reversal_lines), encoding="utf-8")

report = f"""# Suki clean + Blood rewrite start report

Restored readable names: {len(restored)}
Support garbage names cleaned: {support_renamed}
Dependency files moved to archive/deps: {moved_deps}
App classes stubbed for Blood: {len(status)}
Pure-logic candidates (0 android imports): {sum(1 for s in status if s['android_imports'] == 0)}

Outputs:
- rewrite/blood/ (only com.tsuki.mai app classes)
- rewrite/MODULE_MAP.md
- rewrite/PORT_ORDER.md
- rewrite/status.json
- mapping/original/restored-names.tsv
"""
(docs / "clean-and-rewrite-start-report.md").write_text(report, encoding="utf-8")
print(report)
