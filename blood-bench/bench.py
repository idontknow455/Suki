import subprocess, time, json, platform, statistics

N = 7
java_cmd = ["java", "-cp", "blood-bench/out", "JavaBench"]
blood_cmd = ["./blood-bench/out/blood_bench"]

def run(cmd):
    t0 = time.perf_counter()
    r = subprocess.run(cmd, capture_output=True, text=True, check=True)
    return time.perf_counter() - t0, r.stdout.strip()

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
Workload: 20 x recursive fib(40) per process
Runs: {N} interleaved
Checksum: {jout} (both)

| Implementation | Median seconds | Best seconds |
|---|---:|---:|
| Java (JVM) | {jmed:.4f} | {min(jt):.4f} |
| Blood native | {bmed:.4f} | {min(bt):.4f} |

Speedup (Java / Blood): {jmed / bmed:.2f}x
"""
open("blood-bench/benchmark.md", "w").write(report)
json.dump({
    "java_median": jmed, "blood_median": bmed,
    "speedup": jmed / bmed,
    "java_runs": jt, "blood_runs": bt,
    "checksum": jout
}, open("blood-bench/benchmark.json", "w"), indent=2)
print(report)
