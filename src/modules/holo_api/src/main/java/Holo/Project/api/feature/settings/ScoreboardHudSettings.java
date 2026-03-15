/**
 * ScoreBoard HUD settings contract — S016 per-feature service.
 *
 * <h2>1:1 маппинг оригинала (modules/hud/ScoreBoard.java):</h2>
 * <pre>
 * showHeader     BooleanSetting  default=true
 * darkenHeader   BooleanSetting  visible: showHeader  default=true
 * </pre>
 *
 * <h2>Renderer data (draggables/ScoreBoard.java):</h2>
 * <pre>
 * List&lt;ScoreboardEntry&gt; scoreboardEntries  →  entries() — pre-sorted team-decorated Text list
 * ScoreboardObjective objective             →  objectiveName() — display name Text
 * </pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.settings;

import net.minecraft.text.Text;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public interface ScoreboardHudSettings {

    // ═══════════════════════════════════════════════════════════════════════
    // Settings
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * showHeader — default=true.
     * 1:1 with original: {@code showHeader.setValue(true)}.
     */
    boolean showHeader();

    /**
     * darkenHeader — default=true, visible: showHeader.
     * 1:1 with original: {@code darkenHeader.setValue(true).visible(showHeader::isValue)}.
     */
    boolean darkenHeader();

    // ═══════════════════════════════════════════════════════════════════════
    // Renderer data (thread-safe snapshots)
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Pre-sorted, team-decorated entry display names for the active SIDEBAR scoreboard.
     *
     * <p>1:1 with original tick():
     * {@code scoreboardEntries} sorted by {@code comp_2128} (score) desc, then {@code comp_2127}
     * (owner) case-insensitive. Each element is {@code Team.decorateName(team, Text.literal(entry.owner()))}.</p>
     *
     * @return immutable snapshot — may be empty if no SIDEBAR objective is active
     */
    @NotNull
    List<Text> entries();

    /**
     * The SIDEBAR objective's display name.
     *
     * <p>1:1 with original: {@code objective != null ? objective.getDisplayName() : Text.empty()}.</p>
     *
     * @return display name text, or {@link Text#empty()} if no active objective
     */
    @NotNull
    Text objectiveName();
}
