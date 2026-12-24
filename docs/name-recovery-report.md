# Suki name recovery report

Repo: C:\Users\sennu1\Suki-Clean
APK: not found

## Counts
- kotlin_debug: 0
- kotlin_metadata: 0
- smali_source: 0
- synthetic: 312
- jni: 0
- manifest: 0
- resources: 0
- package_decls: 699
- imports: 6948
- rosal_matches: 0
- synthetic_mapping: 0

## Truth
Exact original names are unrecoverable without the build's mapping.txt. This report mines runtime-preserved leaks only. Treat every name as a candidate; curate mapping/final.tsv before applying renames.

## Outputs
- mapping/candidates.json
- mapping/candidates.tsv
- mapping/final.tsv
- mapping/synthetic-rename-map.txt (synthetic, not original)
- archive/p000/
- deobf/ (jadx/apktool/libs/rosal)
