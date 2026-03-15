/**
 * ScoreBoard HUD feature — custom sidebar scoreboard panel.
 *
 * <h2>1:1 маппинг оригинала:</h2>
 * <pre>
 * modules/hud/ScoreBoard.java   →  ScoreboardFeature (Feature, 2 настройки)
 * draggables/ScoreBoard.java    →  ScoreboardFeature (HudElement) + ScoreboardHudRenderer
 *
 * super("ScoreBoard", 10, 100, 100, 120, true)  →  defaultX=10, defaultY=100, canDrag=true
 *
 * showHeader     BooleanSetting  default=true
 * darkenHeader   BooleanSetting  visible: showHeader  default=true
 *
 * tick(): getObjectiveForSlot(SIDEBAR) + getScoreboardEntries sorted
 *         →  onTick(): same logic 1:1
 * visible(): !scoreboardEntries.isEmpty()
 *         →  isVisible(): !cachedEntries.isEmpty()
 * </pre>
 *
 * <h2>No mixin required (MVP):</h2>
 * <p>The original reads scoreboard data directly in {@code tick()}.
 * A {@code ScoreboardMixin} would only be needed to hide the vanilla sidebar rendering.
 * MVP skips vanilla hide — the custom panel overlays on top.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.features.part3;

import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureCategory;
import Holo.Project.api.feature.context.FeatureContext;
import Holo.Project.api.feature.context.RenderContext;
import Holo.Project.api.feature.health.HealthStatus;
import Holo.Project.api.feature.setting.FeatureSettings;
import Holo.Project.api.feature.setting.impl.AbstractFeatureSettings;
import Holo.Project.api.feature.setting.impl.BooleanSettingImpl;
import Holo.Project.api.feature.settings.ScoreboardHudSettings;
import Holo.Project.api.hud.HudElement;
import Holo.Project.api.hud.HudManagerService;
import Holo.Project.api.util.HoloLogger;
import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public final class ScoreboardFeature implements Feature, HudElement, ScoreboardHudSettings {

    // ══════════════════════════════════════════════════════════════════════════
    // DEFAULT POSITION (1:1: super("ScoreBoard", 10, 100, 100, 120, true))
    // ══════════════════════════════════════════════════════════════════════════

    private static final int DEFAULT_X   = 10;
    private static final int DEFAULT_Y   = 100;
    private static final int MIN_WIDTH   = 100;
    private static final int MIN_HEIGHT  = 120;

    // Layout constants (1:1 with drawDraggable)
    private static final float HEADER_H = 14f;
    private static final int   PADDING  = 3;

    // ══════════════════════════════════════════════════════════════════════════
    // SCOREBOARD STATE — volatile for render-thread visibility
    // ══════════════════════════════════════════════════════════════════════════

    /**
     * Pre-sorted, team-decorated entry texts.
     * 1:1 with original {@code List<ScoreboardEntry> scoreboardEntries} field.
     */
    private volatile List<Text> cachedEntries     = List.of();
    private volatile Text       cachedObjectiveName = Text.empty();

    /**
     * Computed layout dimensions — updated in onTick() using FontRenderer.
     * Stored so HudManager can reserve the correct bounding box.
     */
    private volatile int cachedWidth  = MIN_WIDTH;
    private volatile int cachedHeight = MIN_HEIGHT;

    // ══════════════════════════════════════════════════════════════════════════
    // SERVICES
    // ══════════════════════════════════════════════════════════════════════════

    @Nullable private MinecraftClient client;
    private boolean hudManagerAvailable;

    // ══════════════════════════════════════════════════════════════════════════
    // SETTINGS (2 настройки 1:1)
    // ══════════════════════════════════════════════════════════════════════════

    private final ScoreboardSettings settings = new ScoreboardSettings();

    // ══════════════════════════════════════════════════════════════════════════
    // FEATURE — identity
    // ══════════════════════════════════════════════════════════════════════════

    @Override @NotNull public String id()           { return "scoreboard"; }
    @Override @NotNull public String displayName()  { return "ScoreBoard"; }
    @Override @NotNull public String description()  { return "Custom sidebar scoreboard panel"; }
    @Override @NotNull public FeatureCategory category() { return FeatureCategory.CLIENT; }
    @Override @NotNull public FeatureSettings settings()  { return settings; }

    // ══════════════════════════════════════════════════════════════════════════
    // HUD ELEMENT — identity & geometry
    // ══════════════════════════════════════════════════════════════════════════

    @Override @NotNull public String elementId()           { return "scoreboard"; }
    @Override @NotNull public String elementDisplayName()  { return "ScoreBoard"; }

    /**
     * canDrag = true — 1:1 with original {@code super("ScoreBoard", 10, 100, 100, 120, true)}.
     */
    @Override public boolean canDrag() { return true; }

    @Override public int defaultX() { return DEFAULT_X; }
    @Override public int defaultY() { return DEFAULT_Y; }

    /**
     * Dynamic width computed from scoreboard entry text widths.
     * 1:1 with original: {@code setWidth((int)Math.max(font.getStringWidth(text) + padding*2 + 1, 100))}.
     */
    @Override
    public int getWidth(@NotNull DrawContext ctx) {
        return cachedWidth;
    }

    /**
     * Dynamic height computed from entry count + header.
     * 1:1 with original: {@code setHeight((int)(showHeader ? headerH + contentH : contentH))}.
     */
    @Override
    public int getHeight(@NotNull DrawContext ctx) {
        return cachedHeight;
    }

    /**
     * Visible when SIDEBAR objective has entries.
     * 1:1 with original: {@code !scoreboardEntries.isEmpty()}.
     */
    @Override
    public boolean isVisible() {
        if (client == null || client.world == null) return false;
        if (!settings.enabled().isEnabled()) return false;
        return !cachedEntries.isEmpty();
    }

    /** Vanilla fallback — active HUD theme provides {@code ScoreboardHudRenderer}. */
    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {}

    // ══════════════════════════════════════════════════════════════════════════
    // FEATURE — lifecycle
    // ══════════════════════════════════════════════════════════════════════════

    @Override
    public void onRegister(@NotNull FeatureContext ctx) {
        client = ctx.client();
        ctx.services().register(ScoreboardHudSettings.class, this);

        HudManagerService hudManager = ctx.services().get(HudManagerService.class).orElse(null);
        if (hudManager == null) {
            hudManagerAvailable = false;
            HoloLogger.error("ScoreboardFeature: HudManagerService not found — HUD element will not render");
            return;
        }
        hudManager.register(this);
        hudManagerAvailable = true;
        HoloLogger.info("ScoreboardFeature: registered in HudManager");
    }

    @Override
    public void onEnable(@NotNull FeatureContext ctx) {
        cachedEntries = List.of();
        cachedObjectiveName = Text.empty();
    }

    @Override
    public void onTick(@NotNull FeatureContext ctx) {
        if (client == null || client.world == null) {
            cachedEntries = List.of();
            cachedObjectiveName = Text.empty();
            recomputeDimensions(List.of(), false);
            return;
        }

        Scoreboard sb = client.world.getScoreboard();
        ScoreboardObjective obj = sb.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);

        if (obj == null) {
            cachedEntries = List.of();
            cachedObjectiveName = Text.empty();
            recomputeDimensions(List.of(), false);
            return;
        }

        // 1:1 with original tick():
        // getScoreboardEntries(objective).stream()
        //   .sorted(comparing(::comp_2128).reversed().thenComparing(::comp_2127, CASE_INSENSITIVE))
        //   .toList()
        List<Text> newEntries = sb.getScoreboardEntries(obj)
                .stream()
                .sorted(Comparator.comparingInt(ScoreboardEntry::value).reversed()
                        .thenComparing(ScoreboardEntry::owner, String.CASE_INSENSITIVE_ORDER))
                .map(entry -> (Text) Team.decorateName(
                        sb.getScoreHolderTeam(entry.owner()),
                        Text.literal(entry.owner())
                ))
                .collect(Collectors.toList());

        cachedEntries = List.copyOf(newEntries);
        cachedObjectiveName = obj.getDisplayName();

        recomputeDimensions(newEntries, settings.showHeader.isEnabled());
    }

    @Override
    public void onRender(@NotNull RenderContext ctx) {
        // Rendering delegated to active HUD theme (ScoreboardHudRenderer)
    }

    @Override
    public void onDisable(@NotNull FeatureContext ctx) {
        cachedEntries = List.of();
        cachedObjectiveName = Text.empty();
    }

    @Override
    @NotNull
    public HealthStatus healthCheck() {
        if (!hudManagerAvailable) return HealthStatus.failed("HudManagerService not available");
        return HealthStatus.ok();
    }

    // ══════════════════════════════════════════════════════════════════════════
    // SCOREBOARD HUD SETTINGS — accessors
    // ══════════════════════════════════════════════════════════════════════════

    @Override public boolean showHeader()   { return settings.showHeader.isEnabled(); }
    @Override public boolean darkenHeader() { return settings.darkenHeader.isEnabled(); }

    @Override
    @NotNull
    public List<Text> entries() {
        return cachedEntries;
    }

    @Override
    @NotNull
    public Text objectiveName() {
        return cachedObjectiveName;
    }

    // ══════════════════════════════════════════════════════════════════════════
    // HELPERS
    // ══════════════════════════════════════════════════════════════════════════

    /**
     * Recomputes {@link #cachedWidth} / {@link #cachedHeight} from current entry list.
     *
     * <p>1:1 with original drawDraggable():
     * <pre>
     * int width = (int)Math.max(font.getStringWidth(text) + padding * 2 + 1.0F, 100.0F);
     * float contentHeight = font.getStringHeight(text) / 2.16F + padding;
     * float totalHeight = showHeader ? headerHeight + contentHeight : contentHeight;
     * </pre>
     * </p>
     */
    private void recomputeDimensions(@NotNull List<Text> entries, boolean showHeader) {
        if (entries.isEmpty()) {
            cachedWidth  = MIN_WIDTH;
            cachedHeight = MIN_HEIGHT;
            return;
        }

        // Build combined multi-line text — same as renderer will do
        FontRenderer font = Fonts.getSize(16);
        MutableText combined = buildCombinedText(entries);

        // 1:1: int width = (int)Math.max(font.getStringWidth(text) + padding * 2 + 1.0F, 100.0F)
        int width = (int) Math.max(font.getStringWidth(combined) + PADDING * 2f + 1f, MIN_WIDTH);

        // 1:1: float contentHeight = font.getStringHeight(text) / 2.16F + padding
        float contentH = font.getStringHeight(combined) / 2.16f + PADDING;

        // 1:1: float totalHeight = showHeader ? headerHeight + contentHeight : contentHeight
        int height = (int) (showHeader ? HEADER_H + contentH : contentH);

        cachedWidth  = width;
        cachedHeight = Math.max(height, 1);
    }

    /**
     * Builds a multi-line {@link MutableText} by joining entry texts with newlines.
     * 1:1 with original: {@code entries.forEach(e -> text.append(...).append("\n"))}.
     */
    @NotNull
    static MutableText buildCombinedText(@NotNull List<Text> entries) {
        MutableText combined = Text.empty();
        for (Text entry : entries) {
            combined.append(entry).append("\n");
        }
        return combined;
    }

    // ══════════════════════════════════════════════════════════════════════════
    // INNER SETTINGS CLASS
    // ══════════════════════════════════════════════════════════════════════════

    private final class ScoreboardSettings extends AbstractFeatureSettings {

        /**
         * showHeader — default=true.
         * 1:1 with original: {@code showHeader.setValue(true)}.
         */
        final BooleanSettingImpl showHeader = register(new BooleanSettingImpl(
                "show_header",
                "Show Header",
                "Display the header bar with the objective name",
                true
        ));

        /**
         * darkenHeader — default=true, visible: showHeader.
         * 1:1 with original: {@code darkenHeader.setValue(true).visible(showHeader::isValue)}.
         */
        final BooleanSettingImpl darkenHeader = register(createDarkenHeader());

        private BooleanSettingImpl createDarkenHeader() {
            BooleanSettingImpl s = new BooleanSettingImpl(
                    "darken_header",
                    "Darken Header",
                    "Apply a darker background colour to the header bar",
                    true
            );
            s.visibleWhen(showHeader::isEnabled);
            return s;
        }
    }
}
