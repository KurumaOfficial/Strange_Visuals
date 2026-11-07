package dev.kuruma.features.hud.armor;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.hud.HudElement;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.render.KurumaRender;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.Objects;

/**
 * Soup-compatible armor durability element.
 *
 * <p>The element is hotbar-relative and non-draggable. With the optional HotBar feature disabled it
 * composes two slices of the vanilla hotbar sprite around four armor slots; with HotBar enabled it
 * draws the Soup-style rounded panel instead.</p>
 */
public final class ArmorHudElement implements HudElement {
    /** Stable HUD element identifier. */
    public static final String ID = "kuruma_features_hud:armor";

    private static final Identifier HOTBAR_SPRITE = Identifier.withDefaultNamespace("hud/hotbar");
    private static final EquipmentSlot[] ARMOR_SLOTS = {
        EquipmentSlot.FEET,
        EquipmentSlot.LEGS,
        EquipmentSlot.CHEST,
        EquipmentSlot.HEAD
    };
    private static final int ARMOR_WIDTH = 82;
    private static final int ARMOR_HEIGHT = 22;
    private static final int SLOT_STEP = 20;
    private static final int SLICE_WIDTH = 41;
    private static final int HOTBAR_SPRITE_WIDTH = 182;
    private static final int HOTBAR_SPRITE_HEIGHT = 22;
    private static final int HOTBAR_RIGHT_ARM_OFFSET = 100;
    private static final int HOTBAR_LEFT_ARM_OFFSET = -187;

    private final FeatureCatalog catalog;
    private final ThemeService theme;

    /**
     * Creates the armor element.
     *
     * @param catalog feature catalog for the optional HotBar layout
     * @param theme   theme service for the HotBar-enabled panel
     */
    public ArmorHudElement(FeatureCatalog catalog, ThemeService theme) {
        this.catalog = Objects.requireNonNull(catalog, "catalog");
        this.theme = Objects.requireNonNull(theme, "theme");
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public void render(GuiGraphics graphics, float partialTick) {
        Minecraft minecraft = Minecraft.getInstance();
        Player player = minecraft.player;
        if (player == null || !hasArmor(player)) {
            return;
        }

        int handOffset = player.getMainArm() == HumanoidArm.RIGHT
            ? HOTBAR_RIGHT_ARM_OFFSET
            : HOTBAR_LEFT_ARM_OFFSET;
        int x = graphics.guiWidth() / 2 + handOffset;

        if (isHotBarEnabled()) {
            int y = graphics.guiHeight() - 27;
            drawPanel(graphics, x, y);
            drawArmorStacks(graphics, player, minecraft.font, x + 3, y + 3);
        } else {
            int y = graphics.guiHeight() - 19;
            drawHotbarSlice(graphics, x - 3, y - 3, x - 3, y - 3);
            drawHotbarSlice(graphics, x - 103, y - 3, x + SLICE_WIDTH - 3, y - 3);
            drawArmorStacks(graphics, player, minecraft.font, x, y);
        }
    }

    private static boolean hasArmor(Player player) {
        for (EquipmentSlot slot : ARMOR_SLOTS) {
            if (!player.getItemBySlot(slot).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    private boolean isHotBarEnabled() {
        List<Feature> features = catalog.features();
        for (int i = 0; i < features.size(); i++) {
            if ("hotbar".equals(features.get(i).id())) {
                return catalog.isEnabled("hotbar");
            }
        }
        return false;
    }

    private void drawPanel(GuiGraphics graphics, int x, int y) {
        ThemePalette palette = theme.palette();
        int outline = palette.outlineColor();
        int fill = withAlpha(palette.rectColor(), 0.7f);

        KurumaRender.gradientRoundedRect(
            graphics,
            x - 0.5f,
            y - 0.5f,
            ARMOR_WIDTH + 1.0f,
            ARMOR_HEIGHT + 1.0f,
            3,
            1.0f,
            outline,
            outline,
            outline,
            outline
        );
        KurumaRender.gradientRoundedRect(
            graphics,
            x + 0.5f,
            y + 0.5f,
            ARMOR_WIDTH - 1.0f,
            ARMOR_HEIGHT - 1.0f,
            2,
            1.0f,
            fill,
            fill,
            fill,
            fill
        );
    }

    private static void drawHotbarSlice(
        GuiGraphics graphics,
        int spriteX,
        int spriteY,
        int scissorX,
        int scissorY
    ) {
        graphics.enableScissor(scissorX, scissorY, scissorX + SLICE_WIDTH, scissorY + ARMOR_HEIGHT);
        graphics.blitSprite(
            RenderPipelines.GUI_TEXTURED,
            HOTBAR_SPRITE,
            spriteX,
            spriteY,
            HOTBAR_SPRITE_WIDTH,
            HOTBAR_SPRITE_HEIGHT
        );
        graphics.disableScissor();
    }

    private static void drawArmorStacks(
        GuiGraphics graphics,
        Player player,
        net.minecraft.client.gui.Font font,
        int x,
        int y
    ) {
        int drawX = x;
        for (EquipmentSlot slot : ARMOR_SLOTS) {
            ItemStack stack = player.getItemBySlot(slot);
            graphics.renderItem(stack, drawX, y);
            graphics.renderItemDecorations(font, stack, drawX, y);
            drawX += SLOT_STEP;
        }
    }

    private static int withAlpha(int argb, float alpha) {
        int value = Math.max(0, Math.min(255, Math.round(((argb >>> 24) & 0xFF) * alpha)));
        return (value << 24) | (argb & 0x00FFFFFF);
    }
}
