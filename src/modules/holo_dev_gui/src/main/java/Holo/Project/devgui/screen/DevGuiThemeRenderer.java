/**
 * Рендерер Dev GUI темы.
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.devgui.screen;

import Holo.Project.api.feature.context.RenderContext;
import Holo.Project.api.theme.gui.GuiThemeContext;
import Holo.Project.api.theme.gui.GuiThemeRenderer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;

public final class DevGuiThemeRenderer implements GuiThemeRenderer {

    private final DevMenuScreen screen = new DevMenuScreen();
    private int lastWidth = -1;
    private int lastHeight = -1;

    @Override
    public void onOpen(@NotNull GuiThemeContext context) {
        ensureInit(context);
    }

    @Override
    public void onClose(@NotNull GuiThemeContext context) {
        // Dev GUI renderer should not trigger screen closing to avoid recursion.
    }

    @Override
    public void tick(@NotNull GuiThemeContext context) {
        screen.tick();
    }

    @Override
    public void render(@NotNull GuiThemeContext context, @NotNull RenderContext renderContext) {
        ensureInit(context);
        DrawContext drawContext = renderContext.drawContext();
        MinecraftClient client = context.client();
        int mouseX = getScaledMouseX(client);
        int mouseY = getScaledMouseY(client);
        screen.render(drawContext, mouseX, mouseY, renderContext.tickDelta());
    }

    @Override
    public boolean mouseClicked(@NotNull GuiThemeContext context, double mouseX, double mouseY, int button) {
        ensureInit(context);
        return screen.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseReleased(@NotNull GuiThemeContext context, double mouseX, double mouseY, int button) {
        return screen.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(
        @NotNull GuiThemeContext context,
        double mouseX,
        double mouseY,
        int button,
        double deltaX,
        double deltaY
    ) {
        return screen.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }

    @Override
    public boolean mouseScrolled(
        @NotNull GuiThemeContext context,
        double mouseX,
        double mouseY,
        double horizontalAmount,
        double verticalAmount
    ) {
        return screen.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    @Override
    public boolean keyPressed(@NotNull GuiThemeContext context, int keyCode, int scanCode, int modifiers) {
        return screen.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean keyReleased(@NotNull GuiThemeContext context, int keyCode, int scanCode, int modifiers) {
        return screen.keyReleased(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean charTyped(@NotNull GuiThemeContext context, char chr, int modifiers) {
        return screen.charTyped(chr, modifiers);
    }

    private void ensureInit(GuiThemeContext context) {
        int width = context.screenWidth();
        int height = context.screenHeight();
        if (width == lastWidth && height == lastHeight) {
            return;
        }

        MinecraftClient client = context.client();
        screen.init(client, width, height);
        lastWidth = width;
        lastHeight = height;
    }

    private static int getScaledMouseX(MinecraftClient client) {
        double mouseX = client.mouse.getX();
        return (int) (mouseX * client.getWindow().getScaledWidth() / client.getWindow().getWidth());
    }

    private static int getScaledMouseY(MinecraftClient client) {
        double mouseY = client.mouse.getY();
        return (int) (mouseY * client.getWindow().getScaledHeight() / client.getWindow().getHeight());
    }
}
