package dev.kuruma.features.hud.scoreboard;

import dev.kuruma.render.text.KurumaFontFamily;
import dev.kuruma.render.text.KurumaFonts;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.PlayerScoreEntry;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Mutable ScoreBoard state, refreshed once per client tick.
 *
 * <p>Mirrors Soup: the sidebar objective is read from {@link DisplaySlot#SIDEBAR}, entries are
 * sorted by score descending and then owner name case-insensitively, and names are decorated with
 * their team prefix/suffix. Rows and measured widths are cached so the render loop never builds
 * components or measures text.</p>
 */
final class ScoreBoardState {
    private final List<ScoreBoardRow> rows = new ArrayList<>();
    private String title = "";
    private float titleWidth;

    List<ScoreBoardRow> rows() {
        return rows;
    }

    String title() {
        return title;
    }

    float titleWidth() {
        return titleWidth;
    }

    void tick(ClientLevel level) {
        rows.clear();
        title = "";
        titleWidth = 0.0f;
        if (level == null) {
            return;
        }
        Scoreboard scoreboard = level.getScoreboard();
        Objective objective = scoreboard.getDisplayObjective(DisplaySlot.SIDEBAR);
        if (objective == null) {
            return;
        }
        Component displayName = objective.getDisplayName();
        title = displayName.getString();
        titleWidth = KurumaFonts.width(title, ScoreBoardRenderer.FONT_SIZE, KurumaFontFamily.INTER);

        List<PlayerScoreEntry> entries = new ArrayList<>(scoreboard.listPlayerScores(objective));
        entries.sort(
            Comparator.comparingInt(PlayerScoreEntry::value)
                .reversed()
                .thenComparing(PlayerScoreEntry::owner, String.CASE_INSENSITIVE_ORDER)
        );
        for (int i = 0; i < entries.size(); i++) {
            PlayerScoreEntry entry = entries.get(i);
            PlayerTeam team = scoreboard.getPlayersTeam(entry.owner());
            String name = PlayerTeam.formatNameForTeam(team, entry.ownerName()).getString();
            Integer teamColor = team == null ? null : team.getColor().getColor();
            rows.add(
                new ScoreBoardRow(
                    name,
                    KurumaFonts.width(name, ScoreBoardRenderer.FONT_SIZE, KurumaFontFamily.INTER),
                    teamColor
                )
            );
        }
    }

    void reset() {
        rows.clear();
        title = "";
        titleWidth = 0.0f;
    }
}
