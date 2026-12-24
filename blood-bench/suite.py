import subprocess, statistics, pathlib
root = pathlib.Path(__file__).parent
def run(cmd):
    res = {}
    for line in subprocess.check_output(cmd, text=True).split("\n"):
        if line:
            name, ns, check = line.split()
            res.setdefault(name, []).append((int(ns) / 1e6, check))
    return res
j = run(["java", "-cp", str(root / "out"), "Suite"])
b = run([str(root / "out" / "suite")])
rows, bad = ["| Test | Java ms | Blood ms | Java/Blood | Same result |", "|---|--:|--:|--:|---|"], False
for n in j:
    jm, bm = (statistics.median(t for t, _ in r[n]) for r in (j, b))
    same = {c for _, c in j[n]} == {c for _, c in b[n]}
    bad |= not same
    rows.append(f"| {n} | {jm:.2f} | {bm:.2f} | {jm / bm:.2f}x | {'yes' if same else 'NO'} |")
report = "Median of 5 in-process rounds, Linux runner (not a phone). Java includes JIT warm-up.\n\n" + "\n".join(rows) + "\n"
(root / "suite.md").write_text(report)
print(report)
raise SystemExit(bad)
