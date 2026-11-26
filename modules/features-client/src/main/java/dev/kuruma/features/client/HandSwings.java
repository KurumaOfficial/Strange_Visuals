package dev.kuruma.features.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.kuruma.features.client.HandTweaksFeature.SwingType;
import net.minecraft.util.Mth;

/** Applies fixed and configurable swings in their original local-axis order. */
final class HandSwings {
    private HandSwings() {
    }

    static boolean fixed(PoseStack pose, SwingType type, float progress, float side) {
        float stroke = Mth.sin(progress * progress * (float) Math.PI);
        float curve = arc(progress);
        switch (type) {
            case SWIPE -> swipe(pose, side, curve * stroke);
            case DOWN -> down(pose, side, curve);
            case SMOOTH -> smooth(pose, side, stroke, curve);
            case POWER -> power(pose, side, stroke, curve, progress);
            case FEAST -> feast(pose, side, curve);
            default -> {
                return false;
            }
        }
        return true;
    }

    private static void swipe(PoseStack pose, float side, float motion) {
        move(pose, side, 0.56f, -0.32f, -0.72f);
        yaw(pose, 60 * side);
        roll(pose, -60 * side);
        yaw(pose, -5 * motion);
        pitch(pose, -120 * motion);
        pitch(pose, -60);
    }

    private static void down(PoseStack pose, float side, float motion) {
        move(pose, side, 0.56f, -0.32f, -0.72f);
        yaw(pose, 76 * side);
        yaw(pose, -5 * motion);
        pose.mulPose(Axis.XN.rotationDegrees(-100 * motion));
        pitch(pose, -155 * motion);
        pitch(pose, -100);
    }

    private static void smooth(PoseStack pose, float side, float stroke, float motion) {
        move(pose, side, 0.56f, -0.42f, -0.72f);
        yaw(pose, side * (45f + stroke * -20f));
        roll(pose, side * motion * -20f);
        pitch(pose, -80f * motion);
        yaw(pose, -45f * side);
        lower(pose);
    }

    private static void power(PoseStack pose, float side, float stroke, float motion, float progress) {
        float ease = (float) (Math.sin(progress * Math.PI) * 0.5f);
        move(pose, side, 0.56f, -0.32f, -0.72f);
        pose.translate(-ease * ease * stroke * side, 0, 0);
        yaw(pose, 61 * side);
        roll(pose, motion);
        yaw(pose, motion * stroke * -5);
        pitch(pose, motion * stroke * -30);
        pitch(pose, -60);
        pitch(pose, -60 * ease);
    }

    private static void feast(PoseStack pose, float side, float motion) {
        move(pose, side, 0.56f, -0.32f, -0.72f);
        yaw(pose, 30 * side);
        yaw(pose, motion * 75 * side);
        pitch(pose, -45 * motion);
        yaw(pose, 30 * side);
        pitch(pose, -80);
        yaw(pose, 35 * side);
    }

    static void style2(PoseStack pose, SwingType type, float progress, float side, float speed, float size) {
        float at = progress;
        if (!(progress <= 0f || progress >= 1f || Math.abs(speed - 1f) < 0.01f)) {
            at = (float) Math.pow(progress, 1.0 / speed);
        }
        float wave = (float) Math.sin(at * Math.PI);
        switch (type) {
            case STYLE2_SWIPE, SWIPE_BACK -> {
                move(pose, side, 0.67f, -0.32f, -1f);
                yaw(pose, 90 * side);
                roll(pose, -60 * side);
                float travel = type == SwingType.SWIPE_BACK ? size : -size;
                pitch(pose, wave * travel * 30);
                pitch(pose, -90);
            }
            case SWIPE_D -> dip(pose, side, size, arc(at));
            case STYLE2_DOWN -> {
                move(pose, side, 0.67f, -0.32f, -1f);
                yaw(pose, 80 * side);
                roll(pose, -30 * side);
                pitch(pose, wave * -size * 30);
                pitch(pose, -100);
            }
            case SPIN -> {
                move(pose, side, 0.56f, -0.42f, -0.72f);
                pitch(pose, 360f * at);
                lower(pose);
            }
            default -> {
                move(pose, side, 0.56f, -0.42f, -0.72f);
                yaw(pose, side * (45f + wave * -size * 10));
                roll(pose, side * wave * -size * 7);
                pitch(pose, wave * -size * 30);
                yaw(pose, -45f * side);
                lower(pose);
            }
        }
    }

    private static void dip(PoseStack pose, float side, float size, float direction) {
        move(pose, side, 0.67f, -0.32f, -1f);
        float step = direction * -size;
        pose.translate(step * 0.1f, 0, step * 0.1f);
        yaw(pose, 25 * side);
        pitch(pose, step * 15);
        yaw(pose, 30f * side);
        pitch(pose, -90f);
        yaw(pose, 50f * side);
    }

    static float arc(float progress) {
        return Mth.sin(Mth.sqrt(progress) * (float) Math.PI);
    }

    private static void move(PoseStack pose, float side, float x, float y, float z) {
        pose.translate(x * side, y, z);
    }

    private static void lower(PoseStack pose) {
        pose.translate(0, -0.1, 0);
    }

    private static void yaw(PoseStack pose, float degrees) {
        pose.mulPose(Axis.YP.rotationDegrees(degrees));
    }

    private static void pitch(PoseStack pose, float degrees) {
        pose.mulPose(Axis.XP.rotationDegrees(degrees));
    }

    private static void roll(PoseStack pose, float degrees) {
        pose.mulPose(Axis.ZP.rotationDegrees(degrees));
    }
}
