import json, re, shutil, sys
from pathlib import Path

repo = Path(sys.argv[1]).resolve()
bench = repo / "blood-bench"
src = bench / "src"
docs = repo / "docs"
src.mkdir(parents=True, exist_ok=True)
docs.mkdir(parents=True, exist_ok=True)

# 1. remove cramped / invalid dirs and files
for rel in ["blood", "deobf", "archive", "rosal-out", "build-tools",
            "blood-bench/out", "blood-bench/benchproj"]:
    p = repo / rel
    if p.exists():
        shutil.rmtree(p) if p.is_dir() else p.unlink()

for rel in ["rewrite/blood/main.blood"]:
    p = repo / rel
    if p.exists():
        p.unlink()

# 2. strip UTF-8 BOM from every text file
text_exts = {".java", ".py", ".blood", ".yml", ".yaml", ".md", ".json",
             ".txt", ".gitattributes", ".gitignore", ".ps1", ".xml"}
stripped = 0
for p in repo.rglob("*"):
    if ".git" in p.parts or not p.is_file():
        continue
    if p.suffix.lower() not in text_exts and p.name not in (".gitattributes", ".gitignore"):
        continue
    data = p.read_bytes()
    if data.startswith(b"\xef\xbb\xbf"):
        p.write_bytes(data[3:])
        stripped += 1

# 3. Java benchmark, no BOM
(bench / "JavaBench.java").write_text(
'''public class JavaBench {
    static long fib(long n) {
        return n < 2 ? n : fib(n - 1) + fib(n - 2);
    }
    static long run(int n) {
        return n == 0 ? fib(40) : fib(40) + run(n - 1);
    }
    public static void main(String[] args) {
        System.out.println(run(4));
    }
}
''', encoding="utf-8")

# 4. Blood benchmark: no while, no BOM
(src / "main.blood").write_text(
'''namespace benchproj

fn fib(n: u64) -> u64 {
    if n < 2 { n } else { fib(n - 1) + fib(n - 2) }
}

fn run(n: u64) -> u64 {
    if n == 0 { fib(40) } else { fib(40) + run(n - 1) }
}

pub fn main() needs { std.sys.Stdio } fails { std.sys.IoError } {
    let acc: u64 = run(4)
    std.sys.Stdio.write_out("${acc}\\n")?
}
''', encoding="utf-8")

# 5. benchmark runner
(bench / "bench.py").write_text(
'''import subprocess, time, json, platform, statistics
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
''', encoding="utf-8")

# 6. .gitattributes: stop smali 100%, exclude docs/tools from language stats
(repo / ".gitattributes").write_text(
'''*.smali linguist-vendored=true
*.smali linguist-detectable=false
archive/** linguist-vendored=true
deobf/** linguist-vendored=true
mapping/** linguist-documentation=true
tools/** linguist-documentation=true
docs/** linguist-documentation=true
*.blood linguist-language=Blood
*.blood linguist-detectable=true
''', encoding="utf-8")

# 7. workflow
gh = repo / ".github" / "workflows"
gh.mkdir(parents=True, exist_ok=True)
(gh / "suki-blood-apk-benchmark.yml").write_text(
'''name: Suki Blood Native APK + Java-vs-Blood Benchmark
on:
  workflow_dispatch:
  push:
    branches: [main]
    paths:
      - 'blood-app/**'
      - 'blood-bench/**'
      - '.github/workflows/suki-blood-apk-benchmark.yml'

jobs:
  build-apk:
    runs-on: ubuntu-latest
    env:
      CI: true
      EXPO_NO_TELEMETRY: 1
    steps:
      - uses: actions/checkout@v4

      - uses: actions/setup-node@v4
        with:
          node-version: '22.13'

      - uses: actions/setup-java@v4
        with:
          distribution: temurin
          java-version: '17'

      - uses: android-actions/setup-android@v3
        with:
          packages: 'platform-tools'

      - name: Install Android SDK + NDK
        run: |
          sdkmanager --install "platforms;android-35" "build-tools;35.0.0" "ndk;27.1.12297006"
          echo "ANDROID_NDK_HOME=$ANDROID_SDK_ROOT/ndk/27.1.12297006" >> $GITHUB_ENV

      - name: Install Clang + LLD
        run: |
          sudo apt-get update
          sudo apt-get install -y clang lld

      - name: Install Blood
        run: |
          curl -fsSLO https://github.com/anomalyco/blood/raw/HEAD/tools/install/install.sh
          sh install.sh
          echo "$HOME/.blood/bin" >> $GITHUB_PATH

      - name: Scaffold Blood Native app
        run: |
          export PATH="$HOME/.blood/bin:$PATH"
          npx -y blood-native doctor || true
          npx -y blood-native new suki-app
          cp -r blood-app/src/. suki-app/src/

      - name: Build APK
        working-directory: suki-app
        run: |
          set -euxo pipefail
          npm install --no-audit --no-fund
          npx expo prebuild -p android --no-install
          cd android
          chmod +x gradlew
          ./gradlew assembleDebug --no-daemon --stacktrace

      - name: Stage APK
        run: |
          set -euxo pipefail
          mkdir -p dist
          APK=$(find suki-app -name '*.apk' | head -n 1)
          test -n "$APK"
          cp "$APK" dist/suki-blood-native.apk
          ls -l dist

      - uses: actions/upload-artifact@v4
        with:
          name: suki-blood-native-apk
          path: dist/suki-blood-native.apk
          if-no-files-found: error

  benchmark:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4

      - uses: actions/setup-java@v4
        with:
          distribution: temurin
          java-version: '17'

      - name: Install Clang + LLD
        run: |
          sudo apt-get update
          sudo apt-get install -y clang lld

      - name: Install Blood
        run: |
          curl -fsSLO https://github.com/anomalyco/blood/raw/HEAD/tools/install/install.sh
          sh install.sh
          echo "$HOME/.blood/bin" >> $GITHUB_PATH
          export PATH="$HOME/.blood/bin:$PATH"
          blood --version || true

      - name: Compile Java benchmark
        run: |
          mkdir -p blood-bench/out
          javac -d blood-bench/out blood-bench/JavaBench.java

      - name: Build Blood benchmark
        run: |
          export PATH="$HOME/.blood/bin:$PATH"
          mkdir -p blood-bench/out
          cd blood-bench
          rm -rf benchproj
          blood new benchproj
          if [ -f benchproj/src/main.blood ]; then
            cp src/main.blood benchproj/src/main.blood
          else
            cp src/main.blood benchproj/main.blood
          fi
          cd benchproj
          blood check
          blood build benchproj.main -o ../out/blood_bench

      - name: Run both and write report
        run: python3 blood-bench/bench.py

      - uses: actions/upload-artifact@v4
        with:
          name: suki-benchmark-report
          path: |
            blood-bench/benchmark.md
            blood-bench/benchmark.json
          if-no-files-found: error
''', encoding="utf-8")

# 8. docs: APK truth + obfuscation scan
obf = []
for p in (repo / "src").rglob("*.java") if (repo / "src").exists() else []:
    if re.search(r"(Suki_[0-9a-f]{6}|^Support_|^p\\d{3})", p.stem):
        obf.append(str(p.relative_to(repo)))

(docs / "APK-HOST.md").write_text(
'''# What the APK actually is

The `suki-blood-native-apk` artifact is built with blood-native, which uses
Expo / React Native's Fabric renderer as the Android host.

- Blood logic and view trees compile to machine code in release builds.
- The APK still contains React Native, Expo and the JS runtime; it is not a
  zero-Java pure Blood APK.
- A pure Blood APK needs the official `ui.android` NativeActivity lane
  (`android:hasCode="false"`, C23 host, Android NDK).
''', encoding="utf-8")

(docs / "fix-status.md").write_text(
f'''# Fix status

- BOM stripped from {stripped} files.
- JavaBench and Blood benchmark rewritten without BOM.
- Blood benchmark uses recursive `run(4)` instead of unsupported `while`.
- `.gitattributes` excludes `*.smali` from language stats.
- `blood/` invalid pseudo-Blood removed.
- Leftover obfuscated-looking app files: {len(obf)}
''' + ("\\n" + "\\n".join(obf) if obf else "") + "\\n", encoding="utf-8")

print(f"BOM stripped: {stripped}")
print(f"Obfuscated-looking app files: {len(obf)}")
for x in obf:
    print("  ", x)