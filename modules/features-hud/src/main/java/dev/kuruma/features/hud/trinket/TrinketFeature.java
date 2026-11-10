package dev.kuruma.features.hud.trinket;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.theme.ThemeService;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.world.effect.MobEffectInstance;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;

/**
 * Soup-compatible Trinket feature.
 *
 * <p>Soup renders a physics icon inside the survival inventory screen. This port keeps that
 * screen-scoped behaviour: the renderer is only driven by {@link InventoryScreen} render events and
 * bounces off the inventory, recipe-book and status-effect panels. Disabled by default, so a
 * disabled feature costs nothing.</p>
 */
public final class TrinketFeature implements Feature {
    /** Stable feature identifier. */
    public static final String ID = "trinket";

    private static final int INVENTORY_WIDTH = 176;
    private static final int INVENTORY_HEIGHT = 166;
    private static final int RECIPE_BOOK_WIDTH = 147;
    private static final int EFFECT_START_GAP = 2;
    private static final int EFFECT_HEIGHT = 32;
    private static final int EFFECT_MIN_WIDTH = 32;
    private static final int EFFECT_WIDE_WIDTH = 120;
    private static final int EFFECT_WIDE_THRESHOLD = 120;
    private static final int EFFECT_STEP = 33;
    private static final int EFFECT_MAX_STEP = 132;

    private final TrinketSettings settings;
    private final TrinketRenderer renderer;
    private final Set<Screen> hookedScreens = Collections.newSetFromMap(new WeakHashMap<>());
    private boolean active;
    private boolean screenHooksRegistered;

    /**
     * Creates the Trinket feature.
     *
     * @param theme active theme service
     */
    public TrinketFeature(ThemeService theme) {
        this.settings = new TrinketSettings();
        this.renderer = new TrinketRenderer(
            settings,
            Objects.requireNonNull(theme, "theme")
        );
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public FeatureCategory category() {
        return FeatureCategory.OTHER;
    }

    @Override
    public List<Setting<?>> settings() {
        return settings.all();
    }

    @Override
    public void onEnable() {
        active = true;
        registerScreenHooks();
    }

    @Override
    public void onDisable() {
        active = false;
        renderer.cancelDrag();
    }

    private void registerScreenHooks() {
        if (screenHooksRegistered) {
            return;
        }
        screenHooksRegistered = true;
        ScreenEvents.BEFORE_INIT.register((client, screen, scaledWidth, scaledHeight) ->
            hookedScreens.remove(screen)
        );
        ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
            if (screen instanceof InventoryScreen inventory) {
                hookInventory(inventory);
            }
        });
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft != null && minecraft.screen instanceof InventoryScreen inventory) {
            hookInventory(inventory);
        }
    }

    private void hookInventory(InventoryScreen inventory) {
        if (!hookedScreens.add(inventory)) {
            return;
        }
        ScreenEvents.afterRender(inventory).register(
            (screen, graphics, mouseX, mouseY, tickDelta) -> {
                if (!active) {
                    return;
                }
                renderer.render(
                    graphics,
                    screen.width,
                    screen.height,
                    collisionRects(inventory),
                    tickDelta
                );
            }
        );
        ScreenMouseEvents.allowMouseClick(inventory).register((screen, event) -> {
            if (!active) {
                return true;
            }
            if (renderer.isMouseOver(event.x(), event.y())) {
                renderer.mousePressed(event.x(), event.y(), event.button());
                return false;
            }
            return true;
        });
        ScreenMouseEvents.afterMouseRelease(inventory).register(
            (screen, event, handled) -> {
                if (active) {
                    renderer.mouseReleased(event.x(), event.y(), event.button());
                }
                return false;
            }
        );
        ScreenMouseEvents.afterMouseDrag(inventory).register(
            (screen, event, horizontalAmount, verticalAmount, handled) -> {
                if (active) {
                    renderer.mouseDragged(event.x(), event.y());
                }
                return false;
            }
        );
        ScreenEvents.remove(inventory).register(screen -> {
            hookedScreens.remove(screen);
            renderer.cancelDrag();
        });
    }

    private static List<TrinketRenderer.Rect> collisionRects(InventoryScreen screen) {
        List<TrinketRenderer.Rect> rectangles = new ArrayList<>(4);
        int inventoryX = screen.leftPos;
        int inventoryY = screen.topPos;
        rectangles.add(new TrinketRenderer.Rect(
            inventoryX,
            inventoryY,
            inventoryX + INVENTORY_WIDTH,
            inventoryY + INVENTORY_HEIGHT
        ));
        int centerX = (screen.width - INVENTORY_WIDTH) / 2;
        if (inventoryX > centerX + 10) {
            int recipeBookX = inventoryX - RECIPE_BOOK_WIDTH;
            rectangles.add(new TrinketRenderer.Rect(
                recipeBookX,
                inventoryY,
                recipeBookX + RECIPE_BOOK_WIDTH,
                inventoryY + INVENTORY_HEIGHT
            ));
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft == null || minecraft.player == null) {
            return rectangles;
        }
        Collection<MobEffectInstance> effects = minecraft.player.getActiveEffects();
        if (effects.isEmpty()) {
            return rectangles;
        }
        int effectStartX = inventoryX + INVENTORY_WIDTH + EFFECT_START_GAP;
        int availableWidth = screen.width - effectStartX;
        if (availableWidth < EFFECT_MIN_WIDTH) {
            return rectangles;
        }
        int effectWidth = availableWidth >= EFFECT_WIDE_THRESHOLD
            ? EFFECT_WIDE_WIDTH
            : EFFECT_MIN_WIDTH;
        int step = EFFECT_STEP;
        if (effects.size() > 5) {
            step = EFFECT_MAX_STEP / (effects.size() - 1);
        }
        int effectY = inventoryY;
        for (MobEffectInstance ignored : effects) {
            rectangles.add(new TrinketRenderer.Rect(
                effectStartX,
                effectY,
                effectStartX + effectWidth,
                effectY + EFFECT_HEIGHT
            ));
            effectY += step;
        }
        return rectangles;
    }

    TrinketRenderer renderer() {
        return renderer;
    }
}
