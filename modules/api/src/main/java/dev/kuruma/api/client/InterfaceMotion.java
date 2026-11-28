package dev.kuruma.api.client;

import net.minecraft.client.GuiMessage;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.world.entity.player.Player;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;

/**
 * Opening and closing motion of vanilla's interface (BetterMinecraft): the player list unfolds and
 * folds, the chat screen rises, new chat lines slide in, and the third-person camera backs off
 * instead of jumping. Client thread.
 */
public interface InterfaceMotion {

    /** Whether the player list is still folding away after its key was let go. */
    boolean tabClosing();

    /** Applies the player list's motion to its pose; leaves it alone once the list is open. */
    void transformTab(Matrix3x2f pose, int screenWidth);

    /** Applies the chat screen's motion to its pose; leaves it alone once the chat is open. */
    void transformChat(Matrix3x2f pose, int screenHeight);

    /** How far left a chat line sits while sliding in, in GUI units, by its age in ticks. */
    int chatLineOffset(int ageTicks, boolean endOfEntry);

    /** How far left this chat line sits while sliding in, in GUI units; by its age unless timed. */
    default int chatLineOffset(GuiMessage.Line line, int ageTicks) {
        return chatLineOffset(ageTicks, line.endOfEntry());
    }

    /** Records the line a new chat message put at the bottom, with the chat's width in GUI units. */
    default void chatLineAdded(GuiMessage.Line line, int chatWidth) {
    }

    /** The chat screen has just been laid out (opened or resized). */
    default void chatOpened() {
    }

    /**
     * How far below its place the chat input sits this frame, in whole GUI units, on top of the
     * screen's own motion; read after {@link #transformChat}.
     */
    default int chatInputOffset() {
        return 0;
    }

    /** The share of the third-person camera distance, 0 to 1, while it backs off. */
    float cameraDistance();

    /** Visual hotbar selection in slot units. The fallback comes from the active renderer. */
    default float hotbarPosition(Player player, int selectedSlot, float fallback) {
        return fallback;
    }

    /** Updates motion before the container draws its slots and returns whether to animate them. */
    default boolean inventoryFrame(Screen screen, int focusedSlot, boolean carrying) {
        return false;
    }

    /** Records a slot action. Coordinates and the vanilla action are independent of its animation. */
    default void inventorySlotClicked(Screen screen, int slot) {
    }

    /** Pushes a scaled pose for a slot or, for slot -1, the item carried by the cursor. */
    default boolean pushInventoryItem(Matrix3x2fStack pose, int slot, float x, float y) {
        return false;
    }
}
