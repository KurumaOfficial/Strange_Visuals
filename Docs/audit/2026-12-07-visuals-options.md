# Переключаемые режимы визуала

Список вариантов получен от запущенного dev-клиента. Перечисления зависят от выбранного стиля. Для мультивыбора перечислены варианты, разрешённые текущей сборкой. Переключатели, каталоги и сценарии, которые включаются вне перечислений, указаны в [основном аудите](2026-12-06-visuals-audit.md#покрытие-реестра).

| Функция и настройка | Допустимые варианты | Кадр или причина |
| --- | --- | --- |
| `blockhighlight.variant` | `STYLE1` / `STYLE2` / `STYLE4` / `STYLE5` / `STYLE6` | [block-highlight-variants.jpg](../evidence/2026-12-06/visuals-audit/block-highlight-variants.jpg) |
| `blockhighlight.mode` | `HITBOX` / `SHADER` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `blockhighlight.shadertheme` | `NEBULA` / `STARFIELD` / `COBWEB` / `PLASMA` / `COSMOS` / `AURORA` / `OCEAN` / `TOXIN` / `THUNDER` / `SUNSET` / `VOID` / `SOLARIS` / `FRACTAL` / `MONSOON` / `BLOOM` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `blockhighlight.style4mode` | `BOX` / `CORNERS` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `blockhighlight.style5palette` | `AURORA` / `PLASMA` / `COSMOS` / `COBWEB` / `FIREWORKS` / `GALAXY` / `NEBULA` / `STARFIELD` / `STARS` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `blockhighlight.style6filltype` | `PLAIN` / `SHADER` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `blockhighlight.style6shader` | `NEBULA` / `STARS` / `WEB` / `PLASMA` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `blockhighlight.style6animation` | `NONE` / `BREATH` / `WAVE` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `hitboxes.variant` | `STYLE1` / `STYLE2` / `STYLE4` / `STYLE6` / `STYLE7` | [hitboxes-variants.jpg](../evidence/2026-12-06/visuals-audit/hitboxes-variants.jpg) |
| `hitboxes.rendermode` | `FILL` / `OUTLINE` / `BOTH` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `hitboxes.colormode` | `SYNC` / `CUSTOM` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `hitboxes.style2mode` | `BOX` / `GLOW` / `BOTH` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `hitboxes.targets` | `PLAYERS` / `MOBS` | Этот параметр относится к отдельному триггеру, способу отбора или сочетанию настроек. В игровой прогон оно не входило. |
| `hitboxes.style` | `DEFAULT` / `THEME` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `hitboxes.shadertheme` | `NEBULA` / `STARFIELD` / `COBWEB` / `PLASMA` / `COSMOS` / `AURORA` / `OCEAN` / `TOXIN` / `THUNDER` / `SUNSET` / `VOID` / `SOLARIS` / `FRACTAL` / `MONSOON` / `BLOOM` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `hitboxes.friendshadertheme` | `NEBULA` / `STARFIELD` / `COBWEB` / `PLASMA` / `COSMOS` / `AURORA` / `OCEAN` / `TOXIN` / `THUNDER` / `SUNSET` / `VOID` / `SOLARIS` / `FRACTAL` / `MONSOON` / `BLOOM` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `hitboxes.style6mode` | `NORMAL` / `CORNERS` | [hitboxes-style6-modes.jpg](../evidence/2026-12-06/visuals-audit/hitboxes-style6-modes.jpg) |
| `hitboxes.style7outline` | `OFF` / `SOLID` / `DASHED` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `hitboxes.markershape` | `BOX` / `CORNERS` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `chinahat.variant` | `STYLE1` / `STYLE2` / `STYLE6` | [china-hat-variants.jpg](../evidence/2026-12-06/visuals-audit/china-hat-variants.jpg) |
| `chinahat.colormode` | `SYNC` / `CUSTOM` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `chinahat.colorcount` | `SOLO` / `DUO` / `TRIPLE` / `QUARTET` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `chinahat.style2colormode` | `ONE` / `TWO` / `SHADER` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `chinahat.shadertheme` | `NEBULA` / `STARFIELD` / `COBWEB` / `PLASMA` / `COSMOS` / `AURORA` / `OCEAN` / `TOXIN` / `THUNDER` / `SUNSET` / `VOID` / `SOLARIS` / `FRACTAL` / `MONSOON` / `BLOOM` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `chinahat.style6shape` | `CHINESE` / `WITCH` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `halotorus.quality` | `LOW` / `MEDIUM` / `HIGH` / `ULTRA` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `orbitspheres.mode` | `STATIC` / `ORBIT` / `SPIRAL` / `SPIRAL_V2` / `WAVES` | [orbit-spheres-modes.jpg](../evidence/2026-12-06/visuals-audit/orbit-spheres-modes.jpg) |
| `orbitspheres.effect` | `NONE` / `TRAIL` / `FIRE_TRAIL` | [orbit-spheres-six.jpg](../evidence/2026-12-06/visuals-audit/orbit-spheres-six.jpg) |
| `emotes.wheel` | `MOG` / `NOWKIE` / `TOPLESS` / `SCUBA` / `FLOSS` / `GRIDDY` / `TWERK` / `SQUATKICK` / `ORANGEJUSTICE` / `GANGNAM` / `CRYING` / `SIXSEVEN` / `LDANCE` / `HYPE` | [emotes-graffiti.jpg](../evidence/2026-12-06/visuals-audit/emotes-graffiti.jpg) — показано колесо и один клип. Остальные клипы проверены в тесте рига. |
| `parrot.shoulder` | `RIGHT` / `LEFT` | [shoulder-parrot-modes.jpg](../evidence/2026-12-06/visuals-audit/shoulder-parrot-modes.jpg) |
| `parrot.feathers` | `BLUE` / `GREEN` / `RED_BLUE` / `YELLOW_BLUE` | [shoulder-parrot-modes.jpg](../evidence/2026-12-06/visuals-audit/shoulder-parrot-modes.jpg) |
| `lightwear.crown` | `NONE` / `HALO` / `ORBIT` / `SPIRES` | [lightwear-modes.jpg](../evidence/2026-12-06/visuals-audit/lightwear-modes.jpg) |
| `lightwear.back` | `NONE` / `KAGUNE` / `SERAPH` / `TENDRILS` | [lightwear-modes.jpg](../evidence/2026-12-06/visuals-audit/lightwear-modes.jpg) |
| `lightwear.aura` | `NONE` / `SHARDS` / `EMBERS` / `RUNES` | [lightwear-modes.jpg](../evidence/2026-12-06/visuals-audit/lightwear-modes.jpg) |
| `jumpcircles.variant` | `STYLE1` / `STYLE2` / `STYLE4` / `STYLE6` / `STYLE7` | [jump-circles-variants.jpg](../evidence/2026-12-06/visuals-audit/jump-circles-variants.jpg) |
| `jumpcircles.style6mode` | `CIRCLE` / `PARTICLES` / `CIRCLE_AND_PARTICLES` / `BLOCK_WAVE` / `SHADER_WAVE` / `FROST` / `LOTUS` | [jump-circles-style4-6-modes.jpg](../evidence/2026-12-06/visuals-audit/jump-circles-style4-6-modes.jpg) |
| `jumpcircles.style6particletexture` | `STAR` / `CIRCLE` / `TWIRL` / `FLARE` / `BAT` / `CANDY` / `GHOST` / `PUMPKIN` / `SPARKLE` / `LENS_FLARE` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `jumpcircles.style6particlemotion` | `REALISTIC` / `NO_COLLISION` / `NONE` / `ATTRACT` / `REPEL` / `ORBIT` / `TURBULENCE` / `SPIRAL` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `jumpcircles.colormode` | `SYNC` / `CUSTOM` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `jumpcircles.colorcount` | `SOLO` / `DUO` / `TRIPLE` / `QUARTET` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `jumpcircles.coloranimation` | `WAVE` / `VERTEXES` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `jumpcircles.circlestyle` | `DEFAULT` / `BOLD` / `PORTAL` / `STYLE1` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `jumpcircles.animationtype` | `FADE` / `SCALE` / `BOTH` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `jumpcircles.appearinterpolation` | `LINEAR` / `SMOOTH` / `FAST` / `BALANCED` / `BACK` / `OVERSHOOT` / `ELASTIC` / `BOUNCE` / `EASE_OUT` / `SPRING` / `DECELERATE` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `jumpcircles.disappearinterpolation` | `LINEAR` / `SMOOTH` / `FAST` / `BALANCED` / `BACK` / `OVERSHOOT` / `ELASTIC` / `BOUNCE` / `EASE_OUT` / `SPRING` / `DECELERATE` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `jumpcircles.effect` | `CIRCLE` / `SCAN` / `BOTH` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `jumpcircles.shadertheme` | `NEBULA` / `STARFIELD` / `COBWEB` / `PLASMA` / `COSMOS` / `AURORA` / `OCEAN` / `TOXIN` / `THUNDER` / `SUNSET` / `VOID` / `SOLARIS` / `FRACTAL` / `MONSOON` / `BLOOM` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `jumpcircles.style4mode` | `PARTICLES` / `WAVES` | [jump-circles-style4-6-modes.jpg](../evidence/2026-12-06/visuals-audit/jump-circles-style4-6-modes.jpg) |
| `jumpcircles.style7look` | `GLOW` / `RING` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `targetrender.variant` | `STYLE1` / `STYLE2` / `STYLE4` / `RIG` / `STYLE7` / `STYLE6` / `STYLE5` | [target-render-variants.jpg](../evidence/2026-12-06/visuals-audit/target-render-variants.jpg) |
| `targetrender.colormode` | `SYNC` / `CUSTOM` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `targetrender.colorcount` | `SOLO` / `DUO` / `TRIPLE` / `QUARTET` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `targetrender.rendertype` | `LEGACY` / `CIRCLE` / `GHOSTS` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `targetrender.legacytexture` | `AMOGUS` / `BO` / `CAPTURE` / `JEKA` / `MARKER` / `SCIFI` / `SIMPLE` / `SKULL` / `VEGAS` / `ROCKFLY` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `targetrender.ghoststexture` | `BLOOM` / `SOFT` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `targetrender.ghostsblend` | `SMOKE` / `PLASMA` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `targetrender.ghoststrajectory` | `STANDARD` / `SPIRAL` / `ATOMIC` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `targetrender.style2mode` | `IMAGE` / `GHOSTS` / `CUBES` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `targetrender.style2ghosts` | `CLASSIC` / `SPIRITS` / `ORBIT` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `targetrender.style2cubes` | `RING` / `RISING` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `targetrender.shadertheme` | `NEBULA` / `STARFIELD` / `COBWEB` / `PLASMA` / `COSMOS` / `AURORA` / `OCEAN` / `TOXIN` / `THUNDER` / `SUNSET` / `VOID` / `SOLARIS` / `FRACTAL` / `MONSOON` / `BLOOM` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `targetrender.style4texture` | `HALO` / `TRIANGLE` / `CIRCLE` / `SQUARE` / `STAR` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `targetrender.rigstyle` | `ORBIT` / `CUBES` / `SWEEP` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `targetrender.style7look` | `CIRCLE` / `SQUARE` / `RING` / `MODERN` / `GHOSTS` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `targetrender.style6mode` | `GHOSTS` / `CIRCLE` / `SQUARE` / `ORBIT` / `RINGS` / `RIBBONS` / `SCANNER` | [target-render-style6-modes.jpg](../evidence/2026-12-06/visuals-audit/target-render-style6-modes.jpg) |
| `targetrender.style6shape` | `ARROWS` / `DIAMONDS` / `CUBES` | [target-render-style6-modes.jpg](../evidence/2026-12-06/visuals-audit/target-render-style6-modes.jpg) |
| `targetrender.style5mode` | `ORIGINAL` / `GHOSTS` / `CIRCLES` / `CRYSTALS` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `friendstargetrender.colormode` | `SYNC` / `CUSTOM` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `friendstargetrender.colorcount` | `SOLO` / `DUO` / `TRIPLE` / `QUARTET` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `friendstargetrender.rendertype` | `LEGACY` / `CIRCLE` / `GHOSTS` | [avatar-targets.jpg](../evidence/2026-12-06/visuals-audit/avatar-targets.jpg) |
| `friendstargetrender.legacytexture` | `AMOGUS` / `BO` / `CAPTURE` / `JEKA` / `MARKER` / `SCIFI` / `SIMPLE` / `SKULL` / `VEGAS` / `ROCKFLY` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `friendstargetrender.ghoststexture` | `BLOOM` / `SOFT` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `friendstargetrender.ghostsblend` | `SMOKE` / `PLASMA` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `friendstargetrender.ghoststrajectory` | `STANDARD` / `SPIRAL` / `ATOMIC` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `friendstargetrender.showon` | `SELF` / `FRIENDS` | В сцене цель — моб. Видимость метки на друзьях и на себе сверена по условиям отбора. |
| `friendstargetrender.priority` | `SELF` / `FRIEND` / `BOTH` | Искусственный наблюдатель смотрел на одну цель. Конфликт двух целей без отдельной сцены. |
| `trails.variant` | `STYLE1` / `STYLE2` / `STYLE4` / `STYLE6` / `STYLE7` / `STYLE9` | [trails-variants-front.jpg](../evidence/2026-12-06/visuals-audit/trails-variants-front.jpg) |
| `trails.style6mode` | `TRAIL` / `PARTICLES` / `TRAIL_AND_PARTICLES` | [trails-submodes.jpg](../evidence/2026-12-06/visuals-audit/trails-submodes.jpg) |
| `trails.style6trailtype` | `SOLID` / `DASHED` / `FADING` / `RIBBONS` / `ECHO` | [trails-submodes.jpg](../evidence/2026-12-06/visuals-audit/trails-submodes.jpg) |
| `trails.style6particlemode` | `FEET` / `BODY` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `trails.style6particletexture` | `STAR` / `CIRCLE` / `TWIRL` / `FLARE` / `BAT` / `CANDY` / `GHOST` / `PUMPKIN` / `SPARKLE` / `LENS_FLARE` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `trails.style6particlemotion` | `REALISTIC` / `NO_COLLISION` / `NONE` / `ATTRACT` / `REPEL` / `ORBIT` / `TURBULENCE` / `SPIRAL` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `trails.style7mode` | `STEPS` / `LINE` / `SPRITES` | [trails-submodes.jpg](../evidence/2026-12-06/visuals-audit/trails-submodes.jpg) |
| `trails.colormode` | `SYNC` / `CUSTOM` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `trails.colorcount` | `SOLO` / `DUO` / `TRIPLE` / `QUARTET` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `trails.coloranimation` | `WAVE` / `VERTEX` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `trails.players` | `TRAIL` / `TAIL` / `NONE` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `trails.style` | `SOLID` / `FADED` / `INVERT` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `trails.style2mode` | `PARTICLES` / `STRIP` | [trails-submodes.jpg](../evidence/2026-12-06/visuals-audit/trails-submodes.jpg) |
| `trails.style2colors` | `CLIENT` / `RANDOM` / `ASTOLFO` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `trails.shadertheme` | `NEBULA` / `STARFIELD` / `COBWEB` / `PLASMA` / `COSMOS` / `AURORA` / `OCEAN` / `TOXIN` / `THUNDER` / `SUNSET` / `VOID` / `SOLARIS` / `FRACTAL` / `MONSOON` / `BLOOM` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `hitparticles.variant` | `STYLE1` / `STYLE2` / `STYLE4` / `STYLE2_SLASH` / `STYLE6` / `IMPACT` / `SHOCK` / `BUBBLE` / `STYLE7` | [hit-particles-variants.jpg](../evidence/2026-12-06/visuals-audit/hit-particles-variants.jpg) |
| `hitparticles.style6conditions` | `ATTACK` / `TOTEM` | Этот параметр относится к отдельному триггеру, способу отбора или сочетанию настроек. В игровой прогон оно не входило. |
| `hitparticles.style6texture` | `STAR` / `CIRCLE` / `TWIRL` / `FLARE` / `BAT` / `CANDY` / `GHOST` / `PUMPKIN` / `SPARKLE` / `LENS_FLARE` | [hit-particles-style6-textures.jpg](../evidence/2026-12-06/visuals-audit/hit-particles-style6-textures.jpg) |
| `hitparticles.style6motion` | `REALISTIC` / `NO_COLLISION` / `NONE` / `ATTRACT` / `REPEL` / `ORBIT` / `TURBULENCE` / `SPIRAL` | [hit-particles-style6-motion.jpg](../evidence/2026-12-06/visuals-audit/hit-particles-style6-motion.jpg) |
| `hitparticles.style6attacktexture` | `STAR` / `CIRCLE` / `TWIRL` / `FLARE` / `BAT` / `CANDY` / `GHOST` / `PUMPKIN` / `SPARKLE` / `LENS_FLARE` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `hitparticles.style6attackmotion` | `REALISTIC` / `NO_COLLISION` / `NONE` / `ATTRACT` / `REPEL` / `ORBIT` / `TURBULENCE` / `SPIRAL` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `hitparticles.style6totemtexture` | `STAR` / `CIRCLE` / `TWIRL` / `FLARE` / `BAT` / `CANDY` / `GHOST` / `PUMPKIN` / `SPARKLE` / `LENS_FLARE` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `hitparticles.style6totemmotion` | `REALISTIC` / `NO_COLLISION` / `NONE` / `ATTRACT` / `REPEL` / `ORBIT` / `TURBULENCE` / `SPIRAL` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `hitparticles.style2style` | `CUSTOM` / `THEME` | [hit-particles-style2-4.jpg](../evidence/2026-12-06/visuals-audit/hit-particles-style2-4.jpg) |
| `hitparticles.style2type` | `HEART` / `STAR` / `SNOW` / `BLOOM` / `DOLLAR` / `TRIANGLE` / `SAKURA` / `GEMINI` / `SIMS` | [hit-particles-style2-4.jpg](../evidence/2026-12-06/visuals-audit/hit-particles-style2-4.jpg) |
| `hitparticles.shadertheme` | `NEBULA` / `STARFIELD` / `COBWEB` / `PLASMA` / `COSMOS` / `AURORA` / `OCEAN` / `TOXIN` / `THUNDER` / `SUNSET` / `VOID` / `SOLARIS` / `FRACTAL` / `MONSOON` / `BLOOM` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `hitparticles.style7physics` | `BURST` / `BOUNCE` | [hit-particles-style7-modes.jpg](../evidence/2026-12-06/visuals-audit/hit-particles-style7-modes.jpg) |
| `hitparticles.style7type` | `DOLLAR` / `GLOW` / `HEART` / `LIGHTNING` / `DOT` / `SNOWFLAKE` / `STAR` / `SPARKLE` / `RANDOM` | [hit-particles-style7-modes.jpg](../evidence/2026-12-06/visuals-audit/hit-particles-style7-modes.jpg) |
| `hitparticles.colormode` | `SYNC` / `CUSTOM` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `hitparticles.colorcount` | `SOLO` / `DUO` / `TRIPLE` / `QUARTET` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `hitparticles.coloranimation` | `WAVE` / `VERTEX` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `hitparticles.mode` | `STARS` / `HEARTS` / `BLOOM` / `GLYPH` / `THINGS` / `BLINK` / `CORON` / `DOLLAR` / `FLAME` / `GEOMETRIC` / `SNOWFLAKE` / `LOGO` / `VIRUS` / `STYLE1_OLD` / `SWORD` / `NETWORK` / `CUBE` / `PYRAMID` | [hit-particles-style1-looks.jpg](../evidence/2026-12-06/visuals-audit/hit-particles-style1-looks.jpg) |
| `hitparticles.physics` | `FALL` / `FLY` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `hitparticles.spawnloc` | `CENTER` / `HIT_LOC` | Этот параметр относится к отдельному триггеру, способу отбора или сочетанию настроек. В игровой прогон оно не входило. |
| `hitcolor.variant` | `STANDARD` / `STYLE6` / `STYLE7` | [hit-color-variants.jpg](../evidence/2026-12-06/visuals-audit/hit-color-variants.jpg) |
| `hitcolor.style6mode` | `WHOLE` / `SKIN` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `totemparticles.colormode` | `SYNC` / `VANILLA` / `CUSTOM` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `totemparticles.colorcount` | `SOLO` / `DUO` / `TRIPLE` / `QUARTET` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `totemparticles.coloranimation` | `WAVE` / `VERTEX` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `totemparticles.mode` | `STARS` / `HEARTS` / `BLOOM` / `GLYPH` / `THINGS` / `BLINK` / `CORON` / `DOLLAR` / `FLAME` / `GEOMETRIC` / `SNOWFLAKE` / `LOGO` / `VIRUS` / `STYLE1_OLD` / `SWORD` / `NETWORK` / `CUBE` / `PYRAMID` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `totemparticles.physics` | `FALL` / `FLY` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `totemparticles.form` | `NONE` / `PHOENIX` / `SOUL` / `CHAINS` / `GLITCH` / `JOKER` | [totem-particles-forms.jpg](../evidence/2026-12-06/visuals-audit/totem-particles-forms.jpg) — пять форм из игрового прогона. |
| `hitbubbles.variant` | `STYLE1` / `STYLE2` / `STYLE6` / `STYLE7` | [hit-bubbles-variants.jpg](../evidence/2026-12-06/visuals-audit/hit-bubbles-variants.jpg) |
| `hitbubbles.style2texture` | `BUBBLE_1` / `BUBBLE_2` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `hitbubbles.style2render` | `TEXTURE` / `SHADER` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `hitbubbles.shadertheme` | `NEBULA` / `STARFIELD` / `COBWEB` / `PLASMA` / `COSMOS` / `AURORA` / `OCEAN` / `TOXIN` / `THUNDER` / `SUNSET` / `VOID` / `SOLARIS` / `FRACTAL` / `MONSOON` / `BLOOM` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `hitbubbles.style6texture` | `BUBBLE_1` / `BUBBLE_2` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `hitbubbles.colormode` | `SYNC` / `CUSTOM` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `hitbubbles.colorcount` | `SOLO` / `DUO` / `TRIPLE` / `QUARTET` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `hitbubbles.coloranimation` | `WAVE` / `VERTEXES` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `hitbubbles.bubblestyle` | `DEFAULT` / `BOLD` / `PORTAL` / `STYLE1` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `hitbubbles.animationtype` | `FADE` / `SCALE` / `BOTH` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `hitbubbles.appearinterpolation` | `LINEAR` / `SMOOTH` / `FAST` / `BALANCED` / `BACK` / `OVERSHOOT` / `ELASTIC` / `BOUNCE` / `EASE_OUT` / `SPRING` / `DECELERATE` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `hitbubbles.disappearinterpolation` | `LINEAR` / `SMOOTH` / `FAST` / `BALANCED` / `BACK` / `OVERSHOOT` / `ELASTIC` / `BOUNCE` / `EASE_OUT` / `SPRING` / `DECELERATE` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `ambientparticles.variant` | `STYLE1` / `STYLE2` / `STYLE4` / `STYLE6` / `STYLE7` | [ambient-particles-variants.jpg](../evidence/2026-12-06/visuals-audit/ambient-particles-variants.jpg) |
| `ambientparticles.style6kinds` | `CLASSIC` / `STARS` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `ambientparticles.style6texture` | `STAR` / `CIRCLE` / `TWIRL` / `FLARE` / `CUBE` / `DIAMOND` / `BAT` / `CANDY` / `GHOST` / `PUMPKIN` / `SPARKLE` / `LENS_FLARE` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `ambientparticles.style6physics` | `REALISTIC` / `NO_COLLISION` / `NONE` / `TURBULENCE` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `ambientparticles.style6sources` | `WORLD` / `PROJECTILES` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `ambientparticles.worldstyle` | `CUSTOM` / `THEME` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `ambientparticles.worldtype` | `HEART` / `STAR` / `SNOW` / `BLOOM` / `DOLLAR` / `TRIANGLE` / `SAKURA` / `GEMINI` / `SIMS` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `ambientparticles.worldtheme` | `NEBULA` / `STARFIELD` / `COBWEB` / `PLASMA` / `COSMOS` / `AURORA` / `OCEAN` / `TOXIN` / `THUNDER` / `SUNSET` / `VOID` / `SOLARIS` / `FRACTAL` / `MONSOON` / `BLOOM` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `ambientparticles.fftheme` | `NEBULA` / `STARFIELD` / `COBWEB` / `PLASMA` / `COSMOS` / `AURORA` / `OCEAN` / `TOXIN` / `THUNDER` / `SUNSET` / `VOID` / `SOLARIS` / `FRACTAL` / `MONSOON` / `BLOOM` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `ambientparticles.style7mode` | `PARTICLES` / `CUBES` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `ambientparticles.style7type` | `DOLLAR` / `GLOW` / `HEART` / `LIGHTNING` / `DOT` / `SNOWFLAKE` / `STAR` / `SPARKLE` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `ambientparticles.style4mode` | `CUBES` / `TRIANGLES` / `ORBS` / `COMETS` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `ambientparticles.colormode` | `SYNC` / `CUSTOM` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `ambientparticles.colorcount` | `SOLO` / `DUO` / `TRIPLE` / `QUARTET` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `ambientparticles.coloranimation` | `WAVE` / `VERTEX` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `ambientparticles.mode` | `STARS` / `HEARTS` / `BLOOM` / `GLYPH` / `THINGS` / `BLINK` / `CORON` / `DOLLAR` / `FLAME` / `GEOMETRIC` / `SNOWFLAKE` / `LOGO` / `VIRUS` / `STYLE1_OLD` / `SWORD` / `FIREFLY` / `NETWORK` / `CUBE` / `PYRAMID` | [ambient-particles-style1-looks.jpg](../evidence/2026-12-06/visuals-audit/ambient-particles-style1-looks.jpg) |
| `ambientparticles.physics` | `FALL` / `FLY` / `EMERGE` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `killeffect.variant` | `STYLE1` / `STYLE2` / `SHATTER` / `SPIRIT` / `SOUL` / `PORTAL` / `TORNADO` / `SOULS` / `STYLE5` / `STYLE9` | [kill-effect-variants.jpg](../evidence/2026-12-06/visuals-audit/kill-effect-variants.jpg) и [kill-effect-style9-modes.jpg](../evidence/2026-12-06/visuals-audit/kill-effect-style9-modes.jpg). «Шахед» — [ADR-0493](../ADR/0493-style6-shahed-orientation-freeze-runner.md). |
| `killeffect.killmode` | `NONE` / `LIGHTNING` / `PARTICLES` / `FLASH` / `SHOCKWAVE` / `VANILLA` / `COMBO` | [kill-effect-style2-modes.jpg](../evidence/2026-12-06/visuals-audit/kill-effect-style2-modes.jpg) |
| `killeffect.totemmode` | `NONE` / `LIGHTNING` / `PARTICLES` / `FLASH` / `SHOCKWAVE` / `VANILLA` / `COMBO` | [kill-effect-style2-totem-modes.jpg](../evidence/2026-12-06/visuals-audit/kill-effect-style2-totem-modes.jpg) |
| `killeffect.lightningstyle` | `CUSTOM` / `VANILLA` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `killeffect.particlestyle` | `CUSTOM` / `THEME` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `killeffect.particletype` | `HEART` / `STAR` / `SNOW` / `BLOOM` / `DOLLAR` / `TRIANGLE` / `SAKURA` / `GEMINI` / `SIMS` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `killeffect.vanillaparticle` | `TOTEM` / `END_ROD` / `ELECTRIC_SPARK` / `SOUL_FIRE` / `GLOW` / `DAMAGE_INDICATOR` / `CRIT` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `killeffect.shadertheme` | `NEBULA` / `STARFIELD` / `COBWEB` / `PLASMA` / `COSMOS` / `AURORA` / `OCEAN` / `TOXIN` / `THUNDER` / `SUNSET` / `VOID` / `SOLARIS` / `FRACTAL` / `MONSOON` / `BLOOM` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `killeffect.spirittargets` | `PLAYERS` / `ANIMALS` / `MOBS` | Этот параметр относится к отдельному триггеру, способу отбора или сочетанию настроек. В игровой прогон оно не входило. |
| `killeffect.spiriteffect` | `LIGHTNING` / `SHOCKWAVE` / `SPIRIT` / `BURN` / `FREEZE` / `SINGULARITY` / `PRISON` / `SHAHED` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `killeffect.spiritvolleylook` | `LINES` / `STAR` / `FLARE` / `SPARKLE` / `LENS_FLARE` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `killeffect.scenesounds` | `FILES` / `VANILLA` | Этот параметр относится к отдельному триггеру, способу отбора или сочетанию настроек. В игровой прогон оно не входило. |
| `killeffect.style5mode` | `LIGHTNING` / `STORM` / `SPIRAL` / `BURST` / `SHOCKWAVE` / `ASCENSION` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `killeffect.style9mode` | `ASH` / `LIGHTNING` / `BOTH` | [kill-effect-style9-modes.jpg](../evidence/2026-12-06/visuals-audit/kill-effect-style9-modes.jpg) |
| `killeffect.effecttype` | `PARTICLES` / `THUNDER` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `killeffect.friendeffecttype` | `PARTICLES` / `THUNDER` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `killeffect.targettype` | `MOBS` / `PLAYER` / `BOTH` | Этот параметр относится к отдельному триггеру, способу отбора или сочетанию настроек. В игровой прогон оно не входило. |
| `killeffect.colormode` | `SYNC` / `CUSTOM` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `killeffect.colorcount` | `SOLO` / `DUO` / `TRIPLE` / `QUARTET` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `killeffect.coloranimation` | `WAVE` / `VERTEX` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `killeffect.mode` | `STARS` / `HEARTS` / `BLOOM` / `GLYPH` / `THINGS` / `BLINK` / `CORON` / `DOLLAR` / `FLAME` / `GEOMETRIC` / `SNOWFLAKE` / `LOGO` / `VIRUS` / `STYLE1_OLD` / `SWORD` / `NETWORK` / `CUBE` / `PYRAMID` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `killeffect.physics` | `FALL` / `FLY` / `EMERGE` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `killeffect.soundtype` | `ABMISS` / `CRITOW` / `FINAL_BLINK` / `FINAL_POK` / `NEPTUNE` / `RUST_HEADSHOT` / `WHII` | Этот параметр относится к отдельному триггеру, способу отбора или сочетанию настроек. В игровой прогон оно не входило. |
| `endcrystal.colormode` | `SYNC` / `CUSTOM` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `endcrystal.colorcount` | `SOLO` / `DUO` / `TRIPLE` / `QUARTET` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `endcrystal.coloranimation` | `WAVE` / `VERTEX` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `endcrystal.modelparts` | `OUTER_GLASS` / `INNER_GLASS` / `CUBE` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `trinket.trailcolormode` | `SYNC` / `CUSTOM` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `trinket.icontype` | `ATOM` / `BALL` / `BANANA` / `CAT` / `DONUT` / `FLAME` / `FLOWER` / `GEM` / `GHOST` / `MCTIERS` | [trinket-icons.jpg](../evidence/2026-12-06/visuals-audit/trinket-icons.jpg) |
| `trinket.iconcolormode` | `SYNC` / `CUSTOM` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `trinket.soundtype` | `DEFAULT` / `EIGHT_BIT` / `GLASS` / `DRUM_BASS` / `AIMBOOSTER` / `PLASTIC` / `BLIP` / `POP` | Этот параметр относится к отдельному триггеру, способу отбора или сочетанию настроек. В игровой прогон оно не входило. |
| `trinket.particlemode` | `STARS` / `HEARTS` / `BLOOM` / `GLYPH` / `THINGS` / `BLINK` / `CORON` / `DOLLAR` / `FLAME` / `GEOMETRIC` / `SNOWFLAKE` / `LOGO` / `VIRUS` / `STYLE1_OLD` / `SWORD` / `CUBE` / `PYRAMID` / `NETWORK2D` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `trinket.particlecolormode` | `SYNC` / `CUSTOM` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `trinket.particlecolorcount` | `SOLO` / `DUO` / `TRIPLE` / `QUARTET` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `trinket.particlecoloranimation` | `WAVE` / `VERTEX` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `handsshader.variant` | `STYLE1` / `STYLE2` / `STYLE4` / `STYLE6` / `STYLE8` | [hands-shader-styles.jpg](../evidence/2026-12-06/visuals-audit/hands-shader-styles.jpg) |
| `handsshader.mainshader` | `NONE` / `SOLID` / `CHROMA` / `BALATRO` / `SMOKE` / `STRIPES` / `GLOW` / `GLASS` / `SNOW` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `handsshader.shader1` | `NONE` / `SOLID` / `CHROMA` / `BALATRO` / `SMOKE` / `STRIPES` / `GLOW` / `GLASS` / `SNOW` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `handsshader.shader2` | `NONE` / `SOLID` / `CHROMA` / `BALATRO` / `SMOKE` / `STRIPES` / `GLOW` / `GLASS` / `SNOW` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `handsshader.blendmode` | `MIX` / `ADD` / `MULTIPLY` / `SCREEN` / `OVERLAY` / `DIFFERENCE` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `handsshader.style2mode` | `GLASS` / `SHADER` / `CUSTOM` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `handsshader.shadertheme` | `NEBULA` / `STARFIELD` / `COBWEB` / `PLASMA` / `COSMOS` / `AURORA` / `OCEAN` / `TOXIN` / `THUNDER` / `SUNSET` / `VOID` / `SOLARIS` / `FRACTAL` / `MONSOON` / `BLOOM` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `handsshader.style4effect` | `LIQUID_GLASS` / `SOLID` / `GLASS` / `BALATRO` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `handsshader.style4mix` | `MIX` / `ADD` / `MULTIPLY` / `DIFFERENCE` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `handsshader.style6patterntype` | `NEBULA` / `STARS` / `WEB` / `PLASMA` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `handsshader.style8outline` | `NONE` / `LINE` / `GLOW` / `AURA` / `ENERGY` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `handsshader.style8trail` | `NONE` / `SOFT` / `LONG` / `SMOKE` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `screenfilters.look` | `NATURAL` / `CINEMATIC` / `COLD_NIGHT` / `GOLDEN_HOUR` / `DREAM` | [screen-filters-modes.jpg](../evidence/2026-12-06/visuals-audit/screen-filters-modes.jpg) |
| `screenfilters.motionblurkind` | `FRAMES` / `CAMERA` | [screen-filters-modes.jpg](../evidence/2026-12-06/visuals-audit/screen-filters-modes.jpg) |
| `glint.look` | `CLASSIC` / `STYLE6` | [glint-armor-color.jpg](../evidence/2026-12-06/visuals-audit/glint-armor-color.jpg) |
| `glint.style6mode` | `STATIC` / `GRADIENT` / `PEARL` | [glint-armor-color.jpg](../evidence/2026-12-06/visuals-audit/glint-armor-color.jpg) — GRADIENT. STATIC и PEARL отдельным прогоном не сняты. |
| `glint.style6pattern` | `SILK` / `SNAKE` / `PIXELS` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `armorcolor.mode` | `STATIC` / `GRADIENT` / `DURABILITY` | [glint-armor-color.jpg](../evidence/2026-12-06/visuals-audit/glint-armor-color.jpg) |
| `armorcolor.whose` | `EVERYONE` / `SELF` / `OTHERS` | [glint-armor-color.jpg](../evidence/2026-12-06/visuals-audit/glint-armor-color.jpg) — собственная броня. Раздельный отбор владельца и других игроков проверен по коду. |
| `playeroutlines.mode` | `SILHOUETTE` / `AURA` / `STYLE6` / `GLOW` | [avatar-targets.jpg](../evidence/2026-12-06/visuals-audit/avatar-targets.jpg) |
| `droppeditems.shape` | `BOX` / `CORNERS` | [world-overlays.jpg](../evidence/2026-12-06/visuals-audit/world-overlays.jpg) |
| `droppeditems.caption` | `TEXT` / `PLATE` | [world-overlays.jpg](../evidence/2026-12-06/visuals-audit/world-overlays.jpg) |
| `trajectories.variant` | `STYLE1` / `STYLE9` | [trajectories-styles.jpg](../evidence/2026-12-06/visuals-audit/trajectories-styles.jpg) |
| `shulkerpreview.previewmode` | `ALWAYS` / `HOLD` | [shulker-preview-modes.jpg](../evidence/2026-12-06/visuals-audit/shulker-preview-modes.jpg) |
| `cursorparticles.shadertheme` | `NEBULA` / `STARFIELD` / `COBWEB` / `PLASMA` / `COSMOS` / `AURORA` / `OCEAN` / `TOXIN` / `THUNDER` / `SUNSET` / `VOID` / `SOLARIS` / `FRACTAL` / `MONSOON` / `BLOOM` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `dashcubes.colormode` | `CLIENT` / `RGB` / `ASTOLFO` / `RANDOM` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `dashcubes.shadertheme` | `NEBULA` / `STARFIELD` / `COBWEB` / `PLASMA` / `COSMOS` / `AURORA` / `OCEAN` / `TOXIN` / `THUNDER` / `SUNSET` / `VOID` / `SOLARIS` / `FRACTAL` / `MONSOON` / `BLOOM` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `jumphit.mode` | `WAVE` / `PULSE` / `CIRCLES` / `EXPLOSION` | [jump-hit-patterns.jpg](../evidence/2026-12-06/visuals-audit/jump-hit-patterns.jpg) |
| `ghost.mode` | `BOXES` / `PLAYER` | [ghost-modes.jpg](../evidence/2026-12-06/visuals-audit/ghost-modes.jpg) |
| `ghost.shadertheme` | `NEBULA` / `STARFIELD` / `COBWEB` / `PLASMA` / `COSMOS` / `AURORA` / `OCEAN` / `TOXIN` / `THUNDER` / `SUNSET` / `VOID` / `SOLARIS` / `FRACTAL` / `MONSOON` / `BLOOM` | Палитра, оттенок, фаза или текстура внутри показанного эффекта. Отдельные кадры остальных значений не снимались. |
| `playeranimations.mode` | `XB` / `LOW` / `HI` | [player-animations-modes.jpg](../evidence/2026-12-06/visuals-audit/player-animations-modes.jpg) |
| `hitrange.variant` | `STYLE5` / `STYLE6` | Для этой настройки в игровой серии использован базовый вариант. Остальные значения сверены по коду. |
| `skinswap.scope` | `SELF` / `OTHERS` / `EVERYONE` | [SELF](../evidence/2026-12-06/visuals-audit/skin-swap-self.jpg), [OTHERS и EVERYONE](../evidence/2026-12-06/visuals-audit/avatar-targets.jpg) |
