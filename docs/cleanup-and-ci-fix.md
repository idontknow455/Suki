# Cleanup + CI fix

Removed:
- archive/support
- archive/p000
- archive/deps

Added `.gitattributes` to exclude archive/mapping from Linguist stats and count `.blood` as Blood.
Workflow now installs Android SDK + NDK + Clang/LLD, uses `if-no-files-found: error`, and prints APK locations.
Generated Blood stubs now use `s: ClassState` instead of invalid `self.`.
Benchmark Blood uses valid `while` + `std.sys.Stdio.write_out` syntax.
