package Holo.Project.mainmenu.screen;

import Holo.Project.mainmenu.util.MainMenuColors;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class HoloOptionsScreen extends Screen {

    private static final Logger LOGGER = LoggerFactory.getLogger("HoloMainMenu");

    private static final String[] TAB_KEYS = {
        "screen.holo_mainmenu.options.tab.general",
        "screen.holo_mainmenu.options.tab.features",
        "screen.holo_mainmenu.options.tab.themes",
        "screen.holo_mainmenu.options.tab.hud",
        "screen.holo_mainmenu.options.tab.advanced"
    };

    @Nullable
    private final Screen parent;

    private int selectedTab = 0;

    public HoloOptionsScreen(@Nullable Screen parent) {
        super(Text.translatable("screen.holo_mainmenu.options.title"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        super.init();
        LOGGER.warn("HoloOptionsScreen is still a placeholder screen and does not expose full settings functionality yet.");
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, width, height, MainMenuColors.BACKGROUND_PRIMARY);

        String title = tr("screen.holo_mainmenu.options.header");
        int titleWidth = textRenderer.getWidth(title);
        context.drawText(textRenderer, title, (width - titleWidth) / 2, 20, MainMenuColors.ACCENT, true);

        String subtitle = tr("screen.holo_mainmenu.options.subtitle");
        int subtitleWidth = textRenderer.getWidth(subtitle);
        context.drawText(
            textRenderer,
            subtitle,
            (width - subtitleWidth) / 2,
            34,
            MainMenuColors.TEXT_SECONDARY,
            true
        );

        renderTabs(context, mouseX, mouseY);
        renderTabContent(context, mouseX, mouseY, delta);
        renderBackButton(context, mouseX, mouseY);

        super.render(context, mouseX, mouseY, delta);
    }

    private void renderTabs(DrawContext context, int mouseX, int mouseY) {
        int tabWidth = 100;
        int tabHeight = 24;
        int startX = (width - TAB_KEYS.length * tabWidth) / 2;
        int y = 50;

        for (int i = 0; i < TAB_KEYS.length; i++) {
            int x = startX + i * tabWidth;
            boolean hovered = mouseX >= x && mouseX < x + tabWidth && mouseY >= y && mouseY < y + tabHeight;
            boolean selected = i == selectedTab;
            String tabLabel = tr(TAB_KEYS[i]);

            int bgColor = selected ? MainMenuColors.BUTTON_BACKGROUND_HOVER
                : (hovered ? MainMenuColors.BUTTON_BACKGROUND : MainMenuColors.BACKGROUND_SECONDARY);
            context.fill(x, y, x + tabWidth, y + tabHeight, bgColor);

            int textColor = selected ? MainMenuColors.ACCENT : MainMenuColors.TEXT_PRIMARY;
            int textWidth = textRenderer.getWidth(tabLabel);
            context.drawText(textRenderer, tabLabel, x + (tabWidth - textWidth) / 2, y + 8, textColor, true);

            if (selected) {
                context.fill(x, y + tabHeight - 2, x + tabWidth, y + tabHeight, MainMenuColors.ACCENT);
            }
        }
    }

    private void renderTabContent(DrawContext context, int mouseX, int mouseY, float delta) {
        int contentY = 90;
        int contentHeight = height - 140;

        context.fill(20, contentY, width - 20, contentY + contentHeight, MainMenuColors.BACKGROUND_SECONDARY);
        context.drawBorder(20, contentY, width - 40, contentHeight, MainMenuColors.BUTTON_BORDER);

        String placeholder = Text.translatable(
            "screen.holo_mainmenu.options.placeholder",
            tr(TAB_KEYS[selectedTab])
        ).getString();
        int textWidth = textRenderer.getWidth(placeholder);
        context.drawText(
            textRenderer,
            placeholder,
            (width - textWidth) / 2,
            contentY + contentHeight / 2,
            MainMenuColors.TEXT_SECONDARY,
            true
        );
    }

    private void renderBackButton(DrawContext context, int mouseX, int mouseY) {
        int btnWidth = 100;
        int btnHeight = 24;
        int btnX = (width - btnWidth) / 2;
        int btnY = height - 40;
        boolean hovered = mouseX >= btnX && mouseX < btnX + btnWidth && mouseY >= btnY && mouseY < btnY + btnHeight;

        int bgColor = hovered ? MainMenuColors.BUTTON_BACKGROUND_HOVER : MainMenuColors.BUTTON_BACKGROUND;
        context.fill(btnX, btnY, btnX + btnWidth, btnY + btnHeight, bgColor);
        context.drawBorder(btnX, btnY, btnWidth, btnHeight, MainMenuColors.BUTTON_BORDER);

        String text = tr("screen.holo_mainmenu.options.back");
        int textWidth = textRenderer.getWidth(text);
        context.drawText(textRenderer, text, btnX + (btnWidth - textWidth) / 2, btnY + 8, MainMenuColors.TEXT_PRIMARY, true);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int tabWidth = 100;
        int tabHeight = 24;
        int startX = (width - TAB_KEYS.length * tabWidth) / 2;
        int y = 50;

        for (int i = 0; i < TAB_KEYS.length; i++) {
            int x = startX + i * tabWidth;
            if (mouseX >= x && mouseX < x + tabWidth && mouseY >= y && mouseY < y + tabHeight) {
                selectedTab = i;
                return true;
            }
        }

        int btnWidth = 100;
        int btnHeight = 24;
        int btnX = (width - btnWidth) / 2;
        int btnY = height - 40;

        if (mouseX >= btnX && mouseX < btnX + btnWidth && mouseY >= btnY && mouseY < btnY + btnHeight) {
            close();
            return true;
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public void close() {
        client.setScreen(parent);
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return true;
    }

    private static String tr(@NotNull String key) {
        return Text.translatable(key).getString();
    }
}
