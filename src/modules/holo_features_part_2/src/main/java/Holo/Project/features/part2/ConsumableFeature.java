/**
 * Consumable HUD feature — счётчик расходников в инвентаре.
 *
 * <p>Показывает иконки предметов (апплы, тотемы, жемчуга и др.) с количеством.
 * Поддерживает три лейаута: Line, Column, Table.</p>
 *
 * <h2>Маппинг оригинала:</h2>
 * <pre>
 * modules/hud/Consumable.java  →  ConsumableFeature (Feature + HudElement + ConsumableHudSettings)
 * draggables/Consumable.java   →  ConsumableHudRenderer (holo_hud_theme_1)
 * super("Consumable", 400, 200, 140, 80, true)  →  defaultX()=400, defaultY()=200
 * </pre>
 *
 * <h2>Настройки (5, 1:1 с оригиналом):</h2>
 * <pre>
 * itemTypes       MultiSelect  default=[GOLDEN_APPLE, ENCHANTED_GOLDEN_APPLE, TOTEM, ENDER_PEARL]
 * layout          Select       Line|Column|Table   default=LINE
 * showCount       Boolean      default=true
 * scale           Value        0.5..2.0            default=1.0
 * showBackground  Boolean      default=true
 * </pre>
 *
 * <h2>Логика tick():</h2>
 * <p>Перебирает выбранные типы предметов в ordinal-порядке (= порядок ITEM_MAP оригинала),
 * суммирует количество в инвентаре, строит неизменяемый список {@link ConsumableEntry}.</p>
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
import Holo.Project.api.feature.setting.impl.MultiSelectSettingImpl;
import Holo.Project.api.feature.setting.impl.SelectSettingImpl;
import Holo.Project.api.feature.setting.impl.FloatSettingImpl;
import Holo.Project.api.feature.settings.ConsumableEntry;
import Holo.Project.api.feature.settings.ConsumableHudSettings;
import Holo.Project.api.hud.HudElement;
import Holo.Project.api.hud.HudManagerService;
import Holo.Project.api.util.HoloLogger;
import Holo.Project.features.part2.consumable.ConsumableItemType;
import Holo.Project.features.part2.consumable.ConsumableLayout;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

public final class ConsumableFeature implements Feature, HudElement, ConsumableHudSettings {

    // ─────────────────────────────────────────── default geometry ──

    /** Mirrors {@code super("Consumable", 400, 200, 140, 80, true)}. */
    private static final int DEFAULT_X = 400;
    private static final int DEFAULT_Y = 200;

    /** Default rendered width/height placeholders. */
    private static final int DEFAULT_W = 140;
    private static final int DEFAULT_H = 80;

    // ─────────────────────────────────────────── settings ──

    private final ConsumableSettings settings = new ConsumableSettings();

    // ─────────────────────────────────────────── runtime state ──

    /** Pre-built render snapshot, updated every tick. Volatile for render-thread safety. */
    private volatile List<ConsumableEntry> renderEntries = List.of();

    private @Nullable MinecraftClient client;
    private boolean hudManagerAvailable;

    // ──────────────────────────────────────────────── Feature identity ──

    @Override @NotNull public String id()            { return "consumable"; }
    @Override @NotNull public String displayName()   { return "Consumable"; }
    @Override @NotNull public String description()   { return "Display consumable items count"; }
    @Override @NotNull public FeatureCategory category() { return FeatureCategory.CLIENT; }
    @Override @NotNull public FeatureSettings settings() { return settings; }

    // ──────────────────────────────────────────────── Feature lifecycle ──

    @Override
    public void onRegister(@NotNull FeatureContext ctx) {
        client = ctx.client();
        ctx.services().register(ConsumableHudSettings.class, this);

        HudManagerService hudManager = ctx.services().get(HudManagerService.class).orElse(null);
        if (hudManager == null) {
            hudManagerAvailable = false;
            HoloLogger.error("ConsumableFeature: HudManagerService not found — HUD element will not render");
            return;
        }
        hudManager.register(this);
        hudManagerAvailable = true;
    }

    @Override
    public void onEnable(@NotNull FeatureContext ctx) {
        renderEntries = List.of();
    }

    @Override
    public void onDisable(@NotNull FeatureContext ctx) {
        renderEntries = List.of();
    }

    @Override
    public void onTick(@NotNull FeatureContext ctx) {
        if (client == null || client.player == null) {
            renderEntries = List.of();
            return;
        }
        rebuildEntries();
    }

    @Override
    public void onRender(@NotNull RenderContext ctx) {
        // Rendering is delegated to the active HUD theme.
    }

    @Override
    @NotNull
    public HealthStatus healthCheck() {
        if (!hudManagerAvailable) return HealthStatus.failed("HudManagerService not available");
        return HealthStatus.ok();
    }

    // ───────────────────────────────────────────────────── HudElement ──

    @Override @NotNull public String elementId()          { return "consumable"; }
    @Override @NotNull public String elementDisplayName() { return "Consumable"; }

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
    public int getWidth(@NotNull DrawContext ctx)  { return DEFAULT_W; }

    @Override
    public int getHeight(@NotNull DrawContext ctx) { return DEFAULT_H; }

    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {
        // Vanilla fallback — active HUD theme provides ConsumableHudRenderer.
    }

    // ───────────────────────── ConsumableHudSettings (interface) ──

    @Override @NotNull public String  layout()         { return settings.layout.value().toString(); }
    @Override public boolean          showCount()      { return settings.showCount.isEnabled(); }
    @Override public float            scale()          { return settings.scale.value(); }
    @Override public boolean          showBackground() { return settings.showBackground.isEnabled(); }
    @Override @NotNull public List<ConsumableEntry> entries() { return renderEntries; }

    // ──────────────────────────────────────────── tick logic ──

    /**
     * Counts items in the player's inventory for each selected item type,
     * then rebuilds the render entry list in enum ordinal order.
     * Mirrors {@code draggables/Consumable.tick()} 1:1.
     */
    private void rebuildEntries() {
        if (client == null || client.player == null) return;
        var player = client.player;

        List<ConsumableEntry> next = new ArrayList<>();

        // Iterate in enum ordinal order — matches original ITEM_MAP LinkedHashMap insertion order
        for (ConsumableItemType type : ConsumableItemType.values()) {
            if (!settings.itemTypes.isSelected(type)) continue;

            int count = countItem(type.getItem(), player);
            if (count > 0) {
                next.add(new ConsumableEntry(new ItemStack(type.getItem(), count), type.toString()));
            }
        }

        renderEntries = List.copyOf(next);
    }

    /**
     * Sums the total count of {@code item} across all player inventory slots.
     * Mirrors {@code draggables/Consumable.countItem(Item)} 1:1.
     */
    private static int countItem(@NotNull Item item,
                                  @NotNull net.minecraft.entity.player.PlayerEntity player) {
        int total = 0;
        for (int i = 0; i < player.getInventory().size(); i++) {
            ItemStack stack = player.getInventory().getStack(i);
            if (!stack.isEmpty() && stack.getItem() == item) {
                total += stack.getCount();
            }
        }
        return total;
    }

    // ══════════════════════════════════════════════════════════════ SETTINGS ══

    /**
     * Настройки Consumable (5 setting-объектов, 1:1 с оригиналом).
     */
    private static final class ConsumableSettings extends AbstractFeatureSettings {

        // ── Items group ────────────────────────────────────────────────────────

        final MultiSelectSettingImpl<ConsumableItemType> itemTypes =
            new MultiSelectSettingImpl<>(
                "itemTypes",
                "Item Types",
                "Which consumable item types to track",
                ConsumableItemType.class,
                EnumSet.of(
                    ConsumableItemType.GOLDEN_APPLE,
                    ConsumableItemType.ENCHANTED_GOLDEN_APPLE,
                    ConsumableItemType.TOTEM,
                    ConsumableItemType.ENDER_PEARL
                )
            );

        // ── Display group ──────────────────────────────────────────────────────

        final SelectSettingImpl<ConsumableLayout> layout = new SelectSettingImpl<>(
            "layout",
            "Layout",
            "How to arrange item icons: Line, Column, or Table",
            ConsumableLayout.class,
            ConsumableLayout.LINE
        );

        final BooleanSettingImpl showCount = new BooleanSettingImpl(
            "showCount",
            "Show Count",
            "Display the stack count badge on each icon",
            true
        );

        final FloatSettingImpl scale = new FloatSettingImpl(
            "scale",
            "Scale",
            1.0f, 0.5f, 2.0f
        );

        final BooleanSettingImpl showBackground = new BooleanSettingImpl(
            "showBackground",
            "Show Background",
            "Draw a translucent background behind the icons",
            true
        );

        final SelectSettingImpl<String> hudStyle = new SelectSettingImpl<>(
            "hud_style",
            "HUD Style",
            "Default",
            List.of("Default", "Theme 1", "Theme 2", "Theme 3", "None")
        );

        // ─────────────────────────────────────────────────────────────────────

        ConsumableSettings() {
            register(itemTypes);
            register(layout);
            register(showCount);
            register(scale);
            register(showBackground);
            register(hudStyle);
        }
    }
}
