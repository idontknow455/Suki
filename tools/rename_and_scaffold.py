import json, re, sys, hashlib, shutil
from pathlib import Path

repo = Path(sys.argv[1]).resolve()
map_dir = repo / "mapping" / "original"
docs = repo / "docs"
rewrite = repo / "rewrite"
rewrite.mkdir(exist_ok=True)
map_dir.mkdir(parents=True, exist_ok=True)
docs.mkdir(exist_ok=True)

src_root = repo / "src"
arch_root = repo / "archive"
p000_root = arch_root / "p000"
support_root = arch_root / "support"

p000_files = list(p000_root.rglob("*.java")) if p000_root.exists() else []
app_files = [p for p in src_root.rglob("*.java")] if src_root.exists() else []

def scan(txt):
    extends = re.findall(r'\bextends\s+([A-Za-z0-9_.$]+)', txt)
    implements = re.findall(r'\bimplements\s+([A-Za-z0-9_.,$\s]+)', txt)
    methods = re.findall(r'public\s+(?:static\s+)?[\w<>\[\],\s]+\s+([a-zA-Z_]\w*)\s*\(', txt)
    return extends, implements, methods

def infer_name(txt, extends, implements, methods):
    if 'onBindViewHolder' in txt or 'getItemCount' in txt: return 'RecyclerViewAdapter'
    if 'onCreateView' in txt: return 'Fragment'
    if 'onCreate' in txt and 'setContentView' in txt: return 'Activity'
    if 'onClick' in txt: return 'ViewClickListener'
    if 'onResponse' in txt or 'onFailure' in txt: return 'NetworkCallback'
    if 'run()' in txt and 'Runnable' in txt: return 'RunnableTask'
    ex = ' '.join(extends) + ' ' + ' '.join(implements)
    for k in ['RecyclerView','View','Fragment','ViewModel','Service','Activity','Handler','Runnable','Exception','Adapter']:
        if k in ex: return k + 'Impl'
    if methods:
        return 'Support' + methods[0].capitalize()[:20]
    return None

used_p000 = set()
p000_map = {}
for f in p000_files:
    old = f.stem
    txt = f.read_text(errors='ignore')
    extends, implements, methods = scan(txt)
    base = infer_name(txt, extends, implements, methods) or 'Support'
    h = hashlib.md5(old.encode()).hexdigest()[:6]
    candidate = f"{base}_{h}"
    i = 1
    while candidate in used_p000:
        i += 1
        candidate = f"{base}_{h}{i}"
    used_p000.add(candidate)
    p000_map[old] = candidate

def is_readable(name):
    if len(name) < 4: return False
    vowels = sum(1 for c in name.lower() if c in 'aeiou')
    if vowels < 2: return False
    if re.search(r'\d{4,}', name): return False
    return True

used_app = set()
app_map = {}
for f in app_files:
    old = f.stem
    if is_readable(old):
        continue
    h = hashlib.md5(old.encode()).hexdigest()[:6]
    candidate = f"Suki_{h}"
    i = 1
    while candidate in used_app:
        i += 1
        candidate = f"Suki_{h}{i}"
    used_app.add(candidate)
    app_map[old] = candidate

def apply_map(text, mapping):
    for old, new in sorted(mapping.items(), key=lambda x: -len(x[0])):
        text = re.sub(r'\bp000\.' + re.escape(old) + r'\b', 'support.' + new, text)
        text = re.sub(r'\b' + re.escape(old) + r'\b', new, text)
    return text

all_java = list(src_root.rglob('*.java')) + list(arch_root.rglob('*.java'))
for f in all_java:
    txt = f.read_text(errors='ignore')
    orig = txt
    if p000_map:
        txt = apply_map(txt, p000_map)
    if app_map:
        for old, new in sorted(app_map.items(), key=lambda x: -len(x[0])):
            txt = re.sub(r'\b' + re.escape(old) + r'\b', new, txt)
    txt = re.sub(r'(?m)^(\s*package\s+)p000\s*;', r'\1support;', txt)
    if txt != orig:
        f.write_text(txt, encoding='utf-8')

for f in p000_files:
    old = f.stem
    if old in p000_map:
        new_name = p000_map[old]
        new_path = support_root / f"{new_name}.java"
        new_path.parent.mkdir(parents=True, exist_ok=True)
        shutil.move(str(f), str(new_path))

if p000_root.exists():
    try:
        if not any(p000_root.iterdir()):
            p000_root.rmdir()
    except Exception:
        pass

for f in app_files:
    old = f.stem
    if old in app_map:
        new_path = f.with_name(app_map[old] + ".java")
        shutil.move(str(f), str(new_path))

lines = ["# old_fqn\tnew_fqn\treason"]
for old, new in p000_map.items():
    lines.append(f"p000.{old}\tsupport.{new}\tp000->support")
for old, new in app_map.items():
    lines.append(f"com.tsuki.mai.{old}\tcom.tsuki.mai.{new}\tobf->readable")
(map_dir / "final.tsv").write_text("\n".join(lines), encoding='utf-8')

blood_dir = rewrite / "blood"
blood_dir.mkdir(parents=True, exist_ok=True)
module_rows = ["| Original Class | Source | Blood Stub | Imports |", "|---|---|---|---|"]

for f in sorted(src_root.rglob("*.java")):
    cls = f.stem
    txt = f.read_text(errors='ignore')
    imports = re.findall(r'^\s*import\s+([\w.]+)', txt, re.M)
    methods = re.findall(r'public\s+(?:static\s+)?[\w<>\[\],\s]+\s+([a-zA-Z_]\w*)\s*\(', txt)
    snake = re.sub(r'(?<!^)(?=[A-Z])', '_', cls).lower()
    stub = blood_dir / f"{cls}.blood"
    body = (
        f"// Port target: com.tsuki.mai.{cls}\n"
        f"// Source: {f.relative_to(repo)}\n"
        f"// Imports ({len(imports)}):\n"
        + "\n".join(f"//   {i}" for i in imports[:20])
        + f"\n// Public methods ({len(methods)}):\n"
        + "\n".join(f"//   {m}" for m in methods[:30])
        + f"\n\nnamespace app.{snake}\n\n// TODO: implement port of {cls}\npub fn placeholder() -> u64 {{ 0 }}\n"
    )
    stub.write_text(body, encoding='utf-8')
    module_rows.append(f"| {cls} | {f.relative_to(repo)} | rewrite/blood/{cls}.blood | {len(imports)} |")

(rewrite / "MODULE_MAP.md").write_text("\n".join(module_rows), encoding='utf-8')
(rewrite / "README.md").write_text(
    "# Suki to Blood rewrite scaffold\n\n"
    "Original classes renamed to clean names.\n"
    "Each app class has a Blood stub under rewrite/blood/.\n"
    "Port order: pure logic -> UI screens -> native bridges.\n",
    encoding='utf-8'
)

(blood_dir / "main.blood").write_text(
    "namespace app\n\npub fn main() {\n    println(\"Suki rewrite entry\")\n}\n",
    encoding='utf-8'
)

report = f"""# Suki rename + rewrite scaffold report

p000 renamed: {len(p000_map)}
app classes renamed: {len(app_map)}
Blood stubs generated: {len(list(blood_dir.glob('*.blood')))}

Mapping: mapping/original/final.tsv
Rewrite: rewrite/MODULE_MAP.md
"""
(docs / "rename-and-rewrite-report.md").write_text(report, encoding='utf-8')
print(report)
