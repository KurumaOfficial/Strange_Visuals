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
        LOGGER.warn("HoloOptionsScreen is still a placeholder and does not expose full settings functionality yet.");
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // Кремовый фон
        context.fill(0, 0, width, height, MainMenuColors.BACKGROUND_PRIMARY);

        // Заголовок
        String title = tr("screen.holo_mainmenu.options.header");
        int titleWidth = textRenderer.getWidth(title);
        context.drawText(textRenderer, title, (width - titleWidth) / 2, 20, MainMenuColors.TEXT_PRIMARY, false);

        // Подзаголовок
        String subtitle = tr("screen.holo_mainmenu.options.subtitle");
        int subtitleWidth = textRenderer.getWidth(subtitle);
        context.drawText(textRenderer, subtitle, (width - subtitleWidth) / 2, 34, MainMenuColors.TEXT_TERTIARY, false);

        // Разделитель под заголовком
        int dividerWidth = Math.min(300, width - 80);
        int dividerX = (width - dividerWidth) / 2;
        context.fill(dividerX, 46, dividerX + dividerWidth, 47, MainMenuColors.DIVIDER);

        renderTabs(context, mouseX, mouseY);
        renderTabContent(context, mouseX, mouseY, delta);
        renderBackButton(context, mouseX, mouseY);

        super.render(context, mouseX, mouseY, delta);
    }

    private void renderTabs(DrawContext context, int mouseX, int mouseY) {
        int tabWidth = 90;
        int tabHeight = 22;
        int totalWidth = TAB_KEYS.length * tabWidth + (TAB_KEYS.length - 1) * 4;
        int startX = (width - totalWidth) / 2;
        int y = 54;

        for (int i = 0; i < TAB_KEYS.length; i++) {
            int x = startX + i * (tabWidth + 4);
            boolean hovered = mouseX >= x && mouseX < x + tabWidth && mouseY >= y && mouseY < y + tabHeight;
            boolean selected = i == selectedTab;
            String tabLabel = tr(TAB_KEYS[i]);

            // Фон таба
            if (selected) {
                context.fill(x + 1, y, x + tabWidth - 1, y + tabHeight, MainMenuColors.ACCENT_SUBTLE);
            } else if (hovered) {
                context.fill(x + 1, y, x + tabWidth - 1, y + tabHeight, MainMenuColors.BUTTON_BACKGROUND_HOVER);
            }

            // Рамка таба (скруглённая)
            int borderColor = selected ? MainMenuColors.ACCENT : (hovered ? MainMenuColors.BUTTON_BORDER : 0x00000000);
            if (borderColor != 0) {
                // Верх и низ
                context.fill(x + 1, y, x + tabWidth - 1, y + 1, borderColor);
                context.fill(x + 1, y + tabHeight - 1, x + tabWidth - 1, y + tabHeight, borderColor);
                // Лево и право
                context.fill(x, y + 1, x + 1, y + tabHeight - 1, borderColor);
                context.fill(x + tabWidth - 1, y + 1, x + tabWidth, y + tabHeight - 1, borderColor);
            }

            // Текст таба
            int textColor = selected ? MainMenuColors.ACCENT : (hovered ? MainMenuColors.TEXT_PRIMARY : MainMenuColors.TEXT_SECONDARY);
            int textWidth = textRenderer.getWidth(tabLabel);
            context.drawText(textRenderer, tabLabel, x + (tabWidth - textWidth) / 2, y + 7, textColor, false);
        }
    }

    private void renderTabContent(DrawContext context, int mouseX, int mouseY, float delta) {
        int contentY = 86;
        int contentHeight = height - 140;
        int margin = Math.max(20, width / 10);

        // Фон контента
        // Верхняя/нижняя грань
        context.fill(margin + 1, contentY, width - margin - 1, contentY + 1, MainMenuColors.DIVIDER);
        context.fill(margin + 1, contentY + contentHeight - 1, width - margin - 1, contentY + contentHeight, MainMenuColors.DIVIDER);
        // Левая/правая грань
        context.fill(margin, contentY + 1, margin + 1, contentY + contentHeight - 1, MainMenuColors.DIVIDER);
        context.fill(width - margin - 1, contentY + 1, width - margin, contentY + contentHeight - 1, MainMenuColors.DIVIDER);

        // Лёгкий внутренний фон
        context.fill(margin + 1, contentY + 1, width - margin - 1, contentY + contentHeight - 1, MainMenuColors.BACKGROUND_SECONDARY);

        // Placeholder текст
        String placeholder = Text.translatable(
            "screen.holo_mainmenu.options.placeholder",
            tr(TAB_KEYS[selectedTab])
        ).getString();
        int textWidth = textRenderer.getWidth(placeholder);
        context.drawText(
            textRenderer,
            placeholder,
            (width - textWidth) / 2,
            contentY + contentHeight / 2 - 4,
            MainMenuColors.TEXT_TERTIARY,
            false
        );
    }

    private void renderBackButton(DrawContext context, int mouseX, int mouseY) {
        int btnWidth = 100;
        int btnHeight = 22;
        int btnX = (width - btnWidth) / 2;
        int btnY = height - 36;
        boolean hovered = mouseX >= btnX && mouseX < btnX + btnWidth && mouseY >= btnY && mouseY < btnY + btnHeight;

        // Фон
        if (hovered) {
            context.fill(btnX + 1, btnY, btnX + btnWidth - 1, btnY + btnHeight, MainMenuColors.BUTTON_BACKGROUND_HOVER);
        }

        // Рамка
        int borderColor = hovered ? MainMenuColors.ACCENT : MainMenuColors.BUTTON_BORDER;
        context.fill(btnX + 1, btnY, btnX + btnWidth - 1, btnY + 1, borderColor);
        context.fill(btnX + 1, btnY + btnHeight - 1, btnX + btnWidth - 1, btnY + btnHeight, borderColor);
        context.fill(btnX, btnY + 1, btnX + 1, btnY + btnHeight - 1, borderColor);
        context.fill(btnX + btnWidth - 1, btnY + 1, btnX + btnWidth, btnY + btnHeight - 1, borderColor);

        // Текст
        String text = tr("screen.holo_mainmenu.options.back");
        int textWidth = textRenderer.getWidth(text);
        int textColor = hovered ? MainMenuColors.ACCENT : MainMenuColors.TEXT_PRIMARY;
        context.drawText(textRenderer, text, btnX + (btnWidth - textWidth) / 2, btnY + 7, textColor, false);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        // Табы
        int tabWidth = 90;
        int tabHeight = 22;
        int totalWidth = TAB_KEYS.length * tabWidth + (TAB_KEYS.length - 1) * 4;
        int startX = (width - totalWidth) / 2;
        int y = 54;

        for (int i = 0; i < TAB_KEYS.length; i++) {
            int x = startX + i * (tabWidth + 4);
            if (mouseX >= x && mouseX < x + tabWidth && mouseY >= y && mouseY < y + tabHeight) {
                selectedTab = i;
                return true;
            }
        }

        // Кнопка "Назад"
        int btnWidth = 100;
        int btnHeight = 22;
        int btnX = (width - btnWidth) / 2;
        int btnY = height - 36;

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