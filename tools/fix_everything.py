import json, re, shutil, sys
from pathlib import Path

repo = Path(sys.argv[1]).resolve()
blood_dir = repo / "rewrite" / "blood"
bench_src = repo / "blood-bench" / "src"
gh = repo / ".github" / "workflows"

# ---------- 1. delete cramped garbage ----------
removed = []
for rel in [
    "recovered",
    "archive/support",
    "archive/p000",
    "archive/deps",
    "deobf",
    "build-tools",
    "rosal-out",
    "blood-bench/out",
]:
    p = repo / rel
    if p.exists():
        shutil.rmtree(p) if p.is_dir() else p.unlink()
        removed.append(rel)

# ---------- 2. .gitattributes: stop smali 100% ----------
ga = repo / ".gitattributes"
lines = [
    "* linguist-vendored=false",
    "archive/** linguist-vendored=true",
    "deobf/** linguist-vendored=true",
    "mapping/** linguist-documentation=true",
    "tools/** linguist-documentation=true",
    "*.blood linguist-language=Blood",
    "*.blood linguist-detectable=true",
]
ga.write_text("\n".join(lines) + "\n", encoding="utf-8")

# ---------- 3. fix self. -> s. in generated Blood ----------
def fix_blood(text, cls):
    if "self." not in text:
        return text
    text = text.replace("self.", "s.")
    def repl(m):
        name = m.group(1)
        params = m.group(2).strip()
        if name == "main":
            return m.group(0)
        if "s: " in params:
            return m.group(0)
        if params:
            return f"pub fn {name}(s: {cls}State, {params})"
        return f"pub fn {name}(s: {cls}State)"
    return re.sub(r"pub fn (\w+)\(([^)]*)\)", repl, text)

if blood_dir.exists():
    for f in blood_dir.glob("*.blood"):
        if f.name == "main.blood":
            continue
        txt = f.read_text(errors="ignore")
        fixed = fix_blood(txt, f.stem)
        if fixed != txt:
            f.write_text(fixed, encoding="utf-8")

# ---------- 4. valid Blood benchmark ----------
bench_src.mkdir(parents=True, exist_ok=True)
(bench_src / "main.blood").write_text(
'''namespace benchproj

fn fib(n: u64) -> u64 {
    if n < 2 { n } else { fib(n - 1) + fib(n - 2) }
}

pub fn main() needs { std.sys.Stdio } fails { std.sys.IoError } {
    let acc: u64 = 0
    let i: u64 = 0
    while i < 20 {
        acc = acc + fib(40)
        i += 1
    }
    std.sys.Stdio.write_out("${acc}\\n")?
}
''', encoding="utf-8")

# ---------- 5. workflow ----------
gh.mkdir(parents=True, exist_ok=True)
(gh / "suki-blood-apk-benchmark.yml").write_text(
'''name: Suki Blood APK + Java-vs-Blood Benchmark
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

      - name: Install Android SDK packages and NDK
        run: |
          sdkmanager --install "platforms;android-35" "build-tools;35.0.0" "ndk;27.1.12297006"
          echo "ANDROID_NDK_HOME=$ANDROID_SDK_ROOT/ndk/27.1.12297006" >> $GITHUB_ENV

      - name: Install Clang and LLD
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
          npx -y blood-native new suki-app
          cp -r blood-app/src/. suki-app/src/

      - name: Build APK
        working-directory: suki-app
        run: |
          npm install --no-audit --no-fund
          npx expo prebuild -p android --no-install
          cd android
          chmod +x gradlew
          ./gradlew assembleDebug --no-daemon

      - name: Locate APK
        run: find suki-app -name '*.apk' -print

      - uses: actions/upload-artifact@v4
        with:
          name: suki-blood-apk
          path: suki-app/**/*.apk
          if-no-files-found: error
          include-hidden-files: true

  benchmark:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4

      - uses: actions/setup-java@v4
        with:
          distribution: temurin
          java-version: '17'

      - name: Install Clang and LLD
        run: |
          sudo apt-get update
          sudo apt-get install -y clang lld

      - name: Install Blood
        run: |
          curl -fsSLO https://github.com/anomalyco/blood/raw/HEAD/tools/install/install.sh
          sh install.sh
          echo "$HOME/.blood/bin" >> $GITHUB_PATH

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
          cp src/main.blood benchproj/main.blood
          cd benchproj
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

# ---------- 6. report ----------
(repo / "docs" / "cleanup-and-ci-fix.md").write_text(
    "# Cleanup + CI fix\n\n"
    + "Removed:\n" + "\n".join(f"- {r}" for r in removed) + "\n\n"
    + "Added `.gitattributes` to exclude archive/mapping from Linguist stats and count `.blood` as Blood.\n"
    + "Workflow now installs Android SDK + NDK + Clang/LLD, uses `if-no-files-found: error`, and prints APK locations.\n"
    + "Generated Blood stubs now use `s: ClassState` instead of invalid `self.`.\n"
    + "Benchmark Blood uses valid `while` + `std.sys.Stdio.write_out` syntax.\n",
    encoding="utf-8"
)
print("removed:", ", ".join(removed) if removed else "(nothing)")
print("gitattributes:", ga)
print("workflow:", gh / "suki-blood-apk-benchmark.yml")
