package dev.kuruma.hud.strange.legacy;

import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.NotificationsView;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.GuiTexture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;

/**
 * Notifications in this style, which Strange Legacy only wrote to the chat (ADR-0026): centred client
 * rects stacked downwards, each with a bell and a bar after it, as this style's player info sets its
 * icons, and the message in the style's font with its own colours. A notification fades in while it
 * drops into its place and fades out as the ones below close up.
 */
final class NotificationsRenderer implements HudRenderer<NotificationsView> {

    private static final GuiTexture BELL = GuiTexture.classpath("/assets/kuruma/textures/hud/strange_legacy/soup/bell.png");
    private static final float WIDTH = 120;
    private static final float HEIGHT = 16;
    private static final float GAP = 4;
    private static final float ICON = 8;
    private static final float ICON_SPACE = 17;
    private static final float PADDING = 6;
    private static final int SIZE = 5;
    /** How far a notification drops into its place as it fades in. */
    private static final float DROP = 4;

    private final Kit kit;

    NotificationsRenderer(Kit kit) {
        this.kit = kit;
    }

    @Override
    public void measure(NotificationsView view, HudBox box) {
        int screenWidth = Minecraft.getInstance().getWindow().getGuiScaledWidth();
        box.size(WIDTH, HEIGHT);
        box.pinX((int) ((screenWidth - WIDTH) / 2));
    }

    @Override
    public void draw(GuiGraphics graphics, NotificationsView view, HudBox box) {
        kit.update();
        long now = System.currentTimeMillis();
        view.refresh(now);
        if (view.size() == 0) {
            card(graphics, view, box, view.example(), box.y(), box.opacity(), now);
            return;
        }
        float offset = 0;
        for (int i = 0; i < view.size(); i++) {
            float appear = view.appear(i, now);
            float eased = 1 - (1 - appear) * (1 - appear);
            card(graphics, view, box, view.text(i), box.y() + offset - DROP * (1 - eased), appear * box.opacity(), now);
            offset += (HEIGHT + GAP) * appear;
        }
    }

    private void card(GuiGraphics graphics, NotificationsView view, HudBox box, Component text, float y, float opacity,
                      long now) {
        if (opacity < 0.004f) {
            return;
        }
        FormattedCharSequence line = text.getVisualOrderText();
        var icons = view.icons();
        boolean icon = icons == null || icons.visible();
        float textWidth = Fonts.width(FontFamily.RUBIK_MEDIUM, SIZE, line);
        float width = (icon ? ICON_SPACE : PADDING) + textWidth + PADDING;
        float x = box.x() + (WIDTH - width) / 2;
        kit.clientRect(graphics, x, y, width, HEIGHT, opacity);
        float textX = x + PADDING;
        if (icon) {
            Kit.image(graphics, BELL, x + 5, y + (HEIGHT - ICON) / 2, ICON, ICON,
                kit.iconTint(icons, kit.text(220, opacity), opacity, now));
            Kit.round(graphics, x + 14.5f, y + 3.5f, 1, HEIGHT - 7, 0.5f, kit.text(45, opacity));
            textX = x + ICON_SPACE + 1;
        }
        float baseline = y + HEIGHT / 2 + 2;
        Draw.text(graphics, FontFamily.RUBIK_MEDIUM, SIZE, line, textX, baseline - Fonts.ascent(FontFamily.RUBIK_MEDIUM, SIZE),
            kit.text(230, opacity));
    }
}
