import subprocess, time, json, platform, statistics
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
N = 5
java_cmd = ["java", "-cp", str(ROOT / "blood-bench" / "out"), "JavaBench"]
blood_cmd = [str(ROOT / "blood-bench" / "out" / "blood_bench")]

def run(cmd):
    t0 = time.perf_counter()
    r = subprocess.run(cmd, capture_output=True, text=True, check=True)
    return time.perf_counter() - t0, r.stdout.strip()

# warm up both once; measured runs are interleaved
run(java_cmd)
run(blood_cmd)

jt, bt = [], []
jout = bout = None
for _ in range(N):
    dt, jout = run(java_cmd); jt.append(dt)
    dt, bout = run(blood_cmd); bt.append(dt)

if jout != bout:
    raise SystemExit(f"checksum mismatch: java={jout} blood={bout}")

jmed = statistics.median(jt)
bmed = statistics.median(bt)
report = f"""# Suki Java vs Blood benchmark
Runner: {platform.platform()}
Workload: 5 x recursive fib(40) per process (checksum {jout})
Runs: {N} interleaved, after one warm-up each
Note: process wall time; includes JVM startup and Blood binary startup.

| Implementation | Median seconds | Best seconds |
|---|---:|---:|
| Java (JVM) | {jmed:.4f} | {min(jt):.4f} |
| Blood native | {bmed:.4f} | {min(bt):.4f} |

Speedup (Java / Blood): {jmed / bmed:.2f}x
"""
(ROOT / "blood-bench" / "benchmark.md").write_text(report, encoding="utf-8")
(ROOT / "blood-bench" / "benchmark.json").write_text(json.dumps({
    "java_median": jmed, "blood_median": bmed,
    "speedup": jmed / bmed, "java_runs": jt, "blood_runs": bt,
    "checksum": jout, "runs": N
}, indent=2), encoding="utf-8")
print(report)
