/**
 * CoolDowns HUD feature.
 *
 * <p>Displays a list of items currently on cooldown (ender pearls, totems, shields, etc.).
 * Each entry shows the item icon, name, and remaining time in seconds.
 * Entries appear with a decelerate animation and fade out when the cooldown expires.</p>
 *
 * <h2>Маппинг оригинала:</h2>
 * <pre>
 * modules/hud/CoolDowns.java   →  CoolDownsFeature (Feature + HudElement + CoolDownsHudSettings)
 * draggables/CoolDowns.java    →  CoolDownsHudRenderer (holo_hud_theme_1)
 * super("CoolDowns", 120, 10, 80, 23, true)  →  defaultX()=120, defaultY()=10
 * </pre>
 *
 * <h2>Настройки (2, 1:1 с оригиналом):</h2>
 * <pre>
 * showHeader    Boolean  default=true
 * darkenHeader  Boolean  default=true  visible: showHeader=true
 * </pre>
 *
 * <h2>Источник данных:</h2>
 * <p>{@code MixinItemCooldownManager} calls {@link #onCooldownSet(ItemStack, int)} on the
 * game thread whenever a cooldown is applied.  {@link #onTick(FeatureContext)} checks for
 * expired cooldowns and drives the fade-out animation.</p>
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
import Holo.Project.api.feature.context.FeatureContext;
import Holo.Project.api.feature.context.RenderContext;
import Holo.Project.api.feature.health.HealthStatus;
import Holo.Project.api.feature.setting.BooleanSetting;
import Holo.Project.api.feature.setting.FeatureSettings;
import Holo.Project.api.feature.setting.impl.AbstractFeatureSettings;
import Holo.Project.api.feature.setting.impl.BooleanSettingImpl;
import Holo.Project.api.feature.setting.impl.SelectSettingImpl;
import Holo.Project.api.feature.settings.CoolDownsEntry;
import Holo.Project.api.feature.settings.CoolDownsHudSettings;
import Holo.Project.api.hud.HudElement;
import Holo.Project.api.hud.HudManagerService;
import Holo.Project.api.util.HoloLogger;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class CoolDownsFeature implements Feature, HudElement, CoolDownsHudSettings {

    // ─────────────────────────────────────────────────── layout constants ──

    /** Default X — mirrors {@code super("CoolDowns", 120, 10, ...)}. */
    private static final int DEFAULT_X = 120;

    /** Default Y — mirrors {@code super("CoolDowns", ..., 10, ...)}. */
    private static final int DEFAULT_Y = 10;

    /** Initial minimum element width in pixels. Original: 80. */
    private static final int MIN_WIDTH  = 80;

    /** Default element height placeholder. Original: 23. */
    private static final int MIN_HEIGHT = 23;

    /** Animation duration for appear / disappear. Original: DecelerateAnimation 150ms. */
    private static final int ANIMATION_MS = 150;

    // ─────────────────────────────────────────────────── settings ──

    private final CoolDownsSettings settings = new CoolDownsSettings();

    // ─────────────────────────────────────────────────── runtime state ──

    /**
     * Tracked cooldown entries keyed by Item identity.
     * Ordered by insertion — newest entries appear last.
     * <em>Must only be mutated from the game thread.</em>
     */
    private final Map<Item, TrackedCoolDown> tracked = new LinkedHashMap<>();

    /** Immutable render snapshot rebuilt every tick. Volatile for safe render-thread read. */
    private volatile List<CoolDownsEntry> renderEntries = List.of();

    /** Cached element dimensions updated each tick. */
    private volatile int cachedWidth  = MIN_WIDTH;
    private volatile int cachedHeight = MIN_HEIGHT;

    private @Nullable MinecraftClient  client;
    private @Nullable AnimationFactory animationFactory;
    private boolean                    hudManagerAvailable;

    // ──────────────────────────────────────────────── Feature identity ──

    @Override @NotNull public String id()           { return "cool_downs"; }
    @Override @NotNull public String displayName()  { return "CoolDowns"; }
    @Override @NotNull public FeatureCategory category() { return FeatureCategory.CLIENT; }
    @Override @NotNull public FeatureSettings settings() { return settings; }

    // ──────────────────────────────────────────── Feature lifecycle ──

    @Override
    public void onRegister(@NotNull FeatureContext ctx) {
        client           = ctx.client();
        animationFactory = ctx.services().require(AnimationFactory.class);

        ctx.services().register(CoolDownsHudSettings.class, this);

        HudManagerService hudManager = ctx.services().get(HudManagerService.class).orElse(null);
        if (hudManager == null) {
            hudManagerAvailable = false;
            HoloLogger.error("CoolDownsFeature: HudManagerService not found — HUD element will not render");
            return;
        }
        hudManager.register(this);
        hudManagerAvailable = true;
    }

    @Override
    public void onEnable(@NotNull FeatureContext ctx) {
        tracked.clear();
        renderEntries = List.of();
    }

    @Override
    public void onDisable(@NotNull FeatureContext ctx) {
        tracked.clear();
        renderEntries = List.of();
    }

    @Override
    public void onTick(@NotNull FeatureContext ctx) {
        if (client == null || client.player == null) return;
        tickCoolDowns();
    }

    @Override
    public void onRender(@NotNull RenderContext ctx) {
        // Rendering is delegated to the active HUD theme.
    }

    @Override
    @NotNull
    public HealthStatus healthCheck() {
        if (!hudManagerAvailable) return HealthStatus.failed("HudManagerService not available");
        if (animationFactory == null) return HealthStatus.failed("AnimationFactory not available");
        return HealthStatus.ok();
    }

    // ───────────────────────────────────────────────────── HudElement ──

    @Override @NotNull public String elementId()          { return "cool_downs"; }
    @Override @NotNull public String elementDisplayName() { return "CoolDowns"; }

    @Override
    @NotNull
    public String hudStyleId() {
        return HudElement.styleDisplayToId(settings.hudStyle.value());
    }

    @Override
    public boolean isVisible() {
        return client != null
            && settings.enabled().isEnabled()
            && (!renderEntries.isEmpty()
                || client.currentScreen instanceof ChatScreen);
    }

    @Override public int defaultX() { return DEFAULT_X; }
    @Override public int defaultY() { return DEFAULT_Y; }

    @Override
    public int getWidth(@NotNull DrawContext ctx) { return cachedWidth; }

    @Override
    public int getHeight(@NotNull DrawContext ctx) { return cachedHeight; }

    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {
        // Vanilla fallback — active HUD theme provides CoolDownsHudRenderer.
    }

    // ───────────────────────────────── CoolDownsHudSettings (interface) ──

    @Override public boolean showHeader()   { return settings.showHeader.isEnabled(); }
    @Override public boolean darkenHeader() { return settings.darkenHeader.isEnabled(); }

    @Override
    @NotNull
    public List<CoolDownsEntry> entries() { return renderEntries; }

    @Override
    public void onCooldownSet(@NotNull ItemStack stack, int durationTicks) {
        if (durationTicks <= 0 || animationFactory == null) return;

        Item item = stack.getItem();

        // Find the actual inventory stack for proper icon display.
        // The mixin may pass a default stack, so we look up the real item.
        ItemStack displayStack = findItemStack(item);

        Animation anim = animationFactory.decelerate(ANIMATION_MS);
        anim.setDirection(Direction.FORWARDS);
        tracked.put(item, new TrackedCoolDown(displayStack, durationTicks, anim));
    }

    // ──────────────────────────────────────────── tick state management ──

    /**
     * Per-tick update: checks for expired cooldowns, drives fade-out animations,
     * removes dead entries, and rebuilds the render snapshot.
     * Mirrors {@code draggables/CoolDowns.tick()} logic.
     */
    private void tickCoolDowns() {
        if (client == null || client.player == null) return;

        var manager = client.player.getItemCooldownManager();

        // ── Advance animations and detect expiry ──────────────────────────
        Iterator<Map.Entry<Item, TrackedCoolDown>> iter = tracked.entrySet().iterator();
        while (iter.hasNext()) {
            TrackedCoolDown cd = iter.next().getValue();

            if (!cd.fadingOut) {
                long elapsed    = System.currentTimeMillis() - cd.startMs;
                boolean expired = elapsed >= cd.durationMs
                    || !manager.isCoolingDown(cd.stack);
                if (expired) {
                    cd.fadingOut = true;
                    cd.anim.setDirection(Direction.BACKWARDS);
                }
            }

            // Prune fully-faded entries
            if (cd.fadingOut && cd.anim.isFinished(Direction.BACKWARDS)) {
                iter.remove();
            }
        }

        // ── Rebuild render snapshot ────────────────────────────────────────
        List<CoolDownsEntry> next = new ArrayList<>(tracked.size());
        for (TrackedCoolDown cd : tracked.values()) {
            next.add(new CoolDownsEntry(
                cd.stack,
                cd.durationMs,
                cd.startMs,
                cd.anim.getOutputFloat()
            ));
        }

        renderEntries = List.copyOf(next);
        cachedWidth   = MIN_WIDTH;

        boolean header = settings.showHeader.isEnabled();
        int headerH = header ? 16 : 0;
        cachedHeight = Math.max(MIN_HEIGHT, headerH + next.size() * 20 + 4);
    }

    // ─────────────────────────────────────────────── helpers ──

    /**
     * Finds the best-matching {@link ItemStack} for the given {@link Item} from the
     * player's inventory.  Falls back to {@code item.getDefaultStack()} if not found.
     * Mirrors {@code draggables/CoolDowns.findItemStack(Item)}.
     */
    private ItemStack findItemStack(@NotNull Item item) {
        if (client == null || client.player == null) return item.getDefaultStack();

        var player = client.player;
        if (player.getMainHandStack().getItem().equals(item)) return player.getMainHandStack();
        if (player.getOffHandStack().getItem().equals(item))  return player.getOffHandStack();

        for (ItemStack stack : player.getInventory().main) {
            if (stack.getItem().equals(item)) return stack;
        }
        return item.getDefaultStack();
    }

    // ──────────────────────────────────────────── inner classes ──

    /** Runtime tracking record for a single active cooldown. */
    private static final class TrackedCoolDown {
        final ItemStack stack;
        final long      durationMs;
        final long      startMs;
        final Animation anim;
        boolean         fadingOut;

        TrackedCoolDown(@NotNull ItemStack stack, int durationTicks, @NotNull Animation anim) {
            this.stack      = stack;
            this.durationMs = durationTicks * 50L;
            this.startMs    = System.currentTimeMillis();
            this.anim       = anim;
            this.fadingOut  = false;
        }
    }

    /** Encapsulates the two BooleanSettings for this feature. */
    private static final class CoolDownsSettings extends AbstractFeatureSettings {

        /** Whether to draw a header strip. Original: BooleanSetting showHeader=true. */
        final BooleanSetting showHeader = register(
            new BooleanSettingImpl(
                "show_header",
                "Show Header",
                "Display the CoolDowns title above the list",
                true
            )
        );

        /**
         * Whether to darken the header background.
         * Original: BooleanSetting darkenHeader=true, visible: showHeader.
         */
        final BooleanSetting darkenHeader = register(
            createDarkenHeaderSetting()
        );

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
