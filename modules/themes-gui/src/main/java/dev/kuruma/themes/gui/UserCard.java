package dev.kuruma.themes.gui;

import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.text.KurumaFonts;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

/**
 * Local user card in the Theme 1 header.
 *
 * <p>Soup uses a 54x16 Discord card at {@code menuX + 262}; Kuruma keeps the same geometry and
 * interaction but shows the local Minecraft skin and session/server label, since there is no
 * Discord subsystem. Identity strings and the face texture are refreshed only when the player or
 * server changes.</p>
 */
final class UserCard {
    static final int WIDTH = 54;
    static final int HEIGHT = 16;
    private static final int TEXT_X = 14;
    private static final int TEXT_WIDTH = 37;
    private static final int FACE_SIZE = 8;
    private static final Identifier FALLBACK_ICON = Identifier.fromNamespaceAndPath(
        "kuruma_themes_gui",
        "textures/gui/user.png"
    );

    private final LocalizationService localization;
    private AbstractClientPlayer trackedPlayer;
    private Identifier skin;
    private String username = "";
    private String subtitle = "";
    private String displayName = "";
    private String displaySubtitle = "";

    UserCard(LocalizationService localization) {
        this.localization = localization;
    }

    void render(
        GuiGraphics graphics,
        int x,
        int y,
        int mouseX,
        int mouseY,
        ThemePalette palette,
        int accent,
        boolean active
    ) {
        refresh();
        boolean hovered = GuiPaint.hovered(mouseX, mouseY, x, y, WIDTH, HEIGHT);
        GuiPaint.outlinedRoundedRect(
            graphics,
            x,
            y,
            WIDTH,
            HEIGHT,
            4,
            GuiPaint.SOFTNESS,
            GuiPaint.opaqueMix(palette.mainGuiColor(), palette.guiRectColor(), hovered ? 0.65f : 0.45f),
            active || hovered ? accent : palette.outlineColor()
        );
        if (skin != null) {
            graphics.blit(
                RenderPipelines.GUI_TEXTURED,
                skin,
                x + 3,
                y + 4,
                8.0f,
                8.0f,
                FACE_SIZE,
                FACE_SIZE,
                8,
                8,
                64,
                64,
                0xFFFFFFFF
            );
        } else {
            GuiPaint.icon(graphics, FALLBACK_ICON, x + 3, y + 4, FACE_SIZE, palette.descriptionColor());
        }
        KurumaRender.roundedRect(
            graphics,
            x + 8,
            y + 8,
            5,
            5,
            2,
            GuiPaint.SOFTNESS,
            palette.guiRectColor()
        );
        KurumaRender.roundedRect(
            graphics,
            x + 9,
            y + 9,
            3,
            3,
            2,
            GuiPaint.SOFTNESS,
            0xFF26C68C
        );
        GuiPaint.text(graphics, displayName, x + TEXT_X, y + 3,
            active ? accent : palette.textColor(), 12);
        GuiPaint.text(graphics, displaySubtitle, x + TEXT_X, y + 10,
            GuiPaint.withAlpha(palette.descriptionColor(), 0.8f), 8);
    }

    boolean mouseClicked(double mouseX, double mouseY, int button, int x, int y) {
        return button == 0 && GuiPaint.hovered(mouseX, mouseY, x, y, WIDTH, HEIGHT);
    }

    private void refresh() {
        Minecraft minecraft = Minecraft.getInstance();
        AbstractClientPlayer player = minecraft.player;
        String serverLabel = serverLabel(minecraft);
        if (player == trackedPlayer && serverLabel.equals(subtitle)) {
            return;
        }
        trackedPlayer = player;
        skin = player == null ? null : player.getSkin().body().texturePath();
        String name = player != null ? player.getName().getString() : minecraft.getUser().getName();
        if (name == null || name.isEmpty()) {
            name = localization.get("ui.user.player");
        }
        username = name;
        subtitle = serverLabel;
        displayName = fit(username, TEXT_WIDTH, 12);
        displaySubtitle = fit(subtitle, TEXT_WIDTH, 8);
    }

    private String serverLabel(Minecraft minecraft) {
        ServerData server = minecraft.getCurrentServer();
        if (server != null && server.name != null && !server.name.isBlank()) {
            return server.name;
        }
        return localization.get(minecraft.hasSingleplayerServer()
            ? "ui.user.singleplayer"
            : "ui.user.multiplayer");
    }

    private static String fit(String value, int maxWidth, int size) {
        if (KurumaFonts.width(value, size) <= maxWidth) {
            return value;
        }
        String candidate = value;
        while (!candidate.isEmpty() && KurumaFonts.width(candidate + "...", size) > maxWidth) {
            candidate = candidate.substring(0, candidate.length() - 1);
        }
        return candidate + "...";
    }
}
