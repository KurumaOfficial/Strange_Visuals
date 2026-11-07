package dev.kuruma.devtools.hud;

import dev.kuruma.api.hud.HudElement;
import dev.kuruma.api.hud.HudPosition;
import dev.kuruma.api.hud.HudPositionService;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.render.KurumaRender;
import net.minecraft.client.gui.GuiGraphics;

import java.util.Objects;

/**
 * Debug-only HUD element that validates the render hook, the element registry and the persisted
 * position service. It is excluded from the release bundle together with {@code kuruma-devtools}.
 */
public final class HudSmokeElement implements HudElement {
    public static final String ID = "kuruma_devtools:hud_smoke";
    private static final int WIDTH = 132;
    private static final int HEIGHT = 18;
    private static final int DEFAULT_X = 12;
    private static final int DEFAULT_Y = 36;

    private final ThemeService theme;
    private final int x;
    private final int y;

    /**
     * Creates the smoke element and reads its persisted position once.
     *
     * @param theme     theme service
     * @param positions position service
     */
    public HudSmokeElement(ThemeService theme, HudPositionService positions) {
        this.theme = Objects.requireNonNull(theme, "theme");
        HudPosition position = Objects.requireNonNull(positions, "positions")
            .position(ID, DEFAULT_X, DEFAULT_Y);
        this.x = position.x();
        this.y = position.y();
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public void render(GuiGraphics graphics, float partialTick) {
        ThemePalette palette = theme.palette();
        int renderX = Math.max(0, Math.min(x, graphics.guiWidth() - WIDTH));
        int renderY = Math.max(0, Math.min(y, graphics.guiHeight() - HEIGHT));

        KurumaRender.roundedRect(
            graphics,
            renderX,
            renderY,
            WIDTH,
            HEIGHT,
            4,
            0.5f,
            palette.mainGuiColor()
        );
        KurumaRender.roundedRect(
            graphics,
            renderX,
            renderY,
            3,
            HEIGHT,
            2,
            0.5f,
            theme.primaryClientColor()
        );
        KurumaRender.text(
            graphics,
            "Kuruma HUD",
            renderX + 9,
            renderY + 5,
            palette.textColor(),
            14
        );
    }
}
