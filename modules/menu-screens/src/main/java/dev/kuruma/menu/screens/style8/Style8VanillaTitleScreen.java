package dev.kuruma.menu.screens.style8;

import dev.kuruma.api.client.ClientBranding;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.start.StartScreenContext;
import dev.kuruma.api.start.TitleVersionLine;
import dev.kuruma.render.Draw;
import dev.kuruma.render.GuiTexture;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.LogoRenderer;
import net.minecraft.client.gui.components.PlainTextButton;
import net.minecraft.client.gui.components.SpriteIconButton;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.input.InputWithModifiers;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.util.ARGB;

/**
 * The game's title screen as style 8's vanilla look shows it (ADR-0485, ADR-0490). Vanilla's buttons and panorama
 * stay, with these changes made after vanilla lays it out: the copyright line and the accessibility button are taken
 * away, the Realms button becomes the account manager (ADR-0491) with the player's name in green under it, the splash is gone, the
 * main buttons carry the reference's pixel icons before their labels, and the version line drops the "modded" note
 * for the client's initials. The logo is drawn up to half as large again, as far as the room above the buttons allows,
 * with the client's name in place of "Java Edition".
 */
final class Style8VanillaTitleScreen extends TitleScreen implements TitleVersionLine {

    /**
     * The reference's main menu icons (MIT): singleplayer, multiplayer, account, options, quit, a fifth of the strip
     * each, enlarged four times without smoothing so the client's linear sampling keeps their pixels.
     */
    private static final GuiTexture ICONS = GuiTexture.classpath("/assets/kuruma/textures/start/style8/main_menu.png");

    private static final GuiTexture EDITION = GuiTexture.classpath("/assets/kuruma/textures/start/style8/edition.png");
    /** The picture's width over its height. */
    private static final float EDITION_ASPECT = 576.0f / 56.0f;

    private final StartScreenContext context;
    /** The account manager's button, where vanilla has Realms. */
    private Button client;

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
        client = null;
        if (realms != null) {
            removeWidget(realms);
            LocalizationService lang = context.services().require(LocalizationService.class);
            client = addRenderableWidget(Button.builder(Component.literal(lang.get("startscreen.style8.accounts.title")),
                    button -> minecraft.setScreen(new Style8AccountsScreen(this, lang)))
                .bounds(realms.getX(), realms.getY(), realms.getWidth(), realms.getHeight())
                .build());
        }
        // The main buttons get their icon: each is replaced by one that draws vanilla's button, the icon and the label.
        List<Button> plain = new ArrayList<>();
        for (GuiEventListener child : children()) {
            if (child instanceof Button button && iconOf(button) >= 0) {
                plain.add(button);
            }
        }
        for (Button button : plain) {
            int icon = iconOf(button);
            removeWidget(button);
            IconButton replaced = addRenderableWidget(new IconButton(button, icon));
            replaced.active = button.active;
        }
        // The reference keeps its title clear of the splash.
        splash = null;
    }

    /** The icon of {@code button} in the strip, or -1 when it has none. */
    private int iconOf(Button button) {
        if (button == client) {
            return 2;
        }
        if (key(button, "menu.singleplayer")) {
            return 0;
        }
        if (key(button, "menu.multiplayer")) {
            return 1;
        }
        if (key(button, "menu.options")) {
            return 3;
        }
        return key(button, "menu.quit") ? 4 : -1;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        for (GuiEventListener child : children()) {
            if (child instanceof IconButton button && button.icon == 2) {
                var user = Minecraft.getInstance().getUser();
                String name = user == null ? "" : user.getName();
                graphics.drawCenteredString(font, name, width / 2, button.getY() + button.getHeight() + 2,
                    ARGB.color(Math.round(255 * button.getAlpha()), 0x55FF55));
            }
        }
    }

    @Override
    public String versionLine(String vanilla) {
        String line = vanilla.replace(I18n.get("menu.modded"), "").strip();
        String initials = initials(context.services().require(ClientBranding.class).name());
        return initials.isEmpty() || line.endsWith(" " + initials) ? line : line + " " + initials;
    }

    /** The first letters of the words of {@code name}, in capitals: "SV" for a two-word name. */
    static String initials(String name) {
        StringBuilder out = new StringBuilder();
        for (String word : name.strip().split("\\s+")) {
            if (!word.isEmpty()) {
                out.appendCodePoint(Character.toUpperCase(word.codePointAt(0)));
            }
        }
        return out.toString();
    }

    private static boolean key(AbstractWidget widget, String key) {
        return widget.getMessage() != null && widget.getMessage().getContents() instanceof TranslatableContents text
            && key.equals(text.getKey());
    }

    /**
     * A main button with its icon: vanilla's button, then the icon (16, or 12 when the label is long or the button
     * narrow) and the label centred together, 4 apart, as the reference lays them out. A press does what the
     * button it replaced did.
     */
    private static final class IconButton extends AbstractButton {
        private final Button original;
        private final int icon;

        IconButton(Button original, int icon) {
            super(original.getX(), original.getY(), original.getWidth(), original.getHeight(), original.getMessage());
            this.original = original;
            this.icon = icon;
        }

        @Override
        public void onPress(InputWithModifiers input) {
            original.onPress(input);
        }

        @Override
        protected void renderContents(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
            renderDefaultSprite(graphics);
            var font = Minecraft.getInstance().font;
            int w = getWidth();
            int h = getHeight();
            int size = Math.min(16, Math.min(w - 4, h - 4));
            int textW = font.width(getMessage());
            int gap = 4;
            if (textW > 0 && (size + gap + textW > w - 8 || w <= 80)) {
                size = Math.min(12, h - 4);
                gap = 3;
            }
            int total = size + gap + textW;
            int x = total <= w - 8 ? getX() + (w - total) / 2 : getX() + 4;
            int alphaByte = Math.round(255 * alpha);
            Draw.sprite(graphics, ICONS, x, getY() + (h - size) / 2f, size, size, icon / 5f, 0, (icon + 1) / 5f, 1,
                ARGB.color(alphaByte, active ? 0xFFFFFF : 0xA0A0A0));
            int color = ARGB.color(alphaByte, active ? 0xFFFFFF : 0xA0A0A0);
            graphics.drawString(font, getMessage(), x + size + gap, getY() + (h - 8) / 2, color);
        }

        @Override
        protected void updateWidgetNarration(NarrationElementOutput output) {
            defaultButtonNarrationText(output);
        }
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
