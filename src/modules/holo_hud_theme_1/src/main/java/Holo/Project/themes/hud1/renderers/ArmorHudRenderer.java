package Holo.Project.themes.hud1.renderers;

import Holo.Project.api.hud.HudElementRenderer;
import Holo.Project.rendering.util.ShapeRenderer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

/**
 * Armor HUD renderer for HUD Theme 1.
 *
 * <h2>КРИТИЧЕСКОЕ НАБЛЮДЕНИЕ:</h2>
 * <p>В оригинале {@code DefaultArmorRenderer} <b>ЗАКОММЕНТИРОВАН</b> в {@code DefaultHudStyle}.
 * Фактическое поведение в игре — <b>fallback</b> из {@code draggables/Armor.java}:</p>
 * <pre>
 *   blurShape().render(ShapeProperties.create(matrix, x-0.5, y-0.5, w+1, 23)
 *       .round(3.0F).thickness(2.0F).softness(1.0F)
 *       .outlineColor(ColorUtil.getOutline())
 *       .color(ColorUtil.getRect(0.7F)).build());
 *   drawArmorStacks(context, 3, 3);
 * </pre>
 *
 * <h2>1:1 маппинг из fallback-рендерера оригинала:</h2>
 * <pre>
 *   canDrag=false, позиция авто: x=screenW/2+handX, y=screenH-27
 *   Фон: blurShape round=3 thickness=2 softness=1 + outline → ShapeRenderer.drawRoundedRectOutline
 *   Цвета: getRect(0.7)→0xB31B1B22 (Dark palette), getOutline()→0xFF3B3B42
 *   Слоты: ВСЕ 4 (включая пустые), шаг 20px (offsetX += 20)
 *   drawItem + drawStackOverlay на каждом слоте
 * </pre>
 *
 * <h2>Dimensions (1:1: super("Armor", 0, 0, 82, 22)):</h2>
 * <pre>
 *   bgWidth  = 4*20 - 4 + 6 = 82  (always 4 items)
 *   bgHeight = 16 + 6       = 22
 * </pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
public final class ArmorHudRenderer implements HudElementRenderer {

    // ═══════════════════════════════════════════════════════════════════════
    // Layout constants — 1:1 with original draggables/Armor.java
    // ═══════════════════════════════════════════════════════════════════════

    private static final int ITEM_SIZE    = 16;
    private static final int ITEM_SPACING = 4;   // item step = 20, matches offsetX += 20 in original
    private static final int PADDING      = 3;   // 1:1: drawArmorStacks(context, 3, 3) — внутренний отступ
    private static final int SLOT_COUNT   = 4;   // Всегда 4 слота брони (boots, leggings, chestplate, helmet)

    /** Фиксированные размеры — 1:1: super("Armor", 0, 0, 82, 22). */
    private static final int BG_WIDTH  = SLOT_COUNT * (ITEM_SIZE + ITEM_SPACING) - ITEM_SPACING + PADDING * 2; // 82
    private static final int BG_HEIGHT = ITEM_SIZE + PADDING * 2; // 22

    // ═══════════════════════════════════════════════════════════════════════
    // Shape constants — 1:1 with original blurShape parameters
    // ═══════════════════════════════════════════════════════════════════════

    /** Скругление углов — 1:1: .round(3.0F) */
    private static final float ROUND_RADIUS = 3.0f;

    /** Толщина outline — 1:1: .thickness(2.0F) */
    private static final float OUTLINE_THICKNESS = 2.0f;

    /** Мягкость краёв — 1:1: .softness(1.0F) */
    private static final float EDGE_SOFTNESS = 1.0f;

    /**
     * Цвет заливки фона — 1:1: ColorUtil.getRect(0.7F) для Dark palette.
     *
     * <p>DarkPalette.rectColor() = -14935006 = 0xFF1B1B22.
     * multAlpha(0xFF1B1B22, 0.7F) → alpha = 255 * 0.7 = 178 = 0xB2.
     * Результат: 0xB21B1B22.</p>
     *
     * <p>TODO: динамический расчёт через ThemeColorService.getPalette() для поддержки Light/Custom тем.</p>
     */
    private static final int FILL_COLOR = 0xB21B1B22;

    /**
     * Цвет outline — 1:1: ColorUtil.getOutline() для Dark palette.
     *
     * <p>DarkPalette.outlineColor() = -12961214 = 0xFF3B3B42.</p>
     *
     * <p>TODO: динамический расчёт через ThemeColorService.getPalette().</p>
     */
    private static final int OUTLINE_COLOR = 0xFF3B3B42;

    // ═══════════════════════════════════════════════════════════════════════
    // Position constants — 1:1 with original (Custom mode fallback)
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Смещение X для правой руки: screenW/2 + 100.
     * 1:1: {@code int handX = mc.player.getMainArm().equals(Arm.RIGHT) ? 100 : -187}
     */
    private static final int HAND_OFFSET_RIGHT = 100;

    /** Смещение X для левой руки: screenW/2 - 187. */
    private static final int HAND_OFFSET_LEFT = -187;

    /**
     * Смещение Y от низа экрана: screenH - 27.
     * 1:1: {@code this.setY(context.getScaledWindowHeight() - 27)}
     */
    private static final int Y_OFFSET_FROM_BOTTOM = 27;

    @Override
    @NotNull
    public String elementId() {
        return "armor";
    }

    @Override
    @NotNull
    public String displayName() {
        return "Armor (Theme 1)";
    }

    @Override
    public void render(@NotNull DrawContext ctx, int x, int y, float delta) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.player == null) {
            return;
        }

        // ─── Проверка видимости (1:1 с ArmorFeature.isVisible) ───
        boolean hasArmor = false;
        for (ItemStack stack : client.player.getArmorItems()) {
            if (!stack.isEmpty()) {
                hasArmor = true;
                break;
            }
        }
        if (!hasArmor) {
            return;
        }

        // ─── Авто-позиция (1:1 с оригинальным fallback) ───
        // canDrag=false → позиция вычисляется каждый кадр, HudManager x/y игнорируются.
        int screenW = ctx.getScaledWindowWidth();
        int screenH = ctx.getScaledWindowHeight();
        int handX = client.player.getMainArm() == Arm.RIGHT ? HAND_OFFSET_RIGHT : HAND_OFFSET_LEFT;
        int renderX = screenW / 2 + handX;
        int renderY = screenH - Y_OFFSET_FROM_BOTTOM;

        MatrixStack matrix = ctx.getMatrices();

        // ─── Фон: ShapeRenderer вместо blurShape ───
        // Оригинал: blurShape().render(ShapeProperties.create(matrix, x-0.5, y-0.5, w+1, 23)
        //     .round(3.0F).thickness(2.0F).softness(1.0F)
        //     .outlineColor(getOutline()).color(getRect(0.7F)).build())
        // Оригинал рисует фон с -0.5 offset и +1 к ширине для sub-pixel сглаживания.
        // ShapeRenderer не поддерживает sub-pixel, поэтому рисуем без offset.
        ShapeRenderer.drawRoundedRectOutline(
                matrix,
                renderX, renderY,
                BG_WIDTH, BG_HEIGHT,
                ROUND_RADIUS, OUTLINE_THICKNESS, EDGE_SOFTNESS,
                FILL_COLOR, OUTLINE_COLOR
        );

        // ─── Рендер слотов (1:1: ВСЕ 4 слота, включая пустые, шаг 20px) ───
        int itemX = renderX + PADDING;
        int itemY = renderY + PADDING;
        for (ItemStack stack : client.player.getArmorItems()) {
            // drawItem для пустого стака не рисует ничего — 1:1 с оригиналом
            ctx.drawItem(stack, itemX, itemY);
            ctx.drawStackOverlay(client.textRenderer, stack, itemX, itemY);
            itemX += ITEM_SIZE + ITEM_SPACING;
        }
    }

    /** Собирает все 4 слота брони для проверки видимости. */
    private static List<ItemStack> collectArmorItems(@NotNull MinecraftClient client) {
        List<ItemStack> items = new ArrayList<>(SLOT_COUNT);
        for (ItemStack stack : client.player.getArmorItems()) {
            items.add(stack);
        }
        return items;
    }
}