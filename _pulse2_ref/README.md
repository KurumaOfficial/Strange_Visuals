# Pulse 2.0 «Aethereal» (Minecraft 26.3) — снимок для сверки

Источник: `pulse-26.3.zip` владельца (Telegram, 2026-11-28; sha256 44b43180…6e9f78), из него взят только
мод `game/mods/Pulse-2.0-Aethereal.jar`. Лаунчер, JDK, библиотеки и ассеты Minecraft не взяты.

- `src/` — классы мода, декомпилированы Vineflower 1.11.1 (1935 классов → 1270 файлов); имена обфусцированы.
- `assets/`, `*.mixins.json`, `fabric.mod.json`, `pulse.classtweaker` — как в jar.
- Не взяты: `pulse.bin` (46 МБ, не Java-классы) и нативные `pulse.dll` (110 МБ), `native/MediaData.dll` —
  часть логики может жить там и в этом снимке не видна.
- Версия игры 26.3 (не 1.21.11): API рендера отличаются — переносить поведение, формулы и ассеты, а не код.
- Лицензия в `fabric.mod.json` не указана; правила проекта для Pulse — как у `_pulse_ref`.
