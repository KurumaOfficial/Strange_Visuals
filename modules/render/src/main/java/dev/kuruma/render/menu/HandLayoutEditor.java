package dev.kuruma.render.menu;

import dev.kuruma.api.client.HandTransform;
import dev.kuruma.api.client.HandTransform.EditablePose;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import org.lwjgl.glfw.GLFW;

/** Direct manipulation of the active Hand Tweaks pose on the shared HUD editing surface. */
public final class HandLayoutEditor {
    private static final float PICK_RADIUS = 15;
    private static final int MARGIN = 17;

    private final Anchor main = new Anchor();
    private final Anchor off = new Anchor();
    private Anchor grabbed;
    private EditablePose grabbedPose;
    private int grabButton;
    private double mouseStartX;
    private double mouseStartY;
    private float poseStartX;
    private float poseStartY;
    private float dragPixelsPerWorld;
    private boolean rotatingDrag;

    /** Draws both handles and updates the pose being dragged, if the layout surface is active. */
    public void render(GuiGraphics graphics, Minecraft game, HandTransform transform, LocalizationService language,
                       int mouseX, int mouseY, boolean chatEmpty, int accent) {
        if (!chatEmpty || transform == null || game.player == null || game.getCameraEntity() != game.player
            || !game.options.getCameraType().isFirstPerson() || game.player.isSpectator()) {
            clear();
            return;
        }
        HumanoidArm primary = transform.renderedMainArm(game.player.getMainArm());
        int width = graphics.guiWidth();
        int height = graphics.guiHeight();
        float fov = game.options.fov().get();
        main.update(transform.editablePose(InteractionHand.MAIN_HAND, primary), primary, width, height, fov);
        HumanoidArm opposite = primary.getOpposite();
        off.update(transform.editablePose(InteractionHand.OFF_HAND, opposite), opposite, width, height, fov);
        if (grabbed != null) {
            long window = game.getWindow().handle();
            if (grabbed.pose != grabbedPose || GLFW.glfwGetMouseButton(window, grabButton) != GLFW.GLFW_PRESS) {
                release();
            } else {
                float dx = (float) (mouseX - mouseStartX);
                float dy = (float) (mouseY - mouseStartY);
                if (rotatingDrag) {
                    grabbedPose.rotate(poseStartY + dy * 0.65f, poseStartX + dx * 0.65f);
                } else {
                    grabbedPose.place(poseStartX + dx / dragPixelsPerWorld, poseStartY - dy / dragPixelsPerWorld);
                }
                if (grabbed == main) {
                    main.update(grabbedPose, primary, width, height, fov);
                } else {
                    off.update(grabbedPose, opposite, width, height, fov);
                }
            }
        }

        if (main.pose != null && off.distanceSquared(main.x, main.y) < 16 * 16) {
            off.x = main.x + (main.x < width / 2f ? 16 : -16);
        }
        Anchor hovered = grabbed == null ? pick(mouseX, mouseY) : grabbed;
        handle(graphics, main, hovered, accent);
        handle(graphics, off, hovered, accent);
        if (hovered != null) {
            String extra = hovered.pose.axisScale() ? language.get("gui.handeditor.axes")
                : hovered.pose.rotating() ? language.get("gui.handeditor.rotation") : "";
            hint(graphics, hovered, language.get("gui.handeditor.help"), extra, width, height);
        }
    }

    private static void hint(GuiGraphics graphics, Anchor anchor, String label, String extra, int width, int height) {
        FontFamily font = FontFamily.INTER_MEDIUM;
        float size = 8;
        float textWidth = Math.max(Fonts.width(font, size, label), Fonts.width(font, size, extra));
        float fit = Math.min(size, size * Math.max(1, width - 26) / Math.max(1, textWidth));
        float boxWidth = 14 + textWidth * fit / size;
        float boxHeight = extra.isEmpty() ? 18 : 29;
        float x = Math.clamp(anchor.x + 12, 6, Math.max(6, width - boxWidth - 6));
        float y = anchor.y - boxHeight - 11;
        if (y < 6) {
            y = Math.min(anchor.y + 11, height - boxHeight - 6);
        }
        Draw.roundRect(graphics, x, y, boxWidth, boxHeight, 4, 0xEC11151A);
        Draw.centeredText(graphics, font, fit, label, x + boxWidth / 2, y + 5, 0xFFF3F4F6);
        if (!extra.isEmpty()) {
            Draw.centeredText(graphics, font, fit, extra, x + boxWidth / 2, y + 16, 0xFFBEC8D2);
        }
    }

    /** Consumes a hit on either hand handle. Middle click resets that pose. */
    public boolean press(double x, double y, int button, boolean alt) {
        Anchor anchor = pick(x, y);
        if (anchor == null) {
            return false;
        }
        if (button == GLFW.GLFW_MOUSE_BUTTON_MIDDLE) {
            anchor.pose.reset();
            return true;
        }
        if (button != GLFW.GLFW_MOUSE_BUTTON_LEFT && button != GLFW.GLFW_MOUSE_BUTTON_RIGHT) {
            return false;
        }
        grabbed = anchor;
        grabbedPose = anchor.pose;
        grabButton = button;
        mouseStartX = x;
        mouseStartY = y;
        rotatingDrag = alt && anchor.pose.rotating();
        poseStartX = rotatingDrag ? anchor.pose.yaw() : anchor.pose.x();
        poseStartY = rotatingDrag ? anchor.pose.pitch() : anchor.pose.y();
        dragPixelsPerWorld = anchor.pixelsPerWorld;
        return true;
    }

    /** Resizes the held or hovered hand, or adjusts depth when Shift is held. */
    public boolean scroll(double x, double y, double delta, boolean shift, boolean control, boolean alt) {
        Anchor anchor = grabbed == null ? pick(x, y) : grabbed;
        if (anchor == null || delta == 0 || !Double.isFinite(delta)) {
            return false;
        }
        double steps = Math.clamp(delta, -10, 10);
        if (shift && alt && anchor.pose.rotating()) {
            anchor.pose.roll(steps);
        } else if (shift) {
            anchor.pose.depth(steps);
        } else {
            int axis = anchor.pose.axisScale() ? control && alt ? 2 : control ? 0 : alt ? 1 : -1 : -1;
            anchor.pose.resize(steps, axis);
        }
        return true;
    }

    /** Discards hover targets and any drag when the chat screen closes or editing becomes unavailable. */
    public void clear() {
        release();
        main.pose = null;
        off.pose = null;
    }

    private void release() {
        grabbed = null;
        grabbedPose = null;
    }

    private Anchor pick(double x, double y) {
        double a = main.distanceSquared(x, y);
        double b = off.distanceSquared(x, y);
        return Math.min(a, b) <= PICK_RADIUS * PICK_RADIUS ? a <= b ? main : off : null;
    }

    private static void handle(GuiGraphics graphics, Anchor anchor, Anchor hovered, int accent) {
        if (anchor.pose == null) {
            return;
        }
        boolean active = anchor == hovered;
        Draw.roundRect(graphics, anchor.x - 8, anchor.y - 8, 16, 16, 8, active ? 0xDE11151A : 0xAD11151A);
        Draw.insetBorder(graphics, anchor.x - 8, anchor.y - 8, 16, 16, 8, 1.1f,
            Argb.fade(accent, active ? 1f : 0.67f));
        Draw.roundRect(graphics, anchor.x - 2, anchor.y - 2, 4, 4, 2, accent);
    }

    private static final class Anchor {
        private EditablePose pose;
        private float x;
        private float y;
        private float pixelsPerWorld;

        private void update(EditablePose pose, HumanoidArm arm, int width, int height, float fov) {
            this.pose = pose;
            if (pose == null) {
                return;
            }
            float depth = Math.max(0.25f, Math.abs(-0.72f + pose.z()));
            pixelsPerWorld = Math.max(1, height / (2f * depth * (float) Math.tan(Math.toRadians(fov) / 2)));
            float side = arm == HumanoidArm.RIGHT ? 1 : -1;
            float centerX = side * (0.56f + 0.05f * pose.size()) + pose.x();
            float centerY = -0.52f + 0.26f * pose.size() + pose.y();
            x = Math.clamp(width * 0.5f + centerX * pixelsPerWorld, MARGIN, Math.max(MARGIN, width - MARGIN));
            y = Math.clamp(height * 0.5f - centerY * pixelsPerWorld, MARGIN, Math.max(MARGIN, height - 38));
        }

        private double distanceSquared(double mx, double my) {
            if (pose == null) {
                return Double.POSITIVE_INFINITY;
            }
            double dx = mx - x;
            double dy = my - y;
            return dx * dx + dy * dy;
        }
    }
}
