package dev.kuruma.menu.screens.style8;

import dev.kuruma.api.client.MenuService;
import dev.kuruma.api.start.StartScreenContext;
import dev.kuruma.render.Draw;
import dev.kuruma.render.GuiTexture;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.LogoRenderer;
import net.minecraft.client.gui.components.PlainTextButton;
import net.minecraft.client.gui.components.SpriteIconButton;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.util.ARGB;

/**
 * The game's title screen as style 8's vanilla look shows it (ADR-0485). Everything vanilla does stays - its buttons,
 * panorama, splash and version line - with three changes made after vanilla lays it out: the copyright line and the
 * accessibility button are taken away, and the Realms button becomes the client's menu. The logo is drawn up to half
 * as large again, as far as the room above the buttons allows, with the client's name in place of "Java Edition".
 */
final class Style8VanillaTitleScreen extends TitleScreen {

    private static final GuiTexture EDITION = GuiTexture.classpath("/assets/kuruma/textures/start/style8/edition.png");
    /** The picture's width over its height. */
    private static final float EDITION_ASPECT = 576.0f / 56.0f;

    private final StartScreenContext context;

    Style8VanillaTitleScreen(StartScreenContext context) {
        super(false, new Logo());
        this.context = context;
    }

    @Override
    protected void init() {
        super.init();
        List<GuiEventListener> gone = new ArrayList<>();
        Button realms = null;
        for (GuiEventListener child : children()) {
            if (child instanceof PlainTextButton) {
                gone.add(child);
            } else if (child instanceof SpriteIconButton icon && (key(icon, "options.accessibility")
                || key(icon, "narrator.button.accessibility"))) {
                gone.add(child);
            } else if (child instanceof Button button && key(button, "menu.online")) {
                realms = button;
            }
        }
        for (GuiEventListener child : gone) {
            removeWidget(child);
        }
        if (realms != null) {
            removeWidget(realms);
            addRenderableWidget(Button.builder(Component.literal(context.services()
                    .require(dev.kuruma.api.client.ClientBranding.class).name()), button -> openMenu())
                .bounds(realms.getX(), realms.getY(), realms.getWidth(), realms.getHeight())
                .build());
        }
    }

    private void openMenu() {
        context.services().get(MenuService.class).ifPresent(menu -> {
            if (!menu.isOpen()) {
                menu.open();
            }
        });
    }

    private static boolean key(AbstractWidget widget, String key) {
        return widget.getMessage() != null && widget.getMessage().getContents() instanceof TranslatableContents text
            && key.equals(text.getKey());
    }

    /** The game's logo, larger where there is room, with the client's name under it. */
    private static final class Logo extends LogoRenderer {

        private static final float LOGO_W = 256.0f;
        private static final float LOGO_H = 44.0f;
        private static final float NAME_H = 10.0f;
        private static final float MAX_SCALE = 1.5f;

        Logo() {
            super(false);
        }

        @Override
        public void renderLogo(GuiGraphics graphics, int width, float alpha, int y) {
            int height = graphics.guiHeight();
            // The first button row stands at a quarter of the height plus 48; the logo and name stay above it.
            float room = height / 4.0f + 48.0f - y - 6.0f;
            float scale = Math.max(1.0f, Math.min(MAX_SCALE, Math.min((width - 24.0f) / LOGO_W, room / (LOGO_H + NAME_H))));
            int color = ARGB.white(alpha);
            graphics.pose().pushMatrix();
            graphics.pose().translate(width / 2.0f, y);
            graphics.pose().scale(scale, scale);
            graphics.blit(RenderPipelines.GUI_TEXTURED, MINECRAFT_LOGO, (int) (-LOGO_W / 2), 0, 0.0f, 0.0f,
                (int) LOGO_W, (int) LOGO_H, 256, 64, color);
            float nameW = NAME_H * EDITION_ASPECT;
            Draw.sprite(graphics, EDITION, -nameW / 2.0f, LOGO_H - 7.0f, nameW, NAME_H, color);
            graphics.pose().popMatrix();
        }
    }
}
