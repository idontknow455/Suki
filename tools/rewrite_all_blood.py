import json, re, shutil, sys, datetime
from pathlib import Path

repo = Path(sys.argv[1]).resolve()
src = repo / "src"
app_root = src / "com" / "tsuki" / "mai"
rewrite = repo / "rewrite"
blood_dir = rewrite / "blood"
docs = repo / "docs"
status_path = rewrite / "status.json"
app_root.mkdir(parents=True, exist_ok=True)
blood_dir.mkdir(parents=True, exist_ok=True)
docs.mkdir(parents=True, exist_ok=True)

# ---------- cleanup ----------
removed_files = 0
removed_dirs = 0
for junk in list(repo.rglob(".DS_Store")) + list(repo.rglob("Thumbs.db")) + list(repo.rglob("*.tmp")):
    try: junk.unlink(); removed_files += 1
    except Exception: pass
for old in list(blood_dir.glob("*.blood")):
    try: old.unlink(); removed_files += 1
    except Exception: pass
for d in sorted([p for p in repo.rglob("*") if p.is_dir()], key=lambda p: -len(str(p))):
    if ".git" in d.parts: continue
    try:
        if not any(d.iterdir()):
            d.rmdir(); removed_dirs += 1
    except Exception:
        pass

# ---------- java parse ----------
TYPE_MAP = {
    "int":"i64","long":"i64","short":"i64","byte":"i64",
    "float":"f64","double":"f64","boolean":"bool","char":"str",
    "String":"str","CharSequence":"str","void":"void","Object":"any",
}
COLLECTIONS = {"List","ArrayList","Map","HashMap","Set","HashSet","Queue","Deque","Collection","Iterable"}

def map_type(jt):
    jt = jt.strip()
    base = re.sub(r"<.*>", "", jt).replace("[]","").strip()
    if base in TYPE_MAP: return TYPE_MAP[base]
    if base in COLLECTIONS: return "any"
    return "any"

def snake(s):
    return re.sub(r"(?<!^)(?=[A-Z])", "_", s).lower()

def safe_id(s):
    s = re.sub(r"[^A-Za-z0-9_]", "_", s)
    if not s or s[0].isdigit(): s = "p_" + s
    return s

def strip_generics(t):
    return re.sub(r"<[^<>]*>", "", t)

def find_body(txt, open_paren_idx):
    # find ')' matching the '(' just before open_paren_idx
    depth = 0
    i = open_paren_idx
    while i < len(txt):
        c = txt[i]
        if c == "(": depth += 1
        elif c == ")":
            depth -= 1
            if depth == 0:
                break
        i += 1
    j = i + 1
    while j < len(txt) and txt[j] in " \t\r\n": j += 1
    if j >= len(txt) or txt[j] != "{":
        return None, None
    start = j
    depth = 0
    k = j
    while k < len(txt):
        c = txt[k]
        if c == "{": depth += 1
        elif c == "}":
            depth -= 1
            if depth == 0:
                return start, k
        k += 1
    return None, None

def translate_simple_body(body, fields, cls, params):
    b = body.strip()
    pnames = [p[1] for p in params]
    fnames = [f[1] for f in fields]
    # single return literal
    m = re.fullmatch(r"return\s+(-?\d+[lLfFdD]?)\s*;", b)
    if m: return ("return " + m.group(1).rstrip("lLfFdD"), True)
    m = re.fullmatch(r"return\s+(true|false)\s*;", b)
    if m: return ("return " + m.group(1), True)
    m = re.fullmatch(r'return\s+"([^"\\]*)"\s*;', b)
    if m: return ('return "' + m.group(1) + '"', True)
    m = re.fullmatch(r"return\s+(this\.)?([A-Za-z_]\w*)\s*;", b)
    if m:
        nm = m.group(2)
        if nm in pnames: return ("return " + safe_id(nm), True)
        if nm in fnames or m.group(1): return ("return self." + safe_id(nm), True)
    m = re.fullmatch(r"this\.([A-Za-z_]\w*)\s*=\s*([A-Za-z_]\w*)\s*;", b)
    if m and m.group(2) in pnames:
        return ("self." + safe_id(m.group(1)) + " = " + safe_id(m.group(2)), True)
    m = re.fullmatch(r"return\s+(.+?)\s*([+\-*/])\s*(.+?)\s*;", b)
    if m:
        a, op, c = m.group(1), m.group(2), m.group(3)
        def tr(x):
            x = x.strip()
            if x in pnames: return safe_id(x)
            if x in fnames: return "self." + safe_id(x)
            return x
        return (f"return {tr(a)} {op} {tr(c)}", True)
    # simple boolean compare
    m = re.fullmatch(r"return\s+(.+?)\s*(==|!=|<=|>=|<|>)\s*(.+?)\s*;", b)
    if m:
        def tr(x):
            x = x.strip()
            if x in pnames: return safe_id(x)
            if x in fnames: return "self." + safe_id(x)
            return x
        return (f"return {tr(m.group(1))} {m.group(2)} {tr(m.group(3))}", True)
    return (None, False)

def parse_java(txt, cls):
    txt_ng = strip_generics(txt)
    fields = []
    for m in re.finditer(r"(?:public|private|protected)\s+(?:static\s+)?(?:final\s+)?([\w\[\].?]+)\s+([A-Za-z_]\w*)\s*(?:=[^;]*)?;", txt_ng):
        name = m.group(2)
        if name in ("serialVersionUID",): continue
        tail = txt_ng[m.end(2):m.end(2)+2]
        if "(" in tail: continue
        fields.append((m.group(1), name))
    methods = []
    for m in re.finditer(r"(?:public|protected)\s+(?:static\s+)?(?:final\s+)?([\w\[\].?]+)\s+([A-Za-z_]\w*)\s*\(", txt_ng):
        rtype, name = m.group(1), m.group(2)
        if name in ("if","for","while","switch","catch","new"): continue
        if name == cls: continue
        pidx = txt_ng.find("(", m.end(2)-1)
        if pidx < 0: continue
        # params = between parens
        depth = 0; i = pidx; endp = -1
        while i < len(txt_ng):
            if txt_ng[i] == "(": depth += 1
            elif txt_ng[i] == ")":
                depth -= 1
                if depth == 0: endp = i; break
            i += 1
        if endp < 0: continue
        args = txt_ng[pidx+1:endp].strip()
        params = []
        if args:
            for p in args.split(","):
                p = p.strip().replace("final ", "")
                parts = p.split()
                if len(parts) >= 2:
                    params.append((" ".join(parts[:-1]), parts[-1]))
        # body
        bstart, bend = find_body(txt, pidx)
        body = txt[bstart+1:bend] if bstart is not None else ""
        methods.append((rtype, name, params, body))
    return fields, methods

# ---------- rewrite ----------
app_java = sorted(app_root.rglob("*.java")) if app_root.exists() else []
status = []
blood_count = 0

for f in app_java:
    cls_raw = f.stem
    if cls_raw in ("R","BuildConfig") or cls_raw.startswith("R$") or cls_raw.startswith("BuildConfig$"):
        continue
    cls = re.sub(r"[^A-Za-z0-9_]", "_", cls_raw)
    try:
        txt = f.read_text(errors="ignore")
    except Exception:
        continue
    pkg_m = re.search(r"^\s*package\s+([\w.]+)", txt, re.M)
    pkg = pkg_m.group(1) if pkg_m else "com.tsuki.mai"
    imports = re.findall(r"^\s*import\s+([\w.*]+)", txt, re.M)
    android_imports = [i for i in imports if i.startswith("android.") or i.startswith("androidx.")]
    kind = "pure" if not android_imports else ("activity" if "Activity" in cls_raw or "extends AppCompatActivity" in txt or "extends Activity" in txt else ("fragment" if "Fragment" in cls_raw else "android"))

    fields, methods = parse_java(txt, cls_raw)

    ns = "app." + snake(cls)
    lines = []
    lines.append(f"// Rewritten from: {f.relative_to(repo)}")
    lines.append(f"// Java: {pkg}.{cls_raw}")
    lines.append(f"// Kind: {kind} | imports: {len(imports)} | android: {len(android_imports)}")
    lines.append(f"// Rewritten at: {datetime.datetime.utcnow().isoformat()}Z")
    lines.append("")
    lines.append(f"namespace {ns}")
    lines.append("")

    translated = 0
    todo = 0

    if fields:
        lines.append(f"pub struct {cls}State {{")
        for ft, fn in fields:
            bt = map_type(ft)
            default = "0" if bt=="i64" else "0.0" if bt=="f64" else "false" if bt=="bool" else '""' if bt=="str" else "none"
            lines.append(f"    {safe_id(fn)}: {bt} = {default},")
        lines.append("}")
        lines.append("")

    if kind in ("activity","fragment"):
        lines.append(f"// Android host: port lifecycle via blood-native / Expo module.")
        lines.append(f"// Java source preserved below for the port.")

    for rtype, name, params, body in methods:
        r_bt = map_type(rtype)
        p_strs = [f"{safe_id(pn)}: {map_type(pt)}" for pt, pn in params]
        sig = f"pub fn {safe_id(snake(name))}({', '.join(p_strs)})"
        if r_bt != "void":
            sig += f" -> {r_bt}"

        tr_body, ok = translate_simple_body(body, fields, cls_raw, params) if body else (None, False)
        if ok and tr_body:
            lines.append(sig + " {")
            lines.append(f"    {tr_body}")
            lines.append("}")
            translated += 1
        else:
            if r_bt == "void":
                lines.append(sig + " {")
                lines.append(f"    // TODO: port body of {name} (Java body preserved below)")
                lines.append("}")
            elif r_bt == "i64":
                lines.append(sig + " {\n    // TODO: port " + name + "\n    0\n}")
            elif r_bt == "f64":
                lines.append(sig + " {\n    // TODO: port " + name + "\n    0.0\n}")
            elif r_bt == "bool":
                lines.append(sig + " {\n    // TODO: port " + name + "\n    false\n}")
            elif r_bt == "str":
                lines.append(sig + ' {\n    // TODO: port ' + name + '\n    ""\n}')
            else:
                lines.append(sig + " {\n    // TODO: port " + name + "\n    none\n}")
            # preserve java body if short
            jb = " ".join(body.split())
            if jb:
                if len(jb) > 400: jb = jb[:400] + " ..."
                lines.append(f"// JAVA: {jb}")
            todo += 1
        lines.append("")

    if kind in ("activity","fragment") and "android." in " ".join(imports):
        lines.append("// --- Original Java imports (for port reference) ---")
        for imp in imports[:40]:
            lines.append(f"// import {imp}")

    out = blood_dir / f"{cls}.blood"
    out.write_text("\n".join(lines), encoding="utf-8")
    blood_count += 1

    status.append({
        "class": cls_raw, "package": pkg, "source": str(f.relative_to(repo)),
        "blood_stub": str(out.relative_to(repo)), "kind": kind,
        "imports": len(imports), "android_imports": len(android_imports),
        "fields": len(fields), "methods": len(methods),
        "translated": translated, "todo": todo,
        "rewritten": True, "ported": translated > 0 and todo == 0,
        "rewritten_at": datetime.datetime.utcnow().isoformat() + "Z",
    })

(blood_dir / "main.blood").write_text(
    'namespace app\n\npub fn main() {\n    println("Suki rewrite entry")\n}\n',
    encoding="utf-8"
)

status_path.write_text(json.dumps(status, indent=2), encoding="utf-8")

total_translated = sum(s["translated"] for s in status)
total_todo = sum(s["todo"] for s in status)
fully_done = sum(1 for s in status if s["ported"])

prog = [
    "# Suki Blood rewrite progress",
    "",
    f"Updated: {datetime.datetime.utcnow().isoformat()}Z",
    f"Classes rewritten: {len(status)}",
    f"Fully translated (0 todo): {fully_done}",
    f"Functions translated: {total_translated}",
    f"Functions still TODO: {total_todo}",
    "",
    "| Class | Kind | Fields | Methods | Translated | TODO | File |",
    "|---|---|---:|---:|---:|---:|---|",
]
for s in sorted(status, key=lambda x: (x["todo"], x["class"])):
    prog.append(f"| {s['class']} | {s['kind']} | {s['fields']} | {s['methods']} | {s['translated']} | {s['todo']} | {s['blood_stub']} |")
(rewrite / "PORT_PROGRESS.md").write_text("\n".join(prog), encoding="utf-8")

# MODULE_MAP refresh
mm = ["| Class | Package | Kind | Source | Blood |", "|---|---|---|---|---|"]
for s in sorted(status, key=lambda x: x["class"]):
    mm.append(f"| {s['class']} | {s['package']} | {s['kind']} | {s['source']} | {s['blood_stub']} |")
(rewrite / "MODULE_MAP.md").write_text("\n".join(mm), encoding="utf-8")

# .gitignore hygiene
gi = repo / ".gitignore"
g = gi.read_text(errors="ignore") if gi.exists() else ""
for line in ["deobf/","*.apk","rosal-out/","build-tools/"]:
    if line not in g.splitlines():
        g += ("" if not g or g.endswith("\n") else "\n") + line + "\n"
gi.write_text(g, encoding="utf-8")

print(f"cleanup: removed {removed_files} junk files, {removed_dirs} empty dirs")
print(f"rewrote {blood_count} app classes -> rewrite/blood/")
print(f"translated fn bodies: {total_translated}, todo fn bodies: {total_todo}, fully done: {fully_done}")
