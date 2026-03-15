/**
 * Single boss bar entry snapshot — renderer-ready DTO.
 *
 * <h2>1:1 маппинг оригинала (draggables/BossBars.java):</h2>
 * <pre>
 * ClientBossBar.getName()    →  name()
 * ClientBossBar.getPercent() →  percent()
 * getColor(bossInfo.getColor()) →  argbColor()  (pre-computed ARGB from BossBar.Color enum)
 * </pre>
 *
 * <h2>Цвета (1:1 с BossBars.getColor()):</h2>
 * <pre>
 * RED    → Color(16734900) = 0xFFFF5AB4
 * BLUE   → Color(8469759)  = 0xFF8152FF
 * PINK   → Color(16725815) = 0xFFFF3737
 * GREEN  → Color(41215)    = 0xFF00A0FF
 * YELLOW → Color(5635925)  = 0xFF55FF55
 * default → 0xFF | textFormat.getColorValue()
 * </pre>
 *
 * @param name      boss display name, не null
 * @param percent   progress 0..1 inclusive
 * @param argbColor pre-computed ARGB (0xFF_RRGGBB), full alpha
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.settings;

import net.minecraft.text.Text;
import org.jetbrains.annotations.NotNull;

public record BossBarEntry(
    @NotNull Text name,
    float percent,
    int argbColor
) {}
