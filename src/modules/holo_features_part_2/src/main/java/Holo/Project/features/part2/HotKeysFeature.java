/**
 * HotKeys HUD feature.
 *
 * <p>Displays a list of features that have a key-binding assigned.
 * In {@code Active} mode only currently-enabled features appear (with animated entry/exit).
 * In {@code All} mode every bound feature is shown; active ones are rendered in bold.</p>
 *
 * <h2>Маппинг оригинала:</h2>
 * <pre>
 * modules/hud/HotKeys.java   →  HotKeysFeature (Feature + HudElement + HotKeysHudSettings)
 * draggables/HotKeys.java    →  HotKeysHudRenderer (holo_hud_theme_1)
 * super("HotKeys", 300, 10, 80, 23, true)  →  defaultX()=300, defaultY()=10
 * </pre>
 *
 * <h2>Настройки (3, 1:1 с оригиналом):</h2>
 * <pre>
 * mode          SelectSetting  "Active" | "All"   default="All"
 * showHeader    Boolean        default=true
 * darkenHeader  Boolean        default=true  visible: showHeader=true
 * </pre>
 *
 * <h2>Фильтрация:</h2>
 * <ul>
 *   <li>Only features where {@code canBind() == true} AND {@code getKey() >= 0}.</li>
 *   <li>Active mode: also requires {@code isEnabled() == true} (or fading out).</li>
 *   <li>All mode: all bound features regardless of enabled state.</li>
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
import Holo.Project.api.feature.settings.HotKeysEntry;
import Holo.Project.api.feature.settings.HotKeysHudSettings;
import Holo.Project.api.hud.HudElement;
import Holo.Project.api.hud.HudManagerService;
import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import Holo.Project.api.util.HoloLogger;
import Holo.Project.rendering.util.StringUtil;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class HotKeysFeature implements Feature, HudElement, HotKeysHudSettings {

    // ────────────────────────────────────────────────── layout constants ──

    /** Default X — mirrors {@code super("HotKeys", 300, 10, ...)}. */
    private static final int   DEFAULT_X          = 300;

    /** Default Y — mirrors {@code super("HotKeys", …, 10, …)}. */
    private static final int   DEFAULT_Y          = 10;

    /** Height of the header strip in pixels. Original: 16. */
    private static final float HEADER_HEIGHT      = 16f;

    /** Height of a single entry row in pixels. Original: 11. */
    private static final float LINE_HEIGHT        = 11f;

    /** Initial body top-padding in pixels. Original: 7. */
    private static final float BODY_PADDING_Y     = 7f;

    /** Minimum element width in pixels. Original: 80. */
    private static final float MIN_WIDTH          = 80f;

    /**
     * Additional horizontal padding added to the maximum text width to produce element width.
     * Original: {@code currentFont.getStringWidth(name + " - " + bind) + 15.0F}.
     */
    private static final float ENTRY_EXTRA_W      = 15f;

    /** Animation duration in ms. Uses decelerate (same feel as original module animations). */
    private static final int   ANIMATION_MS       = 200;

    /** Font size for entry names. Original: Fonts.getSize(13, INTER_DEFAULT / INTER_BOLD). */
    private static final int   FONT_ENTRY_SIZE    = 13;

    /** Font size for the header label. Original: Fonts.getSize(15, INTER_DEFAULT). */
    private static final int   FONT_HEADER_SIZE   = 15;

    // ────────────────────────────────────────────────────── field state ──

    private final HotKeysSettings settings = new HotKeysSettings();

    /**
     * Currently tracked entries — includes both visible and fading-out items.
     * <em>Must only be accessed from the game-tick thread.</em>
     */
    private final Map<String, TrackedEntry> trackedEntries = new LinkedHashMap<>();

    /** Immutable render snapshot written by the tick thread. */
    private volatile List<HotKeysEntry> renderEntries = List.of();

    /** Cached total element width updated each tick from entry widths. */
    private volatile float cachedWidth = MIN_WIDTH;

    /**
     * Cached animated total height updated each tick.
     * In "Active" mode this changes frame-by-frame as animations progress.
     */
    private volatile float cachedHeight = HEADER_HEIGHT + BODY_PADDING_Y;

    private MinecraftClient       client;
    private AnimationFactory      animationFactory;
    private FeatureManagerService featureManager;
    private boolean               hudManagerAvailable;

    /** Lazily-resolved entry font renderers. */
    private @Nullable FontRenderer fontNormal;
    private @Nullable FontRenderer fontBold;

    // ─────────────────────────────────────────────────── Feature identity ──

    @Override @NotNull public String id()          { return "hot_keys"; }
    @Override @NotNull public String displayName() { return "HotKeys"; }
    @Override @NotNull public String description() { return "Active keybinds"; }
    @Override @NotNull public FeatureCategory category() { return FeatureCategory.CLIENT; }
    @Override @NotNull public FeatureSettings settings() { return settings; }

    // ─────────────────────────────────────────────────── Feature lifecycle ──

    @Override
    public void onRegister(@NotNull FeatureContext ctx) {
        client           = ctx.client();
        animationFactory = ctx.services().require(AnimationFactory.class);
        featureManager   = ctx.services().require(FeatureManagerService.class);

        ctx.services().register(HotKeysHudSettings.class, this);

        HudManagerService hudManager = ctx.services().get(HudManagerService.class).orElse(null);
        if (hudManager == null) {
            hudManagerAvailable = false;
            HoloLogger.error("HotKeysFeature: HudManagerService not found — HUD element will not render");
            return;
        }
        hudManager.register(this);
        hudManagerAvailable = true;
    }

    @Override
    public void onEnable(@NotNull FeatureContext ctx) {
        trackedEntries.clear();
        renderEntries = List.of();
        syncState();
    }

    @Override
    public void onDisable(@NotNull FeatureContext ctx) {
        trackedEntries.clear();
        renderEntries = List.of();
    }

    @Override
    public void onTick(@NotNull FeatureContext ctx) {
        if (featureManager == null || animationFactory == null) return;
        syncState();
    }

    @Override
    public void onRender(@NotNull RenderContext ctx) {
        // Rendering is delegated to the active HUD theme.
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

    @Override @NotNull public String elementId()          { return "hot_keys"; }
    @Override @NotNull public String elementDisplayName() { return "HotKeys"; }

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

    @Override public int defaultX() { return DEFAULT_X; }
    @Override public int defaultY() { return DEFAULT_Y; }

    @Override
    public int getWidth(@NotNull DrawContext ctx) {
        return (int) Math.ceil(cachedWidth);
    }

    @Override
    public int getHeight(@NotNull DrawContext ctx) {
        return (int) Math.ceil(cachedHeight);
    }

    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {
        // Vanilla fallback — active HUD theme provides HotKeysHudRenderer.
    }

    // ──────────────────────────────── HotKeysHudSettings (interface) ──

    @Override @NotNull public String mode()         { return settings.mode.value(); }
    @Override public boolean showHeader()           { return settings.showHeader.isEnabled(); }
    @Override public boolean darkenHeader()         { return settings.darkenHeader.isEnabled(); }
    @Override @NotNull public List<HotKeysEntry> entries() { return renderEntries; }

    // ─────────────────────────────────────────────── state management ──

    /**
     * Core per-tick synchronisation — mirrors {@code draggables/HotKeys.tick()}.
     *
     * <ol>
     *   <li>Collect all bound features ({@code canBind() && getKey() >= 0}).</li>
     *   <li>Create {@link TrackedEntry} for newly-bound features.</li>
     *   <li>Update mutable live fields (key, isActive) and set animation directions.</li>
     *   <li>Prune fully-faded entries and publish immutable render snapshot.</li>
     * </ol>
     */
    private void syncState() {
        String mode = settings.mode.value();

        // ── 1. Identify currently bound features ────────────────────────
        Set<String> boundIds = new LinkedHashSet<>();
        for (Feature f : featureManager.getAllFeatures()) {
            if (f.canBind() && f.getKey() >= 0) {
                boundIds.add(f.id());
            }
        }

        // ── 2. Add TrackedEntry for newly-bound features ─────────────────
        for (Feature f : featureManager.getAllFeatures()) {
            String fid = f.id();
            if (!boundIds.contains(fid) || trackedEntries.containsKey(fid)) continue;
            Animation anim = animationFactory.decelerate(ANIMATION_MS);
            anim.setDirection(Direction.FORWARDS);
            trackedEntries.put(fid, new TrackedEntry(fid, f.displayName(), f.getKey(), anim));
        }

        // ── 3. Update live data and animation directions ─────────────────
        for (Map.Entry<String, TrackedEntry> e : trackedEntries.entrySet()) {
            String fid = e.getKey();
            TrackedEntry t = e.getValue();

            boolean isBound   = boundIds.contains(fid);
            boolean isEnabled = featureManager.isEnabled(fid);

            t.isActive = isEnabled;
            if (isBound) {
                // Refresh key in case the user rebound while feature was tracked
                featureManager.getFeature(fid).ifPresent(f -> t.key = f.getKey());
            }

            // Visible = bound AND (All mode, OR Active mode with feature enabled)
            boolean shouldBeVisible = isBound && (mode.equals("All") || isEnabled);
            t.animation.setDirection(shouldBeVisible ? Direction.FORWARDS : Direction.BACKWARDS);
        }

        // ── 4. Rebuild render snapshot ────────────────────────────────────
        FontRenderer fNormal = getFontNormal();
        FontRenderer fBold   = getFontBold();

        List<HotKeysEntry> next  = new ArrayList<>(trackedEntries.size());
        float maxW         = MIN_WIDTH;
        float animBodyH    = BODY_PADDING_Y;

        Iterator<Map.Entry<String, TrackedEntry>> iter = trackedEntries.entrySet().iterator();
        while (iter.hasNext()) {
            TrackedEntry t       = iter.next().getValue();
            float        progress = t.animation.getOutputFloat();

            // Prune fully-faded entries
            if (t.animation.isFinished(Direction.BACKWARDS) && progress <= 0.01f) {
                iter.remove();
                continue;
            }
            if (progress <= 0.01f) continue;

            String bind   = StringUtil.getBindName(t.key);
            boolean bold  = mode.equals("All") && t.isActive;
            FontRenderer f = bold ? fBold : fNormal;

            if (f != null) {
                // Mirror original: font.getStringWidth(name + " - " + bind) + 15
                float entryW = f.getStringWidth(t.displayName + " - " + bind) + ENTRY_EXTRA_W;
                maxW = Math.max(maxW, entryW);
            }

            // In Active mode each entry's height contribution is scaled by animation progress
            animBodyH += mode.equals("Active") ? progress * LINE_HEIGHT : LINE_HEIGHT;
            next.add(new HotKeysEntry(t.displayName, bind, progress, t.isActive));
        }

        boolean showH = settings.showHeader.isEnabled();
        cachedWidth   = maxW;
        cachedHeight  = (showH ? HEADER_HEIGHT : 0f) + animBodyH;

        renderEntries = next.isEmpty() ? List.of() : List.copyOf(next);
    }

    // ──────────────────────────────────────────── lazy font helpers ──

    @Nullable
    private FontRenderer getFontNormal() {
        FontRenderer f = fontNormal;
        if (f == null) {
            try {
                f = Fonts.getSize(FONT_ENTRY_SIZE, Fonts.Type.INTER_DEFAULT);
                fontNormal = f;
            } catch (Exception ex) {
                HoloLogger.debug("HotKeysFeature: font not ready — {}", ex.getMessage());
            }
        }
        return f;
    }

    @Nullable
    private FontRenderer getFontBold() {
        FontRenderer f = fontBold;
        if (f == null) {
            try {
                f = Fonts.getSize(FONT_ENTRY_SIZE, Fonts.Type.INTER_BOLD);
                fontBold = f;
            } catch (Exception ex) {
                HoloLogger.debug("HotKeysFeature: bold font not ready — {}", ex.getMessage());
            }
        }
        return f;
    }

    // ──────────────────────────────────────────────── inner types ──

    /**
     * Mutable per-entry animation tracking state.
     * Owned exclusively by the game-tick thread.
     */
    private static final class TrackedEntry {

        /** Feature ID from {@link Feature#id()}. */
        final String    featureId;

        /** Display name — refreshed each tick in case it changes. */
        String          displayName;

        /** Bound GLFW key code — refreshed each tick in case it changes. */
        int             key;

        /** {@code true} if the feature is currently enabled. */
        boolean         isActive;

        /** Visibility animation — FORWARDS = appearing, BACKWARDS = fading. */
        final Animation animation;

        TrackedEntry(String featureId, String displayName, int key, Animation animation) {
            this.featureId   = featureId;
            this.displayName = displayName;
            this.key         = key;
            this.isActive    = false;
            this.animation   = animation;
        }
    }

    // ──────────────────────────────────────────── settings container ──

    /**
     * Settings container — 3 settings, 1:1 with
     * {@code modules/hud/HotKeys.java} from the original.
     */
    static final class HotKeysSettings extends AbstractFeatureSettings {

        /**
         * Display mode: show only active bound features, or all bound features.
         * Original: SelectSetting "All" selected by default.
         */
        final SelectSetting<String> mode = register(
            new SelectSettingImpl<>(
                "mode",
                "Mode",
                "Show only active (enabled) bound features, or all bound features",
                "All",
                List.of("Active", "All")
            )
        );

        /** Whether to render the HotKeys title strip above the list. */
        final BooleanSetting showHeader = register(
            new BooleanSettingImpl(
                "show_header",
                "Show Header",
                "Display the HotKeys title above the key list",
                true
            )
        );

        /** Use darker background for the header strip when it is shown. */
        final BooleanSetting darkenHeader = register(createDarkenHeaderSetting());

        final SelectSettingImpl<String> hudStyle = register(new SelectSettingImpl<>(
            "hud_style",
            "HUD Style",
            "Default",
            List.of("Default", "Theme 1", "Theme 2", "Theme 3", "None")
        ));

        private BooleanSettingImpl createDarkenHeaderSetting() {
            BooleanSettingImpl s = new BooleanSettingImpl(
                "darken_header",
                "Darken Header",
                "Use a darker background strip for the header area",
                true
            );
            s.visibleWhen(() -> showHeader.isEnabled());
            return s;
        }
    }
}
