/**
 * Текстуры HUD Theme 1.
 *
 * <p>Все PNG-ресурсы лежат в:<br>
 * {@code assets/holo_core/textures/hud/} — shared HUD icons from core pillar<br>
 * {@code assets/holo_core/textures/hotbar/} — shared HotBar icons from core pillar</p>
 *
 * <p>1:1 с оригиналом: {@code textures/<name>.png} и {@code textures/hotbar/<name>.png}</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.themes.hud1.resources;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.Identifier;

public final class HudTextures {

    /** Shared resource namespace for HUD textures. */
    private static final String NS = "holo_core";

    // ═══════════════════════════════════════════════════════════════
    // HUD Icons (textures/hud/<name>.png)
    // ═══════════════════════════════════════════════════════════════

    /** Логотип клиента — используется в Watermark. */
    public static final Identifier HOLO    = Identifier.of(NS, "textures/hud/holo.png");

    /** Иконка кнопок — заголовок HotKeys HUD. */
    public static final Identifier KEYS    = Identifier.of(NS, "textures/hud/keys.png");

    /** Иконка таймера — заголовок CoolDowns HUD. */
    public static final Identifier CLOCK   = Identifier.of(NS, "textures/hud/clock.png");

    /** Иконка зелья — заголовок Potions HUD. */
    public static final Identifier POTION  = Identifier.of(NS, "textures/hud/potion.png");

    /** Иконка скорости (BPS). */
    public static final Identifier BPS     = Identifier.of(NS, "textures/hud/bps.png");

    /** Иконка TPS. */
    public static final Identifier TPS     = Identifier.of(NS, "textures/hud/tps.png");

    /** Иконка координат. */
    public static final Identifier XYZ     = Identifier.of(NS, "textures/hud/xyz.png");

    /** Иконка пинга. */
    public static final Identifier PING    = Identifier.of(NS, "textures/hud/ping.png");

    /** Иконка памяти (RAM). */
    public static final Identifier RAM     = Identifier.of(NS, "textures/hud/ram.png");

    /** Иконка процессора (CPU). */
    public static final Identifier CPU     = Identifier.of(NS, "textures/hud/cpu.png");

    /** Иконка сервера. */
    public static final Identifier SERVER  = Identifier.of(NS, "textures/hud/server.png");

    /** Иконка инвентаря — используется в Inventory HUD. */
    public static final Identifier INV     = Identifier.of(NS, "textures/hud/inv.png");

    /** Иконка колокола — используется в Notifications HUD. */
    public static final Identifier BELL    = Identifier.of(NS, "textures/hud/bell.png");
    // ═══════════════════════════════════════════════════════════════
    // HotBar Icons (textures/hotbar/<name>.png)
    // ═══════════════════════════════════════════════════════════════

    /** Иконка HP (сердечко). 1:1: textures/hotbar/hp.png */
    public static final Identifier HOTBAR_HP     = Identifier.of(NS, "textures/hotbar/hp.png");

    /** Иконка брони. 1:1: textures/hotbar/armor.png */
    public static final Identifier HOTBAR_ARMOR  = Identifier.of(NS, "textures/hotbar/armor.png");

    /** Иконка сытости. 1:1: textures/hotbar/food.png */
    public static final Identifier HOTBAR_FOOD   = Identifier.of(NS, "textures/hotbar/food.png");

    /** Иконка воздуха (пузырьки). 1:1: textures/hotbar/air.png */
    public static final Identifier HOTBAR_AIR    = Identifier.of(NS, "textures/hotbar/air.png");

    // ═══════════════════════════════════════════════════════════════
    // Rendering helpers
    // ═══════════════════════════════════════════════════════════════

    /**
     * Рисует текстуру с заданным ARGB тинтом.
     *
     * <p>Использует MC 1.21.4 {@code DrawContext.drawTexture} с аргументом {@code argbColor}.
     * {@code 0xFFFFFFFF} = без тинта, {@code 0xFFRRGGBB} = цветовой тинт.</p>
     *
     * @param ctx       DrawContext
     * @param texture   Identifier текстуры
     * @param x         X позиция (scaled pixels)
     * @param y         Y позиция (scaled pixels)
     * @param size      ширина и высота (квадратная текстура)
     * @param argbColor ARGB тинт (0xAARRGGBB)
     */
    public static void drawIcon(
            DrawContext ctx,
            Identifier texture,
            int x, int y,
            int size,
            int argbColor) {
        ctx.drawTexture(
            RenderLayer::getGuiTextured,
            texture,
            x, y,
            0.0f, 0.0f,
            size, size,
            size, size,
            argbColor
        );
    }

    /**
     * Рисует текстуру с белым тинтом (без изменения цветов).
     *
     * @param ctx     DrawContext
     * @param texture Identifier текстуры
     * @param x       X позиция
     * @param y       Y позиция
     * @param size    ширина и высота
     */
    public static void drawIcon(DrawContext ctx, Identifier texture, int x, int y, int size) {
        drawIcon(ctx, texture, x, y, size, 0xFFFFFFFF);
    }

    private HudTextures() {
    }
}
