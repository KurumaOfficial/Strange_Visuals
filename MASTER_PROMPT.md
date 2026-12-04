# STRANGE VISUALS — MASTER BUILD PROMPT

**Target:** Minecraft `1.21.11` · Fabric · Java 21 · Mojang mappings
**Repository:** `Kuruma-Visuals`
**Document status:** normative build contract
**Supersedes:** every previous architecture note, parity claim, scaffold policy and “done” status

---

## Handoff statement — read before anything else

> **Дословно, как сказал владелец проекта:**
>
> «SOUP это референс из которого берется первый стиль главного меню, худа, ассеты, и первая база функций, а holo recode это незаконченый рекод на той же 1.21.4 а мы уже на 1.21.11 + нужно идеальное качество кода и оптимизация»

**English normative interpretation — this is the law:**

- **SOUP is the reference source** for the **first GUI/main-menu style**, the **first HUD style**,
  the **assets**, and the **initial base feature set**. It is the visual/functional source of truth
  for the default experience, not the architecture to copy.
- **Holo RECODE is an unfinished recode of the same 1.21.4 generation.** It is an architectural and
  behavioural reference, **not** a finished product, **not** a codebase to port line-by-line, and
  **not** the target version.
- **Strange Visuals targets Minecraft `1.21.11`** with a new, clean, modular architecture.
- **Code quality and optimisation must be ideal:** no crutches, no stubs, no dead code, no per-frame
  allocations, no visual simplification, no invented parity claims.

**По-русски, без двусмысленности:**

- SOUP — референс первого стиля GUI-меню, первого HUD-стиля, ассетов и базового набора функций.
- Holo RECODE — незаконченный рекод той же генерации 1.21.4; он не является готовым продуктом и не
  является целевой версией.
- Strange Visuals строится на **1.21.11** с новой чистой модульной архитектурой, идеальным качеством кода и
  оптимизацией.

**Reference hierarchy:** SOUP wins for the default first style/assets/base features; Holo RECODE wins
for the unfinished style/HUD/main-menu architecture lessons; this document wins for the new
architecture, module law, contracts, phases and acceptance. When SOUP and Holo conflict, SOUP wins
for default visuals and defaults; Holo wins for architecture history only. Strange Visuals `1.21.11` is the
target in all cases.

**Repository, branches, full document list and reading order:** see **§0.0** below. Do not start
coding until the §0.0.9 access checklist is complete.

---

## 0.0 Repository, branches and required reading

This section is the reading contract. Do not start writing project code until every item in §0.0.9
is checked. Phase 0 scaffolding begins only after the references are confirmed.

### 0.0.1 Repository

| Item | Value |
|---|---|
| Remote | `https://github.com/KurumaOfficial/Kuruma-Visuals.git` |
| Local path on the owner’s machine | `C:\Users\gameg\Desktop\WeTTeA_Projects\Kuruma_Visuals` |
| Root mod id | `kuruma` |
| Target | Minecraft `1.21.11`, Fabric, Java 21, Mojang mappings |

Branches:

| Ref | Commit | Role |
|---|---|---|
| `main` | this document’s commit; run `git log -1` | Clean bootstrap: this prompt, README, byte audit, audit CSVs. **The only branch you modify and push.** |
| `origin/limbo` | `90244af` | Previous 1.21.11 implementation. Behavioural reference: 49 features, 448 runtime settings, Theme 1, 17 HUD renderers, config, debug API, tests, goldens. Read-only. |
| `origin/legacy` | `aa3217d` | Holo RECODE 1.21.4. Unfinished recode: architecture/style/HUD/main-menu lessons. Read-only. |

Clone or refresh:

```bash
git clone https://github.com/KurumaOfficial/Kuruma-Visuals.git
cd Kuruma-Visuals
git fetch --all --tags
git switch main
```

The clean `main` intentionally has no Gradle wrapper yet; Phase 0 creates it with Gradle 9.8.1.

Never checkout, modify, rebase or force-push `origin/limbo` or `origin/legacy`. Read them with
`git show <ref>:<path>`, `git archive`, or a separate worktree.

### 0.0.2 Required reading — this repository (`main`)

Read in this order:

1. `MASTER_PROMPT.md` — this file, **all sections and appendices A–D**. It is the law.
2. `README.md` — project status, branch map, reference hierarchy.
3. `Docs/000__LEGACY_VS_CURRENT_BYTE_AUDIT.md` — what is actually shared, what is missing.
4. `Docs/audit/summary.json` — machine-readable totals.
5. `Docs/audit/exact_byte_matches.csv` — 117 byte-identical pairs; all binary assets.
6. `Docs/audit/module_summary.csv` — legacy 16 modules vs current 8 modules.
7. `Docs/audit/class_simple_names.csv` — 68 shared simple names, 267 legacy-only, 599 main-only.
8. `Docs/audit/docs_comparison.csv` — 15 legacy docs vs 18 current docs, 0 byte-identical.
9. `Docs/audit/inventory_legacy.csv` and `inventory_main.csv` — full file inventories/hashes.
10. `Docs/audit/classes_only_legacy.csv` and `classes_only_main.csv` — class-level gaps.
11. `Docs/audit/extension_summary.csv`, `same_path_comparison.csv`, `feature_classes_legacy.csv`,
    `feature_classes_main.csv`, `top_level.csv`, `classes_common.csv` — supporting evidence.

### 0.0.3 Required reading — previous 1.21.11 implementation (`origin/limbo` @ `90244af`)

Read these before Phase 1 and again before the phase that touches the subsystem:

| Document | Read before | Why |
|---|---|---|
| `Docs/README.md` | Phase 0 | Repository entry point. |
| `Docs/000__PROJECT_CONSTITUTION.md` | Phase 0 | Project rules, quality constraints, non-negotiables. |
| `Docs/001__ARCHITECTURE.md` | Phase 0/3 | Current module graph, lifecycle, service layout, known gaps. |
| `Docs/002__VISUAL_PARITY.md` | Phase 4/5 | Golden protocol, diff rules, resolution/scale/language matrix. |
| `Docs/003__RENDER_STACK.md` | Phase 2 | Pipelines, shaders, batching, font stack, performance intent. |
| `Docs/004__STYLE_AND_MENU_GAP_AUDIT.md` | Phase 0/6 | Exact missing style/HUD/main-menu layer; phased plan. |
| `Docs/005__DEBUG_API.md` | Phase 8 | HTTP API, token, commands, MCP, screenshots, frame log. |
| `Docs/AGENT_PROMPT.md` | Phase 0 | How the previous agent was instructed; useful context. |
| `Docs/ASSET_INVENTORY.md` | Phase 2/5 | Fonts, textures, sounds, shaders, provenance, normalisation. |
| `Docs/PARITY_CONSTANTS.md` | Phase 5/6 | 2,346-line constant ledger; Theme 1/HUD exact numbers. Read the relevant sections fully before Theme 1/HUD Theme 1. |
| `Docs/PARITY_MATRIX.md` | Phase 4/9 | 50-feature status matrix and INFRA items. |
| `Docs/SHADER_INVENTORY.md` | Phase 2 | Soup shader inventory and Strange Visuals consolidation (K1/K2/K3/K5/K6/K7). |
| `Docs/SESSION_BOOTSTRAP_PROMPT.md` | Phase 0 | Previous bootstrap prompt; context only. |
| `Docs/ADR/0001-platform-and-toolchain.md` | Phase 0 | MC 1.21.11, Loader, Loom, Gradle, Java 21, Mojang mappings. |
| `Docs/ADR/0002-render-pipeline-registration.md` | Phase 2 | Pipeline registration, GUI bridge, SDF pipeline. |
| `Docs/ADR/0003-build-variants-and-performance-budget.md` | Phase 0/8 | Release vs debug, performance budget, debug exclusion. |
| `Docs/ADR/0004-multiselect-setting.md` | Phase 1 | Multi-select setting type and JSON shape. |
| `Docs/ADR/0005-vanilla-hud-suppression.md` | Phase 3/4 | Vanilla HUD bitmask and mixins. |

Source to read as behavioural reference:

```text
origin/limbo:modules/api
origin/limbo:modules/render
origin/limbo:modules/core
origin/limbo:modules/hooks
origin/limbo:modules/features-client
origin/limbo:modules/features-hud
origin/limbo:modules/themes-gui
origin/limbo:modules/devtools
origin/limbo:tools/
origin/limbo:tests/golden/
```

Do not copy its module boundaries or its style/menu gaps. Reuse feature behaviour, Theme 1
behaviour, HUD renderer behaviour, assets and goldens.

### 0.0.4 Required reading — legacy Holo RECODE (`origin/legacy` @ `aa3217d`)

Read all 15 documents. They are the architecture/sterility history and the original style analysis.
**Do not re-read them blindly in every session:** the verified digest is
`Docs/HOLO_RECODE/` and it is the required entry point.

| Group | Documents | Read before |
|---|---|---|
| **Adapted digest (start here)** | `Docs/HOLO_RECODE/README.md`, `001__ARCHITECTURE_LAWS.md`, `002__AUDIT_METHOD.md`, `003__REFERENCE_FIXES.md`, `004__GUI_HUD_REFERENCE.md`, `005__FEATURE_TRANSFER_MAP.md`, `006__ORIGINAL_FILE_INVENTORY.md`, `REVIEW.md` | Phase 0; re-open before architecture, audit, GUI/HUD and each feature port |
| Entry/rules | `Docs/README.md`, `Docs/PROMPT_GUIDE.md`, `Docs/FILE_CHECKLIST.md` | Phase 0 |
| Style/HUD analysis | `Docs/ORIGINAL_GUI_HUD_STYLE_ANALYSIS.md` | Phase 5/6 |
| Architecture fixes | `Docs/Fix/000__ARCH_AUDIT_PROGRESS.md`, `Fix/001__RESOURCE_LOADING_FIX.md`, `Fix/002__MODULAR_ARCHITECTURE_FIX.md`, `Fix/003__DEV_GUI_OPTIONAL_MODULE_FIX.md`, `Fix/004__GUI_INPUT_COORDS_FIX.md` | Phase 0/2/3 |
| Recode plans | `Docs/Recode_Progres/001__GUI_THEME_1_RECODE_PLAN.md`, `002__FEATURE_TRANSFER_REGISTRY.md`, `002__SHADER_REGISTRATION_PLAN.md` | Phase 4/5/6 |
| Sterility | `Docs/000__STERILITY_AUDIT_BRIEF.md`, `002__CODE_STERILITY_AUDIT.md`, `003__SESSION_CODE_STERILITY_AUDIT_2026-03-08.md` | Phase 0 and continuously |

**Hierarchy for legacy Holo material:** owner → Strange Visuals code/tests → SOUP → this document → Holo
docs. Holo `DONE`, `BLOCKED`, counters, module inventories and hex values are **not** statuses or
constants for Strange Visuals. Known errors are listed in `Docs/HOLO_RECODE/REVIEW.md`; Theme 1/HUD numbers
must come from `Docs/HOLO_RECODE/004__GUI_HUD_REFERENCE.md` and SOUP `file:line`, never from the raw
Holo tables.

Source to read as architecture reference:

```text
origin/legacy:src/modules/holo_api
origin/legacy:src/modules/holo_core
origin/legacy:src/modules/holo_rendering
origin/legacy:src/modules/holo_hooks
origin/legacy:src/modules/holo_features_part_1..4
origin/legacy:src/modules/holo_gui_theme_1
origin/legacy:src/modules/holo_hud_theme_1
origin/legacy:src/modules/holo_mainmenu
```

`holo_gui_theme_2/3` and `holo_hud_theme_2/3` are empty stubs; read them only to confirm what not to
copy. Do not recreate empty themes.

### 0.0.5 Required reading — genuine Soup (`_soup_ref`)

Path:

```text
C:\Users\gameg\Desktop\WeTTeA_Projects\_soup_ref\soup-visuals-beta-3.0.0-master
```

Read:

- `src/main/java/padej/soup/implement/menu/MenuScreen.java` and its components — the first GUI style.
- `src/main/java/padej/soup/implement/features/modules/hud/*` — the first HUD style and feature base.
- `src/main/java/padej/soup/api/feature/module/setting/*` — setting types/defaults.
- `src/main/resources/assets/**` — textures, sounds, shaders, language.
- `build.gradle`, `gradle.properties` — Soup’s original toolchain for comparison only.

SOUP is the visual/functional source for the first style, HUD, assets and base feature set. It is
not the new architecture and not the target Minecraft version.

### 0.0.6 Goldens and constant ledger

| Artifact | Path | Use |
|---|---|---|
| Soup goldens | `origin/limbo:tests/golden/soup-1.21.4/` | Reference captures for Theme 1/HUD Theme 1. |
| Strange Visuals goldens | `origin/limbo:tests/golden/kuruma-1.21.11/` | Previous candidate captures; re-capture on the new build. |
| Diff evidence | `origin/limbo:tests/diff/` (if present) | Previous diffs; not authoritative for the new build. |
| Constant ledger | `origin/limbo:Docs/PARITY_CONSTANTS.md` | Full Theme 1/HUD constants; read the relevant sections fully. |
| Asset inventory | `origin/limbo:Docs/ASSET_INVENTORY.md` | Provenance and normalisation rules. |

If `tests/golden/` is not checked out, create a read-only worktree or use
`git archive origin/limbo tests/golden | tar -x`. Do not run the old build to regenerate goldens.

### 0.0.7 Reading order by phase

| Phase | Must read before coding |
|---|---|
| Phase 0 | This section; `README`; byte audit; `limbo:Docs/000`, `001`, `004`, `AGENT_PROMPT`; `legacy:Docs/README`, `PROMPT_GUIDE`, `FILE_CHECKLIST`, `Fix/000`, `Fix/002`, sterility audits; ADR-0001/0003. |
| Phase 1 | This document §6–7; `limbo:Docs/000`, `001`; ADR-0004; `legacy:PROMPT_GUIDE`; settings/config sections. |
| Phase 2 | This document §8; `limbo:Docs/003`, `ASSET_INVENTORY`, `SHADER_INVENTORY`; ADR-0002; Soup shaders/assets. |
| Phase 3 | This document §5; `limbo:Docs/001`, `004`; `legacy:Fix/000`, `Fix/003`; ADR-0005. |
| Phase 4 | Appendix A; `limbo:Docs/PARITY_MATRIX`, feature source; `legacy:002__FEATURE_TRANSFER_REGISTRY`; `legacy:FILE_CHECKLIST`. |
| Phase 5 | This document §10 and Appendix B; `limbo:Docs/PARITY_CONSTANTS`, `002__VISUAL_PARITY`; `legacy:001__GUI_THEME_1_RECODE_PLAN`, `ORIGINAL_GUI_HUD_STYLE_ANALYSIS`; Soup `MenuScreen`; Soup goldens. |
| Phase 6 | This document §11–13; `limbo:Docs/004`; `legacy:ORIGINAL_GUI_HUD_STYLE_ANALYSIS`; `limbo` Theme 1/HUD source; Soup HUD modules. |
| Phase 7 | This document §14; `legacy:holo_mainmenu` source; `legacy:Fix/001`, `Fix/004`; `limbo:Docs/005`. |
| Phase 8 | This document §17, §19–20; `limbo:Docs/005`; ADR-0003; full golden/perf protocol. |
| Phase 9 | This document §24; every evidence index; `PARITY_MATRIX`; `ASSET_INVENTORY`. |

### 0.0.8 How to read the references

- Read the document, not just the headings. The legacy docs contain the exact failure modes the new
  architecture must avoid.
- Use `git show origin/limbo:<path>` or a separate worktree. Never modify the reference branches.
- The master prompt is the law. If a reference document contradicts it, report the contradiction and
  follow the master prompt unless the contradiction is a factual error in the prompt; in that case,
  stop and report it.
- `PARITY_CONSTANTS.md` and `FEATURE_TRANSFER_REGISTRY.md` are large. Read the sections relevant to the
  phase in full before implementing that phase. Do not skim the numbers.
- `FEATURE_TRANSFER_REGISTRY.md` is a legacy port plan. Where it conflicts with Appendix A or the
  `limbo` source, Appendix A/source wins (see Appendix D).
- Never infer a texture path, shader key, default value or enum option from a class name. Read the
  actual resource/source.

### 0.0.9 Access checklist — confirm before Phase 0

- [ ] `git remote -v` shows `https://github.com/KurumaOfficial/Kuruma-Visuals.git`.
- [ ] `origin/main`, `origin/limbo`, `origin/legacy` are fetchable.
- [ ] `origin/limbo` resolves to `90244af`.
- [ ] `origin/legacy` resolves to `aa3217d`.
- [ ] `origin/limbo:Docs/` and `origin/legacy:Docs/` are readable.
- [ ] `origin/limbo:tests/golden/` is available.
- [ ] `C:\Users\gameg\Desktop\WeTTeA_Projects\_soup_ref\soup-visuals-beta-3.0.0-master` is available.
- [ ] Java 21 installed; Gradle 9.8.1 distribution available to generate the wrapper; Fabric/Maven
      network access.
- [ ] Secondary monitor and sound-off test setup are available.
- [ ] The debug token can be read from `latest.log`.

If any item is missing, stop and report exactly which one. Do not start coding with a partial
reference set.

---

## 0.1 How to use this document

You are the implementer. The repository `main` is intentionally empty except for this prompt, the
audit, and a short README. Build the project from scratch, in the phase order defined in §23, and
prove every phase with the evidence defined in §20 and §21.

Rules for reading:

- `MUST`, `SHALL`, `REQUIRED`, `NEVER`, `FORBIDDEN` are hard requirements.
- `SHOULD` is a strong default; deviate only with a written ADR in `Docs/ADR/`.
- Every number, identifier, default and path in this document is normative.
- If a required reference is missing or contradictory, **stop and report the exact conflict**. Never
  invent a constant, a default, a texture name or a visual behaviour to “keep going”.
- Do not copy legacy code line-by-line. Use the reference branches for behaviour and assets; use this
  document for architecture and contracts.
- Do not leave a registered feature, theme, screen or module as a stub. An honest absence is allowed;
  a fake implementation is not.
- Read the appendices before writing the corresponding subsystem. They contain the exact settings,
  Theme 1 constants and HUD renderer constants.

The build is done only when §24 passes in full. A green `gradlew build` is necessary but not
sufficient.

---

## 1. Mission and definition of done

Build **Strange Visuals**, a modular Fabric client for Minecraft `1.21.11`, that:

1. Reproduces the **first/default Soup Visuals 3.0.0-beta experience** at pixel level: the first
   GUI/main-menu style, the first HUD style, fonts, colours, spacing, animations, tooltips, particles
   and overlays. SOUP is the visual/functional reference and the source of the base feature set; it
   is not a codebase to copy.
2. Restores the **switchable style subsystem** that the legacy Holo recode had and the current
   1.21.11 tree lost:
   - a GUI theme registry and a HUD theme registry;
   - active/default theme selection with persistence;
   - a real `StyleSwitcher` with GUI Style and HUD Style settings;
   - two complete GUI themes and two complete HUD themes, with runtime switching;
   - no empty theme modules and no “selectable” theme that renders nothing.
3. Restores a **custom main menu** and **custom loading screens**, with a persisted enable toggle and
   a vanilla fallback.
4. Ships **50 features / 450 runtime settings**:
   - 49 genuine Soup features (28 client-side feature classes + 21 HUD-side feature classes);
   - 1 Strange Visuals extension, `StyleSwitcher`, with 2 dynamic-select settings;
   - all defaults, ranges, option lists and behaviours exactly as Appendix A.
5. Keeps the **feature layer** that already exists in `origin/limbo` as behavioural reference and
   reuses the 71 byte-identical assets identified in `Docs/000__LEGACY_VS_CURRENT_BYTE_AUDIT.md`.
6. Is **maximally optimised for the hardware** without any visual simplification: zero hot-path
   allocations, one draw per pipeline/scissor/texture where possible, no debug code in release,
   measured frame-time evidence only.
7. Has **no visual-quality loss versus Soup** on the default theme. The required tolerance for mod
   pixels is **0**: RGB difference `0`, alpha difference `0`, geometry exact, font raster exact,
   animation timing exact. “Close enough” is a failure.

Definition of done, in one sentence:

> A clean release build, launched on a clean 1.21.11 Fabric client, shows the Soup-default GUI and HUD
> at pixel parity, can switch between two complete GUI themes and two complete HUD themes, opens the
> custom main menu, persists every choice across restart, exposes all 50 features with all 450
> settings, passes the static and runtime gates, and produces frame-time evidence with no regression.

---

## 2. Reference sources and branch map

The repository contains three historical references. They are not equal.

| Reference | Location | What it is | How to use it |
|---|---|---|---|
| **Current 1.21.11 implementation** | `origin/limbo` @ `90244af` | 477 `src/main` Java files / 53,852 lines; 49 features; 448 runtime settings; Theme 1; 17 HUD renderers; config; debug API; tests and goldens | Behavioural reference for the feature layer, Theme 1, HUD renderers, config and debug harness. Reuse logic and assets, not the module boundaries or the old style/menu gaps. |
| **Legacy Holo RECODE 1.21.4** | `origin/legacy` @ `aa3217d` | 16 modules; 346 Java files / 62,942 lines; theme/HUD/main-menu APIs; 15 docs | **Unfinished recode of the same 1.21.4 generation.** Architectural/behavioural reference for style registry, HUD theme fallback and main-menu lessons; not a finished product and not the target version. Do not copy Yarn/1.21.4 code. |
| **Genuine Soup 3.0.0-beta** | `C:\Users\gameg\Desktop\WeTTeA_Projects\_soup_ref\soup-visuals-beta-3.0.0-master` | Original Soup source and assets | **Reference for the first GUI/main-menu style, the first HUD style, the assets and the initial base feature set.** Authoritative for default visuals, `MenuScreen`, HUD modules, setting defaults, textures and sounds. |

**Do not confuse the three roles:**

- **SOUP** = the first/default style, HUD, assets and base feature set. It is the source of the
  default experience and the visual authority. It is not the architecture and not the target version.
- **Holo RECODE** = an unfinished recode on the same 1.21.4 generation. It is useful for architecture
  history — style registry, HUD fallback, main menu, sterility lessons — but its empty themes, stubs
  and missing pieces are not a finished target.
- **Strange Visuals** = the new `1.21.11` build. It must have ideal code quality and optimisation, a clean
  module law, real theme switching, a real main menu, and evidence for every claim.

Additional references:

- `origin/limbo:Docs/PARITY_CONSTANTS.md` — 2,346-line constant ledger. Use it as the numeric
  reference for Theme 1 and HUD constants. Appendix B/C of this prompt summarises the critical ones;
  the ledger remains the full table.
- `origin/limbo:Docs/ASSET_INVENTORY.md` — asset provenance and normalisation rules.
- `origin/limbo:tests/golden/soup-1.21.4/` — genuine Soup captures.
- `origin/limbo:tests/golden/kuruma-1.21.11/` — current 1.21.11 captures and frame evidence.
- `origin/legacy:Docs/` — all 15 legacy documents. Read them before implementing the style layer:
  `ORIGINAL_GUI_HUD_STYLE_ANALYSIS.md`, `Fix/000..004`, `Recode_Progres/001..002`,
  `PROMPT_GUIDE.md`, `FILE_CHECKLIST.md`, the sterility audits and the architecture audit.

### 2.1 What the byte audit proves

`Docs/000__LEGACY_VS_CURRENT_BYTE_AUDIT.md` and `Docs/audit/` contain the raw comparison. Key facts:

- 117 byte-identical file pairs between legacy and current; **all are binary assets**:
  90 `.png`, 25 `.ogg`, 2 `.otf`.
- **Zero** shared `.java`, `.md`, `.json`, `.vsh` or `.fsh` files.
- 71 distinct current files are carried byte-for-byte; the rest are new or modified.
- 0 common fully-qualified class names; 68 common simple class names only.
- Current tree has **more feature code** than the legacy source (49 features / 448 runtime settings
  versus 34 `*Feature.java` files in legacy source), but **less style/menu code** (1 GUI theme,
  0 HUD themes, no main menu).
- The legacy `holo_gui_theme_2/3` and `holo_hud_theme_2/3` were **empty providers**, not finished
  themes. Do not recreate empty theme modules.

Consequence: the new build is a genuine architecture rebuild. The only “free” material is the
71 carried binary assets, the feature behaviour in `limbo`, Theme 1 behaviour, the HUD renderer
behaviour, and the golden evidence. Everything else must be written.

### 2.2 Visual authority

When references disagree:

1. **Default GUI/HUD pixels:** genuine Soup 3.0.0-beta captures and source win.
2. **Feature settings/defaults:** Appendix A wins; it was extracted from the current 1.21.11 source
   and cross-checked against the legacy registry.
3. **Architecture/contracts:** this document wins.
4. **Style/menu behaviour:** this document wins; legacy code is a reference, not a spec.
5. **Performance:** measured evidence wins over any comment or expectation.

---

## 3. Platform and toolchain — exact

Use exactly this toolchain. Do not “upgrade because it is newer”.

| Component | Version / value |
|---|---|
| Minecraft | `1.21.11` |
| Fabric Loader | `0.20.1` |
| Fabric API | `0.141.6+1.21.11` |
| Loom | `1.15.5` |
| Loom plugin id | `net.fabricmc.fabric-loom-remap` |
| Gradle | `9.8.1` |
| Java | `21` |
| Mappings | Mojang official (`loom.officialMojangMappings()`) |
| Mod id | `kuruma` |
| Package root | `dev.kuruma` |
| Maven group | `dev.kuruma` |
| Version | `0.1.0` |
| JUnit Jupiter | `5.11.4` |
| JUnit Platform launcher | `1.11.4` |
| Encoding | UTF-8 |
| Compiler lint | `-Xlint:all -Xlint:-classfile` |

`1.21.11` is the last obfuscated Minecraft version. Use Mojang mappings everywhere. Do not introduce
Yarn names. Documents may show Yarn names in parentheses when comparing with legacy/Soup; code must
use Mojang names only.

### 3.1 `gradle.properties`

```properties
org.gradle.jvmargs=-Xmx2G -XX:MaxMetaspaceSize=1G
org.gradle.parallel=true
org.gradle.caching=true
org.gradle.configuration-cache=false

# Toolchain. Loom is pinned in buildSrc/build.gradle.kts.
minecraft_version=1.21.11
loader_version=0.20.1
loom_version=1.15.5
fabric_api_version=0.141.6+1.21.11

# Project
mod_version=0.1.0
maven_group=dev.kuruma
```

### 3.2 `settings.gradle.kts`

```kotlin
pluginManagement {
    repositories {
        maven("https://maven.fabricmc.net/") { name = "Fabric" }
        mavenCentral()
        gradlePluginPortal()
    }
}

rootProject.name = "kuruma"

include(":modules:api")
include(":modules:render")
include(":modules:core")
include(":modules:hooks")
include(":modules:features-client")
include(":modules:features-hud")
include(":modules:themes-gui-1")
include(":modules:themes-gui-2")
include(":modules:themes-hud-1")
include(":modules:themes-hud-2")
include(":modules:mainmenu")
include(":modules:devtools")
```

### 3.3 `buildSrc`

Implement a single Gradle plugin, `kuruma.fabric-module`, that:

- applies `net.fabricmc.fabric-loom-remap` and `java-library`;
- sets a Java 21 toolchain and `options.release = 21`;
- sets `archivesName = "kuruma-<project.name>"`;
- adds Minecraft, Mojang mappings, Fabric Loader and JUnit;
- expands `fabric.mod.json` placeholders:
  `${version}`, `${module_id}`, `${module_name}`, `${module_description}`,
  `${minecraft_version}`, `${loader_version}`;
- sets UTF-8 and `-Xlint:all -Xlint:-classfile`;
- configures JUnit Platform;
- never adds cross-module dependencies automatically. Each module declares its own dependencies.

Pin Loom `1.15.5` in `buildSrc/build.gradle.kts`. Do not use Loom `1.19.3` (requires JVM 25) or an
alpha.

### 3.4 Module metadata and bundling

`modules.json` is the single source of truth for the bundle:

```json
{
  "schemaVersion": 1,
  "modules": [
    { "project": ":modules:api", "required": true, "default": true },
    { "project": ":modules:render", "required": true, "default": true },
    { "project": ":modules:core", "required": true, "default": true },
    { "project": ":modules:hooks", "required": true, "default": true },
    { "project": ":modules:features-client", "required": false, "default": true },
    { "project": ":modules:features-hud", "required": false, "default": true },
    { "project": ":modules:themes-gui-1", "required": false, "default": true },
    { "project": ":modules:themes-gui-2", "required": false, "default": true },
    { "project": ":modules:themes-hud-1", "required": false, "default": true },
    { "project": ":modules:themes-hud-2", "required": false, "default": true },
    { "project": ":modules:mainmenu", "required": false, "default": true },
    { "project": ":modules:devtools", "required": false, "default": false, "debug": true }
  ]
}
```

Release bundle: 11 modules (everything except `devtools`).
Debug bundle: 12 modules (release + `devtools`).

Root bundle requirements:

- root `fabric.mod.json` id `kuruma`, environment `client`, license `All-Rights-Reserved`;
- nested JARs under `META-INF/jars/`;
- `jars` list exactly matches actual entries;
- no duplicate classes across modules;
- no duplicate resources outside `META-INF/`;
- every nested JAR has `fabric.mod.json`;
- every mixin config referenced by a nested JAR exists;
- every `kuruma_*` dependency resolves inside the bundle;
- unexpected external dependencies fail the build;
- `-Pmodules=...` can remove optional modules but never required ones;
- adding/removing an optional module must not break compilation of the remaining graph.

Implement `VerifyBundleTask` with these checks. `check` depends on `verifyBundle` and
`verifyDebugBundle`. `assemble` depends on both bundles.

### 3.5 Release vs debug

Release MUST NOT contain:

- `kuruma_devtools` or any debug HTTP server;
- per-frame logging files;
- screenshot/input/debug commands;
- debug overlays;
- per-frame state collection;
- `System.out` or per-frame INFO logs.

Debug-only behavior lives exclusively in `devtools`. If debug code cannot be removed from release
without visual loss, it must not ship in release at all.

---

## 4. Module architecture and dependency law

### 4.1 Repository layout

```text
kuruma/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── modules.json
├── buildSrc/
│   └── src/main/kotlin/dev/kuruma/gradle/
├── modules/
│   ├── api/
│   ├── render/
│   ├── core/
│   ├── hooks/
│   ├── features-client/
│   ├── features-hud/
│   ├── themes-gui-1/
│   ├── themes-gui-2/
│   ├── themes-hud-1/
│   ├── themes-hud-2/
│   ├── mainmenu/
│   └── devtools/
├── Docs/
│   ├── ADR/
│   ├── audit/
│   └── ...
├── tests/
│   ├── golden/
│   └── diff/
├── tools/
└── MASTER_PROMPT.md
```

Each module is a standalone Fabric mod with its own `fabric.mod.json`, package root and resources.
No split packages. No module publishes classes into another module's package.

### 4.2 Module responsibilities

| Module | Responsibility | Must not contain |
|---|---|---|
| `api` | Contracts, DTOs, enums, settings DSL, feature/theme/HUD/style/main-menu/service interfaces, palette records, `KurumaRuntime` accessor | Rendering, mixins, file IO, concrete core services, Minecraft screens |
| `render` | GUI pipelines, SDF primitives, text atlases, batching, scissor bridge, reusable GUI widgets (hover scale, text input model, colour picker) | Feature state, theme-specific layouts, config |
| `core` | Composition root, service registry, feature manager, config, theme registries, style service, HUD manager, HUD positions, vanilla HUD suppression, localization, friends, activity, config profiles, menu service | Imports of hooks/mainmenu/themes/features; concrete theme or feature classes |
| `hooks` | Mixins, key handling, HUD bridge, vanilla HUD suppression hooks, title-screen/loading-screen hooks, GUI render bridge | Imports of concrete core implementations, themes, mainmenu or features; keybind ownership by an optional module |
| `features-client` | 28 client-side features + `StyleSwitcher` (29 feature classes) | GUI/HUD theme layouts, core implementations, imports of other features |
| `features-hud` | 21 HUD features, their settings, state and native fallback renderers | Theme-specific renderers; imports of theme modules |
| `themes-gui-1` | Complete Soup-default GUI theme (Theme 1) | Core imports, feature imports, other theme imports |
| `themes-gui-2` | Complete Strange Visuals-minimal GUI theme (Theme 2) | Core imports, feature imports, other theme imports |
| `themes-hud-1` | Complete Soup-default HUD theme, 17 renderers | Core imports, feature imports, other theme imports |
| `themes-hud-2` | Complete Strange Visuals-minimal HUD theme, 17 renderers | Core imports, feature imports, other theme imports |
| `mainmenu` | Custom title screen, logo, background, buttons, loading screens, `MainMenuService` implementation | Core imports, hooks imports, theme imports |
| `devtools` | Debug HTTP API, MCP, frame log, screenshots, debug commands, debug overlay | Anything shipped in release |

### 4.3 Allowed dependency matrix

Legend: `C` = compile + runtime; `R` = runtime only (no import); `A` = assets only, no code import;
`—` = forbidden.

| From ↓ / To → | api | render | core | hooks | features | gui themes | hud themes | mainmenu | devtools |
|---|---|---|---|---|---|---|---|---|---|
| `api` | — | — | — | — | — | — | — | — | — |
| `render` | C | — | — | — | — | — | — | — | — |
| `core` | C | C | — | — | — | — | — | — | — |
| `hooks` | C | C | R | — | — | — | — | — | — |
| `features-client` | C | C | — | — | — | — | — | — | — |
| `features-hud` | C | C | — | — | — | — | — | — | — |
| `themes-gui-1/2` | C | C | R | — | — | — | — | — | — |
| `themes-hud-1/2` | C | C | R | — | — | — | — | — | — |
| `mainmenu` | C | C | R | — | — | — | — | — | — |
| `devtools` | C | C | C | C | C | C | C | C | — |

Additional rules:

- `core` is the only composition root. It may discover providers, but it never imports their
  implementation packages.
- `hooks` may call `KurumaRuntime.services()` and API interfaces only. It must not import
  `dev.kuruma.core.*`, `dev.kuruma.themes.*`, `dev.kuruma.mainmenu.*` or
  `dev.kuruma.features.*`.
- `mainmenu` registers `MainMenuService` through the `kuruma:mainmenu` provider discovered by core.
  It must not have a `client` entrypoint that assumes core is already initialized.
- `themes-*` compile against `api` + `render`; runtime core services arrive through
  `GuiThemeContext`/`HudRenderContext`. They never import `core`.
- Features never depend on themes. Themes never depend on features. Feature state reaches HUD
  themes through `HudSettingsAccess` (stable feature/setting IDs) and live Minecraft queries, not
  through feature class imports.
- No module depends on `devtools`. `devtools` may depend on everything.

### 4.4 Three dependency planes must agree

Every module has three independent dependency planes. They must agree:

1. **Gradle compile plane** — `implementation(project(":modules:..."))`.
2. **Fabric runtime plane** — `depends`/`suggests` in `fabric.mod.json`.
3. **Code plane** — `import` statements.

A compile dependency not declared in `fabric.mod.json` is a defect. A runtime dependency without a
compile dependency is allowed only for service lookup through API interfaces. A code import outside
the allowed matrix is a defect.

### 4.5 Entrypoints

| Module | Entrypoint key | Class / interface |
|---|---|---|
| `core` | `client` | `dev.kuruma.core.KurumaCore` (`ClientModInitializer`) |
| `hooks` | `client` | `dev.kuruma.hooks.KurumaHooks` (`ClientModInitializer`) |
| `hooks` | `kuruma:gui_render_bridge` | `GuiRenderBridge` implementation |
| `features-client` | `kuruma:features` | `ClientFeatureProvider` (`FeatureProvider`) |
| `features-hud` | `kuruma:features` | `HudFeatureProvider` (`FeatureProvider`) |
| `themes-gui-1` | `kuruma:theme_gui` | `Theme1Provider` (`GuiThemeProvider`) |
| `themes-gui-2` | `kuruma:theme_gui` | `Theme2Provider` (`GuiThemeProvider`) |
| `themes-hud-1` | `kuruma:theme_hud` | `HudTheme1Provider` (`HudThemeProvider`) |
| `themes-hud-2` | `kuruma:theme_hud` | `HudTheme2Provider` (`HudThemeProvider`) |
| `mainmenu` | `kuruma:mainmenu` | `MainMenuProvider` |
| `devtools` | `client` | `KurumaDevTools` (`ClientModInitializer`) |

`api` and `render` have no entrypoints.

Provider classes:

- MUST be `public final` unless extension is deliberately designed;
- MUST have a public no-arg constructor;
- MUST NOT look up services in the constructor;
- MUST NOT perform side effects in `provide*()`/`register*()`;
- MUST return immutable lists, never `null`;
- MUST use stable machine IDs, never display names;
- MUST report duplicates by throwing `IllegalArgumentException` with the duplicate id.

### 4.6 No empty stubs

The legacy tree contained four empty theme modules. They are not a precedent. The new build ships
exactly:

- **2 GUI themes:** Theme 1 (Soup default) and Theme 2 (Strange Visuals minimal), both complete.
- **2 HUD themes:** Theme 1 (Soup default) and Theme 2 (Strange Visuals minimal), both complete.

Do not create `themes-gui-3`, `themes-hud-3`, `features-part-3/4` or any module that registers an
empty provider. The architecture supports adding another theme later; the initial build does not
ship a fake one. If a theme is not complete, it must be absent from `modules.json` and from the
registry, not selectable.

---

## 5. Runtime lifecycle, services and feature law

### 5.1 `KurumaRuntime`

`api` exposes a deliberately small composition-root accessor:

```java
package dev.kuruma.api.runtime;

public final class KurumaRuntime {
    private KurumaRuntime() {}

    public static void publish(ServiceRegistry services);
    public static boolean isReady();
    public static ServiceRegistry services(); // throws IllegalStateException if not ready
    public static void clear();
}
```

Rules:

- `publish` is called exactly once by `KurumaCore` during initialization, before any optional module
  needs it.
- `isReady()` becomes true only after the full init sequence in §5.2 completes.
- `services()` throws a clear `IllegalStateException` if called before ready.
- `clear()` is for tests/shutdown only.
- Never store mutable feature state in `KurumaRuntime`; it is an accessor, not a god object.

### 5.2 Exact initialization order

`KurumaCore.onInitializeClient()` MUST execute in this order:

1. Create the config directory via `FabricLoader.getInstance().getConfigDir().resolve("kuruma")`.
2. Create the empty `ServiceRegistry`, publish it through `KurumaRuntime.publish(...)`.
3. Register base services:
   - `LocalizationService`
   - `ThemeService`
   - `FriendService` / `FriendManagementService`
   - `ClientUserService` / `ClientUserManagementService`
   - `ActivityService`
   - `ConfigProfileService`
   - `KeyInputService`
   - `NotificationService`
   - `ServerTpsService`
   - `CooldownFeedService`
   - `VanillaHudService`
   - `HudPositionService`
4. Discover GUI theme providers (`kuruma:theme_gui`) and register all themes. Duplicate ids throw.
5. Discover HUD theme providers (`kuruma:theme_hud`) and register all themes. Duplicate ids throw.
6. Create `StyleService` from the GUI/HUD registries, choose defaults, register it.
7. Create/register `MenuService` (depends on `StyleService`), then create/register
   `HudRenderService` (depends on `StyleService`, `ThemeService`, `HudPositionService`).
8. Discover feature providers (`kuruma:features`) and call `registerFeatures(context)` for each.
   Features register their settings and HUD elements during `onRegister`.
9. Create `ConfigService` bound to the feature registry and style service; load
   `config/kuruma/client.json`.
10. Apply persisted state:
    - feature enabled flags;
    - feature binds;
    - setting values;
    - `styles.gui` / `styles.hud`;
    - `hudPositions`.
11. Discover `kuruma:mainmenu`; register the provided `MainMenuService`, or a `NoopMainMenuService`
    with `isEnabled() == false` if absent. Apply the already-loaded `mainmenu.enabled` /
    `mainmenu.customLoadingScreen` values to the service before freeze.
12. Discover `kuruma:gui_render_bridge`; register the bridge, or fail with a visible error if no
    bridge is present (GUI cannot render without it).
13. Freeze the feature registry (enables default-on features exactly once).
14. Freeze the service registry and the theme registries. Late registration is forbidden.
15. Install listeners:
    - feature state -> config;
    - feature bind -> config;
    - style change -> config + menu reopen if the menu is open;
    - HUD position change -> config;
    - main-menu setting change -> config.
16. Mark `KurumaRuntime` ready.
17. Register a JVM shutdown hook.

Why this order:

- Themes must exist before features, because `StyleSwitcher` needs the available theme list and a
  persisted style must be applicable during feature registration.
- Config must load after features exist, because setting definitions must exist before values can be
  applied.
- Style selection must be applied after config load and before freeze.
- `mainmenu` must be discovered by core, not by its own `client` entrypoint, so Fabric entrypoint
  order cannot leave `MainMenuService` unregistered.
- `hooks` can register its keybind immediately; it must not require core to be ready at construction
  time. On key press it checks `KurumaRuntime.isReady()`.

### 5.3 Shutdown order

On JVM shutdown or client stop, in this order:

1. save config (`saveNowBlocking()`);
2. save HUD positions;
3. save friends/client users/activity;
4. disable all features (calls `onDisable` for enabled features);
5. stop background IO threads;
6. clear `KurumaRuntime`;
7. log a single completion line.

**Save before disable.** Never persist the “all disabled” state produced by shutdown.

### 5.4 `ServiceRegistry`

```java
package dev.kuruma.api.service;

public interface ServiceRegistry {
    <T> void register(Class<T> serviceType, T implementation);
    <T> void registerLazy(Class<T> serviceType, Supplier<T> supplier);
    <T> Optional<T> get(Class<T> serviceType);
    <T> T require(Class<T> serviceType);
    boolean isRegistered(Class<?> serviceType);
    boolean isFrozen();
    void freeze();
}
```

Rules:

- `register` rejects `null`, duplicate types and post-freeze registration.
- `registerLazy` resolves once, thread-safely; a `null` supplier result throws a clear
  `IllegalStateException`, never silently returns `null`.
- `get` is the only optional lookup. Never dereference it without `orElse`/`map`.
- `require` throws `IllegalStateException("Service not registered: " + type.getName())`.
- `freeze` makes all mutation throw `IllegalStateException`.
- Services are client-thread confined unless their contract says otherwise.

### 5.5 Feature API

```java
package dev.kuruma.api.feature;

public interface Feature {
    String id();
    String nameKey();
    String descriptionKey();
    FeatureCategory category();
    List<Setting<?>> settings();

    default boolean enabledByDefault() { return false; }
    default boolean showEnable() { return true; }
    default boolean bindable() { return true; }

    default void onRegister(FeatureContext ctx) {}
    default void onEnable(FeatureContext ctx) {}
    default void onDisable(FeatureContext ctx) {}
    default void onTick(FeatureContext ctx) {}
}
```

```java
public interface FeatureProvider {
    void registerFeatures(FeatureContext context);
    default String providerId() { return getClass().getSimpleName(); }
}
```

```java
public interface FeatureContext {
    Minecraft client();
    FeatureRegistry features();
    ServiceRegistry services();
    LocalizationService localization();
    ThemeService theme();
    <T> T service(Class<T> type);
}
```

Rules:

- Feature IDs are stable lowercase machine identifiers, never display names.
- `nameKey` defaults to `feature.<id>.name`; `descriptionKey` to `feature.<id>.desc`.
- Setting keys are `setting.<featureId>.<settingId>.name` / `.desc`.
- `onRegister` runs once; `onEnable`/`onDisable` run on transitions; `onTick` only while enabled.
- A feature that throws during `onTick` is isolated. After 3 consecutive failures, log an ERROR,
  call `onDisable`, mark `FAILED`, and stop ticking. The client must not crash.
- A feature may register HUD elements and services during `onRegister`. It must unregister them in
  `onDisable` only if the contract says so; HUD elements generally stay registered and decide
  visibility from state.
- No feature imports another feature. Cross-feature behavior goes through a service interface in
  `api`.

### 5.6 Feature manager / catalog / bindings

```java
public interface FeatureRegistry {
    void register(Feature feature); // duplicate id throws
    void freeze();
    boolean isFrozen();
}

public interface FeatureCatalog {
    Collection<Feature> all();
    Optional<Feature> find(String id);
    Feature require(String id);
    Collection<Feature> byCategory(FeatureCategory category);
    boolean isEnabled(String id);
    boolean setEnabled(String id, boolean enabled);
    boolean toggle(String id);
    int enabledCount();
    void addListener(FeatureStateListener listener);
    void removeListener(FeatureStateListener listener);
}
```

```java
public interface FeatureBindings {
    int UNBOUND = -1;
    int bind(String featureId);
    void setBind(String featureId, int keyCode);
    boolean isBound(String featureId);
    void addListener(BindChangeListener listener);
    void removeListener(BindChangeListener listener);
}
```

Rules:

- `setEnabled` is the only mutation path; the GUI must not write an `enabled` field directly.
- Persisted state is applied before `freeze`; `freeze` enables default-on features once, without
  writing those defaults back as user choices.
- Bind codes are GLFW key codes or mouse buttons `0..7`; `-1` means unbound.
- The bind dispatcher lives in `hooks`, not in an optional feature module. It toggles a feature only
  when no screen is open and the key event is a press.
- `StyleSwitcher` is always enabled, `showEnable=false`, `bindable=false`.

---

## 6. Settings DSL — exact

### 6.1 `Setting<T>`

```java
package dev.kuruma.api.setting;

public interface Setting<T> {
    String id();
    String nameKey();
    String descriptionKey();
    SettingType type();
    T value();
    T defaultValue();
    void set(T value);
    default void reset() { set(defaultValue()); }
    boolean isDefault();
    boolean isVisible();
    default boolean persist() { return true; }
    Setting<T> persist(boolean persist);
    Setting<T> visibleWhen(BooleanSupplier predicate);
    void addListener(Consumer<T> listener);
    void removeListener(Consumer<T> listener);
    String valueLabel();
}
```

Rules:

- `set` validates, clamps and normalises; it never stores an invalid value.
- `isDefault` compares by value, not identity; for arrays/records use deep equality.
- `visibleWhen` predicates are pure and side-effect free. They are evaluated on render and when
  serialising; they must mirror the exact runtime condition that consumes the setting.
- Listeners are stored in a copy-on-write array. Listener exceptions are logged at ERROR and do not
  break other listeners.
- `valueLabel` returns the user-facing value label (localised enum name, formatted number, colour
  hex, multi-select summary). It must not allocate in the HUD hot path; cache labels where possible.

### 6.2 `SettingType`

```java
public enum SettingType {
    BOOLEAN,
    INTEGER,
    FLOAT,
    DOUBLE,
    STRING,
    ENUM,
    KEYBIND,
    COLOR,
    MULTI_COLOR,
    MULTI_SELECT,
    DYNAMIC_SELECT,
    GROUP,
    BUTTON
}
```

### 6.3 Factory API

```java
public final class Settings {
    public static Setting<Boolean> bool(String id, boolean defaultValue);
    public static Setting<Integer> integer(String id, int defaultValue);
    public static Setting<Integer> integer(String id, int defaultValue, int min, int max);
    public static Setting<Float> floating(String id, float defaultValue);
    public static Setting<Float> floating(String id, float defaultValue, float min, float max);
    public static Setting<Double> decimal(String id, double defaultValue);
    public static Setting<Double> decimal(String id, double defaultValue, double min, double max);
    public static Setting<String> string(String id, String defaultValue);
    public static Setting<String> string(String id, String defaultValue, int maxLength);
    public static <E extends Enum<E>> Setting<E> enumValue(
        String id, Class<E> enumType, E defaultValue);
    public static Setting<Integer> keyBind(String id, int defaultKey);
    public static Setting<Integer> color(String id, int defaultArgb);
    public static Setting<MultiColor> multiColor(String id, MultiColor defaultValue);
    public static <E extends Enum<E>> Setting<MultiSelect<E>> multiSelect(
        String id, Class<E> enumType, List<E> allowedOptions, List<E> defaultValue);
    public static Setting<String> dynamicSelect(
        String id, String defaultOptionId, Supplier<List<SelectOption>> options);
    public static Setting<List<Setting<?>>> group(String id, List<Setting<?>> children);
    public static Setting<Runnable> button(String id, Runnable action);
}
```

`SelectOption`:

```java
public record SelectOption(String id, String labelKey) {
    public SelectOption {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("blank id");
        if (labelKey == null || labelKey.isBlank()) throw new IllegalArgumentException("blank labelKey");
    }
}
```

### 6.4 Validation rules

| Type | Rule |
|---|---|
| `BOOLEAN` | non-null |
| `INTEGER` | clamp to `[min,max]`; reject null |
| `FLOAT`/`DOUBLE` | reject `NaN`/infinite; clamp to `[min,max]` |
| `STRING` | non-null; truncate to `maxLength`; reject control chars except tab/newline where the UI allows them |
| `ENUM` | non-null constant of the declared enum |
| `KEYBIND` | GLFW key code or mouse `0..7`; `-1` = unbound; other negative values are invalid |
| `COLOR` | 32-bit ARGB; alpha is preserved |
| `MULTI_COLOR` | exactly 4 ARGB values; immutable |
| `MULTI_SELECT` | ordered immutable subset of `allowedOptions`; no duplicates |
| `DYNAMIC_SELECT` | option id must exist in the current options, otherwise fall back to default and log WARN once |
| `GROUP` | children non-null, unique ids, no cycles |
| `BUTTON` | action non-null; never persisted |

### 6.5 `MultiColor` and `MultiSelect`

```java
public final class MultiColor {
    public static final int SLOTS = 4;
    public static MultiColor of(int... argb);       // exactly 4
    public int[] toArray();                          // defensive copy
    public int get(int index);
    public MultiColor with(int index, int argb);
    public String toHex();
    public static MultiColor fromHex(String hex);
}
```

```java
public final class MultiSelect<E extends Enum<E>> {
    public static <E extends Enum<E>> MultiSelect<E> of(
        Class<E> type, List<E> allowedOptions, List<E> selected);
    public Class<E> type();
    public List<E> allowedOptions();
    public List<E> selected();
    public boolean contains(E option);
    public MultiSelect<E> toggle(E option);
    public MultiSelect<E> with(List<E> selected);
}
```

`MultiSelect` is ordered by click sequence. JSON stores the selected enum names as an array. Unknown
names are dropped with a WARN; the order of the declared options is not re-imposed.

### 6.6 Dynamic select

This is the setting that makes style switching possible without inventing fake enum constants.

- Options are provided by a `Supplier<List<SelectOption>>`; the supplier is called when the menu
  opens, when the theme registry changes, and when `refresh()` is requested.
- The persisted value is the **option id**, never the display label.
- `Set` only accepts an id present in the current option list; otherwise it logs WARN and keeps the
  current value. On startup, an unknown persisted id falls back to the default id.
- The GUI renders the option label from `labelKey` through `LocalizationService`. If the label key is
  missing, render the id, not a blank row.
- `StyleSwitcher` is the only feature that uses dynamic select by default: `guistyle` and `hudstyle`.

### 6.7 Groups and buttons

- `GROUP` is an inline collapsible section, not a popup. It renders a header row with a disclosure
  arrow and its children below. It is not persisted; child settings are.
- `BUTTON` is a clickable row. It never persists. It is used for actions such as “Reset all” or
  “Open folder”. The action runs on the client thread.
- No default feature in Appendix A requires `GROUP` or `BUTTON`; the types exist so the settings DSL
  is complete and future features do not need a schema change.

### 6.8 Stability and migration

- Setting IDs and enum constant names are permanent. Renaming requires a config migration map and an
  ADR.
- Defaults in Appendix A are permanent contract values. A default change requires an ADR and a
  golden update.
- The serialiser writes only values that differ from default? **No.** Write all values for
  determinism and easy diffing. Unknown setting keys are preserved.
- Do not store display names, localised labels, colours as strings, or enum ordinals.

---

## 7. Config and persistence — exact

### 7.1 Paths

All paths come from `FabricLoader.getInstance().getConfigDir()`. Never use `user.dir`, relative
paths or absolute Windows paths.

```text
config/kuruma/client.json
config/kuruma/profiles/<name>.json
config/kuruma/friends.json
config/kuruma/client-users.json
config/kuruma/activity.json
config/kuruma/debug/frames.log          (debug bundle only)
config/kuruma/debug/screenshots/        (debug bundle only)
```

### 7.2 `client.json` schema

`schemaVersion` is `2` for the new architecture.

```json
{
  "schemaVersion": 2,
  "features": {
    "watermark": {
      "enabled": true,
      "bind": -1,
      "style": "MONO",
      "showbackground": true,
      "clientinfo": [],
      "systeminfo": ["FPS"]
    }
  },
  "styles": {
    "gui": "kuruma_gui_theme_1",
    "hud": "kuruma_hud_theme_1"
  },
  "hudPositions": {
    "watermark": { "x": 10, "y": 10 }
  },
  "mainmenu": {
    "enabled": true,
    "customLoadingScreen": true
  }
}
```

Serialisation by type:

| Type | JSON |
|---|---|
| `BOOLEAN` | boolean |
| `INTEGER`, `KEYBIND`, `COLOR` | integer (ARGB for colour) |
| `FLOAT`, `DOUBLE` | number |
| `STRING`, `ENUM`, `DYNAMIC_SELECT` | string |
| `MULTI_COLOR` | array of exactly 4 integers |
| `MULTI_SELECT` | array of enum-name strings |
| `GROUP`, `BUTTON` | never persisted |

### 7.3 Load rules

1. Read the file as UTF-8.
2. If missing: create defaults in memory; write on first change or shutdown.
3. If invalid JSON: move to `client.json.corrupt-<timestamp>`, load defaults, mark read-only if the
   backup fails.
4. If `schemaVersion > 2`: load defaults, mark read-only, never overwrite.
5. If `schemaVersion < 2`: migrate with the map below; preserve unknown keys.
6. For each known feature/setting: validate; invalid value -> default + WARN; repair on next save.
7. Unknown feature sections/settings: preserve untouched.
8. Apply style ids after theme discovery; unknown -> default + WARN.
9. Apply HUD positions after element registration; unknown element -> preserve but do not render.
10. Apply main-menu flags; missing -> defaults.

Migration map:

| Legacy id | New id |
|---|---|
| `holo_gui_theme_1` | `kuruma_gui_theme_1` |
| `holo_gui_theme_2` | `kuruma_gui_theme_2` |
| `holo_hud_theme_1` | `kuruma_hud_theme_1` |
| `holo_hud_theme_2` | `kuruma_hud_theme_2` |
| `default` (GUI/HUD) | theme 1 of that kind |
| `Theme 1` / `Theme 2` display strings | reject; use the id map or default |

### 7.4 Save rules

- Single daemon IO thread `kuruma-config-io`.
- Debounce: 1,000 ms after the last change; minimum interval between writes: 4,000 ms.
- Render/client thread never performs file IO.
- Write to `<file>.tmp`, `FileChannel.force(true)`, then `ATOMIC_MOVE`; fall back to replace if the
  filesystem does not support atomic move.
- Save on shutdown with `saveNowBlocking()` before `disableAll()`.
- A failed save logs ERROR with the stack trace and leaves the previous file intact.
- Do not write defaults over user state during shutdown.

### 7.5 Profiles, friends, client users, activity

- Profiles: `config/kuruma/profiles/<name>.json`; name `[A-Za-z0-9 _-]{1,32}`; reserved name
  `active` (case-insensitive) is forbidden; rename/delete/save/load; active profile is a copy of
  `client.json` with `"profile"` metadata.
- Friends: `friends.json`, ordered list of names, max 64 chars each, case-insensitive uniqueness.
- Client users: `client-users.json`, same validation.
- Activity: `activity.json`, map of ISO date -> minutes/sessions; GitHub-style 52-week grid uses
  `totalPlayTime/60000 + sessions*5` as the score.
- All file-backed services use the same atomic write helper and the same IO thread. No per-service
  ad-hoc threads.

---

## 8. Render stack — exact

### 8.1 Pipelines

All pipelines are owned by `dev.kuruma.render.Pipelines`, compiled lazily, and warmed up once on the
first GUI frame. Do not mutate vanilla's static pipeline registry.

| # | Pipeline id | Shader path under `assets/kuruma/shaders/` | Vertex format / mode | Blend | Depth | Depth write | Cull |
|---:|---|---|---|---|---|---|---|
| 1 | `kuruma:pipeline/gui_solid` | `core/gui_solid.vsh/.fsh` | `POSITION_COLOR`, QUADS | `TRANSLUCENT` | `NO_DEPTH_TEST` | false | false |
| 2 | `kuruma:pipeline/gui_invert` | `core/gui_solid.vsh/.fsh` | `POSITION_COLOR`, QUADS | `INVERT` | `NO_DEPTH_TEST` | false | false |
| 3 | `kuruma:pipeline/sdf_panel` | `core/sdf_rect.vsh`, `core/sdf_panel.fsh` | `SDF_RECT_FORMAT`, QUADS | `TRANSLUCENT` | `NO_DEPTH_TEST` | false | false |
| 4 | `kuruma:pipeline/sdf_arc` | `core/sdf_arc.vsh/.fsh` | `SDF_ARC_FORMAT`, QUADS | `TRANSLUCENT` | `NO_DEPTH_TEST` | false | false |
| 5 | `kuruma:pipeline/gui_text` | `core/gui_text.vsh/.fsh` | `POSITION_TEX_COLOR`, QUADS | `TRANSLUCENT` | `NO_DEPTH_TEST` | false | false |
| 6 | `kuruma:pipeline/gui_textured_additive` | `core/gui_textured.vsh/.fsh` | `POSITION_TEX_COLOR`, QUADS | `SRC_ALPHA, ONE` | `NO_DEPTH_TEST` | false | false |
| 7 | `kuruma:pipeline/gui_textured_screen` | `core/gui_textured.vsh/.fsh` | `POSITION_TEX_COLOR`, QUADS | `ONE, ONE_MINUS_SRC_COLOR` | `NO_DEPTH_TEST` | false | false |
| 8 | `kuruma:pipeline/particle_additive` | `core/particle_textured.vsh/.fsh` | `POSITION_TEX_COLOR`, QUADS | `SRC_ALPHA, ONE` | `LEQUAL_DEPTH_TEST` | false | false |
| 9 | `kuruma:pipeline/particle_smoke` | `core/particle_textured.vsh/.fsh` | `POSITION_TEX_COLOR`, QUADS | `ONE, ONE_MINUS_SRC_COLOR` | `LEQUAL_DEPTH_TEST` | false | false |
| 10 | `kuruma:pipeline/particle_additive_overlay` | `core/particle_textured.vsh/.fsh` | `POSITION_TEX_COLOR`, QUADS | `SRC_ALPHA, ONE` | `NO_DEPTH_TEST` | false | false |
| 11 | `kuruma:pipeline/trail_ribbon` | `core/gui_solid.vsh/.fsh` | `POSITION_COLOR`, QUADS | `TRANSLUCENT` | `LEQUAL_DEPTH_TEST` | false | false |
| 12 | `kuruma:pipeline/target_circle_band` | `core/gui_solid.vsh/.fsh` | `POSITION_COLOR`, QUADS | `SRC_ALPHA, ONE` | `LEQUAL_DEPTH_TEST` | false | false |

Uniforms for all pipelines:

```text
DynamicTransforms (UNIFORM_BUFFER)
Projection        (UNIFORM_BUFFER)
```

Textured pipelines add `Sampler0`.

`ADDITIVE_SRC_ALPHA` is `new BlendFunction(SourceFactor.SRC_ALPHA, DestFactor.ONE)`, not vanilla
`ADDITIVE` (`ONE, ONE`). `SMOKE_SCREEN` is `new BlendFunction(SourceFactor.ONE,
DestFactor.ONE_MINUS_SRC_COLOR)`.

### 8.2 Vertex formats

`SDF_RECT_FORMAT`:

```text
Position : POSITION
Color    : COLOR
UV0      : UV0   // local [0,1]
UV1      : UV1   // size in whole pixels
UV2      : UV2   // radius/softness packed in 1/16 px
```

`SDF_ARC_FORMAT` adds `Normal` (second RGB colour). All use `VertexFormat.Mode.QUADS`.

### 8.3 SDF math

Vertex shader:

```glsl
localCoord = UV0;
rectSize = vec2(UV1);
sdfParams = vec2(UV2) / 16.0;
vertexColor = Color;
```

Fragment shader:

```glsl
float roundedBoxSdf(vec2 point, vec2 halfSize, float radius) {
    vec2 q = abs(point) - (halfSize - vec2(radius));
    return length(max(q, 0.0)) + min(max(q.x, q.y), 0.0) - radius;
}
```

- `radius = sdfParams.x`.
- If `radius < 0`, decode split corners:
  ```glsl
  float packedCorners = -radius * 16.0;
  radius = floor(packedCorners / 16.0);
  cornerMask = int(mod(packedCorners, 16.0) + 0.5);
  ```
- Corner bits: `1=TL`, `2=TR`, `4=BL`, `8=BR`, `15=all`.
- Positive `sdfParams.y` is fill softness:
  ```glsl
  alpha = 1.0 - smoothstep(-softness, softness, distance);
  ```
- Negative `sdfParams.y` is ring thickness:
  ```glsl
  thickness = max(-sdfParams.y, 0.5);
  softness = 1.0;
  outer = 1.0 - smoothstep(-softness, softness, distance);
  inner = 1.0 - smoothstep(-thickness - softness, -thickness + softness, distance);
  alpha = max(outer - inner, 0.0);
  ```
- Fill and outline share one pipeline and one draw. A fill followed by its outline must merge into
  one draw when possible.
- `SdfCorners.pack()`: all corners -> `max(0,radius) * 16`; subset ->
  `-((clampedRadius << 4) | mask)`, max split radius `15`.
- Clamp radius to `min(width,height)/2` and softness to `[0.5, 8.0]` GUI px.
- Soup thickness/softness are physical pixels; convert to GUI pixels with `×0.5`.

Arc shader:

```glsl
float radius = float(arcUv1.y) / 10000.0;
float thickness = float(arcUv2.x) / 10000.0;
float endAngle = min(radians(float(arcUv2.y) / 10.0), TWO_PI);
float size = max(float(arcUv1.x), 1.0);
vec2 point = localCoord * 2.0 - 1.0;
float softness = 3.0 / max(1.0, length(vec2(size, size)));
```

The second colour is decoded from `Normal`; do not add per-draw uniforms.

### 8.4 Text

- Families: `inter` (regular) and `inter_bold` (semibold; default for GUI).
- Sizes shipped: `8, 10, 11, 12, 13, 14, 15, 16, 18, 20, 24`.
- Atlas: 512×512, `RGBA8`, 2× raster, 1 px padding, nearest sampling, clamp-to-edge.
- Metrics JSON: family, size, pixelSize, ascent, lineHeight, atlasWidth, atlasHeight, glyph table.
- Glyph record: `[u0, v0, u1, v1, advance, width, height, offsetX, offsetY]`.
- Glyph coverage: ASCII 32..127 + Cyrillic U+0400..U+04FF. Missing glyph -> `?`.
- `pixelSize = guiSize / 2.0`; `14` means 7 GUI px.
- Baseline offset `-3.0f` GUI px before rounding.
- Pen positions and quad edges are rounded to integers per glyph.
- Space advances without a quad; newline resets X and advances by `lineHeight`.
- Width is max line width; height is `lineHeight * lines`.
- No runtime AWT. Fonts are generated offline by `tools/FontAtlasGenerator.java`.
- Cache metrics; never parse JSON per frame.

### 8.5 Batching and scissor

- One `GpuBuffer` per pipeline per frame.
- Sort key: pipeline -> scissor -> texture.
- `SdfPanelBatchRenderState` merges panel fill/ring quads into one state; preserve row order.
- `GuiTextBatchRenderState` merges strings of one font; preserve glyph order.
- `GuiSolidBatchRenderState` merges compatible solid quads.
- Scissor comes from `GuiGraphics.scissorStack.peek()` through the access widener. A scissor change
  flushes the current batch.
- `GuiBounds` caches `ScreenRectangle` at construction; match vanilla floor/ceil and inverted Y.
- No per-element uniform updates; data lives in vertices or one UBO per frame.
- Pool `ByteBufferBuilder`, `Matrix4f`, `Vector4f`.
- Zero `new` in hot paths.

### 8.6 Coordinates, scale and colour

- GUI space is logical GUI pixels. The vanilla pose matrix includes GUI scale; never multiply by GUI
  scale again.
- `GuiVertex` transforms exactly:
  ```java
  float transformedX = pose.m00() * x + pose.m10() * y;
  float transformedY = pose.m01() * x + pose.m11() * y;
  consumer.addVertex(transformedX + pose.m20(), transformedY + pose.m21(), 0.0f);
  ```
- z is `0.0f` for all GUI vertices.
- Raw mouse coordinates from `MouseHandler` are window pixels. Convert with
  `scaledX = rawX * scaledWidth / windowWidth`, `scaledY = rawY * scaledHeight / windowHeight`.
  Never convert `Screen.mouseClicked` coordinates; they are already GUI-space. Never apply the
  conversion twice.
- Colour is 8-bit ARGB. Shaders multiply sampled RGBA by vertex colour and/or `ColorModulator`.
  Do not introduce sRGB decode, premultiplication or linearisation; use the 8-bit values as
  normalised RGBA.
- HUD rendering respects `options.hideGui`. `KurumaCore.renderHud` returns immediately when hidden.

### 8.7 GUI render bridge

- `hooks` implements `GuiRenderBridge` and registers it at `kuruma:gui_render_bridge`.
- `core` discovers it during init and stores it.
- The bridge exposes `currentScissor()`, `guiRenderState()`, and a method to submit a `GuiElementRenderState`.
- Access wideners are allowed only for the documented `GuiGraphics.scissorStack` and render-state
  access. Do not widen unrelated internals.
- If the bridge is missing, GUI must show a visible error screen and log one ERROR; never a blank
  screen or a crash.

### 8.8 Vanilla HUD suppression

`VanillaHudElement`:

```java
HOTBAR,
EXPERIENCE_LEVEL,
STATUS_BARS,
CROSSHAIR,
SCOREBOARD,
BOSS_BARS,
SELECTED_ITEM_NAME,
OVERLAY_MESSAGE
```

`VanillaHudService` stores one `AtomicInteger` bitmask. Reads are one volatile load; writes are rare
lifecycle transitions. Mixins contain no feature state; they query the service and cancel only the
corresponding vanilla method:

| Element | Hook |
|---|---|
| `HOTBAR` | `GuiMixin.renderItemHotbar` HEAD cancellable; `SpectatorGuiMixin.renderHotbar` |
| `EXPERIENCE_LEVEL` | `GuiMixin` redirect of `ContextualBarRenderer.renderExperienceLevel` |
| `STATUS_BARS` | `GuiMixin.renderPlayerHealth` HEAD cancellable |
| `CROSSHAIR` | `GuiMixin.renderCrosshair` HEAD cancellable |
| `SCOREBOARD` | `GuiMixin.renderScoreboardSidebar` HEAD cancellable |
| `BOSS_BARS` | `BossBarHudMixin.render` HEAD cancellable; sync live bars before cancel |
| `SELECTED_ITEM_NAME` | `GuiMixin.renderSelectedItemName` HEAD cancellable |
| `OVERLAY_MESSAGE` | `GuiMixin.renderOverlayMessage` HEAD cancellable |

A feature sets its flags in `onEnable` and clears them in `onDisable`. A disabled feature restores
vanilla. A feature that fails 3 times must clear its flags.

### 8.9 HandsShader post-processing

- Ten fragment shaders under `assets/kuruma_features_client/shaders/hand/`:
  `solid`, `chroma`, `balatro`, `smoke`, `stripes`, `snow`, `glow`, `glass`, `blend`, `composite`.
- Shared std140 `HandUniforms`.
- Use vanilla `core/screenquad` vertex shader; do not copy Soup `.vsh`.
- Build a programmatic `PostChain`: blit -> effect passes -> blend -> composite.
- Glass hide-hand uses a dummy colour target while depth stays in the main target.
- Rebuild the chain when a setting changes, not per frame.
- No JSON `post_effect` file unless the implementation actually uses it. If you add one, it must be
  tested on a clean client.

### 8.10 Shader failure policy

- Compile pipelines on first use and warm up once.
- If a shader or pipeline fails: log one ERROR, increment a degraded counter, draw a visible magenta
  `0xFFFF00FF` placeholder for the affected primitive, and expose `getDegradedIssueCount()` /
  `isDegraded()` in debug.
- Never silently fall back to a different visual.
- Release logs the degraded count once; debug shows the missing shader id.

---

## 9. GUI theme system — contracts and lifecycle

### 9.1 API

```java
package dev.kuruma.api.gui;

public interface GuiTheme {
    String id();
    String nameKey();
    String descriptionKey();
    Screen createScreen(GuiThemeContext context);
}

public interface GuiThemeProvider {
    List<GuiTheme> provideThemes();
    default String providerId() { return getClass().getSimpleName(); }
}

public interface GuiThemeRegistry {
    void register(GuiTheme theme);
    List<GuiTheme> themes();
    Optional<GuiTheme> find(String id);
    GuiTheme require(String id);
    int size();
}
```

```java
public interface GuiThemeContext {
    Minecraft client();
    FeatureCatalog features();
    FeatureBindings bindings();
    LocalizationService localization();
    ThemeService theme();
    GuiThemeRegistry themes();
    StyleService styles();
    ConfigProfileService profiles();
    FriendManagementService friends();
    ActivityService activity();
    HudPositionService hudPositions();
    int screenWidth();
    int screenHeight();
    double guiScale();
}
```

```java
public interface MenuService {
    void openMenu();
    void closeMenu();
    void reopenMenu();
    boolean isMenuOpen();
    String activeThemeId();
}
```

```java
public interface StyleService {
    List<String> availableGuiThemes();
    List<String> availableHudThemes();
    String activeGuiTheme();
    String activeHudTheme();
    String defaultGuiTheme();
    String defaultHudTheme();

    boolean setActiveGuiTheme(String themeId);
    boolean setActiveHudTheme(String themeId);

    void addGuiListener(Consumer<String> listener);
    void removeGuiListener(Consumer<String> listener);
    void addHudListener(Consumer<String> listener);
    void removeHudListener(Consumer<String> listener);
}
```

Rules:

- `GuiTheme.id()` is a stable machine id (`kuruma_gui_theme_1`), never a display name.
- `createScreen` is called per open. A theme must not cache a screen or renderer in static state.
- `StyleService` is the single source of truth for active/default ids. `GuiThemeRegistry` only
  stores metadata; it does not decide the active theme.
- `StyleService.setActiveGuiTheme` returns `false` for an unknown id and keeps the current theme,
  logging WARN once. It never silently substitutes a different id without telling the caller.
- On startup, invalid persisted ids fall back to the default id and log WARN.
- `MenuService.openMenu` resolves the active theme; if it cannot create a screen, it tries the
  default, then the first registered theme; if none works, it opens `NoThemeScreen` with a visible
  error and logs ERROR once.
- `MenuService.reopenMenu` closes the current screen, creates the new active theme's screen, and
  restores `MenuState` (category, tab, search query, scroll) when the new screen implements
  `MenuStateCarrier`. If it does not, open the default tab.
- Theme switching must never leave two screens, two renderers or stale static widget state.

### 9.2 Screen lifecycle

```
openMenu()
  -> resolve theme
  -> theme.createScreen(context)
  -> Minecraft.setScreen(screen)
  -> screen.init() (vanilla)
  -> renderer.onOpen(context) exactly once
  -> render/tick/input
  -> onClose() exactly once
  -> Minecraft.setScreen(null or parent)
```

- `isPauseScreen()` returns `false`; the world keeps ticking.
- ESC closes the menu unless a text field or colour picker consumed it.
- The theme draws its own background; never rely on vanilla `renderBackground`.
- The theme must not call `super.render` for widgets it does not use.
- The theme must handle window resize: recompute geometry every frame; never cache screen bounds
  across frames.
- The theme must clamp the window to the screen. If the screen is smaller than the minimum window,
  draw at `(0,0)` and allow overflow; do not crash.

### 9.3 `MenuState`

```java
public record MenuState(
    FeatureCategory category,
    String tab,
    String searchQuery,
    double scroll
) {}

public interface MenuStateCarrier {
    MenuState captureState();
    void restoreState(MenuState state);
}
```

Theme 1 and Theme 2 implement `MenuStateCarrier`. `tab` values: `features`, `home`, `stats`,
`search`. Unknown tab -> `features`.

---

## 10. GUI Theme 1 — Soup default, exact specification

Theme 1 is the **only Soup-parity GUI theme**. Its default rendering must be pixel-identical to
genuine Soup Visuals 3.0.0-beta at the tested resolutions and GUI scales. Themes 2 is a Strange Visuals
alternative and is not a Soup-parity target.

### 10.1 Identity and registration

| Item | Value |
|---|---|
| Theme id | `kuruma_gui_theme_1` |
| Name key | `gui.theme.default.name` |
| Provider | `kuruma:theme_gui` -> `Theme1Provider` |
| Screen | `Theme1Screen extends Screen implements MenuStateCarrier` |
| Default | yes |
| Pause | no |

### 10.2 Master geometry

All values are GUI (logical) pixels.

| Constant | Value |
|---|---:|
| `MENU_WIDTH` | 322 |
| `MENU_HEIGHT` | 233 |
| `HEADER_HEIGHT` | 25 |
| `COLUMN_WIDTH` | 130 |
| `COLUMN_GAP_X` | 10 |
| `COLUMN_GAP_Y` | 10 |
| `OPEN_ANIMATION_MS` | 200 |
| `RAIL_X` | 11.0 |
| `RAIL_Y` | 49.0 |
| `RAIL_STEP` | 25.0 |
| `SDF_SOFTNESS` | 0.5 |

Placement:

```text
menuX = clamp(customX >= 0 ? customX : width  / 2 - 161, 0, width  - 322)
menuY = clamp(customY >= 0 ? customY : height / 2 - 116, 0, height - 233)
```

At 854×480 physical, GUI scale 2 -> 427×240 logical:

```text
menu = (52, 4, 322, 233)
```

The menu is centred with integer halves; do not floor the difference. There is no responsive
re-layout. Minimum supported viewport is 322×233 logical. Below that, clamp to `(0,0)` and allow the
panel to overflow; do not crash.

### 10.3 Palette

`ThemePalettes.DARK` is the default. Values are ARGB.

| Role | Dark | Light | Soft dark | Soft light |
|---|---|---|---|---|
| `mainGuiColor` | `FF1A1A20` | `FFF5F5F7` | `FF262624` | `FFFAF9F5` |
| `guiRectColor` | `FF1E1E24` | `FFFFFFFF` | `FF30302E` | `FFFFFFFF` |
| `guiRectColor2` | `FF22222A` | `FFE8E8EA` | `FF1F1E1D` | `FFF0EEE6` |
| `rectColor` | `FF1C1C22` | `FFC7C7CC` | `FF41413E` | `FFDAD9D4` |
| `rectDarkerColor` | `FF181820` | `FFC7C7CC` | `FF41413E` | `FFDAD9D4` |
| `textColor` | `FFD4D4D8` | `FF1D1D1F` | `FF98968E` | `FF30302F` |
| `descriptionColor` | `FF878894` | `FF86868B` | `FF98968E` | `FF615F57` |
| `outlineColor` | `FF3A3A42` | `FFD1D1D6` | `FF41413E` | `FFDAD9D4` |
| `friendColor` | `FF4ADE80` | `FF22C55E` | `FF4ADE80` | `FF22C55E` |

Custom palette derivation:

```text
outline = dark ? FF3A3A42 : FFCCCCCC
friend  = dark ? FF4ADE80 : FF22C55E
dark    = average(main RGB) < 128
```

Theme settings in Appendix A (`theme` feature) control theme mode, soft palettes, colour mode,
client colours and fade speed. `fadespeed` affects the HUD accent fade; Theme 1's accent is
`primaryClientColor()` and is static per frame. Do not invent an accent interpolation that Soup does
not have.

### 10.4 Frame composition

Theme 1 draws, in order:

1. Panel outline rounded rect (radius 4, 1 px) then fill inset 1 px (`mainGuiColor`).
2. Vertical separator `(x+32, y+28, 1, 207)`, `outlineColor @ 0.5`.
3. Horizontal separator `(x+1, y+27, 321, 1)`, `outlineColor @ 0.5`.
4. Rail selection pill (only on feature tabs), then 7 category icons.
5. Title pill.
6. Home button.
7. User card.
8. Search field.
9. Content: search results / Home / Stats / feature cards.
10. Description tooltip.
11. Pop the open-animation pose.
12. Colour picker window (unscaled, topmost).

No `renderBackground`, no blur, no dim quad, no vignette, no particles, no logo watermark. The
world behind the panel may be blurred by the host/screen pipeline; do not add blur inside the theme
unless the host pipeline is confirmed and the golden shows it.

### 10.5 Header

| Element | Geometry | Visual |
|---|---|---|
| Home button | `(x+8, y+5, 17, 17)` | radius 3; fill `opaqueMix(main, guiRect, 0.45)`; outline accent when Home open, else outline; icon `home.png` 7×7 at `+5,+5`; hover scale 1.0→1.15 around centre |
| Search collapsed | `(x+35, y+5, 17, 17)` | radius 3; fill `opaqueMix(main, guiRect, 0.5)`; outline accent when active/typing, hover `mix(outline, accent, 0.35)`, else outline; icon `search.png` 7×7 at `+5,+5` |
| Search expanded | width 78 | expands at `22/s`, snap 0.05; icon slides with progress; text starts `x+4`, budget 59 px; font 12; caret 1×7, 500 ms blink; max 48 chars; autocomplete Inter regular 12 `77777777`; Tab accepts |
| Title pill | `(x+60+round(61·p), y+5, width(text,14)+8, 17)` | radius 3; fill `guiRect @ 0.5`; outline; text at `+4,+5` font 14 `descriptionColor`; no truncation |
| User card | `(x+262, y+6, 54, 16)` | radius 4; fill `opaqueMix(main, guiRect, hovered ? 0.65 : 0.45)`; outline accent if Stats open or hovered; face 8×8 at `+3,+4`; status plate 5×5 at `+8,+8`, dot 3×3 at `+9,+9` `FF26C68C`; name font 12 at `+14,+3`; subtitle font 8 at `+14,+10`; text width 37 px |

Header drag zone is the full 322×25. Dragging clamps to `[0,width-322] × [0,height-233]` and snaps
to screen centre when within 3 px. Draw alignment lines while dragging.

### 10.6 Category rail

Seven items, in `FeatureCategory` declaration order:

| Index | Category | Icon |
|---:|---|---|
| 0 | `VISUALS` | `textures/modules/visuals.png` |
| 1 | `WORLD` | `textures/modules/world.png` |
| 2 | `PARTICLES` | `textures/modules/particles.png` |
| 3 | `CLIENT` | `textures/modules/client.png` |
| 4 | `OTHER` | `textures/modules/other.png` |
| 5 | `HUD` | `textures/modules/hud.png` |
| 6 | `MCTIERS` | `textures/modules/mctiers.png` |

- Icon 11×11 at `(x+11, y+49+25i)`.
- Hit box 17×17 at `(x+8, y+46+25i)`.
- Selection pill 17×17 at the same hit box; radius 3; fill `guiRect @ 0.5`; outline accent.
- Selected icon tint accent; idle `descriptionColor`; hover `mix(description, text, 0.5)`.
- Pill glides at `pos += (target-pos)·min(1,dt·18)`; snap on first frame.
- On Home/Stats/Search, no pill is drawn; icons are navigational.
- Clicking a rail item clears Home/Stats/Search, resets scroll and closes dropdowns/binds.

Initial category is `CLIENT`.

### 10.7 Content grid

```text
visibleHeight = 233 - 38 = 195
maxScroll     = max(0, max(columnHeights[0], columnHeights[1]) - 195)
scroll        = clamp(scroll, -maxScroll, 0)
smoothScroll += (scroll - smoothScroll) · min(1, dt·18)
startY        = menuY + 42 + round(smoothScroll)
cardX         = menuX + 42 + column·140
cardY         = startY + columnOffsets[column]
columnOffsets[column] += card.height() + 10
```

- Exactly two columns, 130 px wide, 10 px gap.
- Column assignment: `columnFor(index, size) = (size - 1 - index) % 2`.
- Cards sorted by setting count descending, stable otherwise.
- Scissor: `(menuX+33, menuY+28)` to `(menuX+322, menuY+233)`.
- Wheel: 20 px per notch; no scrollbar.
- Empty category: draw nothing; no fake empty state.
- Search results use the same grid; empty search draws the localised “Nothing found” state.

### 10.8 Feature card

| Property | Value |
|---|---|
| Base height | 46 if `showEnable`, else 28 |
| Expanded height | base + sum of visible row heights |
| Width | 130 |
| Radius | 5 |
| Fill | `mainGuiColor` |
| Outline | accent when enabled; else `outlineColor @ 0.56` |
| Header band | `roundedRect(x,y,130,18, radius 5, guiRectColor2)`; all four corners rounded |
| Hover | `HoverScale(0.95, 1.0)` around card centre; exponential `14/s`, snap 0.002 |
| Default state | collapsed if `showEnable && !settings.isEmpty()` |
| Hit test | unscaled rect |

Card contents:

- Collapse arrow `arrow.png` 10×10 at `+4,+4`; rotate 90° collapsed, 0° expanded; instant.
- Name at `x + (showEnable && !rows.isEmpty() ? 18 : 9), y+5`, font 14, `textColor`; no truncation.
- Bind box if `showEnable && feature.bindable()`: label width + 6, height 9, at
  `(x+130-labelWidth-15, y+4.5)`; radius 2; fill `guiRect`, outline; label font 12, accent while
  binding, else `descriptionColor`.
- Enable label at `+9,+30`, font 14.
- Enable checkbox 8×8, radius 2, at `(x+118, y+27)`; fill/outline accent when enabled; check
  `check.png` 4×4 white at `+2,+2`.
- Rows start at `y + baseHeight - 4`.
- Arrow hit zone `(x+4,y+4,10,10)`; enable hit zone `(x+112,y+25,20,12)`; bind box hit zone as drawn.

### 10.9 Setting rows

Supported types: `BOOLEAN`, `ENUM`, `FLOAT`, `INTEGER`, `DOUBLE`, `KEYBIND`, `COLOR`,
`MULTI_COLOR`, `MULTI_SELECT`, `DYNAMIC_SELECT`, `STRING`, `GROUP`, `BUTTON`.

Base height: numeric (`FLOAT/INTEGER/DOUBLE`) 24; all others 18. Open dropdown adds
`2 + 12·optionCount` to the row height, pushing following rows down (no overlay).

| Widget | Geometry | Behaviour |
|---|---|---|
| Label | `x+9` (`+10` if modified) | font 14; reset icon 8×8 at `+8` when modified |
| Boolean | box 8×8 at `x+114,y+5` | radius 2; accent when on; check 4×4 |
| Enum | button 61×14 at `x+62, y+(h-14)/2` | text font 12; dropdown 61 wide, 12 px rows; selected row accent `@0.85`; selected text `mainGuiColor`; no hover/animation |
| Number | track 45×1 at `x+76, y+h-6` | fill accent; thumb 6×6 radius 3; inner 4×4; value text right-aligned at `x+121` font 12 accent; click/drag; integer rounds, float rounds to 2 decimals |
| Keybind | button 61×14 at `x+62,y+2` | accent border while capturing; ESC leaves unchanged; any other key writes GLFW code; label `...` while capturing |
| Colour | swatch 7×7 at `x+115,y+5` | radius 4; draw colour, outline ring, inner 5×5 colour; opens picker |
| Multi-colour | up to 4 swatches 7×7, step 9, right-aligned at `x+115-(n-1-i)·9` | selected ring accent; shared picker with index |
| Dynamic select | same 61×14 button as enum | options from `StyleService`; labels localised; refresh on open and registry change |
| String | field 53×12 at `round(x+68.5), y+3` | radius 2; text inset 3; visible 47 px; font 12; focused white; selection `FF5585E8` height 8; caret 1×8, 500 ms; Enter commits, ESC cancels; double-click 250 ms selects all; drag selects |
| Multi-select | button 61×14 | summary `first + " +N"` or `None`, 54 px; dropdown 61 wide, 12 px rows; checkbox 8×8, text 40 px; toggling keeps dropdown open |
| Group | header row 18 px | disclosure arrow; children inline; no popup |
| Button | label + 61×14 button | action runs on client thread; never persisted |

### 10.10 Home, Stats, Search

Home:

- Friends panel `(menuX+41, menuY+32, 120)`.
- Config panel `(menuX+171, menuY+32, 140)`.
- Shared panel metrics: header 18, input 15, row 14, row pitch 16, padding 9, min height 130, max
  list height 120, refresh 3000 ms, radius 5, outline `outlineColor @ 0.56`.
- Header band `guiRectColor2`, only top corners rounded.
- Input font 13, text origin `+4,+5`, caret 1×9, 500 ms.
- Instructions font 10 `descriptionColor`.
- Rows fill `opaqueMix(main, guiRect, hovered ? 0.45 : 0.25)`; hover outline accent; radius 2.
- Friends name truncates at 11 chars + `...`; delete `trash.png` 8×8 at `x+w-21`.
- Config name truncates by pixels to `w-68`, then appends ` (Active)`; edit/delete icons 8×8;
  active dot 4×4 at `x+w-53`.
- Inline rename field `(x+14, entryY+1)`, width `w-68`, scissor; font 12.
- Empty states and instructions use the exact keys in Appendix B.

Stats:

- Activity panel at `(menuX+33, menuY+35)`.
- Grid origin `+15,+15`; 52 weeks × 7 days = 364 cells; cell 4×4 radius 1; step 5.15.
- Base `rectDarkerColor`; levels `{0, .25, .40, .60, .85}` mixed to accent.
- Day labels at `gridX-12`, font 8; month labels at `gridY-5`, font 8.
- Total playtime at `(x+4,y+55)`, font 12; format `Xh Ym`.
- Legend at `(gridX+103.5, gridY+41.05)`, font 8, 5 squares.
- Tooltip width `max(width(date,12), width(time,11))+12`, height 26, at mouse+10,-36; flip/clamp;
  fill `guiRect @ 0.9`; radius 4; date font 12, time font 11.
- Refresh at most once per 1000 ms.

Search:

- Incremental index over feature names, descriptions, setting names/descriptions, translated keys.
- Case-insensitive substring; no fuzzy matching.
- Results use the card grid; no separate list.
- Empty state: “Nothing found” at `(menuX+177, menuY+104)`, font 12; subtitle font 10 `@0.55`.
- Ctrl+F focuses search from a feature tab; ESC blurs/exits; Enter focuses; Tab accepts autocomplete.

### 10.11 Description tooltip and colour picker

Tooltip:

- Max text width 300; font 14; line height 11; padding 5; screen margin 10; menu bottom offset 5.
- Box width `min(screenWidth-20, round(textWidth)+10)`; height `lines·11+8`.
- Prefer above the menu; if it does not fit, place below at `menuY+238` and clamp to screen.
- Fill `opaqueMix(main, guiRect, 0.5)`; outline; radius 4; text `textColor`.
- Word-wrap; hard-split over-long words; cache the wrap per description.

Colour picker:

- Window 150×154 with 33 presets (`heightFor(33)`), radius 6, outline.
- Header 17; SV square `(6,18.5,138,50)` radius 2; hue strip y 73.5 h 3; alpha strip y 83.5 h 4;
  hex row y 90.5 h 14; label x6 w31; field x40 w80; alpha box x122 w22; swatch label y112; swatches
  y117, size 8, x step 13, y step 12, 11 columns; 33 presets in Appendix B.
- Live write to the setting; no OK/Cancel; no undo.
- Drag window, SV, hue, alpha; hex editor 8 digits, Ctrl+A/C/X/V, double-click 250 ms; wheel over
  alpha changes by `-vertical·0.02`; ESC closes the picker.
- Clamp window to screen; spawn at `mouse+10`, clamped with initial height 165 then real height 154.

### 10.12 Typography

| GUI size | Pixel size | Line height | Use |
|---:|---:|---:|---|
| 8 | 4.0 | 5.0 | user subtitle, calendar labels/legend |
| 10 | 5.0 | 6.5 | instructions, empty-state subtitles |
| 11 | 5.5 | 7.0 | calendar tooltip time, swatch label |
| 12 | 6.0 | 7.5 | bind labels, values, dropdowns, string fields, friend/config rows |
| 13 | 6.5 | 8.5 | friends/config input, hex/alpha |
| 14 | 7.0 | 9.0 | card names, row labels, panel headers, title pill, tooltip |
| 16 | 8.0 | 10.0 | documented but not used by Theme 1 |

No kerning. No letter spacing. No text scale beyond the atlas. Truncation rules are per component in
Appendix B; do not apply one global ellipsis rule.

### 10.13 Animation and input

| Animation | Curve/rate | Duration |
|---|---|---|
| Open/close scale 0.85↔1.0 | `1-(1-t)²` | 200 ms |
| Card/panel hover 0.95→1.0 | exponential `min(1,dt·14)`, snap 0.002 | ~150 ms to 90% |
| Home/search hover 1.0→1.15 | same | same |
| Rail pill glide | `min(1,dt·18)` | τ≈55 ms |
| Card smooth scroll | `min(1,dt·18)` | τ≈55 ms |
| Home list smooth scroll | `·0.35` per frame | frame-rate dependent |
| Search expand | `min(1,dt·22)`, snap 0.05 | τ≈45 ms |
| Caret blink | 500 ms on/off | — |
| Dropdown/tooltip/picker | instant | — |

Input order on click:

1. closing -> consume;
2. colour picker;
3. commit focused string editors if click outside all text fields;
4. search field;
5. Home button;
6. user card;
7. Home content (friends then config);
8. Stats content;
9. header drag;
10. rail;
11. cards (cancel bindings, close dropdowns on miss);
12. `super.mouseClicked`.

Keyboard:

- Ctrl+F focus search; ESC closes picker, blurs search, exits search, clears a card bind, or closes
  the menu; Enter commits/focuses; Tab accepts autocomplete; Shift+arrows select in string/hex rows;
  Ctrl+A/C/X/V only in string/hex rows.
- Mouse buttons cannot be captured by a row keybind; use the card bind for mouse buttons.
- Slider drag uses the current visible card list, including search results. Do not repeat the legacy
  bug where search results could not be dragged.

Render order is the list in §10.4. Scissor only the card content and inline rename; do not scissor
the tooltip or picker.

### 10.14 Theme 1 acceptance

- Pixel diff `0` against Soup captures for: idle, hover, each category, each card expanded, each
  setting type, search idle/typing/results/empty, Home, Stats, tooltip, colour picker, multi-colour,
  multi-select, string editing, drag, alignment lines.
- Fonts: exact atlas, size, baseline, line height, truncation.
- Animations: frame-by-frame at 0/50/100/150/200 ms; open scale, hover scale, rail glide, search
  expand, caret blink.
- Input: all controls reachable and working at 427×240 and 1920×1080.
- No per-frame allocations beyond the documented caches.
- No missing texture/sound/localisation key.

---

## 11. GUI Theme 2 — Strange Visuals Minimal, exact specification

Theme 2 is a **complete Strange Visuals-native alternative**, not a Soup-parity target. It must be fully
functional: every feature, setting, page and control reachable. It must never affect Theme 1.

### 11.1 Identity and geometry

| Item | Value |
|---|---|
| Theme id | `kuruma_gui_theme_2` |
| Name key | `gui.theme.minimal.name` |
| Provider | `kuruma:theme_gui` -> `Theme2Provider` |
| Screen | `Theme2Screen extends Screen implements MenuStateCarrier` |
| Window | 340×220 |
| Header | 24 |
| Content | `(x+8, y+30, 324, 182)` |
| Radius | 3 |
| Outline | 1 px |

Palette:

| Role | ARGB |
|---|---|
| Background | `FF121214` |
| Panel | `FF18181B` |
| Panel alt | `FF1E1E22` |
| Text | `FFE8E8EA` |
| Muted | `FF8C8C94` |
| Outline | `FF2E2E34` |
| Accent | `ThemeService.primaryClientColor()` |
| Danger | `FFFF5555` |
| Success | `FF55FF55` |

### 11.2 Layout

- Header: wordmark `KURUMA` at `+10,+6`, font 14 bold, text colour; accent square 3×3 after the
  wordmark; active category title centred at `x+170`, font 12 muted; search button 17×17 at
  `x+288,y+4`; user dot 10×10 at `x+310,y+7`.
- Left categories: `(x+8, y+30, 76, 182)`; rows 18 px; no icons; selected row fill `Panel alt`,
  2 px accent bar at left, text accent; hover text `Text`; scroll if more than 10 rows.
- Middle modules: `(x+88, y+30, 118, 182)`; rows 22 px; name font 12 at `+4,+3`; checkbox 8×8 at
  `x+106,y+7`; bind label font 10 muted at `+4,+12`; selected module row outline accent; scroll.
- Right settings: `(x+210, y+30, 122, 182)`; module name font 12 accent at top; enable checkbox at
  right; rows 18/24; label font 12; controls right-aligned; sliders 70 px; dropdowns 70×14; colour
  swatches 7×7; string fields 70×12; reset icon 8×8.
- No module selected: centred hint `Select a module`, font 10 muted.
- Search active: middle+right replaced by a results list at `(x+88,y+30,244,182)`; rows 20 px; the
  search field expands to 120 px in the header; Ctrl+F focuses; ESC exits.
- Home: Friends panel `(x+8,y+30,150,182)`, Configs panel `(x+166,y+30,166,182)`; compact rows 20 px.
- Stats: calendar panel `(x+20,y+30,300,182)`; 52×7 cells, 3×3 px, step 4, same activity data.
- Tooltip: max 280 px, font 12, line 9, padding 4, margin 8; above/below.
- Colour picker: shared `render.gui` picker, 150×154, same geometry as Theme 1; Theme 2 palette.
- No blur, no particles, no vignette, no logo watermark.

### 11.3 Interaction and animation

- Open: 150 ms linear scale 0.98→1.0.
- Selection: 100 ms linear colour transition.
- No hover scale.
- Caret 500 ms.
- Wheel 16 px; smooth `18/s`.
- Drag by header; clamp to screen; no centre snap.
- All keyboard shortcuts from Theme 1 apply.
- ESC closes; text editors consume first.

### 11.4 Theme 2 acceptance

- Every feature and setting reachable, including all 50 features.
- All pages work: features, search, Home, Stats.
- Switch Theme 1 ↔ Theme 2 while open; state (category/tab/query) preserved when possible.
- No missing texture/localisation; no placeholder text in normal use.
- Frame time no worse than Theme 1 by more than noise (Theme 2 has fewer effects).

---

## 12. HUD theme system — contracts and lifecycle

### 12.1 API

```java
package dev.kuruma.api.hud;

public interface HudTheme {
    String id();
    String nameKey();
    String descriptionKey();

    /** Returns null when this theme has no renderer for the surface. */
    HudElementRenderer renderer(String surfaceId);

    /** Returns null when this theme has no overlay renderer for the surface. */
    default HudOverlayRenderer overlayRenderer(String surfaceId) {
        return null;
    }
}
```

```java
public interface HudThemeProvider {
    List<HudTheme> provideThemes();
    default String providerId() { return getClass().getSimpleName(); }
}
```

```java
public interface HudElementRenderer {
    String surfaceId();
    void render(HudRenderContext context, HudElement element, HudBounds bounds);
}
```

```java
public interface HudOverlayRenderer {
    String surfaceId();
    void render(HudRenderContext context, HudBounds bounds);
}
```

```java
public interface HudThemeRegistry {
    void register(HudTheme theme);
    List<HudTheme> themes();
    Optional<HudTheme> find(String id);
    HudTheme require(String id);
    int size();
}
```

```java
public record HudPosition(int x, int y) {}
public record HudSize(int width, int height) {}
public record HudBounds(int x, int y, int width, int height) {}
```

```java
public interface HudElement {
    String id();
    HudPosition defaultPosition();
    HudSize measure(HudRenderContext context);
    boolean canDrag();
    void renderNative(HudRenderContext context, HudBounds bounds);
}
```

```java
public interface HudRenderService {
    void register(HudElement element);
    void unregister(String id);
    List<HudElement> elements();
    void render(GuiGraphics graphics, float partialTick);
}
```

```java
public interface HudPositionService {
    HudPosition get(String elementId);
    void set(String elementId, HudPosition position);
    void reset(String elementId);
    void resetAll();
    Map<String, HudPosition> snapshot();
    void addListener(HudPositionListener listener);
    void removeListener(HudPositionListener listener);
}
```

```java
public interface HudSettingsAccess {
    boolean bool(String featureId, String settingId);
    int integer(String featureId, String settingId);
    float floating(String featureId, String settingId);
    double decimal(String featureId, String settingId);
    String string(String featureId, String settingId);
    <E extends Enum<E>> E enumValue(String featureId, String settingId, Class<E> type);
    int color(String featureId, String settingId);
    MultiColor multiColor(String featureId, String settingId);
    <E extends Enum<E>> MultiSelect<E> multiSelect(
        String featureId, String settingId, Class<E> type);
}
```

`HudRenderContext`:

```java
public interface HudRenderContext {
    Minecraft client();
    GuiGraphics graphics();
    float partialTick();
    int screenWidth();
    int screenHeight();
    ThemeService theme();
    LocalizationService localization();
    HudSettingsAccess settings();
    FeatureCatalog features();
}
```

Rules:

- Surface ids are stable and namespaced: `kuruma_features_hud:<name>`. They never change when a
  display name changes.
- `HudTheme.renderer(surfaceId)` returns `null` if unsupported. Never throw for an unknown id.
- `HudRenderService` resolves the active theme once per frame. If the theme has no renderer, it calls
  `element.renderNative(...)`. If the renderer throws, it logs once, counts a failure, and falls back
  to native for that frame. After 3 consecutive failures for one element, disable the theme path for
  that element for the rest of the session and log ERROR.
- The native renderer and the theme renderer must use the same `HudBounds` and the same feature
  settings. The theme must not change state or write settings during render.
- No reflection. `HudSettingsAccess` looks up settings through `FeatureCatalog` + stable ids and
  validates types.
- HUD rendering is client-thread confined. Do not allocate iterators, streams, lambdas or boxed
  values in the frame loop. Use an indexed array snapshot.

### 12.2 Themed surfaces — exact set

The initial build has **17 themed surfaces**:

| Surface id | Owner feature | Type | Default position / mode |
|---|---|---|---|
| `kuruma_features_hud:armor` | `armor` | draggable element, auto-anchored | `guiW/2 ± 100/187`, `guiH-27` |
| `kuruma_features_hud:bossbars` | `bossbars` | element, top-centre | auto |
| `kuruma_features_hud:consumable` | `consumable` | draggable element | `400,200` |
| `kuruma_features_hud:cooldowns` | `cooldowns` | draggable element | `120,10` |
| `kuruma_features_hud:crosshair` | `crosshair` | static element | screen centre |
| `kuruma_features_hud:gps` | `gps` | full-screen projection | screen |
| `kuruma_features_hud:hotbar` | `hotbar` | element, auto-centred | `(guiW-182)/2`, `guiH-27` |
| `kuruma_features_hud:hotkeys` | `hotkeys` | draggable element | `300,10` |
| `kuruma_features_hud:inventory` | `inventory` | draggable element | `390,10` |
| `kuruma_features_hud:moduleslist` | `moduleslist` | draggable/right-anchored | stored x `-1`, drawn `guiW-105,3` |
| `kuruma_features_hud:notifications` | `notifications` | element, centred stack | `0,50` |
| `kuruma_features_hud:playerinfo` | `playerinfo` | element, bottom-left | `3`, `guiH-24` or stacked |
| `kuruma_features_hud:potions` | `potions` | draggable element | `210,10` |
| `kuruma_features_hud:scoreboard` | `scoreboard` | draggable/right-pinned | `10,100` |
| `kuruma_features_hud:targethud` | `targethud` | draggable element | `10,40` |
| `kuruma_features_hud:watermark` | `watermark` | draggable element | `10,10` |
| `kuruma_features_hud:trinket` | `trinket` | inventory overlay | inventory-screen coordinates |

The 16 element surfaces use `HudElementRenderer`; the `trinket` overlay uses
`HudOverlayRenderer` through `HudTheme.overlayRenderer("kuruma_features_hud:trinket")`.

The remaining four HUD features (`icons`, `itemoverlay`, `nofire`, `tablist`) are **not** HUD theme
surfaces. They modify vanilla UI/rendering directly and remain native in both themes. Do not invent
renderers for them and do not hide them from the feature list.

Legacy short ids (`watermark`, `potions`, `hot_bar`, …) migrate to the namespaced ids. The position
file may contain both; migrate once and rewrite.

### 12.3 HUD Theme 1 — Soup default

Theme 1 is the Soup-parity HUD skin. It must implement all 17 surfaces from §12.2 with the constants
in Appendix C.

Shared visual language:

| Token | Value |
|---|---|
| Panel fill | `0xB31C1C22` |
| Header darker | `0xE6181820` |
| Outline | `0xFF3A3A42` |
| Text | `0xFFD4D4D8` |
| Muted | `0xFF878894` |
| Accent | `ThemeService.primaryClientColor()`; fallback `0xFFCC55FF` only if the service is absent |
| Danger | `0xFFFF5555` |
| Success | `0xFF55FF55` |
| Outline thickness | `2.0` physical px -> `1.0` GUI px |
| Softness | `1.0` physical px -> `0.5` GUI px |
| Panel radius | 3–4 GUI px depending on element |

These are **derived tokens**, not hand-picked colours: panel fill is `ColorUtil.getRect(0.7F)` from
`RECT_COLOR 0xFF1C1C22`; header is `getRectDarker(0.9F)`; muted is `DESCRIPTION_COLOR`; a 0.75-alpha
separator is `getOutline(0.75F, 0.5F) = 0xBF747484` (because `multBright` divides channels). See
`Docs/HOLO_RECODE/004__GUI_HUD_REFERENCE.md` §1 and `REVIEW.md` §1.1–1.2. Do not replace them with
hand-copied hex values from the legacy style analysis.

Per-surface key constants (full table in Appendix C):

- **Armor**: `82×22`, 4 slots, item 16 px, spacing 4, padding 3, radius 3.
- **BossBars**: bar 156×3.5, name font 18, row step 22, y start 10, bar offset 10.
- **Consumable**: item size `16·scale+2`, padding 3, radius 4; modes Line/Column/Table.
- **Cooldowns**: header 16, body start 7, row 11, min width 80, icon 8, item 0.5 scale,
  separator 0.5×6, text 18, duration pad 5.
- **Crosshair**: Cross 4×1, Blob/Ring per Appendix C, outline/invert per settings.
- **GPS**: 12–32 px arrow, radius 50, beam optional, distance label per settings.
- **HotBar**: 182×22, 9 slots step 20, offhand offset 28, selected fill `0x40FFFFFF`, outline accent,
  bars mode from settings; no blur in v1.
- **HotKeys**: header 16, row 11, icon 8, padding 7, min width 80, extra 15.
- **Inventory**: 123×63 with header, 123×47 without; 9×3 slots, step 13, item pad 4, scale 0.5.
- **ModulesList**: font 15, line 12, padding 4, side line 2.5, min width 30, slide 20 px.
- **Notifications**: font 12, row 15, gap 3, padding 5, icon 8, max 12.
- **PlayerInfo**: line 16, padding 5, box gap 2, icon 8, separator 0.5×8; bottom-pinned.
- **Potions**: header 16, row 11, min width 80, icon 8, duration pad 5, blink <= 120 ticks.
- **Scoreboard**: min width 100, header 14, font 16, rows 9 px, right-aligned, no score numbers.
- **TargetHud**: Default 100×36, Round 120×46; face 25/40, name font 18, HP font 14/16,
  HP bar 61×2 / 68×9; 2D/3D anchors; 18 particle modes.
- **Trinket**: inventory overlay, physics state, icon 8–32 px, trail/particles per settings.
- **Watermark**: line 16, icon 10, padding 5, separator 10, radius 3, max width 300; Mono/Split.

HUD Theme 1 acceptance:

- Pixel diff `0` against Soup default captures for every element, with default settings and with
  each visibility toggle.
- No missing surface; no native fallback warnings when Theme 1 is active (unless a feature is
  disabled).
- Positions, drag/snap, scale, z-order and vanilla suppression match.
- Frame time within noise of the `limbo` HUD implementation; no per-frame allocations.

### 12.4 HUD Theme 2 — Strange Visuals Minimal

Theme 2 is a complete Strange Visuals-native alternative. It must implement all 17 surfaces with a coherent
minimal language; it must not leave elements native.

| Token | Value |
|---|---|
| Background | `0x66000000` when the element has a background; `0x00000000` otherwise |
| Outline | `0x30FFFFFF` |
| Text | `0xFFE8E8EA` |
| Muted | `0xFF9A9AA2` |
| Accent | `ThemeService.primaryClientColor()` |
| Danger | `0xFFFF5555` |
| Success | `0xFF55FF55` |
| Radius | 1 |
| Outline thickness | 1 GUI px |
| Font | Inter 12 for body, 10 for secondary |

Per-surface requirements:

- **Armor**: 70×16, 4 slots 14 px, no header, 1 px outline.
- **BossBars**: 140×2.5, name 10, row step 18.
- **Consumable**: 14 px items, 3 px padding, no background by default.
- **Cooldowns**: 10 px rows, 8 px icon, no header unless `showheader`.
- **Crosshair**: 4×1 cross with 1 px outline; Blob/Ring simplified, no fill.
- **GPS**: 12 px arrow, radius 40, 10 px distance label.
- **HotBar**: 182×20, 9 slots step 20, 1 px accent selected outline, no custom bars unless enabled.
- **HotKeys**: 10 px rows, 8 px icon, no header unless `showheader`.
- **Inventory**: 9×3, slot 12, item 10, header 12.
- **ModulesList**: no background, 12 px rows, right-aligned, 1 px accent side line.
- **Notifications**: 10 px font, 12 px rows, 2 px gap.
- **PlayerInfo**: 10 px rows, no background, horizontal/vertical per settings.
- **Potions**: 10 px rows, 8 px icon, duration 10 px.
- **Scoreboard**: 10 px rows, header 12, right-aligned, subtle background.
- **TargetHud**: 90×26, face 18×18 radius 2, name 12, HP bar 2 px, HP text 10.
- **Trinket**: 12 px icon, minimal trail, same physics.
- **Watermark**: one line, 12 px font, no separators, 10 px icon, no background by default.

HUD Theme 2 acceptance:

- Switch Theme 1 ↔ Theme 2 at runtime; every enabled element renders through Theme 2.
- No “no renderer” warnings for the 17 surfaces.
- All settings still affect the visual/behaviour.
- Frame time no worse than Theme 1 by more than noise.
- Positions persist across theme switches and restart.

---

## 13. `StyleSwitcher` — the feature that makes styles real

### 13.1 Identity

| Item | Value |
|---|---|
| Feature id | `style` |
| Registry id | `F004` |
| Category | `CLIENT` |
| Always enabled | yes |
| `showEnable` | false |
| `bindable` | false |
| Module | `features-client` |
| Default GUI style | `kuruma_gui_theme_1` |
| Default HUD style | `kuruma_hud_theme_1` |

### 13.2 Settings

| Setting id | Type | Default | Options |
|---|---|---|---|
| `guistyle` | `DYNAMIC_SELECT` | `kuruma_gui_theme_1` | `StyleService.availableGuiThemes()` |
| `hudstyle` | `DYNAMIC_SELECT` | `kuruma_hud_theme_1` | `StyleService.availableHudThemes()` |

`guistyle` and `hudstyle` are **views** over `styles.gui` / `styles.hud`. They are marked
`persist(false)`; the config writer persists only the `styles` object. This avoids two sources of
truth.

### 13.3 Behaviour

- On registration: read `StyleService.activeGuiTheme()` / `activeHudTheme()` and set the setting
  views without firing a change loop. Do **not** apply a persisted style in `onRegister`; the
  `StyleService` applies `styles.gui` / `styles.hud` after config load and notifies listeners.
- On GUI style change:
  1. validate id against `StyleService.availableGuiThemes()`;
  2. `StyleService.setActiveGuiTheme(id)`;
  3. if the menu is open, `MenuService.reopenMenu()` preserving `MenuState`;
  4. persist `styles.gui`;
  5. log INFO with old -> new.
- On HUD style change:
  1. validate id;
  2. `StyleService.setActiveHudTheme(id)`;
  3. no screen rebuild; the next HUD frame uses the new theme;
  4. persist `styles.hud`.
- Invalid persisted id at startup: fall back to default, write a WARN, and update the view.
- If a theme fails to create a screen, `MenuService` falls back to the default theme; the StyleSwitcher
  view must reflect the actual active theme, not the requested one.
- If the theme registry is empty (all theme modules removed), `StyleService` has no active id;
  `MenuService` shows `NoThemeScreen`; `StyleSwitcher` options are empty and disabled with a visible
  message. Do not crash.

### 13.4 UI

- Theme 1 Theme card: two rows, “GUI Style” and “HUD Style”, rendered as dynamic selects with the
  same 61×14 button and 61-wide dropdown as enum settings. Labels from `gui.theme.*.name`.
- Theme 2 Theme card: same rows in the compact style.
- The option list must refresh when a theme module is added/removed at runtime (debug only) or when
  the menu opens. Do not cache it forever.
- If only one option is available, render it but keep the control disabled and show a hint.

### 13.5 Acceptance

- Start with default config: Theme 1 / HUD Theme 1.
- Switch GUI to Theme 2: menu rebuilds, all pages work, no crash, no duplicate screen.
- Switch HUD to Theme 2: next frame uses Theme 2 for all 17 surfaces.
- Restart: both selections persist.
- Manually set `styles.gui` to an unknown id: falls back to Theme 1, logs WARN, config is repaired.
- Remove a theme module from the debug bundle: the option disappears; if it was active, fallback
  works.
- No display name is ever persisted.

---

## 14. Main menu and loading screens — exact

### 14.1 Module and service

`mainmenu` is an optional module. It is discovered by core through `kuruma:mainmenu`, not through a
`client` entrypoint that assumes core is ready.

```java
package dev.kuruma.api.mainmenu;

public interface MainMenuService {
    boolean isEnabled();
    void setEnabled(boolean enabled);

    boolean isCustomLoadingScreenEnabled();
    void setCustomLoadingScreenEnabled(boolean enabled);

    boolean open();
    Screen createScreen();
}
```

```java
public interface MainMenuProvider {
    MainMenuService create(ServiceRegistry services);
    default String providerId() { return getClass().getSimpleName(); }
}
```

Core behavior:

- Discover providers during init, before freeze.
- Register the first `MainMenuService` under `MainMenuService.class`.
- If none, register `NoopMainMenuService` with `isEnabled() == false`, `open() == false`.
- `hooks` resolves `MainMenuService` optionally; missing service -> vanilla.

### 14.2 Screen layout

`MainMenuScreen extends Screen`:

- Five buttons, stacked vertically:
  1. Singleplayer -> `SelectWorldScreen(this)`
  2. Multiplayer -> `MultiplayerScreen(this)`
  3. Strange Visuals Menu -> `MenuService.openMenu()`; if unavailable -> `OptionsScreen(this, client.options)`
  4. Options -> `OptionsScreen(this, client.options)`
  5. Quit -> `client.scheduleStop()`
- Button width `min(200, max(160, screenWidth / 4))`; height 24; spacing 6.
- Buttons start at `(int)(screenHeight * 0.45)`, centred horizontally.
- Logo centre at `(screenWidth / 2, (int)(screenHeight * 0.18))`.
- Divider y at `(int)(screenHeight * 0.38)`.
- Footer y at `screenHeight - 16`.
- ESC does not close the screen.
- No vanilla widgets/background in the normal path.

### 14.3 Visual specification

Branding:

- Main wordmark: `KURUMA`.
- Sub-wordmark: `V I S U A L S`.
- Tagline: `software & design`.
- Footer right: `Kuruma v<version>`.
- Footer left: `Minecraft 1.21.11`.

Colours (exact):

```java
ACCENT                 = 0xFFD97757;
ACCENT_LIGHT           = 0xFFE8A87C;
ACCENT_SUBTLE          = 0x20D97757;
BACKGROUND_GRADIENT_TOP    = 0xFFFBFAF5;
BACKGROUND_GRADIENT_BOTTOM = 0xFFF3F1E8;
BACKGROUND_PRIMARY     = 0xFFFBFAF5;
BACKGROUND_SECONDARY   = 0xFFF5F4EF;
PARTICLE               = 0xFFD9D5C8;
PARTICLE_ACCENT        = 0xFFD97757;
BUTTON_BACKGROUND      = 0x00000000;
BUTTON_BACKGROUND_HOVER = 0x0A1D1D1B;
BUTTON_BORDER          = 0x30A09D93;
BUTTON_BORDER_HOVER    = 0xFFD97757;
BUTTON_TEXT            = 0xFF1D1D1B;
BUTTON_TEXT_HOVER      = 0xFFD97757;
TEXT_PRIMARY           = 0xFF1D1D1B;
TEXT_SECONDARY         = 0xFF666362;
TEXT_TERTIARY          = 0xFF999795;
LOGO_TEXT              = 0xFF1D1D1B;
LOGO_ACCENT            = 0xFFD97757;
DIVIDER                = 0x25A09D93;
SHADOW                 = 0x08000000;
```

Background:

- Vertical gradient top -> bottom.
- 30 particles, deterministic `new Random(42)`, normalised positions `0..1`.
- Particle speed: `speedX = (rand-0.5)*0.08*0.3*0.01`,
  `speedY = (rand*0.3+0.2)*0.08*0.01`.
- 15% accent particles; others `PARTICLE`.
- Dot pulse `sizeMod = 0.7 + 0.3*sin(phase+offset)`, size `p.size*2.5*sizeMod`, min 1 px.
- Decorative horizontal lines: spacing `max(40, height/12)`, margin `width/6`, sine ±3 px,
  `DIVIDER @ 0.3`.
- Vignette `0xFFF0EEE5 @ 0.5`, only top/bottom eighths.
- `tick()` advances `animationPhase += 0.02`, wrap at 2π.

Logo:

- `"KURUMA"` at `(centerX, y)`, scale 4.0, centred, shadow at y+1.
- Divider width 40 at `y+42`; centre 20 px accent, 10 px fading ends.
- `"V I S U A L S"` at `(centerX, y+50)`, scale 1.0, centred, `LOGO_ACCENT @ 0.9`.
- Tagline at `y+66`, `TEXT_TERTIARY @ 0.7`.
- Breathing `breathPhase += 0.03` per tick; `0.85 + 0.15*sin`.
- Main text `LOGO_TEXT`; shadow `ACCENT @ alpha*0.08*breath`.

Buttons:

- Hover animation 200 ms decelerate.
- Background lerp from transparent to `BUTTON_BACKGROUND_HOVER`.
- 1 px border lerp; 1 px corner insets to approximate rounded corners.
- Hover accent bar 2 px wide, 50% height, left edge.
- Text lerp; centred with `(height-9)/2`; shifts right 2 px on hover.
- Hit test inclusive min, exclusive max.

Footer:

- Right: version at `width - versionWidth - 8`, `TEXT_TERTIARY @ alpha*0.6`.
- Left: Minecraft version at x=8, `TEXT_TERTIARY @ alpha*0.4`.
- Divider `(8, footerY-6) -> (width-8, footerY-5)`, `DIVIDER @ alpha*0.5`.

Fade-in: 500 ms decelerate on open.

### 14.4 Loading screens

Custom loading screens are controlled by `MainMenuService.isCustomLoadingScreenEnabled()`.

| Hook | Injection | Custom renderer |
|---|---|---|
| `SplashOverlayMixin` | `SplashOverlay.render` HEAD cancellable | `KurumaSplashRenderer` |
| `ConnectScreenMixin` | `ConnectScreen.render` HEAD cancellable | `KurumaLoadingScreenRenderer.renderConnect` |
| `DownloadingTerrainScreenMixin` | `DownloadingTerrainScreen.render` HEAD cancellable | `KurumaLoadingScreenRenderer.renderTerrain` |

Rules:

- If core is not ready, service missing, or toggle false -> vanilla.
- Custom screens use the same cream/orange palette, logo and progress bar.
- No hardcoded English strings; all text localised.
- Progress must reflect real loading progress; do not fake 100%.

### 14.5 Title-screen hook

`TitleScreenMixin` at `init` HEAD, cancellable:

1. `KurumaRuntime` not ready -> vanilla.
2. `MainMenuService` missing -> vanilla.
3. `isEnabled()` false -> vanilla.
4. `open()` false -> vanilla.
5. `open()` true -> cancel vanilla init.

One-shot WARN for each fallback reason. No crash, no blank screen.

### 14.6 Config

`config/kuruma/client.json`:

```json
"mainmenu": {
  "enabled": true,
  "customLoadingScreen": true
}
```

- Both persist.
- Both have UI controls in the Strange Visuals menu (Theme 1/2 Home or a Main Menu section).
- Defaults: true/true.
- If the module is absent, the keys are preserved but unused.
- No field is hardcoded true in code; the default comes from config/schema.

### 14.7 Main menu acceptance

- Clean launch shows the custom menu with sound off.
- All five buttons work; Strange Visuals Menu opens the active GUI theme.
- ESC does not close.
- Toggle off + restart -> vanilla title screen.
- Toggle loading screen off -> vanilla splash/connect/terrain.
- Removing the mainmenu module -> vanilla, no crash.
- en_us/ru_ru complete; no hardcoded strings.
- No missing texture/font.

---

## 15. Feature catalogue — the 50-feature contract

### 15.1 Counts

| Slice | Features | Runtime settings |
|---|---:|---:|
| Client-side feature classes | 29 (28 Soup + `StyleSwitcher`) | 283 + 2 |
| HUD-side feature classes | 21 | 165 |
| **Total** | **50** | **450** |

The 49 Soup features are exactly the current `limbo` feature set. `StyleSwitcher` (F004) is the
Strange Visuals extension that restores the legacy style layer. The legacy registry counted the same
50 features / 450 settings; the new build closes that record.

### 15.2 Feature list

| ID | Feature class | Category | Module |
|---|---|---|---|
| `fakeplayer` | `FakePlayerFeature` | `CLIENT` | `features-client` |
| `keybind` | `KeyBindFeature` | `CLIENT` | `features-client` |
| `language` | `LanguageFeature` | `CLIENT` | `features-client` |
| `style` | `StyleSwitcherFeature` | `CLIENT` | `features-client` |
| `theme` | `ThemeFeature` | `CLIENT` | `features-client` |
| `armor` | `ArmorFeature` | `HUD` | `features-hud` |
| `bossbars` | `BossBarsFeature` | `HUD` | `features-hud` |
| `consumable` | `ConsumableFeature` | `HUD` | `features-hud` |
| `cooldowns` | `CoolDownsFeature` | `HUD` | `features-hud` |
| `crosshair` | `CrosshairFeature` | `HUD` | `features-hud` |
| `gps` | `GpsFeature` | `WORLD` | `features-hud` |
| `hotbar` | `HotBarFeature` | `HUD` | `features-hud` |
| `hotkeys` | `HotKeysFeature` | `HUD` | `features-hud` |
| `icons` | `IconsFeature` | `HUD` | `features-hud` |
| `inventory` | `InventoryFeature` | `HUD` | `features-hud` |
| `itemoverlay` | `ItemOverlayFeature` | `HUD` | `features-hud` |
| `moduleslist` | `ModulesListFeature` | `HUD` | `features-hud` |
| `nofire` | `NoFireFeature` | `HUD` | `features-hud` |
| `notifications` | `NotificationsFeature` | `HUD` | `features-hud` |
| `playerinfo` | `PlayerInfoFeature` | `HUD` | `features-hud` |
| `potions` | `PotionsFeature` | `HUD` | `features-hud` |
| `scoreboard` | `ScoreBoardFeature` | `HUD` | `features-hud` |
| `tablist` | `TabListFeature` | `HUD` | `features-hud` |
| `targethud` | `TargetHudFeature` | `HUD` | `features-hud` |
| `trinket` | `TrinketFeature` | `OTHER` | `features-hud` |
| `watermark` | `WatermarkFeature` | `HUD` | `features-hud` |
| `ambientparticles` | `AmbientParticlesFeature` | `PARTICLES` | `features-client` |
| `aspectratio` | `AspectRatioFeature` | `OTHER` | `features-client` |
| `balancer` | `BalancerFeature` | `MCTIERS` | `features-client` |
| `blockhighlight` | `BlockHighLightFeature` | `VISUALS` | `features-client` |
| `bright` | `BrightFeature` | `WORLD` | `features-client` |
| `chinahat` | `ChinaHatFeature` | `VISUALS` | `features-client` |
| `endcrystal` | `EndCrystalFeature` | `OTHER` | `features-client` |
| `fog` | `FogFeature` | `WORLD` | `features-client` |
| `friendstargetrender` | `FriendsTargetRenderFeature` | `VISUALS` | `features-client` |
| `handsshader` | `HandShaderFeature` | `VISUALS` | `features-client` |
| `handtweaks` | `HandTweaksFeature` | `OTHER` | `features-client` |
| `hitboxes` | `HitboxesFeature` | `VISUALS` | `features-client` |
| `hitbubbles` | `HitBubblesFeature` | `PARTICLES` | `features-client` |
| `hitparticles` | `HitParticlesFeature` | `PARTICLES` | `features-client` |
| `hitsounds` | `HitSoundsFeature` | `OTHER` | `features-client` |
| `jumpcircles` | `JumpCirclesFeature` | `VISUALS` | `features-client` |
| `killeffect` | `KillEffectFeature` | `OTHER` | `features-client` |
| `light` | `LightFeature` | `WORLD` | `features-client` |
| `nameprotect` | `NameProtectFeature` | `OTHER` | `features-client` |
| `targetrender` | `TargetRenderFeature` | `VISUALS` | `features-client` |
| `time` | `TimeFeature` | `WORLD` | `features-client` |
| `totemparticles` | `TotemParticlesFeature` | `PARTICLES` | `features-client` |
| `totempop` | `TotemPopFeature` | `HUD` | `features-client` |
| `trails` | `TrailsFeature` | `VISUALS` | `features-client` |

Exact settings, defaults, ranges, options and visibility predicates are in **Appendix A**. Do not
copy counts from this table into code; use Appendix A.

### 15.3 Enablement and binds

- Always enabled at freeze: `keybind`, `language`, `theme`, `style`.
- Every other feature defaults disabled.
- `showEnable=false` for always-on features; no enable checkbox.
- All features bindable except `targetrender` and `friendstargetrender` (they are passive renderers).
- Default bind: `features.<id>.bind = -1`; no default module binds except `keybind.openmenu = 0`.
- Bind dispatch: press only; no toggle while a screen is open; skip text fields; no repeat.
- `keybind` feature owns the `openmenu` setting; `hooks` reads it. The keybind registration itself
  lives in `hooks`, so removing `features-client` does not remove the ability to open the menu.

### 15.4 HUD elements

The 16 draggable/positioned elements and 1 trinket overlay are listed in §12.2. The 4 non-element
HUD features (`icons`, `itemoverlay`, `nofire`, `tablist`) stay native.

HUD positions persist by surface id. Disabling a feature does not delete its position. Re-enabling
restores it.

### 15.5 Feature quality rules

- Every setting must affect behaviour or visuals. A setting that nothing reads is a defect.
- Every feature must have a visible effect when enabled, or it is pure logic with a documented
  reason (e.g. `keybind`, `language`, `style`).
- No fake feature: no `return` stub, no “TODO later” in a registered feature.
- A feature that cannot be completed on 1.21.11 must be marked `BLOCKED` in `PARITY_MATRIX.md`,
  removed from the default feature registry, and documented; it must not silently do nothing.
- Cross-feature behavior goes through API services. No feature imports another feature.
- No feature writes another feature’s settings.
- No feature holds a static `Minecraft` instance beyond the client singleton.

---

## 16. Hooks and mixins — exact

### 16.1 Mixin list

`kuruma_hooks.mixins.json` client mixins:

```text
BossBarHudMixin
ClientPacketListenerMixin
ClientLevelDataMixin
ClientLevelMixin
ClientLevelSoundMixin
EndCrystalRendererMixin
FogRendererMixin
GameRendererMixin
GuiGraphicsAccessor
GuiGraphicsMixin
GuiMixin
ItemInHandRendererMixin
KeyboardHandlerMixin
LevelRendererBlockHighlightMixin
LightTextureMixin
LivingEntityMixin
MinecraftMixin
MouseHandlerMixin
ScreenEffectRendererMixin
SpectatorGuiMixin
StringDecomposerMixin
TitleScreenMixin
SplashOverlayMixin
ConnectScreenMixin
DownloadingTerrainScreenMixin
ChatScreenMixin
```

`kuruma_features_hud.mixins.json`:

```text
PlayerTabOverlayMixin
```

`kuruma_devtools.mixins.json` (debug only):

```text
GameRendererMixin
GuiMixin
```

Mixins must have `required: true`, `minVersion: "0.8.7"`, `compatibilityLevel: "JAVA_21"`, and
`defaultRequire: 1`.

### 16.2 Injection rules

- Cancel vanilla only at `HEAD` and only after the corresponding service/feature check succeeds.
- Mixins contain no feature state. They query `KurumaRuntime.services()` or a static accessor that
  resolves the service.
- Every optional lookup has a one-shot WARN/DEBUG guard. Do not log per frame.
- No allocations in the injected method beyond what vanilla already does.
- No `@Redirect` unless the target has no cancellable injection point; document why.
- No `@Accessor`/`@Invoker` unless an access widener cannot express it; prefer the access widener.
- No mixin may import a concrete theme, feature, mainmenu or core implementation.
- A failed injection must fail the build, not silently disable a feature.

### 16.3 Keybind

- Keybind registration lives in `hooks` (`KurumaHooks.onInitializeClient`), not in
  `features-client`.
- Key: `key.kuruma.open_menu`; category `key.category.kuruma`; default `GLFW_KEY_0`.
- On press: if `KurumaRuntime` ready and no screen open, read `keybind.openmenu` and open the menu.
- If the `keybind` feature or its setting is unavailable (feature module removed), use the default
  `GLFW_KEY_0`; the key must still open the menu.
- Toggle behavior: pressing the key while the Strange Visuals menu is open closes it.
- Localise the keybind name/category in `en_us` and `ru_ru`.

### 16.4 HUD drag and editor

- `ChatScreenMixin` forwards `mouseClicked`/`mouseReleased`/`mouseDragged` to
  `HudPositionService`/`HudRenderService` so HUD elements can be dragged with chat open.
- `MenuScreen` (Theme 1/2) calls `HudRenderService.renderDraggingOverlay` after the theme renderer,
  so drag lines are above the menu.
- Drag starts on left button only; reverse registration order wins; `canDrag=false` elements are
  skipped.
- Snap radius 3 px to other element edges and screen centre; draw white alignment lines.
- Clamp to screen bounds; save position on release; debounce persistence.
- Do not use an 80×20 fallback hitbox; measure the element before hit-testing. If measurement is not
  available, skip the drag instead of grabbing the wrong area.

### 16.5 Vanilla HUD suppression

Use the service bitmask from §8.8. Features set flags in `onEnable`/`onDisable`. A failed feature
must clear its flags in the failure path. The mixin must not read `FeatureCatalog` by string.

---

## 17. Devtools and debug API — exact

### 17.1 Release isolation

`devtools` is debug-only. It is not in the release bundle. Release must not contain the HTTP server,
MCP, frame log, screenshot endpoint, debug commands or debug overlay.

### 17.2 HTTP server

| Item | Value |
|---|---|
| Bind | `127.0.0.1` only |
| Port | `8765` default; `-Dkuruma.debug.api.port` override |
| Token | `-Dkuruma.debug.api.token`; else `Long.toHexString(SecureRandom.nextLong())` |
| Header | `X-Kuruma-Token` |
| Query | `?token=<value>` |
| Unauthenticated | `GET /health` only |
| Disable | `-Dkuruma.debug.api=false` |
| Threads | 2 daemon threads `kuruma-debug-api` |
| Client-thread timeout | 5 s |
| CORS | localhost only; do **not** use `Access-Control-Allow-Origin: *` |
| TLS | none; localhost only |

Startup log:

```text
Kuruma debug API: http://127.0.0.1:8765 token=<token>
Kuruma frame log: <absolute path>
```

### 17.3 Endpoints

| Method / path | Auth | Response |
|---|---|---|
| `OPTIONS *` | no | `204` + CORS |
| `GET /health` | no | `{"ok":true,"variant":"debug","frameLog":"..."}` |
| `GET /` | yes | endpoint index |
| `GET /state` | yes | state object |
| `POST /command` | yes | command result |
| `GET /logs?limit=200` | yes | `{"ok":true,"sequence":...,"lines":[...]}` |
| `POST /mcp` | yes | JSON-RPC 2.0 |

Error shape:

```json
{ "ok": false, "error": "message" }
```

`/state` must include:

```json
{
  "ok": true,
  "frame": 0,
  "fps": 0.0,
  "frameMs": 0.0,
  "screen": "none",
  "guiScale": 2,
  "guiWidth": 427,
  "guiHeight": 240,
  "theme": "Dark",
  "primaryClientColor": -1,
  "styles": { "gui": "kuruma_gui_theme_1", "hud": "kuruma_hud_theme_1" },
  "frameLog": "<absolute path>",
  "logSequence": 0,
  "frustum": { },
  "player": { },
  "fireOverlay": { },
  "features": [ ]
}
```

`features[]` entries include id, category, enabled, bindable, bind, and settings with id, type,
visible, isDefault, value, and for dynamic select the current option id + available ids.

### 17.4 Commands

```text
open_menu, close_menu, menu_tab, text, hide_gui, raw_pose, gui_bounds,
ghost_raw, panel_batch, text_batch, frustum_reset, trail_cull,
clear_chat, clear_toasts, hit_result, clouds, vanilla_particles,
set_setting, set_feature, set_bind, select_slot, server_command,
tablist, friend, client_user, client_players, target, target_use,
target_hit, click, key, use_item, attack, jump, totem, move,
perspective, screenshot, logs, state, open_chat, open_inventory
```

Rules:

- All commands execute on the Minecraft client thread.
- `set_setting` supports all setting types, including `DYNAMIC_SELECT` and `MULTI_SELECT`.
- `set_feature` persists; `set_bind` persists; `set_setting` persists.
- `screenshot` writes a PNG asynchronously to `config/kuruma/debug/screenshots/`; response includes
  the absolute path and `pending: true` until the next frame writes it.
- `menu_tab` supports `home`, `personal`/`stats`, `features`, `search` with a query.
- Unknown command -> `{"ok":false,"error":"unknown command"}`.

### 17.5 MCP

`POST /mcp` implements JSON-RPC 2.0:

```text
initialize
tools/list
tools/call
ping
notifications/initialized
```

Tools:

```text
kuruma_get_state
kuruma_open_menu
kuruma_close_menu
kuruma_open_chat
kuruma_set_setting
kuruma_set_feature
kuruma_set_bind
kuruma_select_slot
kuruma_server_command
kuruma_click
kuruma_key
kuruma_screenshot
kuruma_get_logs
```

Protocol version `2024-11-05`; server name `kuruma-debug`; version `0.1.0`. Unknown tool -> `-32602`;
unknown method -> `-32601`.

### 17.6 Frame log

One line per frame:

```text
frame=2747 fps=60.4 dt_ms=16.561 screen=... gui_scale=2 gui=427x240
```

- File `config/kuruma/debug/frames.log`.
- Truncate on start.
- Flush every 60 frames.
- Console INFO throttled to 1/second.
- `-Dkuruma.debug.frames=false` disables file writing, keeps in-memory ring.

### 17.7 Recommended test loop

1. Launch the debug bundle.
2. Read the token from `latest.log`.
3. `GET /state` -> confirm core ready.
4. `open_menu` -> confirm screen.
5. `menu_tab` / `set_setting` / `click` -> reach the state.
6. `screenshot` -> wait for the file.
7. `GET /logs` -> check for errors.
8. Compare with the golden; record the diff.
9. Repeat for every state in §20.

---

## 18. Localisation, assets and provenance

### 18.1 Localisation

- Every visible string comes from `LocalizationService`; no hardcoded English in Java.
- `en_us.json` and `ru_ru.json` are complete for:
  - feature names/descriptions;
  - every setting name/description;
  - enum option labels;
  - categories;
  - GUI theme names/descriptions;
  - HUD theme names/descriptions;
  - main menu, loading screen, keybind category;
  - all error/degraded/empty states;
  - all debug/test-only strings that appear in UI.
- Missing key policy: render the key, not an empty string; log WARN once per missing key in debug.
- No string concatenation for user-facing text; use placeholders (`%s`, `%d`).
- Cyrillic is supported by the font atlas; other scripts fall back to `?`. Document this.

### 18.2 Fonts

- Inter regular + Inter Bold, SIL OFL 1.1, `https://rsms.me/inter/`.
- Sizes 8–24 as listed in §8.4.
- Atlases generated offline by `tools/FontAtlasGenerator.java`; no AWT at runtime.
- Keep the generator and `tools/fonts/README.md` in the repo.
- Do not ship `.otf` at runtime unless the generator needs them in `tools/`; runtime uses PNG+JSON.

### 18.3 Textures

- Each module owns its textures under `assets/<module_id>/textures/...`.
- No theme reads another theme’s textures. No feature reads a theme’s textures.
- Shared vanilla icons that must be identical across themes may live in `render` or be duplicated
  deliberately; document the choice.
- White-RGB + alpha masks for additive blending; opaque grayscale for `ONE, ONE_MINUS_SRC_COLOR`
  trails; do not square glow under additive.
- No broken paths, no dead images, no duplicate filenames with different content.
- Every runtime texture must be referenced by code or a shader; unreferenced textures fail the
  asset audit.

### 18.4 Sounds

- 16 hit sounds, 7 kill sounds, 2 module sounds, GUI sounds, trinket sounds.
- `sounds.json` entries must resolve; no missing `.ogg`.
- The 25 OGGs that are byte-identical to legacy may be reused after provenance review.
- No sound plays during automated tests (client sound off).

### 18.5 Shaders

- Core shaders under `assets/kuruma/shaders/core/`.
- Hand shaders under `assets/kuruma_features_client/shaders/hand/`.
- JSON `vertex`/`fragment` references and `#moj_import` namespaces must match the actual resource
  namespace.
- No `minced:` or `holo_core:` namespaces in the new build.
- No dead shader files.
- Warm up pipelines once; log degraded state.

### 18.6 Licences and provenance

- Project metadata: `All-Rights-Reserved`.
- Inter: SIL OFL 1.1; include the licence text.
- Soup assets: owner-approved port scope; the source distribution does not declare a per-asset
  licence. Add `THIRD_PARTY_NOTICES.md` with the exact provenance table and mark unresolved items as
  owner decisions. Do not claim a licence you do not have.
- Every ported constant/asset in `PARITY_CONSTANTS.md`/`ASSET_INVENTORY.md` must have a source and a
  reason.

---

## 19. Performance — budget and evidence

### 19.1 Budget

| Metric | Budget |
|---|---|
| HUD CPU | `< 0.5 ms/frame` |
| HUD GPU | `< 2 ms at 1080p` |
| HUD draw calls | `1–2` per pipeline where scissor is unchanged |
| Blur | only `1/4–1/8` downsample, dirty regions only |
| VRAM | `< 256 MB` |
| Hot-path allocations | `0` per frame |
| FPS | `144+` on a mid-range GPU at 1080p; `60+` at 4K with effects |
| Draw calls | one per pipeline per frame where possible |
| Post effects | at most one full-screen pass per effect per frame |

“Hit the hardware” means **GPU-bound**, not CPU-bound. CPU prepares the frame with minimum work; the
GPU is limited by fill rate. Do not trade visual quality for FPS.

### 19.2 Measurement protocol

- Uncapped frame time, not a 120 FPS-capped run.
- Interleaved ABBA phases: 8×30 s or 6×40 s; at least 24k samples per mode.
- Report mean, median, p95, min/max, sample count, resolution, GUI scale, scene, mod set, JVM flags.
- GPU time via `GpuQuery` (`CommandEncoder.timerQueryBegin/End`).
- CPU/allocations via JFR or Spark:
  - `jdk.ExecutionSample#period=1ms`
  - `jdk.ObjectAllocationSample#throttle=1000/s`
- Draw calls via own counter; VRAM via sum of FBO/texture sizes.
- Dedicated-server benchmark: vanilla 1.21.11 server in a separate JVM (offline, superflat,
  view-distance 16), client connects to `127.0.0.1`; removes integrated-server tick CPU.
- Test on the **secondary monitor**, sound off. Goldens at 854×480 physical, GUI scale 2
  (427×240 logical). Performance at 1920×1080, 2560×1440, 3840×2160.
- Reject a change unless pixel parity is exact and the frame-time gain is consistent across pairs.
- Do not report a gain from a single pair or a noisy run.

### 19.3 Optimization order

1. Remove draw calls.
2. Reduce overdraw.
3. Remove allocations.
4. Simplify math.
5. Stop when GPU-bound.

Do not micro-optimise Java before the draw-call/overdraw budget is met.

### 19.4 Known rejected optimizations

These were measured in `limbo` and rejected. Do not reintroduce them without new, clean A/B evidence:

- per-row GUI `hud_strata`;
- `gui_raw_pose` bypass;
- `line_batch` 39 solid states;
- `solid_batch` union;
- lines packed into SDF panel;
- `ghost_mesh` raw writer;
- `hud_merge` global collector;
- `hud_text_merge` deferred text;
- `line_union`;
- direct-mapped bounds cache;
- scoreboard text batching (inside noise);
- target-render conservative frustum cull;
- UV-free ghost pipeline;
- ModulesList side-line batch.

### 19.5 Accepted evidence to preserve

Use the `limbo` evidence as the starting baseline and re-measure on the new build:

| Change | Result |
|---|---|
| GUI bounds cache | `5.0910 ms` cached vs `5.2031 ms` recompute |
| Merged SDF fill/outline | `3.6410 ms` vs `3.7683 ms`; `-18.4%` GlRenderPass allocations |
| ModulesList panel batch | `4.1009 ms` vs `4.7909 ms`; conservative `~8%` |
| ModulesList text batch | `~1.6%` combined |
| Trails frustum culling | `1.0181 ms` vs `0.8489 ms`; `16.6%` |
| Direct GUI vertex transform | `0.6139 ms` vs `0.6222 ms`; `1.33%` |
| HUD total after changes | singleplayer `4.2629 ms` visible vs `3.3987 ms` hidden |

These are reference numbers, not claims for the new build. Re-measure and record.

---

## 20. Testing and golden protocol

### 20.1 Unit tests

Required:

- settings: boolean/int/float/double/string/enum/keybind/color/multi-color/multi-select/dynamic
  select/group/button validation, clamping, reset, visibility, listeners;
- `MultiColor` exactly 4 slots; `MultiSelect` ordered/immutable/subset validation;
- config round-trip for every type; unknown keys preserved; corrupt file backup; newer schema
  read-only; migration map;
- theme registry duplicate/blank/null rejection; ordered snapshot;
- style service: available lists, active/default, unknown id fallback, listeners;
- HUD registry duplicate/blank/null; renderer lookup; native fallback; unknown surface;
- feature manager: duplicate id, freeze, default-on, 3-strike failure, bind dispatch;
- service registry: duplicate, null, lazy, freeze, missing `require`;
- main menu layout math: button width/height/spacing/start Y/logo/footer/divider;
- colour picker geometry: `heightFor(33) == 154`, `heightFor(11) == 142`, `heightFor(0) == 112`;
- theme state capture/restore;
- `HudBounds`/`GuiBounds` floor/ceil/inverted-Y math.

### 20.2 Integration tests

- `gradlew build` green.
- `verifyBundle` and `verifyDebugBundle` green.
- Clean client launches with the release bundle; no devtools classes loaded.
- Clean client launches with the debug bundle; `/health` responds.
- Remove each optional module one at a time; the remaining graph builds and launches with the
  documented fallback.
- Remove all GUI themes: `NoThemeScreen` visible, no crash.
- Remove `mainmenu`: vanilla title screen, no crash.
- Remove `features-client`: keybind still opens the menu (if themes present), no crash.
- Switch GUI/HUD themes at runtime and restart.
- Corrupt `client.json`: backup + defaults + no crash.
- Unknown style id: fallback + WARN.
- Unknown HUD element position: preserved, not rendered, no crash.

### 20.3 Golden capture protocol

| Item | Value |
|---|---|
| Reference | Soup Visuals 3.0.0-beta on 1.21.4, same scene |
| Candidate | Strange Visuals on 1.21.11, same scene |
| Resolutions | 854×480, 1920×1080, 2560×1440, 3840×2160 |
| GUI scales | 1, 2, 3 |
| Languages | `en_us`, `ru_ru` |
| Format | PNG, no compression |
| Scene | one fixed world/seed/time/weather/player/inventory/effects/target/scoreboard/tablist |
| Input state | same hover/drag/open screen |
| Sound | off |
| Monitor | secondary |

Storage:

```text
tests/golden/soup-1.21.4/<resolution>/<gui-scale>/<feature>/<state>.png
tests/golden/kuruma-1.21.11/<resolution>/<gui-scale>/<feature>/<state>.png
tests/diff/<feature>/<state>.png
tests/evidence/<run-id>/
```

Per feature capture set:

- disabled;
- enabled with defaults;
- hover;
- drag (HUD);
- extreme setting values;
- each option/mode;
- empty/error state.

GUI capture set:

- main screen;
- each category;
- each card collapsed/expanded;
- each setting type;
- search idle/typing/results/empty;
- Home;
- Stats;
- tooltip;
- colour picker;
- multi-colour;
- multi-select;
- string editing;
- drag/alignment lines;
- Theme 2 equivalents.

HUD capture set:

- full HUD;
- each element alone;
- hidden HUD;
- chat open;
- GUI open;
- TargetHUD 2D/3D;
- particles/links;
- Theme 2 equivalents.

### 20.4 Diff rules

- Mod pixels: RGB threshold **0**, alpha threshold **0**.
- Vanilla-dependent pixels: compare against a vanilla 1.21.11 baseline; mod overlay compared
  separately.
- Fonts: exact atlas, size, weight, baseline, line height, tracking.
- Animations: frame-by-frame at fixed times; timing/easing/direction exact.
- Any render-changing change requires a diff. A changed diff requires an ADR.
- Golden updates only with a new genuine reference and owner approval. Never “fit” the reference to
  the code.
- `PARITY_MATRIX` status changes only after a green diff.

### 20.5 Performance evidence

- ABBA pairs, mean/median/p95, sample count.
- Before/after frame time, FPS, draw calls, allocations, VRAM.
- JFR/Spark profile for allocation claims.
- Screenshot of the scene and the exact settings.
- Record rejected optimizations too.

### 20.6 Evidence naming

```text
tests/evidence/<yyyyMMdd-HHmmss>-<phase>-<topic>/
  README.md          (what was tested, commit, toolchain, resolution, scene)
  frame-before.log
  frame-after.log
  profile.jfr
  screenshots/
  diff/
  metrics.json
```

No evidence, no claim. Do not write “optimized” or “parity” without a path to the evidence.

### 20.7 Test matrix summary

| Area | States |
|---|---|
| Feature catalogue | 50 features × disabled/default/extreme |
| GUI Theme 1 | idle/hover/each tab/each widget/search/home/stats/picker/tooltip/drag |
| GUI Theme 2 | same |
| HUD Theme 1 | 17 surfaces × default/options/hidden/chat/GUI |
| HUD Theme 2 | same |
| StyleSwitcher | default/switch/persist/invalid/remove module |
| Main menu | enabled/disabled/loading on/off/remove module |
| Config | fresh/migrate/corrupt/read-only/profile |
| Hooks | vanilla suppression on/off, keybind, title screen, drag |
| Performance | 1080p/1440p/4K, HUD visible/hidden, all features on/off |

---

## 21. Build, bundle and release

### 21.1 Commands

```bash
./gradlew.bat build
./gradlew.bat check
./gradlew.bat verifyBundle verifyDebugBundle
./gradlew.bat :modules:api:test
./gradlew.bat :modules:core:test
./gradlew.bat :modules:render:test
./gradlew.bat :modules:features-client:test
./gradlew.bat :modules:features-hud:test
```

Expected: `BUILD SUCCESSFUL`, no new warnings, both bundles produced, both verifiers pass.

### 21.2 Release checklist

- [ ] Release bundle contains 11 modules; no devtools.
- [ ] Debug bundle contains 12 modules; devtools present.
- [ ] Root metadata includes every nested dependency.
- [ ] No duplicate classes/resources.
- [ ] All mixin configs present.
- [ ] All `kuruma_*` dependencies resolve.
- [ ] Clean client launches release bundle.
- [ ] No debug API port open in release.
- [ ] No per-frame log file in release.
- [ ] No `System.out`/per-frame INFO.
- [ ] Version `0.1.0` consistent.
- [ ] `THIRD_PARTY_NOTICES.md` present.
- [ ] `README.md` points to this prompt and the reference branches.

### 21.3 CI

At minimum:

```text
./gradlew build check
```

Plus a clean-client smoke job (headless launch or a scripted client launch) and the static gates in
§22. Golden/perf jobs require a GPU runner; if unavailable, they are run locally and evidence is
committed.

---

## 22. Coding standards and sterility law

### 22.1 Language and style

- Java 21; records for immutable DTOs; `final` classes unless extension is designed.
- No wildcard imports. No unused imports/fields/parameters.
- Public API types have type-level JavaDoc; parameters/returns use `@Nullable`/`@NotNull`.
- JavaDoc examples must compile; never reference a method that does not exist.
- Package names lowercase; class names UpperCamel; methods lowerCamel; constants UPPER_SNAKE.
- Stable ids lowercase snake; display names localised, never used as ids.
- UTF-8 everywhere; no mojibake/U+FFFD.
- No `System.out`; use the logging facade.
- No `printStackTrace`; log with context.

### 22.2 Forbidden patterns

- `import dev.kuruma.core.*` from hooks/themes/features/mainmenu.
- `import dev.kuruma.themes.*` from core/hooks/features/mainmenu.
- `import dev.kuruma.features.*` from core/hooks/themes.
- Feature-to-feature or theme-to-theme imports.
- `Class.forName`, `getDeclaredMethod`, `getDeclaredField`, `.invoke(...)`, `setAccessible(true)`.
- String class names for cross-module access.
- Split packages: a module publishing into another module’s package.
- Gradle `implementation(project(":modules:core"))` in a leaf.
- Fabric `depends` on an optional module from core/hooks.
- Registering a theme without renderers.
- Silent fallback with no log/marker.
- `catch (Exception ignored)`, `catch (IOException ignored)`.
- `return null` as “not implemented”.
- Sticky caching of a degraded implementation before services are ready.
- Public mutable static fields/collections, especially in interfaces.
- Non-volatile mutable static primitives read across threads.
- Unbounded caches.
- `SecureRandom` for non-security ids.
- Per-frame allocations of palettes/colours/snapshots/lambdas.
- Blocking IO/network/`Thread.sleep` on the client/render thread.
- Silent `InterruptedException` without re-interrupt.
- Hardcoded absolute/CWD-relative paths.
- Hardcoded English user strings.
- Cross-module resource references without a declared dependency.
- Dead binary resources, broken icon paths, header-only access wideners.
- TODO/FIXME in runtime registration without a tracked backlog entry.
- Empty theme/feature modules.
- Display names as runtime ids.
- `@Deprecated` without replacement/removal plan.
- Unchecked casts; use `type.cast(...)`.
- Constructor `this`-escape (registering listeners before construction completes).
- Unbounded `String.format`/concatenation in hot paths.

### 22.3 Allowed patterns

- `Optional.empty()` for normal lookup misses.
- `null` only where the contract explicitly permits it (`HudTheme.renderer` unsupported).
- One-shot `WARN`/`ERROR` with a `volatile boolean` guard.
- Visible degraded UI row/marker in debug.
- LRU `LinkedHashMap` with `removeEldestEntry` for caches (glyph cache 4096, colour interp 2048).
- Immutable snapshots produced by features, consumed by renderers.
- Async only through explicit futures with one-shot error reporting.
- Render-thread-only structures documented as such.

### 22.4 Static gates

Run these and require zero hits (or documented exceptions):

```bash
# forbidden cross-module imports
grep -R "^import dev.kuruma.core" modules/hooks modules/themes-* modules/features-* modules/mainmenu
grep -R "^import dev.kuruma.themes" modules/core modules/hooks modules/features-* modules/mainmenu
grep -R "^import dev.kuruma.features" modules/core modules/hooks modules/themes-* modules/mainmenu

# reflection
grep -R "Class.forName\|getDeclaredMethod\|getDeclaredField\|setAccessible(true)" modules

# ignored catches
grep -R "catch (.* ignored)" modules

# mutable static collections
grep -R "static\s\+\(?!final\)" modules

# hardcoded paths
grep -R "[A-Za-z]:\\\\\|/Users/\|/home/" modules

# encoding damage
grep -R "\xEF\xBF\xBD" modules

# TODO/FIXME in runtime surfaces
grep -R "TODO\|FIXME" modules/*/src/main/java
```

On Windows, use PowerShell `Select-String` equivalents; the gate is the zero-hit result, not the
tool.

### 22.5 Metadata agreement gate

For every module:

```text
set(Gradle project deps) ⊆ set(fabric.mod.json depends ∪ {fabricloader, minecraft, java})
set(code imports of dev.kuruma.*) ⊆ set(api ∪ own module ∪ allowed render)
```

Any mismatch is a defect.

### 22.6 TODO policy

A TODO/FIXME is allowed only if:

1. the limitation is real;
2. it is visible in JavaDoc or module metadata;
3. it does not masquerade as finished functionality;
4. the build stays green;
5. it has a tracked entry in `Docs/BACKLOG.md`.

No TODO in a registered theme, feature, screen or renderer that is presented as complete.

---

## 23. Phase plan and gates

Build in this order. Do not start a later phase before the previous gate passes.

At every gate: commit the phase with a descriptive message and push it to `origin/main`. Do not
rewrite `main` history; `origin/limbo` and `origin/legacy` are read-only references. A phase that is
not committed and pushed is not complete.

### Phase 0 — repository and toolchain

Deliverables:

- Gradle wrapper 9.8.1, root build, `buildSrc` plugin, `modules.json`.
- 12 module skeletons with `fabric.mod.json`, package roots, `build.gradle.kts`.
- `verifyBundle`/`verifyDebugBundle`.
- No gameplay code yet.

Gate:

- `gradlew build` green (empty modules allowed only for infrastructure, not for themes/features).
- Release/debug bundle structure verified.

### Phase 1 — API, settings, config

Deliverables:

- `api` contracts: feature, settings, service, theme, HUD, style, main menu, runtime accessor.
- Settings DSL + all types + validation + listeners.
- Config service, atomic writes, schema 2, migration, profiles.
- Unit tests for settings/config/registries.

Gate:

- All unit tests green.
- No concrete rendering/core code in `api`.

### Phase 2 — render stack

Deliverables:

- 12 pipelines, shaders, SDF panel/arc, text atlases, batching, scissor bridge, GUI widgets.
- Font generator and atlases.
- Infra screenshots for solid/SDF/text/arc.

Gate:

- Pipelines compile and render on a clean client.
- Text metrics match the atlas; baseline correct.
- No per-frame allocations in primitive batch paths.

### Phase 3 — core lifecycle

Deliverables:

- `KurumaCore` init/shutdown order, service registry, feature manager, theme registries, style
  service, HUD manager, positions, vanilla HUD service, menu service, config wiring.
- `KurumaRuntime` publish/freeze.
- No features/themes yet.

Gate:

- Core initializes with zero features/themes without crashing.
- Missing theme -> visible `NoThemeScreen`; missing HUD -> native fallback.
- Shutdown saves before disable.

### Phase 4 — features

Deliverables:

- 29 client feature classes (28 + StyleSwitcher shell) and 21 HUD feature classes.
- All settings/defaults from Appendix A.
- Native HUD fallbacks for 16 elements + trinket overlay.
- Feature tests.

Gate:

- 50 features / 450 settings registered.
- Defaults match Appendix A.
- No dead settings.
- HUD elements render natively; positions persist.

### Phase 5 — GUI Theme 1 + HUD Theme 1

Deliverables:

- Theme 1 complete (all pages, widgets, tooltip, picker, animations).
- HUD Theme 1 with 17 renderers.
- Golden captures and diffs.

Gate:

- Pixel diff 0 for mod pixels at 854×480/2x and 1920×1080/2x.
- All interactions work.
- HUD Theme 1 covers all 17 surfaces; no native fallback warnings.
- Frame time within noise of `limbo`.

### Phase 6 — Theme 2 + StyleSwitcher

Deliverables:

- GUI Theme 2 complete.
- HUD Theme 2 complete (17 surfaces).
- Dynamic select + `StyleSwitcherFeature`.
- Style rows in both themes.
- Switching/persistence/fallback tests.

Gate:

- Switch GUI/HUD at runtime; restart persists.
- Invalid id falls back.
- No empty options; no duplicate screens.
- Theme 2 complete; no missing feature/page/control.

### Phase 7 — main menu and loading screens

Deliverables:

- `mainmenu` module, provider, service, screen, background, logo, buttons, footer.
- Loading screen renderers and hooks.
- Config toggles and UI controls.
- `TitleScreenMixin`.

Gate:

- Custom menu appears with sound off.
- Buttons work; Strange Visuals Menu opens active theme.
- Toggles persist; module removal -> vanilla.
- No hardcoded strings.

### Phase 8 — devtools, goldens, performance

Deliverables:

- Debug API/MCP/frame log/screenshots/commands.
- Golden harness and full capture matrix.
- Performance A/B evidence.
- Release/debug bundles.

Gate:

- `/health`, `/state`, `/command`, `/logs`, `/mcp` work.
- Debug bundle only.
- Full test matrix green.
- Performance budget met or documented.

### Phase 9 — audit and handoff

Deliverables:

- `README.md`, `Docs/ARCHITECTURE.md`, `Docs/FEATURE_CATALOGUE.md`, `Docs/STYLE_SYSTEM.md`,
  `Docs/HUD_SYSTEM.md`, `Docs/MAIN_MENU.md`, `Docs/PERFORMANCE.md`, `Docs/TESTING.md`,
  `Docs/PARITY_MATRIX.md`, `Docs/PARITY_CONSTANTS.md`, `Docs/THIRD_PARTY_NOTICES.md`.
- Final evidence index.
- Handoff report.

Gate:

- §24 passes.
- Every claim has evidence.
- No stubs, no dead code, no missing assets.

---

## 24. Final acceptance checklist

### 24.1 Product

- [ ] 50 features registered: 29 client + 21 HUD, including `style`.
- [ ] 450 runtime settings; defaults/ranges/options match Appendix A.
- [ ] 2 complete GUI themes: Theme 1 (Soup default) + Theme 2 (Strange Visuals minimal).
- [ ] 2 complete HUD themes: Theme 1 (Soup default) + Theme 2 (Strange Visuals minimal).
- [ ] `StyleSwitcher` visible in both GUI themes; live switching; persistence; invalid fallback.
- [ ] Custom main menu + loading screens; toggle persistence; vanilla fallback.
- [ ] All 17 HUD surfaces implemented in both HUD themes.
- [ ] 4 non-element HUD features remain native and functional.
- [ ] No empty theme/feature modules.
- [ ] No registered feature/theme that renders nothing.

### 24.2 Visual

- [ ] Theme 1 pixel diff 0 vs genuine Soup for every captured state.
- [ ] HUD Theme 1 pixel diff 0 vs genuine Soup for every captured state.
- [ ] Fonts exact (atlas, size, baseline, line height, truncation).
- [ ] Animations exact (timing, easing, direction).
- [ ] No missing textures/sounds/shaders.
- [ ] No broken localisation keys.
- [ ] No vanilla HUD overlap when suppression is enabled.

### 24.3 Architecture

- [ ] Module graph matches §4; no forbidden imports.
- [ ] Metadata/Gradle/imports agree.
- [ ] No reflection, split packages, static mutable collections.
- [ ] Themes/features/mainmenu do not import core.
- [ ] Hooks do not import concrete themes/features/mainmenu/core.
- [ ] Optional modules are discoverable, never required.
- [ ] Provider law obeyed.
- [ ] Runtime lifecycle order exact.
- [ ] Save before disable.
- [ ] Config atomic, debounced, off-thread.
- [ ] Style selection has one source of truth (`styles`), no duplicate persistence.

### 24.4 Quality

- [ ] `gradlew build` green; zero new warnings.
- [ ] `verifyBundle`/`verifyDebugBundle` green.
- [ ] Unit + integration tests green.
- [ ] Clean release client launches.
- [ ] Clean debug client launches.
- [ ] Module add/remove scenarios pass.
- [ ] Corrupt config/unknown id/unknown element scenarios pass.
- [ ] Static gates zero hits.
- [ ] No TODO/FIXME in runtime surfaces.
- [ ] No dead code/assets/APIs.
- [ ] JavaDoc examples compile.

### 24.5 Performance

- [ ] HUD CPU < 0.5 ms/frame.
- [ ] HUD GPU < 2 ms at 1080p.
- [ ] 0 hot-path allocations.
- [ ] 1–2 draw calls per pipeline where possible.
- [ ] VRAM < 256 MB.
- [ ] 144+ FPS at 1080p; 60+ at 4K with effects (on the documented test hardware).
- [ ] ABBA evidence with mean/median/p95 and sample counts.
- [ ] No visual simplification used to reach the numbers.

### 24.6 Evidence

- [ ] Every visual claim has a screenshot/diff path.
- [ ] Every performance claim has a log/metrics path.
- [ ] Every phase has a gate report.
- [ ] `PARITY_MATRIX` statuses match evidence.
- [ ] `PARITY_CONSTANTS` entries have source/reason/status.
- [ ] `ASSET_INVENTORY` matches actual files.
- [ ] `THIRD_PARTY_NOTICES` complete or explicitly owner-pending.

### 24.7 Handoff report

Write `HANDOFF.md` with:

1. Commit hash and build commands.
2. Module list and bundle contents.
3. Feature/setting counts and any deviations.
4. Theme/HUD surface coverage.
5. Main menu/loading screen status.
6. Test evidence index.
7. Performance table.
8. Known gaps and their `BLOCKED`/`ACCEPTED` status.
9. Exact next steps for the refinement pass.

If any item is unchecked, the build is not done. Do not describe a partial build as complete.

---

# Appendix A — Feature catalogue: exact settings and defaults

Normative for feature ids, setting ids, types, defaults, ranges and options. Feature behaviour follows the named `origin/limbo` implementation and this prompt. Where a legacy registry entry differed from the 1.21.11 source, this appendix follows the 1.21.11 source and records the source-compatible default.

F004 is overridden by this prompt: the legacy registry row used display-name defaults and is not the new contract. All other rows are extracted from the 1.21.11 source and the legacy registry. If a row is found to be a transcription error relative to the actual source, **stop and report the exact row**; correct this appendix before implementation proceeds. Do not silently change a default in code.

## A.0 Counts

| Slice | Features | Runtime settings |
|---|---:|---:|
| Client-side | 29 (28 Soup + StyleSwitcher) | 283 + 2 |
| HUD-side | 21 | 165 |
| **Total** | **50** | **450** |

## F001 — Fake Player
Module `client` · Category `CLIENT` · Surface `pure logic + client entity render`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `autototem` | boolean | `false` | — | — |
| `regen` | boolean | `true` | — | — |
| `invisibility` | boolean | `false` | — | — |
| `armor` | multiselect | `[]` | Helmet, Chestplate, Leggings, Boots (`helmet`,`chestplate`,`leggings`,`boots`) | — |

## F002 — KeyBind
Module `client` · Category `CLIENT` · Surface `pure input logic`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `openmenu` | keybind | `0` (GLFW_KEY_0 / 48) | any GLFW key | always; display `0` |

## F003 — Language
Module `client` · Category `CLIENT` · Surface `pure logic`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `language` | enum/select | `EN_US` (“English”) | English (`en_us`), Русский (`ru_ru`) | always |

## F004 — StyleSwitcher
Module `features-client` · Category `CLIENT` · Surface `GUI/HUD style selection (Kuruma extension)`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `guistyle` | dynamic select | `kuruma_gui_theme_1` | `StyleService.availableGuiThemes()` | always; `persist(false)` |
| `hudstyle` | dynamic select | `kuruma_hud_theme_1` | `StyleService.availableHudThemes()` | always; `persist(false)` |

`guistyle` and `hudstyle` are views over `styles.gui` / `styles.hud`; the `styles` object is the only persisted source of truth.

## F005 — Theme
Module `client` · Category `CLIENT` · Surface `pure logic/theme service`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `thememode` | enum/select | `DARK` | Dark, Light, System, Custom (`DARK`,`LIGHT`,`SYSTEM`,`CUSTOM`) | — |
| `soft` | boolean | `false` | — | `thememode != CUSTOM` |
| `colormode` | enum/select | `SOLO` | Solo, Duo, Triple, Quartet | — |
| `clientcolor` | multicolor | `0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B` | 4 ARGB slots | — |
| `fadespeed` | float | `1.0` | `0.1..5.0` | `colormode != SOLO` |
| `mainguicolor` | color | `0xFF1A1A20` | ARGB | `thememode=CUSTOM` |
| `guirectcolor` | color | `0xFF1E1E24` | ARGB | `thememode=CUSTOM` |
| `guirectcolor2` | color | `0xFF22222A` | ARGB | `thememode=CUSTOM` |
| `rectcolor` | color | `0xFF1C1C22` | ARGB | `thememode=CUSTOM` |
| `rectdarkercolor` | color | `0xFF181820` | ARGB | `thememode=CUSTOM` |
| `textcolor` | color | `0xFFD4D4D8` | ARGB | `thememode=CUSTOM` |
| `descriptioncolor` | color | `0xFF878894` | ARGB | `thememode=CUSTOM` |

## F006 — Armor
Module `HUD` · Category `HUD` · Surface `HUD element kuruma_features_hud:armor, non-draggable auto hotbar overlay`

_No settings._

## F007 — Boss Bars
Module `HUD` · Category `HUD` · Surface `HUD element kuruma_features_hud:bossbars, non-draggable top-centre`

_No settings._

## F008 — Consumable
Module `HUD` · Category `HUD` · Surface `HUD element kuruma_features_hud:consumable, draggable`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `itemtypes` | multiselect | `[GOLDEN_APPLE, ENCHANTED_GOLDEN_APPLE, TOTEM, ENDER_PEARL]` | Snowball, Egg, Wind Charge, Golden Apple, Enchanted Golden Apple, Arrow, Spectral Arrow, Tipped Arrow, Totem, Chorus Fruit, Ender Pearl, Firework Rocket, Experience Bottle | — |
| `layout` | enum/select | `LINE` | Line, Column, Table (`LINE`,`COLUMN`,`TABLE`) | — |
| `showcount` | boolean | `true` | — | — |
| `scale` | float | `1.0` | `0.5..2.0` | scale |
| `showbackground` | boolean | `true` | — | — |

## F009 — Cooldowns
Module `HUD` · Category `HUD` · Surface `HUD element kuruma_features_hud:cooldowns, draggable`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `showheader` | boolean | `true` | — | — |
| `darkenheader` | boolean | `true` | — | `showheader` |

## F010 — HotBar
Module `HUD` · Category `HUD` · Surface `HUD element kuruma_features_hud:hotbar, non-draggable auto centre`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `statusbarsmode` | enum/select | `DEFAULT` | Default, Bars | — |
| `showbinds` | boolean | `false` | — | — |
| `barsglow` | boolean | `true` | — | `statusbarsmode=BARS` |
| `barstext` | boolean | `true` | — | `statusbarsmode=BARS` |
| `experiencebar` | boolean | `false` | — | `statusbarsmode=BARS` |

## F011 — Hotkeys
Module `HUD` · Category `HUD` · Surface `HUD element kuruma_features_hud:hotkeys, draggable`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `mode` | enum/select | `ALL` | Active, All (`ACTIVE`,`ALL`) | — |
| `showheader` | boolean | `true` | — | — |
| `darkenheader` | boolean | `true` | — | `showheader` |

## F012 — Inventory
Module `HUD` · Category `HUD` · Surface `HUD element kuruma_features_hud:inventory, draggable`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `showheader` | boolean | `true` | — | — |
| `darkenheader` | boolean | `true` | — | `showheader` |

## F013 — Modules List
Module `HUD` · Category `HUD` · Surface `HUD element kuruma_features_hud:moduleslist, draggable/right-anchored`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `sortmode` | enum/select | `LENGTH` | Length, Settings Count (`length`,`settings_count`) | — |
| `showbackground` | boolean | `true` | — | — |
| `lowercase` | boolean | `false` | — | — |
| `gradienttext` | boolean | `true` | — | — |
| `sideline` | boolean | `true` | — | — |
| `gradientsideline` | boolean | `true` | — | `sideline` |

## F014 — Notifications
Module `HUD` · Category `HUD` · Surface `HUD element kuruma_features_hud:notifications, non-draggable centered stack`

_No settings._

## F015 — Player Info
Module `HUD` · Category `HUD` · Surface `HUD element kuruma_features_hud:playerinfo, non-draggable bottom-left`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `position` | enum/select | `HORIZONTAL` | Horizontal, Vertical | — |
| `style` | enum/select | `SPLIT` | Mono, Split | — |
| `showbackground` | boolean | `true` | — | — |
| `coloredseparators` | boolean | `false` | — | Horizontal + Mono |
| `separatorgradient` | boolean | `false` | — | Horizontal + Mono + colored |
| `components` | multiselect | `[BPS, TPS, XYZ]` | BPS, TPS, XYZ | — |

## F016 — Potions
Module `HUD` · Category `HUD` · Surface `HUD element kuruma_features_hud:potions, draggable`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `showheader` | boolean | `true` | — | — |
| `darkenheader` | boolean | `true` | — | `showheader` |
| `romannumerals` | boolean | `false` | — | — |
| `coloredeffects` | boolean | `true` | — | — |

## F017 — ScoreBoard
Module `HUD` · Category `HUD` · Surface `HUD element kuruma_features_hud:scoreboard, draggable right-pinned`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `showheader` | boolean | `true` | — | — |
| `darkenheader` | boolean | `true` | — | `showheader` |

## F018 — Target HUD
Module `HUD` · Category `HUD` · Surface `HUD element kuruma_features_hud:targethud, draggable`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `style` | enum/select | `DEFAULT` | Default, Round | — |
| `displaymode` | enum/select | `TWO_D` | 2D, 3D | — |
| `livetime` | float | `1.0` | `0.0..5.0` | s |
| `scale` | float | `1.0` | `0.5..2.0` | scale |
| `backalpha` | float | `0.5` | `0.0..1.0` | alpha |
| `animationtype` | enum/select | `DECELERATE` | Decelerate, Linear, EaseInOut | — |
| `animationmode` | enum/select | `BOTH` | Scale, Fade, Both | — |
| `animationspeed` | float | `200.0` | `50.0..500.0` | ms |
| `anchor3d` | enum/select | `HEAD` | Head, Body, Feet | `displaymode=3D` |
| `xoffset3d` | float | `0.0` | `-100.0..100.0` | 3D only; px |
| `particles` | boolean | `true` | — | — |
| `particlespawnloc` | enum/select | `FACE` | Face, HP Bar | `particles` |
| `particlemode` | multiselect | `[]` | Stars, Hearts, Bloom, Glyph, Things, Blink, Coron, Dollar, Flame, Geometric, Snowflake, Logo, Virus, Legacy Logo, Sword, Cube, Pyramid, Network2D | `particles` |
| `particlecount` | float | `7.0` | `1.0..20.0` | count |
| `particlesize` | float | `6.0` | `4.0..10.0` | px |
| `particlespeed` | float | `3.0` | `1.0..10.0` | — |
| `particlemaxradius` | float | `50.0` | `20.0..100.0` | px |
| `particlelifetime` | float | `2.0` | `0.5..5.0` | s |
| `particlecolormode` | enum/select | `SYNC` | Sync, Custom | `particles` |
| `particlecolorcount` | enum/select | `SOLO` | Solo, Duo, Triple, Quartet | particles + Custom |
| `particlecolors` | multicolor | `0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B` | 4 ARGB | particles + Custom |
| `particlecoloranimation` | enum/select | `WAVE` | Wave, Vertex | particles + Custom |
| `linkdistance` | float | `50.0` | `10.0..150.0` | Network2D; px |
| `maxlinks` | float | `3.0` | `1.0..10.0` | Network2D; count |

## F019 — Watermark
Module `HUD` · Category `HUD` · Surface `HUD element kuruma_features_hud:watermark, draggable`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `style` | enum/select | `MONO` | Mono, Split | — |
| `showbackground` | boolean | `true` | — | — |
| `coloredseparators` | boolean | `false` | — | Mono |
| `separatorgradient` | boolean | `false` | — | Mono + colored |
| `clientinfo` | multiselect | `[]` | Icon, Client Name, Role, User | — |
| `systeminfo` | multiselect | `[FPS]` | FPS, Server IP, Ping, Memory, CPU | — |

## F020 — CrossHair
Module `HUD` · Category `HUD` · Surface `HUD element kuruma_features_hud:crosshair, static screen overlay`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `style` | enum/select | `CROSS` | Cross, Blob, Ring | — |
| `animationtype` | enum/select | `EASE_OUT` | Ease Out, Spring, Decelerate, Fast, Smooth, Balanced, Elastic, Bounce | Blob |
| `width` | float | `4.0` | `2.0..10.0` | Cross; px |
| `height` | float | `1.0` | `1.0..4.0` | Cross; px |
| `blobsize` | float | `6.0` | `4.0..16.0` | Blob; px |
| `blobthickness` | float | `2.0` | `1.0..5.0` | Blob; px |
| `outlinethickness` | float | `3.5` | `0.0..10.0` | Blob; px |
| `ringsize` | float | `18.0` | `15.0..30.0` | Ring; px |
| `ringthickness` | float | `0.3` | `0.1..0.5` | Ring |
| `ringroundness` | float | `0.15` | `0.0..0.3` | Ring |
| `attackindent` | float | `10.0` | `0.0..20.0` | Cross; px |
| `indent` | float | `0.0` | `0.0..5.0` | Cross; px |
| `dynamic` | boolean | `false` | — | — |
| `dynamicinvert` | boolean | `true` | — | dynamic |
| `dynamicrange` | float | `15.0` | `5.0..30.0` | dynamic |
| `dynamicspeed` | float | `3.0` | `1.0..10.0` | dynamic |
| `dynamicbackspeed` | float | `5.0` | `1.0..10.0` | dynamic |
| `invertcolor` | boolean | `false` | — | Cross |
| `colormode` | enum/select | `SYNC` | Sync, Custom | not invert-cross |
| `targetcolor` | color | `0xFFFF0000` | ARGB | not invert-cross |
| `colorcount` | enum/select | `SOLO` | Solo, Duo, Triple, Quartet | Custom visible |
| `gradientcolors` | multicolor | `0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B` | 4 ARGB | Custom visible |
| `coloranimation` | enum/select | `WAVE` | Wave, Static | Custom visible |
| `attacksizemultiplier` | float | `0.9` | `0.0..2.0` | Blob |
| `entitywidthmultiplier` | float | `0.7` | `0.0..2.0` | Blob |
| `entityheightmultiplier` | float | `0.2` | `0.0..1.0` | Blob |
| `hitstretchmultiplier` | float | `3.0` | `0.0..5.0` | Blob |
| `coloranimationspeed` | float | `2.0` | `1.0..10.0` | Blob |
| `hitanimationspeed` | float | `5.0` | `1.0..10.0` | Blob |
| `enablefill` | boolean | `true` | — | Blob |
| `fillmaxalpha` | float | `0.5` | `0.0..1.0` | Blob + enablefill |

## F021 — Icons
Module `HUD` · Category `HUD` · Surface `pure settings/service (no element)`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `showicons` | boolean | `true` | — | — |
| `coloredicons` | boolean | `true` | — | — |
| `icongradient` | boolean | `true` | — | `coloredicons` |

## F022 — Item Overlay
Module `HUD` · Category `HUD` · Surface `client GUI overlay via GuiGraphicsMixin`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `enableitemscale` | boolean | `false` | — | — |
| `itemscale` | float | `1.0` | `0.5..2.0` | enableitemscale |
| `customdurabilitybar` | boolean | `true` | — | — |
| `durabilitybarshadow` | boolean | `true` | — | customdurabilitybar |
| `barcolormode` | enum/select | `SYNC` | Sync, Custom | customdurabilitybar |
| `barcolorcount` | enum/select | `SOLO` | Solo, Duo, Triple, Quartet | bar Custom |
| `bargradientcolors` | multicolor | `0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B` | 4 ARGB | bar Custom |
| `barcoloranimation` | enum/select | `WAVE` | Wave, Static | bar Custom |
| `customstackcount` | boolean | `true` | — | — |
| `usecustomfont` | boolean | `true` | — | customstackcount |
| `addprefix` | boolean | `true` | — | customstackcount |
| `enablecustomcolor` | boolean | `false` | — | customstackcount |
| `stackcountcolor` | color | `0xFFFFFFFF` | ARGB | customstackcount + custom color |
| `customcooldown` | boolean | `true` | — | — |
| `cooldownstyle` | enum/select | `BAR` | Bar, Ring | customcooldown |
| `showcooldownnumber` | boolean | `false` | — | customcooldown |
| `cooldowncolormode` | enum/select | `SYNC` | Sync, Custom | customcooldown |
| `cooldowncolor` | color | `0xFFFFFFFF` | ARGB | customcooldown + Custom |
| `cooldownalpha` | float | `0.5` | `0.0..1.0` | customcooldown |

## F023 — No Fire
Module `HUD` · Category `HUD` · Surface `screen overlay via ScreenEffectRendererMixin`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `hidefire` | boolean | `false` | — | — |
| `yoffset` | float | `-0.2` | `-0.5..0.0` | `!hidefire`; blocks |
| `firealpha` | float | `0.5` | `0.0..1.0` | `!hidefire`; alpha |

## F024 — Tab List
Module `HUD` · Category `HUD` · Surface `client overlay (PlayerTabOverlayMixin)`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `friendcolormode` | enum/select | `SYNC` | Sync, Custom | — |
| `friendcolor` | color | `0xAA2ECC71` | ARGB | Custom |

## F025 — Totem Pop
Module `client` · Category `HUD` · Surface `pure logic + vanilla/world particles`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `size` | float | `0.4` | `0.1..1.0` | consumed by TotemParticles |
| `alpha` | float | `0.9` | `0.1..1.0` | consumed by TotemParticles |
| `volume` | float | `1.0` | `0.0..1.0` | sound |
| `fakekey` | keybind | `P` (GLFW_KEY_P / 80) | any GLFW key | — |

## F026 — Block Highlight
Module `client` · Category `VISUALS` · Surface `world render`

_No settings._

## F027 — China Hat
Module `client` · Category `VISUALS` · Surface `world render`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `colormode` | enum/select | `SYNC` | Sync, Custom | — |
| `colorcount` | enum/select | `QUARTET` | Solo, Duo, Triple, Quartet | Custom |
| `gradientcolors` | multicolor | `0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B` | 4 ARGB | Custom |
| `centeralpha` | float | `1.0` | `0.0..1.0` | alpha |
| `edgealpha` | float | `0.4` | `0.0..1.0` | alpha |
| `renderonfriends` | boolean | `true` | — | — |
| `rotationspeed` | float | `-0.2` | `-3.0..3.0` | — |

## F028 — Friends Target Render
Module `client` · Category `VISUALS` · Surface `world render`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `colormode` | enum/select | `CUSTOM` | Sync, Custom | — |
| `colorcount` | enum/select | `SOLO` | Solo, Duo, Triple, Quartet | Custom |
| `gradientcolors` | multicolor | `0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B` | 4 ARGB | Custom |
| `rendertype` | enum/select | `LEGACY` | Legacy, Circle, Ghosts | — |
| `legacytexture` | enum/select | `CAPTURE` | Amogus, Bo, Capture, Jeka, Marker, Scifi, Simple, Skull, Vegas, Rockfly | Legacy |
| `optimalaim` | boolean | `false` | — | Legacy |
| `legacysize` | float | `1.0` | `0.5..1.5` | Legacy |
| `ghoststexture` | enum/select | `SOFT` | Bloom, Soft | Ghosts |
| `ghostsblend` | enum/select | `PLASMA` | Smoke, Plasma | Ghosts |
| `ghostslength` | float | `1.3` | `0.5..1.5` | Ghosts |
| `ghoststrajectory` | enum/select | `STANDARD` | Standard, Spiral, Atomic | Ghosts |
| `ghostsradiusmodifier` | float | `1.6` | `0.5..2.0` | Ghosts |
| `ghostsstartsize` | float | `0.1` | `0.1..1.0` | Ghosts |
| `ghostsendsize` | float | `0.7` | `0.1..1.0` | Ghosts |
| `ghostscount` | float | `4.0` | `1.0..8.0` | Ghosts |
| `ghostssubdivision` | float | `5.0` | `1.0..8.0` | Ghosts |
| `priority` | enum/select | `FRIEND` | Self, Friend, Both | — |
| `showon` | multiselect | `[FRIENDS]` | Self, Friends | — |
| `followtime` | float | `5.0` | `0.0..10.0` | s |
| `speedmod` | float | `0.7` | `0.5..2.0` | — |
| `maxdistance` | float | `128.0` | `16.0..128.0` | blocks |

## F029 — Hands Shader
Module `client` · Category `VISUALS` · Surface `screen post-process shader`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `dualshadermode` | boolean | `true` | — | — |
| `mainshader` | enum/select | `GLASS` | None, Solid, Chroma, Balatro, Smoke, Stripes, Glow, Glass, Snow | — |
| `shader1` | enum/select | `GLOW` | same 9 | dual |
| `shader2` | enum/select | `SMOKE` | same 9 | dual |
| `blendmode` | enum/select | `ADD` | Mix, Add, Multiply, Screen, Overlay, Difference | dual |
| `blendintensity` | float | `1.0` | `0.0..1.0` | dual |
| `shader1strength` | float | `1.0` | `0.0..1.0` | dual |
| `shader2strength` | float | `1.0` | `0.0..1.0` | dual |
| `solidcolor1` | color | `0xFFE91E63` | ARGB | Solid used |
| `solidcolor2` | color | `0xFF9B59B6` | ARGB | Solid used |
| `gradientspeed` | float | `0.5` | `0.1..1.0` | Solid used |
| `chromaspeed` | float | `0.3` | `0.05..1.0` | Chroma used |
| `chromasaturation` | float | `0.5` | `0.1..1.0` | Chroma used |
| `chromabrightness` | float | `1.0` | `0.5..1.5` | Chroma used |
| `balatrospeed` | float | `0.5` | `0.1..2.0` | Balatro used |
| `balatromaincolor` | color | `0xFFDE443B` | ARGB | Balatro used |
| `balatrocolor2` | color | `0xFF006BB4` | ARGB | Balatro used |
| `balatrocolor3` | color | `0xFF162325` | ARGB | Balatro used |
| `balatrocolor4` | color | `0xFF596600` | ARGB | Balatro used |
| `smokecolor` | color | `0xFF95A5A6` | ARGB | Smoke used |
| `smokeintensity` | float | `1.0` | `0.1..3.0` | Smoke used |
| `smokespeed` | float | `0.5` | `0.1..2.0` | Smoke used |
| `stripescolor1` | color | `0xFF778889` | ARGB | Stripes used |
| `stripescolor2` | color | `0xFF5A6566` | ARGB | Stripes used |
| `stripeswidth` | float | `0.3` | `0.05..0.5` | Stripes used |
| `stripesspeed` | float | `0.3` | `0.1..2.0` | Stripes used |
| `snowcolor` | color | `0xFFFFFFFF` | ARGB | Snow used |
| `snowintensity` | float | `1.0` | `0.1..3.0` | Snow used |
| `snowspeed` | float | `1.0` | `0.1..2.0` | Snow used |
| `fillglow` | boolean | `true` | — | Glow used |
| `glowradius` | float | `0.04` | `0.01..0.2` | Glow used |
| `glowpower` | float | `0.75` | `0.1..2.0` | Glow used |
| `glowcolor` | color | `0xFF3498DB` | ARGB | Glow used |
| `glowdispersion` | float | `5.0` | `1.0..10.0` | Glow used |
| `glasshidehand` | boolean | `true` | — | Glass used |
| `glassblursize` | float | `50.0` | `5.0..200.0` | Glass + !hide |
| `glassquality` | float | `10.0` | `3.0..20.0` | Glass + !hide |
| `glassdirection` | float | `10.0` | `4.0..16.0` | Glass + !hide |
| `glassrefraction` | float | `1.0` | `0.0..3.0` | Glass used |
| `glassbrightness` | float | `1.1` | `0.5..2.0` | Glass + !hide |
| `glasschromatic` | boolean | `true` | — | Glass used |
| `glassdistortion` | boolean | `false` | — | Glass used |
| `glassbackgroundblur` | float | `70.0` | `10.0..100.0` | Glass + hide |

## F030 — Hitboxes
Module `client` · Category `VISUALS` · Surface `world render (AFTER_ENTITIES)`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `rendermode` | enum/select | `BOTH` | Fill, Outline, Both | — |
| `eyesline` | boolean | `false` | — | — |
| `colormode` | enum/select | `SYNC` | Sync, Custom | — |
| `color` | color | `0xFFFFFFFF` | ARGB | Custom |
| `friendcolor` | color | `0xFF00FF00` | ARGB | Custom |

## F031 — Jump Circles
Module `client` · Category `VISUALS` · Surface `world render`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `colormode` | enum/select | `SYNC` | Sync, Custom | — |
| `colorcount` | enum/select | `SOLO` | Solo, Duo, Triple, Quartet | Custom |
| `gradientcolors` | multicolor | `0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B` | 4 ARGB | Custom |
| `coloranimation` | enum/select | `WAVE` | Wave, Vertex | Custom |
| `circlestyle` | enum/select | `DEFAULT` | Default, Bold, Portal, Aura | — |
| `animationtype` | enum/select | `BOTH` | Fade, Scale, Both | — |
| `appearduration` | float | `1.0` | `0.1..3.0` | s |
| `existduration` | float | `1.5` | `0.1..3.0` | s |
| `disappearduration` | float | `1.0` | `0.1..3.0` | s |
| `appearinterpolation` | enum/select | `BOUNCE` | Linear, Smooth, Fast, Balanced, Back, Overshoot, Elastic, Bounce, Ease Out, Spring, Decelerate | — |
| `disappearinterpolation` | enum/select | `SMOOTH` | same 11 | — |
| `rotatespeed` | float | `2.0` | `0.5..5.0` | — |
| `circlescale` | float | `1.0` | `0.5..3.0` | scale |

## F032 — Target Render
Module `client` · Category `VISUALS` · Surface `world render`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `colormode` | enum/select | `SYNC` | Sync, Custom | — |
| `colorcount` | enum/select | `SOLO` | Solo, Duo, Triple, Quartet | Custom |
| `gradientcolors` | multicolor | `0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B` | 4 ARGB | Custom |
| `rendertype` | enum/select | `LEGACY` | Legacy, Circle, Ghosts | — |
| `legacytexture` | enum/select | `CAPTURE` | Amogus, Bo, Capture, Jeka, Marker, Scifi, Simple, Skull, Vegas, Rockfly | Legacy |
| `optimalaim` | boolean | `false` | — | Legacy |
| `staticmode` | boolean | `false` | — | Legacy |
| `legacysize` | float | `1.0` | `0.5..1.5` | Legacy |
| `ghoststexture` | enum/select | `SOFT` | Bloom, Soft | Ghosts |
| `ghostsblend` | enum/select | `PLASMA` | Smoke, Plasma | Ghosts |
| `ghostslength` | float | `1.3` | `0.5..1.5` | Ghosts |
| `ghoststrajectory` | enum/select | `STANDARD` | Standard, Spiral, Atomic | Ghosts |
| `ghostsradiusmodifier` | float | `1.6` | `0.5..2.0` | Ghosts |
| `ghostsstartsize` | float | `0.1` | `0.1..1.0` | Ghosts |
| `ghostsendsize` | float | `0.7` | `0.1..1.0` | Ghosts |
| `ghostscount` | float | `4.0` | `1.0..8.0` | Ghosts |
| `ghostssubdivision` | float | `5.0` | `1.0..8.0` | Ghosts |
| `followtime` | float | `0.0` | `0.0..10.0` | s |
| `speedmod` | float | `0.5` | `0.5..2.0` | — |
| `maxdistance` | float | `64.0` | `16.0..128.0` | blocks |

## F033 — Trails
Module `client` · Category `VISUALS` · Surface `world render`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `colormode` | enum/select | `SYNC` | Sync, Custom | — |
| `colorcount` | enum/select | `SOLO` | Solo, Duo, Triple, Quartet | Custom |
| `gradientcolors` | multicolor | `0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B` | 4 ARGB | Custom |
| `coloranimation` | enum/select | `WAVE` | Wave, Vertex | Custom |
| `players` | enum/select | `TRAIL` | Trail, Tail, None | — |
| `friends` | boolean | `false` | — | players != None |
| `onlyf5` | boolean | `false` | — | players=Trail |
| `style` | enum/select | `SOLID` | Solid, Faded, Invert | players=Trail |
| `renderhalf` | boolean | `false` | — | players=Trail |
| `alphafactor` | float | `50.0` | `0.0..100.0` | Trail + Invert; % |
| `alpha` | float | `100.0` | `0.0..100.0` | Trail; % |
| `down` | float | `0.0` | `-1.0..1.0` | — |
| `height` | float | `100.0` | `10.0..100.0` | Trail; % |
| `duration` | float | `1.5` | `1.0..4.0` | Trail; s |
| `debuglines` | boolean | `false` | — | — |
| `linewidth` | float | `3.0` | `1.5..5.0` | debuglines; px |

## F034 — Bright
Module `client` · Category `WORLD` · Surface `lightmap hook`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `bright` | float | `1.0` | `0.0..1.0` | gamma multiplier |

## F035 — Fog
Module `client` · Category `WORLD` · Surface `world fog renderer`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `fogdistance` | float | `100.0` | `20.0..200.0` | blocks |
| `customfogcolor` | boolean | `false` | — | — |
| `fogcolor` | color | `0xFFD97757` | ARGB | customfogcolor |

## F036 — GPS
Module `HUD` · Category `WORLD` · Surface `HUD element kuruma_features_hud:gps, full-screen world-projected overlay`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `anchor` | enum/select | `POINT` | Point, Crosshair | — |
| `arrowtype` | enum/select | `FILL` | Fill, Outline | — |
| `arrowsize` | float | `16.0` | `8.0..32.0` | px |
| `arrowradius` | float | `50.0` | `30.0..100.0` | px |
| `showbeam` | boolean | `true` | — | — |
| `markersize` | float | `16.0` | `8.0..32.0` | px |
| `showdistance` | boolean | `false` | — | — |
| `distanceposition` | enum/select | `ARROW` | Arrow, Location Icon | — |
| `distancetextposition` | enum/select | `BOTTOM` | Above, Follow, Bottom | showdistance + Arrow + Point |
| `distancecolor` | color | `0xFFFFFFFF` | ARGB | — |
| `autodelete` | boolean | `false` | — | — |
| `autodeletedistance` | float | `5.0` | `1.0..10.0` | autodelete; blocks |

## F037 — Light
Module `client` · Category `WORLD` · Surface `lightmap hook`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `customlightcolor` | boolean | `false` | — | — |
| `lightcolor` | color | `0xFFD97757` | ARGB | customlightcolor |

## F038 — Time
Module `client` · Category `WORLD` · Surface `world time logic`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `time` | float | `12.0` | `0.0..24.0` | hours |

## F039 — Ambient Particles
Module `client` · Category `PARTICLES` · Surface `world particles`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `colormode` | enum/select | `SYNC` | Sync, Custom | — |
| `colorcount` | enum/select | `SOLO` | Solo, Duo, Triple, Quartet | Custom |
| `gradientcolors` | multicolor | `0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B` | 4 ARGB | Custom |
| `coloranimation` | enum/select | `WAVE` | Wave, Vertex | Custom |
| `mode` | multiselect | `[STARS]` | Stars, Hearts, Bloom, Glyph, Things, Blink, Coron, Dollar, Flame, Geometric, Snowflake, Logo, Virus, Legacy Logo, Sword, Firefly, Network, Cube, Pyramid | — |
| `physics` | multiselect | `[FLY]` | Fall, Fly, Emerge | — |
| `regularcount` | int | `100` | `20..500` | regular mode |
| `regularscale` | float | `2.5` | `0.1..15.0` | regular mode |
| `fireflycount` | int | `30` | `10..100` | Firefly |
| `fireflyscale` | float | `1.0` | `0.3..3.0` | Firefly |
| `firefly.traillength` | int | `20` | `5..60` | Firefly; ticks |
| `geometricscount` | int | `50` | `10..200` | geometric |
| `geometricsscale` | float | `2.0` | `0.5..15.0` | geometric |
| `linkdistance` | int | `5` | `2..8` | Network; blocks |
| `maxlinks` | int | `5` | `1..10` | Network |
| `spawnradius` | int | `25` | `10..40` | blocks |
| `spawnheight` | int | `4` | `2..20` | blocks |

## F040 — Hit Bubbles
Module `client` · Category `PARTICLES` · Surface `world particles/billboards`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `colormode` | enum/select | `SYNC` | Sync, Custom | — |
| `colorcount` | enum/select | `SOLO` | Solo, Duo, Triple, Quartet | Custom |
| `gradientcolors` | multicolor | `0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B` | 4 ARGB | Custom |
| `coloranimation` | enum/select | `WAVE` | Wave, Vertex | Custom |
| `bubblestyle` | enum/select | `PORTAL` | Default, Bold, Portal, Aura | — |
| `animationtype` | enum/select | `BOTH` | Fade, Scale, Both | — |
| `appearduration` | float | `0.3` | `0.1..3.0` | s |
| `existduration` | float | `0.5` | `0.1..3.0` | s |
| `disappearduration` | float | `0.5` | `0.1..3.0` | s |
| `appearinterpolation` | enum/select | `BOUNCE` | 11 interpolation modes | — |
| `disappearinterpolation` | enum/select | `SMOOTH` | 11 interpolation modes | — |
| `rotatespeed` | float | `2.0` | `0.5..5.0` | — |
| `scale` | float | `0.75` | `0.5..2.0` | scale |
| `onlycrits` | boolean | `false` | — | — |

## F041 — Hit Particles
Module `client` · Category `PARTICLES` · Surface `world particles`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `colormode` | enum/select | `SYNC` | Sync, Custom | — |
| `colorcount` | enum/select | `SOLO` | Solo, Duo, Triple, Quartet | Custom |
| `gradientcolors` | multicolor | `0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B` | 4 ARGB | Custom |
| `coloranimation` | enum/select | `WAVE` | Wave, Vertex | Custom |
| `mode` | multiselect | `[STARS, HEARTS, BLOOM]` | 18 modes | — |
| `physics` | multiselect | `[FLY]` | Fall, Fly | — |
| `scale` | float | `3.0` | `1.0..10.0` | scale |
| `healcolor` | color | `0xFF2FD940` | ARGB | always hidden (`Text` absent) |
| `damagecolor` | color | `0xFFF12733` | ARGB | always hidden |
| `linkdistance` | float | `3.0` | `1.0..10.0` | Network |
| `spawnloc` | enum/select | `HIT_LOC` | Hit Loc, Center | — |
| `showself` | boolean | `true` | — | — |
| `onlycrits` | boolean | `false` | — | — |
| `amount` | int | `2` | `1..5` | count |
| `spawnfrequency` | int | `1` | `1..10` | ticks |
| `lifetime` | int | `2` | `1..15` | s |
| `speed` | int | `2` | `1..20` | — |

## F042 — Totem Particles
Module `client` · Category `PARTICLES` · Surface `world particles`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `colormode` | enum/select | `VANILLA` | Sync, Vanilla, Custom | — |
| `colorcount` | enum/select | `SOLO` | Solo, Duo, Triple, Quartet | Custom |
| `gradientcolors` | multicolor | `0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B` | 4 ARGB | Custom |
| `coloranimation` | enum/select | `WAVE` | Wave, Vertex | Custom |
| `mode` | multiselect | `[BLOOM]` | 18 modes | — |
| `physics` | multiselect | `[FLY]` | Fall, Fly | — |
| `particlecount` | float | `30.0` | `10.0..70.0` | count |
| `emitterduration` | float | `30.0` | `10.0..60.0` | ticks |
| `lifetime` | float | `3.0` | `1.0..10.0` | s |
| `speed` | float | `0.5` | `0.1..3.0` | — |
| `scale` | float | `1.5` | `0.5..3.0` | scale |
| `linkdistance` | float | `1.0` | `0.5..2.0` | Network; blocks |

## F043 — Aspect Ratio
Module `client` · Category `OTHER` · Surface `projection logic`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `usepreset` | boolean | `false` | — | — |
| `preset` | enum/select | `RATIO_16_9` | 16:9 (`1.7777778`), 5:4 (`1.25`), 4:3 (`1.3333334`), 21:9 (`2.3333333`) | usepreset |
| `factor` | float | `1.0` | `0.5..1.5` | !usepreset |

## F044 — End Crystals
Module `client` · Category `OTHER` · Surface `world entity render`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `colormode` | enum/select | `SYNC` | Sync, Custom | — |
| `colorcount` | enum/select | `SOLO` | Solo, Duo, Triple, Quartet | Custom |
| `gradientcolors` | multicolor | `0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B` | 4 ARGB | Custom |
| `coloranimation` | enum/select | `WAVE` | Wave, Vertex | Custom |
| `modelparts` | multiselect | `[OUTER_GLASS, INNER_GLASS, CUBE]` | Outer Glass, Inner Glass, Cube | — |
| `yoffset` | float | `0.0` | `-2.0..2.0` | blocks |
| `size` | float | `2.0` | `0.5..3.0` | scale |
| `animationspeed` | float | `1.0` | `0.1..3.0` | — |
| `breakduration` | float | `1.0` | `0.1..3.0` | s |
| `breakscalemultiplier` | float | `0.5` | `0.0..2.0` | — |

## F045 — Hand Tweaks
Module `client` · Category `OTHER` · Surface `first-person hand render`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `enableswing` | boolean | `false` | — | — |
| `swingtype` | enum/select | `VANILLA` | Vanilla, Swipe, Down, Smooth, Power, Feast, Custom | enableswing |
| `swingspeed` | float | `1.0` | `0.5..2.0` | — |
| `customtranslatex` | float | `0.56` | `-2.0..2.0` | swing Custom |
| `customtranslatey` | float | `-0.32` | `-2.0..2.0` | swing Custom |
| `customtranslatez` | float | `-0.72` | `-2.0..2.0` | swing Custom |
| `customrotatex` | float | `0.0` | `-180.0..180.0` | swing Custom; degrees |
| `customrotatey` | float | `0.0` | `-180.0..180.0` | swing Custom |
| `customrotatez` | float | `0.0` | `-180.0..180.0` | swing Custom |
| `customswingrotatex` | float | `-60.0` | `-180.0..180.0` | swing Custom |
| `customswingrotatey` | float | `0.0` | `-180.0..180.0` | swing Custom |
| `customswingrotatez` | float | `0.0` | `-180.0..180.0` | swing Custom |
| `mainhandx` | float | `0.0` | `-1.0..1.0` | — |
| `mainhandy` | float | `0.0` | `-1.0..1.0` | — |
| `mainhandz` | float | `0.0` | `-2.5..2.5` | — |
| `mainhandpitch` | float | `0.0` | `-180.0..180.0` | degrees |
| `mainhandyaw` | float | `0.0` | `-180.0..180.0` | degrees |
| `mainhandroll` | float | `0.0` | `-180.0..180.0` | degrees |
| `mainhandscale` | float | `1.0` | `0.1..2.0` | scale |
| `offhandx` | float | `0.0` | `-1.0..1.0` | — |
| `offhandy` | float | `0.0` | `-1.0..1.0` | — |
| `offhandz` | float | `0.0` | `-2.5..2.5` | — |
| `offhandpitch` | float | `0.0` | `-180.0..180.0` | degrees |
| `offhandyaw` | float | `0.0` | `-180.0..180.0` | degrees |
| `offhandroll` | float | `0.0` | `-180.0..180.0` | degrees |
| `offhandscale` | float | `1.0` | `0.1..2.0` | scale |

## F046 — Hit Sounds
Module `client` · Category `OTHER` · Surface `audio logic`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `enablecustomsound` | boolean | `false` | — | — |
| `soundtype` | enum/select | `HIT` | Hit, 8 Bit, Glass, Drum Bass, Aimbooster, Plastic, Blip, Pop, Bell, Bonk, Bubble, Get, Magic Pok, Off, On, Squish | enablecustomsound |
| `volume` | float | `1.0` | `0.1..2.0` | enablecustomsound |
| `pitch` | float | `1.0` | `0.5..2.0` | enablecustomsound |
| `onlycrits` | boolean | `false` | — | enablecustomsound |
| `sweepvolume` | float | `1.0` | `0.0..2.0` | — |
| `critvolume` | float | `1.0` | `0.0..2.0` | — |
| `knockbackvolume` | float | `1.0` | `0.0..2.0` | — |

## F047 — Kill Effect
Module `client` · Category `OTHER` · Surface `world particles/lightning`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `effecttype` | enum/select | `PARTICLES` | Particles, Thunder | — |
| `friendeffecttype` | enum/select | `THUNDER` | Particles, Thunder | — |
| `showforfriends` | boolean | `true` | — | — |
| `targettype` | enum/select | `BOTH` | Mobs, Player, Both | — |
| `colormode` | enum/select | `SYNC` | Sync, Custom | particle mode |
| `colorcount` | enum/select | `SOLO` | Solo, Duo, Triple, Quartet | custom |
| `gradientcolors` | multicolor | `0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B` | 4 ARGB | custom |
| `coloranimation` | enum/select | `WAVE` | Wave, Vertex | custom |
| `mode` | multiselect | `[STARS, HEARTS, BLOOM]` | 18 modes | particle mode |
| `physics` | multiselect | `[EMERGE]` | Fall, Fly, Emerge | particle mode |
| `scale` | float | `1.5` | `0.5..5.0` | particle mode |
| `lifetime` | int | `3` | `1..10` | particle mode; s |
| `speed` | float | `1.0` | `0.1..3.0` | particle mode |
| `amount` | int | `30` | `10..70` | particle mode |
| `linkdistance` | float | `1.0` | `0.5..2.0` | Network |
| `enablesound` | boolean | `false` | — | — |
| `soundtype` | enum/select | `NEPTUNE` | Abmiss, Critow, Final Blink, Final Pok, Neptune, Rust Headshot, Whii | enablesound |
| `soundvolume` | float | `1.0` | `0.1..2.0` | enablesound |
| `soundpitch` | float | `1.0` | `0.5..2.0` | enablesound |

## F048 — Name Protect
Module `client` · Category `OTHER` · Surface `text pipeline logic`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `name` | string | `"Protect"` | max 16 chars | — |
| `friends` | boolean | `true` | — | — |

## F049 — Trinket
Module `HUD` · Category `OTHER` · Surface `GUI inventory-screen overlay`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `gravity` | float | `0.5` | `0.0..2.0` | — |
| `weight` | float | `1.0` | `0.0..1.5` | — |
| `friction` | float | `0.98` | `0.8..1.0` | — |
| `bounce` | float | `0.7` | `0.0..1.0` | — |
| `groundfriction` | float | `0.9` | `0.7..1.0` | — |
| `enabletrail` | boolean | `true` | — | — |
| `trailcolormode` | enum/select | `SYNC` | Sync, Custom | enabletrail |
| `trailcolor` | color | `0xFFFFFFFF` | ARGB | trail + Custom |
| `minspeed` | float | `0.5` | `0.1..5.0` | enabletrail |
| `traillength` | float | `15.0` | `5.0..30.0` | enabletrail; frames |
| `trailsizemodifier` | float | `1.0` | `0.5..2.0` | enabletrail |
| `icontype` | enum/select | `ATOM` | Atom, Ball, Banana, Cat, Donut, Flame, Flower, Gem, Ghost, MCTiers | — |
| `iconcolormode` | enum/select | `SYNC` | Sync, Custom | — |
| `iconcolor` | color | `0xFFFFFFFF` | ARGB | icon Custom |
| `iconsize` | float | `16.0` | `8.0..32.0` | px |
| `soundtype` | enum/select | `DEFAULT` | Default, 8 Bit, Glass, Drum Bass, Aimbooster, Plastic, Blip, Pop | — |
| `soundvolume` | float | `1.0` | `0.0..2.0` | — |
| `enableparticles` | boolean | `true` | — | — |
| `particlemode` | multiselect | `[BLOOM, STARS]` | 18 modes | — |
| `particlecount` | float | `7.0` | `1.0..20.0` | — |
| `particlesize` | float | `6.0` | `4.0..10.0` | — |
| `particlespeed` | float | `3.0` | `1.0..10.0` | — |
| `particlemaxradius` | float | `50.0` | `20.0..100.0` | px |
| `particlelifetime` | float | `2.0` | `0.5..5.0` | s |
| `particlecolormode` | enum/select | `SYNC` | Sync, Custom | — |
| `particlecolorcount` | enum/select | `SOLO` | Solo, Duo, Triple, Quartet | Custom |
| `particlecolors` | multicolor | `0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B` | 4 ARGB | Custom |
| `particlecoloranimation` | enum/select | `WAVE` | Wave, Vertex | Custom |
| `linkdistance` | float | `50.0` | `10.0..150.0` | px |
| `maxlinks` | float | `3.0` | `1.0..10.0` | count |

## F050 — Balancer
Module `client` · Category `MCTIERS` · Surface `pure settings/logic`

| Key | Type | Default | Range / options | Visibility / units |
|---|---|---|---|---|
| `fixtype` | enum/select | `VANILLA` | Vanilla, UHC, Pot, NethOP, SMP, Sword, Axe, Mace (`vanilla`,`uhc`,`pot`,`nethop`,`smp`,`sword`,`axe`,`mace`) | — |

---

Feature blocks: 50. Runtime settings: 450 (448 Soup + 2 StyleSwitcher).

# Appendix B — Theme 1: exact formulas, presets and keys

## B.1 Formula cheat sheet

```text
menuX = clamp(customX >= 0 ? customX : (W/2 - 161), 0, W - 322)
menuY = clamp(customY >= 0 ? customY : (H/2 - 116), 0, H - 233)

railIcon(i)   = (menuX + 11, menuY + 49 + 25i, 11, 11)
railHit(i)    = (menuX + 8,  menuY + 46 + 25i, 17, 17)
contentClip   = (menuX + 33, menuY + 28) .. (menuX + 322, menuY + 233)
cardSlot(c)   = (menuX + 42 + 140c, menuY + 42 + round(smoothScroll), 130, h)
maxScroll     = max(0, max(colHeights) - 195)

cardHeight    = base(46|28) + (collapsed ? 0 : sum(visibleRowHeight))
rowHeight     = (numeric ? 24 : 18) [+ 2 + 12n if dropdown open]
rowStartY     = cardY + base - 4

sliderTrack   = (cardX + cardWidth - 54, rowY + rowHeight - 6, 45, 1)
sliderProgress= clamp01((value - min) / (max - min))
stringBox     = (round(cardX + cardWidth - 61.5), rowY + 3, 53, 12)
enumButton    = (cardX + cardWidth - 68, rowY + 2, 61, 14)
colorSwatch   = (cardX + cardWidth - 15, rowY + 5, 7, 7)
multiSwatch(i)= (cardX + cardWidth - 15 - 9(n-1-i), rowY + 5, 7, 7)

tooltipW      = min(WW - 20, round(maxLineW) + 10)
tooltipH      = lines * 11 + 8
tooltipX      = clamp(round(menuX + 161 - tooltipW/2), 10, WW - tooltipW - 10)
tooltipY      = (menuY - tooltipH - 10 >= 10)
                ? menuY - tooltipH - 10
                : clamp(menuY + 238, 10, WH - tooltipH - 10)

pickerHeight  = 156 + off - off/2 - 20, off = 12 * floor(n/11)
pickerSpawn   = (clamp(mx + 10, 0, WW - 150), clamp(my + 10, 0, WH - 165))
```

## B.2 Exact colour presets (33, immutable)

| Row | Presets |
|---:|---|
| 1 | `FF95A5A6` `FFE91E63` `FFE74C3C` `FFE67E22` `FFF1C40F` `FF2ECC71` `FF1ABC9C` `FF3574F0` `FF3498DB` `FF9B59B6` `FFA582ED` |
| 2 | `FF778889` `FFBA1850` `FFBA3D30` `FFBA651B` `FFC19D0C` `FF25A35A` `FF15967D` `FF2B5EC0` `FF2A7AB0` `FF7D4791` `FF8568BE` |
| 3 | `FF5A6566` `FF8C123C` `FF8C2E24` `FF8C4C14` `FF91760A` `FF1C7A44` `FF10715E` `FF204790` `FF1F5C85` `FF5E366D` `FF64508F` |

## B.3 Localisation keys used by Theme 1

```text
category.visuals
category.world
category.particles
category.client
category.other
category.hud
category.mctiers
category.home
category.personal_info
category.search
gui.theme.default.name
module.setting.enable
ui.friends
ui.friends.placeholder
ui.friends.instruction_empty
ui.friends.instruction_add
ui.friends.empty_title
ui.friends.empty_subtitle
ui.friends.no_match_title
ui.friends.no_match_subtitle
ui.config_manager
ui.config.placeholder
ui.config.instruction_empty
ui.config.instruction_exists
ui.config.instruction_new
ui.config.invalid_name
ui.config.empty_title
ui.config.empty_subtitle
ui.config.no_match_title
ui.config.no_match_subtitle
ui.config.active_indicator
ui.search.empty
ui.search.subtitle
ui.total_playtime
ui.less
ui.more
ui.user.player
ui.user.singleplayer
ui.user.multiplayer
gui.color.hex
gui.color.swatches
gui.multi.none
calendar.day.mon
calendar.day.wed
calendar.day.fri
calendar.month.jan
calendar.month.feb
calendar.month.mar
calendar.month.apr
calendar.month.may
calendar.month.jun
calendar.month.jul
calendar.month.aug
calendar.month.sep
calendar.month.oct
calendar.month.nov
calendar.month.dec
calendar.no_activity
calendar.hours_minutes_played
calendar.minutes_played
```

Plus per-feature keys: `feature.<id>.name`, `feature.<id>.desc`, and `setting.<featureId>.<settingId>.name` / `.desc`.

## B.4 Truncation and text rules

| Context | Rule |
|---|---|
| Card name, title pill, bind label, dropdown text/items | no truncation |
| String-row label | pixel truncate to `boxX - textX - 4` |
| String-row value | 47 px |
| Enum/keybind/multi-select summary | 54 px |
| Multi-select option | 40 px |
| Friends entry | 11 chars + `...` |
| Config entry | pixel to `width-68`, then append ` (Active)` |
| User card name/subtitle | 37 px, char-trim + `...` |
| Search text | 59 px hard limit |
| Description tooltip | wrap 300 px; hard-split long words |

# Appendix C — HUD Theme 1 renderer constants

These are the reference constants for the 17 themed surfaces. They come from the legacy
`holo_hud_theme_1` renderers and the current `limbo` HUD renderers. HUD Theme 1 must match them for
the Soup-default skin; HUD Theme 2 is a separate minimal design.

| Surface | Renderer | Key constants |
|---|---|---|
| `armor` | `ArmorHudRenderer` | Any non-empty armour slot. Ignores stored x/y; auto `screenW/2 + (mainArm == RIGHT ? 100 : -187)`, `screenH - 27`. Background `82×22`; 4 slots, item `16`, spacing `4`, padding `3`, radius `3`, outline thickness `2`, softness `1`. Fill `0xB31C1C22`, outline `0xFF3A3A42`. `canDrag=false`. |
| `bossbars` | `BossBarsHudRenderer` | Always centre-top. Font `18`, y start `10`, bar `156×3.5`, radius `1.75`, y step `22`, label-to-bar offset `10`. Background `0xCC000000`; tint `0.2` alpha; fill `0.8` alpha; full progress all corners rounded, partial left-rounded. Resolves `BossBarHudSettings`; sync before cancelling vanilla. |
| `consumable` | `ConsumableHudRenderer` | Layouts `Line`, `Column`, `Table`; item size `16 * scale + 2`; padding `3`; radius `4`; fill `0xB31C1C22`, outline `0xFF3A3A42`; optional count overlay and background. |
| `cooldowns` | `CoolDownsHudRenderer` | Header `16`, body start `7`, row `11`, min width `80`, extra width `30`, header text `5/6.5`, icon `8` at `4`, item offset `4/-3`, item scale `0.5`, separator `0.5×6` at `15/-1`, text `18/1`, duration pad `5`, radius `4`. Colours `0xB31C1C22`, `0xE6181820`, `0xFF3A3A42`, `0xFFD4D4D8`; blink `0xFFFF5555` every `500 ms` near expiry. |
| `crosshair` | `CrosshairRenderer` | Cross 4×1 plus outline; Blob and Ring per settings; dynamic spread, attack indent, invert blend, Sync/Custom colours, Wave/Static animation. Ring roundness multiplies by GUI scale. |
| `gps` | `GpsRenderer` | Arrow `8..32` px, radius `30..100`, marker `8..32`, beam optional, distance label per settings; fill/outline; per-vertex dark-bottom gradient. |
| `hotbar` | `HotBarHudRenderer` / `HotBarBarsRenderer` | Fixed `182×22`, slot step `20`, padding `1`, offhand offset `28`; auto `(screenW-182)/2`, `screenH-27`; 9 slots + offhand; selected fill `0x40FFFFFF`, 1 px accent outline; background `0xCC000000`; bind text `0xFFAAAAAA`, font `12`; selected-slot X lerps `0.2` per frame; bars per `statusbarsmode`. `canDrag=false`. |
| `hotkeys` | `HotKeysHudRenderer` | Header `16`, icon `8`, right pad `4`, row `11`, body padding `7`, entry x `6`, header x `5`, radius `4`, min width `80`, extra `15`. Colours `0xB31C1C22`, `0xE6181820`, `0xFF3A3A42`, `0xFFD4D4D8`. Modes All/Active; active rows bold/scale. |
| `inventory` | `InventoryHudRenderer` | Width `123`; header `16`, header pad `5`, header text y `6.5`, icon `8` at pad `4`; item pad `4`, step `13`, 9 per row, 27 items, 3 rows; content height `47`, total `63` with header; item scale `0.5`. |
| `moduleslist` | `ModulesListHudRenderer` | Font `15`, line `12`, padding `4`, side line `2.5`, background radius `3`, side-line radius `1.5`, min width `30`, slide `20`. Right-aligns when `x > screenWidth/2`. Colours `0xB31C1C22`, `0xFF3A3A42`, `0xFFD4D4D8`; slide `(1-progress)*20`, alpha `progress*255`. |
| `notifications` | `NotificationsHudRenderer` | Font `12`, icon `8`, icon gap `3`, padding `5`, row `15`, gap `3`, icon y `3.5`, text y `6.5`, radius `3`. Colours `0xB31C1C22`, `0xFF3A3A42`, `0xFFD4D4D8`; centred; fade by animation; max 12. |
| `playerinfo` | `PlayerInfoHudRenderer` | Line `16`, padding `5`, box gap `2`, bottom H `8`, bottom V `5`, icon `8`, icon y `4`, icon/text gap `3`, text y `3.5`, separator span `10`, separator `0.5×8`, radius `4`. Colours `0xB2000000`, `0x30FFFFFF`, `0xFFCCCCCC`, separator `0x80FFFFFF`; accents `0xFFCC55FF`/`0xFF55AAFF`. Bottom-pinned: `screenH-totalHeight-5` or `screenH-24`. |
| `potions` | `PotionsHudRenderer` | Header `16`, body start `7`, row `11`, min width `80`, header text `5/6.5`, icon `8` at `4`, sprite `5/-2`, separator `0.5×7` at `14/-1`, text `18/1`, duration right pad `5`, radius `4`. Colours `0xB31C1C22`, `0xE6181820`, `0xFF3A3A42`, `0xFFD4D4D8`; beneficial `0xFF55FF55`, harmful `0xFFFF5555`; blink at `<=120` ticks; Roman numerals optional. |
| `scoreboard` | `ScoreBoardHudRenderer` | Font `16`, header `14`, padding `3`, min width `100`, height divisor `2.16`, radius `4`. Header darker `0xE6111111`, body/header `0xB2000000`, outline `0x30FFFFFF`, text `0xFFCCCCCC`; right-aligned; no score numbers; rows `9` px. |
| `targethud` | `TargetHudHudRenderer` | Default/Zenith `100×36`, radius `3`, face `25` radius `3` at `5/5.5`, name `34/8` font `18`, HP font `14`, bar `61×2` at `34/27`, HP text y `21`. Round/Ares `120×46`, radius `7`, face `40` radius `6` at `3/3`, name `48/8` font `18` bold, HP font `16`, bar `68×9` at `48/32`, HP text y `20.5`. Background alpha black, HP bg `0xFF111122`, fill accent, glow `0x33CC55FF`, text `0xFFCCCCCC`, HP text `0xFFFFFFFF`; scale/fade by animation mode; 2D/3D anchors HEAD/BODY/FEET; 18 particle modes. |
| `trinket` | `TrinketRenderer` | Inventory overlay; physics state; icon `8..32` px; 10 icons; 8 sounds; trail/particles per settings; screen/additive pipelines for tails. |
| `watermark` | `WatermarkHudRenderer` | Line height `16`, icon `10`, padding `5`, separator width `10`, radius `3`, max width `300`. Colours `0xB31C1C22`, `0xFF3A3A42`, `0xFFD4D4D8`, separator `0xBF747484`, accent fallback `0xFFCC55FF`. Mono = one horizontal box with separators; Split = one box per component. Components: icon, client name, role, user, FPS, server IP, ping, memory %, CPU %. |

## C.1 Surface coverage

The 17 surfaces are the 16 HUD elements in §12.2 plus the inventory trinket overlay. The four
non-element HUD features (`icons`, `itemoverlay`, `nofire`, `tablist`) remain native and are not
themed.

## C.2 HUD Theme 1 acceptance

- Every surface renders with default settings.
- No native fallback warning while Theme 1 is active (unless the feature is disabled).
- Positions, drag/snap, scale, z-order and vanilla suppression match Soup.
- Pixel diff `0` for mod pixels against genuine Soup captures.
- Frame time within noise of the `limbo` HUD implementation; no per-frame allocations.

# Appendix D — Source authority log (legacy registry vs 1.21.11 source)

Where the legacy registry and the current 1.21.11 source disagreed, the new build follows the
1.21.11 source. This table records the known disagreements so they are not silently reintroduced.

| Area | Legacy registry | 1.21.11 source / new contract | Resolution |
|---|---|---|---|
| F004 | `DONE`; display-name defaults | Absent in `limbo`; Soup has no StyleSwitcher | New Strange Visuals extension with `guistyle` / `hudstyle`, dynamic ids, `persist(false)` |
| Blocked features | 18 blocked | All 18 are implemented in `limbo` and marked `IN_PROGRESS` | Implement in the new build; re-audit parity |
| F005 Theme | 11 settings, camelCase keys | 12 settings, keys `thememode/soft/colormode/clientcolor/fadespeed/...` | Follow source |
| F010 HotBar | `Bars`, `showbinds=true`, `experiencebar=true` | `Default`, `showbinds=false`, `experiencebar=false` | Follow source |
| F015 PlayerInfo | `playerInfoComponents` | `components` | Follow source |
| F018 TargetHud | 25 settings; `mode/hudScale/hudOpacity/position3dPart` | 24 settings; `displaymode/scale/backalpha/anchor3d/xoffset3d` | Follow source |
| F020 Crosshair | `crossSize/crossGap/blobRotation/ringRotation` | 31 keys; `width/height/outlinethickness/ringroundness/...` | Follow source |
| F021 Icons | 3 settings + `(enabled)` | 3 settings; enable is the feature flag | Follow source |
| F022 ItemOverlay | 15 settings | 19 settings | Follow source |
| F029 HandsShader | ~35; `primaryShader/dualMode/...` | 43; `mainshader/dualshadermode/...` | Follow source |
| F036 GPS | `anchorType/markerStyle/compassRadius/showBeacon` | `anchor/arrowtype/arrowradius/showbeam` | Follow source |
| F042 TotemParticles | 14 settings | 12 settings | Follow source |
| F044 EndCrystals | ~13 settings | 10 settings | Follow source |
| F045 HandTweaks | ~20 settings | 26 settings | Follow source |
| F047 KillEffect | ~15 settings | 19 settings | Follow source |
| F049 Trinket | ~25–28 settings | 30 settings | Follow source |
| F025 TotemPop | HUD static | `features-client`, category HUD | Follow source module |
| F036 GPS | WORLD | `features-hud`, category WORLD | Follow source module |
| F049 Trinket | OTHER | `features-hud`, category OTHER | Follow source module |

Appendix A is the contract. This table is historical context. If a row in Appendix A is found to be a
transcription error, stop and report the exact row; correct Appendix A before implementation. Do not
silently change a default in code.
