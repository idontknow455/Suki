# Suki — Blood Native Rewrite

Owner: **idontknow455** (`com.tsuki.mai` / Suki)

This folder contains the editable, extensible **Blood** rewrite of Suki.

## Structure
- `src/main.blood` — main entry point
- `src/suki/` — full editable Blood port of all Suki app modules (`core`, `scripts`, `ui`, `playback`, `export`, `tools`, `auth`, `style`, `roto`, `clipboard`, `compat`, `security`, `loader`)
- `src/platform/` — editable platform & native bindings (Android, GPU/Vulkan, storage, VoxNexus AI translation hook)
- `src/suki/extensions.blood` — template for adding new features
- `tests/` — Blood test suite
- `.github/workflows/suki-blood.yml` — separate CI workflow to build/test Blood rewrite

## Add New Features
1. Create a new `.blood` file under `src/suki/<feature>/`.
2. Use `pub struct` and `pub fn` so it can be imported anywhere.
3. Register it in `src/main.blood` or `src/suki/extensions.blood`.
4. Push — the `Suki Blood Build` workflow runs `blood test` and builds automatically.
