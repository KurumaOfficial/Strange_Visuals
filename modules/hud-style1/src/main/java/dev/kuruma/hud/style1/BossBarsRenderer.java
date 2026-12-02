package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.BossBarColorMode;
import dev.kuruma.api.hud.BossBarsView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.BossEvent;

/** The reference's BossBars: per bar its name centred and a thin rounded bar under it. */
final class BossBarsRenderer implements HudRenderer<BossBarsView> {

    private static final float WIDTH = 156;
    private static final float BAR = 3.5f;
    private static final float STEP = 22;
    private static final float NAME_SIZE = 18;

    private final ClientTheme theme;

    BossBarsRenderer(ClientTheme theme) {
        this.theme = theme;
    }

    @Override
    public void measure(BossBarsView view, HudBox box) {
        int screenWidth = Minecraft.getInstance().getWindow().getGuiScaledWidth();
        box.size(WIDTH, Math.max(1, view.size()) * STEP);
        box.pin(screenWidth / 2 - WIDTH / 2, 10);
    }

    @Override
    public void draw(GuiGraphics graphics, BossBarsView view, HudBox box) {
        Style1Palette.use(theme);
        float opacity = box.opacity();
        float centerX = box.x() + WIDTH / 2;
        float y = box.y();
        for (int i = 0; i < view.size(); i++) {
            int color = color(view.colorMode(), view.color(i), Style1Palette.accent(theme));
            float progress = Math.clamp(view.progress(i), 0, 1);
            float barX = centerX - WIDTH / 2;
            Draw.roundRect(graphics, barX, y + 10, WIDTH, BAR, 1.75f, Argb.fade(Style1Palette.rect(0.8f), opacity));
            Draw.roundRect(graphics, barX, y + 10, WIDTH, BAR, 1.75f, Argb.fade(Argb.fade(color, 0.2f), opacity));
            float end = progress == 1 ? BAR / 2 : 0;
            Draw.roundRect(graphics, barX, y + 10, WIDTH * progress, BAR, BAR / 2, end, end, BAR / 2,
                Argb.fade(Argb.fade(color, 0.8f), opacity));
            float nameWidth = HudKit.styledWidth(NAME_SIZE, view.name(i));
            HudKit.styled(graphics, NAME_SIZE, view.name(i), (int) (centerX - nameWidth / 2), y,
                Argb.fade(Style1Palette.text(1), opacity));
            y += STEP;
        }
    }

    /**
     * The bar's colour: the boss's own, as this layout does by itself, or with the setting at the theme's colour the
     * accent (ADR-0355).
     */
    static int color(BossBarColorMode mode, BossEvent.BossBarColor color, int accent) {
        return mode.bossColor(true) ? color(color) : accent | 0xFF000000;
    }

    /** The reference's bar colours; yellow and white take their chat colour. */
    static int color(BossEvent.BossBarColor color) {
        return switch (color) {
            case PINK -> 0xFFFF5AB4;
            case PURPLE -> 0xFF813CFF;
            case RED -> 0xFFFF3737;
            case BLUE -> 0xFF00A0FF;
            case GREEN -> 0xFF55FF55;
            default -> {
                Integer rgb = color.getFormatting().getColor();
                yield 0xFF000000 | (rgb == null ? 0xFFFFFF : rgb);
            }
        };
    }
}
