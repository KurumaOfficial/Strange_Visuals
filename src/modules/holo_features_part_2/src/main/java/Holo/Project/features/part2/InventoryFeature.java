/**
 * Inventory HUD feature — backpack mini-inventory panel.
 *
 * <p>Displays player backpack slots 9–35 (27 items) as a compact 9×3 grid
 * with an optional header bar.</p>
 *
 * <h2>1:1 маппинг оригинала:</h2>
 * <pre>
 * modules/hud/Inventory.java   →  InventoryFeature (Feature)
 * draggables/Inventory.java    →  InventoryFeature (HudElement) + InventoryHudRenderer (holo_hud_theme_1)
 *
 * super("Inventory", 390, 10, 123, 60, true)  →  defaultX=390, defaultY=10, canDrag=true
 *
 * showHeader     BooleanSetting  default=true
 * darkenHeader   BooleanSetting  visible: showHeader  default=true
 *
 * tick(): stacks = slots 9-35                 →  onTick(): cachedStacks = slots 9-35 (1:1)
 * visible(): hasItem || isChat                →  isVisible() (1:1)
 * </pre>
 *
 * <h2>No mixin required:</h2>
 * <p>The original reads inventory directly in {@code tick()} — no packet interception
 * needed. RECODE does the same in {@code onTick()}.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.features.part2;

import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureCategory;
import Holo.Project.api.feature.context.FeatureContext;
import Holo.Project.api.feature.context.RenderContext;
import Holo.Project.api.feature.health.HealthStatus;
import Holo.Project.api.feature.setting.FeatureSettings;
import Holo.Project.api.feature.setting.impl.AbstractFeatureSettings;
import Holo.Project.api.feature.setting.impl.BooleanSettingImpl;
import Holo.Project.api.feature.settings.InventoryHudSettings;
import Holo.Project.api.hud.HudElement;
import Holo.Project.api.hud.HudManagerService;
import Holo.Project.api.util.HoloLogger;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.item.ItemStack;
import net.minecraft.util.collection.DefaultedList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class InventoryFeature implements Feature, HudElement, InventoryHudSettings {

    // ══════════════════════════════════════════════════════════════════════════
    // DEFAULT POSITION (1:1: super("Inventory", 390, 10, 123, 60, true))
    // ══════════════════════════════════════════════════════════════════════════

    /** Default X from original constructor: super("Inventory", 390, 10, ...). */
    private static final int DEFAULT_X = 390;

    /** Default Y from original constructor: super("Inventory", ..., 10, ...). */
    private static final int DEFAULT_Y = 10;

    // ══════════════════════════════════════════════════════════════════════════
    // INVENTORY STATE
    // ══════════════════════════════════════════════════════════════════════════

    /**
     * Immutable snapshot of player backpack slots 9–35.
     * Written by game thread in {@link #onTick}, read by render thread via {@link #stacks()}.
     * Volatile ensures render thread always sees the latest published snapshot.
     *
     * <p>Always contains exactly 27 elements. Elements may be {@link ItemStack#isEmpty empty}.</p>
     */
    private volatile List<ItemStack> cachedStacks = List.of();

    // ══════════════════════════════════════════════════════════════════════════
    // SERVICES
    // ══════════════════════════════════════════════════════════════════════════

    @Nullable private MinecraftClient client;
    private boolean hudManagerAvailable;

    // ══════════════════════════════════════════════════════════════════════════
    // SETTINGS
    // ══════════════════════════════════════════════════════════════════════════

    private final InventorySettings settings = new InventorySettings();

    // ══════════════════════════════════════════════════════════════════════════
    // FEATURE — identity
    // ══════════════════════════════════════════════════════════════════════════

    @Override @NotNull public String id()          { return "inventory"; }
    @Override @NotNull public String displayName() { return "Inventory"; }
    @Override @NotNull public String description()  { return "Backpack mini-inventory panel (slots 9–35)"; }
    @Override @NotNull public FeatureCategory category() { return FeatureCategory.CLIENT; }
    @Override @NotNull public FeatureSettings settings()  { return settings; }

    // ══════════════════════════════════════════════════════════════════════════
    // HUD ELEMENT — identity & geometry
    // ══════════════════════════════════════════════════════════════════════════

    @Override @NotNull public String elementId()          { return "inventory"; }
    @Override @NotNull public String elementDisplayName() { return "Inventory"; }

    /**
     * canDrag = true — 1:1 with original super("Inventory", 390, 10, 123, 60, true).
     */
    @Override public boolean canDrag() { return true; }

    @Override public int defaultX() { return DEFAULT_X; }
    @Override public int defaultY() { return DEFAULT_Y; }

    /** Fixed width 123 — 1:1 with original constructor (width param = 123). */
    @Override
    public int getWidth(@NotNull DrawContext ctx) {
        return 123;
    }

    /**
     * Height is dynamic (computed by renderer): 63 with header, 47 without.
     * Returns approximate header-on value as default.
     */
    @Override
    public int getHeight(@NotNull DrawContext ctx) {
        return settings.showHeader.isEnabled() ? 63 : 47;
    }

    /**
     * Visible if any backpack slot is non-empty, or if the chat screen is open.
     * 1:1 with original: {@code !stacks.stream().filter(s -> !s.isEmpty()).toList().isEmpty()
     * || PlayerIntersectionUtil.isChat(mc.currentScreen)}.
     */
    @Override
    public boolean isVisible() {
        if (client == null || client.player == null) return false;
        if (!settings.enabled().isEnabled()) return false;

        List<ItemStack> snap = cachedStacks;
        boolean hasItem = snap.stream().anyMatch(s -> !s.isEmpty());
        boolean chatOpen = client.currentScreen instanceof ChatScreen;
        return hasItem || chatOpen;
    }

    /** Vanilla fallback — active HUD theme provides InventoryHudRenderer. */
    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {}

    // ══════════════════════════════════════════════════════════════════════════
    // FEATURE — lifecycle
    // ══════════════════════════════════════════════════════════════════════════

    @Override
    public void onRegister(@NotNull FeatureContext ctx) {
        client = ctx.client();

        // Register as InventoryHudSettings service so the renderer can access us
        ctx.services().register(InventoryHudSettings.class, this);

        // Register in HudManager
        HudManagerService hudManager = ctx.services().get(HudManagerService.class).orElse(null);
        if (hudManager == null) {
            hudManagerAvailable = false;
            HoloLogger.error("InventoryFeature: HudManagerService not found — HUD element will not render");
            return;
        }
        hudManager.register(this);
        hudManagerAvailable = true;
        HoloLogger.info("InventoryFeature: registered in HudManager");
    }

    @Override
    public void onEnable(@NotNull FeatureContext ctx) {
        cachedStacks = List.of();
    }

    @Override
    public void onTick(@NotNull FeatureContext ctx) {
        if (client == null || client.player == null) {
            cachedStacks = List.of();
            return;
        }
        // 1:1 original tick(): stacks = IntStream.range(9,36).mapToObj(i -> player.inventory.getStack(i))
        cachedStacks = buildStacks(client.player.getInventory().main);
    }

    @Override
    public void onRender(@NotNull RenderContext ctx) {
        // Rendering delegated to active HUD theme (InventoryHudRenderer)
    }

    @Override
    public void onDisable(@NotNull FeatureContext ctx) {
        cachedStacks = List.of();
    }

    @Override
    @NotNull
    public HealthStatus healthCheck() {
        if (!hudManagerAvailable) return HealthStatus.failed("HudManagerService not available");
        return HealthStatus.ok();
    }

    // ══════════════════════════════════════════════════════════════════════════
    // INVENTORY HUD SETTINGS — accessors
    // ══════════════════════════════════════════════════════════════════════════

    @Override public boolean showHeader()  { return settings.showHeader.isEnabled(); }
    @Override public boolean darkenHeader() { return settings.darkenHeader.isEnabled(); }

    /** Returns the latest immutable snapshot of slots 9–35 (27 items). */
    @Override
    @NotNull
    public List<ItemStack> stacks() {
        return cachedStacks;
    }

    // ══════════════════════════════════════════════════════════════════════════
    // HELPERS
    // ══════════════════════════════════════════════════════════════════════════

    /**
     * Builds an immutable snapshot of backpack slots 9–35.
     *
     * <p>1:1 with original {@code tick()}:
     * {@code IntStream.range(9, 36).mapToObj(i -> mc.player.inventory.getStack(i))}.</p>
     *
     * @param main {@link DefaultedList} of 36 player inventory slots (including hotbar)
     * @return unmodifiable list of exactly 27 {@link ItemStack} instances
     */
    @NotNull
    private static List<ItemStack> buildStacks(@NotNull DefaultedList<ItemStack> main) {
        List<ItemStack> result = new ArrayList<>(27);
        for (int i = 9; i < 36; i++) {
            result.add(main.get(i));
        }
        return Collections.unmodifiableList(result);
    }

    // ══════════════════════════════════════════════════════════════════════════
    // INNER SETTINGS CLASS
    // ══════════════════════════════════════════════════════════════════════════

    private final class InventorySettings extends AbstractFeatureSettings {

        /**
         * showHeader — default=true.
         * 1:1 with original: showHeader.setValue(true).
         */
        final BooleanSettingImpl showHeader = register(new BooleanSettingImpl(
            "show_header",
            "Show Header",
            "Display the header bar with title and icon",
            true
        ));

        /**
         * darkenHeader — default=true, visible: showHeader.
         * 1:1 with original: darkenHeader.setValue(true).visible(showHeader::isValue).
         */
        final BooleanSettingImpl darkenHeader = register(createDarkenHeader());

        private BooleanSettingImpl createDarkenHeader() {
            BooleanSettingImpl s = new BooleanSettingImpl(
                "darken_header",
                "Darken Header",
                "Apply a darker background colour to the header bar",
                true
            );
            // visible: showHeader
            s.visibleWhen(showHeader::isEnabled);
            return s;
        }
    }
}
