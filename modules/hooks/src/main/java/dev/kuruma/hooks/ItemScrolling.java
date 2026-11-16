package dev.kuruma.hooks;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.hooks.mixin.AbstractContainerScreenAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import org.lwjgl.glfw.GLFW;

/**
 * Strange Visuals' item scroller ({@link OverrideSlots#ITEM_SCROLLER}): scrolling over a stack, a
 * shift-click and every new stack under a shift-drag move the stack as a shift-click does, at most
 * once per the chosen delay for scrolls and drags. Client thread.
 */
public final class ItemScrolling {

    private static Slot lastSlot;
    private static long lastMove;
    private static long lastScroll;

    private ItemScrolling() {
    }

    /** {@code true} when the scroll moved a stack and the screen must not handle it. */
    public static boolean scroll(AbstractContainerScreen<?> screen, double x, double y, double amount) {
        Long delay = RuntimeBridge.override(OverrideSlots.ITEM_SCROLLER);
        long now = System.currentTimeMillis();
        if (delay == null || amount == 0 || now - lastScroll < delay) {
            return false;
        }
        if (move(screen, ((AbstractContainerScreenAccessor) screen).kuruma$slotAt(x, y))) {
            lastScroll = now;
            return true;
        }
        return false;
    }

    /** {@code true} when a shift-click moved a stack. */
    public static boolean click(AbstractContainerScreen<?> screen, MouseButtonEvent event) {
        if (event.button() != 0 || !shift()) {
            lastSlot = null;
            return false;
        }
        if (RuntimeBridge.override(OverrideSlots.ITEM_SCROLLER) == null) {
            return false;
        }
        Slot slot = ((AbstractContainerScreenAccessor) screen).kuruma$slotAt(event.x(), event.y());
        if (move(screen, slot)) {
            lastSlot = slot;
            lastMove = System.currentTimeMillis();
            return true;
        }
        return false;
    }

    /** {@code true} when a shift-drag moved the stack newly under the cursor. */
    public static boolean drag(AbstractContainerScreen<?> screen, MouseButtonEvent event) {
        if (event.button() != 0 || !shift()) {
            lastSlot = null;
            return false;
        }
        Long delay = RuntimeBridge.override(OverrideSlots.ITEM_SCROLLER);
        if (delay == null) {
            return false;
        }
        Slot slot = ((AbstractContainerScreenAccessor) screen).kuruma$slotAt(event.x(), event.y());
        long now = System.currentTimeMillis();
        if (slot != null && slot != lastSlot && now - lastMove >= delay && move(screen, slot)) {
            lastSlot = slot;
            lastMove = now;
            return true;
        }
        return false;
    }

    private static boolean move(AbstractContainerScreen<?> screen, Slot slot) {
        Minecraft minecraft = Minecraft.getInstance();
        if (slot == null || !slot.hasItem() || slot.index < 0 || minecraft.player == null || minecraft.gameMode == null) {
            return false;
        }
        minecraft.gameMode.handleInventoryMouseClick(screen.getMenu().containerId, slot.index, 0, ClickType.QUICK_MOVE,
            minecraft.player);
        return true;
    }

    private static boolean shift() {
        long window = Minecraft.getInstance().getWindow().handle();
        return GLFW.glfwGetKey(window, GLFW.GLFW_KEY_LEFT_SHIFT) == GLFW.GLFW_PRESS
            || GLFW.glfwGetKey(window, GLFW.GLFW_KEY_RIGHT_SHIFT) == GLFW.GLFW_PRESS;
    }
}
