import json, re, sys
from pathlib import Path

repo = Path(sys.argv[1]).resolve()
out_dir = repo / "mapping" / "original"
docs = repo / "docs"
out_dir.mkdir(parents=True, exist_ok=True)
docs.mkdir(parents=True, exist_ok=True)

# Original tree ONLY. No blood-app, no blood-bench, no workflows.
roots = [
    repo / "src",
    repo / "recovered",
    repo / "archive" / "p000",
]

def is_blood_path(p: Path) -> bool:
    s = str(p).replace("\\", "/").lower()
    return "/blood-app/" in s or "/blood-bench/" in s or s.endswith("/blood-app") or s.endswith("/blood-bench")

candidates = {
    "package_decls": [],
    "imports": [],
    "class_decls": [],
    "kotlin_debug": [],
    "kotlin_metadata": [],
    "smali_source": [],
    "synthetic": [],
    "manifest": [],
    "resources": [],
    "synthetic_mapping": [],
}

for root in roots:
    if not root.exists():
        continue
    for p in root.rglob("*"):
        if not p.is_file():
            continue
        if is_blood_path(p):
            continue
        suf = p.suffix.lower()
        if suf not in (".java", ".kt", ".smali", ".xml", ".txt"):
            continue
        try:
            txt = p.read_text(errors="ignore")
        except Exception:
            continue
        rel = str(p.relative_to(repo))

        if suf in (".java", ".kt"):
            for m in re.finditer(r'^\s*package\s+([\w.]+)', txt, re.M):
                candidates["package_decls"].append({"file": rel, "value": m.group(1)})
            for m in re.finditer(r'^\s*import\s+([\w.]+)', txt, re.M):
                candidates["imports"].append({"file": rel, "value": m.group(1)})
            for m in re.finditer(r'\b(?:class|interface|enum|record)\s+([A-Za-z_]\w*)', txt):
                candidates["class_decls"].append({"file": rel, "name": m.group(1)})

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
            candidates["smali_source"].append({"file": rel, "source": m.group(1)})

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

for k, items in candidates.items():
    seen = set()
    uniq = []
    for it in items:
        s = json.dumps(it, sort_keys=True)
        if s not in seen:
            seen.add(s)
            uniq.append(it)
    candidates[k] = uniq

(out_dir / "candidates.json").write_text(
    json.dumps(candidates, indent=2), encoding="utf-8"
)

tsv = ["# kind\tfile_or_old\tvalue_or_new\tsource"]
for k, items in candidates.items():
    for it in items:
        if k == "synthetic_mapping":
            tsv.append(f"{k}\t{it['old']}\t{it['new']}\t{it['source']}")
        else:
            val = (
                it.get("value") or it.get("name") or it.get("fqn") or
                it.get("source") or it.get("token") or ""
            )
            tsv.append(f"{k}\t{it.get('file', '')}\t{val}\t")
(out_dir / "candidates.tsv").write_text("\n".join(tsv), encoding="utf-8")

final_lines = ["# old_fqn\tnew_fqn\t# source"]
for it in candidates["synthetic_mapping"]:
    final_lines.append(f"{it['old']}\t{it['new']}\tdeobf-mapping.txt")
for it in candidates["kotlin_debug"]:
    final_lines.append(f"{it['fqn']}\t{it['fqn']}\tkotlin_debug")
for it in candidates["kotlin_metadata"]:
    final_lines.append(f"{it['fqn']}\t{it['fqn']}\tkotlin_metadata")
final_lines = list(dict.fromkeys(final_lines))
(out_dir / "final.tsv").write_text("\n".join(final_lines), encoding="utf-8")

report = f"""# Suki original name recovery report

Scope: original Suki tree only.
Blood paths are excluded and untouched.

Counts:
- package_decls: {len(candidates['package_decls'])}
- imports: {len(candidates['imports'])}
- class_decls: {len(candidates['class_decls'])}
- kotlin_debug: {len(candidates['kotlin_debug'])}
- kotlin_metadata: {len(candidates['kotlin_metadata'])}
- smali_source: {len(candidates['smali_source'])}
- synthetic: {len(candidates['synthetic'])}
- manifest: {len(candidates['manifest'])}
- resources: {len(candidates['resources'])}
- synthetic_mapping: {len(candidates['synthetic_mapping'])}

Outputs:
- mapping/original/candidates.json
- mapping/original/candidates.tsv
- mapping/original/final.tsv
"""
(docs / "original-name-recovery.md").write_text(report, encoding="utf-8")
print(report)
