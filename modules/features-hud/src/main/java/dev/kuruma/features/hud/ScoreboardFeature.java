package dev.kuruma.features.hud;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.HiddenOverlays;
import dev.kuruma.api.client.OverrideSlots.OverlayEffect;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.VanillaHud;
import dev.kuruma.api.client.VanillaHudElement;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.HudScaled;
import dev.kuruma.api.hud.ScoreboardView;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.PlayerScoreEntry;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;

/** The reference's ScoreBoard: the sidebar objective in a panel, drawn in place of vanilla's. */
public final class ScoreboardFeature extends Feature implements ScoreboardView, HudScaled {

    private static final Comparator<PlayerScoreEntry> ORDER = Comparator.comparingInt(PlayerScoreEntry::value)
        .reversed().thenComparing(PlayerScoreEntry::owner, String.CASE_INSENSITIVE_ORDER);

    private final GroupSetting header = settings().group("header");
    private final BooleanSetting showHeader = settings().in(header).bool("showheader", true);
    private final BooleanSetting darkenHeader = settings().in(header).when(() -> showHeader.get()).bool("darkenheader", true);
    private final BooleanSetting showScores = settings().bool("showscores", true);
    private final FloatSetting size = settings().floating("size", 1.0f, 0.1f, 3.0f, 2);
    private final List<Component> lines = new ArrayList<>();
    private final List<Component> scores = new ArrayList<>();
    private final List<Integer> values = new ArrayList<>();
    private Component title = Component.empty();
    private Overrides overrides;

    public ScoreboardFeature() {
        super("scoreboard", FeatureCategory.HUD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        services.require(Hud.class).show(HudElements.SCOREBOARD, this);
        services.require(VanillaHud.class).hide(VanillaHudElement.SCOREBOARD);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.SCOREBOARD);
        services.require(VanillaHud.class).show(VanillaHudElement.SCOREBOARD);
        lines.clear();
        scores.clear();
        values.clear();
        overrides = null;
    }

    @Override
    public void onTick(ServiceRegistry services) {
        lines.clear();
        scores.clear();
        values.clear();
        title = Component.empty();
        var level = Minecraft.getInstance().level;
        if (level == null) {
            return;
        }
        Scoreboard scoreboard = level.getScoreboard();
        Objective objective = scoreboard.getDisplayObjective(DisplaySlot.SIDEBAR);
        if (objective == null) {
            return;
        }
        title = objective.getDisplayName();
        List<PlayerScoreEntry> entries = new ArrayList<>(scoreboard.listPlayerScores(objective));
        entries.removeIf(PlayerScoreEntry::isHidden);
        entries.sort(ORDER);
        for (PlayerScoreEntry entry : entries) {
            lines.add(PlayerTeam.formatNameForTeam(scoreboard.getPlayersTeam(entry.owner()), entry.ownerName()));
            values.add(entry.value());
            scores.add(entry.formatValue(objective.numberFormatOrDefault(
                net.minecraft.network.chat.numbers.StyledFormat.SIDEBAR_DEFAULT)));
        }
    }

    /** The reference's "Size": every layout draws the sidebar at this factor (ADR-0433). */
    @Override
    public float scale() {
        return size.get();
    }

    @Override
    public boolean hasContent() {
        HiddenOverlays overlay = overrides == null ? null : overrides.get(OverrideSlots.HIDDEN_OVERLAYS);
        return !lines.isEmpty() && (overlay == null || !overlay.effects().contains(OverlayEffect.SCOREBOARD));
    }

    @Override
    public boolean showHeader() {
        return showHeader.get();
    }

    @Override
    public boolean darkenHeader() {
        return darkenHeader.get();
    }

    @Override
    public Component title() {
        return title;
    }

    @Override
    public int size() {
        return lines.size();
    }

    @Override
    public Component line(int index) {
        return lines.get(index);
    }

    @Override
    public int value(int index) {
        return values.get(index);
    }

    @Override
    public Component score(int index) {
        return showScores.get() ? scores.get(index) : Component.empty();
    }
}
