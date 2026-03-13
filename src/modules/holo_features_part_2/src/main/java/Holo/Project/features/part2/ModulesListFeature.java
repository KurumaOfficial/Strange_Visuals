/**
 * ModulesList HUD feature.
 *
 * <p>Displays a dynamic, animated list of currently-enabled client features on the HUD.
 * Each entry slides in from the screen edge and fades out as features are toggled.
 * Features in the {@code HUD} category are collapsed into a single synthetic {@code "HUD"}
 * header entry rather than listed individually.</p>
 *
 * <h2>Маппинг оригинала:</h2>
 * <pre>
 * modules/hud/ModulesList.java   →  ModulesListFeature (Feature + HudElement + ModulesListHudSettings)
 * draggables/ModulesList.java    →  ModulesListHudRenderer (holo_hud_theme_1)
 * super("ModulesList", 0, 3, …)  →  defaultX() = screenWidth − 105,  defaultY() = 3
 * </pre>
 *
 * <h2>Настройки (6, 1:1 с оригиналом):</h2>
 * <pre>
 * sort_mode         SelectSetting   "Length" | "Settings Count"   default="Length"
 * show_background   Boolean         default=true
 * lowercase         Boolean         default=false
 * gradient_text     Boolean         default=true
 * side_line         Boolean         default=true
 * gradient_sl       Boolean         default=true   visible: side_line=true
 * </pre>
 *
 * <h2>Фильтрация (как в оригинале):</h2>
 * <ul>
 *   <li>Фичи категории HUD → не показываются по отдельности;
 *       если хотя бы одна HUD-фича включена — появляется синтетический
 *       заголовок {@code "HUD"}.</li>
 *   <li>Фичи {@code "language"} и {@code "modules_list"} → всегда исключаются.</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.features.part2;

import Holo.Project.api.animation.Animation;
import Holo.Project.api.animation.AnimationFactory;
import Holo.Project.api.animation.Direction;
import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureCategory;
import Holo.Project.api.feature.FeatureManagerService;
import Holo.Project.api.feature.context.FeatureContext;
import Holo.Project.api.feature.context.RenderContext;
import Holo.Project.api.feature.health.HealthStatus;
import Holo.Project.api.feature.setting.BooleanSetting;
import Holo.Project.api.feature.setting.FeatureSettings;
import Holo.Project.api.feature.setting.SelectSetting;
import Holo.Project.api.feature.setting.impl.AbstractFeatureSettings;
import Holo.Project.api.feature.setting.impl.BooleanSettingImpl;
import Holo.Project.api.feature.setting.impl.SelectSettingImpl;
import Holo.Project.api.feature.settings.ModulesListEntry;
import Holo.Project.api.feature.settings.ModulesListHudSettings;
import Holo.Project.api.hud.HudElement;
import Holo.Project.api.hud.HudManagerService;
import Holo.Project.api.system.font.FontRenderer;
import Holo.Project.api.system.font.Fonts;
import Holo.Project.api.util.HoloLogger;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public final class ModulesListFeature implements Feature, HudElement, ModulesListHudSettings {

    // ─────────────────────────────────────────────────── layout constants ──

    /** Pixel height of a single module row. Original: 12. */
    private static final int   LINE_HEIGHT           = 12;
    /** Horizontal padding inside the container. Original: 4. */
    private static final int   PADDING               = 4;
    /** Width of the decorative side line in pixels. Original: 2.5. */
    private static final float SIDE_LINE_WIDTH       = 2.5f;
    /** Slide-in / fade animation duration (ms). Original: 100 ms linear. */
    private static final int   ANIMATION_DURATION_MS = 100;
    /** Default Y position on screen. Original: super("ModulesList", 0, 3, …). */
    private static final int   DEFAULT_Y             = 3;
    /** Font size matching the original Fonts.getSize(15, INTER_BOLD). */
    private static final int   FONT_SIZE             = 15;
    /** Minimum width for getWidth() when no entries are tracked yet. */
    private static final float MIN_WIDTH_PX          = 30f;

    // ─────────────────────────────── synthetic entry IDs (§ prefix = not a real feature) ──

    /**
     * Synthetic ID for the "HUD" category group header.
     * The § prefix cannot appear in real snake_case feature IDs.
     */
    private static final String SYNTHETIC_HUD_ID = "§hud";

    /** Raw display name for the synthetic HUD header. */
    private static final String HUD_HEADER_NAME = "HUD";

    /** Feature IDs excluded from the list. Mirrors original class-name exclusions. */
    private static final Set<String> EXCLUDED_IDS = Set.of("language", "modules_list");

    // ──────────────────────────────────────────────────────── field state ──

    private final ModulesListSettings settings = new ModulesListSettings();

    /**
     * Ordered map of currently-tracked entries (visible + fading out).
     * <em>Must only be accessed from the game-tick thread.</em>
     */
    private final Map<String, TrackedModule> trackedModules = new LinkedHashMap<>();

    /**
     * Immutable render snapshot. Written by the tick thread via volatile
     * assignment; read by the render thread.
     */
    private volatile List<ModulesListEntry> renderEntries = List.of();

    /**
     * Maximum display-name width (pixels) across all tracked entries.
     * Used by {@link #getWidth(DrawContext)} so the HudManager allocates the
     * correct bounding box.
     */
    private volatile float cachedMaxWidth = MIN_WIDTH_PX;

    private MinecraftClient       client;
    private AnimationFactory      animationFactory;
    private FeatureManagerService featureManager;
    private boolean               hudManagerAvailable;

    /**
     * Lazily-resolved INTER_BOLD 15pt font renderer.
     * {@code Fonts.init()} may not have run at {@link #onRegister} time, so we
     * defer the first lookup to the tick thread after init is complete.
     */
    private @Nullable FontRenderer modulesFont;

    // ──────────────────────────────────────────────────── Feature identity ──

    @Override @NotNull public String id()          { return "modules_list"; }
    @Override @NotNull public String displayName() { return "Modules List"; }
    @Override @NotNull public String description() { return "List of active modules"; }
    @Override @NotNull public FeatureCategory category() { return FeatureCategory.CLIENT; }
    @Override @NotNull public FeatureSettings settings() { return settings; }

    // ─────────────────────────────────────────────────── Feature lifecycle ──

    @Override
    public void onRegister(@NotNull FeatureContext ctx) {
        client           = ctx.client();
        animationFactory = ctx.services().require(AnimationFactory.class);
        featureManager   = ctx.services().require(FeatureManagerService.class);

        // Expose render-state so holo_hud_theme_1 can read settings + entries
        ctx.services().register(ModulesListHudSettings.class, this);

        HudManagerService hudManager = ctx.services().get(HudManagerService.class).orElse(null);
        if (hudManager == null) {
            hudManagerAvailable = false;
            HoloLogger.error("ModulesListFeature: HudManagerService not found — HUD element will not render");
            return;
        }
        hudManager.register(this);
        hudManagerAvailable = true;
    }

    @Override
    public void onEnable(@NotNull FeatureContext ctx) {
        // Snap to current game state without waiting for the first tick
        trackedModules.clear();
        renderEntries  = List.of();
        cachedMaxWidth = MIN_WIDTH_PX;
        syncState();
    }

    @Override
    public void onDisable(@NotNull FeatureContext ctx) {
        trackedModules.clear();
        renderEntries  = List.of();
        cachedMaxWidth = MIN_WIDTH_PX;
    }

    @Override
    public void onTick(@NotNull FeatureContext ctx) {
        if (featureManager == null || animationFactory == null) return;
        syncState();
    }

    @Override
    public void onRender(@NotNull RenderContext ctx) {
        // Rendering fully delegated to the active HUD theme (ModulesListHudRenderer).
    }

    @Override
    public void onWorldChange(@NotNull FeatureContext ctx) {
        // Module list doesn't depend on world state — no-op.
    }

    @Override
    @NotNull
    public HealthStatus healthCheck() {
        if (!hudManagerAvailable)  return HealthStatus.failed("HudManagerService not available");
        if (animationFactory == null) return HealthStatus.failed("AnimationFactory not available");
        if (featureManager   == null) return HealthStatus.failed("FeatureManagerService not available");
        return HealthStatus.ok();
    }

    // ─────────────────────────────────────────────────────── HudElement ──

    @Override @NotNull public String elementId()          { return "modules_list"; }
    @Override @NotNull public String elementDisplayName() { return "Modules List"; }

    @Override
    @NotNull
    public String hudStyleId() {
        return HudElement.styleDisplayToId(settings.hudStyle.value());
    }

    @Override
    public boolean isVisible() {
        return client != null
            && settings.enabled().isEnabled()
            && (!renderEntries.isEmpty() || client.currentScreen instanceof ChatScreen);
    }

    /**
     * Default X positions the list near the right edge of the screen,
     * mirroring the original's lazy init of {@code x = screenWidth − 105}.
     */
    @Override
    public int defaultX() {
        if (client != null && client.getWindow() != null) {
            return client.getWindow().getScaledWidth() - 105;
        }
        return 0;
    }

    @Override
    public int defaultY() {
        return DEFAULT_Y;
    }

    @Override
    public int getWidth(@NotNull DrawContext ctx) {
        float sideW = settings.sideLine.isEnabled() ? SIDE_LINE_WIDTH : 0f;
        return (int) Math.ceil(cachedMaxWidth + PADDING * 2 + sideW);
    }

    @Override
    public int getHeight(@NotNull DrawContext ctx) {
        int count = renderEntries.size();
        return Math.max(LINE_HEIGHT, count * LINE_HEIGHT);
    }

    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {
        // Vanilla fallback — the active HUD theme provides ModulesListHudRenderer.
    }

    // ─────────────────────────────── ModulesListHudSettings (interface) ──

    @Override @NotNull
    public String sortMode()          { return settings.sortMode.value(); }

    @Override
    public boolean showBackground()   { return settings.showBackground.isEnabled(); }

    @Override
    public boolean lowercase()        { return settings.lowercase.isEnabled(); }

    @Override
    public boolean gradientText()     { return settings.gradientText.isEnabled(); }

    @Override
    public boolean sideLine()         { return settings.sideLine.isEnabled(); }

    @Override
    public boolean gradientSideLine() { return settings.gradientSideLine.isEnabled(); }

    @Override @NotNull
    public List<ModulesListEntry> entries() { return renderEntries; }

    // ────────────────────────────────────────────────── state management ──

    /**
     * Core per-tick synchronisation.
     *
     * <ol>
     *   <li>Determine which feature IDs should be visible right now.</li>
     *   <li>Create {@link TrackedModule} entries for newly-visible IDs.</li>
     *   <li>Set animation directions (FORWARDS = appearing, BACKWARDS = fading).</li>
     *   <li>Compute sorted order and smooth-lerp Y positions.</li>
     *   <li>Prune fully-faded entries and publish immutable render snapshot.</li>
     * </ol>
     */
    private void syncState() {

        // ── 1. Determine visible IDs ───────────────────────────────────────
        Set<String> visibleIds   = new LinkedHashSet<>();
        boolean     anyHudActive = false;

        for (Feature f : featureManager.getAllFeatures()) {
            if (EXCLUDED_IDS.contains(f.id())) continue;
            if (!featureManager.isEnabled(f.id())) continue;

            if (f instanceof HudElement) {
                anyHudActive = true;
            } else {
                visibleIds.add(f.id());
            }
        }
        if (anyHudActive) {
            visibleIds.add(SYNTHETIC_HUD_ID);
        }

        // ── 2. Instantiate TrackedModules for newly-visible real features ──
        for (Feature f : featureManager.getAllFeatures()) {
            String fid = f.id();
            if (!visibleIds.contains(fid) || trackedModules.containsKey(fid)) continue;
            trackedModules.put(fid, createTracked(fid, f.displayName(), f.settings().all().size()));
        }

        // Synthetic HUD group header
        if (visibleIds.contains(SYNTHETIC_HUD_ID) && !trackedModules.containsKey(SYNTHETIC_HUD_ID)) {
            trackedModules.put(SYNTHETIC_HUD_ID, createTracked(SYNTHETIC_HUD_ID, HUD_HEADER_NAME, 0));
        }

        // ── 3. Set animation directions ───────────────────────────────────
        for (Map.Entry<String, TrackedModule> entry : trackedModules.entrySet()) {
            Direction dir = visibleIds.contains(entry.getKey()) ? Direction.FORWARDS : Direction.BACKWARDS;
            entry.getValue().animation.setDirection(dir);
        }

        // ── 4. Compute canonical sorted order and target Y positions ──────
        List<String> sortedIds = buildSortedIds();

        for (int i = 0; i < sortedIds.size(); i++) {
            TrackedModule t = trackedModules.get(sortedIds.get(i));
            if (t == null) continue;
            float targetY = i * LINE_HEIGHT;
            if (t.currentY < 0f) {
                t.currentY = targetY;                       // snap to position on first appearance
            } else {
                t.currentY += (targetY - t.currentY) * 0.3f; // exponential-decay smooth lerp
            }
        }

        // ── 5. Prune faded entries and rebuild immutable render snapshot ───
        boolean      lc   = settings.lowercase.isEnabled();
        FontRenderer font = getFont();

        List<ModulesListEntry> next = new ArrayList<>(trackedModules.size());
        float maxW = MIN_WIDTH_PX;

        Iterator<Map.Entry<String, TrackedModule>> iter = trackedModules.entrySet().iterator();
        while (iter.hasNext()) {
            TrackedModule t = iter.next().getValue();
            float progress = t.animation.getOutputFloat();

            // Remove entries that have fully faded out
            if (t.animation.isFinished(Direction.BACKWARDS) && progress <= 0.01f) {
                iter.remove();
                continue;
            }
            // Skip entries that haven't started appearing yet
            if (progress <= 0.01f) continue;

            String displayName = lc ? t.rawDisplayName.toLowerCase(Locale.ROOT) : t.rawDisplayName;
            if (font != null) {
                maxW = Math.max(maxW, font.getStringWidth(displayName));
            }

            int lineIdx = sortedIds.indexOf(t.featureId);
            next.add(new ModulesListEntry(
                displayName,
                Math.min(1f, progress),
                t.currentY,
                Math.max(0, lineIdx)
            ));
        }

        // Sort by smooth Y so renderer processes entries top-to-bottom
        next.sort(Comparator.comparingDouble(ModulesListEntry::currentY));

        // Re-assign lineIndex to reflect final render order (drives gradient colour)
        List<ModulesListEntry> finalEntries = new ArrayList<>(next.size());
        for (int i = 0; i < next.size(); i++) {
            ModulesListEntry e = next.get(i);
            finalEntries.add(new ModulesListEntry(e.displayName(), e.animationProgress(), e.currentY(), i));
        }

        cachedMaxWidth = maxW;
        renderEntries  = finalEntries.isEmpty() ? List.of() : List.copyOf(finalEntries);
    }

    /**
     * Returns a sorted list of all currently-tracked feature IDs.
     * Sorting obeys the user's {@code sort_mode} setting.
     */
    private List<String> buildSortedIds() {
        List<String> ids  = new ArrayList<>(trackedModules.keySet());
        FontRenderer font = getFont();
        boolean      lc   = settings.lowercase.isEnabled();

        if ("Settings Count".equals(settings.sortMode.value())) {
            ids.sort(Comparator.<String, Integer>comparing(id -> {
                TrackedModule t = trackedModules.get(id);
                return t != null ? t.settingsCount : 0;
            }).reversed());
        } else { // "Length" (default)
            ids.sort(Comparator.<String, Double>comparing(id -> {
                TrackedModule t = trackedModules.get(id);
                if (t == null || font == null) return 0.0;
                String name = lc ? t.rawDisplayName.toLowerCase(Locale.ROOT) : t.rawDisplayName;
                return (double) font.getStringWidth(name);
            }).reversed());
        }
        return ids;
    }

    /**
     * Creates a new {@link TrackedModule} with a FORWARDS animation already running.
     *
     * @param featureId      feature / synthetic ID
     * @param rawDisplayName unprocessed display name (lowercase applied at render time)
     * @param settingsCount  total settings count (used for "Settings Count" sort)
     */
    private TrackedModule createTracked(String featureId, String rawDisplayName, int settingsCount) {
        Animation anim = animationFactory.linear(ANIMATION_DURATION_MS);
        anim.setDirection(Direction.FORWARDS);
        return new TrackedModule(featureId, rawDisplayName, settingsCount, anim);
    }

    /**
     * Lazily resolves the INTER_BOLD 15pt font renderer.
     * Returns {@code null} if {@code Fonts.init()} has not completed yet.
     */
    @Nullable
    private FontRenderer getFont() {
        FontRenderer f = modulesFont;
        if (f == null) {
            try {
                f = Fonts.getSize(FONT_SIZE, Fonts.Type.INTER_BOLD);
                modulesFont = f;
            } catch (Exception ex) {
                HoloLogger.debug("ModulesListFeature: font not ready yet — {}", ex.getMessage());
            }
        }
        return f;
    }

    // ────────────────────────────────────────────────────── inner types ──

    /**
     * Mutable per-entry animation tracking state.
     * Instances are owned exclusively by the game-tick thread.
     */
    private static final class TrackedModule {

        /** Feature ID or synthetic ID ({@code "§hud"}). */
        final String    featureId;

        /** Unprocessed display name — lowercase applied lazily during snapshot build. */
        final String    rawDisplayName;

        /** Total registered settings count — used for "Settings Count" sort mode. */
        final int       settingsCount;

        /** Visibility animation (linear, 100 ms). FORWARDS = appearing, BACKWARDS = fading. */
        final Animation animation;

        /**
         * Smoothly-interpolated Y offset (pixels from element top).
         * Initialised to {@code -1} as a sentinel; snaps to target on the first tick.
         */
        float currentY;

        TrackedModule(String featureId, String rawDisplayName, int settingsCount, Animation animation) {
            this.featureId      = featureId;
            this.rawDisplayName = rawDisplayName;
            this.settingsCount  = settingsCount;
            this.animation      = animation;
            this.currentY       = -1f;
        }
    }

    /**
     * Inner settings container — 6 settings, 1:1 with
     * {@code modules/hud/ModulesList.java} from the original.
     */
    static final class ModulesListSettings extends AbstractFeatureSettings {

        /** Sort criterion: text pixel width ("Length") or settings count. */
        final SelectSetting<String> sortMode = register(
            new SelectSettingImpl<>(
                "sort_mode",
                "Sort Mode",
                "Sort visible modules by display-name width or settings count",
                "Length",
                List.of("Length", "Settings Count")
            )
        );

        /** Whether to draw a background panel behind the list. */
        final BooleanSetting showBackground = register(
            new BooleanSettingImpl(
                "show_background",
                "Show Background",
                "Draw a translucent background behind the modules list",
                true
            )
        );

        /** Display module names in all-lowercase. */
        final BooleanSetting lowercase = register(
            new BooleanSettingImpl(
                "lowercase",
                "Lowercase",
                "Render all module names in lowercase",
                false
            )
        );

        /** Colour module names with the client accent gradient. */
        final BooleanSetting gradientText = register(
            new BooleanSettingImpl(
                "gradient_text",
                "Gradient Text",
                "Colour module names with the animated accent gradient",
                true
            )
        );

        /** Show a thin accent side-line beside each entry. */
        final BooleanSetting sideLine = register(
            new BooleanSettingImpl(
                "side_line",
                "Side Line",
                "Draw a thin accent line beside each module name",
                true
            )
        );

        /** Gradient progression across side-line colours. Visible only when Side Line is on. */
        final BooleanSetting gradientSideLine = register(createGradientSideLineSetting());

        final SelectSettingImpl<String> hudStyle = register(new SelectSettingImpl<>(
            "hud_style",
            "HUD Style",
            "Default",
            List.of("Default", "Theme 1", "Theme 2", "Theme 3", "None")
        ));

        private BooleanSettingImpl createGradientSideLineSetting() {
            BooleanSettingImpl s = new BooleanSettingImpl(
                "gradient_side_line",
                "Gradient Side Line",
                "Use a gradient colour progression across all side lines",
                true
            );
            s.visibleWhen(() -> sideLine.isEnabled());
            return s;
        }
    }
}
